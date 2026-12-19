package kotlinx.coroutines.stream;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.jvm.Volatile;
import kotlin.n;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class StreamFlow<T> implements d<T> {

    @NotNull
    private static final AtomicIntegerFieldUpdater b = null;

    @NotNull
    private final Stream<T> a;

    @Volatile
    private volatile int consumed;

    static {
        b = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull e<? super T> r7, @NotNull c<? super Unit> r8) {
        if ((r8 instanceof StreamFlow$collect$1) == false) goto L7;
        StreamFlow$collect$1 r0 = (StreamFlow$collect$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        Iterator r10 = (Iterator) r0.L$2;
        e r4 = (e) r0.L$1;
        StreamFlow<T> r5 = (StreamFlow) r0.L$0;
        n.b(r9);     // Catch: Throwable -> L14
        e r11 = r4;
    L22:
        if (r10.hasNext() == false) goto L27;
        Object r6 = r10.next();     // Catch: Throwable -> L14
        r0.L$0 = r5;     // Catch: Throwable -> L14
        r0.L$1 = r11;     // Catch: Throwable -> L14
        r0.L$2 = r10;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        if (r11.emit(r6, r0) != r2) goto L22;
        return r2;
    L27:
        b.a(r5.a);
        return Unit.a;
    L14:
        th = th;
    L31:
        b.a(r5.a);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        n.b(r9);
        if (b.compareAndSet(this, 0, 1) == false) goto L34;
        r5 = this;
        r11 = r7;
        r10 = a.a(this.a);     // Catch: Throwable -> L29
    L29:
        th = th;
        r5 = this;
        goto L31
    L34:
        throw new IllegalStateException("Stream.consumeAsFlow can be collected only once".toString());
    L7:
        r0 = new StreamFlow$collect$1(this, r8);
        goto L8
    }
}
