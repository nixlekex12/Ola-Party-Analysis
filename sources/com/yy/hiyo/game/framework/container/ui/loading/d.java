package com.yy.hiyo.game.framework.container.ui.loading;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GameMatchAdData;
import com.yy.appbase.unifyconfig.config.n4;
import com.yy.appbase.unifyconfig.config.o4;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.GameDownloadPresenter;
import com.yy.hiyo.game.framework.container.ad.GameMatchAdHandler;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class d extends YYRelativeLayout implements com.yy.hiyo.game.loading.a {
    SVGAImageView a;
    RecycleImageView b;
    YYTextView c;
    YYTextView d;
    RoundConerImageView f;
    YYTextView g;
    YYRelativeLayout h;
    YYRelativeLayout i;
    ProgressBar j;
    RecycleImageView k;
    GameTipsView l;
    c m;
    private GameMatchAdHandler n;
    private GameDownloadPresenter o;
    private int p;
    protected int q;
    private final Runnable r;
    private Runnable s;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            m.d("GameLoadingPage", "loading game progress bar fail!!!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            m.d("GameLoadingPage", "loading game progress bar success", new Object[0]);
            SVGAImageView r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.A();
            return;
        }
    }

    class b implements com.yy.hiyo.game.framework.callback.a {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.callback.a
        @Nullable
        public ViewGroup getContainer() {
            return this.a;
        }
    }

    public interface c {
        List<String> a();

        @Nullable
        com.yy.hiyo.dyres.inner.d b();

        void c();

        long d();

        int e();
    }

    public d(Context r2) {
        super(r2);
        this.p = -1;
        this.q = 1;
        this.r = new com.yy.hiyo.game.framework.container.ui.loading.a(this);
        this.s = new com.yy.hiyo.game.framework.container.ui.loading.b(this);
        Z(r2);
    }

    public static /* synthetic */ void S(d r0) {
        r0.d0();
    }

    public static /* synthetic */ void T(d r0) {
        r0.c0();
    }

    public static /* synthetic */ void U(d r0, View r1) {
        r0.b0(r1);
    }

    private void V() {
        o0((int) (((Math.atan(((double) this.q) / 3.5d) / 3.141592653589793d) * 2.0d) * 100.0d));
    }

    private boolean W(boolean r3) {
        n4 r0 = (n4) UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_LOADING_NATIVE_AD);
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.a(r3) != null) goto L8;
        return false;
    L8:
        if (com.yy.appbase.abtest.newab.d.m0.matchB() == false) goto L13;
        if (r3 == true) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    }

    private void X() {
        GameMatchAdHandler r0 = this.n;
        if (r0 == null) goto L5;
        r0.e(this.p);
    L5:
        this.n = null;
    }

    private /* synthetic */ void b0(View r1) {
        c r2 = this.m;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private /* synthetic */ void c0() {
        V();
        this.q++;
        m0();
    }

    private /* synthetic */ void d0() {
        j0(true);
    }

    private void g0(String r3, String r4) {
        GameMatchAdData r5 = o4.c.a(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.getBannerId() <= 0) goto L12;
        this.p = r5.getBannerId();
        if (this.n != null) goto L9;
        GameMatchAdHandler r0 = new GameMatchAdHandler(getContext());
        this.n = r0;
        r0.h(new b(this));
    L9:
        this.n.j(r5, r4);
        return;
    }

    private com.yy.hiyo.dyres.inner.d getLoadingSvgaResource() {
        c r0 = this.m;
        if (r0 != null) goto L5;
        com.yy.hiyo.dyres.inner.d r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return com.yy.hiyo.game.framework.f.d;
    L5:
        r1 = r0.b();
        goto L6
    }

    public void Y() {
        u.Y(this.r);
        u.Y(this.s);
        GameTipsView r0 = this.l;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        setVisibility(8);
    }

    public void Z(Context r5) {
        m.l("GameLoadingPage", "initView", new Object[0]);
        View r6 = View.inflate(r5, R.layout.game_loading_layout, this);
        r6.setBackgroundColor(x0.b(R.color.white));
        SVGAImageView r1 = (SVGAImageView) r6.findViewById(R.id.svg_back);
        this.a = r1;
        r1.setFillMode(SVGAImageView.FillMode.Forward);
        this.a.setClearsAfterStop(false);
        m.l("GameLoadingPage", "loading game progress bar start", new Object[0]);
        this.b = (RecycleImageView) r6.findViewById(R.id.game_load_page);
        YYTextView r0 = (YYTextView) r6.findViewById(R.id.tv_loading);
        this.c = r0;
        r0.setVisibility(8);
        this.f = (RoundConerImageView) r6.findViewById(R.id.gameIcon);
        this.g = (YYTextView) r6.findViewById(R.id.gameName);
        this.h = (YYRelativeLayout) r6.findViewById(R.id.layoutWebGame);
        this.d = (YYTextView) r6.findViewById(R.id.tvLoadPercent);
        this.i = (YYRelativeLayout) r6.findViewById(R.id.layoutNormal);
        this.j = (ProgressBar) r6.findViewById(R.id.gameProgress);
        this.k = (RecycleImageView) r6.findViewById(R.id.iconClose);
        this.l = (GameTipsView) r6.findViewById(R.id.tipsFlipper);
        this.k.setOnClickListener(new com.yy.hiyo.game.framework.container.ui.loading.c(this));
        p0(r6, this.a, this.b, this.c);
    }

    @Override // com.yy.hiyo.game.loading.a
    public boolean b3() {
        return true;
    }

    public void f0() {
        DyResLoader.a.k(this.a, getLoadingSvgaResource(), new a(this));
    }

    @Override // com.yy.hiyo.game.loading.a
    public RecycleImageView getGameLoadingBackground() {
        return this.b;
    }

    @Override // com.yy.hiyo.game.loading.a
    @NonNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    void h0(List<String> r2) {
        GameTipsView r0 = this.l;
        if (r0 == null) goto L6;
        r0.a(r2);
        this.l.b();
        return;
    }

    public void i0() {
        this.a.J(true);
    }

    public void j0(boolean r2) {
        if (r2 == false) goto L4;
        RecycleImageView r3 = this.k;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.k;
        r0 = 8;
        goto L5
    }

    public void k0(GameInfo r6) {
        c r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        n0(r6);
        if (W(r6.isPkGame()) == false) goto L10;
        m.l("GameLoadingPage", "updateLoading, show progress, %s", new Object[]{com.yy.appbase.abtest.newab.d.m0});
        m0();
    L10:
        ABConfig<i> r4 = com.yy.appbase.abtest.newab.d.m0;
        m.l("GameLoadingPage", "updateLoading %s", new Object[]{r4});
        if (r4.matchB() == true) goto L17;
        if (r6 == null) goto L18;
        GameDownloadPresenter r1 = new GameDownloadPresenter(r6);
        this.o = r1;
        if (r1.p(r6, true) == true) goto L19;
        g0(r6.gid, r6.getIconUrl());
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r0.e() != 2) goto L7;
        q0(r6);
        goto L10
    }

    protected void m0() {
        u.Y(this.r);
        u.X(this.r, 1000);
    }

    public void n0(GameInfo r2) {
        this.i.setVisibility(0);
        this.h.setVisibility(8);
        this.k.setVisibility(8);
        f0();
    }

    public void o0(int r5) {
        this.j.setProgress(r5);
        this.d.setText(String.format(x0.k(R.string.game_percent), new Object[]{String.valueOf(r5)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        X();
        Runnable r0 = this.r;
        if (r0 == null) goto L6;
        u.Y(r0);
        return;
    }

    @Override // com.yy.hiyo.game.loading.a
    public void onHide() {
        i0();
    }

    @Override // com.yy.hiyo.game.loading.a
    public void onShow() {
    }

    public void p0(View r1, SVGAImageView r2, RecycleImageView r3, YYTextView r4) {
    }

    public void q0(GameInfo r5) {
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        DyResLoader.a.g(this.b, com.yy.hiyo.game.framework.f.c, false);
        g.Q(this.f, r5.getIconUrl());
        this.g.setText(r5.getGname());
        this.q = 1;
        m0();
        c r6 = this.m;
        if (r6 != null) goto L5;
    L7:
        c r7 = this.m;
        if (r7 == null) goto L13;
        long r0 = r7.d();
        if (r0 <= 0) goto L14;
        u.X(this.s, r0);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r6.a().isEmpty() == true) goto L7;
        h0(this.m.a());
        goto L7
    }

    public void setCallBack(c r1) {
        this.m = r1;
    }
}
