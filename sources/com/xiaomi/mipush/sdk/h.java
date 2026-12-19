package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
final class h implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ c f65a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f66a;

    h(String r1, Context r2, c r3) {
        this.f66a = r1;
        this.a = r2;
        this.f65a = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.isEmpty(this.f66a) == true) goto L22;
        String[] r0 = this.f66a.split("~");
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        String r3 = r0[r2];
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (r3.startsWith("token:") == false) goto L11;
        String r4 = r3.substring(r3.indexOf(":") + 1);
    L14:
        if (TextUtils.isEmpty(r4) == true) goto L16;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive correct token");
        g.c(this.a, this.f65a, r4);
        g.m235a(this.a);
        return;
    L16:
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive incorrect token");
        return;
    L11:
        r2 = r2 + 1;
        goto L5
    L12:
        r4 = "";
        goto L14
    }
}
