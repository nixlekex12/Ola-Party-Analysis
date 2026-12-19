package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.f2;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetPermitReq;
import net.ihago.channel.srv.callact.PermitCheckSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelActivityEvent extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final Companion e = null;

    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(Companion r0, com.yy.hiyo.channel.cbase.context.c r1) {
            r0.f(r1);
        }

        private final boolean d(com.yy.hiyo.channel.base.service.e0 r1) {
            return ChannelDefine.b(r1.R2().yf().mode);
        }

        private final void f(com.yy.hiyo.channel.cbase.context.c<?> r11) {
            if (r11.isDestroy() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.cactivity.base.service.g r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).F3();
            String r2 = r11.getChannel().e();
            Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.channel.channelId");
            r0.c(new com.yy.hiyo.cactivity.base.param.d(r2));
            com.yy.hiyo.cactivity.base.report.a r4 = com.yy.hiyo.cactivity.base.report.a.a;
            ChannelInfo r12 = r11.getChannel().t().baseInfo;
            if (r12 == null) goto L8;
            String r13 = r12.getChannelId();
        L9:
            com.yy.hiyo.cactivity.base.report.a.f(r4, "entrance_click", r13, null, 4, null);
            return;
        L8:
            r13 = null;
            goto L9
        }

        public final void b(@NotNull final com.yy.hiyo.channel.cbase.context.c<?> r5) {
            Intrinsics.checkNotNullParameter(r5, "mvpContext");
            com.yy.hiyo.channel.base.service.e0 r0 = r5.getChannel();
            Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel");
            ChannelInfo r1 = r0.t().baseInfo;
            if (r1 == null) goto L5;
            String r2 = r1.getChannelId();
        L6:
            String r3 = CommonExtensionsKt.h(r2);
            if (r3 == null) goto L15;
            Companion r4 = ChannelActivityEvent.e;
            if (r4.d(r0) == false) goto L12;
        L10:
            r4.f(r5);
            return;
        L12:
            if (r0.t3().S1() == false) goto L10;
            GetPermitReq r6 = new GetPermitReq.Builder().source(Integer.valueOf(PermitCheckSource.PCS_ROOM_CREATE.getValue())).cid(r3).build();
            com.yy.hiyo.proto.p0.a r7 = com.yy.hiyo.proto.p0.a;
            Object r8 = net.ihago.channel.srv.callact.a.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r8, "T::class.java.newInstance()");
            Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
            ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r8)).q(r6).a().a(new ChannelActivityEvent$Companion$handleJumpAct$1$1(r5)).a(ChannelActivityEvent$Companion$handleJumpAct$1$2.INSTANCE);
            return;
        L15:
            return;
        L5:
            r2 = null;
            goto L6
        }

        public final void c(@NotNull com.yy.hiyo.channel.base.service.e0 r6, @NotNull final Function1<? super Boolean, Unit> r7) {
            Intrinsics.checkNotNullParameter(r6, "channel");
            Intrinsics.checkNotNullParameter(r7, "callback");
            if (d(r6) == false) goto L18;
            boolean r0 = r6.t().baseInfo.isFamily();
            d1 r8 = r6.t3();
            boolean r1 = true;
            if (r8 != null) goto L7;
        L9:
            boolean r9 = false;
        L10:
            if (r0 == true) goto L15;
            if (r9 == false) goto L15;
            if (f2.d.a() == false) goto L15;
        L16:
            r7.invoke(Boolean.valueOf(r1));
            return;
        L15:
            r1 = false;
            goto L16
        L7:
            if (r8.O(com.yy.appbase.account.b.n()) != true) goto L9;
            r9 = true;
            goto L10
        L18:
            d1 r2 = r6.t3();
            if (r2 == null) goto L21;
            Boolean r3 = Boolean.valueOf(r2.S1());
        L22:
            boolean r4 = com.yy.appbase.extension.a.a(r3);
            com.yy.hiyo.cactivity.base.service.e r5 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q();
            String r10 = r6.e();
            Intrinsics.checkNotNullExpressionValue(r10, "channel.channelId");
            if (r4 == false) goto L25;
            Function1<com.yy.hiyo.cactivity.base.bean.d, Unit> r11 = new ChannelActivityEvent$Companion$hasPermission$1(r7);
        L26:
            r5.c(r10, r11);
            return;
        L25:
            r11 = new ChannelActivityEvent$Companion$hasPermission$2(r7);
            goto L26
        L21:
            r3 = null;
            goto L22
        }

        public final boolean e(@NotNull com.yy.hiyo.channel.base.service.e0 r2) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return r2.x().z0();
        }
    }

    static {
        e = new Companion(null);
    }

    public ChannelActivityEvent() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(ChannelActivityEvent r0) {
        return r0.t();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.c_a_entrance_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.c_a_entrance_title)");
        r6.C(r0);
        if (u() == false) goto L5;
        int r1 = R.drawable.icon_channel_party;
    L6:
        r6.s(r1);
        return r6;
    L5:
        r1 = R.drawable.icon_room_activity;
        goto L6
    }

    private final boolean u() {
        return ChannelDefine.b(i().R2().yf().mode);
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.CHANNEL_ACTIVITY;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if ((r3 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L5;
        com.yy.hiyo.channel.cbase.context.c r5 = (com.yy.hiyo.channel.cbase.context.c) r3;
    L6:
        if (r5 == null) goto L11;
        final com.yy.hiyo.channel.base.service.e0 r6 = r5.getChannel();
        if (r6 == null) goto L12;
        e.c(r6, new ChannelActivityEvent$checkPermission$1$1(r6, r4, this));
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        e.b(j());
    }
}
