package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.p8;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.game.databinding.y;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.v;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.pkgame.EPkGameIMPkFromType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.result.ReportPKInvitationReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e extends BaseVH<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final y d;

    @Nullable
    private Function1<? super String, Unit> f;

    @Nullable
    private Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> g;

    @Nullable
    private Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> h;

    @Nullable
    private Function0<Unit> i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.rec.e$a$a, reason: collision with other inner class name */
        public static final class C0909a extends BaseItemBinder<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, e> {
            final /* synthetic */ Function1<String, Unit> b;
            final /* synthetic */ Function2<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, Integer, Unit> c;
            final /* synthetic */ Function2<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, Integer, Unit> d;
            final /* synthetic */ Function0<Unit> f;

            /* JADX WARN: Multi-variable type inference failed */
            C0909a(Function1<? super String, Unit> r1, Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r2, Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r3, Function0<Unit> r4) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.f = r4;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected e q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                y r6 = y.c(r4, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflate(inflater, parent, false)");
                e r7 = new e(r6);
                Function1<String, Unit> r8 = this.b;
                Function2<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, Integer, Unit> r0 = this.c;
                Function2<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, Integer, Unit> r1 = this.d;
                Function0<Unit> r2 = this.f;
                r7.I(r8);
                r7.K(r0);
                r7.M(r1);
                r7.L(r2);
                return r7;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, e> a(@NotNull Function1<? super String, Unit> r2, @NotNull Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r3, @NotNull Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r4, @NotNull Function0<Unit> r5) {
            Intrinsics.checkNotNullParameter(r2, "pkListener");
            Intrinsics.checkNotNullParameter(r3, "itemClickListener");
            Intrinsics.checkNotNullParameter(r4, "showListener");
            Intrinsics.checkNotNullParameter(r5, "touchListener");
            return new C0909a(r2, r3, r4, r5);
        }
    }

    @SourceDebugExtension
    public static final class b implements j {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ e c;

        b(GameInfo r1, UserInfoKS r2, e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        private final void i() {
            ReportPKInvitationReq r0 = new ReportPKInvitationReq.Builder().invitee_uid(Long.valueOf(this.c.getData().d())).build();
            p0.a r1 = p0.a;
            Object r2 = net.ihago.game.srv.result.a.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
            Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
            ((net.ihago.game.srv.result.a) ((l) r2)).c(r0).a();
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_active_invite_show").p("act_uid", String.valueOf(this.c.getData().d())).p("invite_type", "1").p(RemoteMessageConst.FROM, "2").p("gid", this.a.getGid()));
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void a(@Nullable IMGamePkCancelNotifyBean r3) {
            m.l("RecUserVH", "onPKGameCancelNotify", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(@NotNull IMPKAcceptResBean r3) {
            Intrinsics.checkNotNullParameter(r3, "imGameResBean");
            m.l("RecUserVH", "onPkAcceptRes", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void c(@NotNull IMGamePkAcceptNotifyBean r3) {
            Intrinsics.checkNotNullParameter(r3, "imGameResBean");
            m.l("RecUserVH", "onPKGameAccptNotify", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void d(@Nullable IMGamePkNotifyBean r3) {
            m.l("RecUserVH", "onPKGameNotify", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void f() {
            m.l("RecUserVH", "onPkCancelRes", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void g(@Nullable BaseGameReqBean r3) {
            m.l("RecUserVH", "onPkFail", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void h(@NotNull IMGameResBean r22) {
            Intrinsics.checkNotNullParameter(r22, "imGameResBean");
            m.l("RecUserVH", "onPkGameImPkRes", new Object[0]);
            if (r22.getCode() != 1011) goto L5;
            return;
        L5:
            if (r22.getCode() == 1010) goto L14;
            GameMessageModel r4 = new GameMessageModel();
            r4.setPkId(r22.getPkId());
            r4.setType(0);
            r4.setToUserId(r22.getTargetUid());
            r4.setGameId(r22.getGameId());
            r4.setGameName(this.a.getGname());
            r4.setGameVersion(p1.V(this.a.getModulerVer()));
            r4.setInviteType(1);
            r4.setGoldGame(r22.isGoldGame());
            r4.setCoinGradeType(r22.getCoinGradeType());
            r4.setFrom(2);
            r4.setFromUserName(this.b.nick);
            r4.setFromUserAvatar(this.b.avatar);
            r4.setFromUserSex(this.b.sex);
            n r8 = n.a;
            com.yy.hiyo.im.base.m r5 = r8.A(r4);
            e r7 = this.c;
            String r9 = r22.getPkId();
            Intrinsics.checkNotNullExpressionValue(r9, "imGameResBean.pkId");
            ImMessageDBBean r10 = e.C(r7, r9);
            UserInfoKS r11 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.c.getData().d());
            Intrinsics.checkNotNullExpressionValue(r11, "serviceOf<IUserInfoServi…>().getUserInfo(data.uid)");
            Pair r12 = n.K(r8, x0.k(R.string.game_pk_recommend_invite_msg), this.c.getData().d(), r11.avatar, r11.nick, null, false, 48, null);
            if (r5 == null) goto L15;
            c0 r13 = ServiceManagerProxy.d();
            Intrinsics.e(r13);
            ((r) r13.U(r.class)).wx().c((com.yy.hiyo.im.base.m) r12.first, (ImMessageDBBean) r12.second, null);
            c0 r14 = ServiceManagerProxy.d();
            Intrinsics.e(r14);
            ((r) r14.U(r.class)).wx().c(r5, r10, null);
            m.l("RecUserVH", "sendPkMsg", new Object[0]);
            this.c.getData().i(true);
            e r1 = this.c;
            com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a r2 = r1.getData();
            Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
            r1.J(r2);
            Function1<String, Unit> r3 = this.c.F();
            if (r3 == null) goto L11;
            String r6 = r22.getPkId();
            Intrinsics.checkNotNullExpressionValue(r6, "imGameResBean.pkId");
            r3.invoke(r6);
        L11:
            i();
            return;
        L15:
            return;
        }
    }

    static {
        j = new a(null);
    }

    public e(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b.setOnClickListener(new com.yy.game.gamemodule.pkgame.gameresult.ui.rec.b(this));
        r4.b().setOnClickListener(new c(this));
        r4.b().setOnTouchListener(new d(this));
    }

    private static final void A(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.H();
        Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r4 = r2.g;
        if (r4 == null) goto L6;
        com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.invoke(r0, Integer.valueOf(r2.getAdapterPosition()));
        return;
    }

    private static final boolean B(e r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.getAction());
    L6:
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.intValue() != 0) goto L15;
        Function0<Unit> r4 = r0.i;
        if (r4 == null) goto L16;
        r4.invoke();
        return false;
    L16:
        return false;
    L15:
        return false;
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ ImMessageDBBean C(e r0, String r1) {
        return r0.E(r1);
    }

    private final boolean D() {
        if (s1.r(d1.n("key_last_pk_recommend_click", 0), System.currentTimeMillis()) == true) goto L5;
        d1.w("key_pk_recommend_click_times", 0);
    L5:
        int r1 = d1.l("key_pk_recommend_click_times", 0);
        if (r1 < p8.b.c()) goto L9;
        m.l("RecUserVH", "今日点击pk已超次数：" + r1 + 27425, new Object[0]);
        return false;
    L9:
        d1.x("key_last_pk_recommend_click", System.currentTimeMillis());
        d1.w("key_pk_recommend_click_times", r1 + 1);
        return true;
    }

    private final ImMessageDBBean E(String r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setFromType(3);
        r0.setMsgType(55);
        r0.setStatus(0);
        ImGameCardInfo r1 = new ImGameCardInfo();
        r1.mGameInfo = getData().b();
        r1.mPkId = r6;
        r1.mStartTime = System.currentTimeMillis();
        r1.mGameState = 1;
        r1.isInviteByMe = true;
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setToUserId(getData().d());
        r0.setSendByMe(true);
        r0.setExtra(com.yy.base.utils.json.a.o(r1));
        r0.setSendTime(System.currentTimeMillis());
        r0.setClientSendTime(System.currentTimeMillis());
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), getData().d()));
        return r0;
    }

    private final void G() {
        long r0 = getData().d();
        GameInfo r2 = getData().b();
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(IGameService.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getServiceManager()!!.ge…IGameService::class.java)");
        if (((IGameService) r4).ry(r2) == true) goto L6;
        m.l("RecUserVH", "游戏没下载", new Object[0]);
        return;
    L6:
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        IMGameReqBean r1 = IMGameReqBean.newBuilder().gameId(r2.getGid()).myNick(r5.nick).myPicUrl(r5.avatar).mySex(r5.sex).targetUid(r0).gameVerion(r2.getModulerVer()).isGoldGame(r2.isGoldGame()).fromType(EPkGameIMPkFromType.EPkGameIMPkFromTypeIm.getValue()).build();
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        ((com.yy.hiyo.game.service.j) r6.U(com.yy.hiyo.game.service.j.class)).yn().rj(r1, new b(r2, r5, this));
    }

    private final void H() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(getData().d());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…>().getUserInfo(data.uid)");
        m.l("RecUserVH", "gotoIM otherUserId: " + r2.uid + ", otherShadowUid: " + r2.shadowUid, new Object[0]);
        long r5 = r2.shadowUid;
        if (r5 == 0) goto L5;
        Bundle r8 = new Bundle();
        r8.putLong("shadow_uid", r5);
        r8.putLong("ai_uid", r2.uid);
        Message r3 = new Message();
        r3.what = com.yy.appbase.growth.l.d0;
        r3.setData(r8);
        com.yy.framework.core.v.r().v(r3);
        r1.putLong("target_uid", r5);
        boolean r4 = true;
    L6:
        if (r4 == true) goto L8;
        r1.putString("im_game_id", getData().b().getGid());
        r1.putBoolean("is_pk_game_mode", true);
    L8:
        r1.putBoolean("im_room_invation", false);
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_source", 7);
        r1.putInt("im_page_scene", 1);
        r0.setData(r1);
        com.yy.framework.core.v.r().n(r0);
        return;
    L5:
        r1.putLong("target_uid", r2.uid);
        r4 = false;
        goto L6
    }

    public static /* synthetic */ boolean w(e r0, View r1, MotionEvent r2) {
        return B(r0, r1, r2);
    }

    public static /* synthetic */ void x(e r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void y(e r0, View r1) {
        z(r0, r1);
    }

    private static final void z(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.D() == false) goto L5;
        r2.G();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "pk_challenge_window_pk_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r2.getData().d())).p("gid", r2.getData().b().gid));
        return;
    L5:
        ToastUtils.l(g.b, R.string.game_pk_recommend_invite_limit_times);
    }

    @Nullable
    public final Function1<String, Unit> F() {
        return this.f;
    }

    public final void I(@Nullable Function1<? super String, Unit> r1) {
        this.f = r1;
    }

    public void J(@NotNull com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        com.yy.base.imageloader.g.C(this.d.d, r7.a(), 50, 50);
        this.d.f.setText(r7.c());
        this.d.g.setText(x0.l(R.string.game_pk_recommend_win_count, new Object[]{Integer.valueOf(r7.e())}));
        YYTextView r0 = this.d.h;
        StringBuilder r3 = new StringBuilder();
        r3.append(r7.f());
        r3.append('%');
        r0.setText(x0.l(R.string.game_pk_recommend_win_rate, new Object[]{r3.toString()}));
        this.d.b.setEnabled(true ^ r7.g());
        YYTextView r1 = this.d.b;
        if (r7.g() == false) goto L5;
        String r8 = x0.k(R.string.game_pk_recommend_invited);
    L6:
        r1.setText(r8);
        return;
    L5:
        r8 = "PK";
        goto L6
    }

    public final void K(@Nullable Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r1) {
        this.g = r1;
    }

    public final void L(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }

    public final void M(@Nullable Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r1) {
        this.h = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (getData() == null) goto L8;
        Function2<? super com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a, ? super Integer, Unit> r0 = this.h;
        if (r0 == null) goto L9;
        com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        r0.invoke(r1, Integer.valueOf(getAdapterPosition()));
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        J((com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a) r1);
    }
}
