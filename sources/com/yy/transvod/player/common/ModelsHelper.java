package com.yy.transvod.player.common;

import android.os.Build;

/* JADX INFO: loaded from: classes10.dex */
public class ModelsHelper {
    public ModelsHelper() {
    }

    public static int getAudioHardwareDelay() {
        if (isVIVO() == false) goto L6;
        return 150;
    L6:
        if (isOPPO() == false) goto L12;
        if (Build.MODEL.equals("OPPO A37m") == false) goto L10;
        return 150;
    L10:
        return 100;
    L12:
        if (isEMUI() == false) goto L15;
        return 150;
    L15:
        if (isMIUI() == false) goto L18;
        return 150;
    L18:
        if (isSAMSUNG() == false) goto L21;
        return 50;
    L21:
        return 100;
    }

    public static boolean isEMUI() {
        if ("HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isMIUI() {
        if ("xiaomi".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isOPPO() {
        if ("OPPO".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isSAMSUNG() {
        if ("samsung".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isVIVO() {
        if ("vivo".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L6;
        return true;
    L6:
        return false;
    }
}
