package com.yy.hiyo.channel.module.recommend.discoverychannel;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends k {

    @Nullable
    private DiscoveryChannelWindow a;

    @NotNull
    private final n b;

    public f(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IDiscoverChannelService::class.java)");
        this.b = (n) r3;
    }

    private final void tO() {
        if (this.a != null) goto L6;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        DiscoveryChannelWindow r0 = new DiscoveryChannelWindow(r1, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what == com.yy.appbase.a.d.a1) goto L5;
        return;
    L5:
        if ((r3.obj instanceof DiscoveryChannelParams) == false) goto L7;
        DiscoveryChannelData r0 = this.b.a();
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.DiscoveryChannelParams");
        r0.setFromSource(((DiscoveryChannelParams) r4).a().getIndex());
    L8:
        tO();
        return;
    L7:
        this.b.a().setFromSource(new DiscoveryChannelParams(DiscoveryChannelParams.From.CONTACT_GROUP_PAGE).a().getIndex());
        goto L8
    }

    public void onBack() {
        DiscoveryChannelWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
