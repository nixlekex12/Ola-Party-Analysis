package com.yy.hiyo.channel.module.recommend.discoverychannel;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.n;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends k {

    @Nullable
    private MoreDiscoveryChannelWindow a;

    @NotNull
    private final n b;

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IDiscoverChannelService::class.java)");
        this.b = (n) r3;
    }

    private final void tO(Message r5) {
        int r6 = r5.arg1;
        Iterator<BaseClassifyChannelTab> r0 = this.b.a().getDiscoveryChannelList().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        BaseClassifyChannelTab r1 = r0.next();
        if (((int) r1.getTabId()) != r6) goto L4;
        this.b.o5(r1);
    L9:
        if (this.a != null) goto L15;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        MoreDiscoveryChannelWindow r7 = new MoreDiscoveryChannelWindow(r2, this);
        this.a = r7;
        this.mWindowMgr.r(r7, true);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.a.d.b1) goto L6;
        tO(r3);
        return;
    }

    public void onBack() {
        MoreDiscoveryChannelWindow r0 = this.a;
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
