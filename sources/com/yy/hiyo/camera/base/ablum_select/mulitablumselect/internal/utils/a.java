package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils;

import android.database.Cursor;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static long a(Cursor r1, String r2) {
        int r3 = c(r1, r2);
        if (r3 != (-1)) goto L5;
        return 0;
    L5:
        return r1.getLong(r3);
    }

    public static String b(Cursor r1, String r2) {
        int r3 = c(r1, r2);
        if (r3 != (-1)) goto L5;
        return "";
    L5:
        return r1.getString(r3);
    }

    public static int c(Cursor r2, String r3) {
        if (r2.isClosed() == false) goto L8;
        return -1;
    L8:
        return r2.getColumnIndexOrThrow(r3);
    L7:
        return -1;
    }
}
