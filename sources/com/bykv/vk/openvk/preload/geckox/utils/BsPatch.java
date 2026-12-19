package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public class BsPatch {
    static {
        com.yy.hiyo.aab.aop.a.d("geckox_bspatch");
    }

    public static void a(File r3, File r4, File r5, String r6) throws Exception {
        if (r3.exists() == false) goto L14;
        if (r4.exists() == false) goto L12;
        r5.mkdirs();
        File r0 = new File(r5, r6);
        r0.delete();
        int r7 = patch(r3.getAbsolutePath(), r0.getAbsolutePath(), r4.getAbsolutePath());
        if (r7 != 0) goto L10;
        return;
    L10:
        throw new RuntimeException("patch merged failed, code：" + r7 + " full:" + r3.getAbsolutePath() + " patch:" + r4.getAbsolutePath() + " dest:" + r0.getAbsolutePath());
    L12:
        throw new FileNotFoundException("patch package not exist：" + r4.getAbsolutePath());
    L14:
        throw new FileNotFoundException("full package not exist：" + r3.getAbsolutePath());
    }

    private static native int patch(String r0, String r1, String r2) throws Exception;
}
