package com.yy.hiyo.channel.plugins.party3d.ktv.popular;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.party3d.databinding.g;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.base.bean.PopularProgress;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTVPopularView extends YYFrameLayout {

    @NotNull
    private final g a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private com.yy.hiyo.ktvtool.base.service.a c;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularView a;

        a(KTVPopularView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (r4 == null) goto L5;
            h r0 = new h(r4);
            KTVPopularView.pc(this.a).h.setImageDrawable(r0);
            KTVPopularView.pc(this.a).h.H(0.0d, false);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ KTVPopularView a;

        b(KTVPopularView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(String r0, View r1) {
            c(r0, r1);
        }

        private static final void c(String r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$url");
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void b(@NotNull final String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "ext");
            KTVPopularView.pc(this.a).b.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.ktv.popular.e(r2));
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularView a;
        final /* synthetic */ Function0<Unit> b;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ Function0<Unit> a;

            a(Function0<Unit> r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                this.a.invoke();
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        c(KTVPopularView r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L5;
            h r0 = new h(r3);
            KTVPopularView.pc(this.a).g.setImageDrawable(r0);
            KTVPopularView.pc(this.a).g.setCallback(new a(this.b));
            KTVPopularView.pc(this.a).g.setLoops(1);
            KTVPopularView.pc(this.a).g.A();
            return;
        }
    }

    public static final class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ KTVPopularView a;

        d(KTVPopularView r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            KTVPopularView.pc(this.a).h.H(0.0d, false);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVPopularView a;

        e(KTVPopularView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (r2 == null) goto L5;
            h r0 = new h(r2);
            KTVPopularView.pc(this.a).j.setImageDrawable(r0);
            KTVPopularView.pc(this.a).j.setLoops(1);
            KTVPopularView.pc(this.a).j.A();
            return;
        }
    }

    @JvmOverloads
    public KTVPopularView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g r8 = g.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ularViewBinding::inflate)");
        this.a = r8;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        YYTextView r0 = r8.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvLetter");
        k.I(r0);
        YYTextView r2 = r8.l;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvTargetScore");
        k.H(r2);
        r8.d.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.ktv.popular.b(this));
        DyResLoader r3 = DyResLoader.a;
        YYSvgaImageView r4 = r8.h;
        com.yy.hiyo.dyres.inner.d r9 = com.yy.hiyo.channel.plugins.party3d.a.h;
        Intrinsics.checkNotNullExpressionValue(r9, "ktv3d_popular_top");
        r3.k(r4, r9, new a(this));
        YYSvgaImageView r10 = r8.i;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.channel.plugins.party3d.a.j;
        Intrinsics.checkNotNullExpressionValue(r11, "ktv3d_popular_twinklight");
        r3.m(r10, r11, true);
        Bc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r12 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r8 = g.c(r12, this, true);
        goto L7
    }

    public /* synthetic */ KTVPopularView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Ac(KTVPopularView r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.l.setText(String.valueOf(r2));
    }

    private final void Bc() {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.plugins.party3d.a.g;
        Intrinsics.checkNotNullExpressionValue(r1, "ktv3d_popular_swipe_light");
        r0.c(r1, null);
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.party3d.a.i;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv3d_popular_top_upgrade");
        r0.c(r2, null);
    }

    private final void Cc(Function0<Unit> r5) {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a.g;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.party3d.a.g;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv3d_popular_swipe_light");
        r0.k(r1, r2, new c(this, r5));
    }

    private final void Ec() {
        this.a.h.setCallback(new d(this));
        this.a.h.setLoops(1);
        this.a.h.A();
    }

    private final void Fc() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a.j;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.party3d.a.i;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv3d_popular_top_upgrade");
        r0.k(r1, r2, new e(this));
    }

    public static /* synthetic */ void gc(int r0, KTVPopularView r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void hc(KTVPopularView r0) {
        xc(r0);
    }

    public static /* synthetic */ void jc(KTVPopularView r0, long r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void lc(KTVPopularView r0, View r1) {
        mc(r0, r1);
    }

    private static final void mc(KTVPopularView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.ktvtool.base.service.a r2 = r0.c;
        if (r2 != null) goto L5;
        return;
    L5:
        if (CommonExtensionsKt.k(r2.getData().getPopularProgress().getJumpH5()) == false) goto L9;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r2.getData().getPopularProgress().getJumpH5());
        com.yy.hiyo.ktvtool.base.report.a.a.m();
        return;
    }

    public static final /* synthetic */ g pc(KTVPopularView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void qc(KTVPopularView r0, PopularProgress r1) {
        r0.setProgress(r1);
    }

    private final void setProgress(PopularProgress r10) {
        long r0 = r10.getUpper() - r10.getLower();
        if (r0 != 0) goto L5;
        m.l("KTVPopularView", "progress 100, upper: " + r10.getUpper(), new Object[0]);
        this.a.c.setProgress(100);
    L7:
        if (this.a.c.getProgress() < 8) goto L9;
        YYProgressBar r11 = this.a.c;
        int r1 = R.drawable.seekbar_ktv3d_popularity_scale_style;
    L10:
        r11.setProgressDrawable(x0.e(r1));
        return;
    L9:
        r11 = this.a.c;
        r1 = R.drawable.seekbar_ktv3d_popularity_clip_style;
        goto L10
    L5:
        int r12 = kotlin.math.a.a(((r10.getCurScore() - r10.getLower()) / r0) * ((double) 100));
        m.l("KTVPopularView", "progress: " + r12, new Object[0]);
        this.a.c.setProgress(r12);
        goto L7
    }

    private static final void wc(int r2, KTVPopularView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 != 1) goto L5;
        YYTextView r4 = r3.a.k;
        String r5 = "A";
    L14:
        r4.setText(r5);
        return;
    L5:
        if (r2 != 2) goto L7;
        r4 = r3.a.k;
        r5 = "S";
        goto L14
    L7:
        if (r2 != 3) goto L9;
    L11:
        r3.a.k.setText("SS");
        return;
    L9:
        if (r2 == 4) goto L11;
        r4 = r3.a.k;
        r5 = "";
        goto L14
    }

    private static final void xc(KTVPopularView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Fc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_cur_level", sourceClass = PopularProgress.class)
    public final void onLevelChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "kvoEvent");
        Object r0 = r5.n(1);
        Intrinsics.checkNotNullExpressionValue(r0, "kvoEvent.caseNewValue(1)");
        final int r1 = ((Number) r0).intValue();
        com.yy.base.event.kvo.e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "kvoEvent.source<PopularProgress>()");
        Runnable r2 = new com.yy.hiyo.channel.plugins.party3d.ktv.popular.d(r1, this);
        if (((PopularProgress) r6).getNotifyAnim() == false) goto L5;
        long r3 = 900;
    L6:
        u.X(r2, r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_add_score", sourceClass = PopularProgress.class)
    public final void onLevelUpgrade(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        u.X(new com.yy.hiyo.channel.plugins.party3d.ktv.popular.a(this), 500);
    }

    @KvoMethodAnnotation(name = "kvo_cur_score", sourceClass = PopularProgress.class)
    public final void onScoreChange(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "kvoEvent");
        Long r0 = (Long) r9.p();
        if (r0 != null) goto L5;
        r0 = 0L;
    L5:
        long r4 = r0.longValue();
        Object r1 = r9.n(0L);
        Intrinsics.checkNotNullExpressionValue(r1, "kvoEvent.caseNewValue(0L)");
        long r6 = ((Number) r1).longValue();
        com.yy.base.event.kvo.e r10 = r9.t();
        Intrinsics.checkNotNullExpressionValue(r10, "kvoEvent.source<PopularProgress>()");
        final PopularProgress r11 = (PopularProgress) r10;
        if (r6 != 0) goto L9;
        this.a.c.setProgress(0);
        return;
    L9:
        if (r4 != r6) goto L11;
    L14:
        setProgress(r11);
        return;
    L11:
        if (r11.getNotifyAnim() == false) goto L14;
        Cc(new AnonymousClass1(this, r11));
        Ec();
    }

    @KvoMethodAnnotation(name = "kvo_cur_singer", sourceClass = PopularProgress.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "kvoEvent");
        Object r8 = r7.n(0L);
        Intrinsics.checkNotNullExpressionValue(r8, "kvoEvent.caseNewValue(0L)");
        long r2 = ((Number) r8).longValue();
        YYImageView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.noSingerView");
        if (r2 != 0) goto L5;
        k.Y(r0);
        YYConstraintLayout r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.progressLayout");
        k.J(r1);
        return;
    L5:
        k.J(r0);
        YYConstraintLayout r3 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.progressLayout");
        k.Y(r3);
    }

    @KvoMethodAnnotation(name = "kvo_upper", sourceClass = PopularProgress.class)
    public final void onUpperChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "kvoEvent");
        long r0 = 0;
        Object r2 = r6.n(0L);
        Intrinsics.checkNotNullExpressionValue(r2, "kvoEvent.caseNewValue(0L)");
        final long r3 = ((Number) r2).longValue();
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "kvoEvent.source<PopularProgress>()");
        Runnable r4 = new com.yy.hiyo.channel.plugins.party3d.ktv.popular.c(this, r3);
        if (((PopularProgress) r7).getNotifyAnim() == false) goto L5;
        r0 = 900;
    L5:
        u.X(r4, r0);
    }

    public final void uc(@NotNull com.yy.hiyo.ktvtool.base.service.a r2) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.c = r2;
        r2.a(new b(this));
        this.b.d(r2.getData().getPopularProgress());
    }
}
