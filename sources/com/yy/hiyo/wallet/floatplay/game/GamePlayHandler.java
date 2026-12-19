package com.yy.hiyo.wallet.floatplay.game;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GamePlayHandler extends com.yy.hiyo.wallet.floatplay.handler.a {

    @NotNull
    public static final a G = null;
    private float A;
    private float B;
    private float C;

    @Nullable
    private com.yy.hiyo.wallet.floatplay.game.gold.a D;

    @NotNull
    private final kotlin.j E;

    @NotNull
    private final kotlin.j F;
    private int j;
    private int k;
    private int l;

    @NotNull
    private final kotlin.j m;

    @Nullable
    private e0 n;
    private boolean o;
    private boolean p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private final kotlin.j r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @Nullable
    private View u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @Nullable
    private GameInfo y;
    private float z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements View.OnTouchListener {
        final /* synthetic */ GamePlayHandler a;
        final /* synthetic */ boolean b;

        b(GamePlayHandler r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r4, @Nullable MotionEvent r5) {
            if (r4 == null) goto L22;
            if (r5 == null) goto L22;
            if (r5.getAction() != 0) goto L11;
            GamePlayHandler.F(this.a, r5.getRawX());
            GamePlayHandler.G(this.a, r5.getRawY());
            return true;
        L11:
            if (r5.getAction() != 1) goto L13;
        L20:
            GamePlayHandler.E(this.a);
            return true;
        L13:
            if (r5.getAction() == 3) goto L20;
            if (r5.getAction() != 2) goto L19;
            GamePlayHandler.y(this.a, r5.getRawX(), r5.getRawY(), this.b);
            return true;
        L19:
            return false;
        L22:
            return false;
        }
    }

    static {
        G = new a(null);
    }

    public GamePlayHandler(@NotNull final ViewGroup r4, @NotNull final com.yy.hiyo.wallet.base.floatplay.a r5, @NotNull final com.yy.hiyo.wallet.floatplay.handler.g r6) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Intrinsics.checkNotNullParameter(r5, "startParam");
        Intrinsics.checkNotNullParameter(r6, "handlerCallback");
        super(r4, r5, r6);
        this.l = com.yy.appbase.f.h;
        this.m = kotlin.k.b(new GamePlayHandler$gamePlayer$2(this, r4, r6, r5));
        this.q = kotlin.k.b(new GamePlayHandler$rootView$2(r4));
        this.r = kotlin.k.b(new GamePlayHandler$gameContainer$2(r4));
        this.s = kotlin.k.b(new GamePlayHandler$topWebView$2(r4));
        this.t = kotlin.k.b(new GamePlayHandler$gameTopWebManager$2(r5));
        this.v = kotlin.k.b(new GamePlayHandler$gameDownloadView$2(r4));
        this.w = kotlin.k.b(new GamePlayHandler$closeBtn$2(r4));
        this.x = kotlin.k.b(new GamePlayHandler$gameName$2(r4));
        this.E = kotlin.k.b(new GamePlayHandler$gameGoldCallback$2(this, r4));
        this.F = kotlin.k.b(new GamePlayHandler$checkFinishTask$2(this, r6));
        LayoutInflater.from(r4.getContext()).inflate(R.layout.view_float_play_game, r4, true);
        j(r5, T());
        T().setOnClickListener(new com.yy.hiyo.wallet.floatplay.game.b());
        R().h(U());
        this.j = w0.j(r4.getContext());
        this.k = w0.g(r4.getContext());
        c0(r5.f());
        Y();
        L().setOnClickListener(new c(this, r6));
    }

    public static final /* synthetic */ ViewGroup A(GamePlayHandler r0) {
        return r0.M();
    }

    public static final /* synthetic */ GameInfo B(GamePlayHandler r0) {
        return r0.y;
    }

    public static final /* synthetic */ FloatGamePlayer C(GamePlayHandler r0) {
        return r0.Q();
    }

    public static final /* synthetic */ e0 D(GamePlayHandler r0) {
        return r0.S();
    }

    public static final /* synthetic */ void E(GamePlayHandler r0) {
        r0.Y();
    }

    public static final /* synthetic */ void F(GamePlayHandler r0, float r1) {
        r0.B = r1;
    }

    public static final /* synthetic */ void G(GamePlayHandler r0, float r1) {
        r0.C = r1;
    }

    private final void H(com.yy.hiyo.wallet.floatplay.handler.g r2) {
        this.p = false;
        u.Z(K());
        r2.b(this);
    }

    private final boolean I(float r4) {
        if ((T().getY() + r4) <= (this.k - com.yy.appbase.f.f)) goto L5;
    L7:
        return false;
    L5:
        if ((T().getY() + r4) < 0.0f) goto L7;
        return true;
    }

    private final void J(float r6, float r7, boolean r8) {
        float r0 = r6 - this.B;
        float r1 = r7 - this.C;
        int r2 = (this.j - this.l) - com.yy.appbase.f.a;
        if (com.yy.base.utils.e0.i() == false) goto L11;
        if (r8 == false) goto L11;
        float r3 = r2;
        if ((T().getX() + r0) <= r3) goto L9;
    L13:
        ViewGroup r9 = T();
    L14:
        r9.setX(r3);
    L19:
        this.B = r6;
        if (I(r1) == false) goto L22;
        ViewGroup r10 = T();
        r10.setY(r10.getY() + r1);
        this.C = r7;
    L22:
        g0();
        return;
    L9:
        if ((T().getX() + r0) < 0.0f) goto L17;
    L18:
        r9 = T();
        r3 = r9.getX() + r0;
    L17:
        T().setX(0.0f);
    L11:
        r3 = -r2;
        if ((T().getX() + r0) < r3) goto L13;
        if ((T().getX() + r0) <= 0.0f) goto L18;
        goto L17
    }

    private final Runnable K() {
        return (Runnable) this.F.getValue();
    }

    private final ImageView L() {
        return (ImageView) this.w.getValue();
    }

    private final ViewGroup M() {
        return (ViewGroup) this.r.getValue();
    }

    private final GameDownloadingView N() {
        return (GameDownloadingView) this.v.getValue();
    }

    private final GamePlayHandler$gameGoldCallback$2.a O() {
        return (GamePlayHandler$gameGoldCallback$2.a) this.E.getValue();
    }

    private final TextView P() {
        return (TextView) this.x.getValue();
    }

    private final FloatGamePlayer Q() {
        return (FloatGamePlayer) this.m.getValue();
    }

    private final com.yy.hiyo.wallet.floatplay.game.gametop.a R() {
        return (com.yy.hiyo.wallet.floatplay.game.gametop.a) this.t.getValue();
    }

    private final e0 S() {
        if (this.n != null) goto L5;
        this.n = new e0(h().getContext());
        h().addView(this.n, new ViewGroup.LayoutParams(-1, -1));
    L5:
        e0 r0 = this.n;
        Intrinsics.e(r0);
        return r0;
    }

    private final ViewGroup T() {
        return (ViewGroup) this.q.getValue();
    }

    private final YYFrameLayout U() {
        return (YYFrameLayout) this.s.getValue();
    }

    private final void V() {
        if (this.o == false) goto L5;
        return;
    L5:
        this.o = true;
        GameDownloadingView r1 = N();
        int r2 = com.yy.appbase.f.l;
        int r3 = com.yy.appbase.f.c;
        r1.setType(1);
        r1.setProgressBarWidth(r2);
        r1.setBorderRadius(2);
        r1.setDefaultProgressBarWidth(r2);
        r1.setPauseImgSize(r3);
        r1.setProgressShow(false);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r4.addRule(12);
        r4.addRule(14);
        r4.bottomMargin = 0;
        r1.setProgressBarLP(r4);
        r1.setBgSrc(null);
        r1.setNeedLight(false);
        r1.setMarkBackground(0);
        r1.setDownloadViewType(1);
        r1.setDownloadViewListener(new e(this));
        r1.setDownloadStateListener(new f(this));
    }

    private static final void W(GamePlayHandler r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b0(r2);
    }

    private static final void X(GamePlayHandler r4, GameDownloadInfo.DownloadState r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r1 = false;
        com.yy.base.logger.m.l("FloatPlayGame", "setDownloadStateListener " + r5, new Object[0]);
        if (r5 != GameDownloadInfo.DownloadState.download_finish) goto L8;
        GameInfo r6 = r4.y;
        if (r6 == null) goto L16;
    L6:
        r4.d0(r6);
        return;
    L16:
        return;
    L8:
        if (r5 != GameDownloadInfo.DownloadState.download_not) goto L18;
        r6 = r4.y;
        if (r6 == null) goto L19;
        IGameService r0 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r0 == null) goto L14;
        r1 = r0.ry(r6);
    L14:
        if (r1 == true) goto L6;
        return;
    L19:
        return;
    }

    private final void Y() {
        T().post(new d(this));
    }

    private static final void Z(GamePlayHandler r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        float r0 = r2.T().getY();
        r2.A = r0;
        r2.z = r0 + (w0.f() * 2);
    }

    private final void b0(boolean r2) {
        TextView r0 = P();
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    private final void c0(String r4) {
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r4, GameInfoSource.FLOAT_PLAY);
        this.y = r1;
        if (r1 != null) goto L6;
        com.yy.base.logger.m.d("FloatPlayGame", "startGame gameInfo is null, gid: %s", new Object[]{r4});
        return;
    L6:
        IGameService r5 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r2 = this.y;
        Intrinsics.e(r2);
        if (r5.ry(r2) == true) goto L10;
        V();
        N().setGameInfo(this.y);
        N().setVisibility(0);
        P().setVisibility(0);
        TextView r6 = P();
        GameInfo r3 = this.y;
        Intrinsics.e(r3);
        r6.setText(r3.getGname());
        IGameService r7 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r0 = this.y;
        Intrinsics.e(r0);
        r7.Wf(r0, GameDownloadInfo.DownloadType.no_pause);
    L13:
        this.D = new com.yy.hiyo.wallet.floatplay.game.gold.a(O());
        return;
    L10:
        if (this.o == false) goto L12;
        N().setGameInfo(this.y);
        N().setVisibility(8);
    L12:
        GameInfo r8 = this.y;
        Intrinsics.e(r8);
        d0(r8);
        goto L13
    }

    private final void d0(GameInfo r4) {
        if (this.p == false) goto L6;
        com.yy.base.logger.m.l("FloatPlayGame", "startLoadGamePlayer", new Object[0]);
        return;
    L6:
        this.p = true;
        Q().u(M(), r4, i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void f0(GamePlayHandler r3, Ref$ObjectRef r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$lp");
        View r0 = r3.u;
        if (r0 != null) goto L5;
    L15:
        r3.T().addView(r3.u, (ViewGroup.LayoutParams) r4.element);
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    private final void g0() {
        U().setY(T().getY() - U().getHeight());
        U().setX(T().getX());
    }

    public static /* synthetic */ void p(GamePlayHandler r0) {
        Z(r0);
    }

    public static /* synthetic */ void q(View r0) {
        v(r0);
    }

    public static /* synthetic */ void r(GamePlayHandler r0, com.yy.hiyo.wallet.floatplay.handler.g r1, View r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void s(GamePlayHandler r0, boolean r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void t(GamePlayHandler r0, Ref$ObjectRef r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void u(GamePlayHandler r0, GameDownloadInfo.DownloadState r1) {
        X(r0, r1);
    }

    private static final void v(View r0) {
    }

    private static final void w(GamePlayHandler r2, com.yy.hiyo.wallet.floatplay.handler.g r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$handlerCallback");
        com.yy.base.logger.m.l("FloatPlayGame", "click closeBtn: %s", new Object[]{r2.toString()});
        r2.a();
        r2.H(r3);
    }

    public static final /* synthetic */ void x(GamePlayHandler r0, com.yy.hiyo.wallet.floatplay.handler.g r1) {
        r0.H(r1);
    }

    public static final /* synthetic */ void y(GamePlayHandler r0, float r1, float r2, boolean r3) {
        r0.J(r1, r2, r3);
    }

    public static final /* synthetic */ ImageView z(GamePlayHandler r0) {
        return r0.L();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void a() {
        super.a();
        if (Q().p() == false) goto L5;
        Q().j();
        u.X(K(), 3000);
        return;
    L5:
        H(n());
    }

    public final void a0(@Nullable t r2) {
        Q().t(r2);
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void b() {
        super.b();
        Q().r();
        T().setY(this.z);
        g0();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void destroy() {
        super.destroy();
        this.p = false;
        h().removeView(T());
        h().removeView(this.n);
        R().e();
        Q().i();
        com.yy.hiyo.wallet.floatplay.game.gold.a r0 = this.D;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.D = null;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public boolean e() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    public final void e0(boolean r4, int r5, int r6, int r7, int r8, boolean r9) {
        if (r4 == false) goto L21;
        if (r7 <= 0) goto L21;
        if (r8 <= 0) goto L21;
        final Ref$ObjectRef r10 = new Ref$ObjectRef();
        View r0 = this.u;
        if (r0 != null) goto L15;
        this.l = this.j - r5;
        YYView r1 = new YYView(h().getContext());
        this.u = r1;
        if (com.yy.base.g.f == false) goto L10;
        Intrinsics.e(r1);
        r1.setBackgroundColor(com.yy.base.utils.i.e("#66ff0000"));
    L10:
        r10.element = new ConstraintLayout.LayoutParams(r7, r8);
        if (com.yy.base.utils.e0.i() == false) goto L13;
        long r2 = 500;
    L14:
        u.X(new g(this, r10), r2);
        View r3 = this.u;
        Intrinsics.e(r3);
        r3.setOnTouchListener(new b(this, r9));
    L16:
        T r11 = r10.element;
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r11)).width = r7;
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r11)).height = r8;
        ((ConstraintLayout.LayoutParams) r11).q = 0;
        ((ConstraintLayout.LayoutParams) r11).h = 0;
        ConstraintLayout.LayoutParams r12 = (ConstraintLayout.LayoutParams) r11;
        if (r9 == false) goto L19;
        r12.setMarginStart(r5);
    L20:
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r10.element)).topMargin = r6;
        View r13 = this.u;
        Intrinsics.e(r13);
        r13.setLayoutParams((ViewGroup.LayoutParams) r10.element);
        return;
    L19:
        ((ViewGroup.MarginLayoutParams) r12).leftMargin = r5;
        goto L20
    L13:
        r2 = 0;
        goto L14
    L15:
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r14 = r0.getLayoutParams();
        Intrinsics.f(r14, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r10.element = (ConstraintLayout.LayoutParams) r14;
    L21:
        View r15 = this.u;
        if (r15 != null) goto L24;
    L34:
        this.u = null;
        return;
    L24:
        if (r15.getParent() == null) goto L34;
        if ((r15.getParent() instanceof ViewGroup) == false) goto L34;
        ViewParent r16 = r15.getParent();     // Catch: Exception -> L29
        Intrinsics.f(r16, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L29
        ((ViewGroup) r16).removeView(r15);     // Catch: Exception -> L29
    L29:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L34;
        throw e;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void g() {
        super.g();
        Q().s();
        T().setY(this.A);
        g0();
    }
}
