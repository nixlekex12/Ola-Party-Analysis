package com.yy.hiyo.channel.plugins.radio.fansclub;

import android.text.TextUtils;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.n;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fans_club.Badge;
import net.ihago.money.api.fans_club.ChannelInvitation;
import net.ihago.money.api.fans_club.Club;
import net.ihago.money.api.fans_club.CommonFloatingMsg;
import net.ihago.money.api.fans_club.CommonFullFloatingMsg;
import net.ihago.money.api.fans_club.FansClubInvitationFloatingMsg;
import net.ihago.money.api.fans_club.FansClubPushMsg;
import net.ihago.money.api.fans_club.LvConfigRsp;
import net.ihago.money.api.fans_club.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class FansClubPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<q> i;

    @NotNull
    private final b j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.callback.f<FansClubPushMsg> {
        final /* synthetic */ FansClubPresenter a;

        public static final class a implements n {
            final /* synthetic */ FansClubPushMsg a;
            final /* synthetic */ FansClubPresenter b;

            a(FansClubPushMsg r1, FansClubPresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.n
            public void a(@NotNull ChannelUser r4) {
                Intrinsics.checkNotNullParameter(r4, "user");
                if (r4.roleType >= 5) goto L6;
                ChannelInvitation r1 = this.a.channelInvitation;
                Intrinsics.checkNotNullExpressionValue(r1, "notify.channelInvitation");
                com.yy.hiyo.channel.anchorfansclub.floatmsg.d r5 = new com.yy.hiyo.channel.anchorfansclub.floatmsg.d(10, r1);
                ((IRevenueToolsModulePresenter) this.b.getPresenter(IRevenueToolsModulePresenter.class)).kf(r5);
                return;
            }

            @Override // com.yy.hiyo.channel.base.service.n
            public void b(long r3, @Nullable String r5) {
                m.l("FansClubPresenter", "Uri.UriChannelInvitation getRole fail code: " + r3 + " msg: " + r5, new Object[0]);
            }
        }

        b(FansClubPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(FansClubPresenter r0) {
            c(r0);
        }

        private static final void c(FansClubPresenter r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FansClubPresenter.mf(r3).m();
            FansClubPresenter.mf(r3).k(r3.K());
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void b(@NotNull FansClubPushMsg r26) {
            Intrinsics.checkNotNullParameter(r26, "notify");
            Integer r3 = r26.uri;
            int r4 = Uri.UriChannelInvitation.getValue();
            if (r3 != null) goto L6;
        L10:
            int r5 = Uri.UriCommonFloatingMsg.getValue();
            if (r3 != null) goto L14;
        L22:
            int r6 = Uri.UriCommonFullFloatingMsg.getValue();
            if (r3 != null) goto L26;
        L50:
            int r7 = Uri.UriFansClubJoin.getValue();
            if (r3 != null) goto L54;
        L58:
            int r8 = Uri.UriFansClubQuit.getValue();
            Object r9 = null;
            if (r3 != null) goto L62;
        L91:
            int r10 = Uri.UriStarLevelUp.getValue();
            if (r3 != null) goto L95;
        L114:
            int r11 = Uri.UriFansClubCreate.getValue();
            if (r3 != null) goto L118;
        L127:
            int r12 = Uri.UriFansClubInvitationFloatingMsg.getValue();
            if (r3 != null) goto L131;
            return;
        L131:
            if (r3.intValue() != r12) goto L177;
            FansClubInvitationFloatingMsg r13 = r26.fansClubInvitationFloatingMsg;
            if (r13 == null) goto L178;
            FansClubPresenter r14 = this.a;
            if (r14.isDestroyed() == false) goto L137;
            return;
        L137:
            Boolean r15 = r13.is_bubble;
            Intrinsics.checkNotNullExpressionValue(r15, "it.is_bubble");
            if (r15.booleanValue() == false) goto L140;
            ((RadioSeatPresenter) r14.getPresenter(RadioSeatPresenter.class)).jh();
            return;
        L140:
            FansClubInvitationFloatingMsg r0 = r26.fansClubInvitationFloatingMsg;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.fansClubInvitationFloatingMsg");
            String r16 = x0.l(R.string.fans_club_guide_invite_tips_text, new Object[]{r13.name});
            Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.fans_…nvite_tips_text, it.name)");
            ((IRevenueToolsModulePresenter) r14.getPresenter(IRevenueToolsModulePresenter.class)).kf(new com.yy.hiyo.channel.anchorfansclub.floatmsg.c(r0, r16));
            return;
        L178:
            return;
        L177:
            return;
        L118:
            if (r3.intValue() != r11) goto L127;
            Club r1 = r26.fansClubCreate.club;
            if (r1 == null) goto L174;
            Long r2 = r1.anchor.uid;
            long r17 = this.a.K();
            if (r2 != null) goto L125;
            return;
        L125:
            if (r2.longValue() != r17) goto L175;
            t<com.yy.hiyo.channel.base.bean.fansgroup.a> r18 = FansClubPresenter.mf(this.a).a();
            com.yy.hiyo.channel.base.bean.fansgroup.a.b r19 = com.yy.hiyo.channel.base.bean.fansgroup.a.e;
            Intrinsics.checkNotNullExpressionValue(r1, "club");
            r18.q(r19.a(r1));
            m.l("FansClubPresenter", "notify fans club create, clubName: " + r1.name, new Object[0]);
            return;
        L175:
            return;
        L174:
            return;
        L95:
            if (r3.intValue() != r10) goto L114;
            Badge r20 = r26.starLevelUp.badge;
            if (r20 == null) goto L172;
            List<FansBadgeBean> r21 = FansClubPresenter.mf(this.a).g().f();
            if (r21 == null) goto L113;
            Iterator<T> r22 = r21.iterator();
        L102:
            if (r22.hasNext() == false) goto L112;
            Object r23 = r22.next();
            long r110 = ((FansBadgeBean) r23).a();
            Long r24 = r20.anchor_uid;
            if (r24 != null) goto L107;
        L109:
            boolean r25 = false;
        L110:
            if (r25 == false) goto L102;
            r9 = r23;
            goto L112
        L107:
            if (r110 != r24.longValue()) goto L109;
            r25 = true;
        L112:
            FansBadgeBean r27 = (FansBadgeBean) r9;
        L113:
            AnchorFansGroupModel r28 = FansClubPresenter.mf(this.a);
            Long r29 = r20.anchor_uid;
            Intrinsics.checkNotNullExpressionValue(r29, "badge.anchor_uid");
            long r30 = r29.longValue();
            Integer r31 = r20.lv;
            Intrinsics.checkNotNullExpressionValue(r31, "badge.lv");
            r28.n(r30, r31.intValue());
            m.l("FansClubPresenter", "notify fans level up, anchorUid: " + r20.anchor_uid + " lv: " + r20.lv + " again: " + r26.levelUp.again, new Object[0]);
            return;
        L172:
            return;
        L62:
            if (r3.intValue() != r8) goto L91;
            Club r32 = r26.fansClubQuit.club;
            if (r32 == null) goto L170;
            FansBadgeBean r33 = FansClubPresenter.mf(this.a).b().f();
            if (r33 == null) goto L68;
            Long r34 = Long.valueOf(r33.a());
        L70:
            if (Intrinsics.c(r34, r32.anchor.uid) == false) goto L72;
            FansClubPresenter.mf(this.a).b().q(null);
        L72:
            List<FansBadgeBean> r35 = FansClubPresenter.mf(this.a).g().f();
            if (r35 == null) goto L90;
            Iterator<T> r36 = r35.iterator();
        L76:
            if (r36.hasNext() == false) goto L86;
            Object r37 = r36.next();
            long r111 = ((FansBadgeBean) r37).a();
            Long r112 = r32.anchor.uid;
            if (r112 != null) goto L81;
        L83:
            boolean r113 = false;
        L84:
            if (r113 == false) goto L76;
        L87:
            FansBadgeBean r38 = (FansBadgeBean) r37;
            if (r38 == null) goto L90;
            r35.remove(r38);
            goto L90
        L81:
            if (r111 != r112.longValue()) goto L83;
            r113 = true;
            goto L84
        L86:
            r37 = null;
        L90:
            FansClubPresenter.mf(this.a).g().q(r35);
            FansClubPresenter.mf(this.a).c().q(null);
            m.l("FansClubPresenter", "notify quit club, anchorUid: " + r32.anchor + " name: " + r32.name, new Object[0]);
            return;
        L68:
            r34 = null;
            goto L70
        L170:
            return;
        L54:
            if (r3.intValue() != r7) goto L58;
            Club r39 = r26.fansClubJoin.club;
            if (r39 == null) goto L168;
            final FansClubPresenter r40 = this.a;
            u.r(new l(r40), 600);
            m.l("FansClubPresenter", "notify joined club, anchorUid: " + r39.anchor + " name: " + r39.name, new Object[0]);
            return;
        L168:
            return;
        L26:
            if (r3.intValue() != r6) goto L50;
            m.l("FansClubPresenter", "notify fans float, notify: " + r26.commonFullFloatingMsg, new Object[0]);
            CommonFullFloatingMsg r41 = r26.commonFullFloatingMsg;
            if (r41 == null) goto L166;
            FansClubPresenter r42 = this.a;
            long r43 = 0;
            if (TextUtils.isEmpty(r41.ext) == false) goto L148;
            long r210 = 0;
            int r211 = 0;
            boolean r212 = false;
            boolean r213 = false;
        L49:
            String r114 = r41.title;
            String r115 = r41.content;
            String r44 = r41.icon;
            String r45 = r41.jump_url;
            String r46 = r41.btn_text;
            String r47 = r41.anchor.avatar;
            Intrinsics.checkNotNullExpressionValue(r47, "it.anchor.avatar");
            ((IRevenueToolsModulePresenter) r42.getPresenter(IRevenueToolsModulePresenter.class)).kf(new com.yy.hiyo.channel.anchorfansclub.floatmsg.b(r114, r115, r44, r45, r46, r47, r211, r212, r213, r210));
            return;
        L148:
            JSONObject r48 = com.yy.base.utils.json.a.f(r41.ext);     // Catch: Exception -> L42
            int r116 = r48.optInt("prop_id");     // Catch: Exception -> L42
            boolean r117 = r48.optBoolean("is_open_gift_panel");     // Catch: Exception -> L40
            boolean r118 = r48.optBoolean("is_select_prop_packet_tab");     // Catch: Exception -> L38
            r43 = r48.optLong("selected_uid");     // Catch: Exception -> L36
        L47:
            r210 = r43;
            r211 = r116;
            r212 = r117;
            r213 = r118;
        L36:
            e = e;
        L46:
            m.l("FansClubPresenter", "from %s", new Object[]{e.toString()});
        L38:
            e = e;
        L45:
            r118 = false;
        L40:
            e = e;
        L44:
            r117 = false;
        L42:
            e = e;
            r116 = 0;
            goto L44
        L166:
            return;
        L14:
            if (r3.intValue() != r5) goto L22;
            m.l("FansClubPresenter", "notify fans commonmsg, msg: " + r26.commonFloatingMsg, new Object[0]);
            if (r26.commonFloatingMsg == null) goto L162;
            FansClubPresenter r49 = this.a;
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r50 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            CommonFloatingMsg r51 = r26.commonFloatingMsg;
            BaseImMsg r52 = r50.H(r51.anchor.avatar, r51.content, r51.jump_url, r51.btn_text);
            if (r52 == null) goto L163;
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r53 = ((IPublicScreenModulePresenter) r49.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r53 == null) goto L164;
            r53.b8(r52);
            return;
        L164:
            return;
        L163:
            return;
        L162:
            return;
        L6:
            if (r3.intValue() != r4) goto L10;
            if (r26.channelInvitation == null) goto L160;
            o r54 = this.a.getChannel().r3();
            String r55 = r26.channelInvitation.cid;
            Intrinsics.checkNotNullExpressionValue(r55, "notify.channelInvitation.cid");
            r54.z5(r55, com.yy.appbase.account.b.n(), new a(r26, this.a));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "join_club_foatinglayer_show"));
            m.l("FansClubPresenter", "notify invite fans group, cid: " + r26.channelInvitation.cid, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.fans_club";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            b((FansClubPushMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        k = new a(null);
    }

    public FansClubPresenter() {
        this.h = kotlin.k.a(LazyThreadSafetyMode.NONE, FansClubPresenter$fansDataModel$2.INSTANCE);
        this.i = new i(this);
        this.j = new b(this);
    }

    public static /* synthetic */ void jf(FansClubPresenter r0, q r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void kf(Boolean r0) {
        yf(r0);
    }

    public static /* synthetic */ void lf(FansClubPresenter r0, com.yy.hiyo.channel.base.bean.fansgroup.a r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ AnchorFansGroupModel mf(FansClubPresenter r0) {
        return r0.sf();
    }

    private final AnchorFansGroupModel sf() {
        return (AnchorFansGroupModel) this.h.getValue();
    }

    private final void vf() {
        sf().a().j(mo770getLifeCycleOwner(), new k(this));
    }

    private static final void wf(FansClubPresenter r1, com.yy.hiyo.channel.base.bean.fansgroup.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        r1.sf().e().q(Boolean.FALSE);
        return;
    L5:
        r1.sf().e().q(Boolean.valueOf(r1.uf()));
    }

    private static final void xf(FansClubPresenter r2, q r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.b != q.b.j0) goto L12;
        SysTextMsg r4 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().y(r3.c.G.c);
        if (r4 == null) goto L13;
        IPublicScreenModulePresenter r5 = (IPublicScreenModulePresenter) r2.getPresenter(IPublicScreenModulePresenter.class);
        if (r5 == null) goto L14;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r6 = r5.pf();
        if (r6 == null) goto L15;
        r6.b8(r4);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private static final void yf(Boolean r2) {
        com.yy.hiyo.channel.anchorfansclub.b r0 = (com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class);
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r0.Zm(r2.booleanValue());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        super.Fc(r4, r5);
        if (r5 == false) goto L5;
        return;
    L5:
        vf();
        sf().h();
        sf().l();
        sf().i(K());
        if (com.yy.appbase.account.b.n() == K()) goto L8;
        sf().m();
        sf().j();
        sf().k(K());
    L8:
        nf().j(mo770getLifeCycleOwner(), new j());
    }

    public final long K() {
        long r0 = getChannel().t3().K();
        e0 r1 = getChannel();
        if (r0 == 0) goto L6;
        return r1.t3().K();
    L6:
        return r1.getOwnerUid();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r.o().B(this.j);
        getChannel().k3(this.i);
    }

    public final boolean jb() {
        if (getChannel().R2().yf().isVideoMode() == true) goto L5;
    L7:
        return false;
    L5:
        if (K() == com.yy.appbase.account.b.n()) goto L7;
        return true;
    }

    @NotNull
    public final t<Boolean> nf() {
        return sf().e();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        nf().p(mo770getLifeCycleOwner());
        r.o().S(this.j);
        getChannel().e3(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Nullable
    public final List<FansBadgeBean> pf() {
        return sf().g().f();
    }

    @Nullable
    public final com.yy.hiyo.channel.base.bean.fansgroup.a qf() {
        return sf().a().f();
    }

    @Nullable
    public final FansBadgeBean rf() {
        return sf().b().f();
    }

    @Nullable
    public final LvConfigRsp.JoinCondition tf() {
        return sf().f().f();
    }

    public final boolean uf() {
        if (getChannel().R2().yf().isVideoMode() == false) goto L16;
        com.yy.hiyo.channel.base.bean.fansgroup.a r0 = sf().a().f();
        if (r0 == null) goto L7;
        String r1 = r0.b();
    L8:
        if (r1 != null) goto L10;
    L13:
        boolean r2 = true;
    L14:
        if (r2 == true) goto L16;
        return true;
    L10:
        if (r1.length() == 0) goto L13;
        r2 = false;
        goto L14
    L7:
        r1 = null;
    L16:
        return false;
    }

    public final void x2(@Nullable FansBadgeBean r2) {
        sf().o(r2);
    }

    public final void zf() {
        sf().i(K());
    }
}
