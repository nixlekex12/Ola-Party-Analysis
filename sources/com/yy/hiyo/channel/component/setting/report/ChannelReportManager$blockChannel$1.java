package com.yy.hiyo.channel.component.setting.report;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.newchannellist.ListTab;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelReportManager$blockChannel$1 implements com.yy.hiyo.channel.base.service.j.f {
    final /* synthetic */ String a;

    ChannelReportManager$blockChannel$1(String r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a() {
        b();
    }

    private static final void b() {
        com.yy.hiyo.newchannellist.h r0 = (com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
        ListTab r1 = r0.M().getSelectedItem();
        if (r1 == null) goto L6;
        r0.XI(r1.getTabId(), ChannelReportManager$blockChannel$1$onSuccess$1$1$1$1.INSTANCE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j.f
    public void onSuccess(@Nullable String r4) {
        com.yy.base.logger.m.l("ChannelReportManager", "blockChannel on Success, channelId: " + r4, new Object[0]);
        if (ServiceManagerProxy.d() == null) goto L5;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).P();
    L5:
        u.X(new o(), 500);
        Message r1 = new Message();
        r1.what = com.yy.appbase.a.f.a;
        r1.obj = r4;
        v.r().v(r1);
        ToastUtils.l(com.yy.base.g.b, R.string.tips_block_channel_success);
    }
}
