package com.yy.appbase.image;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class i implements com.hiyo.hgimage.grace.c.a {
    public i() {
    }

    private final com.yy.base.okhttp.duplicator.a.C0816a c() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GRACE_UNIQUE_REQUEST);
        if ((r0 instanceof b5) == false) goto L5;
        b5 r1 = (b5) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.a();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.hiyo.hgimage.grace.c.a
    public int a() {
        com.yy.base.okhttp.duplicator.a.C0816a r0 = c();
        if (r0 != null) goto L7;
        return 30;
    L7:
        return r0.d();
    }

    @Override // com.hiyo.hgimage.grace.c.a
    public long b(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.base.okhttp.duplicator.a.C0816a r0 = c();
        if (r0 == null) goto L8;
        com.yy.base.okhttp.duplicator.a.b r4 = r0.a(r3);
        if (r4 == null) goto L11;
        return r4.a();
    L11:
        return r0.b();
    L8:
        return 1000;
    }

    @Override // com.hiyo.hgimage.grace.c.a
    public boolean isEnabled() {
        if (c() == null) goto L5;
        return true;
    L5:
        return false;
    }
}
