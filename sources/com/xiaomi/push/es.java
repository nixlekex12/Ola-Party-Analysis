package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public class es {
    private static int a = Integer.MAX_VALUE;

    static {
    }

    public static void a(ep r1, byte r2) {
        a(r1, r2, a);
    }

    public static void a(ep r3, byte r4, int r5) {
        if (r5 <= 0) goto L37;
        int r0 = 0;
        switch(r4) {
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L56;
            case 6: goto L31;
            case 7: goto L56;
            case 8: goto L30;
            case 9: goto L56;
            case 10: goto L29;
            case 11: goto L28;
            case 12: goto L21;
            case 13: goto L16;
            case 14: goto L11;
            case 15: goto L6;
            default: goto L56;
        };
    L6:
        en r6 = r3.mo568a();
    L8:
        if (r0 >= r6.f596a) goto L10;
        a(r3, r6.a, r5 - 1);
        r0 = r0 + 1;
        goto L8
    L10:
        r3.i();
        return;
    L11:
        et r7 = r3.mo570a();
    L13:
        if (r0 >= r7.f598a) goto L15;
        a(r3, r7.a, r5 - 1);
        r0 = r0 + 1;
        goto L13
    L15:
        r3.j();
        return;
    L16:
        eo r8 = r3.mo569a();
    L18:
        if (r0 >= r8.f597a) goto L20;
        int r2 = r5 - 1;
        a(r3, r8.a, r2);
        a(r3, r8.b, r2);
        r0 = r0 + 1;
        goto L18
    L20:
        r3.h();
        return;
    L21:
        r3.mo571a();
    L22:
        byte r9 = r3.mo567a().a;
        if (r9 == 0) goto L24;
        a(r3, r9, r5 - 1);     // Catch: Throwable -> L38
        r3.g();
    L38:
        th = move-exception;
        throw th;
    L24:
        r3.f();
        return;
    L28:
        r3.mo573a();
        return;
    L29:
        r3.mo566a();
        return;
    L30:
        r3.mo565a();
        return;
    L31:
        r3.mo574a();
        return;
    L32:
        r3.mo564a();
        return;
    L33:
        r3.a();
        return;
    L34:
        r3.mo577a();
        return;
    L56:
        return;
    L37:
        throw new ej("Maximum skip depth exceeded");
    }
}
