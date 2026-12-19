package com.yy.hiyo.channel.plugins.family.guide;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.plugins.family.base.GuideFeature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class FamilyLevelFeatureGuideView$showAt$2 extends Lambda implements Function1<List<? extends View>, Unit> {
    final /* synthetic */ List<Pair<Integer, GuideFeature>> $features;
    final /* synthetic */ ViewGroup $page;
    final /* synthetic */ AbstractWindow $window;
    final /* synthetic */ FamilyLevelFeatureGuideView this$0;

    /* JADX WARN: Multi-variable type inference failed */
    FamilyLevelFeatureGuideView$showAt$2(FamilyLevelFeatureGuideView r1, ViewGroup r2, AbstractWindow r3, List<? extends Pair<Integer, ? extends GuideFeature>> r4) {
        this.this$0 = r1;
        this.$page = r2;
        this.$window = r3;
        this.$features = r4;
        super(1);
    }

    public static /* synthetic */ void a(FamilyLevelFeatureGuideView r0, List r1, i r2) {
        invoke$lambda$1(r0, r1, r2);
    }

    private static final void invoke$lambda$1(FamilyLevelFeatureGuideView r2, List r3, i r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$featureWithViews");
        Intrinsics.checkNotNullExpressionValue(r4, "guideView");
        FamilyLevelFeatureGuideView.f(r2, r3, 0, r4, FamilyLevelFeatureGuideView.d(r2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends View> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<? extends View> r6) {
        Intrinsics.checkNotNullParameter(r6, "views");
        FamilyLevelFeatureGuideView.d(this.this$0).setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        final i r0 = i.i0(this.$page.getContext()).o(FamilyLevelFeatureGuideView.d(this.this$0)).q(TimeUnit.DAYS.toMillis(1)).p();
        FamilyBubbleView r1 = FamilyLevelFeatureGuideView.d(this.this$0);
        View r2 = r0.getHoldView();
        Intrinsics.checkNotNullExpressionValue(r2, "guideView.holdView");
        r1.setArrowTo(r2);
        ViewGroup r3 = this.$window.getExtLayer();
        if (r3 != null) goto L9;
        r3 = this.$window.getBarLayer();
        if (r3 != null) goto L9;
        r3 = this.$window.getBaseLayer();
    L9:
        if (r3 != null) goto L11;
        return;
    L11:
        m.l("FamilyLevelFeatureGuideView", "showAt addView", new Object[0]);
        r3.addView(r0, -1, -1);
        List<Pair<Integer, GuideFeature>> r4 = this.$features;
        ArrayList r5 = new ArrayList(r.w(r4, 10));
        Iterator<T> r7 = r4.iterator();
    L13:
        if (r7.hasNext() == false) goto L15;
        r5.add((GuideFeature) ((Pair) r7.next()).getSecond());
        goto L13
    L15:
        final List r8 = r.b1(r5, r6);
        final FamilyLevelFeatureGuideView r9 = this.this$0;
        r0.post(new e(r9, r8, r0));
    }
}
