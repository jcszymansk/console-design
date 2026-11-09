// Renders the Console (variant B) mockup into standalone HTML and per-screen PNGs.
//   node render.mjs                -> HTML + PNGs (needs `playwright` + internet for Google Fonts)
//   LOCAL_FONTS=dir node render.mjs -> use TTFs from dir instead of Google Fonts
//                                    (Archivo-Regular.ttf ... JetBrainsMono-Regular.ttf, see FONT_MAP)
// Input: Console.dc.html next to this script. Output: console-dark.html, console-light.html, png/*.png
import fs from 'node:fs';
import path from 'node:path';
import vm from 'node:vm';
import { fileURLToPath } from 'node:url';

const here = path.dirname(fileURLToPath(import.meta.url));
const src = fs.readFileSync(path.join(here, 'Console.dc.html'), 'utf8');

const SCREENS = [
  'freenetradio-browse', 'freenetradio-now-playing',
  'msgsched-list', 'msgsched-edit',
  'ntrecv-messages', 'ntrecv-message-detail', 'ntrecv-settings',
];

const FONT_MAP = { // family -> [[weight, file], ...]
  'Archivo': [[400, process.env.ARCHIVO_400 || 'Archivo-Regular.ttf'], [500, process.env.ARCHIVO_500 || 'Archivo-Medium.ttf'], [600, process.env.ARCHIVO_600 || 'Archivo-SemiBold.ttf']],
  'JetBrains Mono': [[400, process.env.JBM_400 || 'JetBrainsMono-Regular.ttf'], [500, process.env.JBM_500 || 'JetBrainsMono-Medium.ttf']],
};

function renderVals(props) {
  const code = src.match(/<script type="text\/x-dc"[^>]*>([\s\S]*?)<\/script>/)[1];
  const ctx = { props, out: null };
  vm.runInNewContext(`class DCLogic { constructor(p){ this.props = p; this.state = {}; } setState(){} }
${code}
out = new Component(props).renderVals();`, ctx);
  return ctx.out;
}

function lookup(scope, p) {
  if (p === 'true') return true;
  if (p === 'false') return false;
  return p.split('.').reduce((o, k) => (o == null ? undefined : o[k]), scope);
}
const esc = (v) => String(v ?? '').replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');
const holes = (s, scope) => s.replace(/\{\{\s*([\w.]+)\s*\}\}/g, (_, p) => esc(lookup(scope, p)));
const ifs = (s, scope) => s.replace(/<sc-if value="\{\{\s*([\w.]+)\s*\}\}"[^>]*>([\s\S]*?)<\/sc-if>/g,
  (_, p, body) => (lookup(scope, p) ? body : ''));
const fors = (s, scope) => s.replace(/<sc-for list="\{\{\s*([\w.]+)\s*\}\}" as="(\w+)"[^>]*>([\s\S]*?)<\/sc-for>/g,
  (_, p, as, body) => (lookup(scope, p) || []).map((item, i) => {
    const sc = { ...scope, [as]: item, $index: i };
    return holes(ifs(body, sc), sc);
  }).join(''));

function standalone(theme) {
  const vals = renderVals({ theme, accent: 'blue' });
  const dc = src.match(/<x-dc>([\s\S]*?)<\/x-dc>/)[1];
  let helmet = dc.match(/<helmet>([\s\S]*?)<\/helmet>/)[1];
  let bodyHtml = dc.replace(/<helmet>[\s\S]*?<\/helmet>/, '');
  bodyHtml = holes(ifs(fors(bodyHtml, vals), vals), vals);
  if (process.env.LOCAL_FONTS) {
    const dir = process.env.LOCAL_FONTS;
    const faces = Object.entries(FONT_MAP).flatMap(([fam, list]) => list
      .filter(([, f]) => fs.existsSync(path.join(dir, f)))
      .map(([w, f]) => `@font-face{font-family:'${fam}';font-weight:${w};src:url('file://${path.resolve(dir, f)}')}`));
    helmet = helmet.replace(/<link[^>]*fonts\.googleapis[^>]*>/, `<style>${faces.join('\n')}</style>`);
  }
  return `<!doctype html>\n<html lang="en">\n<head>\n<meta charset="utf-8">\n<title>Console — ${theme}</title>\n${helmet}\n</head>\n<body>\n${bodyHtml}\n</body>\n</html>\n`;
}

const outPng = path.join(here, 'png');
fs.mkdirSync(outPng, { recursive: true });
const files = {};
for (const theme of ['dark', 'light']) {
  const f = path.join(here, `console-${theme}.html`);
  fs.writeFileSync(f, standalone(theme));
  files[theme] = f;
}

if (process.env.NO_PNG) process.exit(0);
let chromium;
try { ({ chromium } = await import('playwright')); }
catch { ({ chromium } = (await import('node:module')).createRequire(import.meta.url)('playwright')); }
const browser = await chromium.launch();
const page = await browser.newPage({ viewport: { width: 2888, height: 940 }, deviceScaleFactor: 2 });
for (const theme of ['dark', 'light']) {
  await page.goto('file://' + files[theme]);
  await page.evaluate(() => document.fonts.ready);
  const phones = await page.$$('.ph');
  for (let i = 0; i < phones.length; i++) {
    const name = SCREENS[i] || `screen-${i + 1}`;
    await phones[i].screenshot({ path: path.join(outPng, `${name}-${theme}.png`) });
  }
  console.log(`${theme}: ${phones.length} screens`);
}
await browser.close();
