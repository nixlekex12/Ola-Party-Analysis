package com.yy.hiyo.newhome.homgdialog.ad;

import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.j0;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g0;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsReq;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.newhome.homgdialog.ad.HomeAdRankService$loadAdRankEntryInfo$1$result$1", f = "HomeAdRankService.kt", l = {143}, m = "invokeSuspend")
final class HomeAdRankService$loadAdRankEntryInfo$1$result$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super i0<? extends GetEntryAndScoreTipsRes>>, Object> {
    int label;
    final /* synthetic */ HomeAdRankService this$0;

    HomeAdRankService$loadAdRankEntryInfo$1$result$1(HomeAdRankService r1, kotlin.coroutines.c<? super HomeAdRankService$loadAdRankEntryInfo$1$result$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new HomeAdRankService$loadAdRankEntryInfo$1$result$1(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super i0<? extends GetEntryAndScoreTipsRes>> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super i0<GetEntryAndScoreTipsRes>> r2) {
        return ((HomeAdRankService$loadAdRankEntryInfo$1$result$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r4);
    L11:
        return r4;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r4);
        j0<GetEntryAndScoreTipsReq, GetEntryAndScoreTipsRes> r5 = HomeAdRankService.e(this.this$0).a(new GetEntryAndScoreTipsReq());
        this.label = 1;
        r4 = r5.c(this);
        if (r4 != r0) goto L11;
        return r0;
    }
}
