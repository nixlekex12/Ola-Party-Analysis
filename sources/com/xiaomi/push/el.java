package com.xiaomi.push;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class el extends ep {
    private static final eu a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f588a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f589a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f590a;
    protected boolean b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f591b;
    protected boolean c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f592c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements er {
        protected int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected boolean f593a;
        protected boolean b;

        public a() {
            this(false, true);
        }

        public a(boolean r2, boolean r3) {
            this(r2, r3, 0);
        }

        public a(boolean r1, boolean r2, int r3) {
            this.f593a = r1;
            this.b = r2;
            this.a = r3;
        }

        @Override // com.xiaomi.push.er
        public ep a(ey r4) {
            el r0 = new el(r4, this.f593a, this.b);
            int r5 = this.a;
            if (r5 == 0) goto L5;
            r0.b(r5);
        L5:
            return r0;
        }
    }

    static {
        a = new eu();
    }

    public el(ey r5, boolean r6, boolean r7) {
        super(r5);
        this.f590a = new byte[1];
        this.f591b = new byte[2];
        this.f592c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f589a = r6;
        this.b = r7;
    }

    private int a(byte[] r2, int r3, int r4) {
        c(r4);
        return this.a.b(r2, r3, r4);
    }

    @Override // com.xiaomi.push.ep
    public byte a() {
        if (this.a.b() < 1) goto L6;
        byte r0 = this.a.mo579a()[this.a.a()];
        this.a.a(1);
        return r0;
    L6:
        a(this.e, 0, 1);
        return this.e[0];
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public double mo564a() {
        return Double.longBitsToDouble(mo566a());
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo565a() {
        byte[] r0 = this.g;
        int r2 = 0;
        if (this.a.b() < 4) goto L5;
        r0 = this.a.mo579a();
        r2 = this.a.a();
        this.a.a(4);
    L6:
        int r1 = (((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r0[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r0[r2 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r0[r2 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1;
    L5:
        a(this.g, 0, 4);
        goto L6
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long mo566a() {
        byte[] r0 = this.h;
        int r2 = 0;
        if (this.a.b() < 8) goto L5;
        r0 = this.a.mo579a();
        r2 = this.a.a();
        this.a.a(8);
    L6:
        long r3 = ((((((((long) (r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 56) | (((long) (r0[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 48)) | (((long) (r0[r2 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 40)) | (((long) (r0[r2 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 32)) | (((long) (r0[r2 + 4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24)) | (((long) (r0[r2 + 5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16)) | (((long) (r0[r2 + 6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8);
        return ((long) (r0[r2 + 7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) | r3;
    L5:
        a(this.h, 0, 8);
        goto L6
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public em mo567a() {
        byte r0 = a();
        if (r0 != 0) goto L5;
        short r1 = 0;
    L7:
        return new em("", r0, r1);
    L5:
        r1 = mo574a();
        goto L7
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public en mo568a() {
        return new en(a(), mo565a());
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public eo mo569a() {
        return new eo(a(), a(), mo565a());
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public et mo570a() {
        return new et(a(), mo565a());
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public eu mo571a() {
        return a;
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo572a() {
        int r0 = mo565a();
        if (this.a.b() < r0) goto L9;
        String r1 = new String(this.a.mo579a(), this.a.a(), r0, "UTF-8");     // Catch: UnsupportedEncodingException -> L6
        this.a.a(r0);     // Catch: UnsupportedEncodingException -> L6
        return r1;
    L7:
        throw new ej("JVM DOES NOT SUPPORT UTF-8");
    L9:
        return a(r0);
    }

    public String a(int r4) {
        c(r4);     // Catch: UnsupportedEncodingException -> L4
        byte[] r0 = new byte[r4];     // Catch: UnsupportedEncodingException -> L4
        this.a.b(r0, 0, r4);     // Catch: UnsupportedEncodingException -> L4
        return new String(r0, "UTF-8");
    L5:
        throw new ej("JVM DOES NOT SUPPORT UTF-8");
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo573a() {
        int r0 = mo565a();
        c(r0);
        if (this.a.b() < r0) goto L6;
        ByteBuffer r1 = ByteBuffer.wrap(this.a.mo579a(), this.a.a(), r0);
        this.a.a(r0);
        return r1;
    L6:
        byte[] r2 = new byte[r0];
        this.a.b(r2, 0, r0);
        return ByteBuffer.wrap(r2);
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short mo574a() {
        byte[] r0 = this.f;
        int r2 = 0;
        if (this.a.b() < 2) goto L5;
        r0 = this.a.mo579a();
        r2 = this.a.a();
        this.a.a(2);
    L6:
        int r1 = (r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (short) ((r0[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1);
    L5:
        a(this.f, 0, 2);
        goto L6
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo575a() {
    }

    public void a(byte r4) {
        byte[] r0 = this.f590a;
        r0[0] = r4;
        this.a.mo578a(r0, 0, 1);
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo576a(int r5) {
        byte[] r0 = this.f592c;
        r0[0] = (byte) ((r5 >> 24) & 255);
        r0[1] = (byte) ((r5 >> 16) & 255);
        r0[2] = (byte) ((r5 >> 8) & 255);
        r0[3] = (byte) (r5 & 255);
        this.a.mo578a(r0, 0, 4);
    }

    @Override // com.xiaomi.push.ep
    public void a(long r8) {
        byte[] r0 = this.d;
        r0[0] = (byte) ((r8 >> 56) & 255);
        r0[1] = (byte) ((r8 >> 48) & 255);
        r0[2] = (byte) ((r8 >> 40) & 255);
        r0[3] = (byte) ((r8 >> 32) & 255);
        r0[4] = (byte) ((r8 >> 24) & 255);
        r0[5] = (byte) ((r8 >> 16) & 255);
        r0[6] = (byte) ((r8 >> 8) & 255);
        r0[7] = (byte) (r8 & 255);
        this.a.mo578a(r0, 0, 8);
    }

    @Override // com.xiaomi.push.ep
    public void a(em r2) {
        a(r2.a);
        a(r2.f595a);
    }

    @Override // com.xiaomi.push.ep
    public void a(en r2) {
        a(r2.a);
        mo576a(r2.f596a);
    }

    @Override // com.xiaomi.push.ep
    public void a(eo r2) {
        a(r2.a);
        a(r2.b);
        mo576a(r2.f597a);
    }

    @Override // com.xiaomi.push.ep
    public void a(eu r1) {
    }

    @Override // com.xiaomi.push.ep
    public void a(String r4) {
        byte[] r5 = r4.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L4
        mo576a(r5.length);     // Catch: UnsupportedEncodingException -> L4
        this.a.mo578a(r5, 0, r5.length);     // Catch: UnsupportedEncodingException -> L4
        return;
    L5:
        throw new ej("JVM DOES NOT SUPPORT UTF-8");
    }

    @Override // com.xiaomi.push.ep
    public void a(ByteBuffer r5) {
        int r0 = (r5.limit() - r5.position()) - r5.arrayOffset();
        mo576a(r0);
        this.a.mo578a(r5.array(), r5.position() + r5.arrayOffset(), r0);
    }

    @Override // com.xiaomi.push.ep
    public void a(short r4) {
        byte[] r0 = this.f591b;
        r0[0] = (byte) ((r4 >> 8) & 255);
        r0[1] = (byte) (r4 & 255);
        this.a.mo578a(r0, 0, 2);
    }

    @Override // com.xiaomi.push.ep
    public void a(boolean r1) {
        a(r1 ? 1 : 0);
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo577a() {
        if (a() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.xiaomi.push.ep
    public void b() {
    }

    public void b(int r1) {
        this.f588a = r1;
        this.c = true;
    }

    @Override // com.xiaomi.push.ep
    public void c() {
        a((byte) 0);
    }

    protected void c(int r4) {
        if (r4 < 0) goto L12;
        if (this.c == false) goto L10;
        int r0 = this.f588a - r4;
        this.f588a = r0;
        if (r0 < 0) goto L9;
        return;
    L9:
        throw new ej("Message length exceeded: " + r4);
    L10:
        return;
    L12:
        throw new ej("Negative length: " + r4);
    }

    @Override // com.xiaomi.push.ep
    public void d() {
    }

    @Override // com.xiaomi.push.ep
    public void e() {
    }

    @Override // com.xiaomi.push.ep
    public void f() {
    }

    @Override // com.xiaomi.push.ep
    public void g() {
    }

    @Override // com.xiaomi.push.ep
    public void h() {
    }

    @Override // com.xiaomi.push.ep
    public void i() {
    }

    @Override // com.xiaomi.push.ep
    public void j() {
    }
}
