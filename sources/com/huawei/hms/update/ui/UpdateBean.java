package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateBean implements Serializable {
    public boolean a;
    public String b;
    public ArrayList c;
    public boolean d;

    public UpdateBean() {
        this.d = true;
    }

    public static <T> T a(T r0) {
        return r0;
    }

    public String getClientAppName() {
        return (String) a(this.b);
    }

    public boolean getResolutionInstallHMS() {
        return this.a;
    }

    public ArrayList getTypeList() {
        return (ArrayList) a(this.c);
    }

    public boolean isNeedConfirm() {
        return ((Boolean) a(Boolean.valueOf(this.d))).booleanValue();
    }

    public void setClientAppId(String r1) {
    }

    public void setClientAppName(String r1) {
        this.b = r1;
    }

    public void setClientPackageName(String r1) {
    }

    public void setClientVersionCode(int r1) {
    }

    public void setHmsOrApkUpgrade(boolean r1) {
    }

    public void setNeedConfirm(boolean r1) {
        this.d = r1;
    }

    public void setResolutionInstallHMS(boolean r1) {
        this.a = r1;
    }

    public void setTypeList(ArrayList r1) {
        this.c = r1;
    }
}
