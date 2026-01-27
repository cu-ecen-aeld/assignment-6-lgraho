inherit module

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignment-7-lgraho.git;protocol=ssh;branch=main \
           file://misc-modules-start-stop \
           file://0001-makefiles.patch \
           "

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "4a86e74435671b037613e409984cfa3d7518af82"

S = "${WORKDIR}/git"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "misc-modules-start-stop"

EXTRA_OEMAKE:append:task-install = " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"

do_install () {
    # Install module
    module_do_install

	# Install init script
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${WORKDIR}/misc-modules-start-stop ${D}${sysconfdir}/init.d/
}

FILES:${PN} += "${sysconfdir}/init.d/misc-modules-start-stop"