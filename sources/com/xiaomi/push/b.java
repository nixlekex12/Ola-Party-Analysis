package com.xiaomi.push;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final InputStream f171a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f172a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    private b(InputStream r2) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f172a = new byte[4096];
        this.f171a = r2;
    }

    private b(byte[] r2, int r3, int r4) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f172a = r2;
        this.a = r4 + r3;
        this.c = r3;
    }

    public static b a(InputStream r1) {
        return new b(r1);
    }

    public static b a(byte[] r1, int r2, int r3) {
        return new b(r1, r2, r3);
    }

    private boolean a(boolean r6) {
        int r0 = this.c;
        int r1 = this.a;
        if (r0 < r1) goto L33;
        int r2 = this.e;
        if ((r2 + r1) != this.f) goto L10;
        if (r6 == true) goto L9;
        return false;
    L9:
        throw d.a();
    L10:
        this.e = r2 + r1;
        this.c = 0;
        InputStream r3 = this.f171a;
        if (r3 != null) goto L13;
        int r4 = -1;
    L14:
        this.a = r4;
        if (r4 == 0) goto L31;
        if (r4 < (-1)) goto L31;
        if (r4 != (-1)) goto L23;
        this.a = 0;
        if (r6 == true) goto L22;
        return false;
    L22:
        throw d.a();
    L23:
        b();
        int r7 = (this.e + this.a) + this.b;
        if (r7 > this.i) goto L29;
        if (r7 < 0) goto L29;
        return true;
    L29:
        throw d.h();
    L31:
        throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.a + "\nThe InputStream implementation is buggy.");
    L13:
        r4 = r3.read(this.f172a);
        goto L14
    L33:
        throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
    }

    private void b() {
        int r0 = this.a + this.b;
        this.a = r0;
        int r1 = this.e + r0;
        int r2 = this.f;
        if (r1 <= r2) goto L5;
        int r3 = r1 - r2;
        this.b = r3;
        this.a = r0 - r3;
        return;
    L5:
        this.b = 0;
    }

    public byte a() {
        if (this.c != this.a) goto L5;
        a(true);
    L5:
        byte[] r0 = this.f172a;
        int r1 = this.c;
        this.c = r1 + 1;
        return r0[r1];
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m348a() {
        if (m359b() == false) goto L6;
        this.d = 0;
        return 0;
    L6:
        int r0 = d();
        this.d = r0;
        if (r0 == 0) goto L10;
        return r0;
    L10:
        throw d.d();
    }

    public int a(int r3) {
        if (r3 < 0) goto L10;
        int r4 = r3 + (this.e + this.c);
        int r0 = this.f;
        if (r4 > r0) goto L8;
        this.f = r4;
        b();
        return r0;
    L8:
        throw d.a();
    L10:
        throw d.b();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m349a() {
        return m358b();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m350a() {
        int r0 = d();
        int r1 = this.a;
        int r2 = this.c;
        if (r0 > (r1 - r2)) goto L8;
        if (r0 <= 0) goto L8;
        a r3 = a.a(this.f172a, r2, r0);
        this.c += r0;
        return r3;
    L8:
        return a.a(m356a(r0));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m351a() {
        int r0 = d();
        int r1 = this.a;
        int r2 = this.c;
        if (r0 > (r1 - r2)) goto L8;
        if (r0 <= 0) goto L8;
        String r3 = new String(this.f172a, r2, r0, "UTF-8");
        this.c += r0;
        return r3;
    L8:
        return new String(m356a(r0), "UTF-8");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m352a() {
    L2:
        int r0 = m348a();
        if (r0 == 0) goto L6;
        if (m355a(r0) == true) goto L2;
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m353a(int r2) {
        if (this.d != r2) goto L6;
        return;
    L6:
        throw d.e();
    }

    public void a(e r4) {
        int r0 = d();
        if (this.g >= this.h) goto L7;
        int r1 = a(r0);
        this.g++;
        r4.a(this);
        m353a(0);
        this.g--;
        b(r1);
        return;
    L7:
        throw d.g();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m354a() {
        if (d() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m355a(int r5) {
        int r0 = f.a(r5);
        if (r0 == 0) goto L24;
        if (r0 != 1) goto L6;
        m360c();
        return true;
    L6:
        if (r0 != 2) goto L8;
        c(d());
        return true;
    L8:
        if (r0 == 3) goto L18;
        if (r0 != 4) goto L11;
        return false;
    L11:
        if (r0 != 5) goto L15;
        e();
        return true;
    L15:
        throw d.f();
    L18:
        m352a();
        m353a(f.a(f.b(r5), 4));
        return true;
    L24:
        m357b();
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m356a(int r13) {
        if (r13 < 0) goto L38;
        int r0 = this.e;
        int r1 = this.c;
        int r2 = (r0 + r1) + r13;
        int r3 = this.f;
        if (r2 > r3) goto L35;
        int r4 = this.a;
        if (r13 > (r4 - r1)) goto L10;
        byte[] r5 = new byte[r13];
        System.arraycopy(this.f172a, r1, r5, 0, r13);
        this.c += r13;
        return r5;
    L10:
        if (r13 >= 4096) goto L17;
        byte[] r6 = new byte[r13];
        int r7 = r4 - r1;
        System.arraycopy(this.f172a, r1, r6, 0, r7);
        this.c = this.a;
    L12:
        a(true);
        int r8 = r13 - r7;
        int r9 = this.a;
        if (r8 <= r9) goto L15;
        System.arraycopy(this.f172a, 0, r6, r7, r9);
        int r10 = this.a;
        r7 = r7 + r10;
        this.c = r10;
        goto L12
    L15:
        System.arraycopy(this.f172a, 0, r6, r7, r8);
        this.c = r8;
        return r6;
    L17:
        this.e = r0 + r4;
        this.c = 0;
        this.a = 0;
        int r11 = r4 - r1;
        int r12 = r13 - r11;
        Vector r14 = new Vector();
    L18:
        if (r12 <= 0) goto L30;
        int r15 = Math.min(r12, 4096);
        byte[] r16 = new byte[r15];
        int r17 = 0;
    L20:
        if (r17 >= r15) goto L29;
        InputStream r18 = this.f171a;
        if (r18 != null) goto L24;
        int r19 = -1;
    L25:
        if (r19 == (-1)) goto L28;
        this.e += r19;
        r17 = r17 + r19;
        goto L20
    L28:
        throw d.a();
    L24:
        r19 = r18.read(r16, r17, r15 - r17);
        goto L25
    L29:
        r12 = r12 - r15;
        r14.addElement(r16);
        goto L18
    L30:
        byte[] r110 = new byte[r13];
        System.arraycopy(this.f172a, r1, r110, 0, r11);
        int r20 = 0;
    L32:
        if (r20 >= r14.size()) goto L34;
        byte[] r21 = (byte[]) r14.elementAt(r20);
        System.arraycopy(r21, 0, r110, r11, r21.length);
        r11 = r11 + r21.length;
        r20 = r20 + 1;
        goto L32
    L34:
        return r110;
    L35:
        c((r3 - r0) - r1);
        throw d.a();
    L38:
        throw d.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public int m357b() {
        return d();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public long m358b() {
        int r0 = 0;
        long r1 = 0;
    L4:
        if (r0 >= 64) goto L10;
        byte r3 = a();
        r1 = r1 | (((long) (r3 & 127)) << r0);
        if ((r3 & 128) == 0) goto L7;
        r0 = r0 + 7;
        goto L4
    L7:
        return r1;
    L10:
        throw d.c();
    }

    public void b(int r1) {
        this.f = r1;
        b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m359b() {
        if (this.c == this.a) goto L5;
        return false;
    L5:
        if (a(false) == true) goto L9;
        return true;
    L9:
        return false;
    }

    public int c() {
        return d();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public long m360c() {
        byte r0 = a();
        byte r1 = a();
        byte r2 = a();
        byte r3 = a();
        byte r4 = a();
        byte r5 = a();
        byte r6 = a();
        long r8 = ((long) r0) & 255;
        return ((((((((((long) r1) & 255) << 8) | r8) | ((((long) r2) & 255) << 16)) | ((((long) r3) & 255) << 24)) | ((((long) r4) & 255) << 32)) | ((((long) r5) & 255) << 40)) | ((((long) r6) & 255) << 48)) | ((((long) a()) & 255) << 56);
    }

    public void c(int r5) {
        if (r5 < 0) goto L22;
        int r0 = this.e;
        int r1 = this.c;
        int r2 = (r0 + r1) + r5;
        int r3 = this.f;
        if (r2 > r3) goto L19;
        int r4 = this.a;
        if (r5 > (r4 - r1)) goto L8;
        this.c = r1 + r5;
        return;
    L8:
        int r6 = r4 - r1;
        this.e = r0 + r4;
        this.c = 0;
        this.a = 0;
    L9:
        if (r6 >= r5) goto L25;
        InputStream r7 = this.f171a;
        if (r7 != null) goto L13;
        int r8 = -1;
    L14:
        if (r8 <= 0) goto L17;
        r6 = r6 + r8;
        this.e += r8;
        goto L9
    L17:
        throw d.a();
    L13:
        r8 = (int) r7.skip(r5 - r6);
        goto L14
    L25:
        return;
    L19:
        c((r3 - r0) - r1);
        throw d.a();
    L22:
        throw d.b();
    }

    public int d() {
        byte r0 = a();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        int r1 = r0 & 127;
        byte r2 = a();
        if (r2 < 0) goto L9;
        int r3 = r2 << 7;
    L26:
        return r1 | r3;
    L9:
        r1 = r1 | ((r2 & 127) << 7);
        byte r4 = a();
        if (r4 < 0) goto L12;
        r3 = r4 << 14;
        goto L26
    L12:
        r1 = r1 | ((r4 & 127) << 14);
        byte r5 = a();
        if (r5 < 0) goto L15;
        r3 = r5 << 21;
        goto L26
    L15:
        int r6 = r1 | ((r5 & 127) << 21);
        byte r7 = a();
        int r8 = r6 | (r7 << 28);
        if (r7 >= 0) goto L29;
        int r9 = 0;
    L19:
        if (r9 >= 5) goto L25;
        if (a() >= 0) goto L22;
        r9 = r9 + 1;
        goto L19
    L22:
        return r8;
    L25:
        throw d.c();
    L29:
        return r8;
    }

    public int e() {
        byte r0 = a();
        byte r1 = a();
        byte r2 = a();
        byte r3 = a();
        return (((r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
    }
}
