package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static boolean a(Context r1) {
        return r1.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }
}
