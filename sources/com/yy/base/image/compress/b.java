package com.yy.base.image.compress;

import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes5.dex */
class b {
    static int a() {
        return d1.l("compress_quality", 80);
    }

    static int b() {
        int r0 = d1.l("luban_compress_ignoreby_size", 100);
        if (r0 > 0) goto L6;
        return 100;
    L6:
        return r0;
    }

    static Luban.Builder.ForceCompressFormat[] c() {
        if (d() == true) goto L7;
        return null;
    L7:
        return new Luban.Builder.ForceCompressFormat[]{Luban.Builder.ForceCompressFormat.HEIF};
    }

    private static boolean d() {
        return d1.g("heic_local_conver_switch", true);
    }
}
