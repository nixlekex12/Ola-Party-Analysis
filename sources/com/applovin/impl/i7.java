package com.applovin.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
final class i7 {
    private static final byte[] h = null;
    private static final byte[] i = null;
    private static final byte[] j = null;
    private final Paint a;
    private final Paint b;
    private final Canvas c;
    private final b d;
    private final a e;
    private final h f;
    private Bitmap g;

    private static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int r1, int[] r2, int[] r3, int[] r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    private static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int r1, int r2, int r3, int r4, int r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }
    }

    private static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int r1, boolean r2, byte[] r3, byte[] r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    private static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray d;

        public d(int r1, int r2, int r3, SparseArray r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    private static final class e {
        public final int a;
        public final int b;

        public e(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray k;

        public f(int r1, boolean r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, SparseArray r11) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
            this.k = r11;
        }

        public void a(f r5) {
            SparseArray r6 = r5.k;
            int r0 = 0;
        L4:
            if (r0 >= r6.size()) goto L6;
            this.k.put(r6.keyAt(r0), (g) r6.valueAt(r0));
            r0 = r0 + 1;
            goto L4
        }
    }

    private static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int r1, int r2, int r3, int r4, int r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }
    }

    private static final class h {
        public final int a;
        public final int b;
        public final SparseArray c;
        public final SparseArray d;
        public final SparseArray e;
        public final SparseArray f;
        public final SparseArray g;
        public b h;
        public d i;

        public h(int r1, int r2) {
            this.a = r1;
            this.b = r2;
            this.c = new SparseArray();
            this.d = new SparseArray();
            this.e = new SparseArray();
            this.f = new SparseArray();
            this.g = new SparseArray();
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    static {
        h = new byte[]{0, 7, 8, 15};
        i = new byte[]{0, 119, -120, -1};
        j = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public i7(int r9, int r10) {
        Paint r0 = new Paint();
        this.a = r0;
        r0.setStyle(Paint.Style.FILL_AND_STROKE);
        r0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        r0.setPathEffect(null);
        Paint r1 = new Paint();
        this.b = r1;
        r1.setStyle(Paint.Style.FILL);
        r1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        r1.setPathEffect(null);
        this.c = new Canvas();
        this.d = new b(719, 575, 0, 719, 0, 575);
        this.e = new a(0, a(), b(), c());
        this.f = new h(r9, r10);
    }

    private static int a(int r0, int r1, int r2, int r3) {
        return (((r0 << 24) | (r1 << 16)) | (r2 << 8)) | r3;
    }

    private static int a(xg r13, int[] r14, byte[] r15, int r16, int r17, Paint r18, Canvas r19) {
        int r10 = r16;
        boolean r2 = false;
    L3:
        int r4 = r13.a(2);
        if (r4 == 0) goto L8;
    L6:
        int r12 = 1;
    L25:
        if (r12 == 0) goto L30;
        if (r18 == null) goto L30;
        if (r15 == null) goto L29;
        r4 = r15[r4];
    L29:
        r18.setColor(r14[r4]);
        r19.drawRect(r10, r17, r10 + r12, r17 + 1, r18);
    L30:
        r10 = r10 + r12;
        if (r2 == true) goto L32;
        r2 = r2;
        goto L3
    L32:
        return r10;
    L8:
        if (r13.f() == false) goto L12;
        int r5 = r13.a(3) + 3;
    L10:
        r2 = r2;
        r12 = r5;
        r4 = r13.a(2);
        goto L25
    L12:
        if (r13.f() == false) goto L14;
        r4 = 0;
        goto L6
    L14:
        int r6 = r13.a(2);
        if (r6 == 0) goto L23;
        if (r6 == 1) goto L22;
        if (r6 == 2) goto L21;
        if (r6 == 3) goto L20;
        r2 = r2;
        r4 = 0;
    L24:
        r12 = 0;
        goto L25
    L20:
        r5 = r13.a(8) + 29;
        goto L10
    L21:
        r5 = r13.a(4) + 12;
        goto L10
    L22:
        r2 = r2;
        r4 = 0;
        r12 = 2;
        goto L25
    L23:
        r4 = 0;
        r2 = true;
        goto L24
    }

    private static a a(xg r24, int r25) {
        int r1 = 8;
        int r2 = r24.a(8);
        r24.d(8);
        int r3 = 2;
        int r4 = r25 - 2;
        int[] r5 = a();
        int[] r6 = b();
        int[] r7 = c();
    L3:
        if (r4 <= 0) goto L20;
        int r8 = r24.a(r1);
        int r9 = r24.a(r1);
        if ((r9 & TJ.FLAG_FORCESSE3) == 0) goto L8;
        int[] r10 = r5;
    L12:
        if ((r9 & 1) == 0) goto L14;
        int r11 = r24.a(r1);
        int r12 = r24.a(r1);
        int r13 = r24.a(r1);
        int r14 = r24.a(r1);
        int r15 = r4 - 6;
    L16:
        if (r11 != 0) goto L18;
        r12 = 0;
        r13 = 0;
        r14 = 255;
    L18:
        double r16 = r11;
        double r17 = r12 - 128;
        double r18 = r13 - 128;
        r10[r8] = a((byte) (255 - (r14 & 255)), yp.a((int) (r16 + (1.402d * r17)), 0, 255), yp.a((int) ((r16 - (0.34414d * r18)) - (r17 * 0.71414d)), 0, 255), yp.a((int) (r16 + (r18 * 1.772d)), 0, 255));
        r4 = r15;
        r2 = r2;
        r1 = 8;
        r3 = 2;
        goto L3
    L14:
        int r19 = r24.a(6) << r3;
        int r110 = r24.a(4) << 4;
        r13 = r24.a(4) << 4;
        r15 = r4 - 4;
        r14 = r24.a(r3) << 6;
        r11 = r19;
        r12 = r110;
        goto L16
    L8:
        if ((r9 & 64) == 0) goto L10;
        r10 = r6;
        goto L12
    L10:
        r10 = r7;
        goto L12
    L20:
        return new a(r2, r5, r6, r7);
    }

    private static b a(xg r9) {
        r9.d(4);
        boolean r0 = r9.f();
        r9.d(3);
        int r3 = r9.a(16);
        int r4 = r9.a(16);
        if (r0 == false) goto L5;
        int r1 = r9.a(16);
        int r2 = r9.a(16);
        int r5 = r9.a(16);
        int r8 = r9.a(16);
        int r6 = r2;
        int r7 = r5;
        int r10 = r1;
    L7:
        return new b(r3, r4, r10, r6, r7, r8);
    L5:
        r6 = r3;
        r8 = r4;
        r10 = 0;
        r7 = 0;
        goto L7
    }

    private static void a(c r7, a r8, int r9, int r10, int r11, Paint r12, Canvas r13) {
        if (r9 != 3) goto L6;
        int[] r14 = r8.d;
    L9:
        int[] r1 = r14;
        a(r7.c, r1, r9, r10, r11, r12, r13);
        a(r7.d, r1, r9, r10, r11 + 1, r12, r13);
        return;
    L6:
        if (r9 != 2) goto L8;
        r14 = r8.c;
        goto L9
    L8:
        r14 = r8.b;
        goto L9
    }

    private static void a(xg r6, h r7) {
        int r0 = r6.a(8);
        int r2 = r6.a(16);
        int r1 = r6.a(16);
        int r3 = r6.d() + r1;
        if ((r1 * 8) <= r6.b()) goto L6;
        kc.d("DvbParser", "Data field length exceeds limit");
        r6.d(r6.b());
        return;
    L6:
        switch(r0) {
            case 16: goto L36;
            case 17: goto L26;
            case 18: goto L19;
            case 19: goto L12;
            case 20: goto L9;
            default: goto L44;
        };
    L26:
        d r4 = r7.i;
        if (r2 != r7.a) goto L44;
        if (r4 == null) goto L44;
        f r5 = c(r6, r1);
        if (r4.c != 0) goto L34;
        f r8 = (f) r7.c.get(r5.a);
        if (r8 == null) goto L34;
        r5.a(r8);
    L34:
        r7.c.put(r5.a, r5);
    L44:
        r6.e(r3 - r6.d());
        return;
    L9:
        if (r2 != r7.a) goto L44;
        r7.h = a(r6);
        goto L44
    L12:
        if (r2 != r7.a) goto L16;
        c r9 = b(r6);
        SparseArray r10 = r7.e;
        c r11 = r9;
    L14:
        int r12 = r11.a;
        Object r13 = r11;
    L22:
        r10.put(r12, r13);
        goto L44
    L16:
        if (r2 != r7.b) goto L44;
        c r14 = b(r6);
        r10 = r7.g;
        r11 = r14;
        goto L14
    L19:
        if (r2 != r7.a) goto L24;
        a r15 = a(r6, r1);
        r10 = r7.d;
        a r16 = r15;
    L21:
        r12 = r16.a;
        r13 = r16;
        goto L22
    L24:
        if (r2 != r7.b) goto L44;
        a r17 = a(r6, r1);
        r10 = r7.f;
        r16 = r17;
        goto L21
    L36:
        if (r2 != r7.a) goto L44;
        d r18 = r7.i;
        d r19 = b(r6, r1);
        if (r19.c == 0) goto L40;
        r7.i = r19;
        r7.c.clear();
        r7.d.clear();
        r7.e.clear();
        goto L44
    L40:
        if (r18 == null) goto L44;
        if (r18.b == r19.b) goto L44;
        r7.i = r19;
        goto L44
    }

    private static void a(byte[] r14, int[] r15, int r16, int r17, int r18, Paint r19, Canvas r20) {
        xg r8 = new xg(r14);
        int r4 = r17;
        int r10 = r18;
        byte[] r11 = null;
        byte[] r12 = null;
        byte[] r13 = null;
    L4:
        if (r8.b() == 0) goto L36;
        int r2 = r8.a(8);
        if (r2 != 240) goto L8;
        r10 = r10 + 2;
        r4 = r17;
        goto L4
    L8:
        switch(r2) {
            case 16: goto L23;
            case 17: goto L16;
            case 18: goto L15;
            default: goto L10;
        };
    L15:
        r4 = c(r8, r15, null, r4, r10, r19, r20);
        goto L4
    L16:
        if (r16 != 3) goto L20;
        if (r12 != null) goto L19;
        byte[] r3 = j;
    L21:
        r4 = b(r8, r15, r3, r4, r10, r19, r20);
    L22:
        r8.c();
        goto L4
    L19:
        r3 = r12;
        goto L21
    L20:
        r3 = null;
        goto L21
    L23:
        if (r16 != 3) goto L29;
        if (r11 != null) goto L27;
        byte[] r1 = i;
    L26:
        byte[] r5 = r1;
    L34:
        r4 = a(r8, r15, r5, r4, r10, r19, r20);
        goto L22
    L27:
        r5 = r11;
        goto L34
    L29:
        if (r16 != 2) goto L33;
        if (r13 != null) goto L32;
        r1 = h;
        goto L26
    L32:
        r5 = r13;
        goto L34
    L33:
        r5 = null;
        goto L34
    L10:
        switch(r2) {
            case 32: goto L14;
            case 33: goto L13;
            case 34: goto L12;
            default: goto L4;
        };
    L12:
        r12 = a(16, 8, r8);
        goto L4
    L13:
        r11 = a(4, 8, r8);
        goto L4
    L14:
        r13 = a(4, 4, r8);
        goto L4
    }

    private static byte[] a(int r3, int r4, xg r5) {
        byte[] r0 = new byte[r3];
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r0[r1] = (byte) r5.a(r4);
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    private static int[] a() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int b(xg r13, int[] r14, byte[] r15, int r16, int r17, Paint r18, Canvas r19) {
        int r10 = r16;
        boolean r2 = false;
    L3:
        int r4 = r13.a(4);
        if (r4 == 0) goto L8;
    L6:
        int r12 = 1;
    L28:
        if (r12 == 0) goto L33;
        if (r18 == null) goto L33;
        if (r15 == null) goto L32;
        r4 = r15[r4];
    L32:
        r18.setColor(r14[r4]);
        r19.drawRect(r10, r17, r10 + r12, r17 + 1, r18);
    L33:
        r10 = r10 + r12;
        if (r2 == true) goto L35;
        r2 = r2;
        goto L3
    L35:
        return r10;
    L8:
        if (r13.f() == true) goto L15;
        int r3 = r13.a(3);
        if (r3 == 0) goto L12;
        r2 = r2;
        r12 = r3 + 2;
        r4 = 0;
        goto L28
    L12:
        r4 = 0;
        r2 = true;
    L13:
        r12 = 0;
        goto L28
    L15:
        if (r13.f() == true) goto L18;
        int r5 = r13.a(2) + 4;
    L17:
        r4 = r13.a(4);
        r2 = r2;
        r12 = r5;
        goto L28
    L18:
        int r6 = r13.a(2);
        if (r6 == 0) goto L27;
        if (r6 == 1) goto L26;
        if (r6 == 2) goto L25;
        if (r6 == 3) goto L24;
        r2 = r2;
        r4 = 0;
        goto L13
    L24:
        r5 = r13.a(8) + 25;
        goto L17
    L25:
        r5 = r13.a(4) + 9;
        goto L17
    L26:
        r2 = r2;
        r4 = 0;
        r12 = 2;
        goto L28
    L27:
        r4 = 0;
        goto L6
    }

    private static c b(xg r6) {
        int r1 = r6.a(16);
        r6.d(4);
        int r2 = r6.a(2);
        boolean r3 = r6.f();
        r6.d(1);
        byte[] r5 = yp.f;
        if (r2 != 1) goto L5;
        r6.d(r6.a(8) * 16);
    L11:
        byte[] r4 = r5;
    L13:
        return new c(r1, r3, r5, r4);
    L5:
        if (r2 != 0) goto L11;
        int r7 = r6.a(16);
        int r0 = r6.a(16);
        if (r7 <= 0) goto L9;
        r5 = new byte[r7];
        r6.b(r5, 0, r7);
    L9:
        if (r0 <= 0) goto L11;
        r4 = new byte[r0];
        r6.b(r4, 0, r0);
        goto L13
    }

    private static d b(xg r9, int r10) {
        int r1 = r9.a(8);
        int r2 = r9.a(4);
        int r4 = r9.a(2);
        r9.d(2);
        int r11 = r10 - 2;
        SparseArray r3 = new SparseArray();
    L3:
        if (r11 <= 0) goto L6;
        int r5 = r9.a(8);
        r9.d(8);
        r11 = r11 - 6;
        r3.put(r5, new e(r9.a(16), r9.a(16)));
        goto L3
    L6:
        return new d(r1, r2, r4, r3);
    }

    private static int[] b() {
        int[] r1 = new int[16];
        r1[0] = 0;
        int r3 = 1;
    L3:
        if (r3 >= 16) goto L33;
        if (r3 < 8) goto L7;
        int r6 = 127;
        if ((r3 & 1) == 0) goto L22;
        int r4 = 127;
    L24:
        if ((r3 & 2) == 0) goto L26;
        int r7 = 127;
    L28:
        if ((r3 & 4) != 0) goto L31;
        r6 = 0;
    L31:
        r1[r3] = a(255, r4, r7, r6);
    L32:
        r3 = r3 + 1;
        goto L3
    L26:
        r7 = 0;
        goto L28
    L22:
        r4 = 0;
        goto L24
    L7:
        if ((r3 & 1) == 0) goto L9;
        int r5 = 255;
    L11:
        if ((r3 & 2) == 0) goto L13;
        int r8 = 255;
    L15:
        if ((r3 & 4) == 0) goto L17;
        int r9 = 255;
    L18:
        r1[r3] = a(255, r5, r8, r9);
        goto L32
    L17:
        r9 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L15
    L9:
        r5 = 0;
        goto L11
    L33:
        return r1;
    }

    private static int c(xg r13, int[] r14, byte[] r15, int r16, int r17, Paint r18, Canvas r19) {
        int r10 = r16;
        boolean r2 = false;
    L3:
        int r4 = r13.a(8);
        if (r4 == 0) goto L7;
        boolean r11 = r2;
        int r12 = 1;
    L13:
        if (r12 == 0) goto L18;
        if (r18 == null) goto L18;
        if (r15 == null) goto L17;
        r4 = r15[r4];
    L17:
        r18.setColor(r14[r4]);
        r19.drawRect(r10, r17, r10 + r12, r17 + 1, r18);
    L18:
        r10 = r10 + r12;
        if (r11 == true) goto L20;
        r2 = r11;
        goto L3
    L20:
        return r10;
    L7:
        if (r13.f() == true) goto L12;
        int r3 = r13.a(7);
        if (r3 == 0) goto L11;
        r11 = r2;
        r12 = r3;
        r4 = 0;
        goto L13
    L11:
        r4 = 0;
        r11 = true;
        r12 = 0;
        goto L13
    L12:
        r11 = r2;
        r12 = r13.a(7);
        r4 = r13.a(8);
        goto L13
    }

    private static f c(xg r25, int r26) {
        int r3 = r25.a(8);
        r25.d(4);
        boolean r4 = r25.f();
        r25.d(3);
        int r6 = 16;
        int r7 = r25.a(16);
        int r8 = r25.a(16);
        int r9 = r25.a(3);
        int r10 = r25.a(3);
        int r5 = 2;
        r25.d(2);
        int r11 = r25.a(8);
        int r12 = r25.a(8);
        int r13 = r25.a(4);
        int r14 = r25.a(2);
        r25.d(2);
        int r15 = r26 - 10;
        SparseArray r1 = new SparseArray();
    L3:
        if (r15 <= 0) goto L14;
        int r2 = r25.a(r6);
        int r16 = r25.a(r5);
        int r19 = r25.a(r5);
        int r20 = r25.a(12);
        int r24 = r14;
        r25.d(4);
        int r21 = r25.a(12);
        int r17 = r15 - 6;
        if (r16 == 1) goto L11;
        if (r16 == 2) goto L11;
        r15 = r17;
        int r22 = 0;
        int r23 = 0;
    L12:
        r1.put(r2, new g(r16, r19, r20, r21, r22, r23));
        r14 = r24;
        r5 = 2;
        r6 = 16;
    L11:
        r15 = r15 - 8;
        r22 = r25.a(8);
        r23 = r25.a(8);
        goto L12
    L14:
        return new f(r3, r4, r7, r8, r9, r10, r11, r12, r13, r14, r1);
    }

    private static int[] c() {
        int[] r1 = new int[256];
        r1[0] = 0;
        int r3 = 0;
    L3:
        if (r3 >= 256) goto L129;
        int r5 = 255;
        if (r3 < 8) goto L7;
        int r6 = r3 & 136;
        int r7 = 170;
        int r8 = 85;
        if (r6 == 0) goto L104;
        if (r6 == 8) goto L79;
        int r9 = 43;
        if (r6 == 128) goto L54;
        if (r6 != 136) goto L128;
        if ((r3 & 1) == 0) goto L31;
        int r4 = 43;
    L33:
        if ((r3 & 16) == 0) goto L35;
        int r10 = 85;
    L36:
        int r11 = r4 + r10;
        if ((r3 & 2) == 0) goto L39;
        int r12 = 43;
    L41:
        if ((r3 & 32) == 0) goto L43;
        int r13 = 85;
    L44:
        int r14 = r12 + r13;
        if ((r3 & 4) != 0) goto L49;
        r9 = 0;
    L49:
        if ((r3 & 64) != 0) goto L52;
        r8 = 0;
    L52:
        r1[r3] = a(255, r11, r14, r9 + r8);
        goto L128
    L43:
        r13 = 0;
        goto L44
    L39:
        r12 = 0;
        goto L41
    L35:
        r10 = 0;
        goto L36
    L31:
        r4 = 0;
    L128:
        r3 = r3 + 1;
        goto L3
    L54:
        if ((r3 & 1) == 0) goto L56;
        int r15 = 43;
    L57:
        int r16 = r15 + 127;
        if ((r3 & 16) == 0) goto L60;
        int r17 = 85;
    L61:
        int r18 = r16 + r17;
        if ((r3 & 2) == 0) goto L64;
        int r19 = 43;
    L65:
        int r20 = r19 + 127;
        if ((r3 & 32) == 0) goto L68;
        int r110 = 85;
    L69:
        int r21 = r20 + r110;
        if ((r3 & 4) != 0) goto L73;
        r9 = 0;
    L73:
        int r22 = r9 + 127;
        if ((r3 & 64) != 0) goto L77;
        r8 = 0;
    L77:
        r1[r3] = a(255, r18, r21, r22 + r8);
        goto L128
    L68:
        r110 = 0;
        goto L69
    L64:
        r19 = 0;
        goto L65
    L60:
        r17 = 0;
        goto L61
    L56:
        r15 = 0;
        goto L57
    L79:
        if ((r3 & 1) == 0) goto L81;
        int r23 = 85;
    L83:
        if ((r3 & 16) == 0) goto L85;
        int r24 = 170;
    L86:
        int r25 = r23 + r24;
        if ((r3 & 2) == 0) goto L89;
        int r26 = 85;
    L91:
        if ((r3 & 32) == 0) goto L93;
        int r27 = 170;
    L94:
        int r28 = r26 + r27;
        if ((r3 & 4) != 0) goto L99;
        r8 = 0;
    L99:
        if ((r3 & 64) != 0) goto L102;
        r7 = 0;
    L102:
        r1[r3] = a(127, r25, r28, r8 + r7);
        goto L128
    L93:
        r27 = 0;
        goto L94
    L89:
        r26 = 0;
        goto L91
    L85:
        r24 = 0;
        goto L86
    L81:
        r23 = 0;
        goto L83
    L104:
        if ((r3 & 1) == 0) goto L106;
        int r29 = 85;
    L108:
        if ((r3 & 16) == 0) goto L110;
        int r30 = 170;
    L111:
        int r31 = r29 + r30;
        if ((r3 & 2) == 0) goto L114;
        int r32 = 85;
    L116:
        if ((r3 & 32) == 0) goto L118;
        int r33 = 170;
    L119:
        int r34 = r32 + r33;
        if ((r3 & 4) != 0) goto L124;
        r8 = 0;
    L124:
        if ((r3 & 64) != 0) goto L127;
        r7 = 0;
    L127:
        r1[r3] = a(255, r31, r34, r8 + r7);
        goto L128
    L118:
        r33 = 0;
        goto L119
    L114:
        r32 = 0;
        goto L116
    L110:
        r30 = 0;
        goto L111
    L106:
        r29 = 0;
        goto L108
    L7:
        if ((r3 & 1) == 0) goto L9;
        int r35 = 255;
    L11:
        if ((r3 & 2) == 0) goto L13;
        int r36 = 255;
    L15:
        if ((r3 & 4) != 0) goto L18;
        r5 = 0;
    L18:
        r1[r3] = a(63, r35, r36, r5);
        goto L128
    L13:
        r36 = 0;
        goto L15
    L9:
        r35 = 0;
        goto L11
    L129:
        return r1;
    }

    public List a(byte[] r21, int r22) {
        xg r1 = new xg(r21, r22);
    L4:
        if (r1.b() < 48) goto L8;
        if (r1.a(8) != 15) goto L8;
        a(r1, this.f);
    L8:
        h r2 = this.f;
        d r3 = r2.i;
        if (r3 == null) goto L11;
        b r4 = r2.h;
        if (r4 != null) goto L16;
        r4 = this.d;
    L16:
        Bitmap r5 = this.g;
        if (r5 != null) goto L19;
    L22:
        Bitmap r6 = Bitmap.createBitmap(r4.a + 1, r4.b + 1, Bitmap.Config.ARGB_8888);
        this.g = r6;
        this.c.setBitmap(r6);
    L23:
        ArrayList r7 = new ArrayList();
        SparseArray r8 = r3.d;
        int r9 = 0;
    L25:
        if (r9 >= r8.size()) goto L58;
        this.c.save();
        e r10 = (e) r8.valueAt(r9);
        f r11 = (f) this.f.c.get(r8.keyAt(r9));
        int r12 = r10.a + r4.c;
        int r13 = r10.b + r4.e;
        this.c.clipRect(r12, r13, Math.min(r11.c + r12, r4.d), Math.min(r11.d + r13, r4.f));
        a r14 = (a) this.f.d.get(r11.g);
        if (r14 != null) goto L31;
        r14 = (a) this.f.f.get(r11.g);
        if (r14 != null) goto L31;
        r14 = this.e;
    L31:
        SparseArray r15 = r11.k;
        int r16 = 0;
    L33:
        if (r16 >= r15.size()) goto L47;
        int r17 = r15.keyAt(r16);
        g r18 = (g) r15.valueAt(r16);
        c r19 = (c) this.f.e.get(r17);
        if (r19 != null) goto L37;
        c r110 = (c) this.f.g.get(r17);
    L38:
        if (r110 == null) goto L45;
        if (r110.b == false) goto L42;
        Paint r111 = null;
    L43:
        a r112 = r14;
        a(r110, r112, r11.f, r18.c + r12, r13 + r18.d, r111, this.c);
        goto L45
    L42:
        r111 = this.a;
    L45:
        r16 = r16 + 1;
        r15 = r15;
        goto L33
    L37:
        r110 = r19;
        goto L38
    L47:
        if (r11.b == false) goto L56;
        int r113 = r11.f;
        if (r113 != 3) goto L52;
        int r20 = r14.d[r11.h];
    L55:
        this.b.setColor(r20);
        this.c.drawRect(r12, r13, r11.c + r12, r11.d + r13, this.b);
        goto L56
    L52:
        if (r113 != 2) goto L54;
        r20 = r14.c[r11.i];
        goto L55
    L54:
        r20 = r14.b[r11.j];
    L56:
        r7.add(new z4.b().a(Bitmap.createBitmap(this.g, r12, r13, r11.c, r11.d)).b(r12 / r4.a).b(0).a(r13 / r4.b, 0).a(0).d(r11.c / r4.a).a(r11.d / r4.b).a());
        this.c.drawColor(0, PorterDuff.Mode.CLEAR);
        this.c.restore();
        r9 = r9 + 1;
        goto L25
    L58:
        return Collections.unmodifiableList(r7);
    L19:
        if ((r4.a + 1) != r5.getWidth()) goto L22;
        if ((r4.b + 1) == this.g.getHeight()) goto L23;
    L11:
        return Collections.emptyList();
    }

    public void d() {
        this.f.a();
    }
}
