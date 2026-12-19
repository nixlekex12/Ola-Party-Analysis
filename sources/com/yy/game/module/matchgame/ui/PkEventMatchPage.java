package com.yy.game.module.matchgame.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.databinding.z;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventMatchPage extends FrameLayout implements com.yy.hiyo.game.framework.match.c {

    @NotNull
    private final com.yy.game.module.matchgame.service.b a;
    private final /* synthetic */ b b;

    @NotNull
    private final z c;

    public PkEventMatchPage(@NotNull Context r4, @NotNull com.yy.game.module.matchgame.service.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "service");
        super(r4);
        this.a = r5;
        this.b = new b();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        z r8 = z.c(r7);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(LayoutPkE…atchPageBinding::inflate)");
        this.c = r8;
        addView(r8.b());
        RecycleImageView r9 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.backgroundView");
        k.q(r9, com.yy.game.a.U.f(), CommonExtensionsKt.q(Integer.valueOf(w0.i())).intValue(), CommonExtensionsKt.q(Integer.valueOf(w0.f())).intValue());
        r8.h.setTranslationX(-f.a());
        r8.k.setTranslationX(-f.a());
        r8.j.setTranslationX(-f.a());
        r8.l.setTranslationX(f.a());
        r8.o.setTranslationX(f.a());
        r8.n.setTranslationX(f.a());
        r8.g.setTranslationX(f.a());
        r8.c.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = z.c(r10);
        goto L7
    }

    public static /* synthetic */ void a(PkEventMatchPage r0, ValueAnimator r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(PkEventMatchPage r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void c(PkEventMatchPage r0, ValueAnimator r1) {
        k(r0, r1);
    }

    private static final void d(PkEventMatchPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.c(3);
    }

    public static final /* synthetic */ z e(PkEventMatchPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(PkEventMatchPage r0, String r1, int r2, String r3) {
        r0.l(r1, r2, r3);
    }

    public static final /* synthetic */ void g(PkEventMatchPage r0, String r1, int r2, String r3) {
        r0.m(r1, r2, r3);
    }

    public static final /* synthetic */ void h(PkEventMatchPage r0, String r1, String r2) {
        r0.n(r1, r2);
    }

    private final void i() {
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r1.setStartDelay(200);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        r1.addUpdateListener(new d(this));
        r1.start();
        ValueAnimator r2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.8f});
        r2.setDuration(1000);
        r2.setRepeatMode(2);
        r2.setRepeatCount(-1);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.addUpdateListener(new e(this));
        r2.start();
    }

    private static final void j(PkEventMatchPage r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
        float r2 = 1 - ((Float) r5).floatValue();
        r3.c.h.setTranslationX((-f.a()) * r2);
        r3.c.k.setTranslationX((-f.a()) * r2);
        r3.c.j.setTranslationX((-f.a()) * r2);
        r3.c.l.setTranslationX(f.a() * r2);
        r3.c.o.setTranslationX(f.a() * r2);
        r3.c.n.setTranslationX(f.a() * r2);
        r3.c.g.setTranslationX(f.a() * r2);
    }

    private static final void k(PkEventMatchPage r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.c.d.setAlpha(r4);
    }

    private final void l(String r4, int r5, String r6) {
        boolean r0 = false;
        m.l("PkEventMatchPage", "updateMyLevel icon=" + r4 + ", level=" + r5 + ", levelName=" + r6, new Object[0]);
        if (r4.length() != 0) goto L5;
        r0 = true;
    L5:
        if (r0 == false) goto L7;
        return;
    L7:
        float r1 = 20;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r4, w0.d(r1), w0.d(r1)).d().append(r6).h(new PkEventMatchPage$updateMyLevel$1(this));
    }

    private final void m(String r4, int r5, String r6) {
        boolean r0 = false;
        m.l("PkEventMatchPage", "updateOtherLevel icon=" + r4 + ", level=" + r5 + ", levelName=" + r6, new Object[0]);
        if (r4.length() != 0) goto L5;
        r0 = true;
    L5:
        if (r0 == false) goto L7;
        return;
    L7:
        float r1 = 20;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r4, w0.d(r1), w0.d(r1)).d().append(r6).h(new PkEventMatchPage$updateOtherLevel$1(this));
    }

    private final void n(String r5, String r6) {
        boolean r1 = false;
        m.l("PkEventMatchPage", "updatePkCard icon=" + r5 + ", name=" + r6, new Object[0]);
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        if (r6.length() != 0) goto L10;
        r1 = true;
    L10:
        if (r1 == true) goto L15;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r5, w0.d(20), w0.d(24)).d().append(r6).h(new PkEventMatchPage$updatePkCard$1(this));
        com.yy.game.module.matchgame.service.a.c(com.yy.game.module.matchgame.service.a.a, "pk_challenge_match_prop_show", null, 2, null);
        return;
    L15:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void A8(int r2) {
        this.b.A8(r2);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Bb(int r2) {
        this.b.Bb(r2);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void C9(int r2) {
        this.b.C9(r2);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void J9(boolean r2, int r3) {
        this.b.J9(r2, r3);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ void R0(int r1) {
        com.yy.hiyo.game.framework.match.b.c(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void T3() {
        YYImageView r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.btnCancel");
        k.E(r0);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Ta(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfoKS");
        CircleImageView r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.myAvatar");
        String r1 = r4.avatar;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        k.q(r0, r1, 66, 66);
        this.c.k.setText(r4.nick);
        this.a.h(new PkEventMatchPage$updateMyInfoView$1(this));
        this.a.j(r4.uid, new PkEventMatchPage$updateMyInfoView$2(this));
        i();
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Y1() {
        this.b.Y1();
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ boolean j7() {
        return com.yy.hiyo.game.framework.match.b.d(this);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void m2(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfoKS");
        CircleImageView r0 = this.c.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.otherAvatar");
        String r1 = r4.avatar;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        k.q(r0, r1, 66, 66);
        this.c.o.setText(r4.nick);
        this.a.i(r4.uid, new PkEventMatchPage$updateOtherView$1(this));
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void m8(GameInfo r2, CharSequence r3, long r4) {
        this.b.m8(r2, r3, r4);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void mb() {
        this.c.g.I();
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void p7(GameInfo r2) {
        this.b.p7(r2);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void q9() {
        this.b.q9();
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void qb() {
        this.c.o.setText(x0.k(R.string.matching));
        SVGAImageView r0 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.matchAnim");
        com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.a0;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_match_laoding");
        ViewExtensionsKt.k(r0, r1);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* bridge */ /* synthetic */ void setMatchAnimEndListener(com.yy.base.callback.a r1) {
        com.yy.hiyo.game.framework.match.b.a(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void t8(GameDef.MatchStatus r2, String r3) {
        this.b.t8(r2, r3);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void u7() {
        this.b.u7();
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ void y0(int r1) {
        com.yy.hiyo.game.framework.match.b.b(this, r1);
    }
}
