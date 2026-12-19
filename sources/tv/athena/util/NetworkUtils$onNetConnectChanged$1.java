package tv.athena.util;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.n;
import kotlin.ranges.l;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@DebugMetadata(c = "tv.athena.util.NetworkUtils$onNetConnectChanged$1", f = "NetworkUtils.kt", l = {90}, m = "invokeSuspend")
final class NetworkUtils$onNetConnectChanged$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    private g0 p$;

    NetworkUtils$onNetConnectChanged$1(Context r1, kotlin.coroutines.c r2) {
        this.$context = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        Intrinsics.g(r4, "completion");
        NetworkUtils$onNetConnectChanged$1 r0 = new NetworkUtils$onNetConnectChanged$1(this.$context, r4);
        r0.p$ = (g0) r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return ((NetworkUtils$onNetConnectChanged$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004d -> B:22:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0059 -> B:22:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0095 -> B:21:0x0098). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r15) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        int r2 = this.I$2;
        int r4 = this.I$1;
        int r5 = this.I$0;
        Ref$LongRef r6 = (Ref$LongRef) this.L$1;
        long r7 = this.J$0;
        g0 r9 = (g0) this.L$0;
        n.b(r15);
        NetworkUtils$onNetConnectChanged$1 r16 = this;
    L21:
        r6.element = l.g((r6.element * ((long) (r2 + 1))) + r7, 15000);
    L22:
        r5 = r5 + 1;
    L9:
        if (r5 >= r4) goto L24;
        r2 = kotlin.coroutines.jvm.internal.a.b(r5).intValue();
        if (h0.h(r9) == false) goto L22;
        NetworkUtils r10 = NetworkUtils.d;
        if (r10.e(r16.$context) == false) goto L16;
        NetworkUtils.b(r10, r16.$context);
        goto L22
    L16:
        if (r2 >= 3) goto L18;
        tv.athena.util.log.b.b("NetworkUtils", "retry after " + r6.element + " ms", new Object[0]);
    L18:
        long r11 = r6.element;
        r16.L$0 = r9;
        r16.J$0 = r7;
        r16.L$1 = r6;
        r16.I$0 = r5;
        r16.I$1 = r4;
        r16.I$2 = r2;
        r16.label = 1;
        if (DelayKt.b(r11, r16) != r0) goto L21;
        return r0;
    L24:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r15);
        g0 r17 = this.p$;
        Ref$LongRef r3 = new Ref$LongRef();
        r3.element = 5000;
        r9 = r17;
        r6 = r3;
        r7 = 5000;
        r4 = 4;
        r5 = 0;
        r16 = this;
        goto L9
    }
}
