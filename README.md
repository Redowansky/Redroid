# Redroid

[![Build](https://github.com/Redowansky/Redroid/actions/workflows/build.yml/badge.svg)](https://github.com/Redowansky/Redroid/actions/workflows/build.yml)

**Redroid is Redowan's own app store.** It lists the apps he builds —
Redowansky Library, Wansky, DrivePool, LockShield, AudioBridge, Glymps and
more — all from his own repository, with updates in one place.

It is a fork of the [F-Droid client](https://gitlab.com/fdroid/fdroidclient)
2.0.3, rebranded and pointed at Redroid's own repo instead of F-Droid's.
Everything the F-Droid client does, Redroid does — Discover, Search, My apps,
updates — plus a Settings accent picker (Red, Blue, Green, Orange, Purple,
Teal, Pink) so you can change the app's look whenever you like.

## Direct download

Every push to `main` builds a debug APK in
[GitHub Actions](https://github.com/Redowansky/Redroid/actions/workflows/build.yml)
— open the latest run and download the `redroid-basic-debug` artifact.

## Building with Gradle

    ./gradlew assembleBasicDefaultDebug

## The store repo

Redroid's default (and only) repository is the Redroid repo, which lists
Redowan's apps. The stock F-Droid and F-Droid Archive repos are not included.
Repo files live in the `repo` setup next to this project; the index is built
with `fdroidserver`.

## Coding style

This project uses [ktfmt](https://github.com/facebook/ktfmt) and enforces it via CI.
You can run the following to auto-format your changes:

    ./gradlew ktfmtFormat

## Libraries

Core F-Droid functionality is split into re-usable libraries
to make using F-Droid technology in your own projects as easy as possible.

[More information about libraries](libs/README.md)

## License

This program is Free Software: You can use, study, share and improve it at your
will. Specifically you can redistribute and/or modify it under the terms of the
[GNU General Public License](https://www.gnu.org/licenses/gpl.html) as
published by the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

Redroid is a fork of the F-Droid client, which is also GPL-3.0-or-later.
Some icons are made by [Picol](http://www.flaticon.com/authors/picol),
[Icomoon](http://www.flaticon.com/authors/icomoon) or
[Dave Gandy](http://www.flaticon.com/authors/dave-gandy) from
[Flaticon](http://www.flaticon.com) or by Google and are licensed by
[Creative Commons BY 3.0](https://creativecommons.org/licenses/by/3.0/).

Other icons are from the
[Material Design Icon set](https://github.com/google/material-design-icons)
released under an
[Attribution 4.0 International license](https://creativecommons.org/licenses/by/4.0/).
