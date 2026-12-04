# AGENTS.md: Twig Tag Backgrounds (PhpStorm plugin)

Context for coding agents continuing work on this project. Read this first, then `README.md`.

Repo: `github.com/donquixote/phpstorm-twig-tag-backgrounds` (branch `main`), locally
`~/projects/phpstorm/plugins/twig-tag-backgrounds`.

Extracted on 2026-11-30 from the sibling plugin **Twig Arcs** (`github.com/donquixote/phpstorm-twig-arcs`, locally
`~/projects/phpstorm/plugins/twig-block-tree`); the history starts fresh here, nothing was carried over. Twig Arcs itself will not be released: its arcs, branch states, matching
tags and condition inference move into **Code Block Arcs**; its tag backgrounds became this plugin (see the
"Planned" section of the Twig Arcs AGENTS.md for the order of steps).

## Naming

- Display name "Twig Tag Backgrounds" (Marketplace: name max 30 characters, no feature descriptions, no "Plugin" /
  "IntelliJ" / "JetBrains").
- Plugin id `io.github.donquixote.twigtagbackgrounds` (never change it once published); Java package the same;
  Gradle project `twigtagbackgrounds`.
- Color keys `TWIG_TAG_BACKGROUNDS_{STATEMENT,PRINT,COMMENT}` (Twig Arcs used `TWIG_ARCS_*_BACKGROUND`, so both can
  be installed at the same time without sharing settings).

## Purpose

Backgrounds for Twig constructs in Twig templates, configurable in Editor → Color Scheme → Twig Tag Backgrounds:

- `{% %}` statements: pale background by default (`colorSchemes/TwigTagBackgrounds{Default,Darcula}.xml`).
- `{{ }}` prints, `{# #}` comments: none by default.

Clearing a color in the scheme turns this plugin's background off; an annotation can only paint over, not remove, so
backgrounds from the Twig plugin's own color settings (e.g. Twig → "Twig code", seen on comments) still show
through. No settings page, no dependency on Code Block Arcs. The README
recommends it for the structure visualization; the Marketplace description (`plugin.xml`) will too, with a link, once
Code Block Arcs is published (removed for 0.1.0 so the link doesn't lead to an empty search).

## Design

- **Annotator** on the Twig PSI (`<annotator language="Twig">`), not Twig Arcs' caret-driven editor listeners:
  backgrounds don't depend on the caret. The daemon runs annotators on every PSI root of the template's view
  provider, so the Twig tree is visited, not the HTML one.
- Ranges, same rules as Twig Arcs: `TwigElementTypes.PRINT_BLOCK` → print, `TwigElementTypes.COMMENT_BLOCK` →
  comment, a composite element whose first child token is `TwigTokenTypes.STATEMENT_BLOCK_START` → statement (block
  statements such as `IF_STATEMENT` start with their tag element instead, so only the tags match).
- **Layer**: in Twig Arcs, range highlighters below `HighlighterLayer.SYNTAX` ranked *under* the lexer's syntax
  attributes (`IterationState`), so a background from the Twig / template color settings hid them; it used layer
  `SYNTAX` (1000). For annotations the daemon derives the layer from the severity
  (`UpdateHighlightersUtil.getLayer`, checked in the 261 bytecode): `INFORMATION` → `ADDITIONAL_SYNTAX` (3000), which
  would also cover the caret line color (`CARET_ROW` = 2000); `HighlightInfoType.HIGHLIGHTED_REFERENCE_SEVERITY`
  (public, not internal) → 1999, between the two. We use the latter. **Checked in PhpStorm 2026.1.4 (2026-12-04)**:
  the caret line color shows over this plugin's backgrounds, as intended. Not explicitly checked: that this plugin's
  background wins over one set on e.g. Twig → "Statement block". If it doesn't, fall back to Twig Arcs' approach (own
  `MarkupModel` highlighters at layer `SYNTAX`, see `TwigArcsHighlighter.apply()` / `addAll()` in the Twig Arcs repo).
- Trade-offs of the annotator: backgrounds of newly typed tags appear after the daemon's delay; with highlighting
  level "None" (or power save mode) there are no backgrounds.
- Written in **Java** (not Kotlin) to avoid Kotlin compiler / platform metadata version mismatches.

## Target environment

- PhpStorm **2026.1.4** (build PS-261.26222.71), Linux (Fedora 44, KDE, Wayland toolkit), new UI enabled.
- Build: Gradle 9.9.2 wrapper, IntelliJ Platform Gradle Plugin 2.20.1 (settings plugin), Java toolchain 21,
  `phpstorm("2026.1.4")`, `bundledPlugin("com.jetbrains.twig")`, `sinceBuild = 261`, no `untilBuild`.
- `verifyPlugin` checks PS 2026.1.4 (oldest supported) and 2026.3.1 (newest release on 2026-12-04); bump the
  second one when a new PhpStorm comes out.
- In a fresh yolobox: `sudo apt-get install -y openjdk-21-jdk-headless` (no JDK in the image).

## Status

- Compiles, `./gradlew verifyPlugin` (PS 2026.1.4 and 2026.3.1): compatible, no deprecated / internal API usages. Tried in PhpStorm 2026.1.4 with
  `examples/demo.html.twig`: behaves as expected (see "Layer" above). Pushed to GitHub (2026-12-04).
- Next: first release 0.1.0. Build the zip, install it once from disk, upload it by hand to the Marketplace (the
  first version must go through the web form; JetBrains reviews it), then tag `v0.1.0`.
- Later: an automated test (`BasePlatformTestCase` asserting the ranges for the cases in `examples/demo.html.twig`);
  the color settings preview with Twig syntax colors instead of `PlainSyntaxHighlighter`; `publishPlugin` with a
  Marketplace token; the Code Block Arcs link in the description once that plugin is published.

## Files

- `src/main/java/io/github/donquixote/twigtagbackgrounds/TwigTagBackgroundsAnnotator.java`: finds and colors the ranges.
- `src/main/java/io/github/donquixote/twigtagbackgrounds/TwigTagBackgroundsColors.java`: color keys.
- `src/main/java/io/github/donquixote/twigtagbackgrounds/TwigTagBackgroundsColorSettingsPage.java`: color page.
- `src/main/resources/META-INF/plugin.xml`: registration; depends on `com.jetbrains.twig`.
- `src/main/resources/colorSchemes/TwigTagBackgrounds{Default,Darcula}.xml`: default `{% %}` background per scheme.
- `src/main/resources/META-INF/pluginIcon.svg`: Marketplace / plugin list icon (40×40).
- `LICENSE`: MIT.
- `examples/demo.html.twig`: manual test template (open it in `./gradlew runIde`); covers nesting, whitespace
  control, block `set`, `raw` / `verbatim`, unknown custom tags, multi-line tags and an unclosed tag. Not packaged.
