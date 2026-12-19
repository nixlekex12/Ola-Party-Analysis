package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {178, 180, 182, 183, 185}, m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements kotlin.jvm.functions.n<e<? super SharingCommand>, Integer, kotlin.coroutines.c<? super Unit>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ p1 this$0;

    StartedWhileSubscribed$command$1(p1 r1, kotlin.coroutines.c<? super StartedWhileSubscribed$command$1> r2) {
        super(3, r2);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(e<? super SharingCommand> r1, Integer r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke(r1, r2.intValue(), r3);
    }

    @Nullable
    public final Object invoke(@NotNull e<? super SharingCommand> r3, int r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
        StartedWhileSubscribed$command$1 r0 = new StartedWhileSubscribed$command$1(null, r5);
        r0.L$0 = r3;
        r0.I$0 = r4;
        return r0.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L15;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L13;
        if (r1 == 4) goto L12;
        if (r1 == 5) goto L15;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        e r2 = (e) this.L$0;
        kotlin.n.b(r11);
    L32:
        SharingCommand r12 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
        this.L$0 = null;
        this.label = 5;
        if (r2.emit(r12, this) != r0) goto L36;
        return r0;
    L36:
        return Unit.a;
    L13:
        r2 = (e) this.L$0;
        kotlin.n.b(r11);
    L29:
        long r4 = p1.b(null);
        this.L$0 = r2;
        this.label = 4;
        if (DelayKt.b(r4, this) != r0) goto L32;
        return r0;
    L14:
        r2 = (e) this.L$0;
        kotlin.n.b(r11);
    L25:
        if (p1.b(null) <= 0) goto L32;
        SharingCommand r13 = SharingCommand.STOP;
        this.L$0 = r2;
        this.label = 3;
        if (r2.emit(r13, this) != r0) goto L29;
        return r0;
    L15:
        kotlin.n.b(r11);
        goto L36
    L16:
        kotlin.n.b(r11);
        r2 = (e) this.L$0;
        if (this.I$0 <= 0) goto L21;
        SharingCommand r14 = SharingCommand.START;
        this.label = 1;
        if (r2.emit(r14, this) != r0) goto L36;
        return r0;
    L21:
        long r8 = p1.c(null);
        this.L$0 = r2;
        this.label = 2;
        if (DelayKt.b(r8, this) != r0) goto L25;
        return r0;
    }
}
