package com.duowan.hiyo.soloshow.page;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloshowNewLoadingView extends YYLinearLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.duowan.hiyo.soloshow.databinding.f a;

    @NotNull
    private final b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {
        private long a;
        final /* synthetic */ SoloshowNewLoadingView b;

        b(SoloshowNewLoadingView r1) {
            this.b = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.isAttachToWindow() == true) goto L6;
            SoloshowNewLoadingView.r(this.b).c.setText("");
            return;
        L6:
            this.a += (((long) kotlin.ranges.l.l(new IntRange(0, 10), Random.Default)) * 100) + 1000;
            YYTextView r0 = SoloshowNewLoadingView.r(this.b).c;
            StringBuilder r7 = new StringBuilder();
            r7.append((int) ((Math.atan(this.a / 3000.0d) / 1.5707963267948966d) * ((double) 100)));
            r7.append('%');
            r0.setText(x0.l(R.string.downloading_progress, new Object[]{r7.toString()}));
            com.yy.base.thread.c.f(1, this, 1000);
        }
    }

    static {
        c = new a(null);
    }

    public SoloshowNewLoadingView(@Nullable Context r5) {
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.soloshow.databinding.f r7 = com.duowan.hiyo.soloshow.databinding.f.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…wLoadingBinding::inflate)");
        this.a = r7;
        this.b = new b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.duowan.hiyo.soloshow.databinding.f.c(r8, this, true);
        goto L7
    }

    public SoloshowNewLoadingView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.soloshow.databinding.f r7 = com.duowan.hiyo.soloshow.databinding.f.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…wLoadingBinding::inflate)");
        this.a = r7;
        this.b = new b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.duowan.hiyo.soloshow.databinding.f.c(r8, this, true);
        goto L7
    }

    public SoloshowNewLoadingView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.soloshow.databinding.f r8 = com.duowan.hiyo.soloshow.databinding.f.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…wLoadingBinding::inflate)");
        this.a = r8;
        this.b = new b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.duowan.hiyo.soloshow.databinding.f.c(r9, this, true);
        goto L7
    }

    public static final /* synthetic */ com.duowan.hiyo.soloshow.databinding.f r(SoloshowNewLoadingView r0) {
        return r0.a;
    }

    private final void s() {
        u();
        com.yy.base.thread.c.e(1, this.b);
    }

    private final void u() {
        com.yy.base.thread.c.g(1, this.b, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        m.l("SoloshowNewLoadingView", "onAttachedToWindow", new Object[0]);
        super.onAttachedToWindow();
        if (this.a.b.m() == true) goto L5;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a.b;
        com.yy.hiyo.dyres.inner.d r2 = com.duowan.hiyo.soloshow.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "soloshow_page_new_loading");
        r0.m(r1, r2, true);
    L5:
        s();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m.l("SoloshowNewLoadingView", "onDetachedFromWindow", new Object[0]);
        super.onDetachedFromWindow();
        u();
        if (this.a.b.m() == false) goto L5;
        this.a.b.I();
    L5:
        this.a.c.setText("");
    }
}
