package com.yy.hiyo.user.profile.family;

import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class FamilyModuleView$requestData$1 extends Lambda implements Function2<Boolean, String, Unit> {
    final /* synthetic */ FamilyModuleView this$0;

    FamilyModuleView$requestData$1(FamilyModuleView r1) {
        this.this$0 = r1;
        super(2);
    }

    public static /* synthetic */ void a(FamilyModuleView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(FamilyModuleView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        FamilyModuleView.A(r1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1, String r2) {
        invoke(r1.booleanValue(), r2);
        return Unit.a;
    }

    public final void invoke(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (r2 == false) goto L5;
        FamilyModuleView.z(this.this$0, r3);
        k.Y(this.this$0);
        final FamilyModuleView r4 = this.this$0;
        r4.post(new a(r4));
        return;
    L5:
        k.E(this.this$0);
    }
}
