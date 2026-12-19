package com.yy.hiyo.newhome.homgdialog.ad;

import com.yy.base.coroutine.YYTaskDispatchers;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.r0;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.l0;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.newhome.homgdialog.ad.HomeAdRankService$loadAdRankEntryInfo$1", f = "HomeAdRankService.kt", l = {144}, m = "invokeSuspend")
final class HomeAdRankService$loadAdRankEntryInfo$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeAdRankService this$0;

    HomeAdRankService$loadAdRankEntryInfo$1(HomeAdRankService r1, kotlin.coroutines.c<? super HomeAdRankService$loadAdRankEntryInfo$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        HomeAdRankService$loadAdRankEntryInfo$1 r0 = new HomeAdRankService$loadAdRankEntryInfo$1(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((HomeAdRankService$loadAdRankEntryInfo$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r11);
    L11:
        i0 r12 = (i0) r11;
        HomeAdRankService.p(this.this$0, false);
        if ((r12 instanceof r0) == false) goto L15;
        StringBuilder r2 = new StringBuilder();
        r2.append("load ad rank success = { ");
        r0 r13 = (r0) r12;
        r2.append(r13.f());
        r2.append(" }");
        com.yy.base.logger.m.l("HomeAdRankService", r2.toString(), new Object[0]);
        HomeAdRankService.q(this.this$0, (GetEntryAndScoreTipsRes) r13.f());
    L19:
        return Unit.a;
    L15:
        if ((r12 instanceof com.yy.hiyo.proto.g) == false) goto L17;
        StringBuilder r3 = new StringBuilder();
        r3.append("load ad rank fail = { ");
        com.yy.hiyo.proto.g r14 = (com.yy.hiyo.proto.g) r12;
        r3.append(r14.a());
        r3.append(", ");
        r3.append(r14.b());
        r3.append(" }");
        com.yy.base.logger.m.l("HomeAdRankService", r3.toString(), new Object[0]);
    L17:
        HomeAdRankService.q(this.this$0, null);
        goto L19
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r11);
        l0 r15 = kotlinx.coroutines.g.b((g0) this.L$0, YYTaskDispatchers.INSTANCE.getIO(), null, new HomeAdRankService$loadAdRankEntryInfo$1$result$1(this.this$0, null), 2, null);
        this.label = 1;
        r11 = r15.g(this);
        if (r11 != r0) goto L11;
        return r0;
    }
}
