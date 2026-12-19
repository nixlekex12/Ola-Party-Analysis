package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
@SourceDebugExtension
public abstract class ChannelFlow<T> implements k<T> {

    @JvmField
    @NotNull
    public final CoroutineContext a;

    @JvmField
    public final int b;

    @JvmField
    @NotNull
    public final BufferOverflow c;

    public ChannelFlow(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    static /* synthetic */ <T> Object g(ChannelFlow<T> r2, kotlinx.coroutines.flow.e<? super T> r3, kotlin.coroutines.c<? super Unit> r4) {
        Object r5 = h0.g(new ChannelFlow$collect$2(r3, r2, null), r4);
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r5;
    L6:
        return Unit.a;
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull kotlinx.coroutines.flow.e<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return g(this, r1, r2);
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public kotlinx.coroutines.flow.d<T> e(@NotNull CoroutineContext r2, int r3, @NotNull BufferOverflow r4) {
        CoroutineContext r5 = r2.plus(this.a);
        if (r4 != BufferOverflow.SUSPEND) goto L21;
        int r6 = this.b;
        if (r6 == (-3)) goto L19;
        if (r3 != (-3)) goto L11;
    L9:
        r3 = r6;
        goto L19
    L11:
        if (r6 == (-2)) goto L19;
        if (r3 == (-2)) goto L9;
        r6 = r6 + r3;
        if (r6 >= 0) goto L9;
        r3 = Integer.MAX_VALUE;
    L19:
        r4 = this.c;
    L21:
        if (Intrinsics.c(r5, this.a) == false) goto L28;
        if (r3 != this.b) goto L28;
        if (r4 != this.c) goto L28;
        return this;
    L28:
        return i(r5, r3, r4);
    }

    @Nullable
    protected String f() {
        return null;
    }

    @Nullable
    protected abstract Object h(@NotNull kotlinx.coroutines.channels.m<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @NotNull
    protected abstract ChannelFlow<T> i(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3);

    @NotNull
    public final Function2<kotlinx.coroutines.channels.m<? super T>, kotlin.coroutines.c<? super Unit>, Object> j() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    public final int k() {
        int r0 = this.b;
        if (r0 != (-3)) goto L6;
        return -2;
    L6:
        return r0;
    }

    @NotNull
    public ReceiveChannel<T> l(@NotNull g0 r10) {
        return ProduceKt.e(r10, this.a, k(), this.c, CoroutineStart.ATOMIC, null, j(), 16, null);
    }

    @NotNull
    public String toString() {
        ArrayList r0 = new ArrayList(4);
        String r1 = f();
        if (r1 == null) goto L6;
        r0.add(r1);
    L6:
        if (this.a == EmptyCoroutineContext.INSTANCE) goto L9;
        r0.add("context=" + this.a);
    L9:
        if (this.b == (-3)) goto L12;
        r0.add("capacity=" + this.b);
    L12:
        if (this.c == BufferOverflow.SUSPEND) goto L15;
        r0.add("onBufferOverflow=" + this.c);
    L15:
        return i0.a(this) + '[' + kotlin.collections.r.r0(r0, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
