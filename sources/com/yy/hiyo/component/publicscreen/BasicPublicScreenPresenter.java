package com.yy.hiyo.component.publicscreen;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.IMMsgItem;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.j9;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.IndieGameMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TextImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.voicechat.VoiceChatPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.bean.MedalConfig;
import com.yy.hiyo.component.publicscreen.msg.BaseRobotMsg;
import com.yy.hiyo.component.publicscreen.msg.GameLobbyResultMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetHelloMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotAtMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotMentionAllMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotSystemMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotTextImageMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBbsCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBigCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareLinkMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareSmallCardMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpRoomMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class BasicPublicScreenPresenter extends InterceptPublicScreenPresenter {

    @NotNull
    public static final a L = null;
    private boolean B;
    private boolean C;
    private boolean D;

    @Nullable
    private com.yy.hiyo.component.publicscreen.biz.d E;

    @Nullable
    private com.yy.hiyo.channel.base.service.v0.h F;
    private boolean G;

    @NotNull
    private final b H;

    @NotNull
    private final kotlin.j I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private View f960J;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q> K;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.component.publicscreen.callback.a {
        final /* synthetic */ BasicPublicScreenPresenter a;

        b(BasicPublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.a
        public void I0(@NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.e r2) {
            Intrinsics.checkNotNullParameter(r2, "matcher");
            this.a.I0(r2);
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.a
        public void a(@NotNull BaseImMsg r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            if (r3 == false) goto L5;
            this.a.b8(r2);
        L5:
            this.a.U3(r2);
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.publicscreen.callback.f {
        c() {
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.f
        public boolean a(@NotNull BaseImMsg r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
            if ((r1 instanceof PureTextMsg) == false) goto L5;
        L15:
            return false;
        L5:
            if ((r1 instanceof ImageMsg) == true) goto L15;
            if ((r1 instanceof SysTextMsg) == true) goto L15;
            if ((r1 instanceof IndieGameMsg) == true) goto L15;
            if ((r1 instanceof VoiceMsg) == true) goto L15;
            if ((r1 instanceof BigFaceMsg) == true) goto L15;
            return true;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.channel.base.service.v0.d {
        final /* synthetic */ BasicPublicScreenPresenter a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ boolean b;
            final /* synthetic */ boolean c;
            final /* synthetic */ com.yy.hiyo.channel.base.service.v0.h d;
            final /* synthetic */ List f;
            final /* synthetic */ BasicPublicScreenPresenter g;

            public a(String r1, boolean r2, boolean r3, com.yy.hiyo.channel.base.service.v0.h r4, List r5, BasicPublicScreenPresenter r6) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
                this.g = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder r0 = new StringBuilder();
                r0.append("onMsgs, channelId:");
                r0.append(this.a);
                r0.append(", hasMore:");
                r0.append(this.b);
                r0.append(", nextFromColdData:");
                r0.append(this.c);
                r0.append(", nextTs:");
                com.yy.hiyo.channel.base.service.v0.h r1 = this.d;
                Long r2 = null;
                if (r1 == null) goto L5;
                Long r3 = Long.valueOf(r1.b());
            L6:
                r0.append(r3);
                r0.append(", msgSize:");
                List r4 = this.f;
                if (r4 == null) goto L9;
                Integer r5 = Integer.valueOf(r4.size());
            L10:
                r0.append(r5);
                r0.append(", previousLoadTs:");
                com.yy.hiyo.channel.base.service.v0.h r6 = BasicPublicScreenPresenter.rh(this.g);
                if (r6 == null) goto L13;
                r2 = Long.valueOf(r6.b());
            L13:
                r0.append(r2);
                com.yy.base.logger.m.l("BasicPublicScreenPresenter", r0.toString(), new Object[0]);
                BasicPublicScreenPresenter.wh(this.g, this.c);
                BasicPublicScreenPresenter.uh(this.g, this.d);
                ArrayList r7 = new ArrayList();
                List r8 = this.f;
                boolean r9 = true;
                if (r8 == null) goto L23;
                r7.addAll(r8);
                BasicPublicScreenPresenter r10 = this.g;
                List<BaseImMsg> r11 = this.f;
                Intrinsics.e(r11);
                if (this.b == false) goto L18;
            L21:
                boolean r12 = true;
            L22:
                r10.Tf(r11, r12);
                goto L23
            L18:
                if (this.c == true) goto L21;
                r12 = false;
            L23:
                PublicScreenView r13 = this.g.gg();
                if (r13 != null) goto L26;
            L32:
                PublicScreenView r14 = this.g.gg();
                if (r14 == null) goto L36;
                r14.I0();
            L36:
                if (BasicPublicScreenPresenter.sh(this.g) == false) goto L38;
                this.g.Xg();
            L38:
                BasicPublicScreenPresenter.vh(this.g, false);
                this.g.pg().q(r7);
                this.g.pg().p(r7);
                this.g.pg().r(r7);
                if (BasicPublicScreenPresenter.th(this.g) == true) goto L41;
            L43:
                BasicPublicScreenPresenter.xh(this.g, false);
                return;
            L41:
                if (this.g.isDestroyed() == true) goto L43;
                ((TeamUpGuidePresenter) this.g.getPresenter(TeamUpGuidePresenter.class)).lf();
                goto L43
            L26:
                if (this.b == false) goto L28;
            L31:
                r13.setRefreshEnable(r9);
                goto L32
            L28:
                if (this.c == true) goto L31;
                r9 = false;
                goto L31
            L9:
                r5 = null;
                goto L10
            L5:
                r3 = null;
                goto L6
            }
        }

        d(BasicPublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void a(@Nullable String r9, boolean r10, boolean r11, @Nullable com.yy.hiyo.channel.base.service.v0.h r12, @Nullable List<BaseImMsg> r13) {
            BasicPublicScreenPresenter r6 = this.a;
            if (com.yy.base.taskexecutor.u.O() == false) goto L43;
            StringBuilder r0 = new StringBuilder();
            r0.append("onMsgs, channelId:");
            r0.append(r9);
            r0.append(", hasMore:");
            r0.append(r10);
            r0.append(", nextFromColdData:");
            r0.append(r11);
            r0.append(", nextTs:");
            Long r14 = null;
            if (r12 == null) goto L7;
            Long r1 = Long.valueOf(r12.b());
        L8:
            r0.append(r1);
            r0.append(", msgSize:");
            if (r13 == null) goto L11;
            Integer r2 = Integer.valueOf(r13.size());
        L12:
            r0.append(r2);
            r0.append(", previousLoadTs:");
            com.yy.hiyo.channel.base.service.v0.h r3 = BasicPublicScreenPresenter.rh(r6);
            if (r3 == null) goto L15;
            r14 = Long.valueOf(r3.b());
        L15:
            r0.append(r14);
            com.yy.base.logger.m.l("BasicPublicScreenPresenter", r0.toString(), new Object[0]);
            BasicPublicScreenPresenter.wh(r6, r11);
            BasicPublicScreenPresenter.uh(r6, r12);
            ArrayList r15 = new ArrayList();
            boolean r16 = true;
            if (r13 == null) goto L24;
            r15.addAll(r13);
            if (r10 == true) goto L22;
            if (r11 == true) goto L22;
            boolean r4 = false;
        L23:
            r6.Tf(r13, r4);
        L22:
            r4 = true;
        L24:
            PublicScreenView r17 = r6.gg();
            if (r17 == null) goto L31;
            if (r10 == true) goto L30;
            if (r11 == true) goto L30;
            r16 = false;
        L30:
            r17.setRefreshEnable(r16);
        L31:
            PublicScreenView r18 = r6.gg();
            if (r18 == null) goto L35;
            r18.I0();
        L35:
            if (BasicPublicScreenPresenter.sh(r6) == false) goto L37;
            r6.Xg();
        L37:
            BasicPublicScreenPresenter.vh(r6, false);
            r6.pg().q(r15);
            r6.pg().p(r15);
            r6.pg().r(r15);
            if (BasicPublicScreenPresenter.th(r6) == true) goto L40;
        L42:
            BasicPublicScreenPresenter.xh(r6, false);
            return;
        L40:
            if (r6.isDestroyed() == true) goto L42;
            ((TeamUpGuidePresenter) r6.getPresenter(TeamUpGuidePresenter.class)).lf();
            goto L42
        L11:
            r2 = null;
            goto L12
        L7:
            r1 = null;
            goto L8
        L43:
            com.yy.base.taskexecutor.u.W(new a(r9, r10, r11, r12, r13, r6));
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        @Nullable
        public BaseImMsg b(@Nullable String r1, @Nullable IMMsgItem r2, @Nullable ChannelPushContent r3) {
            return j.C0(r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public boolean c(@Nullable IMMsgItem r1) {
            return j.y0(r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void onError(@Nullable String r3, int r4, @Nullable String r5) {
            com.yy.base.logger.m.d("BasicPublicScreenPresenter", "channelId:" + r3 + ", code:" + r4 + ", tips:" + r5, new Object[0]);
            PublicScreenView r6 = this.a.gg();
            if (r6 == null) goto L6;
            r6.I0();
            return;
        }
    }

    public static final class e implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ BasicPublicScreenPresenter a;

        e(BasicPublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            com.yy.hiyo.channel.base.service.e0 r0 = this.a.getChannel();
            EnterParam r1 = null;
            if (r0 == null) goto L7;
            EnterParam r2 = r0.v();
            if (r2 == null) goto L7;
            Boolean r3 = Boolean.valueOf(r2.forceRePullMsg);
        L9:
            if (com.yy.appbase.extension.a.a(r3) == false) goto L19;
            com.yy.hiyo.channel.base.service.e0 r4 = this.a.getChannel();
            if (r4 == null) goto L14;
            r1 = r4.v();
        L14:
            if (r1 == null) goto L17;
            r1.forceRePullMsg = false;
        L17:
            this.a.Kg(0);
            return;
        L19:
            return;
        L7:
            r3 = null;
            goto L9
        }
    }

    static {
        L = new a(null);
    }

    public BasicPublicScreenPresenter() {
        this.B = true;
        this.D = true;
        this.H = new b(this);
        this.I = kotlin.k.b(new BasicPublicScreenPresenter$mBinder$2(this));
        this.K = new com.yy.hiyo.component.publicscreen.a(this);
    }

    private final void Ah(BaseImMsg r3) {
        if ((r3 instanceof EnterRoomMsg) == true) goto L5;
        return;
    L5:
        if (getChannel().R2().yf().getMode() != 1) goto L10;
        ((EnterRoomMsg) r3).setCanMerge(true);
        return;
    }

    private final void Bh(GameInviteMsg r2) {
        com.yy.hiyo.component.publicscreen.biz.d r0 = this.E;
        if (r0 == null) goto L6;
        r0.FO(r2);
        return;
    }

    private final void Ch(OutsideGameInviteMsg r2, String r3) {
        com.yy.hiyo.component.publicscreen.biz.d r0 = this.E;
        if (r0 == null) goto L6;
        r0.GO(r2, r3);
        return;
    }

    private final com.yy.base.event.kvo.helper.a Dh() {
        return (com.yy.base.event.kvo.helper.a) this.I.getValue();
    }

    private final void Eh(NotifyDataDefine.JoinNotify r16) {
        if (r16 == null) goto L26;
        long r3 = 0;
        if (r16.user > 0) goto L7;
        return;
    L7:
        if (r16.isGuest == true) goto L10;
        return;
    L10:
        if (com.yy.appbase.account.b.n() == r16.user) goto L28;
        com.yy.hiyo.channel.base.service.e0 r1 = getChannel();
        if (r1 == null) goto L20;
        com.yy.hiyo.channel.base.service.y r2 = r1.x();
        if (r2 == null) goto L20;
        ChannelDetailInfo r4 = r2.a1();
        if (r4 == null) goto L20;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L20;
        r3 = r5.ownerUid;
    L20:
        String r6 = r16.nick;
        long r7 = r16.user;
        String r8 = r16.icon;
        boolean r9 = r16.isBBSEnter;
        int r10 = r16.source;
        boolean r11 = r16.isNobleEnter;
        String r12 = r16.nobleIcon;
        if (com.yy.appbase.account.b.n() != r3) goto L23;
        boolean r13 = true;
    L24:
        boolean r14 = r13;
        EnterRoomMsg r15 = j.h(r6, r7, r8, r9, r10, r11, r12, r14, r16.userType, r16);
        Intrinsics.checkNotNullExpressionValue(r15, "enterRoomMsg");
        Ah(r15);
        b8(r15);
        return;
    L23:
        r13 = false;
        goto L24
    L28:
        return;
    }

    private final void Fh(Message r4, com.yy.hiyo.im.view.d.a r5) {
        Object r6 = r4.obj;
        if ((r6 instanceof RobotMentionAllMsg) == false) goto L5;
    L6:
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.BaseRobotMsg");
        List<MsgSection> r7 = ((BaseRobotMsg) r6).getSections();
        Intrinsics.checkNotNullExpressionValue(r7, "actionMsg.obj as BaseRobotMsg).sections");
        MsgSection r8 = (MsgSection) r.j0(r7);
        if (r8 == null) goto L9;
        Integer r9 = Integer.valueOf(r8.getType());
    L10:
        int r0 = IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG.getValue();
        if (r9 != null) goto L14;
    L16:
        int r1 = IMSecType.IST_CHANNEL_MANAGER_ROBOT_TAT_MSG.getValue();
        if (r9 != null) goto L20;
    L22:
        boolean r10 = false;
    L23:
        if (r10 == false) goto L27;
        r5.c = true;
        return;
    L27:
        return;
    L20:
        if (r9.intValue() != r1) goto L22;
    L15:
        r10 = true;
        goto L23
    L14:
        if (r9.intValue() != r0) goto L16;
    L9:
        r9 = null;
        goto L10
    L5:
        if ((r6 instanceof RobotTextImageMsg) == true) goto L6;
    }

    private final void Gh() {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).L2().a(this.K);
    }

    private static final void Hh(BasicPublicScreenPresenter r2, com.yy.hiyo.channel.base.bean.q r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.b != com.yy.hiyo.channel.base.bean.q.b.e) goto L6;
        r2.Eh(r3.c.a);
        return;
    }

    private final void Ih() {
        StringBuilder r0 = new StringBuilder();
        r0.append("pullHistoryMsg previousLoadTs:");
        com.yy.hiyo.channel.base.service.v0.h r1 = this.F;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.b());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("BasicPublicScreenPresenter", r0.toString(), new Object[0]);
        getChannel().u3().N4(this.F, 50, this.G, new d(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void Jh(Object r2) {
        if ((r2 instanceof PureTextMsg) == false) goto L6;
        int r3 = 2;
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I4(r3);
        return;
    L6:
        if ((r2 instanceof ImageMsg) == false) goto L8;
        r3 = 1;
        goto L9
    L8:
        r3 = 3;
        goto L9
    }

    private static final void Kh(BasicPublicScreenPresenter r3, MyChannelControlConfig r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("BasicPublicScreenPresenter", "showGrade:" + r4.showBasicGradeMedal + ", showActivity:" + r4.showBasicActivityMedal, new Object[0]);
        r3.qg().setShowGrade(r4.showBasicGradeMedal);
        r3.qg().setShowActivity(r4.showBasicActivityMedal);
        MedalConfig r5 = r3.qg();
        ChannelDetailInfo r6 = r3.Ze();
        if (r6 == null) goto L7;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L7;
        Boolean r8 = Boolean.valueOf(r7.isFamily());
    L8:
        r5.setFamily(com.yy.appbase.extension.a.a(r8));
        return;
    L7:
        r8 = null;
        goto L8
    }

    private final void Lh() {
        com.yy.base.logger.m.l("BasicPublicScreenPresenter", "unBindObserver", new Object[0]);
        Dh().a();
    }

    public static /* synthetic */ void ph(BasicPublicScreenPresenter r0, MyChannelControlConfig r1) {
        Kh(r0, r1);
    }

    public static /* synthetic */ void qh(BasicPublicScreenPresenter r0, com.yy.hiyo.channel.base.bean.q r1) {
        Hh(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.v0.h rh(BasicPublicScreenPresenter r0) {
        return r0.F;
    }

    public static final /* synthetic */ boolean sh(BasicPublicScreenPresenter r0) {
        return r0.B;
    }

    public static final /* synthetic */ boolean th(BasicPublicScreenPresenter r0) {
        return r0.D;
    }

    public static final /* synthetic */ void uh(BasicPublicScreenPresenter r0, com.yy.hiyo.channel.base.service.v0.h r1) {
        r0.F = r1;
    }

    public static final /* synthetic */ void vh(BasicPublicScreenPresenter r0, boolean r1) {
        r0.B = r1;
    }

    public static final /* synthetic */ void wh(BasicPublicScreenPresenter r0, boolean r1) {
        r0.G = r1;
    }

    public static final /* synthetic */ void xh(BasicPublicScreenPresenter r0, boolean r1) {
        r0.D = r1;
    }

    private final void yh() {
        com.yy.base.logger.m.l("BasicPublicScreenPresenter", "bindObserver", new Object[0]);
        Dh().d(getChannel().v3().a());
    }

    private final void zh() {
        boolean r0 = this.C;
        if (Ig() == r0) goto L6;
        f2(false);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected boolean Fg() {
        if (Ze().baseInfo.isCrawler() == false) goto L7;
        return true;
    L7:
        return super.Fg();
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected boolean Ig() {
        boolean r0 = !TextUtils.isEmpty(Ze().baseInfo.chatBg);
        this.C = r0;
        return r0;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected boolean Kg(int r4) {
        com.yy.base.logger.m.l("BasicPublicScreenPresenter", "needRePullMsg refresh!!!", new Object[0]);
        PublicScreenView r0 = gg();
        if (r0 == null) goto L5;
        r0.t1();
    L5:
        this.F = null;
        this.G = false;
        this.B = true;
        pg().t();
        Ih();
        return true;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void Lg(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, "actionMsg");
        super.Lg(r3);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.channel.base.bean.a.d) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof GameInviteMsg) == false) goto L18;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg");
        Bh((GameInviteMsg) r4);
        return;
    L18:
        return;
    L8:
        if (r0 != com.yy.hiyo.channel.base.bean.a.t) goto L13;
        Object r5 = r3.obj;
        if ((r5 instanceof OutsideGameInviteMsg) == false) goto L20;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg");
        String r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel.channelId");
        Ch((OutsideGameInviteMsg) r5, r1);
        return;
    L20:
        return;
    L13:
        if (r0 == com.yy.hiyo.channel.base.bean.a.c0) goto L15;
        return;
    L15:
        if ((r3.obj instanceof TeamUpRoomMsg) == false) goto L23;
        TeamUpGuidePresenter r2 = (TeamUpGuidePresenter) getPresenter(TeamUpGuidePresenter.class);
        Object r6 = r3.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.TeamUpRoomMsg");
        r2.nf((TeamUpRoomMsg) r6);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public void Ng(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        super.Ng(r2);
        com.yy.hiyo.component.publicscreen.biz.d r0 = this.E;
        if (r0 == null) goto L6;
        r0.HO(r2);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void Qg(@NotNull BaseImMsg r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "first");
        com.yy.hiyo.channel.base.service.v0.h r7 = this.F;
        if (r7 == null) goto L6;
        r7.c(r5.getTs() * ((long) 1000));
    L6:
        PublicScreenView r8 = gg();
        if (r8 == null) goto L10;
        r8.setRefreshEnable(true);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void Rg(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r2, "layout");
        super.Rg(r2);
        Ih();
    }

    public final void destroy() {
        com.yy.hiyo.component.publicscreen.biz.d r0 = this.E;
        if (r0 == null) goto L5;
        r0.EO();
    L5:
        com.yy.hiyo.component.publicscreen.biz.d r1 = this.E;
        if (r1 == null) goto L8;
        r1.JO(1);
    L8:
        com.yy.hiyo.component.publicscreen.biz.d r2 = this.E;
        if (r2 == null) goto L11;
        r2.DO();
    L11:
        com.yy.hiyo.component.publicscreen.biz.d r3 = this.E;
        if (r3 == null) goto L15;
        r3.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        super.g5(r1, r2);
        zh();
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    @NotNull
    protected com.yy.hiyo.component.publicscreen.bean.b hg() {
        return new com.yy.hiyo.component.publicscreen.bean.b(true, true);
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L6;
        oh(new c());
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public int jg() {
        return getChannel().R2().yf().getMode();
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    @Nullable
    protected Object lg(@Nullable String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        if (Intrinsics.c(r3, "VoiceHolderView") == false) goto L6;
        VoiceChatPresenter r5 = (VoiceChatPresenter) getPresenter(VoiceChatPresenter.class);
        Object r0 = r4[0];
        Intrinsics.f(r0, "null cannot be cast to non-null type android.content.Context");
        Object r6 = r4[1];
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        return r5.jf((Context) r0, ((Boolean) r6).booleanValue());
    L6:
        return super.lg(r3, Arrays.copyOf(r4, r4.length));
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        destroy();
        Lh();
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        if (r0 == null) goto L26;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        r1.setMarginEnd(w0.d(10.0f));
        r4.setLayoutParams(r1);
        super.ta(r4);
        Gh();
        this.f960J = r4;
        yh();
        this.B = true;
        this.D = true;
        com.yy.framework.core.m r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv();
        b r3 = this.H;
        com.yy.hiyo.channel.base.service.e0 r5 = getChannel();
        Intrinsics.e(r5);
        com.yy.hiyo.component.publicscreen.biz.d r6 = new com.yy.hiyo.component.publicscreen.biz.d(r2, r3, r5);
        this.E = r6;
        r6.KO();
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L10;
        com.yy.hiyo.channel.base.l r8 = (com.yy.hiyo.channel.base.l) r7.U(com.yy.hiyo.channel.base.l.class);
        if (r8 == null) goto L10;
        r8.SJ(new com.yy.hiyo.component.publicscreen.b(this));
    L10:
        if (isDestroyed() == true) goto L12;
        Ih();
    L12:
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r9 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r9 == null) goto L15;
        r9.G4(new e(this));
    L15:
        ChannelInfo r10 = Ze().baseInfo;
        if (r10 == null) goto L18;
        Boolean r11 = Boolean.valueOf(r10.isFamily());
    L20:
        if (com.yy.appbase.extension.a.a(r11) == true) goto L22;
        return;
    L22:
        if (getChannel().t3().x4(com.yy.appbase.account.b.n()) == false) goto L28;
        com.yy.hiyo.channel.plugins.family.base.g.a.q();
        return;
    L28:
        return;
    L18:
        r11 = null;
        goto L20
    L26:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void xg(@NotNull Message r19) {
        Intrinsics.checkNotNullParameter(r19, "actionMsg");
        Object r2 = r19.obj;
        if ((r2 instanceof PureTextMsg) == false) goto L5;
    L46:
        Boolean r4 = null;
        if ((r2 instanceof BaseImMsg) == false) goto L49;
        BaseImMsg r3 = (BaseImMsg) r2;
    L51:
        if ((r2 instanceof PureTextMsg) == false) goto L53;
        PureTextMsg r5 = (PureTextMsg) r2;
    L55:
        if ((r2 instanceof ImageMsg) == false) goto L57;
        ImageMsg r6 = (ImageMsg) r2;
    L59:
        if ((r2 instanceof VoiceMsg) == false) goto L61;
        VoiceMsg r7 = (VoiceMsg) r2;
    L63:
        if ((r2 instanceof VideoMsg) == false) goto L65;
        VideoMsg r8 = (VideoMsg) r2;
    L67:
        if ((r2 instanceof ShareLinkMsg) == false) goto L69;
        ShareLinkMsg r9 = (ShareLinkMsg) r2;
    L70:
        boolean r11 = false;
        if ((r2 instanceof GameInviteMsg) == false) goto L73;
    L86:
        boolean r10 = true;
    L88:
        if ((r3 instanceof TextImageMsg) == false) goto L90;
        r6 = ((TextImageMsg) r3).getImageMsg();
    L90:
        com.yy.hiyo.im.view.d.a r12 = new com.yy.hiyo.im.view.d.a(0, 1, null);
        long r13 = 0;
        if (r3 == null) goto L93;
        long r15 = r3.getFrom();
    L95:
        if (r15 <= 0) goto L102;
        if (r3 == null) goto L99;
        r13 = r3.getFrom();
    L99:
        if (r13 == com.yy.appbase.account.b.n()) goto L102;
        if (r10 == true) goto L102;
        boolean r14 = true;
    L103:
        if (r5 == null) goto L105;
        boolean r16 = true;
    L106:
        r12.b = r16;
        boolean r17 = Gg();
        if (r17 == false) goto L109;
    L124:
        r12.e = true;
        if (r3 == null) goto L140;
        boolean r18 = d1.g("key_im_revoke_is_open", false);
        if ((System.currentTimeMillis() - s1.f.c(r3.getTs())) <= s1.d.c(3)) goto L129;
        boolean r20 = true;
    L130:
        if (r18 == true) goto L132;
    L138:
        boolean r21 = false;
    L139:
        r12.f = r21;
        goto L140
    L132:
        if (r3.getFrom() != com.yy.appbase.account.b.n()) goto L138;
        if (r20 == true) goto L138;
        if (r10 == true) goto L138;
        if (r3.getMsgState() != 1) goto L138;
        r21 = true;
        goto L139
    L129:
        r20 = false;
    L140:
        Fh(r19, r12);
        if (r6 == null) goto L143;
        r4 = Boolean.valueOf(r6.isEmojiImage());
    L143:
        r12.d = com.yy.appbase.extension.a.a(r4);
        if (j9.b.a() == false) goto L164;
        if (r3 != null) goto L147;
    L149:
        boolean r22 = false;
    L150:
        if (r22 == true) goto L164;
        if (r3 != null) goto L153;
    L155:
        boolean r23 = false;
    L156:
        if (r23 == false) goto L164;
        if ((r3 instanceof PureTextMsg) == false) goto L160;
    L163:
        r11 = true;
        goto L164
    L160:
        if ((r3 instanceof ImageMsg) == true) goto L163;
        if ((r3 instanceof ReplyTextMsg) == false) goto L164;
    L153:
        if (r3.getMsgState() != 1) goto L155;
        r23 = true;
        goto L156
    L147:
        if (r3.isSensitiveRevoked() != true) goto L149;
        r22 = true;
    L164:
        r12.h = r11;
        ug(r19, r12, r6, r3);
        Object r1 = r19.obj;
        Intrinsics.checkNotNullExpressionValue(r1, "actionMsg.obj");
        Jh(r1);
        return;
    L109:
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).vh() == true) goto L111;
    L113:
        r12.a = r14;
    L114:
        if (r17 == true) goto L122;
        if (r14 == false) goto L122;
        if (r6 != null) goto L121;
        if (r7 != null) goto L121;
        if (r5 != null) goto L121;
        if (r9 != null) goto L121;
        if (r8 == null) goto L122;
    L121:
        boolean r24 = true;
    L123:
        r12.c = r24;
    L122:
        r24 = false;
        goto L123
    L111:
        if (getChannel().t3().d4() > 1) goto L113;
        r12.a = false;
        goto L114
    L105:
        r16 = false;
    L102:
        r14 = false;
        goto L103
    L93:
        r15 = 0;
        goto L95
    L73:
        if ((r2 instanceof GameChallengeMsg) == true) goto L86;
        if ((r2 instanceof ChallengeResultMsg) == true) goto L86;
        if ((r2 instanceof GameLobbyMatchMsg) == true) goto L86;
        if ((r2 instanceof GameLobbyResultMsg) == true) goto L86;
        if ((r2 instanceof OutsideGameInviteMsg) == true) goto L86;
        if ((r2 instanceof GameInviteMsg) == true) goto L86;
        r10 = false;
        goto L88
    L69:
        r9 = null;
        goto L70
    L65:
        r8 = null;
        goto L67
    L61:
        r7 = null;
        goto L63
    L57:
        r6 = null;
        goto L59
    L53:
        r5 = null;
        goto L55
    L49:
        r3 = null;
        goto L51
    L5:
        if ((r2 instanceof ImageMsg) == true) goto L46;
        if ((r2 instanceof TextImageMsg) == true) goto L46;
        if ((r2 instanceof VoiceMsg) == true) goto L46;
        if ((r2 instanceof VideoMsg) == true) goto L46;
        if ((r2 instanceof ShareBigCardMsg) == true) goto L46;
        if ((r2 instanceof ShareSmallCardMsg) == true) goto L46;
        if ((r2 instanceof ShareBbsCardMsg) == true) goto L46;
        if ((r2 instanceof GroupGreetHelloMsg) == true) goto L46;
        if ((r2 instanceof RobotAtMsg) == true) goto L46;
        if ((r2 instanceof RobotMentionAllMsg) == true) goto L46;
        if ((r2 instanceof RobotSystemMsg) == true) goto L46;
        if ((r2 instanceof RobotTextImageMsg) == true) goto L46;
        if ((r2 instanceof BigFaceMsg) == true) goto L46;
        if ((r2 instanceof GameInviteMsg) == true) goto L46;
        if ((r2 instanceof GameChallengeMsg) == true) goto L46;
        if ((r2 instanceof ChallengeResultMsg) == true) goto L46;
        if ((r2 instanceof GameLobbyMatchMsg) == true) goto L46;
        if ((r2 instanceof GameLobbyResultMsg) == true) goto L46;
        if ((r2 instanceof OutsideGameInviteMsg) == true) goto L46;
        if ((r2 instanceof GameInviteMsg) == true) goto L46;
        if ((r2 instanceof ShareLinkMsg) == true) goto L46;
    }
}
