package com.yy.hiyo.channel.component.channelactivity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.i;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RoomActivityGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public RoomActivityGuidePresenter() {
    }

    public static final /* synthetic */ void jf(RoomActivityGuidePresenter r0) {
        r0.lf();
    }

    private final void lf() {
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r0 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a();
        String r1 = x0.k(R.string.tips_room_activity_guide_create);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…om_activity_guide_create)");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r2 = r0.g(r1);
        String r3 = x0.k(R.string.btn_room_activity_guide_create);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.btn_room_activity_guide_create)");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r4 = r2.e(r3).w(this).f();
        j r5 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        g r6 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        e0 r7 = getChannel();
        if (r7 == null) goto L9;
        ChannelDetailInfo r8 = r7.t();
        if (r8 == null) goto L9;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L9;
        String r10 = r9.gid;
    L10:
        GrabCusPacketMsg r11 = r6.p(r10, r4, 0, 0);
        if (r5 == null) goto L14;
        r5.b8(r11);
        return;
    L14:
        return;
    L9:
        r10 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((d) ServiceManagerProxy.getService(d.class)).Q().c(e(), new RoomActivityGuidePresenter$onPageAttach$1(this));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(i r1, Object r2) {
        kf((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    public void kf(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        ((d) ServiceManagerProxy.getService(d.class)).Ht().a(new com.yy.hiyo.cactivity.base.param.a(e()));
    }
}
