package com.yy.game.module.share;

import android.content.Context;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.game.module.share.CoopGameShareController$openShareDialog$1", f = "CoopGameShareController.kt", l = {45, 46}, m = "invokeSuspend")
final class CoopGameShareController$openShareDialog$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ List<com.yy.hiyo.share.base.a> $channels;
    final /* synthetic */ String $gameId;
    final /* synthetic */ GameInfo $gameInfo;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CoopGameShareController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    CoopGameShareController$openShareDialog$1(CoopGameShareController r1, String r2, GameInfo r3, List<? extends com.yy.hiyo.share.base.a> r4, kotlin.coroutines.c<? super CoopGameShareController$openShareDialog$1> r5) {
        this.this$0 = r1;
        this.$gameId = r2;
        this.$gameInfo = r3;
        this.$channels = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
        return new CoopGameShareController$openShareDialog$1(this.this$0, this.$gameId, this.$gameInfo, this.$channels, r8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((CoopGameShareController$openShareDialog$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r18) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L8;
        String r3 = (String) this.L$1;
        String r4 = (String) this.L$0;
        n.b(r18);
        Object r5 = r18;
    L22:
        final String r6 = (String) r5;
        Context r10 = CoopGameShareController.vO(this.this$0);
        Intrinsics.checkNotNullExpressionValue(r10, "mContext");
        String r7 = this.$gameInfo.getIconUrl();
        if (r7 != null) goto L25;
        String r11 = "";
    L26:
        String r8 = this.$gameInfo.getGname();
        if (r8 != null) goto L29;
        String r12 = "";
    L30:
        List<com.yy.hiyo.share.base.a> r13 = this.$channels;
        final CoopGameShareController r9 = this.this$0;
        final String r14 = this.$gameId;
        Function0<Unit> r15 = new CoopGameShareController$openShareDialog$1$dialog$1(r9, r14);
        final CoopGameShareController r16 = this.this$0;
        final String r17 = this.$gameId;
        final String r19 = r3;
        final String r20 = r4;
        Function1<com.yy.hiyo.share.base.a, Unit> r110 = new CoopGameShareController$openShareDialog$1$dialog$2(r16, r19, r20, r6, r17);
        d r21 = new e(r10, r4, r3, r6, r11, r12, r13, r15, r110).a();
        CoopGameShareController.wO(this.this$0).x(r21);
        CoopGameShareController.tO(this.this$0).k(this.$gameId);
    L17:
        return Unit.a;
    L29:
        r12 = r8;
        goto L30
    L25:
        r11 = r7;
        goto L26
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        n.b(r18);
        Object r22 = r18;
    L13:
        Pair r23 = (Pair) r22;
        if (r23 != null) goto L18;
        m.d(CoopGameShareController.yO(this.this$0), "gameConfig is null", new Object[0]);
        goto L17
    L18:
        String r24 = (String) r23.component1();
        String r25 = (String) r23.component2();
        CoopGameShareHelper r26 = CoopGameShareController.xO(this.this$0);
        String r27 = this.$gameId;
        this.L$0 = r24;
        this.L$1 = r25;
        this.label = 2;
        r5 = r26.d(r27, r25, r24, this);
        if (r5 != r1) goto L21;
        return r1;
    L21:
        r3 = r25;
        r4 = r24;
        goto L22
    L10:
        n.b(r18);
        CoopGameShareDataProvider r28 = CoopGameShareController.uO(this.this$0);
        String r29 = this.$gameId;
        this.label = 1;
        r22 = r28.d(r29, this);
        if (r22 != r1) goto L13;
        return r1;
    }
}
