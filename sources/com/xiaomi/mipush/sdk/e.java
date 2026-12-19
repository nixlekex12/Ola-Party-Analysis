package com.xiaomi.mipush.sdk;

import com.xiaomi.push.service.at;

/* JADX INFO: loaded from: classes4.dex */
class e extends at.a {
    final /* synthetic */ d a;

    e(d r1, int r2, String r3) {
        this.a = r1;
        super(r2, r3);
    }

    @Override // com.xiaomi.push.service.at.a
    protected void a() {
        if (d.m231a(this.a) == true) goto L6;
        d.a(this.a, true);
        g.b(d.a(this.a));
        return;
    }
}
