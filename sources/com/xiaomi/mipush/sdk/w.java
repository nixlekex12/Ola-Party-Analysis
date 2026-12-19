package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.cz;
import com.xiaomi.push.dc;
import com.xiaomi.push.df;
import com.xiaomi.push.dn;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.au;

/* JADX INFO: loaded from: classes4.dex */
public class w extends com.xiaomi.push.o.a {
    private Context a;

    public w(Context r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.o.a
    public String a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        at r0 = at.a(this.a);
        dn r1 = new dn();
        r1.a(au.a(r0, dc.a));
        r1.b(au.a(r0, dc.b));
        dt r2 = new dt("-1", false);
        r2.c(df.p.f298a);
        r2.a(ee.a(r1));
        ag.a(this.a).a(r2, cz.i, null);
    }
}
