package com.huawei.secure.android.common;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class HiPkgSignManager {
    public HiPkgSignManager() {
    }

    @Deprecated
    public static boolean doCheckArchiveApk(Context r0, String r1, String r2, String r3) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckArchiveApk(r0, r1, r2, r3);
    }

    @Deprecated
    public static boolean doCheckInstalled(Context r0, String r1, String r2) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckInstalled(r0, r1, r2);
    }

    @Deprecated
    public static byte[] getInstalledAPPSignature(Context r0, String r1) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAPPSignature(r0, r1);
    }

    @Deprecated
    public static String getInstalledAppHash(Context r0, String r1) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAppHash(r0, r1);
    }

    @Deprecated
    public static byte[] getUnInstalledAPPSignature(Context r0, String r1) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAPPSignature(r0, r1);
    }

    @Deprecated
    public static String getUnInstalledAppHash(Context r0, String r1) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAppHash(r0, r1);
    }
}
