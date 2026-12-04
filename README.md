_Note: This is totally vibe-coded (Claude), and will continue to be. Use at your own risk._

# Twig Tag Backgrounds

A PhpStorm plugin that gives Twig tags their own background color, so Twig logic stands out from the HTML around it.
Made for long Twig templates, such as Drupal and Symfony themes.

- `{% %}` statements: a pale background by default.
- `{{ }}` prints and `{# #}` comments: no background by default, can be turned on.

To see the structure of a template (which tags belong together, which branch of an `if` the caret is in), try the
**Code Block Arcs** plugin.

## Install

From JetBrains Marketplace: Settings → Plugins → Marketplace → search for "Twig Tag Backgrounds".

Or from a zip: Settings → Plugins → ⚙ → *Install Plugin from Disk…* → choose the zip → restart.

Requires PhpStorm 2026.1 or newer (or another JetBrains IDE with the Twig plugin).

## Colors

Settings → Editor → Color Scheme → **Twig Tag Backgrounds**: `{% %}` statements, `{{ }}` prints, `{# #}` comments.
Clearing a color turns this plugin's background off. Backgrounds from the Twig plugin's own color settings (e.g.
Twig → "Twig code") still show; clear them there if you don't want them.

## Build

Requirements: Linux/macOS/Windows with internet access. A JDK 21 is downloaded automatically if none is found.

```sh
./gradlew buildPlugin    # → build/distributions/twigtagbackgrounds-<version>.zip
./gradlew runIde         # try it in a separate sandbox PhpStorm
./gradlew verifyPlugin   # check compatibility against real IDE builds
```

The first run downloads Gradle and PhpStorm (~1 GB, needed to compile against), so it takes a while.

## License

MIT, see [LICENSE](LICENSE).
