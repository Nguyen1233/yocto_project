# Yocto DataLogger manifest + layer

This repository serves two purposes:

* it is a `repo` manifest that pulls in the Yocto/OE upstream layers required for the project; and
* it contains the `meta-datalogger` layer that builds the Qt 6 DataLogger application and a sample Raspberry Pi build configuration.

## Layout

```
conf/                         # Layer configuration (layer.conf)
default.xml                   # repo manifest
recipes-core/images/          # Custom image recipe (custom-image.bb)
recipes-datalogger/           # Application recipe and supporting files
rpi-build/conf/               # Sample build directory configuration
```

## Fetching the sources

```bash
mkdir ~/yocto-datalogger
cd ~/yocto-datalogger
repo init -u https://github.com/Nguyen1233/yocto_project.git -m default.xml
repo sync
```

After `repo sync` the workspace will contain all upstream layers in `sources/` (poky, meta-openembedded, meta-raspberrypi, meta-qt6), this repository cloned into `sources/meta-datalogger/`, and the application sources under `sources/DL_Device/`. The `datalogger` recipe will automatically reuse the local checkout if it is present, avoiding network fetches during the build.

## Creating a build directory

```bash
source sources/poky/oe-init-build-env build
cp ../sources/meta-datalogger/rpi-build/conf/* conf/
```

The supplied `bblayers.conf.sample` already lists the layers fetched by the manifest, including `meta-datalogger`.

## Building

Layer registration:

```bash
bitbake-layers show-layers    # meta-datalogger should be listed automatically via bblayers.conf
bitbake datalogger            # build the Qt 6 application recipe
bitbake custom-image          # build the custom image that adds networking tools + the app
```

The custom image (`recipes-core/images/custom-image.bb`) adds basic networking tools, OpenSSH, ZeroMQ and the `datalogger` application on top of the `core-image` baseline. The root password is preset via `EXTRA_USERS_PARAMS`; adjust or remove this block for production.

## Systemd service

A systemd unit file (`recipes-datalogger/datalogger/files/datalogger.service`) is installed and enabled automatically for the `datalogger` package. Update the `ExecStart` line if the deployed binary name or location changes.
