package com.bumptech.glide.load.resource.gif.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.m;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d implements GifDecoder {
    private static final String u = "d";

    @ColorInt
    private int[] a;

    @ColorInt
    private final int[] b;
    private final GifDecoder.a c;
    private ByteBuffer d;
    private byte[] e;
    private short[] f;
    private byte[] g;
    private byte[] h;
    private byte[] i;

    @ColorInt
    private int[] j;
    private int k;
    private b l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;

    @Nullable
    private Boolean s;

    @NonNull
    private Bitmap.Config t;

    static {
    }

    public d(@NonNull GifDecoder.a r2) {
        this.b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.c = r2;
        this.l = new b();
    }

    public d(@NonNull GifDecoder.a r1, b r2, ByteBuffer r3, int r4) {
        this(r1);
        p(r2, r3, r4);
    }

    @ColorInt
    private int h(int r10, int r11, int r12) {
        int r1 = r10;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r1 >= (this.p + r10)) goto L12;
        byte[] r7 = this.i;
        if (r1 >= r7.length) goto L12;
        if (r1 >= r11) goto L12;
        int r8 = r7[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r9 = this.a[r8];
        if (r9 == 0) goto L11;
        r2 = r2 + ((r9 >> 24) & 255);
        r3 = r3 + ((r9 >> 16) & 255);
        r4 = r4 + ((r9 >> 8) & 255);
        r5 = r5 + (r9 & 255);
        r6 = r6 + 1;
    L11:
        r1 = r1 + 1;
    L12:
        int r13 = r10 + r12;
        int r14 = r13;
    L14:
        if (r14 >= (this.p + r13)) goto L22;
        byte[] r15 = this.i;
        if (r14 >= r15.length) goto L22;
        if (r14 >= r11) goto L22;
        int r16 = r15[r14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r17 = this.a[r16];
        if (r17 == 0) goto L21;
        r2 = r2 + ((r17 >> 24) & 255);
        r3 = r3 + ((r17 >> 16) & 255);
        r4 = r4 + ((r17 >> 8) & 255);
        r5 = r5 + (r17 & 255);
        r6 = r6 + 1;
    L21:
        r14 = r14 + 1;
    L22:
        if (r6 != 0) goto L25;
        return 0;
    L25:
        return ((((r2 / r6) << 24) | ((r3 / r6) << 16)) | ((r4 / r6) << 8)) | (r5 / r6);
    }

    private void i(a r24) {
        int[] r2 = this.j;
        int r3 = r24.d;
        int r4 = this.p;
        int r5 = r3 / r4;
        int r6 = r24.b / r4;
        int r7 = r24.c / r4;
        int r8 = r24.a / r4;
        if (this.k != 0) goto L5;
        boolean r9 = true;
    L6:
        int r11 = this.r;
        int r12 = this.q;
        byte[] r13 = this.i;
        int[] r14 = this.a;
        Boolean r15 = this.s;
        int r16 = 8;
        int r10 = 0;
        int r17 = 0;
        int r18 = 1;
    L7:
        Boolean r19 = r15;
        if (r10 >= r5) goto L60;
        if (r24.e == true) goto L12;
        int r21 = r5;
        int r20 = r17;
        r17 = r10;
    L26:
        int r110 = r17 + r6;
        if (r4 != 1) goto L29;
        boolean r111 = true;
    L30:
        if (r110 >= r12) goto L56;
        int r112 = r110 * r11;
        int r22 = r112 + r8;
        int r113 = r22 + r7;
        int r114 = r112 + r11;
        if (r114 >= r113) goto L34;
        r113 = r114;
    L34:
        int r23 = r20;
        int r115 = (r10 * r4) * r24.c;
        if (r111 == false) goto L46;
        int r25 = r22;
    L37:
        int r116 = r6;
        if (r25 >= r113) goto L57;
        int r26 = r14[r13[r115] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r26 == 0) goto L42;
        r2[r25] = r26;
    L45:
        r115 = r115 + r4;
        r25 = r25 + 1;
        r6 = r116;
        goto L37
    L42:
        if (r9 == false) goto L45;
        if (r19 != null) goto L45;
        r19 = Boolean.TRUE;
    L57:
        int r27 = r7;
    L58:
        r15 = r19;
        r10 = r10 + 1;
        r6 = r116;
        r7 = r27;
        r5 = r21;
        r17 = r23;
        goto L7
    L46:
        r116 = r6;
        int r28 = ((r113 - r22) * r4) + r115;
        int r29 = r22;
    L47:
        r27 = r7;
        if (r29 >= r113) goto L58;
        int r30 = h(r115, r28, r24.c);
        if (r30 == 0) goto L52;
        r2[r29] = r30;
    L55:
        r115 = r115 + r4;
        r29 = r29 + 1;
        r7 = r27;
        goto L47
    L52:
        if (r9 == false) goto L55;
        if (r19 != null) goto L55;
        r19 = Boolean.TRUE;
        goto L55
    L56:
        r23 = r20;
        r116 = r6;
        goto L57
    L29:
        r111 = false;
        goto L30
    L12:
        if (r17 < r5) goto L23;
        r21 = r5;
        int r31 = r18 + 1;
        if (r31 != 2) goto L16;
        r18 = r31;
        r17 = 4;
    L24:
        r20 = r17 + r16;
        goto L26
    L16:
        if (r31 == 3) goto L21;
        r18 = r31;
        if (r31 != 4) goto L24;
        r17 = 1;
        r16 = 2;
        goto L24
    L21:
        r18 = r31;
        r17 = 2;
        r16 = 4;
        goto L24
    L23:
        r21 = r5;
        goto L24
    L60:
        if (this.s != null) goto L78;
        if (r19 != null) goto L63;
        boolean r32 = false;
    L64:
        this.s = Boolean.valueOf(r32);
        return;
    L63:
        r32 = r19.booleanValue();
        goto L64
    L78:
        return;
    L5:
        r9 = false;
        goto L6
    }

    private void j(a r19) {
        a r1 = r19;
        int[] r2 = this.j;
        int r3 = r1.d;
        int r4 = r1.b;
        int r5 = r1.c;
        int r6 = r1.a;
        if (this.k != 0) goto L5;
        boolean r7 = true;
    L6:
        int r10 = this.r;
        byte[] r11 = this.i;
        int[] r12 = this.a;
        int r14 = 0;
        byte r15 = -1;
    L7:
        if (r14 >= r3) goto L21;
        int r16 = (r14 + r4) * r10;
        int r17 = r16 + r6;
        int r8 = r17 + r5;
        int r9 = r16 + r10;
        if (r9 >= r8) goto L11;
        r8 = r9;
    L11:
        int r13 = r1.c * r14;
        int r18 = r17;
    L12:
        if (r18 >= r8) goto L20;
        byte r20 = r11[r13];
        int r110 = r3;
        int r21 = r20 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r21 == r15) goto L19;
        int r22 = r12[r21];
        if (r22 == 0) goto L18;
        r2[r18] = r22;
        goto L19
    L18:
        r15 = r20;
    L19:
        r13 = r13 + 1;
        r18 = r18 + 1;
        r3 = r110;
        goto L12
    L20:
        r14 = r14 + 1;
        r1 = r19;
        goto L7
    L21:
        Boolean r23 = this.s;
        if (r23 == null) goto L26;
        if (r23.booleanValue() == false) goto L26;
    L30:
        boolean r24 = true;
    L32:
        this.s = Boolean.valueOf(r24);
        return;
    L26:
        if (this.s != null) goto L31;
        if (r7 == false) goto L31;
        if (r15 != (-1)) goto L30;
    L31:
        r24 = false;
        goto L32
    L5:
        r7 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void k(a r29) {
        d this = this;
        if (r29 == null) goto L5;
        this.d.position(r29.j);
    L5:
        if (r29 != null) goto L7;
        b r1 = this.l;
        int r2 = r1.f;
        int r3 = r1.g;
    L8:
        int r4 = r2 * r3;
        byte[] r5 = this.i;
        if (r5 != null) goto L11;
    L12:
        this.i = this.c.a(r4);
    L13:
        byte[] r6 = this.i;
        if (this.f != null) goto L16;
        this.f = new short[4096];
    L16:
        short[] r7 = this.f;
        if (this.g != null) goto L19;
        this.g = new byte[4096];
    L19:
        byte[] r8 = this.g;
        if (this.h != null) goto L22;
        this.h = new byte[4097];
    L22:
        byte[] r9 = this.h;
        int r10 = o();
        int r11 = 1 << r10;
        int r12 = r11 + 1;
        int r13 = r11 + 2;
        int r14 = r10 + 1;
        int r15 = (1 << r14) - 1;
        int r16 = 0;
        int r17 = 0;
    L23:
        if (r17 >= r11) goto L25;
        r7[r17] = 0;
        r8[r17] = (byte) r17;
        r17 = r17 + 1;
        goto L23
    L25:
        byte[] r18 = this.e;
        int r23 = r14;
        int r21 = r13;
        int r22 = r15;
        int r19 = 0;
        int r110 = 0;
        int r111 = 0;
        int r112 = 0;
        int r20 = 0;
        int r24 = -1;
        int r25 = 0;
        int r26 = 0;
    L26:
        if (r16 >= r4) goto L59;
        if (r19 != 0) goto L32;
        r19 = n();
        if (r19 <= 0) goto L30;
        r110 = 0;
        goto L32
    L30:
        this.o = 3;
    L32:
        r112 = r112 + ((r18[r110] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r111);
        r110 = r110 + 1;
        r19 = r19 - 1;
        int r27 = r111 + 8;
        r21 = r21;
        r23 = r23;
        r24 = r24;
        r14 = r14;
        r25 = r25;
    L33:
        if (r27 < r23) goto L58;
        int r28 = r13;
        int r113 = r112 & r22;
        r112 = r112 >> r23;
        r27 = r27 - r23;
        if (r113 == r11) goto L36;
        if (r113 == r12) goto L38;
        if (r24 == (-1)) goto L41;
        if (r113 < r21) goto L44;
        r9[r26] = (byte) r25;
        r26 = r26 + 1;
        short r30 = r24;
    L45:
        if (r30 < r11) goto L47;
        r9[r26] = r8[r30];
        r26 = r26 + 1;
        r30 = r7[r30];
        goto L45
    L47:
        r25 = r8[r30] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte r31 = (byte) r25;
        r6[r20] = r31;
    L48:
        r20 = r20 + 1;
        r16 = r16 + 1;
        if (r26 <= 0) goto L51;
        r26 = r26 - 1;
        r6[r20] = r9[r26];
        goto L48
    L51:
        byte[] r210 = r9;
        if (r21 >= 4096) goto L57;
        r7[r21] = (short) r24;
        r8[r21] = r31;
        r21 = r21 + 1;
        if ((r21 & r22) != 0) goto L57;
        if (r21 >= 4096) goto L57;
        r23 = r23 + 1;
        r22 = r22 + r21;
    L57:
        r24 = r113;
        r13 = r28;
        r27 = r27;
        r9 = r210;
        goto L33
    L44:
        r30 = r113;
        goto L45
    L41:
        r6[r20] = r8[r113];
        r20 = r20 + 1;
        r16 = r16 + 1;
        r24 = r113;
        r25 = r24;
        r13 = r28;
        r27 = r27;
        goto L33
    L38:
        r111 = r27;
        r13 = r28;
        goto L26
    L36:
        r22 = r15;
        r23 = r14;
        r21 = r28;
        r13 = r21;
        r24 = -1;
        goto L33
    L58:
        r111 = r27;
    L59:
        Arrays.fill(r6, r20, r4, (byte) 0);
        return;
    L11:
        if (r5.length >= r4) goto L13;
    L7:
        r2 = r29.c;
        r3 = r29.d;
        goto L8
    }

    private Bitmap m() {
        Boolean r0 = this.s;
        if (r0 != null) goto L5;
    L8:
        Bitmap.Config r1 = Bitmap.Config.ARGB_8888;
    L9:
        Bitmap r2 = this.c.b(this.r, this.q, r1);
        r2.setHasAlpha(true);
        return r2;
    L5:
        if (r0.booleanValue() == true) goto L8;
        r1 = this.t;
        goto L9
    }

    private int n() {
        int r0 = o();
        if (r0 > 0) goto L5;
        return r0;
    L5:
        ByteBuffer r1 = this.d;
        r1.get(this.e, 0, Math.min(r0, r1.remaining()));
        return r0;
    }

    private int o() {
        return this.d.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private Bitmap q(a r10, a r11) {
        int[] r8 = this.j;
        int r0 = 0;
        if (r11 != null) goto L9;
        Bitmap r1 = this.m;
        if (r1 == null) goto L7;
        this.c.c(r1);
    L7:
        this.m = null;
        Arrays.fill(r8, 0);
    L9:
        if (r11 != null) goto L11;
    L15:
        if (r11 == null) goto L38;
        int r2 = r11.g;
        if (r2 <= 0) goto L38;
        if (r2 == 2) goto L21;
        if (r2 != 3) goto L38;
        Bitmap r3 = this.m;
        if (r3 == null) goto L38;
        int r6 = this.r;
        r3.getPixels(r8, 0, r6, 0, 0, r6, this.q);
        goto L38
    L21:
        if (r10.f == true) goto L28;
        b r4 = this.l;
        int r5 = r4.l;
        if (r10.k != null) goto L25;
    L27:
        r0 = r5;
        goto L28
    L25:
        if (r4.j != r10.h) goto L27;
    L28:
        int r7 = r11.d;
        int r9 = this.p;
        int r12 = r7 / r9;
        int r13 = r11.b / r9;
        int r14 = r11.c / r9;
        int r15 = r11.a / r9;
        int r16 = this.r;
        int r17 = (r13 * r16) + r15;
        int r18 = (r12 * r16) + r17;
    L29:
        if (r17 >= r18) goto L38;
        int r19 = r17 + r14;
        int r20 = r17;
    L31:
        if (r20 >= r19) goto L33;
        r8[r20] = r0;
        r20 = r20 + 1;
        goto L31
    L33:
        r17 = r17 + this.r;
    L38:
        k(r10);
        if (r10.e == false) goto L41;
    L44:
        i(r10);
    L46:
        if (this.n == false) goto L54;
        int r110 = r10.g;
        if (r110 == 0) goto L51;
        if (r110 != 1) goto L54;
    L51:
        if (this.m != null) goto L53;
        this.m = m();
    L53:
        Bitmap r21 = this.m;
        int r22 = this.r;
        r21.setPixels(r8, 0, r22, 0, 0, r22, this.q);
    L54:
        Bitmap r111 = m();
        int r23 = this.r;
        r111.setPixels(r8, 0, r23, 0, 0, r23, this.q);
        return r111;
    L41:
        if (this.p != 1) goto L44;
        j(r10);
        goto L46
    L11:
        if (r11.g != 3) goto L15;
        if (this.m != null) goto L15;
        Arrays.fill(r8, 0);
        goto L15
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int a() {
        if (this.l.c <= 0) goto L9;
        int r0 = this.k;
        if (r0 >= 0) goto L8;
        return 0;
    L8:
        return l(r0);
    L9:
        return 0;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void advance() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void b(@NonNull Bitmap.Config r4) {
        if (r4 != Bitmap.Config.ARGB_8888) goto L5;
    L9:
        this.t = r4;
        return;
    L5:
        if (r4 == Bitmap.Config.RGB_565) goto L9;
        throw new IllegalArgumentException("Unsupported format: " + r4 + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void c() {
        this.k = -1;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void clear() {
        this.l = null;
        byte[] r1 = this.i;
        if (r1 == null) goto L5;
        this.c.e(r1);
    L5:
        int[] r2 = this.j;
        if (r2 == null) goto L8;
        this.c.f(r2);
    L8:
        Bitmap r3 = this.m;
        if (r3 == null) goto L11;
        this.c.c(r3);
    L11:
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] r0 = this.e;
        if (r0 == null) goto L15;
        this.c.e(r0);
        return;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int d() {
        return this.k;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int e() {
        return (this.d.limit() + this.i.length) + (this.j.length * 4);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int f() {
        return this.l.c;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int g() {
        int r0 = this.l.m;
        if (r0 != (-1)) goto L5;
        return 1;
    L5:
        if (r0 != 0) goto L9;
        return 0;
    L9:
        return r0 + 1;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    @NonNull
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    @Nullable
    public synchronized Bitmap getNextFrame() {
        monitor-enter(this);
    L42:
        th = move-exception;
        throw th;
    L4:
        if (this.l.c > 0) goto L6;
    L7:
        m.u(u, 3);     // Catch: Throwable -> L42
        this.o = 1;     // Catch: Throwable -> L42
    L8:
        int r0 = this.o;     // Catch: Throwable -> L42
        if (r0 != 1) goto L11;
    L39:
        m.u(u, 3);     // Catch: Throwable -> L42
        monitor-exit(this);
        return null;
    L11:
        if (r0 == 2) goto L39;
        this.o = 0;     // Catch: Throwable -> L42
        if (this.e != null) goto L16;
        this.e = this.c.a(255);     // Catch: Throwable -> L42
    L16:
        a r5 = this.l.e.get(this.k);     // Catch: Throwable -> L42
        int r6 = this.k - 1;     // Catch: Throwable -> L42
        if (r6 < 0) goto L19;
        a r7 = this.l.e.get(r6);     // Catch: Throwable -> L42
    L20:
        int[] r8 = r5.k;     // Catch: Throwable -> L42
        if (r8 != null) goto L24;
        r8 = this.l.a;     // Catch: Throwable -> L42
    L24:
        this.a = r8;     // Catch: Throwable -> L42
        if (r8 != null) goto L30;
        m.u(u, 3);     // Catch: Throwable -> L42
        this.o = 1;     // Catch: Throwable -> L42
        monitor-exit(this);
        return null;
    L30:
        if (r5.f == false) goto L36;
        System.arraycopy(r8, 0, this.b, 0, r8.length);     // Catch: Throwable -> L42
        int[] r1 = this.b;     // Catch: Throwable -> L42
        this.a = r1;     // Catch: Throwable -> L42
        r1[r5.h] = 0;     // Catch: Throwable -> L42
        if (r5.g != 2) goto L36;
        if (this.k != 0) goto L36;
        this.s = Boolean.TRUE;     // Catch: Throwable -> L42
    L36:
        Bitmap r2 = q(r5, r7);     // Catch: Throwable -> L42
        monitor-exit(this);
        return r2;
    L19:
        r7 = null;
        goto L20
    L6:
        if (this.k >= 0) goto L8;
        goto L7
    }

    public int l(int r3) {
        if (r3 < 0) goto L6;
        b r0 = this.l;
        if (r3 >= r0.c) goto L6;
        return r0.e.get(r3).i;
    L6:
        return -1;
    }

    public synchronized void p(@NonNull b r3, @NonNull ByteBuffer r4, int r5) {
        monitor-enter(this);
        if (r5 <= 0) goto L16;
        int r6 = Integer.highestOneBit(r5);     // Catch: Throwable -> L13
        this.o = 0;     // Catch: Throwable -> L13
        this.l = r3;     // Catch: Throwable -> L13
        this.k = -1;     // Catch: Throwable -> L13
        ByteBuffer r7 = r4.asReadOnlyBuffer();     // Catch: Throwable -> L13
        this.d = r7;     // Catch: Throwable -> L13
        r7.position(0);     // Catch: Throwable -> L13
        this.d.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L13
        this.n = false;     // Catch: Throwable -> L13
        Iterator<a> r8 = r3.e.iterator();     // Catch: Throwable -> L13
    L6:
        if (r8.hasNext() == false) goto L10;
        if (r8.next().g != 3) goto L6;
        this.n = true;     // Catch: Throwable -> L13
    L10:
        this.p = r6;     // Catch: Throwable -> L13
        int r9 = r3.f;     // Catch: Throwable -> L13
        this.r = r9 / r6;     // Catch: Throwable -> L13
        int r10 = r3.g;     // Catch: Throwable -> L13
        this.q = r10 / r6;     // Catch: Throwable -> L13
        this.i = this.c.a(r9 * r10);     // Catch: Throwable -> L13
        this.j = this.c.d(this.r * this.q);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L16:
        throw new IllegalArgumentException("Sample size must be >=0, not: " + r5);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
