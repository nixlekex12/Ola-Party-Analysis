package com.yy.hiyo.wallet.floatplay.game_window;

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
import com.yy.base.logger.m;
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
import com.yy.hiyo.wallet.floatplay.game.FloatGamePlayer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GameWindowPlayHandler extends com.yy.hiyo.wallet.floatplay.handler.b {

    @NotNull
    public static final b E = null;

    @Nullable
    private com.yy.hiyo.wallet.floatplay.game.gold.a A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final kotlin.j C;

    @Nullable
    private GamePlayWindow D;

    @NotNull
    private final com.yy.hiyo.wallet.floatplay.handler.g f;
    private int g;
    private int h;
    private int i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private e0 k;
    private boolean l;
    private boolean m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @Nullable
    private View r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @Nullable
    private GameInfo v;
    private float w;
    private float x;
    private float y;
    private float z;

    public static final class a implements j {
        final /* synthetic */ GameWindowPlayHandler a;

        a(GameWindowPlayHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.floatplay.game_window.j
        public void onHidden() {
            GameWindowPlayHandler.A(this.a, false);
        }

        @Override // com.yy.hiyo.wallet.floatplay.game_window.j
        public void onShown() {
            GameWindowPlayHandler.B(this.a, false);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements View.OnTouchListener {
        final /* synthetic */ GameWindowPlayHandler a;
        final /* synthetic */ boolean b;

        c(GameWindowPlayHandler r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r4, @Nullable MotionEvent r5) {
            if (r4 == null) goto L22;
            if (r5 == null) goto L22;
            if (r5.getAction() != 0) goto L11;
            GameWindowPlayHandler.D(this.a, r5.getRawX());
            GameWindowPlayHandler.E(this.a, r5.getRawY());
            return true;
        L11:
            if (r5.getAction() != 1) goto L13;
        L20:
            GameWindowPlayHandler.C(this.a);
            return true;
        L13:
            if (r5.getAction() == 3) goto L20;
            if (r5.getAction() != 2) goto L19;
            GameWindowPlayHandler.t(this.a, r5.getRawX(), r5.getRawY(), this.b);
            return true;
        L19:
            return false;
        L22:
            return false;
        }
    }

    static {
        E = new b(null);
    }

    public GameWindowPlayHandler(@NotNull final ViewGroup r3, @NotNull final com.yy.hiyo.wallet.base.floatplay.a r4, @NotNull com.yy.hiyo.wallet.floatplay.handler.g r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r4, "startParam");
        Intrinsics.checkNotNullParameter(r5, "handlerCallback");
        super(r3, r4);
        this.f = r5;
        this.i = com.yy.appbase.f.h;
        this.j = k.b(new GameWindowPlayHandler$gamePlayer$2(this, r3, r4));
        this.n = k.b(new GameWindowPlayHandler$rootView$2(r3));
        this.o = k.b(new GameWindowPlayHandler$gameContainer$2(r3));
        this.p = k.b(new GameWindowPlayHandler$topWebView$2(r3));
        this.q = k.b(new GameWindowPlayHandler$gameTopWebManager$2(r4));
        this.s = k.b(new GameWindowPlayHandler$gameDownloadView$2(r3));
        this.t = k.b(new GameWindowPlayHandler$closeBtn$2(r3));
        this.u = k.b(new GameWindowPlayHandler$gameName$2(r3));
        this.B = k.b(new GameWindowPlayHandler$gameGoldCallback$2(this, r3));
        this.C = k.b(new GameWindowPlayHandler$checkFinishTask$2(this));
        this.D = R(r3);
        LayoutInflater.from(r3.getContext()).inflate(R.layout.view_float_play_game, r3, true);
        j(r4, S());
        S().setOnClickListener(new com.yy.hiyo.wallet.floatplay.game_window.a());
        P().h(T());
        this.g = w0.j(r3.getContext());
        this.h = w0.g(r3.getContext());
        e0(r4.f());
        b0();
        J().setOnClickListener(new com.yy.hiyo.wallet.floatplay.game_window.b(this));
        GamePlayWindow r6 = this.D;
        if (r6 == null) goto L6;
        r6.setWindowListener(new a(this));
        return;
    }

    public static final /* synthetic */ void A(GameWindowPlayHandler r0, boolean r1) {
        r0.X(r1);
    }

    public static final /* synthetic */ void B(GameWindowPlayHandler r0, boolean r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void C(GameWindowPlayHandler r0) {
        r0.b0();
    }

    public static final /* synthetic */ void D(GameWindowPlayHandler r0, float r1) {
        r0.y = r1;
    }

    public static final /* synthetic */ void E(GameWindowPlayHandler r0, float r1) {
        r0.z = r1;
    }

    private final void F(com.yy.hiyo.wallet.floatplay.handler.g r2) {
        this.m = false;
        u.Z(I());
        r2.b(this);
    }

    private final boolean G(float r4) {
        if ((S().getY() + r4) <= (this.h - com.yy.appbase.f.f)) goto L5;
    L7:
        return false;
    L5:
        if ((S().getY() + r4) < 0.0f) goto L7;
        return true;
    }

    private final void H(float r6, float r7, boolean r8) {
        float r0 = r6 - this.y;
        float r1 = r7 - this.z;
        int r2 = (this.g - this.i) - com.yy.appbase.f.a;
        if (com.yy.base.utils.e0.i() == false) goto L11;
        if (r8 == false) goto L11;
        float r3 = r2;
        if ((S().getX() + r0) <= r3) goto L9;
    L13:
        ViewGroup r9 = S();
    L14:
        r9.setX(r3);
    L19:
        this.y = r6;
        if (G(r1) == false) goto L22;
        ViewGroup r10 = S();
        r10.setY(r10.getY() + r1);
        this.z = r7;
    L22:
        i0();
        return;
    L9:
        if ((S().getX() + r0) < 0.0f) goto L17;
    L18:
        r9 = S();
        r3 = r9.getX() + r0;
    L17:
        S().setX(0.0f);
    L11:
        r3 = -r2;
        if ((S().getX() + r0) < r3) goto L13;
        if ((S().getX() + r0) <= 0.0f) goto L18;
        goto L17
    }

    private final Runnable I() {
        return (Runnable) this.C.getValue();
    }

    private final ImageView J() {
        return (ImageView) this.t.getValue();
    }

    private final ViewGroup K() {
        return (ViewGroup) this.o.getValue();
    }

    private final GameDownloadingView L() {
        return (GameDownloadingView) this.s.getValue();
    }

    private final GameWindowPlayHandler$gameGoldCallback$2.a M() {
        return (GameWindowPlayHandler$gameGoldCallback$2.a) this.B.getValue();
    }

    private final TextView N() {
        return (TextView) this.u.getValue();
    }

    private final FloatGamePlayer O() {
        return (FloatGamePlayer) this.j.getValue();
    }

    private final com.yy.hiyo.wallet.floatplay.game.gametop.a P() {
        return (com.yy.hiyo.wallet.floatplay.game.gametop.a) this.q.getValue();
    }

    private final e0 Q() {
        if (this.k != null) goto L5;
        this.k = new e0(h().getContext());
        h().addView(this.k, new ViewGroup.LayoutParams(-1, -1));
    L5:
        e0 r0 = this.k;
        Intrinsics.e(r0);
        return r0;
    }

    private final GamePlayWindow R(ViewParent r2) {
        GamePlayWindow r0 = this.D;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ViewParent r3 = r2.getParent();
        if ((r3 instanceof GamePlayWindow) == false) goto L9;
        GamePlayWindow r4 = (GamePlayWindow) r3;
        this.D = r4;
        return r4;
    L9:
        Intrinsics.checkNotNullExpressionValue(r3, "parent");
        return R(r3);
    }

    private final ViewGroup S() {
        return (ViewGroup) this.n.getValue();
    }

    private final YYFrameLayout T() {
        return (YYFrameLayout) this.p.getValue();
    }

    private final void U() {
        if (this.l == false) goto L5;
        return;
    L5:
        this.l = true;
        GameDownloadingView r1 = L();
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

    private static final void V(GameWindowPlayHandler r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d0(r2);
    }

    private static final void W(GameWindowPlayHandler r4, GameDownloadInfo.DownloadState r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r1 = false;
        m.l("FloatPlayGameWindow", "setDownloadStateListener " + r5, new Object[0]);
        if (r5 != GameDownloadInfo.DownloadState.download_finish) goto L8;
        GameInfo r6 = r4.v;
        if (r6 == null) goto L16;
    L6:
        r4.f0(r6);
        return;
    L16:
        return;
    L8:
        if (r5 != GameDownloadInfo.DownloadState.download_not) goto L18;
        r6 = r4.v;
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

    private final void X(boolean r3) {
        super.b();
        S().setY(this.w);
        i0();
        if (r3 == false) goto L7;
        GamePlayWindow r4 = this.D;
        if (r4 == null) goto L7;
        r4.setMini(true);
    L7:
        O().r();
    }

    static /* synthetic */ void Y(GameWindowPlayHandler r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.X(r1);
    }

    private final void Z(boolean r2) {
        super.g();
        if (r2 == false) goto L7;
        GamePlayWindow r3 = this.D;
        if (r3 == null) goto L7;
        r3.setMini(false);
    L7:
        S().setY(this.x);
        i0();
        O().s();
    }

    static /* synthetic */ void a0(GameWindowPlayHandler r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.Z(r1);
    }

    private final void b0() {
        S().post(new com.yy.hiyo.wallet.floatplay.game_window.c(this));
    }

    private static final void c0(GameWindowPlayHandler r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        float r0 = r2.S().getY();
        r2.x = r0;
        r2.w = (r0 + (w0.f() * 2)) + r2.T().getHeight();
    }

    private final void d0(boolean r2) {
        TextView r0 = N();
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    private final void e0(String r4) {
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r4, GameInfoSource.FLOAT_PLAY);
        this.v = r1;
        if (r1 != null) goto L6;
        m.d("FloatPlayGameWindow", "startGame gameInfo is null, gid: %s", new Object[]{r4});
        return;
    L6:
        IGameService r5 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r2 = this.v;
        Intrinsics.e(r2);
        if (r5.ry(r2) == true) goto L10;
        U();
        L().setGameInfo(this.v);
        L().setVisibility(0);
        N().setVisibility(0);
        TextView r6 = N();
        GameInfo r3 = this.v;
        Intrinsics.e(r3);
        r6.setText(r3.getGname());
        IGameService r7 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r0 = this.v;
        Intrinsics.e(r0);
        r7.Wf(r0, GameDownloadInfo.DownloadType.no_pause);
    L13:
        this.A = new com.yy.hiyo.wallet.floatplay.game.gold.a(M());
        return;
    L10:
        if (this.l == false) goto L12;
        L().setGameInfo(this.v);
        L().setVisibility(8);
    L12:
        GameInfo r8 = this.v;
        Intrinsics.e(r8);
        f0(r8);
        goto L13
    }

    private final void f0(GameInfo r4) {
        if (this.m == false) goto L6;
        m.l("FloatPlayGameWindow", "startLoadGamePlayer", new Object[0]);
        return;
    L6:
        this.m = true;
        O().u(K(), r4, i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void h0(GameWindowPlayHandler r3, Ref$ObjectRef r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$lp");
        View r0 = r3.r;
        if (r0 != null) goto L5;
    L15:
        r3.S().addView(r3.r, (ViewGroup.LayoutParams) r4.element);
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    private final void i0() {
        T().setY(S().getY() - T().getHeight());
        T().setX(S().getX());
    }

    public static /* synthetic */ void k(GameWindowPlayHandler r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void l(GameWindowPlayHandler r0, Ref$ObjectRef r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void m(GameWindowPlayHandler r0, boolean r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void n(GameWindowPlayHandler r0) {
        c0(r0);
    }

    public static /* synthetic */ void o(GameWindowPlayHandler r0, GameDownloadInfo.DownloadState r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void p(View r0) {
        q(r0);
    }

    private static final void q(View r0) {
    }

    private static final void r(GameWindowPlayHandler r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        m.l("FloatPlayGameWindow", "click closeBtn: %s", new Object[]{r2.toString()});
        r2.a();
        r2.F(r2.f);
    }

    public static final /* synthetic */ void s(GameWindowPlayHandler r0, com.yy.hiyo.wallet.floatplay.handler.g r1) {
        r0.F(r1);
    }

    public static final /* synthetic */ void t(GameWindowPlayHandler r0, float r1, float r2, boolean r3) {
        r0.H(r1, r2, r3);
    }

    public static final /* synthetic */ ImageView u(GameWindowPlayHandler r0) {
        return r0.J();
    }

    public static final /* synthetic */ ViewGroup v(GameWindowPlayHandler r0) {
        return r0.K();
    }

    public static final /* synthetic */ GameInfo w(GameWindowPlayHandler r0) {
        return r0.v;
    }

    public static final /* synthetic */ FloatGamePlayer x(GameWindowPlayHandler r0) {
        return r0.O();
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.floatplay.handler.g y(GameWindowPlayHandler r0) {
        return r0.f;
    }

    public static final /* synthetic */ e0 z(GameWindowPlayHandler r0) {
        return r0.Q();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void a() {
        super.a();
        if (O().p() == false) goto L5;
        O().j();
        u.X(I(), 3000);
        return;
    L5:
        F(this.f);
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void b() {
        if (i().k() == true) goto L5;
    L7:
        a();
        return;
    L5:
        if (this.D == null) goto L7;
        Y(this, false, 1, null);
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void destroy() {
        super.destroy();
        this.m = false;
        h().removeView(S());
        h().removeView(this.k);
        P().e();
        O().i();
        com.yy.hiyo.wallet.floatplay.game.gold.a r0 = this.A;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.A = null;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public boolean e() {
        if (O().o() == false) goto L7;
        return true;
    L7:
        return super.e();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void g() {
        a0(this, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams] */
    public final void g0(boolean r4, int r5, int r6, int r7, int r8, boolean r9) {
        if (r4 == false) goto L21;
        if (r7 <= 0) goto L21;
        if (r8 <= 0) goto L21;
        final Ref$ObjectRef r10 = new Ref$ObjectRef();
        View r0 = this.r;
        if (r0 != null) goto L15;
        this.i = this.g - r5;
        YYView r1 = new YYView(h().getContext());
        this.r = r1;
        if (com.yy.base.g.f == false) goto L10;
        Intrinsics.e(r1);
        r1.setBackgroundColor(com.yy.base.utils.i.e("#66ff0000"));
    L10:
        r10.element = new ConstraintLayout.LayoutParams(r7, r8);
        if (com.yy.base.utils.e0.i() == false) goto L13;
        long r2 = 500;
    L14:
        u.X(new d(this, r10), r2);
        View r3 = this.r;
        Intrinsics.e(r3);
        r3.setOnTouchListener(new c(this, r9));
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
        View r13 = this.r;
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
        View r15 = this.r;
        if (r15 != null) goto L24;
    L34:
        this.r = null;
        return;
    L24:
        if (r15.getParent() == null) goto L34;
        if ((r15.getParent() instanceof ViewGroup) == false) goto L34;
        ViewParent r16 = r15.getParent();     // Catch: Exception -> L29
        Intrinsics.f(r16, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L29
        ((ViewGroup) r16).removeView(r15);     // Catch: Exception -> L29
    L29:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L34;
        throw e;
    }
}
