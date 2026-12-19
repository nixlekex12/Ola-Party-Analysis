package com.yy.hiyo.channel.component.groupparty;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelExtInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.base.dataprovider.e;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GroupPartyPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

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

    public GroupPartyPresenter() {
    }

    private final void jf() {
        e0 r0 = getChannel();
        boolean r1 = true;
        if (r0 == null) goto L9;
        d1 r2 = r0.t3();
        if (r2 == null) goto L9;
        if (r2.N() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L24;
        e0 r4 = getChannel();
        if (r4 == null) goto L20;
        ChannelDetailInfo r5 = r4.t();
        if (r5 == null) goto L20;
        ChannelExtInfo r6 = r5.extInfo;
        if (r6 == null) goto L20;
        if (r6.isShareRoomToGroup != true) goto L20;
    L21:
        if (r1 == false) goto L25;
        lf();
        return;
    L25:
        return;
    L20:
        r1 = false;
        goto L21
    L24:
        return;
    L9:
        r3 = false;
        goto L10
    }

    private final HagoShareData kf(ChannelInfo r31) {
        String r1 = r31.roomAvatar;
        String r3 = null;
        if (r.e(r1) == false) goto L10;
        g0 r2 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r2 == null) goto L9;
        UserInfoKS r4 = r2.u3(b.n());
        if (r4 == null) goto L9;
        r1 = r4.avatar;
    L9:
        r1 = null;
    L10:
        String r5 = x0.k(R.string.title_share_invite_to_voice_channle);
        String r6 = x0.k(R.string.tips_share_enter_room);
        String r7 = "team_up_room";
        if (getChannel().s3().Wc() == false) goto L18;
        r5 = x0.k(R.string.tip_share_team_up_title);
        r6 = x0.k(R.string.tip_share_team_up_content);
        GameInfo r8 = getChannel().s3().l();
        if (r8 == null) goto L21;
        String r9 = r8.getIconUrl();
        if (r9 == null) goto L21;
        String r13 = r5;
        String r15 = r6;
        r1 = r9;
    L22:
        HagoShareData.c r10 = HagoShareData.Companion;
        long r11 = b.n();
        String r12 = r31.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r12, "channelInfo.channelId");
        Intrinsics.checkNotNullExpressionValue(r13, "title");
        String r14 = r31.name;
        Intrinsics.checkNotNullExpressionValue(r14, "channelInfo.name");
        Intrinsics.checkNotNullExpressionValue(r15, RemoteMessageConst.Notification.CONTENT);
        String r0 = p1.o(com.yy.base.env.a.a() + "channel/exactlyChannel?channelId=%s&show_guide=false&%s=%s&%s=%s", new Object[]{r31.getChannelId(), "isBackToGroup", Boolean.TRUE, "channel_entry", 154});
        Intrinsics.checkNotNullExpressionValue(r0, "format(\n                …传的entry值不合理\n            )");
        Intrinsics.checkNotNullExpressionValue(r1, "avatar");
        HagoShareData.a r16 = new HagoShareData.a(1, r7, r11, r12, r13, r14, r15, r0, r1, 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r16.C(0);
        e0 r17 = getChannel();
        if (r17 == null) goto L29;
        com.yy.hiyo.channel.base.service.plugin.a r18 = r17.R2();
        if (r18 == null) goto L29;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L29;
        String r20 = r19.getPluginId();
    L30:
        if (r20 != null) goto L32;
        r20 = "";
    L33:
        r16.I(r20);
        e0 r21 = getChannel();
        if (r21 == null) goto L38;
        EnterParam r22 = r21.v();
        if (r22 == null) goto L38;
        r3 = r22.backRoomId;
    L38:
        r16.N(r3);
        r16.K(2);
        return r16.a();
    L32:
        Intrinsics.checkNotNullExpressionValue(r20, "channel?.pluginService?.…luginData?.pluginId ?: \"\"");
    L29:
        r20 = null;
    L21:
        r13 = r5;
        r15 = r6;
        goto L22
    L18:
        if (ChannelDefine.n(getChannel().R2().yf().mode) == false) goto L20;
        r5 = x0.k(R.string.title_share_invite_to_live_room);
        r7 = "live_channel";
        goto L21
    L20:
        r7 = "voice_channel";
        goto L21
    }

    private final void lf() {
        e0 r0 = getChannel();
        ChannelExtInfo r1 = null;
        if (r0 == null) goto L7;
        ChannelDetailInfo r2 = r0.t();
        if (r2 == null) goto L7;
        ChannelInfo r3 = r2.baseInfo;
    L9:
        if (r3 != null) goto L12;
        m.d("GroupPartyPresenter", "shareRoomToGroup info=null", new Object[0]);
        return;
    L12:
        e0 r4 = getChannel();
        if (r4 == null) goto L17;
        ChannelDetailInfo r5 = r4.t();
        if (r5 == null) goto L17;
        ChannelInfo r6 = r5.baseInfo;
    L18:
        Intrinsics.e(r6);
        if (r6.enterMode == 2) goto L32;
        e r7 = new e();
        r7.h(kf(r6));
        c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L23;
        ((com.yy.hiyo.share.base.c) r8.U(com.yy.hiyo.share.base.c.class)).VE(16, r7);
    L23:
        e0 r9 = getChannel();
        if (r9 == null) goto L28;
        ChannelDetailInfo r10 = r9.t();
        if (r10 == null) goto L28;
        r1 = r10.extInfo;
    L28:
        if (r1 == null) goto L33;
        r1.isShareRoomToGroup = false;
        return;
    L33:
        return;
    L32:
        return;
    L17:
        r6 = null;
    L7:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        jf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
