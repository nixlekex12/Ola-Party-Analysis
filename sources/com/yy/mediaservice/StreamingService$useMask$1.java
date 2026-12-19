package com.yy.mediaservice;

import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class StreamingService$useMask$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<Boolean> $callback;
    final /* synthetic */ com.yy.hiyo.voice.base.bean.c $mask;
    final /* synthetic */ StreamingService this$0;

    StreamingService$useMask$1(StreamingService r1, com.yy.hiyo.voice.base.bean.c r2, com.yy.appbase.callback.b<Boolean> r3) {
        this.this$0 = r1;
        this.$mask = r2;
        this.$callback = r3;
        super(0);
    }

    public static /* synthetic */ void a(StreamingService r0, com.yy.hiyo.voice.base.bean.c r1, com.yy.appbase.callback.b r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(StreamingService r1, com.yy.hiyo.voice.base.bean.c r2, com.yy.appbase.callback.b r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$mask");
        StreamingService.i(r1).l(r2, r3);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (StreamingService.s(this.this$0) == 3) goto L5;
        StreamingService.i(this.this$0).l(this.$mask, this.$callback);
        return;
    L5:
        CopyOnWriteArraySet r0 = StreamingService.d(this.this$0);
        final StreamingService r1 = this.this$0;
        final com.yy.hiyo.voice.base.bean.c r2 = this.$mask;
        final com.yy.appbase.callback.b<Boolean> r3 = this.$callback;
        r0.add(new b1(r1, r2, r3));
    }
}
