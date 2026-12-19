package com.yy.hiyo.channel.service.plugin;

import biz.PluginInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.mgr.LoadPluginRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class PluginService$loadPlugin$1 extends Lambda implements Function1<LoadPluginRes, Unit> {
    final /* synthetic */ ChannelPluginData $beforePluginData;
    final /* synthetic */ com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a $callback;
    final /* synthetic */ com.yy.hiyo.channel.base.bean.plugins.c $params;
    final /* synthetic */ PluginService this$0;

    PluginService$loadPlugin$1(PluginService r1, com.yy.hiyo.channel.base.bean.plugins.c r2, com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a r3, ChannelPluginData r4) {
        this.this$0 = r1;
        this.$params = r2;
        this.$callback = r3;
        this.$beforePluginData = r4;
        super(1);
    }

    public static /* synthetic */ void a(com.yy.hiyo.channel.module.endpage.data.a r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(com.yy.hiyo.channel.module.endpage.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, "$wrapper");
        com.yy.framework.core.v.r().d(com.yy.appbase.a.r, 1, -1, r4);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(LoadPluginRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull LoadPluginRes r5) {
        Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
        PluginInfo r0 = r5.plugin_info;
        Integer r1 = r0.type;
        int r2 = PluginService.Zh(this.this$0).mode;
        if (r1 != null) goto L6;
    L9:
        ChannelPluginData r6 = com.yy.hiyo.channel.base.a.f(r5.plugin_info, "load", this.$params.b);
        r6.putExt("plugin_launcher", "" + com.yy.appbase.account.b.n());
        com.yy.base.logger.m.l("PluginService", "loadPlugin onResponse, update plugin, " + r6, new Object[0]);
        PluginService.fi(this.this$0, r6);
    L10:
        com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a r7 = this.$callback;
        if (r7 == null) goto L13;
        r7.onSuccess();
    L13:
        Integer r8 = r0.type;
        if (r8 != null) goto L17;
    L18:
        Integer r9 = r0.type;
        if (r9 != null) goto L22;
    L23:
        Integer r10 = r0.type;
        if (r10 != null) goto L27;
    L28:
        Integer r11 = r0.type;
        if (r11 != null) goto L32;
    L34:
        PluginService.bi(this.this$0);
    L36:
        ChannelPluginData r3 = this.$beforePluginData;
        String r4 = com.yy.base.env.l.z();
        Intrinsics.checkNotNullExpressionValue(r4, "getVoiceRoomId()");
        final com.yy.hiyo.channel.module.endpage.data.a r12 = new com.yy.hiyo.channel.module.endpage.data.a(r3, r4, PluginService.Wh(this.this$0).x3(), null);
        com.yy.base.taskexecutor.u.X(new t(r12), 100);
        return;
    L32:
        if (r11.intValue() != 103) goto L34;
    L35:
        PluginService.Th(this.this$0, 2000);
        goto L36
    L27:
        if (r10.intValue() == 102) goto L35;
    L22:
        if (r9.intValue() == 300) goto L35;
    L17:
        if (r8.intValue() == 100) goto L35;
    L6:
        if (r1.intValue() != r2) goto L9;
        if (Intrinsics.c(r0.pid, PluginService.Zh(this.this$0).getId()) == true) goto L10;
        goto L9
    }
}
