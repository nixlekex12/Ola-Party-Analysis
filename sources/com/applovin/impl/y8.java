package com.applovin.impl;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y8 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final a k;
    private final we l;

    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] r1, long[] r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private y8(int r1, int r2, int r3, int r4, int r5, int r6, int r7, long r8, a r10, we r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = b(r5);
        this.g = r6;
        this.h = r7;
        this.i = a(r7);
        this.j = r8;
        this.k = r10;
        this.l = r11;
    }

    public y8(byte[] r2, int r3) {
        xg r0 = new xg(r2);
        r0.c(r3 * 8);
        this.a = r0.a(16);
        this.b = r0.a(16);
        this.c = r0.a(24);
        this.d = r0.a(24);
        int r4 = r0.a(20);
        this.e = r4;
        this.f = b(r4);
        this.g = r0.a(3) + 1;
        int r5 = r0.a(5) + 1;
        this.h = r5;
        this.i = a(r5);
        this.j = r0.b(36);
        this.k = null;
        this.l = null;
    }

    private static int a(int r1) {
        if (r1 != 8) goto L5;
        return 1;
    L5:
        if (r1 != 12) goto L7;
        return 2;
    L7:
        if (r1 != 16) goto L9;
        return 4;
    L9:
        if (r1 != 20) goto L11;
        return 5;
    L11:
        if (r1 == 24) goto L14;
        return -1;
    L14:
        return 6;
    }

    private static we a(List r8, List r9) {
        if (r8.isEmpty() == true) goto L5;
    L7:
        ArrayList r0 = new ArrayList();
        int r3 = 0;
    L9:
        if (r3 >= r8.size()) goto L15;
        String r4 = (String) r8.get(r3);
        String[] r5 = yp.b(r4, ContainerUtils.KEY_VALUE_DELIMITER);
        if (r5.length == 2) goto L13;
        kc.d("FlacStreamMetadata", "Failed to parse Vorbis comment: " + r4);
    L14:
        r3 = r3 + 1;
        goto L9
    L13:
        r0.add(new er(r5[0], r5[1]));
        goto L14
    L15:
        r0.addAll(r9);
        if (r0.isEmpty() == false) goto L19;
        return null;
    L19:
        return new we(r0);
    L5:
        if (r9.isEmpty() == false) goto L7;
        return null;
    }

    private static int b(int r0) {
        switch(r0) {
            case 8000: goto L25;
            case 16000: goto L23;
            case 22050: goto L21;
            case 24000: goto L19;
            case 32000: goto L17;
            case 44100: goto L15;
            case 48000: goto L13;
            case 88200: goto L11;
            case 96000: goto L9;
            case 176400: goto L7;
            case 192000: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 3;
    L7:
        return 2;
    L9:
        return 11;
    L11:
        return 1;
    L13:
        return 10;
    L15:
        return 9;
    L17:
        return 8;
    L19:
        return 7;
    L21:
        return 6;
    L23:
        return 5;
    L25:
        return 4;
    }

    public long a() {
        int r0 = this.d;
        if (r0 <= 0) goto L6;
        long r1 = (((long) r0) + ((long) this.c)) / 2;
        long r2 = 1;
    L12:
        return r1 + r2;
    L6:
        int r3 = this.a;
        if (r3 != this.b) goto L10;
        if (r3 <= 0) goto L10;
        long r4 = r3;
    L11:
        r1 = ((r4 * ((long) this.g)) * ((long) this.h)) / 8;
        r2 = 64;
    L10:
        r4 = 4096;
        goto L11
    }

    public long a(long r9) {
        return yp.b((r9 * ((long) this.e)) / 1000000, 0, this.j - 1);
    }

    public d9 a(byte[] r4, we r5) {
        r4[4] = -128;
        int r0 = this.d;
        if (r0 > 0) goto L6;
        r0 = -1;
    L6:
        we r6 = a(r5);
        return new d9.b().f("audio/flac").i(r0).c(this.g).n(this.e).a(Collections.singletonList(r4)).a(r6).a();
    }

    public we a(we r2) {
        we r0 = this.l;
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0.a(r2);
    }

    public y8 a(a r14) {
        return new y8(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r14, this.l);
    }

    public y8 a(List r13) {
        we r11 = a(a(Collections.emptyList(), r13));
        return new y8(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, r11);
    }

    public long b() {
        long r0 = this.j;
        if (r0 != 0) goto L6;
        return -9223372036854775807L;
    L6:
        return (r0 * 1000000) / ((long) this.e);
    }

    public y8 b(List r13) {
        we r11 = a(a(r13, Collections.emptyList()));
        return new y8(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, r11);
    }
}
