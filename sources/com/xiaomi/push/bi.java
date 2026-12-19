package com.xiaomi.push;

import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class bi {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f191a = null;
    private static String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f192a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private au.a f193a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f194a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f195a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f196b;

    static {
        b = cu.a(5) + "-";
        a = 0;
        f191a = new byte[0];
    }

    public bi() {
        this.f195a = 2;
        this.f196b = f191a;
        this.f193a = new au.a();
        this.f192a = 1;
    }

    bi(au.a r1, short r2, byte[] r3) {
        this.f193a = r1;
        this.f195a = r2;
        this.f196b = r3;
        this.f192a = 2;
    }

    @Deprecated
    public static bi a(cj r4, String r5) {
        bi r0 = new bi();
        int r1 = Integer.parseInt(r4.k());     // Catch: Exception -> L5
    L7:
        r0.a(r1);
        r0.a(r4.j());
        r0.c(r4.m());
        r0.b(r4.n());
        r0.a("XMLMSG", null);
        r0.a(r4.mo427a().getBytes("utf8"), r5);     // Catch: UnsupportedEncodingException -> L13
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r0.a(3);     // Catch: UnsupportedEncodingException -> L13
    L18:
    L15:
        return r0;
    L11:
        r0.a(2);     // Catch: UnsupportedEncodingException -> L13
        r0.a("SECMSG", null);     // Catch: UnsupportedEncodingException -> L13
    L13:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Blob setPayload err： " + e.getMessage());
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Blob parse chid err " + e.getMessage());
        r1 = 1;
        goto L7
    }

    static bi a(ByteBuffer r7) {
        ByteBuffer r8 = r7.slice();     // Catch: Exception -> L4
        short r1 = r8.getShort(0);     // Catch: Exception -> L4
        short r2 = r8.getShort(2);     // Catch: Exception -> L4
        int r3 = r8.getInt(4);     // Catch: Exception -> L4
        au.a r4 = new au.a();     // Catch: Exception -> L4
        r4.a(r8.array(), r8.arrayOffset() + 8, r2);     // Catch: Exception -> L4
        byte[] r5 = new byte[r3];     // Catch: Exception -> L4
        r8.position(r2 + 8);     // Catch: Exception -> L4
        r8.get(r5, 0, r3);     // Catch: Exception -> L4
        return new bi(r4, r1, r5);
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("read Blob err :" + e.getMessage());
        throw new IOException("Malformed Input");
    }

    public static synchronized String d() {
        monitor-enter(bi.class);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L7
        r1.append(b);     // Catch: Throwable -> L7
        long r2 = a;     // Catch: Throwable -> L7
        a = 1 + r2;     // Catch: Throwable -> L7
        r1.append(Long.toString(r2));     // Catch: Throwable -> L7
        String r3 = r1.toString();     // Catch: Throwable -> L7
        monitor-exit(bi.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public int a() {
        return this.f193a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m371a() {
        return this.f193a.m288c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ByteBuffer mo372a(ByteBuffer r6) {
        if (r6 != null) goto L4;
        r6 = ByteBuffer.allocate(c());
    L4:
        r6.putShort(this.f195a);
        r6.putShort((short) this.f193a.a());
        r6.putInt(this.f196b.length);
        int r0 = r6.position();
        this.f193a.m548a(r6.array(), r6.arrayOffset() + r0, this.f193a.a());
        r6.position(r0 + this.f193a.a());
        r6.put(this.f196b);
        return r6;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short m373a() {
        return this.f195a;
    }

    public void a(int r2) {
        this.f193a.a(r2);
    }

    public void a(long r4, String r6, String r7) {
        if (r4 == 0) goto L6;
        this.f193a.a(r4);
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L9;
        this.f193a.a(r6);
    L9:
        if (TextUtils.isEmpty(r7) == true) goto L12;
        this.f193a.b(r7);
        return;
    }

    public void a(String r2) {
        this.f193a.e(r2);
    }

    public void a(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.f193a.c(r2);
        this.f193a.m283a();
        if (TextUtils.isEmpty(r3) == true) goto L10;
        this.f193a.d(r3);
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException("command should not be empty");
    }

    public void a(short r1) {
        this.f195a = r1;
    }

    public void a(byte[] r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L5;
        this.f193a.c(1);
        this.f196b = com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(r4, e()), r3);
        return;
    L5:
        this.f193a.c(0);
        this.f196b = r3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m374a() {
        return this.f193a.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m375a() {
        return bj.a(this, this.f196b);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m376a(String r3) {
        if (this.f193a.e() != 1) goto L7;
        return bj.a(this, com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(r3, e()), this.f196b));
    L7:
        if (this.f193a.e() == 0) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("unknow cipher = " + this.f193a.e());
        return bj.a(this, this.f196b);
    L9:
        return bj.a(this, this.f196b);
    }

    public int b() {
        return this.f193a.f();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m377b() {
        return this.f193a.m290d();
    }

    public void b(String r1) {
        this.f194a = r1;
    }

    public int c() {
        return (this.f193a.b() + 8) + this.f196b.length;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m378c() {
        return this.f193a.m294f();
    }

    public void c(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        int r0 = r5.indexOf("@");
        long r1 = Long.parseLong(r5.substring(0, r0));     // Catch: Exception -> L7
        int r3 = r5.indexOf("/", r0);     // Catch: Exception -> L7
        String r2 = r5.substring(r0 + 1, r3);     // Catch: Exception -> L7
        String r6 = r5.substring(r3 + 1);     // Catch: Exception -> L7
        this.f193a.a(r1);     // Catch: Exception -> L7
        this.f193a.a(r2);     // Catch: Exception -> L7
        this.f193a.b(r6);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Blob parse user err " + e.getMessage());
        return;
    }

    public String e() {
        String r0 = this.f193a.m292e();
        if ("ID_NOT_AVAILABLE".equals(r0) == false) goto L7;
        return null;
    L7:
        if (this.f193a.g() == true) goto L10;
        String r1 = d();
        this.f193a.e(r1);
        return r1;
    L10:
        return r0;
    }

    public String f() {
        return this.f194a;
    }

    public String g() {
        if (this.f193a.m287b() == true) goto L5;
        return null;
    L5:
        return Long.toString(this.f193a.m282a()) + "@" + this.f193a.m284a() + "/" + this.f193a.m286b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + com.xiaomi.push.service.aw.a(e()) + "; cmd=" + m371a() + "; type=" + m373a() + "; from=" + g() + " ]";
    }
}
