package com.yy.hiyo.channel.plugins.family.guide;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.core.view.ViewCompat;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.plugins.family.base.GuideFeature;
import com.yy.hiyo.channel.plugins.family.base.m;
import com.yy.hiyo.channel.plugins.family.base.t;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyLevelFeatureGuideView implements m {

    @Nullable
    private View.OnLayoutChangeListener a;

    @NotNull
    private final kotlin.j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        private int a;
        final /* synthetic */ List<Integer> b;
        final /* synthetic */ Function1<List<? extends View>, Unit> c;
        final /* synthetic */ ViewGroup d;

        /* JADX WARN: Multi-variable type inference failed */
        a(List<Integer> r1, Function1<? super List<? extends View>, Unit> r2, ViewGroup r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        private final boolean a(View r2) {
            if ((r2 instanceof Space) == true) goto L7;
            if ((r2 instanceof androidx.legacy.widget.Space) == true) goto L7;
        L9:
            return false;
        L7:
            if (r2.getVisibility() == 8) goto L9;
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r1 = true;
            this.a++;
            List<Integer> r0 = this.b;
            ViewGroup r2 = this.d;
            ArrayList r3 = new ArrayList();
            Iterator<T> r4 = r0.iterator();
        L4:
            if (r4.hasNext() == false) goto L11;
            View r5 = r2.findViewById(((Number) r4.next()).intValue());
            if ((r5 instanceof YYPlaceHolderView) == false) goto L8;
            r5 = ((YYPlaceHolderView) r5).getContentView();
        L8:
            if (r5 == null) goto L4;
            r3.add(r5);
            goto L4
        L11:
            if (r3.isEmpty() == true) goto L29;
            Iterator r6 = r3.iterator();
        L15:
            if (r6.hasNext() == false) goto L29;
            View r7 = (View) r6.next();
            if (r7.isShown() == true) goto L21;
            if (a(r7) == true) goto L21;
        L25:
            boolean r8 = false;
        L26:
            if (r8 == true) goto L15;
            r1 = false;
        L21:
            if (r7.getMeasuredWidth() <= 0) goto L25;
            if (r7.getMeasuredHeight() <= 0) goto L25;
            r8 = true;
        L29:
            if (r3.size() != this.b.size()) goto L32;
            if (r1 == false) goto L32;
            com.yy.base.logger.m.l("FamilyLevelFeatureGuideView", "afterTargetViewVisible call next", new Object[0]);
            this.c.invoke(r3);
            return;
        L32:
            com.yy.base.logger.m.l("FamilyLevelFeatureGuideView", "afterTargetViewVisible allVisible=" + r1 + ", allViews.size=" + r3.size() + ", ids.size=" + this.b.size() + ", call postDelayed", new Object[0]);
            if (this.a >= 20) goto L35;
            this.d.postDelayed(this, 500);
            return;
        L35:
            com.yy.base.logger.m.d("FamilyLevelFeatureGuideView", "afterTargetViewVisible time out, cannot find visible guide view, " + r3, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ FamilyLevelFeatureGuideView c;

        public b(View r1, View r2, FamilyLevelFeatureGuideView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            u.X(new c(this.b, this.c), 0);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ FamilyLevelFeatureGuideView b;

        public c(View r1, FamilyLevelFeatureGuideView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.removeOnLayoutChangeListener(FamilyLevelFeatureGuideView.e(this.b));
        }
    }

    public FamilyLevelFeatureGuideView(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.b = k.b(new FamilyLevelFeatureGuideView$bubbleView$2(r2));
    }

    public static /* synthetic */ void b(FamilyLevelFeatureGuideView r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(FamilyBubbleView r0, GuideFeature r1, View r2, View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        j(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static final /* synthetic */ FamilyBubbleView d(FamilyLevelFeatureGuideView r0) {
        return r0.h();
    }

    public static final /* synthetic */ View.OnLayoutChangeListener e(FamilyLevelFeatureGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void f(FamilyLevelFeatureGuideView r0, List r1, int r2, i r3, FamilyBubbleView r4) {
        r0.i(r1, r2, r3, r4);
    }

    private final void g(ViewGroup r2, List<Integer> r3, Function1<? super List<? extends View>, Unit> r4) {
        r2.postDelayed(new a(r3, r4, r2), 500);
    }

    private final FamilyBubbleView h() {
        return (FamilyBubbleView) this.b.getValue();
    }

    private final void i(final List<? extends Pair<? extends GuideFeature, ? extends View>> r18, final int r19, final i r20, final FamilyBubbleView r21) {
        com.yy.base.logger.m.l("FamilyLevelFeatureGuideView", "stepOne index=" + r19, new Object[0]);
        Pair<? extends GuideFeature, ? extends View> r0 = r18.get(r19);
        final GuideFeature r10 = r0.component1();
        final View r11 = r0.component2();
        t r1 = r10.b().b();
        r20.k0(r11, r1.a(), r1.b(), r1.c(), r1.d());
        r20.n0(r10.b().c());
        r21.getBubbleLayout().setArrowPosPolicy(BubbleStyle.ArrowPosPolicy.SelfBegin);
        BubbleFrameLayout r2 = r21.getBubbleLayout();
        if (e0.f() == false) goto L5;
        float r3 = r10.b().a();
    L6:
        r2.setArrowPosDelta(r3);
        r21.c(r10.a().d(), r10.a().a(), r10.a().c(), r10.a().b(), new FamilyLevelFeatureGuideView$stepOne$1(r20, r10), new FamilyLevelFeatureGuideView$stepOne$2(r19, r18, this, r20, r21, r10));
        View.OnLayoutChangeListener r4 = this.a;
        if (r4 == null) goto L9;
        r11.removeOnLayoutChangeListener(r4);
    L9:
        this.a = new com.yy.hiyo.channel.plugins.family.guide.c(r21, r10, r11);
        r11.post(new d(this, r11));
        r11.addOnLayoutChangeListener(this.a);
        if (ViewCompat.a0(r21) == true) goto L12;
        u.X(new c(r11, this), 0);
        return;
    L12:
        r21.addOnAttachStateChangeListener(new b(r21, r11, this));
        return;
    L5:
        r3 = w0.d(185) - r10.b().a();
        goto L6
    }

    private static final void j(FamilyBubbleView r0, GuideFeature r1, View r2, View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r0, "$bubbleView");
        Intrinsics.checkNotNullParameter(r1, "$feature");
        Intrinsics.checkNotNullParameter(r2, "$highLightView");
        ViewGroup.LayoutParams r12 = r0.getLayoutParams();
        if (r12 == null) goto L11;
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) r12;
        r13.gravity = 8388659;
        r13.topMargin = r1.b().e();
        if (e0.f() == false) goto L7;
        int r14 = Math.min(r2.getLeft() + r1.b().d(), (w0.i() - r0.getWidth()) - w0.d(5));
    L8:
        r13.setMarginStart(r14);
        r0.setLayoutParams(r13);
        return;
    L7:
        r14 = (w0.i() - r2.getRight()) - r1.b().d();
        goto L8
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private static final void k(FamilyLevelFeatureGuideView r11, View r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$highLightView");
        View.OnLayoutChangeListener r1 = r11.a;
        Intrinsics.e(r1);
        r1.onLayoutChange(r12, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.m
    public void a(@NotNull AbstractWindow r4, @NotNull ViewGroup r5, @NotNull List<? extends Pair<Integer, ? extends GuideFeature>> r6) {
        Intrinsics.checkNotNullParameter(r4, "window");
        Intrinsics.checkNotNullParameter(r5, "page");
        Intrinsics.checkNotNullParameter(r6, "features");
        ArrayList r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Integer.valueOf(((Number) ((Pair) r1.next()).getFirst()).intValue()));
        goto L4
    L6:
        g(r5, r0, new FamilyLevelFeatureGuideView$showAt$2(this, r5, r4, r6));
    }
}
