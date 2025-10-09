# meta-datalogger

Yocto layer to build the DataLogger Qt6 application from:
- Repo: https://github.com/bienxanh1901/DL_Device (branch: dev_version)

## Add to your build
```bash
bitbake-layers add-layer ../poky/meta-datalogger
bitbake datalogger
```

## Systemd
A systemd service `datalogger.service` is provided to run the app at boot.
Edit `ExecStart` in `recipes-datalogger/datalogger/files/datalogger.service` if your binary name/path differs.
