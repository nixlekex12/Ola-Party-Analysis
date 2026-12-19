package com.yy.hiyo.cactivity.create;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.weight.span.ChainSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class ActivityCreateWindow_AwardKt$showPayConfirmDialog$1 extends Lambda implements Function2<FrameLayout, Function0<? extends Unit>, View> {
    final /* synthetic */ Function1<Boolean, Unit> $next;
    final /* synthetic */ ActivityCreateWindow $this_showPayConfirmDialog;

    /* JADX WARN: Multi-variable type inference failed */
    ActivityCreateWindow_AwardKt$showPayConfirmDialog$1(ActivityCreateWindow r1, Function1<? super Boolean, Unit> r2) {
        this.$this_showPayConfirmDialog = r1;
        this.$next = r2;
        super(2);
    }

    public static /* synthetic */ void a(Function1 r0, Function0 r1, View r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ void b(Function0 r0, int r1, Function1 r2, ActivityCreateWindow r3, View r4) {
        invoke$lambda$1(r0, r1, r2, r3, r4);
    }

    private static final void invoke$lambda$0(Function1 r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$next");
        Intrinsics.checkNotNullParameter(r1, "$dismiss");
        r0.invoke(Boolean.FALSE);
        r1.invoke();
    }

    private static final void invoke$lambda$1(Function0 r2, int r3, Function1 r4, ActivityCreateWindow r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "$dismiss");
        Intrinsics.checkNotNullParameter(r4, "$next");
        Intrinsics.checkNotNullParameter(r5, "$this_showPayConfirmDialog");
        r2.invoke();
        if (ActivityCreateWindow_AwardKt.i() >= r3) goto L5;
        r4.invoke(Boolean.FALSE);
        ActivityCreateWindow_AwardKt.L(r5);
        return;
    L5:
        r4.invoke(Boolean.TRUE);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final View invoke2(@NotNull FrameLayout r6, @NotNull final Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        Intrinsics.checkNotNullParameter(r7, "dismiss");
        final int r0 = ActivityCreateWindow_AwardKt.k(this.$this_showPayConfirmDialog);
        com.yy.hiyo.cactivity.databinding.d r8 = com.yy.hiyo.cactivity.databinding.d.c(LayoutInflater.from(this.$this_showPayConfirmDialog.getContext()), r6, false);
        Intrinsics.checkNotNullExpressionValue(r8, "inflate(LayoutInflater.f…(context), parent, false)");
        RecycleImageView r1 = r8.b;
        final Function1<Boolean, Unit> r2 = this.$next;
        r1.setOnClickListener(new t(r2, r7));
        YYTextView r3 = r8.d;
        final Function1<Boolean, Unit> r4 = this.$next;
        final ActivityCreateWindow r5 = this.$this_showPayConfirmDialog;
        r3.setOnClickListener(new u(r7, r0, r4, r5));
        float r9 = 50;
        r8.c.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.ca_icon_diamond, com.yy.weight.span.d.a(w0.d(r9), w0.d(r9)), com.yy.weight.span.c.f()).d().append(s0.a.c(ActivityCreateWindow_AwardKt.k(this.$this_showPayConfirmDialog))).l());
        ConstraintLayout r10 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r10, "bind.root");
        return r10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ View invoke(FrameLayout r1, Function0<? extends Unit> r2) {
        return invoke2(r1, r2);
    }
}
