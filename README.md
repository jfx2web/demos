# jfx2web demos

Pages written with [jfx2web](https://github.com/jfx2web/jfx2web), to look at and to copy from. They use the library as any app does. To see them: https://jfx2web.github.io

- `one-source`: one JavaFX app for the desktop and the web. A Maven profile chooses; the source is the same.
- `atlantafx`: an app that sets a theme of [AtlantaFX](https://github.com/mkpaz/atlantafx), taken from Maven, as on the desktop
- `hello-button`: the smallest app
- `pages`: a counter, hello world, a task list, and a gallery of the common controls
- `own-component`: a star rating, a drawn bar and an effect, written outside the library as described in [how to write a component](https://github.com/jfx2web/jfx2web/blob/main/docs/write-a-component.md)

The library comes as a snapshot from Maven Central. `mvn package` builds everything. `bash check.sh` (offline, with `jfx2web` and `components` installed by `mvn install`) builds the pages into `pages/target/web` and `own-component/target/web` and runs their checks in Chrome.

JavaFX's own samples are in [ensemble](https://github.com/jfx2web/ensemble).

## Licence

Apache License 2.0. A built page contains `javafx.base` and JavaFX's modena theme, which are under the GPL 2 with the Classpath exception.
