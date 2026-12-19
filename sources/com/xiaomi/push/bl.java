package com.xiaomi.push;

import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes4.dex */
public class bl {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bp f203a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f204a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    ByteBuffer f205a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f206a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f207a;
    private int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ByteBuffer f208b;

    bl(OutputStream r2, bp r3) {
        this.f205a = ByteBuffer.allocate(2048);
        this.f208b = ByteBuffer.allocate(4);
        this.f206a = new Adler32();
        this.f204a = new BufferedOutputStream(r2);
        this.f203a = r3;
        TimeZone r4 = TimeZone.getDefault();
        this.a = r4.getRawOffset() / 3600000;
        this.b = r4.useDaylightTime() ? 1 : 0;
    }

    public int a(bi r8) {
        int r0 = r8.c();
        if (r0 <= 32768) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("Blob size=" + r0 + " should be less than 32768 Drop blob chid=" + r8.a() + " id=" + r8.e());
        return 0;
    L6:
        this.f205a.clear();
        int r1 = (r0 + 8) + 4;
        if (r1 <= this.f205a.capacity()) goto L9;
    L10:
        this.f205a = ByteBuffer.allocate(r1);
    L11:
        this.f205a.putShort(-15618);
        this.f205a.putShort(5);
        this.f205a.putInt(r0);
        int r2 = this.f205a.position();
        this.f205a = r8.mo372a(this.f205a);
        if ("CONN".equals(r8.m371a()) == false) goto L14;
    L17:
        this.f206a.reset();
        this.f206a.update(this.f205a.array(), 0, this.f205a.position());
        this.f208b.putInt(0, (int) this.f206a.getValue());
        this.f204a.write(this.f205a.array(), 0, this.f205a.position());
        this.f204a.write(this.f208b.array(), 0, 4);
        this.f204a.flush();
        int r3 = this.f205a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + r8.m371a() + ";chid=" + r8.a() + ";len=" + r3 + "}");
        return r3;
    L14:
        if (this.f207a != null) goto L16;
        this.f207a = this.f203a.m386a();
    L16:
        com.xiaomi.push.service.bh.a(this.f207a, this.f205a.array(), true, r2, r0);
        goto L17
    L9:
        if (this.f205a.capacity() <= 4096) goto L11;
        goto L10
    }

    public void a() {
        au.e r0 = new au.e();
        r0.a(106);
        r0.c(com.xiaomi.push.service.bn.m663a());
        r0.b(48);
        r0.d(this.f203a.b());
        int r2 = Build.VERSION.SDK_INT;
        r0.c(r2);
        byte[] r3 = this.f203a.m391a().mo399a();
        if (r3 == null) goto L5;
        r0.a(au.b.a(r3));
    L5:
        bi r4 = new bi();
        r4.a(0);
        r4.a("CONN", null);
        r4.a(0, "xiaomi.com", null);
        r4.a(r0.m549a(), null);
        a(r4);
        com.xiaomi.channel.commonutils.logger.b.m189a("[slim] open conn: andver=" + r2 + " sdk=48 tz=" + this.a + ":" + this.b + " Model=" + Build.MODEL);
    }

    public void b() {
        bi r0 = new bi();
        r0.a("CLOSE", null);
        a(r0);
        this.f204a.close();
    }
}
