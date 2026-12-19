package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", l = {72, 73}, m = "invokeSuspend")
final class TickerChannelsKt$ticker$3 extends SuspendLambda implements Function2<m<? super Unit>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ long $initialDelayMillis;
    final /* synthetic */ TickerMode $mode;
    private /* synthetic */ Object L$0;
    int label;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TickerMode.values().length];
            r0[TickerMode.FIXED_PERIOD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[TickerMode.FIXED_DELAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    TickerChannelsKt$ticker$3(TickerMode r1, long r2, long r4, kotlin.coroutines.c<? super TickerChannelsKt$ticker$3> r6) {
        this.$mode = r1;
        this.$delayMillis = r2;
        this.$initialDelayMillis = r4;
        super(2, r6);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r9, @NotNull kotlin.coroutines.c<?> r10) {
        TickerChannelsKt$ticker$3 r7 = new TickerChannelsKt$ticker$3(this.$mode, this.$delayMillis, this.$initialDelayMillis, r10);
        r7.L$0 = r9;
        return r7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(m<? super Unit> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull m<? super Unit> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((TickerChannelsKt$ticker$3) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L9;
        if (r1 == 1) goto L6;
        if (r1 == 2) goto L6;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L6:
        kotlin.n.b(r11);
    L20:
        return Unit.a;
    L9:
        kotlin.n.b(r11);
        m r12 = (m) this.L$0;
        TickerMode r2 = this.$mode;
        int r3 = a.a[r2.ordinal()];
        if (r3 == 1) goto L16;
        if (r3 != 2) goto L20;
        long r4 = this.$delayMillis;
        long r6 = this.$initialDelayMillis;
        o r8 = r12.getChannel();
        this.label = 2;
        if (TickerChannelsKt.a(r4, r6, r8, this) != r0) goto L20;
        return r0;
    L16:
        long r5 = this.$delayMillis;
        long r7 = this.$initialDelayMillis;
        o r13 = r12.getChannel();
        this.label = 1;
        if (TickerChannelsKt.b(r5, r7, r13, this) != r0) goto L20;
        return r0;
    }
}
