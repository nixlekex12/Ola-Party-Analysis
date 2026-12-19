package com.ycloud.gpuimagefilter.utils;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class t {
    public List<com.ycloud.gpuimagefilter.utils.a> a;

    public static class a {
        public boolean a;
        public int b;

        public a() {
            this.b = -1;
        }
    }

    public t() {
    }

    public a a(long r8) {
        a r0 = new a();
        int r1 = this.a.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r3 = (r2 + r1) / 2;
        if (r8 < this.a.get(r3).a) goto L6;
        r2 = r3 + 1;
        goto L3
    L6:
        r1 = r3;
        goto L3
    L8:
        r0.b = r2;
        if (r2 < this.a.size()) goto L11;
    L13:
        int r4 = r0.b;
        if (r4 > 0) goto L16;
    L18:
        return r0;
    L16:
        if (Math.abs(this.a.get(r4 - 1).a - r8) >= 40) goto L18;
        r0.a = true;
        r0.b--;
        goto L18
    L11:
        if (Math.abs(this.a.get(r0.b).a - r8) >= 40) goto L13;
        r0.a = true;
        goto L18
    }
}
