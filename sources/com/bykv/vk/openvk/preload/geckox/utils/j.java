package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static Long a(File r8) {
        File[] r9 = r8.listFiles(new AnonymousClass1());
        Long r0 = null;
        if (r9 != null) goto L5;
    L17:
        return r0;
    L5:
        if (r9.length == 0) goto L17;
        int r1 = r9.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L17;
        long r3 = Long.valueOf(r9[r2].getName()).longValue();     // Catch: Exception -> L18
        if (r0 != null) goto L14;
    L12:
        r0 = Long.valueOf(r3);
        goto L16
    L14:
        if (r3 > r0.longValue()) goto L12;
    L16:
        r2 = r2 + 1;
        goto L8
    }

    public static List<Long> b(File r5) {
        File[] r6 = r5.listFiles(new AnonymousClass2());
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.length == 0) goto L20;
        ArrayList r0 = new ArrayList();
        int r1 = r6.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L12;
        r0.add(Long.valueOf(Long.valueOf(r6[r2].getName()).longValue()));     // Catch: Exception -> L15
    L11:
        r2 = r2 + 1;
        goto L8
    L12:
        return r0;
    L20:
        return null;
    }
}
