package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends bp.a {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ q f670a;

    ae(String r1, long r2, XMPushService r4, q r5) {
        this.a = r4;
        this.f670a = r5;
        super(r1, r2);
    }

    @Override // com.xiaomi.push.service.bp.a
    void a(bp r7) {
        String r2 = r7.a("GAID", "gaid");
        String r3 = com.xiaomi.channel.commonutils.android.c.b(this.a);
        if (com.xiaomi.channel.commonutils.android.c.m172a(this.a) == true) goto L9;
        if (TextUtils.isEmpty(r2) == true) goto L9;
        r7.a("GAID", "gaid", "");
        dt r8 = new dt();
        r8.b(this.f670a.d);
        r8.c(df.g.f298a);
        r8.a(aw.a());
        r8.a(new HashMap());
        r8.m511a().put("rm_gpid", "1");
        byte[] r9 = ee.a(ad.a(this.a.getPackageName(), this.f670a.d, r8, cz.i));
        XMPushService r0 = this.a;
        r0.a(r0.getPackageName(), r9, true);
        String r10 = "not low upload gpid";
    L7:
        com.xiaomi.channel.commonutils.logger.b.b(r10);
        return;
    L9:
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return;
    L11:
        if (TextUtils.equals(r2, r3) == true) goto L15;
        r7.a("GAID", "gaid", r3);
        dt r11 = new dt();
        r11.b(this.f670a.d);
        r11.c(df.g.f298a);
        r11.a(aw.a());
        r11.a(new HashMap());
        r11.m511a().put("gaid", r3);
        byte[] r12 = ee.a(ad.a(this.a.getPackageName(), this.f670a.d, r11, cz.i));
        XMPushService r1 = this.a;
        r1.a(r1.getPackageName(), r12, true);
        r10 = "upload gaid. ";
        goto L7
    }
}
