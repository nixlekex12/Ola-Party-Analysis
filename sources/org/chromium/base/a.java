package org.chromium.base;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    static {
    }

    public static int a(Context r0, String r1, int r2, int r3) {
        return r0.checkPermission(r1, r2, r3);
    L4:
        return -1;
    }
}
