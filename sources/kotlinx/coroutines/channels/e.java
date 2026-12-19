package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.r1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class e<E> extends kotlinx.coroutines.a<Unit> implements d<E> {

    @NotNull
    private final d<E> d;

    public e(@NotNull CoroutineContext r1, @NotNull d<E> r2, boolean r3, boolean r4) {
        super(r1, r3, r4);
        this.d = r2;
    }

    public boolean E(@Nullable Throwable r2) {
        return this.d.E(r2);
    }

    @Nullable
    public Object G(E r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        return this.d.G(r2, r3);
    }

    @Override // kotlinx.coroutines.r1
    public void X(@NotNull Throwable r3) {
        CancellationException r4 = r1.Q0(this, r3, null, 1, null);
        this.d.b(r4);
        U(r4);
    }

    @Override // kotlinx.coroutines.r1, kotlinx.coroutines.l1, kotlinx.coroutines.channels.ReceiveChannel
    public final void b(@Nullable CancellationException r3) {
        if (isCancelled() == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        r3 = new JobCancellationException(r1.H(this), null, this);
    L7:
        X(r3);
    }

    @NotNull
    public final d<E> b1() {
        return this;
    }

    @NotNull
    protected final d<E> c1() {
        return this.d;
    }

    @NotNull
    public kotlinx.coroutines.selects.h<E, o<E>> i() {
        return this.d.i();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator<E> iterator() {
        return this.d.iterator();
    }

    @Override // kotlinx.coroutines.channels.o
    public void q(@NotNull Function1<? super Throwable, Unit> r2) {
        this.d.q(r2);
    }

    @NotNull
    public Object r(E r2) {
        return this.d.r(r2);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.f<g<E>> t() {
        return this.d.t();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public Object u() {
        return this.d.u();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object v(@NotNull kotlin.coroutines.c<? super g<? extends E>> r2) {
        Object r3 = this.d.v(r2);
        kotlin.coroutines.intrinsics.a.d();
        return r3;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.f<E> z() {
        return this.d.z();
    }
}
