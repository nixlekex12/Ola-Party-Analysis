package com.yy.hiyo.cactivity.create;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityCreateWindow_AwardKt$showPaySuccessDialog$1 extends Lambda implements Function2<FrameLayout, Function0<? extends Unit>, View> {
    final /* synthetic */ Function0<Unit> $next;
    final /* synthetic */ ActivityCreateWindow $this_showPaySuccessDialog;

    ActivityCreateWindow_AwardKt$showPaySuccessDialog$1(ActivityCreateWindow r1, Function0<Unit> r2) {
        this.$this_showPaySuccessDialog = r1;
        this.$next = r2;
        super(2);
    }

    public static /* synthetic */ void a(Function0 r0, Function0 r1, View r2) {
        invoke$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ void b(Function0 r0, Function0 r1, View r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(Function0 r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$next");
        Intrinsics.checkNotNullParameter(r1, "$dismiss");
        r0.invoke();
        r1.invoke();
    }

    private static final void invoke$lambda$1(Function0 r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$next");
        Intrinsics.checkNotNullParameter(r1, "$dismiss");
        r0.invoke();
        r1.invoke();
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final View invoke2(@NotNull FrameLayout r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "dismiss");
        com.yy.hiyo.cactivity.databinding.e r6 = com.yy.hiyo.cactivity.databinding.e.c(LayoutInflater.from(this.$this_showPaySuccessDialog.getContext()), r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(LayoutInflater.f…(context), parent, false)");
        RecycleImageView r0 = r6.d;
        final Function0<Unit> r1 = this.$next;
        r0.setOnClickListener(new v(r1, r5));
        YYTextView r2 = r6.h;
        final Function0<Unit> r3 = this.$next;
        r2.setOnClickListener(new w(r3, r5));
        ConstraintLayout r7 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r7, "bind.root");
        return r7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ View invoke(FrameLayout r1, Function0<? extends Unit> r2) {
        return invoke2(r1, r2);
    }
}
