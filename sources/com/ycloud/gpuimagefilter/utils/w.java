package com.ycloud.gpuimagefilter.utils;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class w {
    public List<a> a;

    public static class a {
        public long a;
        public byte[] b;
        public int c;
        public int d;
        public int e;

        public a() {
        }
    }

    public static class b {
        public boolean a;
        public int b;

        public b() {
            this.b = -1;
        }
    }

    public w() {
    }

    public b a(long r10, int r12) {
        b r0 = new b();
        int r1 = this.a.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r3 = (r2 + r1) / 2;
        if (r10 < this.a.get(r3).a) goto L6;
        r2 = r3 + 1;
        goto L3
    L6:
        r1 = r3;
        goto L3
    L8:
        r0.b = r2;
        long r4 = 2147483647L;
        long r5 = Long.MAX_VALUE;
        if (r2 >= this.a.size()) goto L11;
        r5 = Math.abs(this.a.get(r0.b).a - r10);
    L11:
        int r6 = r0.b;
        if (r6 <= 0) goto L15;
        r4 = Math.abs(this.a.get(r6 - 1).a - r10);
    L15:
        if (Math.min(r4, r5) >= r12) goto L19;
        r0.a = true;
        if (r4 >= r5) goto L19;
        r0.b--;
    L19:
        return r0;
    }
}
