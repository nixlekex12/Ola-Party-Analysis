package com.yy.hiyo.share.panel.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.c0;
import com.yy.hiyo.share.base.q;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelService implements o {

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final c0 b;

    @NotNull
    private final kotlin.j c;

    public SharePanelService(@NotNull com.yy.framework.core.m r2, @NotNull c0 r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "manager");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new SharePanelService$defaultInnerService$2(this));
    }

    public static final /* synthetic */ c0 b(SharePanelService r0) {
        return r0.b;
    }

    private final a c() {
        return (a) this.c.getValue();
    }

    @Override // com.yy.hiyo.share.panel.service.o
    @NotNull
    public n sL(@NotNull q r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        if ((r3 instanceof q.a) == false) goto L7;
        return new m((q.a) r3, c());
    L7:
        throw new NoWhenBranchMatchedException();
    }
}
