package com.yy.hiyo.channel.component.bottombar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o2;
import com.yy.appbase.unifyconfig.config.vd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelBottomActBean;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.VoiceFilterData;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.barrage.BarragePresenter;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.bigface.FaceRedDotViewModel;
import com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerPresenter;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.ChannelActivityEvent;
import com.yy.hiyo.channel.component.bottombar.v2.BottomViewV2;
import com.yy.hiyo.channel.component.bottombar.v2.add.privilege.PrivilegePresenter;
import com.yy.hiyo.channel.component.camp.ICampGamePresenter;
import com.yy.hiyo.channel.component.guide.BottomPopWindowGuidePresenter;
import com.yy.hiyo.channel.component.mention.MentionDataManager;
import com.yy.hiyo.channel.component.orderbox.OrderBoxPresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.redpoint.ChannelRedPointManager;
import com.yy.hiyo.channel.component.redpoint.PluginMoreRedDotMgr;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GameEntrancePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.voicefilter.VoiceFilterPresenter;
import com.yy.hiyo.channel.databinding.i3;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.im.srv.emoji.Source;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class BottomPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.bottombar.e, c0, j1, com.yy.hiyo.channel.cbase.context.e, com.yy.framework.core.t, InputDialog.b {

    @NotNull
    public static final a I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private static final String f933J = null;

    @Nullable
    private com.yy.appbase.service.p A;
    private int B;
    private int C;
    private boolean D;

    @NotNull
    private final com.yy.appbase.service.callback.m E;

    @NotNull
    private final Map<Integer, Integer> F;

    @NotNull
    private Map<Integer, Integer> G;
    private boolean H;
    private long h;
    private boolean i;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.f j;

    @Nullable
    private InputDialog k;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.c l;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.b m;

    @NotNull
    private final kotlin.j n;
    private boolean o;

    @NotNull
    private String p;
    private boolean q;
    private boolean r;

    @Nullable
    private CountDownTimer s;

    @NotNull
    private com.yy.base.event.kvo.helper.a t;

    @NotNull
    private final kotlin.j u;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.v2.bigface.e v;

    @NotNull
    private v0 w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private BottomMvp$Type y;

    @NotNull
    private final f z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.m {
        final /* synthetic */ BottomPresenter a;
        final /* synthetic */ com.yy.appbase.service.p b;

        b(BottomPresenter r1, com.yy.appbase.service.p r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.m
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "errorMsg");
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji onError,code:" + r3 + " msg:" + r4, new Object[0]);
            this.a.ai(false);
        }

        @Override // com.yy.appbase.service.m
        public void onSuccess(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "createItem");
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji success,list:" + r3, new Object[0]);
            BottomPresenter.Jf(this.a, this.b);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ BottomPresenter a;

        c(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.w("FTChannelBottomBar", "handleClickGameEntry fetchChannelDetailInfo error. " + r3 + ' ' + r4 + ' ' + r5 + ' ' + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            ChannelInfo r4 = this.a.Ze().baseInfo;
            String r5 = null;
            if (r4 == null) goto L5;
            String r6 = r4.source;
        L7:
            if (Intrinsics.c(r6, "hago.game") == true) goto L9;
            return;
        L9:
            ChannelInfo r7 = this.a.Ze().baseInfo;
            if (r7 == null) goto L12;
            r5 = r7.indieGameId;
        L12:
            BottomPresenter.zf(this.a).b(r5);
            return;
        L5:
            r6 = null;
            goto L7
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ BottomPresenter a;

        d(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).pg(null);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public static final class e implements com.yy.hiyo.im.base.k.c {
        final /* synthetic */ BottomPresenter a;

        e(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void a(@Nullable String r3, int r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("CustomEmoji", " upload failed,errod cod:" + r4, new Object[0]);
            if (r5 == null) goto L5;
            r5.printStackTrace();
        L5:
            this.a.ai(false);
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void b(@Nullable String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            com.yy.base.logger.m.l("CustomEmoji", " upload success,url:%" + r5, new Object[0]);
            BottomPresenter r6 = this.a;
            com.yy.appbase.service.p r0 = BottomPresenter.yf(r6);
            Intrinsics.e(r0);
            BottomPresenter.wf(r6, r5, r0, this.a.qg(), this.a.pg());
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void c(@Nullable String r1, int r2, int r3) {
            this.a.Zh(r2);
            this.a.Yh(r3);
        }
    }

    public static final class f implements d0 {
        final /* synthetic */ BottomPresenter a;

        f(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void A() {
            BottomPresenter.Cf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void B() {
            d0.a.z(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void C(int r2) {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Eg(r2);
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L9;
            r0.C(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void c() {
            this.a.Xg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void d() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Pg();
            com.yy.hiyo.channel.cbase.channelhiido.a.a.C2("9");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void e() {
            d0.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void f() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Jg();
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L9;
            r0.f();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void g() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Qg();
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L9;
            r0.g();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void h() {
            this.a.Vg();
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void i() {
            this.a.Rg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void j() {
            BottomPresenter.Ef(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void k() {
            this.a.Lg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void l() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Og();
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L9;
            r0.l();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void m() {
            BottomPresenter.Df(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void n() {
            this.a.Gg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void o() {
            this.a.Ig();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void p() {
            d0.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void q() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.Zg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void r() {
            this.a.Mg();
            this.a.Wh(false);
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.r();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void s() {
            d0.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void t() {
            d0.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void u() {
            this.a.ah();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void v() {
            BottomPresenter.Bf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void w() {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.R1();
            this.a.Sg();
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.w();
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void x(boolean r2) {
            this.a.Fg(r2);
            com.yy.hiyo.channel.component.bottombar.b r0 = BottomPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.x(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void y(@NotNull ActivityAction r2) {
            Intrinsics.checkNotNullParameter(r2, "action");
            this.a.Hg(r2);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void z() {
            if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
            return;
        L5:
            this.a.zi();
        }
    }

    public static final class g extends AnimatorListenerAdapter {
        final /* synthetic */ BottomPresenter a;
        final /* synthetic */ ChannelBottomActBean b;

        g(BottomPresenter r1, ChannelBottomActBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            BottomPresenter.Hf(this.a, this.b.getFloatGiftAndBubbleData());
        }
    }

    public static final class h extends com.google.gson.reflect.a<Map<Integer, Integer>> {
        h() {
        }
    }

    public static final class i implements com.yy.hiyo.im.base.k.c {

        @Nullable
        private ImageMsg a;
        final /* synthetic */ BottomPresenter b;

        i(BottomPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void a(@Nullable String r1, int r2, @Nullable Exception r3) {
            ImageMsg r4 = this.a;
            if (r4 == null) goto L7;
            r4.setMsgState(2);
            return;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void b(@Nullable String r4, @Nullable String r5) {
            ImageMsg r6 = this.a;
            if (r6 == null) goto L14;
            BottomPresenter r0 = this.b;
            r6.getSections().get(0).setContent(r5);
            r6.setImageUrl(r5);
            r6.setDataChange(new Object());
            if (r0.getMvpContext() != 0) goto L7;
            return;
        L7:
            if (((com.yy.hiyo.channel.cbase.context.c) r0.getMvpContext()).isDestroy() == false) goto L9;
            return;
        L9:
            if (this.a == null) goto L17;
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r7 = ((IPublicScreenModulePresenter) r0.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r7 == null) goto L18;
            ImageMsg r8 = this.a;
            Intrinsics.e(r8);
            r7.U3(r8);
            return;
        L18:
            return;
        L17:
            return;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void c(@Nullable String r3, int r4, int r5) {
            ImageMsg.a r0 = new ImageMsg.a();
            r0.a = r4;
            r0.b = r5;
            this.a = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k0(this.b.getChannel().e(), r3, this.b.getChannel().t3().d4(), r0);
            if (this.b.getMvpContext() != 0) goto L5;
            return;
        L5:
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).isDestroy() == false) goto L7;
            return;
        L7:
            if (this.a == null) goto L14;
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r6 = ((IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r6 == null) goto L15;
            ImageMsg r7 = this.a;
            Intrinsics.e(r7);
            r6.b8(r7);
            return;
        L15:
            return;
        }
    }

    public static final class j extends CountDownTimer {
        final /* synthetic */ BottomPresenter a;

        j(BottomPresenter r3, long r4) {
            this.a = r3;
            super(r4, 60000);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.a.bi(false);
            com.yy.hiyo.channel.component.bottombar.f r0 = this.a.xg();
            if (r0 == null) goto L6;
            String r2 = x0.k(R.string.tips_input_hint);
            Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_input_hint)");
            r0.q1(-1, r2);
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r7) {
            BottomPresenter r0 = this.a;
            kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
            String r2 = x0.k(R.string.tips_banned_user_time);
            Intrinsics.checkNotNullExpressionValue(r2, "getString(\n             …                        )");
            String r8 = String.format(r2, Arrays.copyOf(new Object[]{Long.valueOf((r7 / ((long) 60000)) + 1)}, 1));
            Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
            BottomPresenter.Ff(r0, r8);
            com.yy.hiyo.channel.component.bottombar.f r9 = this.a.xg();
            if (r9 == null) goto L6;
            r9.q1(999, BottomPresenter.Af(this.a));
            return;
        }
    }

    public static final class k implements d1.f {
        final /* synthetic */ BottomPresenter a;

        k(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("BottomPresenter", "updateBanState getMyParentRole failed", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            if (r4 >= 5) goto L5;
            BottomPresenter.If(this.a);
            return;
        L5:
            this.a.bi(false);
            com.yy.hiyo.channel.component.bottombar.f r5 = this.a.xg();
            if (r5 == null) goto L10;
            String r0 = x0.k(R.string.tips_input_hint);
            Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_input_hint)");
            r5.q1(-1, r0);
            return;
        }
    }

    public static final class l implements com.yy.hiyo.channel.component.mention.ui.a.c {
        final /* synthetic */ BottomPresenter a;

        l(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.mention.ui.a.c
        public void a(@NotNull String r4, long r5, boolean r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r4, "nick");
            Intrinsics.checkNotNullParameter(r8, "robotInsId");
            String r0 = '@' + r4 + ' ';
            com.yy.hiyo.channel.component.robot.e.g.m(r7, r8);
            if (r0.length() <= 1) goto L8;
            SpannableString r9 = new SpannableString(r0);
            r9.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), 1, r0.length(), 17);
            InputDialog r1 = this.a.vg();
            Intrinsics.e(r1);
            r1.R1(r9);
            InputDialog r10 = this.a.vg();
            Intrinsics.e(r10);
            r10.I1(r4);
            InputDialog r6 = this.a.vg();
            Intrinsics.e(r6);
            r6.H1(true);
            InputDialog r11 = this.a.vg();
            Intrinsics.e(r11);
            r11.J1(r5);
            if ((this.a.vg() instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L9;
            InputDialog r12 = this.a.vg();
            Intrinsics.e(r12);
            r12.D1(0);
            InputDialog r13 = this.a.vg();
            Intrinsics.e(r13);
            ((com.yy.hiyo.channel.component.mention.ui.a) r13).j2(null, this.a.getChannel());
            return;
        L9:
            return;
        }
    }

    public static final class m implements com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c {
        final /* synthetic */ BottomPresenter a;

        m(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void c() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void n(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.a.bh(r3, true);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void p() {
            this.a.ch(true);
        }
    }

    public static final class n implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ BottomPresenter a;

        n(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ((TopPresenter) this.a.getPresenter(TopPresenter.class)).Yf();
        }
    }

    public static final class o implements MentionDataManager.c {
        final /* synthetic */ BottomPresenter a;

        o(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.mention.MentionDataManager.c
        public void onSuccess(@Nullable List<com.yy.hiyo.channel.component.mention.bean.a> r2) {
            BottomPresenter.vf(this.a, r2);
        }
    }

    public static final class p implements com.yy.appbase.service.q {
        final /* synthetic */ com.yy.appbase.service.p a;
        final /* synthetic */ BottomPresenter b;

        p(com.yy.appbase.service.p r1, BottomPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.p
        public void S7(@NotNull List<FavorItem> r15) {
            Intrinsics.checkNotNullParameter(r15, "emojiList");
            this.a.S7(r15);
            if (this.b.tg() == false) goto L6;
            BottomPresenter.ki(this.b, true, null, false, null, -1, false, 0, null, 0, 480, null);
            this.b.ai(false);
            return;
        }

        @Override // com.yy.appbase.service.q
        public void j5(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            this.b.ai(false);
        }
    }

    public static final class q implements d1.j {
        final /* synthetic */ BottomPresenter a;

        q(BottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.j
        public void a(@Nullable String r1, long r2, long r4) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            BottomPresenter.Gf(this.a, r4);
        }
    }

    static {
        I = new a(null);
        f933J = "key_gift_enter_show";
    }

    public BottomPresenter() {
        this.n = kotlin.k.b(BottomPresenter$mGiftRedDotContainer$2.INSTANCE);
        this.p = "";
        this.q = true;
        this.t = new com.yy.base.event.kvo.helper.a(this);
        this.u = kotlin.k.b(new BottomPresenter$gameEntryPresenter$2(this));
        this.w = v0.h.a();
        this.x = kotlin.k.b(BottomPresenter$faceIcon$2.INSTANCE);
        this.y = BottomMvp$Type.NORMAL;
        this.z = new f(this);
        this.E = new com.yy.hiyo.channel.component.bottombar.i(this);
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = true;
    }

    public static final /* synthetic */ String Af(BottomPresenter r0) {
        return r0.p;
    }

    private static final void Ah(com.yy.hiyo.channel.component.topact.h r1) {
        Intrinsics.checkNotNullParameter(r1, "$floatingAnimView");
        r1.lc();
    }

    public static final /* synthetic */ void Bf(BottomPresenter r0) {
        r0.Kg();
    }

    private static final void Bh(ChannelBottomActBean r9, BottomPresenter r10) {
        Intrinsics.checkNotNullParameter(r9, "$data");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        RoomDynamicBannerGiftAndBubble r0 = r9.getFloatGiftAndBubbleData();
        if (r0 == null) goto L14;
        String r6 = r0.pic_url;
        if (r6 == null) goto L15;
        com.yy.hiyo.wallet.base.revenue.gift.param.c r3 = com.yy.hiyo.wallet.base.revenue.gift.param.c.e().i((int) (((double) com.yy.base.utils.w0.j(r10.getContext())) * 0.5d)).j((int) (((double) com.yy.base.utils.w0.g(r10.getContext())) * 0.5d)).f();
        com.yy.hiyo.wallet.base.revenue.gift.param.c r4 = r10.og();
        if (r4 == null) goto L16;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) r10.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        Intrinsics.checkNotNullExpressionValue(r3, "startLocation");
        RelativeLayout r5 = r10.ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r5, "window.extLayer");
        int r8 = com.yy.appbase.f.H;
        com.yy.hiyo.channel.component.topact.i r1 = new com.yy.hiyo.channel.component.topact.i(r2, r3, r4, r5, r6, r8, r8);
        r1.setAnimListener(new g(r10, r9));
        r1.p();
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_mic_gift_show");
        RoomDynamicBannerGiftAndBubble r11 = r9.getFloatGiftAndBubbleData();
        if (r11 == null) goto L11;
        Long r12 = r11.gift_id;
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("gift_id", String.valueOf(r12)).p("room_id", r10.e()).p("gid", r10.cf()));
        return;
    L11:
        r12 = null;
        goto L12
    L16:
        return;
    L15:
        return;
    }

    public static final /* synthetic */ void Cf(BottomPresenter r0) {
        r0.Ng();
    }

    private static final void Ch(BottomPresenter r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.featurelog.d.b("FTVoiceRoom", "onRedDotChanged isVisible %s", new Object[]{Boolean.valueOf(r4)});
        com.yy.hiyo.channel.component.bottombar.f r5 = r3.j;
        if (r5 == null) goto L6;
        r5.setGiftRedDot(r4);
        return;
    }

    public static final /* synthetic */ void Df(BottomPresenter r0) {
        r0.Wg();
    }

    private final Boolean Dg(int r5) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if ((r0 instanceof BottomViewV2) == false) goto L5;
        BottomViewV2 r1 = (BottomViewV2) r0;
    L6:
        if (r1 == null) goto L31;
        Integer r2 = r1.getAddViewType();
        if (r2 == null) goto L31;
        int r3 = r2.intValue();
        if (r3 == 0) goto L30;
        boolean r4 = true;
        if (r3 == 2) goto L24;
        if (r3 == 3) goto L18;
        return Boolean.TRUE;
    L18:
        if (r5 == ToolsID.IM_PANEL.getId()) goto L22;
        r4 = false;
    L22:
        return Boolean.valueOf(r4);
    L24:
        if (r5 == ToolsID.CHANNEL_ACTIVITY.getId()) goto L28;
        r4 = false;
    L28:
        return Boolean.valueOf(r4);
    L30:
        return Boolean.FALSE;
    L31:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ void Ef(BottomPresenter r0) {
        r0.Yg();
    }

    public static final /* synthetic */ void Ff(BottomPresenter r0, String r1) {
        r0.p = r1;
    }

    private final void Fh() {
        String r0 = com.yy.base.utils.d1.o("key_tools_panel_red_point");
        if (TextUtils.isEmpty(r0) == true) goto L8;
        Map<Integer, Integer> r1 = (Map) com.yy.base.utils.json.a.k(r0, new h().getType());
        if (r1 == null) goto L9;
        this.G = r1;
        return;
    L9:
        return;
    }

    private final void Fi() {
        bi(true);
        String r0 = x0.k(R.string.tips_bottom_banned_guest);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_bottom_banned_guest)");
        this.p = r0;
        com.yy.hiyo.channel.component.bottombar.f r1 = this.j;
        if (r1 == null) goto L6;
        r1.q1(2, r0);
        return;
    }

    public static final /* synthetic */ void Gf(BottomPresenter r0, long r1) {
        r0.ei(r1);
    }

    private final void Gi(com.yy.appbase.service.p r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
    L6:
        if (r1 == null) goto L9;
        r1.o(true, new p(r4, this));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ void Hf(BottomPresenter r0, RoomDynamicBannerGiftAndBubble r1) {
        r0.mi(r1);
    }

    private final void Hh() {
        this.w = v0.h.a();
    }

    public static final /* synthetic */ void If(BottomPresenter r0) {
        r0.Fi();
    }

    public static final /* synthetic */ void Jf(BottomPresenter r0, com.yy.appbase.service.p r1) {
        r0.Gi(r1);
    }

    private final void Kg() {
        com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r1 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L28;
        com.yy.hiyo.channel.base.service.plugin.a r3 = getChannel().R2();
        if (r3 == null) goto L15;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L15;
        String r5 = r4.getPluginId();
    L17:
        if (TextUtils.isEmpty(r5) == false) goto L24;
        List<GameInfo> r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getCreateRoomOuterGameList();
        if (r6 == null) goto L23;
        GameInfo r7 = r6.get(0);
        if (r7 == null) goto L23;
        r5 = r7.gid;
    L23:
        r5 = null;
    L24:
        BasePresenter r0 = getPresenter(ITeamUpPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(ITeamUpPresenter::class.java)");
        ITeamUpPresenter r8 = (ITeamUpPresenter) r0;
        if (r5 != null) goto L27;
        r5 = "";
    L27:
        ITeamUpPresenter.uf(r8, r5, false, 2, null);
        return;
    L15:
        r5 = null;
        goto L17
    L28:
        ((ITeamUpPresenter) getPresenter(ITeamUpPresenter.class)).vf();
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private static final void Lh(BigFaceMsg r1, BottomPresenter r2) {
        Intrinsics.checkNotNullParameter(r1, "$generateBigFaceMsg");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r3 = ((IPublicScreenModulePresenter) r2.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L6;
        r3.w6(r1);
        return;
    }

    private final void Mf(final List<com.yy.hiyo.channel.component.mention.bean.a> r4, final long r5) {
        com.yy.hiyo.channel.component.robot.e.g.f(e(), new com.yy.hiyo.channel.component.bottombar.h(this, r4, r5));
    }

    private static final void Nf(BottomPresenter r3, List r4, long r5, List r7) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$list");
        if (r7 != null) goto L5;
    L14:
        r3.wi(r4);
        return;
    L5:
        if (r7.isEmpty() == true) goto L14;
        ArrayList r0 = new ArrayList();
        r0.addAll(r4);
        Iterator r6 = r7.iterator();
    L9:
        if (r6.hasNext() == false) goto L13;
        com.yy.hiyo.channel.base.bean.r r8 = (com.yy.hiyo.channel.base.bean.r) r6.next();
        com.yy.hiyo.channel.component.mention.bean.a r1 = new com.yy.hiyo.channel.component.mention.bean.a();
        r1.n(r5);
        r1.j(r8.c);
        r1.i(r8.e);
        r1.m(5);
        r1.k(true);
        r1.l(r8.g);
        if ((!r0.isEmpty()) == false) goto L9;
        r0.add(1, r1);
        goto L9
    L13:
        r3.wi(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void Ng() {
        com.yy.hiyo.channel.component.bottombar.toolsItem.items.s.e.a(getMvpContext());
    }

    private final void Ni() {
        if (getChannel().x().z0() == true) goto L5;
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L7;
    L10:
        boolean r0 = true;
    L11:
        com.yy.hiyo.channel.component.bottombar.f r1 = this.j;
        if (r1 == null) goto L16;
        r1.db(r0);
        return;
    L16:
        return;
    L7:
        if (getChannel().t3().N() == true) goto L10;
        r0 = false;
        goto L11
    }

    private final void Of(final List<com.yy.hiyo.channel.component.mention.bean.a> r6) {
        if (r6 != null) goto L4;
    L8:
        InputDialog r7 = this.k;
        if (r7 != null) goto L11;
        return;
    L11:
        Intrinsics.e(r7);
        r7.D1(0);
        InputDialog r8 = this.k;
        if ((r8 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L14;
        Intrinsics.e(r8);
        ((com.yy.hiyo.channel.component.mention.ui.a) r8).j2(null, getChannel());
    L14:
        InputDialog r9 = this.k;
        Intrinsics.e(r9);
        InputDialog r1 = this.k;
        Intrinsics.e(r1);
        String r2 = r1.O0();
        StringBuilder r3 = new StringBuilder();
        r3.append('@');
        InputDialog r4 = this.k;
        Intrinsics.e(r4);
        r3.append(r4.L0());
        r9.H1(kotlin.text.h.U(r2, r3.toString(), false, 2, null));
        return;
    L4:
        if (r6.size() == 0) goto L8;
        com.yy.hiyo.channel.component.robot.e.g.g(e(), getChannel().getOwnerUid(), new com.yy.hiyo.channel.component.bottombar.q(this, r6));
    }

    private final void Oh(GifSet r8) {
        ImageMsg.a r0 = new ImageMsg.a();
        if (r8 == null) goto L5;
        int r2 = r8.getType();
    L6:
        r0.d = r2;
        String r3 = null;
        if (r8 == null) goto L11;
        Gif r4 = r8.getNanoGif();
        if (r4 == null) goto L11;
        String r5 = r4.getUrl();
    L12:
        r0.c = r5;
        if (r8 == null) goto L17;
        Gif r6 = r8.getNanoGif();
        if (r6 == null) goto L17;
        int r7 = r6.getHeight();
    L18:
        r0.b = r7;
        if (r8 == null) goto L23;
        Gif r9 = r8.getNanoGif();
        if (r9 == null) goto L23;
        int r10 = r9.getWidth();
    L24:
        r0.a = r10;
        ImageMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k0(getChannel().e(), "", getChannel().t3().d4(), r0);
        List<MsgSection> r11 = r1.getSections();
        if (r11 == null) goto L27;
        MsgSection r12 = r11.get(0);
    L28:
        if (r12 == null) goto L36;
        if (r8 == null) goto L34;
        Gif r13 = r8.getNanoGif();
        if (r13 == null) goto L34;
        String r14 = r13.getUrl();
    L35:
        r12.setContent(r14);
    L34:
        r14 = null;
    L36:
        if (r8 == null) goto L40;
        Gif r15 = r8.getNanoGif();
        if (r15 == null) goto L40;
        r3 = r15.getUrl();
    L40:
        r1.setImageUrl(r3);
        r1.setDataChange(new Object());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r16 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r16 == null) goto L44;
        r16.w6(r1);
        return;
    L44:
        return;
    L27:
        r12 = null;
    L23:
        r10 = 0;
    L17:
        r7 = 0;
    L11:
        r5 = null;
        goto L12
    L5:
        r2 = 0;
        goto L6
    }

    private static final void Pf(BottomPresenter r4, List r5, com.yy.hiyo.channel.component.robot.bean.a r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r6 != null) goto L5;
    L9:
        r4.wi(r5);
        return;
    L5:
        if (r6.a == false) goto L9;
        long r0 = r6.c;
        if (r0 <= 0) goto L9;
        r4.Mf(r5, r0);
    }

    private final void Qf() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Z3();
    }

    private final void Qi(boolean r4) {
        UserInfo r1 = null;
        if (getChannel().t3().j1(com.yy.appbase.account.b.n()) == false) goto L12;
        WaitingSeatKvoData r0 = ((com.yy.hiyo.channel.service.seat.b) getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).t1();
        int r2 = r0.getTotalSize();
        if (r4 == false) goto L9;
        com.yy.hiyo.channel.cbase.model.bean.c r5 = r0.getLastUser();
        if (r5 == null) goto L9;
        r1 = r5.b();
    L9:
        com.yy.hiyo.channel.component.bottombar.f r6 = this.j;
        if (r6 == null) goto L16;
        r6.B7(true, r2, r1);
        return;
    L16:
        return;
    L12:
        com.yy.hiyo.channel.component.bottombar.f r7 = this.j;
        if (r7 == null) goto L18;
        r7.B7(false, 0, null);
        return;
    }

    private final void Ri() {
        boolean r1 = false;
        if (wh() == true) goto L9;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L27;
        r0.setSeatWaitingViewVisible(false);
        return;
    L27:
        return;
    L9:
        if (((com.yy.hiyo.channel.service.seat.b) getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).t1().isOpenedWaitingSeat() == true) goto L15;
        com.yy.hiyo.channel.component.bottombar.f r2 = this.j;
        if (r2 == null) goto L28;
        r2.setSeatWaitingViewVisible(false);
        return;
    L28:
        return;
    L15:
        if (getChannel().t3().j1(com.yy.appbase.account.b.n()) == false) goto L17;
    L22:
        com.yy.hiyo.channel.component.bottombar.f r3 = this.j;
        if (r3 == null) goto L30;
        r1 = true;
    L25:
        r3.setSeatWaitingViewVisible(r1);
        return;
    L30:
        return;
    L17:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L22;
        r3 = this.j;
        if (r3 != null) goto L25;
    }

    private final void Tf(boolean r1) {
    }

    private static final void Tg(BottomPresenter r1, String r2, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        ((GameLobbyPresenter) r1.getPresenter(GameLobbyPresenter.class)).Yf(r2, r3);
        ((GamePlayTabPresenter) r1.getPresenter(GamePlayTabPresenter.class)).Gf();
        return;
    }

    private final void Ti() {
        getChannel().g3().q7();
    }

    private static final void Ug(BottomPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r1 == null) goto L6;
        ((IPublicScreenModulePresenter) r0.getPresenter(IPublicScreenModulePresenter.class)).tf(r1);
        return;
    }

    private final void Wf() {
        if (wh() == false) goto L5;
        this.t.d(((com.yy.hiyo.channel.service.seat.b) getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).t1());
        Ri();
        return;
    L5:
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L10;
        r0.setSeatWaitingViewVisible(false);
        return;
    }

    private final void Wg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mic_line_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getChannel().e()).p("user_role", String.valueOf(getChannel().t3().d4())));
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Of();
    }

    private final void Yg() {
        ActivityAction r0 = getChannel().g3().getData().getToolsActData();
        if (r0 == null) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z3(r0.originType);
        com.yy.hiyo.wallet.base.action.a.a().b(r0);
        return;
    }

    private final void ag(String r5, com.yy.appbase.service.p r6, int r7, int r8) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
    L6:
        ArrayList r2 = new ArrayList();
        r2.add(Integer.valueOf(Source.S_ALBUM.getValue()));
        ArrayList r3 = new ArrayList();
        r3.add(r5);
        ArrayList r9 = new ArrayList();
        r9.add(Integer.valueOf(com.yy.hiyo.emotion.base.d.a.h(r7, r8)));
        if (r1 == null) goto L10;
        r1.cq(r2, r3, r9, new b(this, r6));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void ei(long r11) {
        ChannelInfo r0 = Ze().baseInfo;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.speakMode);
    L6:
        boolean r4 = true;
        if (r11 <= 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L18;
        long r12 = r11 - 1;
        bi(true);
        CountDownTimer r3 = this.s;
        if (r3 == null) goto L14;
        r3.cancel();
        this.s = null;
    L14:
        kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
        String r6 = x0.k(R.string.tips_banned_user_time);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_banned_user_time)");
        String r7 = String.format(r6, Arrays.copyOf(new Object[]{Long.valueOf((r12 / ((long) 60)) + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        this.p = r7;
        com.yy.hiyo.channel.component.bottombar.f r8 = this.j;
        if (r8 == null) goto L17;
        r8.q1(999, r7);
    L17:
        this.s = new j(this, r12 * ((long) 1000)).start();
    L73:
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "updateSendMsgBanned, banned:" + r2 + ", speakMode:" + r1 + ", mIsSendMsgBanned:" + wg(), new Object[0]);
        if (wg() == false) goto L83;
        InputDialog r13 = this.k;
        if (r13 == null) goto L79;
        r13.dismiss();
    L79:
        if (getMvpContext() == 0) goto L83;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L83;
        ((ChannelToolsPresenter) getPresenter(ChannelToolsPresenter.class)).j();
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Gf();
    L83:
        zh(wg());
        return;
    L18:
        CountDownTimer r14 = this.s;
        if (r14 == null) goto L22;
        r14.cancel();
        this.s = null;
    L22:
        if (r1 != null) goto L25;
    L59:
        if (r1 != null) goto L62;
    L70:
        bi(false);
        com.yy.hiyo.channel.component.bottombar.f r15 = this.j;
        if (r15 == null) goto L73;
    L72:
        String r9 = x0.k(R.string.tips_input_hint);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_input_hint)");
        r15.q1(-1, r9);
        goto L73
    L62:
        if (r1.intValue() != 3) goto L70;
        if (e0() == true) goto L70;
        if (getChannel().t3().N() == true) goto L70;
        bi(true);
        String r16 = x0.k(R.string.tips_bottom_banned_all);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.tips_bottom_banned_all)");
        this.p = r16;
        com.yy.hiyo.channel.component.bottombar.f r17 = this.j;
        if (r17 == null) goto L73;
        r17.q1(3, r16);
        goto L73
    L25:
        if (r1.intValue() != 2) goto L59;
        com.yy.hiyo.channel.base.service.plugin.a r18 = getChannel().R2();
        if (r18 == null) goto L33;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L33;
        if (r19.mode != 1) goto L33;
    L35:
        if (r4 == false) goto L43;
        if (getChannel().t3().d4() >= 5) goto L39;
    L38:
        Fi();
        goto L73
    L39:
        bi(false);
        r15 = this.j;
        if (r15 == null) goto L73;
    L43:
        if (Ze().baseInfo.version == 0) goto L45;
        com.yy.appbase.service.c0 r110 = ServiceManagerProxy.d();
        if (r110 == null) goto L73;
        com.yy.hiyo.channel.base.l r111 = (com.yy.hiyo.channel.base.l) r110.U(com.yy.hiyo.channel.base.l.class);
        if (r111 == null) goto L73;
        com.yy.hiyo.channel.base.service.j r112 = r111.tm(Ze().baseInfo.pid);
        if (r112 == null) goto L73;
        d1 r113 = r112.t3();
        if (r113 == null) goto L73;
        r113.wd(new k(this));
        goto L73
    L45:
        if (getChannel().t3().d4() < 5) goto L38;
        bi(false);
        r15 = this.j;
        if (r15 == null) goto L73;
    L33:
        r4 = false;
        goto L35
    L9:
        r2 = false;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private static final void gh(InputDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        r1.dismiss();
    }

    public static /* synthetic */ void jf(InputDialog r0) {
        gh(r0);
    }

    private final void ji(boolean r17, String r18, boolean r19, String r20, long r21, boolean r23, long r24, BaseImMsg r26, int r27) {
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
        return;
    L5:
        this.w = new v0(r17, r18, r19, r20, r21, r23, r26);
        this.r = r23;
        getContext().getWindow().setSoftInputMode(48);
        boolean r14 = true;
        if (this.k != null) goto L35;
        com.yy.hiyo.channel.component.bottombar.f r2 = this.j;
        if (r2 == null) goto L15;
        Integer r3 = r2.getViewType();
        if (r3 == null) goto L15;
        if (r3.intValue() != 2) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == true) goto L29;
        com.yy.hiyo.channel.component.bottombar.f r5 = this.j;
        if (r5 == null) goto L25;
        Integer r6 = r5.getViewType();
        if (r6 == null) goto L25;
        if (r6.intValue() != 4) goto L25;
        boolean r7 = true;
    L26:
        if (r7 == true) goto L29;
        com.yy.hiyo.channel.component.mention.ui.a r8 = new com.yy.hiyo.channel.component.mention.ui.a(getContext(), getChannel());
        this.k = r8;
        Intrinsics.e(r8);
        r8.D1(0);
        InputDialog r9 = this.k;
        Intrinsics.e(r9);
        ((com.yy.hiyo.channel.component.mention.ui.a) r9).i2(new l(this));
    L34:
        InputDialog r10 = this.k;
        Intrinsics.e(r10);
        r10.f2(this.H);
        InputDialog r11 = this.k;
        Intrinsics.e(r11);
        r11.L1(this);
        InputDialog r12 = this.k;
        Intrinsics.e(r12);
        r12.K1(this);
        InputDialog r13 = this.k;
        Intrinsics.e(r13);
        r13.M1(new m(this));
    L25:
        r7 = false;
    L29:
        InputDialog r15 = new InputDialog(getContext());
        this.k = r15;
        Intrinsics.e(r15);
        r15.D1(0);
        InputDialog r16 = this.k;
        Intrinsics.e(r16);
        r16.P1(r27);
        InputDialog r22 = this.k;
        Intrinsics.e(r22);
        if (r18 != null) goto L32;
        String r25 = "";
    L33:
        r22.Q1(r25);
        goto L34
    L32:
        r25 = r18;
    L15:
        r4 = false;
    L35:
        InputDialog r28 = this.k;
        Intrinsics.e(r28);
        r28.S1(r17, r18, r19, r20, r21, Ag(), r23, r24, r26);
        nh();
        if (Bg().Fa(com.yy.appbase.account.b.n()) == true) goto L38;
        String r1 = "3";
    L50:
        RoomTrack.INSTANCE.onVoiceRoomClickInput(e(), r1);
        return;
    L38:
        if (C8() == true) goto L48;
        d1 r29 = getChannel().t3();
        if (r29 != null) goto L42;
    L44:
        r14 = false;
    L45:
        if (r14 == true) goto L48;
        r1 = "2";
        goto L50
    L42:
        if (r29.N() != true) goto L44;
    L48:
        r1 = "1";
        goto L50
    }

    public static /* synthetic */ void kf(com.yy.hiyo.channel.component.topact.h r0) {
        Ah(r0);
    }

    static /* synthetic */ void ki(BottomPresenter r15, boolean r16, String r17, boolean r18, String r19, long r20, boolean r22, long r23, BaseImMsg r25, int r26, int r27, Object r28) {
        if (r28 != null) goto L23;
        if ((r27 & 32) == 0) goto L7;
        boolean r10 = false;
    L9:
        if ((r27 & 64) == 0) goto L11;
        long r11 = -1;
    L13:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L15;
        BaseImMsg r13 = null;
    L17:
        if ((r27 & 256) == 0) goto L19;
        int r14 = 0;
    L20:
        r15.ji(r16, r17, r18, r19, r20, r10, r11, r13, r14);
        return;
    L19:
        r14 = r26;
        goto L20
    L15:
        r13 = r25;
        goto L17
    L11:
        r11 = r23;
        goto L13
    L7:
        r10 = r22;
        goto L9
    L23:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDialogInner");
    }

    public static /* synthetic */ void lf(BottomPresenter r0, String r1) {
        yh(r0, r1);
    }

    private final com.yy.hiyo.channel.component.bottombar.a lg() {
        return (com.yy.hiyo.channel.component.bottombar.a) this.u.getValue();
    }

    public static /* synthetic */ void mf(BottomPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Ug(r0, r1, r2);
    }

    private final void mi(RoomDynamicBannerGiftAndBubble r5) {
        if (r5 == null) goto L17;
        FragmentActivity r1 = getContext();
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L7
        i3 r0 = i3.c(r2);     // Catch: Exception -> L7
    L9:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(context, …ftBubbleBinding::inflate)");
        BubbleTextView r3 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        r3.setText(r5.text);
        r3.setFillColor(-1);
        r3.setCornerRadius(com.yy.base.utils.w0.d(3.0f));
        com.yy.weight.bubble.g r4 = new com.yy.weight.bubble.g(r0.b(), r3);
        com.yy.hiyo.channel.component.bottombar.f r6 = this.j;
        if (r6 == null) goto L12;
        View r7 = r6.getGiftBox();
    L13:
        r4.r(r7, BubbleStyle.ArrowDirection.Down, com.yy.base.utils.w0.d(3.0f));
        return;
    L12:
        r7 = null;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r8 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r0 = i3.c(r8);
        goto L9
    }

    public static /* synthetic */ void nf(IPublicScreenModulePresenter r0, String r1, String r2, String r3, long r4, List r6) {
        qi(r0, r1, r2, r3, r4, r6);
    }

    public static /* synthetic */ void pf(BottomPresenter r0, boolean r1) {
        Ch(r0, r1);
    }

    public static /* synthetic */ void qf(ChannelBottomActBean r0, BottomPresenter r1) {
        Bh(r0, r1);
    }

    private final void qh(final Function1<? super Boolean, Unit> r6) {
        String r0 = cf().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (kotlin.text.h.U(r0, "camp", false, 2, null) == false) goto L7;
        ICampGamePresenter r1 = (ICampGamePresenter) getPresenter(ICampGamePresenter.class);
        if (r1 == null) goto L9;
        r1.kf(new BottomPresenter$isCampFish$1(this, r6));
        return;
    L9:
        return;
    L7:
        r6.invoke(Boolean.FALSE);
    }

    private static final void qi(IPublicScreenModulePresenter r8, String r9, String r10, String r11, long r12, List r14) {
        Intrinsics.checkNotNullParameter(r9, "$channelID");
        if (r14 != null) goto L5;
        return;
    L5:
        if ((!r14.isEmpty()) == false) goto L9;
        r8.yf(r9, r10 + com.yy.hiyo.channel.component.publicscreen.biz.a.a.c(), r11, r12, "", null);
        return;
    }

    public static /* synthetic */ void rf(BigFaceMsg r0, BottomPresenter r1) {
        Lh(r0, r1);
    }

    private final void ri() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.h3(getChannel().x().z0());
        return;
    }

    public static /* synthetic */ void sf(BottomPresenter r0, List r1, com.yy.hiyo.channel.component.robot.bean.a r2) {
        Pf(r0, r1, r2);
    }

    public static /* synthetic */ void tf(BottomPresenter r0, List r1, long r2, List r4) {
        Nf(r0, r1, r2, r4);
    }

    public static /* synthetic */ void uf(BottomPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Tg(r0, r1, r2);
    }

    private final com.yy.weight.reddot.e ug() {
        return (com.yy.weight.reddot.e) this.n.getValue();
    }

    public static final /* synthetic */ void vf(BottomPresenter r0, List r1) {
        r0.Of(r1);
    }

    public static final /* synthetic */ void wf(BottomPresenter r0, String r1, com.yy.appbase.service.p r2, int r3, int r4) {
        r0.ag(r1, r2, r3, r4);
    }

    private final boolean wh() {
        return ((com.yy.hiyo.channel.service.seat.b) getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).Nh();
    }

    private final void wi(List<com.yy.hiyo.channel.component.mention.bean.a> r4) {
        InputDialog r0 = this.k;
        if ((r0 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L30;
        Intrinsics.e(r0);
        r0.D1(4);
        InputDialog r1 = this.k;
        com.yy.hiyo.channel.component.mention.ui.a r2 = null;
        if ((r1 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L7;
        com.yy.hiyo.channel.component.mention.ui.a r3 = (com.yy.hiyo.channel.component.mention.ui.a) r1;
    L8:
        if (r3 == null) goto L10;
        String r5 = r3.O0();
    L11:
        if (r5 != null) goto L13;
    L16:
        boolean r6 = true;
    L17:
        if (r6 == false) goto L24;
        InputDialog r7 = this.k;
        if ((r7 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L21;
        com.yy.hiyo.channel.component.mention.ui.a r8 = (com.yy.hiyo.channel.component.mention.ui.a) r7;
    L22:
        if (r8 == null) goto L31;
        r8.j2(null, getChannel());
        return;
    L31:
        return;
    L21:
        r8 = null;
        goto L22
    L24:
        InputDialog r9 = this.k;
        if ((r9 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L27;
        r2 = (com.yy.hiyo.channel.component.mention.ui.a) r9;
    L27:
        if (r2 == null) goto L33;
        r2.j2(r4, getChannel());
        return;
    L33:
        return;
    L13:
        if (r5.length() == 0) goto L16;
        r6 = false;
        goto L17
    L10:
        r5 = null;
        goto L11
    L7:
        r3 = null;
        goto L8
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.b xf(BottomPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.appbase.service.p yf(BottomPresenter r0) {
        return r0.A;
    }

    private static final void yh(BottomPresenter r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        new com.yy.hiyo.im.base.k().a(r3, new e(r2));
    }

    public static /* synthetic */ void yi(BottomPresenter r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.xi(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPluginPanel");
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.a zf(BottomPresenter r0) {
        return r0.lg();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    @Nullable
    public FansBadgeBean A8() {
        return c0.a.c(this);
    }

    @Nullable
    protected LiveData<List<String>> Ag() {
        return null;
    }

    public void Ai() {
        ((SeatPresenter) getPresenter(SeatPresenter.class)).a9(-1, null);
    }

    @NotNull
    protected h1 Bg() {
        h1 r0 = getChannel().T2();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.seatService");
        return r0;
    }

    public void Bi(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "filterList");
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L5;
        r0.pb(r2);
    L5:
        this.i = true;
    }

    protected final boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public int Cg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return 8;
    L7:
        return r0.getViewVisible();
    }

    public void Ci(@NotNull com.yy.hiyo.dyres.inner.d r2) {
        Intrinsics.checkNotNullParameter(r2, "dResource");
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.Lb(r2);
        return;
    }

    protected void Dh() {
    }

    public void Di() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void Eg(int r9) {
        if (r9 != 2) goto L5;
        ChannelActivityEvent.e.b((com.yy.hiyo.channel.cbase.context.c) getMvpContext());
    L21:
        cg();
    L22:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Z2(com.yy.appbase.extension.a.a(Boolean.valueOf(uh())), eg());
        return;
    L5:
        if (r9 == 3) goto L19;
        com.yy.hiyo.mvp.base.e r10 = getPresenter(ChannelToolsPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r10, "getPresenter(ChannelToolsPresenter::class.java)");
        com.yy.hiyo.channel.component.bottombar.add.a.C1262a.a((com.yy.hiyo.channel.component.bottombar.add.a) r10, 0, 0, 0, 0, 15, null);
        cg();
        if (ChannelDefine.k(B()) == false) goto L22;
        com.yy.hiyo.channel.cbase.channelhiido.c r11 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
        boolean r1 = false;
        if (C8() == true) goto L17;
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L13;
    L15:
        boolean r2 = false;
    L16:
        if (r2 == true) goto L17;
    L18:
        r11.N(r1);
        goto L22
    L13:
        if (r0.N() != true) goto L15;
        r2 = true;
    L17:
        r1 = true;
        goto L18
    L19:
        com.yy.hiyo.channel.component.bottombar.toolsItem.items.s.e.a(getMvpContext());
        goto L21
    }

    public void Eh(int r1, boolean r2) {
        com.yy.hiyo.channel.component.bottombar.e.a.a(this, r1, r2);
    }

    protected void Ei() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setAddView(1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean F8() {
        return c0.a.l(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L5;
        ug().b(new com.yy.hiyo.channel.component.bottombar.k(this));
    L5:
        fi(true);
    }

    protected void Fg(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.l8();
    L5:
        Tf(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void G(@NotNull FavorItem r2) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        Nh(r2);
    }

    protected void Gg() {
    }

    public final void Gh() {
        Ei();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.e
    public void H9(@Nullable String r15, boolean r16, @Nullable String r17, long r18, @Nullable BaseImMsg r20) {
        ki(this, false, r15, r16, r17, r18, false, 0, r20, 0, 352, null);
    }

    public final void Hg(@NotNull ActivityAction r4) {
        Intrinsics.checkNotNullParameter(r4, "mActivityAction");
        ((PrivilegePresenter) getPresenter(PrivilegePresenter.class)).p6(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "dynamic_resource_location_click").p("active_id", String.valueOf(r4.id)));
    }

    public final void Hi(@Nullable String r2) {
        kg().n(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean I6() {
        return true;
    }

    protected void Ig() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void Ih(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof BottomViewV2) == false) goto L6;
        com.yy.hiyo.channel.cbase.utils.a.a(r2.getClass());
        this.j = (com.yy.hiyo.channel.component.bottombar.f) r2;
        return;
    }

    public void Ii(@NotNull BottomMvp$Type r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.y = r2;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.P9(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean J7() {
        return c0.a.k(this);
    }

    protected void Jg() {
        Lf();
        if (Xf() == false) goto L5;
        return;
    L5:
        Pair<Boolean, List<BigFaceTabInfoBean>> r0 = ih().f();
        if (r0 == null) goto L12;
        List<BigFaceTabInfoBean> r1 = r0.getSecond();
        if (r1 == null) goto L12;
        BigFaceTabInfoBean r2 = (BigFaceTabInfoBean) kotlin.collections.r.k0(r1, 0);
        if (r2 == null) goto L12;
        Long r3 = Long.valueOf(r2.getTabId());
    L13:
        long r4 = CommonExtensionsKt.p(r3);
        if (r4 <= 0) goto L16;
        Y8(r4);
    L17:
        RoomTrack.INSTANCE.onFaceEntranceClick(e());
        return;
    L16:
        com.yy.hiyo.channel.component.bottombar.e.a.c(this, 0, 1, null);
    L12:
        r3 = null;
        goto L13
    }

    public void Jh() {
    }

    protected void Ji() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setInputView(1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public long K() {
        return c0.a.b(this);
    }

    public void Kf(@NotNull com.yy.weight.reddot.a r2) {
        Intrinsics.checkNotNullParameter(r2, "redDot");
        ug().a(r2);
    }

    public void Kh(@Nullable FaceDbBean r11) {
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r2 = getChannel().e();
        long r3 = com.yy.appbase.account.b.n();
        int r5 = getChannel().t3().d4();
        Intrinsics.e(r11);
        final BigFaceMsg r12 = r1.b0(r2, r3, r5, r11, true, null, "");
        if (com.yy.base.utils.g.e() == true) goto L5;
    L10:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r0 == null) goto L15;
        r0.w6(r12);
        return;
    L15:
        return;
    L5:
        if (com.yy.base.utils.d1.l("env_svga_gift_ani_test", -1) != 2) goto L10;
        int r4 = 0;
    L8:
        if (r4 >= 100) goto L16;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.component.bottombar.n(r12, this), ((long) r4) * 500);
        r4 = r4 + 1;
        goto L8
    }

    public void Ki(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.j1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public int La() {
        return 1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean Le() {
        return c0.a.j(this);
    }

    public final void Lf() {
        Integer r0 = Integer.valueOf(((Integer) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().G0("back_channel_list_while_interact", 0)).intValue() + 1);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().D2("back_channel_list_while_interact", r0);
    }

    protected void Lg() {
        getChannel().x().zb(new c(this));
    }

    protected void Li() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L6;
        return;
    L6:
        if (Bg().Fa(com.yy.appbase.account.b.n()) == false) goto L25;
        long r0 = Bg().H(com.yy.appbase.account.b.n());
        if (com.yy.hiyo.channel.base.e0.e(r0) == false) goto L13;
        com.yy.hiyo.channel.component.bottombar.f r1 = this.j;
        if (r1 == null) goto L30;
        int r2 = 3;
    L28:
        r1.setMicView(r2);
        return;
    L30:
        return;
    L13:
        if (com.yy.hiyo.channel.base.e0.f(r0) == true) goto L15;
        r1 = this.j;
        if (r1 == null) goto L33;
        r2 = 2;
        goto L28
    L33:
        return;
    L15:
        if (getChannel().f3().a().currentVoiceFilterId <= 0) goto L19;
        r1 = this.j;
        if (r1 == null) goto L31;
        r2 = 4;
        goto L28
    L31:
        return;
    L19:
        r1 = this.j;
        if (r1 == null) goto L32;
        r2 = 1;
        goto L28
    L32:
        return;
    L25:
        r1 = this.j;
        if (r1 == null) goto L34;
        r2 = 0;
        goto L28
    }

    public void Mg() {
        Lf();
        j0();
        if (this.i == false) goto L6;
        com.yy.base.utils.d1.u(f933J, false);
        return;
    }

    public void Mh(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r7) {
        Intrinsics.checkNotNullParameter(r7, "entify");
        ImageMsg.a r0 = new ImageMsg.a();
        if (r7.b != Source.S_TENOR.getValue()) goto L5;
        int r1 = 1;
    L6:
        r0.d = r1;
        r0.c = r7.c;
        r0.b = r7.f;
        r0.a = r7.e;
        r0.e = ImageMsg.a.f;
        ImageMsg r2 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k0(getChannel().e(), "", getChannel().t3().d4(), r0);
        List<MsgSection> r3 = r2.getSections();
        if (r3 == null) goto L9;
        MsgSection r4 = r3.get(0);
    L10:
        if (r4 == null) goto L13;
        r4.setContent(r7.c);
    L13:
        r2.setImageUrl(r7.c);
        r2.setDataChange(new Object());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r8 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r8 == null) goto L17;
        r8.w6(r2);
        return;
    L17:
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    public final void Mi(boolean r1, boolean r2) {
        if (r1 == true) goto L5;
    L8:
        ((BottomMorePresenter) getPresenter(BottomMorePresenter.class)).j();
        return;
    L5:
        if (e0() == false) goto L7;
        return;
    L7:
        if (getChannel().t3().N() == false) goto L8;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void N4(@Nullable GifSet r1) {
        eh(r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean Na() {
        return c0.a.a(this);
    }

    public void Nh(@NotNull FavorItem r7) {
        Intrinsics.checkNotNullParameter(r7, "entify");
        ImageMsg.a r0 = new ImageMsg.a();
        Integer r1 = r7.source;
        int r2 = Source.S_TENOR.getValue();
        if (r1 != null) goto L6;
    L8:
        int r3 = 0;
    L9:
        r0.d = r3;
        r0.c = r7.url;
        Integer r4 = r7.height;
        Intrinsics.checkNotNullExpressionValue(r4, "height");
        r0.b = r4.intValue();
        Integer r5 = r7.width;
        Intrinsics.checkNotNullExpressionValue(r5, "width");
        r0.a = r5.intValue();
        r0.e = ImageMsg.a.f;
        ImageMsg r6 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k0(getChannel().e(), "", getChannel().t3().d4(), r0);
        List<MsgSection> r8 = r6.getSections();
        if (r8 == null) goto L12;
        MsgSection r9 = r8.get(0);
    L13:
        if (r9 == null) goto L16;
        r9.setContent(r7.url);
    L16:
        r6.setImageUrl(r7.url);
        r6.setDataChange(new Object());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r10 == null) goto L20;
        r10.w6(r6);
        return;
    L20:
        return;
    L12:
        r9 = null;
        goto L13
    L6:
        if (r1.intValue() != r2) goto L8;
        r3 = 1;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean Oa() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public long Ob() {
        return this.h;
    }

    protected void Og() {
        Lf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y3();
        if (Xf() == false) goto L5;
        return;
    L5:
        ti();
    }

    public void Oi(int r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.R7(r2);
        return;
    }

    protected void Pg() {
        ((TopPresenter) getPresenter(TopPresenter.class)).Yf();
    }

    public final void Ph(@NotNull String[] r6) {
        Intrinsics.checkNotNullParameter(r6, "paths");
        if (Xf() == false) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r6.length;
    L6:
        if (r0 >= r1) goto L8;
        String r2 = r6[r0];
        new com.yy.hiyo.im.base.k().a(r2, new i(this));
        r0 = r0 + 1;
        goto L6
    }

    public void Pi() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setPluginView(0);
        return;
    }

    public void Qg() {
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L7:
        if (com.yy.appbase.util.v.c("im_voice_room_invite_click", 700) == true) goto L10;
        return;
    L10:
        if (Bg().Fa(com.yy.appbase.account.b.n()) == true) goto L13;
        Li();
        return;
    L13:
        Sf();
    }

    public final void Qh(@NotNull com.yy.hiyo.channel.component.bottombar.b r2) {
        Intrinsics.checkNotNullParameter(r2, "actionListener");
        this.m = r2;
    }

    public final boolean Rf() {
        if (ef().getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void Rg() {
        Lf();
        com.yy.base.logger.m.l("BottomPresenter", "handleClickDownMic", new Object[0]);
        com.yy.hiyo.channel.cbase.module.party3d.a.a.v(e(), cf(), getChannel().T2().Af().size(), getChannel().T2().ea());
        if (getChannel().T2().W8() == true) goto L9;
        if (getChannel().T2().ea() == false) goto L9;
        qh(new BottomPresenter$handleClickMicBtn$1(this));
        return;
    L9:
        if (getChannel().T2().W8() == false) goto L11;
        com.yy.appbase.ui.dialog.e0 r0 = new com.yy.appbase.ui.dialog.e0();
        r0.q(rg());
        r0.n(new d(this));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
        return;
    L11:
        Ai();
    }

    public void Rh(int r6, int r7) {
        Boolean r0 = Dg(r6);
        StringBuilder r1 = new StringBuilder();
        r1.append("setAddRedPoint type: ");
        r1.append(r6);
        r1.append(", count: ");
        r1.append(r7);
        r1.append(", hadEntry: ");
        r1.append(r0);
        r1.append(", mView: ");
        boolean r2 = true;
        if (this.j == null) goto L5;
        boolean r3 = true;
    L6:
        r1.append(r3);
        com.yy.base.logger.m.l("BottomPresenter", r1.toString(), new Object[0]);
        int r4 = -1;
        if (r7 <= (-1)) goto L9;
        this.F.put(Integer.valueOf(r6), Integer.valueOf(r7));
    L11:
        if (jh() == true) goto L15;
        com.yy.base.logger.m.l("BottomPresenter", "setAddRedPoint hasNewRed, addRedPointTypeSet: " + this.F.size() + ",lastAddRedPoint: " + this.G.size(), new Object[0]);
        return;
    L15:
        if ((!this.F.isEmpty()) == false) goto L20;
        Iterator<T> r8 = this.F.entrySet().iterator();
        r4 = 0;
    L18:
        if (r8.hasNext() == false) goto L20;
        r4 = r4 + ((Number) ((Map.Entry) r8.next()).getValue()).intValue();
    L20:
        com.yy.hiyo.channel.component.bottombar.f r9 = this.j;
        if (r9 == null) goto L24;
        r9.setAddRedCount(r4);
    L24:
        if (getChannel().Q().yo() == true) goto L26;
    L28:
        r2 = false;
    L29:
        if (r2 == false) goto L33;
        Vf();
        return;
    L33:
        return;
    L26:
        if (getChannel().x().z0() == false) goto L28;
    L9:
        this.F.remove(Integer.valueOf(r6));
        this.G.remove(Integer.valueOf(r6));
        com.yy.base.utils.d1.y("key_tools_panel_red_point", com.yy.base.utils.json.a.o(this.G));
        goto L11
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean Sd() {
        return true;
    }

    protected void Sf() {
        long r0 = Bg().H(com.yy.appbase.account.b.n());
        com.yy.hiyo.channel.base.bean.j1 r2 = (com.yy.hiyo.channel.base.bean.j1) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().getExtra("ROOM_LIST_EVENT", null);
        if (r2 == null) goto L5;
        String r3 = r2.x();
    L7:
        if (r3 != null) goto L9;
    L12:
        boolean r6 = true;
    L13:
        if (r6 == false) goto L16;
        r3 = (String) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().getExtra("token", "");
    L16:
        if (com.yy.hiyo.channel.base.e0.e(r0) == false) goto L19;
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "点击麦--禁麦状态不能点击", new Object[0]);
        ToastUtils.q(getContext(), x0.k(R.string.tips_open_room_mic_forbid), 0);
        return;
    L19:
        if (com.yy.hiyo.channel.base.e0.f(r0) == false) goto L21;
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "点击麦--闭麦", new Object[0]);
        com.yy.hiyo.channel.base.service.t0 r1 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.mediaService");
        com.yy.hiyo.channel.base.service.t0.a.a(r1, 1, null, 2, null);
        RoomTrack.INSTANCE.onVoiceRoomClickCloseMic(e(), "2", r3);
        return;
    L21:
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "点击麦--开麦", new Object[0]);
        com.yy.hiyo.channel.base.service.t0 r4 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.mediaService");
        com.yy.hiyo.channel.base.service.t0.a.b(r4, 1, null, 2, null);
        RoomTrack.INSTANCE.onVoiceRoomClickOpenMic(e(), "2", r3);
        return;
    L9:
        if (r3.length() == 0) goto L12;
        r6 = false;
        goto L13
    L5:
        r3 = null;
        goto L7
    }

    public void Sg() {
        if (ph() == false) goto L6;
        return;
    L6:
        if (((GameEntrancePresenter) getPresenter(GameEntrancePresenter.class)).qf() == true) goto L8;
    L10:
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Lf(new com.yy.hiyo.channel.component.bottombar.m(this));
    L11:
        com.hgrouter.service.b r1 = ServiceManagerProxy.getService(m1.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(ITeamUpGameService::class.java)");
        BasePresenter r0 = getPresenter(GamePlayTabPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(GamePlayTabPresenter::class.java)");
        GamePlayTabPresenter.Nf((GamePlayTabPresenter) r0, false, false, ((m1) r1).jA(e()), 3, null);
        return;
    L8:
        if (Intrinsics.c(getChannel().R2().yf().getPluginId(), "base") == false) goto L10;
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Lf(new com.yy.hiyo.channel.component.bottombar.l(this));
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.c(e(), getChannel().t3().d4(), 1);
        goto L11
    }

    public void Sh(int r1, boolean r2) {
        if (r2 == false) goto L4;
        int r3 = 0;
    L5:
        Rh(r1, r3);
        return;
    L4:
        r3 = -1;
        goto L5
    }

    public final void Si() {
        d1 r0 = getChannel().t3();
        if (r0 == null) goto L6;
        r0.E5(com.yy.appbase.account.b.n(), new q(this));
        return;
    }

    public void Th(@Nullable String r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setBg(r2);
        return;
    }

    public final boolean Uf() {
        return !Xf();
    }

    public void Uh(int r1) {
        com.yy.hiyo.channel.component.bottombar.e.a.b(this, r1);
    }

    protected void Ui() {
        Li();
        Pi();
        Ei();
        Ji();
        Di();
        Ni();
        ri();
        Ti();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean V7() {
        return this.q;
    }

    public final void Vf() {
        boolean r1 = true;
        if (getChannel().Q().yo() == true) goto L5;
    L7:
        boolean r0 = false;
    L9:
        if ((this instanceof VoiceRoomBottomPresenter) == false) goto L30;
        int r3 = getChannel().R2().yf().getMode();
        if (r3 != 14) goto L13;
        boolean r4 = true;
    L15:
        if (r3 != 18) goto L17;
        boolean r5 = true;
    L19:
        if (e0() == false) goto L21;
    L22:
        if (r4 == true) goto L28;
        if (r5 == true) goto L25;
    L27:
        boolean r6 = true;
    L29:
        boolean r7 = true;
    L31:
        if (r0 == false) goto L33;
        boolean r2 = PluginMoreRedDotMgr.a.a(PluginMoreRedDotMgr.RedType.TOOLS, jh());
    L34:
        if (r6 == false) goto L36;
        boolean r8 = PluginMoreRedDotMgr.a.a(PluginMoreRedDotMgr.RedType.PLUGIN, com.yy.hiyo.channel.component.redpoint.a.a.b());
    L37:
        if (r7 == false) goto L39;
        boolean r9 = PluginMoreRedDotMgr.a.a(PluginMoreRedDotMgr.RedType.ACT, ChannelRedPointManager.INSTANCE.hasNewUnRead());
    L40:
        com.yy.hiyo.channel.component.bottombar.f r10 = this.j;
        if (r10 == null) goto L49;
        if (r2 == true) goto L47;
        if (r8 == true) goto L47;
        if (r9 == true) goto L47;
        r1 = false;
    L47:
        r10.L9(r1);
        return;
    L49:
        return;
    L39:
        r9 = false;
        goto L40
    L36:
        r8 = false;
        goto L37
    L33:
        r2 = false;
        goto L34
    L25:
        if (getChannel().t3().S1() == true) goto L27;
    L28:
        r6 = false;
        goto L29
    L21:
        if (getChannel().t3().N() == false) goto L28;
    L17:
        r5 = false;
        goto L19
    L13:
        r4 = false;
        goto L15
    L30:
        r6 = true;
        r7 = false;
        goto L31
    L5:
        if (getChannel().x().z0() == false) goto L7;
        r0 = true;
        goto L9
    }

    protected void Vg() {
        yi(this, false, 1, null);
        RoomTrack.INSTANCE.roomGameClick(e());
    }

    public void Vh(boolean r3) {
        this.q = r3;
        int r0 = !r3 ? 1 : 0;
        com.yy.hiyo.channel.component.bottombar.f r1 = this.j;
        if (r1 == null) goto L5;
        r1.setFaceView(r0);
    L5:
        InputDialog r2 = this.k;
        if (r2 == null) goto L9;
        r2.E1(r3);
        return;
    }

    protected final void Wh(boolean r1) {
        this.i = r1;
    }

    public boolean Xf() {
        if (wg() == false) goto L6;
        ToastUtils.q(getContext(), this.p, 0);
    L6:
        return wg();
    }

    protected void Xg() {
    }

    public void Xh(int r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setImRedDot(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void Y1(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Mh(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void Y7(@Nullable FaceDbBean r1) {
        dh(r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.e
    public void Y8(long r15) {
        ki(this, true, null, false, null, -1, false, r15, null, 0, 384, null);
    }

    public void Yf() {
        this.z.l();
    }

    public final void Yh(int r1) {
        this.C = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean Zb() {
        return c0.a.f(this);
    }

    public void Zf() {
        this.z.g();
    }

    public void Zg() {
        if (getChannel().v3().a().getMIsPannelSpread() == false) goto L5;
        String r1 = "2";
    L7:
        if (Bg().W8() == false) goto L11;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).pg(null);
        com.yy.hiyo.channel.base.hiido.a.a.a(r1);
        if (getChannel().s3().c4() == false) goto L20;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w5(e(), true);
        return;
    L20:
        return;
    L11:
        boolean r2 = Bg().Af().isEmpty();
        IGeneralModulePresenter r0 = (IGeneralModulePresenter) getPresenter(IGeneralModulePresenter.class);
        if (r2 == false) goto L16;
        r0.kf(null);
        com.yy.hiyo.channel.base.hiido.a.a.e(r1);
        if (getChannel().s3().c4() == false) goto L22;
    L18:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.f(e(), true);
        return;
    L22:
        return;
    L16:
        r0.jf();
        com.yy.hiyo.channel.base.hiido.a.a.e(r1);
        if (getChannel().s3().c4() == true) goto L18;
        return;
    L5:
        r1 = "1";
        goto L7
    }

    public final void Zh(int r1) {
        this.B = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean ac() {
        return true;
    }

    public void ah() {
    }

    public final void ai(boolean r1) {
        this.D = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void b2(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
        if (kotlin.text.h.h0(r8, "@", 0, false, 6, null) != 0) goto L8;
        if (r8.length() <= 1) goto L8;
        String r9 = r8.substring(1);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
    L11:
        MentionDataManager.INSTANCE.requestData(r9, getChannel(), new o(this));
        return;
    L8:
        if (Intrinsics.c(r8, "@") == false) goto L10;
        r9 = "[@]";
        goto L11
    L10:
        r9 = "";
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    @NotNull
    public List<FansBadgeBean> b5() {
        return c0.a.e(this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean bc(@NotNull BigFaceTabInfoBean r4) {
        Intrinsics.checkNotNullParameter(r4, "bean");
        if (r4.getTabType() == ETabType.ETabTheme.getValue()) goto L5;
        return false;
    L5:
        if (((com.yy.hiyo.channel.service.themeroom.e) getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).fi() == r4.getThemeId()) goto L7;
    L8:
        return true;
    L7:
        if (r4.isOffline() == true) goto L8;
        return false;
    }

    public final void bg() {
        if (this.k == null) goto L12;
        CountDownTimer r0 = this.s;
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        InputDialog r1 = this.k;
        Intrinsics.e(r1);
        if (r1.isShowing() == false) goto L10;
        InputDialog r2 = this.k;
        Intrinsics.e(r2);
        r2.dismiss();
    L10:
        InputDialog r3 = this.k;
        Intrinsics.e(r3);
        r3.B1();
        this.k = null;
        return;
    }

    public void bh(@NotNull String r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        if (com.yy.base.utils.r.e(r6) == true) goto L12;
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r2 = e();
        d1 r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3();
        if (r3 == null) goto L7;
        int r4 = r3.d4();
    L8:
        PureTextMsg r8 = r1.Q(r2, r6, r4);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r5 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L11;
        r5.w6(r8);
    L11:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_SEND_ROOM_MSG, PunishType.PT_DEV_SEND_ROOM_MSG});
        Dh();
        goto L12
    L7:
        r4 = 0;
    L12:
        if (r7 == false) goto L17;
        InputDialog r9 = this.k;
        if (r9 == null) goto L17;
        r9.dismiss();
    L17:
        if (com.yy.hiyo.channel.utils.b.a.b() == false) goto L20;
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).wf();
        return;
    }

    protected void bi(boolean r1) {
        this.o = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void ca(@NotNull com.yy.hiyo.channel.component.bottombar.v2.bigface.b r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        c0.a.m(this, r2);
        ((FaceRedDotViewModel) getViewModel(FaceRedDotViewModel.class)).sf(r2.a());
    }

    public final void cg() {
        this.G.clear();
        this.G.putAll(this.F);
        com.yy.base.utils.d1.y("key_tools_panel_red_point", com.yy.base.utils.json.a.o(this.G));
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setAddRedCount(-1);
        return;
    }

    public void ch(boolean r1) {
        if (r1 == false) goto L6;
        InputDialog r2 = this.k;
        if (r2 == null) goto L6;
        r2.dismiss();
    L6:
        ((QuickAnswerPresenter) getPresenter(QuickAnswerPresenter.class)).qf();
    }

    protected final void ci(@Nullable com.yy.hiyo.channel.component.bottombar.f r1) {
        this.j = r1;
    }

    public void dg(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.I4(r2);
        return;
    }

    protected void dh(@Nullable FaceDbBean r7) {
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "onBigFaceSelect " + r7, new Object[0]);
        if (com.yy.appbase.util.v.c("sendBigFace", 1000) == true) goto L6;
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "onBigFaceSelect send frequently", new Object[0]);
        return;
    L6:
        Kh(r7);
        if (La() == 1) goto L12;
        InputDialog r8 = this.k;
        if (r8 == null) goto L13;
        r8.dismiss();
        return;
    L13:
        return;
    }

    public final void di(@NotNull com.yy.hiyo.channel.component.bottombar.c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.l = r2;
    }

    protected final boolean e0() {
        return getChannel().t3().O(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void e2() {
        InputDialog r0 = this.k;
        if ((r0 instanceof com.yy.hiyo.channel.component.mention.ui.a) == false) goto L6;
        Intrinsics.e(r0);
        r0.D1(0);
        InputDialog r1 = this.k;
        Intrinsics.e(r1);
        ((com.yy.hiyo.channel.component.mention.ui.a) r1).j2(null, getChannel());
        return;
    }

    public final int eg() {
        if ((!this.F.isEmpty()) == false) goto L8;
        int r0 = 0;
        Iterator<T> r1 = this.F.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        r0 = r0 + ((Number) ((Map.Entry) r1.next()).getValue()).intValue();
        goto L6
    L11:
        return r0;
    L8:
        return -1;
    }

    protected void eh(@Nullable GifSet r4) {
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "onBigFaceSelect " + r4, new Object[0]);
        Oh(r4);
        if (La() == 1) goto L11;
        final InputDialog r5 = this.k;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.t1() == false) goto L9;
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new com.yy.hiyo.channel.component.bottombar.o(r5)), 300);
        return;
    L9:
        r5.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void f1(boolean r1) {
        c0.a.o(this, r1);
    }

    @Nullable
    public View fg() {
        Object r0 = this.j;
        if ((r0 instanceof View) == true) goto L7;
        return null;
    L7:
        return (View) r0;
    }

    public void fi(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.setViewVisible(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        super.g5(r1, r2);
        Si();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public int ge() {
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.d4();
    }

    @NotNull
    protected final FragmentActivity getContext() {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
        return r0;
    }

    @Nullable
    public Rect gg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L8;
        View r1 = r0.getView();
        if (r1 != null) goto L7;
        return null;
    L7:
        return new Rect(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
    L8:
        return null;
    }

    protected final void gi() {
        if (Xf() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.bottombar.v2.bigface.e r0 = new com.yy.hiyo.channel.component.bottombar.v2.bigface.e(getContext(), e());
        this.v = r0;
        Intrinsics.e(r0);
        r0.setOnDialogListener(this);
        com.yy.hiyo.channel.component.bottombar.v2.bigface.e r1 = this.v;
        Intrinsics.e(r1);
        r1.setPresenter(this);
        com.yy.hiyo.channel.component.bottombar.v2.bigface.e r2 = this.v;
        Intrinsics.e(r2);
        r2.a0(ef());
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c hg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDressUpParam();
    }

    protected boolean hh() {
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L17;
        d1 r2 = getChannel().t3();
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L17;
    L19:
        return false;
    L12:
        if (r2.N() != true) goto L14;
        r3 = true;
    L17:
        if (ChannelDefine.f(getChannel().R2().yf().mode) == true) goto L19;
        return true;
    L5:
        if (r0.S1() != true) goto L7;
        r1 = true;
        goto L8
    }

    public void hi(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.P4(r2);
        return;
    }

    public void hideMatchingView() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.hideMatchingView();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        this.t.d(getChannel().f3().a());
        this.t.d(getChannel().g3().getData());
        Fh();
    }

    public final void ig() {
        getChannel().g3().u1();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Pair<Boolean, List<BigFaceTabInfoBean>>> ih() {
        return ((FaceRedDotViewModel) getViewModel(FaceRedDotViewModel.class)).qf();
    }

    public void ii(@Nullable List<String> r2, @Nullable List<String> r3, int r4, int r5) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.n8(r2, r3, r4, r5);
        return;
    }

    protected void initView() {
        getChannel().U2();
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L5;
        r0.setViewType(1);
    L5:
        Ui();
        Qf();
        Bg().o2(this);
        getChannel().g3().u1();
        getChannel().g3().q7();
        getChannel().g3().Hf();
        lg().a(this.j);
        Wf();
    }

    protected void j0() {
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(1);
        r1.setGiftCarouselAnim(this.i);
        if (Intrinsics.c(cf(), "wangguojizhan_yuyinfang") == false) goto L12;
        vd r2 = (vd) UnifyConfig.INSTANCE.getConfigData(BssCode.WANGGUOJIZHAN_DEFAULT_GIFT);
        if (r2 != null) goto L8;
        com.yy.base.logger.m.d("BottomPresenter", "showGiftPanel data is null", new Object[0]);
        goto L12
    L8:
        if (r2.a() <= 0) goto L10;
        r1.setPropId(r2.a());
        goto L12
    L10:
        com.yy.base.logger.m.d("BottomPresenter", "showGiftPanel propId not valid: " + r2.a(), new Object[0]);
    L12:
        if (B() != 104) goto L14;
    L17:
        o2 r3 = (o2) UnifyConfig.INSTANCE.getConfigData(BssCode.CLOUD_GAME_DEFAULT_GIFT_CONFIG);
        if (r3 != null) goto L21;
        com.yy.base.logger.m.d("BottomPresenter", "showGiftPanel data is null", new Object[0]);
    L30:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r1);
        return;
    L21:
        if (B() != 104) goto L23;
        String r0 = cf();
    L26:
        int r4 = r3.a(r0);
        if (r4 <= 0) goto L29;
        r1.setPropId(r4);
        goto L30
    L29:
        com.yy.base.logger.m.d("BottomPresenter", "showGiftPanel propId not valid: " + r4, new Object[0]);
        goto L30
    L23:
        r0 = ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).Cf();
        if (r0 != null) goto L26;
        r0 = "";
        goto L26
    L14:
        if (B() != 14) goto L30;
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L30;
        goto L17
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean jb() {
        return c0.a.r(this);
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c jg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDynamicParam();
    }

    public final boolean jh() {
        Iterator<Map.Entry<Integer, Integer>> r0 = this.F.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<Integer, Integer> r1 = r0.next();
        int r2 = r1.getValue().intValue();
        Integer r3 = this.G.get(r1.getKey());
        if (r3 == null) goto L7;
        if (r2 == r3.intValue()) goto L4;
        return true;
    L7:
        return true;
    L11:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void k() {
        com.yy.framework.core.v.r().b(com.yy.appbase.a.h.a, 2);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.M4();
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        int r1 = com.yy.appbase.notify.a.h0;
        r0.t(r1, this);
        com.yy.framework.core.z.i().p(r1, this);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> kg() {
        return (com.yy.appbase.safelivedata.a) this.x.getValue();
    }

    public final void kh() {
        InputDialog r0 = this.k;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public /* bridge */ /* synthetic */ LiveData l2() {
        return ih();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        bg();
        MentionDataManager.INSTANCE.clear();
    }

    protected void lh(@NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.bottombar.v2.BottomViewV2");
        r3.c((BottomViewV2) r0);
    }

    public final void li(boolean r2) {
        this.H = r2;
        InputDialog r0 = this.k;
        if (r0 == null) goto L6;
        r0.f2(r2);
        return;
    }

    @NotNull
    public BottomMvp$Type mg() {
        return this.y;
    }

    public void mh() {
    }

    @Nullable
    public final View ng() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getGiftBox();
    }

    public void nh() {
    }

    public final void ni() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.d1.g("key_boolean_has_guide_base_channel_game", false) == false) goto L8;
        return;
    L8:
        com.yy.hiyo.channel.component.bottombar.f r2 = this.j;
        if (r2 == null) goto L16;
        View r3 = r2.getView();
        if (r3 == null) goto L17;
        View r4 = r3.findViewById(R.id.iv_pk);
        if (r4 == null) goto L18;
        FragmentActivity r5 = getContext();
        String r6 = x0.k(R.string.guide_to_play_game);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.guide_to_play_game)");
        com.yy.appbase.ui.widget.bubble.a.d(r4, r5, r6, -1, 2000, 0, 0, 0, 0, 0, Color.parseColor("#333333"), 0, null, 7136, null);
        com.yy.base.utils.d1.u("key_boolean_has_guide_base_channel_game", true);
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r17) {
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.NOTIFICATION);
        int r0 = r17.a;
        int r1 = com.yy.appbase.notify.a.h0;
        if (r0 != r1) goto L6;
        com.yy.framework.core.z.i().t(r1, this);
        ki(this, true, null, false, null, -1, false, 0, null, 0, 480, null);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void o(boolean r3, @NotNull com.yy.appbase.service.q r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
    L6:
        if (r1 == null) goto L9;
        r1.o(r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void o0(@NotNull com.yy.appbase.floatnotice.a r2) {
        Intrinsics.checkNotNullParameter(r2, "notice");
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.N7(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void o8(int r1) {
        c0.a.n(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void oe(@Nullable String r10, boolean r11, @Nullable String r12, long r13, @Nullable BaseImMsg r15) {
        IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        if (r1 != null) goto L6;
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "clickSendMsg chatPresenter null", new Object[0]);
        return;
    L6:
        String r7 = PrivilegeHelper.a.e(com.yy.appbase.account.b.n());
        String r2 = e();
        if (r11 == true) goto L9;
        String r4 = "";
    L10:
        r1.yf(r2, r10, r4, r13, r7, r15);
        if (this.r == false) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quick_msg_send_click"));
    L13:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_SEND_ROOM_MSG, PunishType.PT_DEV_SEND_ROOM_MSG});
        this.w = v0.h.a();
        return;
    L9:
        r4 = r12;
        goto L10
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c og() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getGiftButtonParam();
    }

    @NotNull
    protected com.yy.hiyo.channel.component.bottombar.f oh() {
        return new BottomViewV2(getContext());
    }

    public void oi(@Nullable String r7, long r8, long r10) {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.m1(r7, r8, r10);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_tools_act", sourceClass = ChannelBottomActBean.class)
    public final void onActChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.source<ChannelBottomActBean>()");
        ChannelBottomActBean r4 = (ChannelBottomActBean) r3;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.ib(r4.getToolsActData());
        return;
    }

    @KvoMethodAnnotation(name = "bubble", sourceClass = ChannelBottomActBean.class)
    public final void onBubbleTipsChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.source<ChannelBottomActBean>()");
        BubbleNotify r4 = ((ChannelBottomActBean) r3).getBubble();
        if (r4 == null) goto L8;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L9;
        r0.l2(r4);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "isCloseBox", sourceClass = ChannelBottomActBean.class)
    public final void onCloseBoxChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.source<ChannelBottomActBean>()");
        ChannelBottomActBean r5 = (ChannelBottomActBean) r4;
        if (r5.getCloseBox() == false) goto L5;
        ((OrderBoxPresenter) getPresenter(OrderBoxPresenter.class)).lf();
        return;
    L5:
        OrderBoxPresenter r0 = (OrderBoxPresenter) getPresenter(OrderBoxPresenter.class);
        String r6 = r5.getBoxToken();
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        r0.mf(r6);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        bg();
        com.yy.hiyo.channel.base.service.f r0 = getChannel().g3();
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        Bg().Q6(this);
        this.t.a();
        lg().a(null);
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((com.yy.hiyo.wallet.base.e) r1.U(com.yy.hiyo.wallet.base.e.class)).Qk(null);
        Hh();
        if (ff() == false) goto L10;
        com.yy.hiyo.channel.component.bottombar.f r2 = this.j;
        if (r2 == null) goto L10;
        r2.ec();
    L10:
        this.m = null;
        this.j = null;
    }

    @KvoMethodAnnotation(name = "dynaActList", sourceClass = ChannelBottomActBean.class)
    public final void onDynaListChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.source<ChannelBottomActBean>()");
        ChannelBottomActBean r5 = (ChannelBottomActBean) r4;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.b4(r5.getVisible(), r5.getList());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_floatAnim", sourceClass = ChannelBottomActBean.class)
    public final void onFloatAnimChange(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "eventIntent");
        com.yy.base.event.kvo.e r10 = r9.t();
        Intrinsics.checkNotNullExpressionValue(r10, "eventIntent.source<ChannelBottomActBean>()");
        RoomDynamicBannerGift r11 = ((ChannelBottomActBean) r10).getFloatAnim();
        if (r11 == null) goto L10;
        String r5 = r11.pic_url;
        if (r5 == null) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.param.c r2 = com.yy.hiyo.wallet.base.revenue.gift.param.c.e().i((int) (((double) com.yy.base.utils.w0.j(getContext())) * 0.5d)).j((int) (((double) com.yy.base.utils.w0.g(getContext())) * 0.5d)).f();
        com.yy.hiyo.wallet.base.revenue.gift.param.c r3 = jg();
        if (r3 == null) goto L12;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        Intrinsics.checkNotNullExpressionValue(r2, "startLocation");
        RelativeLayout r4 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r4, "window.extLayer");
        int r7 = com.yy.appbase.f.n;
        final com.yy.hiyo.channel.component.topact.h r12 = new com.yy.hiyo.channel.component.topact.h(r1, r2, r3, r4, r5, r7, r7);
        r12.setScale(0.5f);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.component.bottombar.j(r12), 1000);
        return;
    L12:
        return;
    L11:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_float_gift_and_bubble", sourceClass = ChannelBottomActBean.class, thread = 1)
    public final void onFloatGiftAndBubbleNotify(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "eventIntent.source<ChannelBottomActBean>()");
        final ChannelBottomActBean r6 = (ChannelBottomActBean) r5;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.component.bottombar.g(r6, this), 1000);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        super.onMyRoleChanged(r3, r4);
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "onMyRoleChanged, newRoleType:" + r4, new Object[0]);
        Pi();
        Si();
        Qi(false);
    }

    public void onPause() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    public void onResume() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(@Nullable String r1, long r2, int r4) {
        super.onRoleChanged(r1, r2, r4);
        Ui();
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@NotNull List<? extends com.yy.hiyo.channel.base.bean.m1> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatList");
        if (Bg().W8() == true) goto L5;
        getChannel().f3().x0();
    L5:
        Ui();
        Ri();
    }

    @KvoMethodAnnotation(name = "kvo_opened_queue_white", sourceClass = WaitingSeatKvoData.class)
    public final void onSeatWaitingPermissionChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if ((r2.o() instanceof com.yy.hiyo.channel.cbase.model.data.a) == false) goto L6;
        Ri();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_add_queue_user", sourceClass = WaitingSeatKvoData.class)
    public final void onSeatWaitingSizeAdd(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.o();
        if ((r3 instanceof Integer) == false) goto L5;
        Integer r4 = (Integer) r3;
    L6:
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.intValue() <= 0) goto L12;
        Qi(true);
        return;
    L12:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_waiting_queue", sourceClass = WaitingSeatKvoData.class)
    public final void onSeatWaitingSizeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if ((r2.o() instanceof Integer) == false) goto L6;
        Qi(false);
        return;
    }

    @KvoMethodAnnotation(name = "bannerShake", sourceClass = ChannelBottomActBean.class)
    public final void onShakeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.source<ChannelBottomActBean>()");
        ChannelBottomActBean r4 = (ChannelBottomActBean) r3;
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.F3(r4.getShake());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onSpeakBanned(long r4, boolean r6) {
        super.onSpeakBanned(r4, r6);
        if (r4 != com.yy.appbase.account.b.n()) goto L6;
        com.yy.base.featurelog.d.b("FTChannelBottomBar", "onSpeakBanned, banned:" + r6, new Object[0]);
        Si();
        return;
    }

    @KvoMethodAnnotation(name = "currentVoiceFilterId", sourceClass = VoiceFilterData.class, thread = 1)
    public void onVoiceFilterChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Li();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void p0(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.MSG);
        com.yy.hiyo.channel.component.bottombar.c r0 = this.l;
        if (r0 == null) goto L5;
        r0.i2(r13);
    L5:
        mh();
        v0 r1 = this.w;
        InputDialog r14 = this.k;
        if (r14 == null) goto L8;
        String r15 = r14.O0();
    L9:
        if (r15 != null) goto L11;
        r15 = "";
    L11:
        this.w = v0.c(r1, false, r15, false, null, 0, false, null, 125, null);
        return;
    L8:
        r15 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void p7(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        c0.a.q(this, r2);
        ((BarragePresenter) getPresenter(BarragePresenter.class)).yf(r2);
    }

    public final int pg() {
        return this.C;
    }

    public boolean ph() {
        return false;
    }

    public void pi(@NotNull final String r9, @Nullable final String r10, boolean r11, @Nullable final String r12, final long r13) {
        Intrinsics.checkNotNullParameter(r9, "channelID");
        final IPublicScreenModulePresenter r14 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        r14.uf(r9, new com.yy.hiyo.channel.component.bottombar.p(r14, r9, r10, r12, r13));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean qd() {
        return c0.a.h(this);
    }

    public final int qg() {
        return this.B;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public int re() {
        return 500;
    }

    @NotNull
    public String rg() {
        String r0 = x0.k(R.string.short_tips_double_dialog_down_seat);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short…_double_dialog_down_seat)");
        return r0;
    }

    public final boolean rh() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.U3();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public int s1() {
        return (int) getChannel().g3().s1();
    }

    @NotNull
    protected final com.yy.base.event.kvo.helper.a sg() {
        return this.t;
    }

    protected final boolean sh() {
        return this.i;
    }

    public void si(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L5;
        r0.u1(r4);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h2(uh(), eg(), "4");
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == false) goto L6;
        this.j = oh();
        lh((YYPlaceHolderView) r2);
    L9:
        com.yy.hiyo.channel.component.bottombar.f r3 = this.j;
        Intrinsics.e(r3);
        r3.setPresenter(this);
        com.yy.hiyo.channel.component.bottombar.f r4 = this.j;
        Intrinsics.e(r4);
        r4.setOnViewClickListener(this.z);
        initView();
        BottomPopWindowGuidePresenter r5 = (BottomPopWindowGuidePresenter) getPresenter(BottomPopWindowGuidePresenter.class);
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 == null) goto L12;
        View r1 = r0.getPluginContainer();
    L13:
        r5.tf(r1);
        com.yy.hiyo.channel.component.bottombar.f r6 = this.j;
        Intrinsics.e(r6);
        r6.P9(this.y);
        if (getChannel().s3().c4() == false) goto L17;
        com.yy.hiyo.channel.component.bottombar.f r7 = this.j;
        Intrinsics.e(r7);
        r7.hb(true);
        return;
    L17:
        return;
    L12:
        r1 = null;
        goto L13
    L6:
        if (ff() == true) goto L8;
        return;
    L8:
        Ih(r2);
        goto L9
    }

    public final boolean tg() {
        return this.D;
    }

    public boolean th(long r3) {
        return Bg().Fa(com.yy.appbase.account.b.n());
    }

    public void ti() {
        String r0 = this.w.h();
        if (this.w.i() == true) goto L5;
    L7:
        ki(this, this.w.f(), r0, this.w.i(), this.w.d(), this.w.e(), this.w.g(), 0, null, 0, 448, null);
        return;
    L5:
        if (Intrinsics.c(this.w.d(), this.w.h()) == false) goto L7;
        r0 = r0 + ' ';
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public boolean u6() {
        if (getChannel().R2().yf().mode != 1) goto L5;
    L7:
        return false;
    L5:
        if (getChannel().R2().yf().mode == 19) goto L7;
        return true;
    }

    public final boolean uh() {
        return this.F.isEmpty();
    }

    public final void ui(@Nullable String r15, boolean r16, @Nullable String r17, long r18, int r20) {
        ki(this, false, r15, r16, r17, r18, false, 0, null, r20, 224, null);
    }

    @Nullable
    protected final InputDialog vg() {
        return this.k;
    }

    public boolean vh() {
        return wg();
    }

    public final void vi() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e(p1.p(x0.k(R.string.tips_channel_group_guest_add_limit), new Object[0])).c(true).g(true).h(x0.k(R.string.btn_cancel)).f(x0.k(R.string.title_top_join)).d(new n(this)).a();
        ((TopPresenter) getPresenter(TopPresenter.class)).eg();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
    public void w(@NotNull com.yy.appbase.service.p r5) {
        Intrinsics.checkNotNullParameter(r5, "cb");
        kh();
        this.D = true;
        this.A = r5;
        AlbumConfig r6 = AlbumConfig.getDefault();
        r6.type = 2;
        r6.mMediaMode = 4;
        r6.styleType = 1;
        Map<String, Object> r0 = r6.toolMap;
        Intrinsics.checkNotNullExpressionValue(r0, "toolMap");
        r0.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        com.yy.hiyo.camera.base.a r2 = (com.yy.hiyo.camera.base.a) r1.U(com.yy.hiyo.camera.base.a.class);
        if (r2 == null) goto L9;
        r2.iJ("FTImSelectImage", 6, r6, this.E);
        return;
    L9:
        return;
    }

    protected boolean wg() {
        return this.o;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void x2(@Nullable FansBadgeBean r1) {
        c0.a.s(this, r1);
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.bottombar.f xg() {
        return this.j;
    }

    public final boolean xh() {
        return getChannel().s3().c4();
    }

    public void xi(boolean r2) {
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).Nf(-1);
        com.yy.hiyo.channel.component.bottombar.f r3 = this.j;
        if (r3 == null) goto L6;
        r3.L9(false);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    public void y4(int r8, @NotNull String r9, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r9, "sourceMsg");
        Intrinsics.checkNotNullParameter(r10, "sendMsg");
        if (r8 != 1) goto L12;
        com.yy.hiyo.channel.base.hiido.c r1 = com.yy.hiyo.channel.base.hiido.c.a;
        String r4 = e();
        String r5 = cf();
        if (TextUtils.isEmpty(r9) == false) goto L7;
    L9:
        String r12 = "2";
    L10:
        r1.i(r11, r4, r5, r12);
        return;
    L7:
        if (Intrinsics.c(r9, r10) == false) goto L9;
        r12 = "1";
        goto L10
    }

    public final int yg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getMicAbsoluteXPosition();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.c0
    @NotNull
    public String z() {
        return cf();
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.param.c zg() {
        com.yy.hiyo.channel.component.bottombar.f r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getPluginParam();
    }

    protected void zh(boolean r1) {
    }

    protected void zi() {
        ((VoiceFilterPresenter) getPresenter(VoiceFilterPresenter.class)).mf();
    }
}
