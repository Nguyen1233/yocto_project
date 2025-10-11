SUMMARY = "DataLogger Qt 6 application for RS232/RS485/MQTT/CAN/..."
HOMEPAGE = "https://github.com/bienxanh1901/DL_Device"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING.MIT;md5=cf0f35ce4bef51a10aa9486fea7d3858"

PV = "1.0+git${SRCPV}"
SRCREV = "${AUTOREV}"

DL_DEVICE_URI ?= "git://github.com/bienxanh1901/DL_Device.git;protocol=https;branch=dev_version"

python __anonymous() {
    import os

    topdir = d.getVar('TOPDIR')
    if not topdir:
        return

    local_repo = os.path.abspath(os.path.join(topdir, '..', 'sources', 'DL_Device'))
    if os.path.exists(local_repo):
        d.setVar('DL_DEVICE_URI', f"git://{local_repo};protocol=file;branch=dev_version")
}

SRC_URI = "${DL_DEVICE_URI} \
           file://datalogger.service \
           file://COPYING.MIT"
S = "${WORKDIR}/git"

inherit qt6-cmake cmake pkgconfig systemd

DEPENDS = " \
    qtbase \
    qtserialport \
    qtserialbus \
    qtmqtt \
    zeromq \
    cppzmq \
"
RDEPENDS:${PN} += "sqlite3"

EXTRA_OECMAKE += " \
    -DCMAKE_BUILD_TYPE=Release \
    -DCMAKE_PREFIX_PATH=${STAGING_DIR_HOST}${prefix}/lib/cmake \
"

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "datalogger.service"
SYSTEMD_AUTO_ENABLE = "enable"

FILES:${PN} += " \
    ${systemd_unitdir}/system/datalogger.service \
    ${datadir}/licenses/${PN}/COPYING.MIT \
"

do_install:append() {
    install -d ${D}${systemd_unitdir}/system
    install -m 0644 ${WORKDIR}/datalogger.service ${D}${systemd_unitdir}/system/

    install -d ${D}${datadir}/licenses/${PN}
    install -m 0644 ${WORKDIR}/COPYING.MIT ${D}${datadir}/licenses/${PN}/
}
