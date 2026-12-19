package com.yy.hiyo.cactivity.mine;

import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class MineCreatePage$showCreateBtn$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MineCreatePage this$0;

    MineCreatePage$showCreateBtn$1(MineCreatePage r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(MineCreatePage r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(MineCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        MineCreatePage.Kc(r0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        ViewGroup.MarginLayoutParams r3 = null;
        if (r5 == false) goto L14;
        com.yy.hiyo.cactivity.databinding.f r6 = MineCreatePage.Jc(this.this$0);
        if (r6 != null) goto L7;
        Intrinsics.x("btnCreate");
        r6 = null;
    L7:
        YYLinearLayout r7 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r7, "btnCreate.root");
        com.yy.weight.extensions.k.Y(r7);
        YYConstraintLayout r8 = this.this$0.getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.createLayout");
        com.yy.weight.extensions.k.Y(r8);
        ViewGroup.LayoutParams r9 = this.this$0.getBinding().f.getLayoutParams();
        if ((r9 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        r3 = (ViewGroup.MarginLayoutParams) r9;
    L10:
        if (r3 == null) goto L13;
        r3.bottomMargin = CommonExtensionsKt.d(75).intValue();
    L13:
        YYView r10 = this.this$0.getBinding().b;
        final MineCreatePage r0 = this.this$0;
        r10.setOnClickListener(new l(r0));
        return;
    L14:
        com.yy.hiyo.cactivity.databinding.f r11 = MineCreatePage.Jc(this.this$0);
        if (r11 != null) goto L17;
        Intrinsics.x("btnCreate");
        r11 = null;
    L17:
        YYLinearLayout r12 = r11.b();
        Intrinsics.checkNotNullExpressionValue(r12, "btnCreate.root");
        com.yy.weight.extensions.k.E(r12);
        YYConstraintLayout r13 = this.this$0.getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.createLayout");
        com.yy.weight.extensions.k.E(r13);
        ViewGroup.LayoutParams r14 = this.this$0.getBinding().f.getLayoutParams();
        if ((r14 instanceof ViewGroup.MarginLayoutParams) == false) goto L20;
        r3 = (ViewGroup.MarginLayoutParams) r14;
    L20:
        if (r3 == null) goto L25;
        r3.bottomMargin = 0;
        return;
    }
}
