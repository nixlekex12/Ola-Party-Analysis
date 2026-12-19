package com.tradplus.ads.base.util;

import com.tradplus.ads.common.util.CustomLogUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TestDeviceUtil {
    private static TestDeviceUtil instance;
    private String admobTestDevice;
    private String facebookTestDevice;
    private boolean isNeedTestDevice;
    private boolean isTools;
    private boolean needTPAdId;
    private String testModeId;

    public TestDeviceUtil() {
        this.needTPAdId = true;
    }

    public static TestDeviceUtil getInstance() {
        if (instance != null) goto L6;
        instance = new TestDeviceUtil();
    L6:
        return instance;
    }

    public String getAdmobTestDevice() {
        return this.admobTestDevice;
    }

    public String getFacebookTestDevice() {
        return this.facebookTestDevice;
    }

    public String getTestModeId() {
        if (this.isNeedTestDevice == true) goto L7;
        return "";
    L7:
        return this.testModeId;
    }

    public boolean isNeedTPAdId() {
        return this.needTPAdId;
    }

    public boolean isNeedTestDevice() {
        return this.isNeedTestDevice;
    }

    public boolean isTools() {
        return this.isTools;
    }

    public void setAdmobTestDevice(String r1) {
        this.admobTestDevice = r1;
    }

    public void setFacebookTestDevice(String r1) {
        this.facebookTestDevice = r1;
    }

    public void setNeedTPAdId(boolean r1) {
        this.needTPAdId = r1;
    }

    public void setTestDevice(boolean r2) {
        setTestDevice(r2, "");
    }

    public void setTestDevice(boolean r2, String r3) {
        this.isNeedTestDevice = r2;
        if (r2 == false) goto L5;
        CustomLogUtils.getInstance().logError(CustomLogUtils.TradPlusLog.OPEN_TEST_DEVICE_MODE);
    L5:
        this.testModeId = r3;
    }

    public void setTestModeId(String r1) {
        this.testModeId = r1;
    }

    public void setTools(boolean r1) {
        this.isTools = r1;
    }
}
