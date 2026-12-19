package com.yy.hiyo.channel.cbase.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BeautyFuzzyView extends YYRelativeLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final String g = null;
    private static long h;

    @NotNull
    private RecycleImageView a;

    @Nullable
    private SVGAImageView b;
    private boolean c;

    @NotNull
    private final Runnable d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return BeautyFuzzyView.V();
        }

        public final long b() {
            m.l(BeautyFuzzyView.Y(), "getLoadingTs " + a(), new Object[0]);
            if (a() <= 0) goto L7;
            return a();
        L7:
            if (g.e() == false) goto L15;
            long r0 = d1.n("live_loading_ts", -1);
            if (r0 == (-1)) goto L15;
            if (r0 < 0) goto L15;
            m.l(BeautyFuzzyView.Y(), "use setting ts:" + r0, new Object[0]);
            c(r0);
        L14:
            return a();
        L15:
            c(500);
            m.l(BeautyFuzzyView.Y(), "use default ts:" + a(), new Object[0]);
            goto L14
        }

        public final void c(long r1) {
            BeautyFuzzyView.Z(r1);
        }
    }

    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ BeautyFuzzyView a;

        b(BeautyFuzzyView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            SVGAImageView r3 = BeautyFuzzyView.X(this.a);
            boolean r0 = false;
            if (r3 != null) goto L5;
        L7:
            if (r0 == true) goto L9;
            return;
        L9:
            if (BeautyFuzzyView.W(this.a) == false) goto L15;
            SVGAImageView r4 = BeautyFuzzyView.X(this.a);
            if (r4 == null) goto L16;
            r4.A();
            return;
        L16:
            return;
        L15:
            return;
        L5:
            if (r3.m() == true) goto L7;
            r0 = true;
            goto L7
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            SVGAImageView r3 = BeautyFuzzyView.X(this.a);
            if (r3 == null) goto L6;
            r3.I();
            return;
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BeautyFuzzyView a;

        c(BeautyFuzzyView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "entity");
            SVGAImageView r4 = BeautyFuzzyView.X(this.a);
            boolean r0 = true;
            if (r4 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == true) goto L10;
            return;
        L10:
            if (BeautyFuzzyView.W(this.a) == false) goto L16;
            SVGAImageView r5 = BeautyFuzzyView.X(this.a);
            if (r5 == null) goto L17;
            r5.A();
            return;
        L17:
            return;
        L16:
            return;
        L5:
            if (r4.isShown() != true) goto L7;
            goto L7
        }
    }

    static {
        f = new a(null);
        g = "BeautyFuzzyView";
        h = -1;
    }

    @JvmOverloads
    public BeautyFuzzyView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public BeautyFuzzyView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BeautyFuzzyView(@NotNull final Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        RecycleImageView r5 = new RecycleImageView(r2);
        this.a = r5;
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.a, new RelativeLayout.LayoutParams(-1, -1));
        setOnClickListener(new com.yy.hiyo.channel.cbase.view.a());
        this.d = new com.yy.hiyo.channel.cbase.view.b(this, r2);
    }

    public /* synthetic */ BeautyFuzzyView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void S(View r0) {
        U(r0);
    }

    public static /* synthetic */ void T(BeautyFuzzyView r0, Context r1) {
        b0(r0, r1);
    }

    private static final void U(View r0) {
    }

    public static final /* synthetic */ long V() {
        return h;
    }

    public static final /* synthetic */ boolean W(BeautyFuzzyView r0) {
        return r0.c;
    }

    public static final /* synthetic */ SVGAImageView X(BeautyFuzzyView r0) {
        return r0.b;
    }

    public static final /* synthetic */ String Y() {
        return g;
    }

    public static final /* synthetic */ void Z(long r0) {
        h = r0;
    }

    private static final void b0(BeautyFuzzyView r2, Context r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$context");
        if (r2.c == true) goto L5;
        SVGAImageView r4 = r2.b;
        if (r4 == null) goto L25;
        r4.I();
        return;
    L25:
        return;
    L5:
        if (r2.b != null) goto L7;
        r2.b = new YYSvgaImageView(r3);
    L7:
        SVGAImageView r5 = r2.b;
        if (r5 == null) goto L10;
        ViewParent r6 = r5.getParent();
    L11:
        if (r6 != null) goto L19;
        SVGAImageView r7 = r2.b;
        if (r7 == null) goto L16;
        r7.setLoops(0);
    L16:
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(w0.d(60.0f), w0.d(60.0f));
        r8.addRule(13);
        r2.addView(r2.b, r8);
        SVGAImageView r9 = r2.b;
        if (r9 == null) goto L19;
        r9.addOnAttachStateChangeListener(new b(r2));
    L19:
        i.l(r2.b, "loading.svga", new c(r2));
        return;
    L10:
        r6 = null;
        goto L11
    }

    public final void c0() {
        u.Y(this.d);
        u.X(this.d, f.b());
        this.c = true;
    }

    @NotNull
    public final RecycleImageView getFuzzyView() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = false;
        SVGAImageView r0 = this.b;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        u.Y(this.d);
    }
}
