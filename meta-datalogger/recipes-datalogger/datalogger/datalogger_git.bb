SUMMARY = "DataLogger application (Qt 6) for RS232/RS485/MQTT/CAN/..."
HOMEPAGE = "git://github.com/bienxanh1901/DL_Device"
LICENSE = "MIT"
# Update this to the real license checksum from your repo
LIC_FILES_CHKSUM = "file://LICENSE;md5=429bcb0d429bcb0d429bcb0d429bcb0d"

PV = "1.0+git${SRCPV}"
SRCREV = "${AUTOREV}"
SRC_URI = "git://github.com/bienxanh1901/DL_Device.git;branch=dev_version;protocol=ssh"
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
"

do_install:append() {
    install -d ${D}${systemd_unitdir}/system
    install -m 0644 ${WORKDIR}/datalogger.service ${D}${systemd_unitdir}/system/
}


