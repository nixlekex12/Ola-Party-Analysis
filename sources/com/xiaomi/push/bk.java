package com.xiaomi.push;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
class bk {
    private bn a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bp f197a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f198a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f199a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f200a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f201a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f202a;
    private ByteBuffer b;

    bk(InputStream r2, bp r3) {
        this.f199a = ByteBuffer.allocate(2048);
        this.b = ByteBuffer.allocate(4);
        this.f200a = new Adler32();
        this.f198a = new BufferedInputStream(r2);
        this.f197a = r3;
        this.a = new bn();
    }

    private ByteBuffer a() {
        this.f199a.clear();
        a(this.f199a, 8);
        short r0 = this.f199a.getShort(0);
        short r2 = this.f199a.getShort(2);
        if (r0 != (-15618)) goto L29;
        if (r2 != 5) goto L29;
        int r1 = this.f199a.getInt(4);
        int r3 = this.f199a.position();
        if (r1 > 32768) goto L27;
        if ((r1 + 4) <= this.f199a.remaining()) goto L13;
        ByteBuffer r4 = ByteBuffer.allocate(r1 + 2048);
        r4.put(this.f199a.array(), 0, this.f199a.arrayOffset() + this.f199a.position());
    L11:
        this.f199a = r4;
    L17:
        a(this.f199a, r1);
        this.b.clear();
        a(this.b, 4);
        this.b.position(0);
        int r5 = this.b.getInt();
        this.f200a.reset();
        this.f200a.update(this.f199a.array(), 0, this.f199a.position());
        if (r5 != ((int) this.f200a.getValue())) goto L24;
        byte[] r6 = this.f202a;
        if (r6 == null) goto L23;
        com.xiaomi.push.service.bh.a(r6, this.f199a.array(), true, r3, r1);
    L23:
        return this.f199a;
    L24:
        com.xiaomi.channel.commonutils.logger.b.m189a("CRC = " + ((int) this.f200a.getValue()) + " and " + r5);
        throw new IOException("Corrupted Blob bad CRC");
    L13:
        if (this.f199a.capacity() <= 4096) goto L17;
        if (r1 >= 2048) goto L17;
        r4 = ByteBuffer.allocate(2048);
        r4.put(this.f199a.array(), 0, this.f199a.arrayOffset() + this.f199a.position());
        goto L11
    L27:
        throw new IOException("Blob size too large");
    L29:
        throw new IOException("Malformed Input");
    }

    private void a(ByteBuffer r4, int r5) {
        int r0 = r4.position();
    L3:
        int r1 = this.f198a.read(r4.array(), r0, r5);
        if (r1 == (-1)) goto L10;
        r5 = r5 - r1;
        r0 = r0 + r1;
        if (r5 > 0) goto L3;
        r4.position(r0);
        return;
    L10:
        throw new EOFException();
    }

    private void c() {
        boolean r0 = false;
        this.f201a = false;
        bi r1 = m379a();
        if ("CONN".equals(r1.m371a()) == false) goto L11;
        au.f r2 = au.f.a(r1.m375a());
        if (r2.m328a() == false) goto L8;
        this.f197a.a(r2.m327a());
        r0 = true;
    L8:
        if (r2.c() == false) goto L10;
        au.b r3 = r2.m326a();
        bi r4 = new bi();
        r4.a("SYNC", "CONF");
        r4.a(r3.m549a(), null);
        this.f197a.a(r4);
    L10:
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim] CONN: host = " + r2.m329b());
    L11:
        if (r0 == false) goto L41;
        this.f202a = this.f197a.m386a();
    L14:
        if (this.f201a == true) goto L40;
        bi r5 = m379a();
        this.f197a.c();
        short r6 = r5.m373a();
        if (r6 == 1) goto L39;
        if (r6 != 2) goto L19;
        if ("SECMSG".equals(r5.m371a()) == false) goto L39;
        if (r5.a() == 2) goto L34;
        if (r5.a() != 3) goto L39;
    L34:
        if (TextUtils.isEmpty(r5.m377b()) == false) goto L39;
        this.f197a.b(this.a.a(r5.m376a(com.xiaomi.push.service.az.a().a(Integer.valueOf(r5.a()).toString(), r5.g()).h), this.f197a));     // Catch: Exception -> L37
    L37:
        e = e;
        StringBuilder r7 = new StringBuilder();
    L26:
        r7.append("[Slim] Parse packet from Blob chid=");
        r7.append(r5.a());
        r7.append("; Id=");
        r7.append(r5.e());
        r7.append(" failure:");
        r7.append(e.getMessage());
        String r8 = r7.toString();
    L21:
        com.xiaomi.channel.commonutils.logger.b.m189a(r8);
        goto L14
    L19:
        if (r6 != 3) goto L20;
        this.f197a.b(this.a.a(r5.m375a(), this.f197a));     // Catch: Exception -> L24
    L24:
        e = e;
        r7 = new StringBuilder();
        goto L26
    L20:
        r8 = "[Slim] unknow blob type " + r5.m373a();
    L39:
        this.f197a.a(r5);
        goto L14
    L40:
        return;
    L41:
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    bi m379a() {
        ByteBuffer r1 = a();     // Catch: IOException -> L12
        int r2 = r1.position();     // Catch: IOException -> L12
        r1.flip();     // Catch: IOException -> L10
        r1.position(8);     // Catch: IOException -> L10
        if (r2 != 8) goto L7;
        bi r3 = new bo();     // Catch: IOException -> L10
    L8:
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + r3.m371a() + ";chid=" + r3.a() + ";len=" + r2 + "}");     // Catch: IOException -> L10
        return r3;
    L7:
        r3 = bi.a(r1.slice());     // Catch: IOException -> L10
    L10:
        e = e;
    L14:
        if (r2 != 0) goto L16;
        r2 = this.f199a.position();
    L16:
        StringBuilder r4 = new StringBuilder();
        r4.append("[Slim] read Blob [");
        byte[] r5 = this.f199a.array();
        if (r2 <= 128) goto L19;
        r2 = TJ.FLAG_FORCESSE3;
    L19:
        r4.append(m.a(r5, 0, r2));
        r4.append("] Err:");
        r4.append(e.getMessage());
        com.xiaomi.channel.commonutils.logger.b.m189a(r4.toString());
        throw e;
    L12:
        e = e;
        r2 = 0;
        goto L14
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m380a() {
        c();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        if (this.f201a == false) goto L8;
        return;
    L8:
        throw e;
    }

    void b() {
        this.f201a = true;
    }
}
