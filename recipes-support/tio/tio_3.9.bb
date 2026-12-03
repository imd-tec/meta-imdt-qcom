SUMMARY = "tio - a simple serial device I/O tool"
DESCRIPTION = "tio is a simple serial device tool which features a straightforward \
command-line and configuration file interface to easily connect to serial TTY \
devices for basic I/O operations."
HOMEPAGE = "https://tio.github.io/"
BUGTRACKER = "https://github.com/tio/tio/issues"
SECTION = "console/utils"

LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=d25b0ab86d83b943da4d25251a2c21d7"

DEPENDS = "glib-2.0 lua"

SRC_URI = "git://github.com/tio/tio.git;protocol=https;branch=master"
SRCREV = "bdfe87e1cbf6e3bfd48324a25ea026fcd3cc47e9"

S = "${WORKDIR}/git"

inherit meson pkgconfig bash-completion

EXTRA_OEMESON += "-Dbashcompletiondir=${datadir}/bash-completion/completions"
