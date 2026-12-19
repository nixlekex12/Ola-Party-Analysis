package com.yy.hiyo.channel.component.bottombar.virtual;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.action.VirtualGameActionPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$MicType;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager;
import com.yy.hiyo.channel.component.camp.ChangeVisionPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.game.base.GameSitDownCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class BaseVirtualBottomPresenter extends BottomPresenter {

    @NotNull
    public static final a Q = null;
    private boolean K;
    private boolean L;

    @Nullable
    private com.yy.appbase.util.n.a M;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c N;

    @Nullable
    private com.yy.weight.bubble.g O;

    @NotNull
    private final b P;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d0 {
        final /* synthetic */ BaseVirtualBottomPresenter a;

        b(BaseVirtualBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void A() {
            d0.a.m(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void B() {
            this.a.oj();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void C(int r1) {
            d0.a.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void c() {
            d0.a.v(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void d() {
            d0.a.o(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void e() {
            d0.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void f() {
            d0.a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void g() {
            this.a.Qg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void h() {
            d0.a.s(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void i() {
            this.a.Rg();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void j() {
            d0.a.w(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void k() {
            d0.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void l() {
            BaseVirtualBottomPresenter.bj(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void m() {
            d0.a.u(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void n() {
            d0.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void o() {
            d0.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void p() {
            this.a.lj();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void q() {
            d0.a.x(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void r() {
            this.a.Mg();
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "prop_panel_enter_click").p("room_id", this.a.e()).p("game_id", this.a.getChannel().R2().yf().getPluginId());
            if (this.a.getChannel().T2().W8() == false) goto L5;
            String r1 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("user_status", r1));
            return;
        L5:
            r1 = "2";
            goto L6
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void s() {
            this.a.mj();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void t() {
            this.a.nj();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void u() {
            d0.a.y(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void v() {
            d0.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void w() {
            d0.a.q(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void x(boolean r1) {
            d0.a.c(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void y(@NotNull ActivityAction r1) {
            d0.a.g(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void z() {
            BaseVirtualBottomPresenter.ej(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ BaseVirtualBottomPresenter a;

        c(BaseVirtualBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            if (d1.g("key_change_vision", true) == false) goto L5;
            BaseVirtualBottomPresenter.dj(this.a);
            return;
        L5:
            com.yy.hiyo.channel.guide.callback.c r3 = BaseVirtualBottomPresenter.aj(this.a);
            if (r3 == null) goto L8;
            r3.b();
        L8:
            BaseVirtualBottomPresenter.cj(this.a, null);
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.weight.bubble.g r0 = BaseVirtualBottomPresenter.Zi(this.a);
            if (r0 == null) goto L9;
            r0.dismiss();
            return;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.b();
        }
    }

    public static final class d extends com.yy.appbase.util.n.a {
        d(View r1) {
            super(r1);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r2, int r3) {
            ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(!r2);
        }
    }

    static {
        Q = new a(null);
    }

    public BaseVirtualBottomPresenter() {
        this.P = new b(this);
    }

    public static /* synthetic */ void Vi(BaseVirtualBottomPresenter r0, w1 r1) {
        xj(r0, r1);
    }

    public static /* synthetic */ void Wi(BaseVirtualBottomPresenter r0, View r1) {
        vj(r0, r1);
    }

    public static /* synthetic */ void Xi(BaseVirtualBottomPresenter r0) {
        uj(r0);
    }

    public static /* synthetic */ void Yi(BaseVirtualBottomPresenter r0) {
        qj(r0);
    }

    public static final /* synthetic */ com.yy.weight.bubble.g Zi(BaseVirtualBottomPresenter r0) {
        return r0.O;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c aj(BaseVirtualBottomPresenter r0) {
        return r0.N;
    }

    public static final /* synthetic */ void bj(BaseVirtualBottomPresenter r0) {
        r0.Og();
    }

    public static final /* synthetic */ void cj(BaseVirtualBottomPresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.N = r1;
    }

    public static final /* synthetic */ void dj(BaseVirtualBottomPresenter r0) {
        r0.tj();
    }

    public static final /* synthetic */ void ej(BaseVirtualBottomPresenter r0) {
        r0.zi();
    }

    private final void hj() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (xg() == null) goto L9;
        wj();
        return;
    }

    private static final void qj(BaseVirtualBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hj();
    }

    private final void tj() {
        com.yy.hiyo.channel.guide.callback.c r0 = this.N;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        View r3 = jj();
        if (r3 != null) goto L11;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == true) goto L19;
        return;
    L19:
        if (d1.g("key_change_vision", true) == false) goto L38;
        if (r1 == true) goto L39;
        View r2 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.layout_common_close_pop, null);
        YYTextView r5 = (YYTextView) r2.findViewById(R.id.tv_tips);
        RecycleImageView r6 = (RecycleImageView) r2.findViewById(R.id.iv_icon);
        BubbleLinearLayout r7 = (BubbleLinearLayout) r2.findViewById(R.id.bubbleContainer);
        r5.setText(x0.k(R.string.tips_change_vision));
        r7.setFillColor(x0.b(R.color.color_E6FFFFFF));
        r5.setTextColor(x0.b(R.color.black));
        r7.setCornerRadius(w0.d(5.0f));
        com.yy.weight.bubble.g r8 = new com.yy.weight.bubble.g(r2, r7);
        this.O = r8;
        r8.setFocusable(false);
        com.yy.weight.bubble.g r9 = this.O;
        if (r9 == null) goto L24;
        r9.m(true);
    L24:
        com.yy.weight.bubble.g r10 = this.O;
        if (r10 == null) goto L27;
        r10.k(5000);
    L27:
        com.yy.weight.bubble.g r11 = this.O;
        if (r11 == null) goto L30;
        r11.setOnDismissListener(new com.yy.hiyo.channel.component.bottombar.virtual.a(this));
    L30:
        r6.setOnClickListener(new com.yy.hiyo.channel.component.bottombar.virtual.b(this));
        if (jj() == null) goto L40;
        d1.u("key_change_vision", false);
        com.yy.weight.bubble.g r12 = this.O;
        if (r12 == null) goto L35;
        r12.r(jj(), BubbleStyle.ArrowDirection.Down, w0.d(2));
    L35:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "angle_view_expose").p("room_id", e()).p("game_id", cf()));
        return;
    L40:
        return;
    L39:
        return;
    L38:
        return;
    L11:
        if (r3.getVisibility() != 0) goto L13;
        boolean r13 = true;
    L14:
        if (r13 != true) goto L16;
        r4 = true;
        goto L17
    L13:
        r13 = false;
        goto L14
    L5:
        if (r0.a() != true) goto L7;
        r1 = true;
        goto L8
    }

    private static final void uj(BaseVirtualBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.guide.callback.c r0 = r1.N;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        r1.N = null;
    }

    private static final void vj(BaseVirtualBottomPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "angle_view_click").p("room_id", r2.e()).p("game_id", r2.cf()));
        com.yy.weight.bubble.g r4 = r2.O;
        if (r4 == null) goto L6;
        r4.dismiss();
        return;
    }

    private final void wj() {
        if (this.K == false) goto L5;
        return;
    L5:
        if (this.L == false) goto L29;
        this.K = true;
        com.yy.hiyo.channel.component.bottombar.f r1 = xg();
        Boolean r3 = null;
        if ((r1 instanceof n) == false) goto L10;
        n r2 = (n) r1;
    L11:
        if (r2 == null) goto L13;
        r2.setOnPropContainerVisibleListener(BaseVirtualBottomPresenter$singleBindPropGuideData$1.INSTANCE);
    L13:
        com.yy.hiyo.channel.component.bottombar.f r4 = xg();
        if (r4 == null) goto L18;
        View r5 = r4.getGiftBox();
        if (r5 == null) goto L18;
        d r6 = new d(r5);
        this.M = r6;
        com.yy.appbase.util.n.d(r5, r6);
    L18:
        com.yy.hiyo.channel.component.bottombar.f r7 = xg();
        if (r7 == null) goto L24;
        View r8 = r7.getGiftBox();
        if (r8 == null) goto L24;
        r3 = Boolean.valueOf(r8.isAttachedToWindow());
    L24:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L28;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(true);
        return;
    L28:
        return;
    L10:
        r2 = null;
        goto L11
    }

    private static final void xj(BaseVirtualBottomPresenter r3, w1 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        GameSitDownCallback r0 = new GameSitDownCallback();
        if (r4 == null) goto L8;
        long r1 = r4.a();
    L9:
        r0.setCode(r1);
        if (r4 == null) goto L12;
        int r5 = r4.b();
    L13:
        r0.setIndex(r5);
        r0.setCid(r3.e());
        ((IGamePlayPresenter) r3.getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.SitDown3DNotify, r0);
        return;
    L12:
        r5 = -1;
        goto L13
    L8:
        r1 = 1;
        goto L9
    }

    private final void yj() {
        int r1 = 0;
        if (getChannel().R2().yf().isCamp() == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        View r2 = jj();
        if (r2 == null) goto L15;
        if (r0 == true) goto L14;
        r1 = 8;
    L14:
        r2.setVisibility(r1);
    L15:
        tj();
        return;
    L5:
        if (Bg().W8() == true) goto L7;
        r0 = true;
        goto L8
    }

    private final void zj() {
        if (Bg().W8() == false) goto L9;
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L16;
        BottomMvp$MicType r1 = BottomMvp$MicType.DOWN;
    L7:
        r0.I2(r1);
        return;
    L16:
        return;
    L9:
        if (Bg().ea() == false) goto L13;
        r0 = xg();
        if (r0 == null) goto L18;
        r1 = BottomMvp$MicType.FULL;
        goto L7
    L18:
        return;
    L13:
        r0 = xg();
        if (r0 == null) goto L19;
        r1 = BottomMvp$MicType.UP;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @Nullable
    protected LiveData<List<String>> Ag() {
        return QuickAnswerManager.INSTANCE.getQuickAnswer(getContext(), getChannel().R2().yf().getPluginId());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Ai() {
        ((SeatPresenter) getPresenter(SeatPresenter.class)).a9(-1, new com.yy.hiyo.channel.component.bottombar.virtual.d(this));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean F8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L13;
        com.yy.hiyo.channel.component.bottombar.f r4 = xg();
        if (r4 == null) goto L9;
        View r5 = r4.getGiftBox();
        if (r5 == null) goto L9;
        Boolean r6 = Boolean.valueOf(r5.isAttachedToWindow());
    L11:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L13;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(true);
    L9:
        r6 = null;
    L13:
        if (r3 == true) goto L16;
        this.N = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new c(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean I6() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Oa() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Sd() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ui() {
        super.Ui();
        zj();
        yj();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean ac() {
        return false;
    }

    public final boolean fj() {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if ((r0 instanceof n) == false) goto L5;
        n r1 = (n) r0;
    L6:
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.a4();
    L5:
        r1 = null;
        goto L6
    }

    public void gj() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("source", 1);
        getChannel().M2().I1(r0);
    }

    public void ij(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ci(new n(r1));
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        com.yy.hiyo.channel.component.bottombar.f r2 = xg();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.component.bottombar.virtual.VirtualBottomView");
        r4.c((n) r2);
    }

    @Nullable
    public final View jj() {
        if (xg() != null) goto L6;
        return null;
    L6:
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        Intrinsics.e(r0);
        return ((n) r0).findViewById(R.id.changeVisionIv);
    }

    @Nullable
    public final View kj() {
        if (xg() != null) goto L6;
        return null;
    L6:
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        Intrinsics.e(r0);
        return ((n) r0).findViewById(R.id.iv_virtual_person);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(false);
    }

    public final void lj() {
        com.yy.base.logger.m.l("VirtualBottomPresenter", "handleClickAction", new Object[0]);
        ((VirtualGameActionPresenter) getPresenter(VirtualGameActionPresenter.class)).sf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h4();
    }

    public final void mj() {
        com.yy.base.logger.m.l("VirtualBottomPresenter", "handleClickCameraShare", new Object[0]);
        Lf();
        com.yy.hiyo.channel.cbase.module.party3d.a.a.o(e(), cf());
        ((IGamePlayPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IGamePlayPresenter.class)).openPhotoMode();
    }

    public void nj() {
        View r0 = jj();
        if (r0 != null) goto L5;
        return;
    L5:
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L9;
        ((ChangeVisionPresenter) getPresenter(ChangeVisionPresenter.class)).uf(r0);
        return;
    }

    public void oj() {
        com.yy.base.logger.m.l("VirtualBottomPresenter", "handleClickVirtual", new Object[0]);
        Lf();
        gj();
        com.yy.hiyo.channel.cbase.module.party3d.a.a.t(e(), cf());
        ((IGamePlayPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IGamePlayPresenter.class)).openVirtual();
        d1.u("key_3d_pretend_shop_guide_s", true);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        if (this.M == null) goto L17;
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L7;
        View r1 = r0.getGiftBox();
    L8:
        if (r1 != null) goto L13;
        Object r2 = xg();
        if ((r2 instanceof View) == false) goto L12;
        r1 = (View) r2;
        goto L13
    L12:
        r1 = null;
    L13:
        if (r1 == null) goto L17;
        com.yy.appbase.util.n.a r3 = this.M;
        if (r3 == null) goto L17;
        com.yy.appbase.util.n.c(r1, r3);
        goto L17
    L7:
        r1 = null;
    L17:
        com.yy.hiyo.channel.component.bottombar.f r4 = xg();
        if ((r4 instanceof n) == false) goto L20;
        n r5 = (n) r4;
    L21:
        if (r5 == null) goto L23;
        r5.setOnPropContainerVisibleListener(null);
    L23:
        super.onDestroy();
        return;
    L20:
        r5 = null;
        goto L21
    }

    public final void pj() {
        this.L = true;
        u.X(new com.yy.hiyo.channel.component.bottombar.virtual.c(this), 2000);
    }

    public final void rj(boolean r3) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if ((r0 instanceof n) == false) goto L5;
        n r1 = (n) r0;
    L6:
        if (r1 == null) goto L9;
        r1.setActionVisible(r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void sj(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L6;
        r0.setCameraShare(r2 ? 1 : 0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ij((YYPlaceHolderView) r2);
        com.yy.hiyo.channel.component.bottombar.f r3 = xg();
        Intrinsics.e(r3);
        r3.setOnViewClickListener(this.P);
        Li();
        initView();
        zj();
        wj();
        yj();
    }
}
