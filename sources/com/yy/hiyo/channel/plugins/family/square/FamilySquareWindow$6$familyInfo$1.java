package com.yy.hiyo.channel.plugins.family.square;

import com.yy.hiyo.channel.plugins.family.base.q;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.yy.hiyo.channel.plugins.family.square.FamilySquareWindow$6$familyInfo$1", f = "FamilySquareWindow.kt", l = {134}, m = "invokeSuspend")
final class FamilySquareWindow$6$familyInfo$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super q>, Object> {
    int label;
    final /* synthetic */ FamilySquareWindow this$0;

    FamilySquareWindow$6$familyInfo$1(FamilySquareWindow r1, kotlin.coroutines.c<? super FamilySquareWindow$6$familyInfo$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new FamilySquareWindow$6$familyInfo$1(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super q> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super q> r2) {
        return ((FamilySquareWindow$6$familyInfo$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r4);
    L11:
        return r4;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r4);
        FamilySquareWindow r5 = this.this$0;
        this.label = 1;
        r4 = FamilySquareWindow.Ic(r5, this);
        if (r4 != r0) goto L11;
        return r0;
    }
}
