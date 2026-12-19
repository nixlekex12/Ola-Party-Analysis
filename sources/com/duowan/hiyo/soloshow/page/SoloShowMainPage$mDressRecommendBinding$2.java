package com.duowan.hiyo.soloshow.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class SoloShowMainPage$mDressRecommendBinding$2 extends Lambda implements Function0<com.duowan.hiyo.soloshow.databinding.b> {
    final /* synthetic */ SoloShowMainPage this$0;

    public static final class a extends AppBarLayout.Behavior.DragCallback {
        a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
        public boolean canDrag(@NotNull AppBarLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "appBarLayout");
            return false;
        }
    }

    SoloShowMainPage$mDressRecommendBinding$2(SoloShowMainPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SoloShowMainPage r0, View r1) {
        invoke$lambda$1(r0, r1);
    }

    public static /* synthetic */ void b(SoloShowMainPage r0, com.duowan.hiyo.soloshow.databinding.b r1, AppBarLayout r2, int r3) {
        invoke$lambda$0(r0, r1, r2, r3);
    }

    private static final void invoke$lambda$0(SoloShowMainPage r2, com.duowan.hiyo.soloshow.databinding.b r3, AppBarLayout r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$binding");
        if (SoloShowMainPage.lc(r2) == true) goto L6;
        YYConstraintLayout r6 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.clTopContainer");
        com.yy.weight.extensions.k.E(r6);
        YYToolBar r7 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tbTop");
        com.yy.weight.extensions.k.E(r7);
        return;
    L6:
        float r8 = (Math.abs(r5) * 1.0f) / r4.getTotalScrollRange();
        r3.d.setAlpha(r8);
        if (r8 > 0.12f) goto L9;
        YYToolBar r9 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tbTop");
        com.yy.weight.extensions.k.E(r9);
        YYConstraintLayout r10 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.clTopContainer");
        com.yy.weight.extensions.k.E(r10);
        return;
    L9:
        YYConstraintLayout r11 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.clTopContainer");
        com.yy.weight.extensions.k.Y(r11);
        YYToolBar r12 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tbTop");
        com.yy.weight.extensions.k.Y(r12);
    }

    private static final void invoke$lambda$1(SoloShowMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.soloshow.base.d r2 = SoloShowMainPage.uc(r0);
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.duowan.hiyo.soloshow.databinding.b invoke() {
        SoloShowMainPage r1 = this.this$0;
        Context r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        final com.duowan.hiyo.soloshow.databinding.b r0 = com.duowan.hiyo.soloshow.databinding.b.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…MainPageBinding::inflate)");
        if ((this.this$0.getContext() instanceof AppCompatActivity) == false) goto L18;
        Context r4 = this.this$0.getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) r4).setSupportActionBar(r0.j);
    L18:
        AppBarLayout r7 = r0.b;
        final SoloShowMainPage r8 = this.this$0;
        r7.addOnOffsetChangedListener(new b(r8, r0));
        YYImageView r9 = r0.c;
        final SoloShowMainPage r10 = this.this$0;
        r9.setOnClickListener(new c(r10));
        ViewGroup.LayoutParams r11 = r0.b.getLayoutParams();
        AppBarLayout.Behavior r12 = null;
        if ((r11 instanceof CoordinatorLayout.d) == false) goto L21;
        CoordinatorLayout.d r13 = (CoordinatorLayout.d) r11;
    L22:
        if (r13 == null) goto L24;
        CoordinatorLayout.Behavior r14 = r13.f();
    L26:
        if ((r14 instanceof AppBarLayout.Behavior) == false) goto L28;
        r12 = (AppBarLayout.Behavior) r14;
    L28:
        if (r12 == null) goto L30;
        r12.setDragCallback(new a());
    L30:
        return r0;
    L24:
        r14 = null;
        goto L26
    L21:
        r13 = null;
        goto L22
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r15 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.duowan.hiyo.soloshow.databinding.b.c(r15, r1, r3);
        goto L15
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.duowan.hiyo.soloshow.databinding.b invoke() {
        return invoke();
    }
}
