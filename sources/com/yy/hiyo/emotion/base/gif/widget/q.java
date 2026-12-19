package com.yy.hiyo.emotion.base.gif.widget;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.w0;
import com.yy.hiyo.emotion.base.gif.GifEventHandler;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class q extends com.yy.hiyo.emotion.base.gif.widget.c<com.yy.hiyo.emotion.base.gif.presenter.c> {

    @NotNull
    public static final d r = null;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.presenter.c k;

    @Nullable
    private k l;

    @Nullable
    private k m;

    @Nullable
    private ObjectAnimator n;
    private int o;
    private int p;
    private boolean q;

    public static final class a implements GifRecyclerView.c {
        final /* synthetic */ q a;

        a(q r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.GifRecyclerView.c
        public void h() {
            this.a.getPresenter().n(false);
        }
    }

    @SourceDebugExtension
    public static final class b implements e.a {
        final /* synthetic */ q a;
        final /* synthetic */ com.yy.hiyo.emotion.base.gif.a b;

        b(q r1, com.yy.hiyo.emotion.base.gif.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void a(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "v");
            if (com.yy.hiyo.emotion.base.utils.a.a.a() == false) goto L5;
            return;
        L5:
            GifSet r4 = this.a.getGifGridAdapter$emotion_base_release().s().get(r3);
            Intrinsics.checkNotNullExpressionValue(r4, "gifGridAdapter.gifs[position]");
            GifSet r5 = r4;
            com.yy.hiyo.emotion.base.gif.d r6 = this.b.c();
            if (r6 == null) goto L8;
            r6.b(r5);
        L8:
            k r7 = this.a.getAttachSearchGifPopupWindow$emotion_base_release();
            if (r7 != null) goto L11;
            return;
        L11:
            if (r7.isShowing() == true) goto L14;
            r7 = null;
        L14:
            if (r7 == null) goto L18;
            r7.dismiss();
            return;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void b(@NotNull View r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "v");
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ q a;

        c(q r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (this.a.getSearchFab$emotion_base_release().getVisibility() != 0) goto L6;
            q.i0(this.a, r4);
            return;
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        r = new d(null);
    }

    public q(@NotNull final Context r3, @NotNull final com.yy.hiyo.emotion.base.gif.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "gifConfig");
        super(r3, r4);
        this.k = new com.yy.hiyo.emotion.base.gif.presenter.c(r4.b(), this);
        this.q = true;
        getGridView$emotion_base_release().setOnLoadMoreListener(new a(this));
        getSearchFab$emotion_base_release().setOnClickListener(new l(this, r3, r4));
        getErrorView$emotion_base_release().setOnClickListener(new m(this));
        getGridView$emotion_base_release().setOnItemClickListener(new b(this, r4));
        getGridView$emotion_base_release().addOnScrollListener(new c(this));
        getSearchFab$emotion_base_release().post(new n(this));
    }

    public static /* synthetic */ void Y(q r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void Z(q r0) {
        h0(r0);
    }

    public static /* synthetic */ void b0(q r0) {
        o0(r0);
    }

    public static /* synthetic */ void c0(com.yy.hiyo.emotion.base.gif.bean.a r0, q r1, boolean r2) {
        q0(r0, r1, r2);
    }

    public static /* synthetic */ void d0(q r0, Context r1, com.yy.hiyo.emotion.base.gif.a r2, View r3) {
        f0(r0, r1, r2, r3);
    }

    private static final void f0(q r3, Context r4, com.yy.hiyo.emotion.base.gif.a r5, View r6) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$context");
        Intrinsics.checkNotNullParameter(r5, "$gifConfig");
        k r0 = new k(r4, r5, new com.yy.hiyo.emotion.base.gif.bean.a(r3.getPresenter().a(), r3.getPresenter().e(), r3.getGridView$emotion_base_release().g()));
        r3.l = r0;
        r0.u(r3);
        GifEventHandler r7 = r5.a();
        if (r7 == null) goto L6;
        r7.e(3);
        return;
    }

    private static final void g0(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getGridView$emotion_base_release().h();
        r1.getErrorView$emotion_base_release().setVisibility(8);
        r1.getPresenter().n(true);
    }

    private static final void h0(q r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.o = w0.d(12.0f) + r2.getSearchFab$emotion_base_release().getHeight();
    }

    public static final /* synthetic */ void i0(q r0, int r1) {
        r0.j0(r1);
    }

    private final void j0(int r5) {
        int r0 = this.p + r5;
        this.p = r0;
        int r6 = this.o;
        if (r0 < r6) goto L6;
        m0(this, false, false, 2, null);
        return;
    L6:
        if (r0 > (-r6)) goto L9;
        m0(this, true, false, 2, null);
        return;
    L9:
        if (getSearchFab$emotion_base_release().getTag() != null) goto L13;
        if (this.p >= 0) goto L13;
    L16:
        this.p = 0;
        return;
    L13:
        if (getSearchFab$emotion_base_release().getTag() != null) goto L15;
        return;
    L15:
        if (this.p > 0) goto L16;
    }

    private final void k0(boolean r5, boolean r6) {
        int r0 = 0;
        this.p = 0;
        if (r5 == true) goto L5;
    L6:
        if (r5 == false) goto L8;
    L10:
        ObjectAnimator r1 = this.n;
        Integer r2 = null;
        if (r1 == null) goto L13;
        r1.cancel();
        this.n = null;
    L13:
        View r3 = getSearchFab$emotion_base_release();
        if (r5 == true) goto L17;
        r2 = 1;
    L17:
        r3.setTag(r2);
        if (r6 == false) goto L31;
        View r7 = getSearchFab$emotion_base_release();
        Property r4 = View.TRANSLATION_Y;
        float[] r8 = new float[1];
        if (r5 == false) goto L22;
        int r9 = 0;
    L23:
        r8[0] = r9;
        ObjectAnimator r10 = com.yy.base.ani.g.a(r7, r4, r8);
        this.n = r10;
        Intrinsics.e(r10);
        r10.setDuration(200);
        if (Build.VERSION.SDK_INT < 22) goto L30;
        ObjectAnimator r11 = this.n;
        Intrinsics.e(r11);
        if (r5 == false) goto L28;
        TimeInterpolator r12 = new DecelerateInterpolator();
    L29:
        r11.setInterpolator(r12);
        goto L30
    L28:
        r12 = new AccelerateInterpolator();
    L30:
        ObjectAnimator r13 = this.n;
        Intrinsics.e(r13);
        r13.start();
        return;
    L22:
        r9 = this.o;
        goto L23
    L31:
        View r14 = getSearchFab$emotion_base_release();
        if (r5 == true) goto L35;
        r0 = this.o;
    L35:
        r14.setTranslationY(r0);
        return;
    L8:
        if (getSearchFab$emotion_base_release().getTag() == null) goto L10;
        return;
    L5:
        if (getSearchFab$emotion_base_release().getTag() != null) goto L6;
    }

    static /* synthetic */ void m0(q r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.k0(r1, r2);
    }

    private final void n0() {
        post(new o(this));
    }

    private static final void o0(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getPresenter().k();
    }

    private static final void q0(com.yy.hiyo.emotion.base.gif.bean.a r4, q r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 != null) goto L19;
        return;
    L19:
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("TrendingGifView", "on updateByState:" + e, new Object[0]);
        return;
    L6:
        if ((!r4.a().isEmpty()) == true) goto L8;
        return;
    L8:
        if (r4.a().size() <= 200) goto L10;
        r4.d(r4.a().subList(0, CrashConfig.DEFAULT_MAX_NO_OF_LINES));     // Catch: Exception -> L16
    L10:
        View r1 = r5.getSearchFab$emotion_base_release();     // Catch: Exception -> L16
        if (r6 == false) goto L13;
        int r7 = 0;
    L14:
        r1.setVisibility(r7);     // Catch: Exception -> L16
        r5.getGridView$emotion_base_release().h();     // Catch: Exception -> L16
        r5.getPresenter().j(r4.b());     // Catch: Exception -> L16
        r5.getPresenter().i(false);     // Catch: Exception -> L16
        r5.getPresenter().h(new ArrayList());     // Catch: Exception -> L16
        r5.getPresenter().a().addAll(r4.a());     // Catch: Exception -> L16
        r5.T(r5.getPresenter().a(), true);     // Catch: Exception -> L16
        return;
    L13:
        r7 = 8;
        goto L14
    }

    @Nullable
    public final k getAttachSearchGifPopupWindow$emotion_base_release() {
        return this.m;
    }

    public final boolean getAttachedWindowToLoadData() {
        return this.q;
    }

    @Override // com.yy.hiyo.emotion.base.gif.widget.c
    public /* bridge */ /* synthetic */ com.yy.hiyo.emotion.base.gif.b getPresenter() {
        return getPresenter();
    }

    @Override // com.yy.hiyo.emotion.base.gif.widget.c
    @NotNull
    public com.yy.hiyo.emotion.base.gif.presenter.c getPresenter() {
        return this.k;
    }

    @Override // com.yy.hiyo.emotion.base.gif.widget.c, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.q == false) goto L6;
        n0();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        k r0 = this.l;
        if (r0 != null) goto L5;
    L10:
        super.onDetachedFromWindow();
        return;
    L5:
        if (r0.isShowing() == true) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L10;
        r0.dismiss();
        goto L10
    }

    public final void p0(@Nullable final com.yy.hiyo.emotion.base.gif.bean.a r2, final boolean r3) {
        post(new p(r2, this, r3));
    }

    public final void setAttachSearchGifPopupWindow$emotion_base_release(@Nullable k r1) {
        this.m = r1;
    }

    public final void setAttachedWindowToLoadData(boolean r1) {
        this.q = r1;
    }
}
