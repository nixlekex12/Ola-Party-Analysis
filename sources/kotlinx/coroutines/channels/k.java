package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.m2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class k<E> extends BufferedChannel<E> {
    private final int n;

    @NotNull
    private final BufferOverflow o;

    public k(int r3, @NotNull BufferOverflow r4, @Nullable Function1<? super E, Unit> r5) {
        super(r3, r5);
        this.n = r3;
        this.o = r4;
        boolean r0 = false;
        if (r4 == BufferOverflow.SUSPEND) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L14;
        if (r3 < 1) goto L9;
        r0 = true;
    L9:
        if (r0 == false) goto L12;
        return;
    L12:
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + r3 + " was specified").toString());
    L14:
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + z.b(BufferedChannel.class).f() + " instead").toString());
    L5:
        r6 = false;
        goto L6
    }

    public /* synthetic */ k(int r1, BufferOverflow r2, Function1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    static /* synthetic */ <E> Object c1(k<E> r2, E r3, kotlin.coroutines.c<? super Unit> r4) {
        Object r5 = r2.g1(r3, true);
        if ((r5 instanceof g.a) == false) goto L13;
        g.e(r5);
        Function1<E, Unit> r6 = r2.b;
        if (r6 == null) goto L11;
        UndeliveredElementException r7 = OnUndeliveredElementKt.d(r6, r3, null, 2, null);
        if (r7 == null) goto L11;
        kotlin.e.a(r7, r2.W());
        throw r7;
    L11:
        throw r2.W();
    L13:
        return Unit.a;
    }

    static /* synthetic */ <E> Object d1(k<E> r0, E r1, kotlin.coroutines.c<? super Boolean> r2) {
        Object r3 = r0.g1(r1, true);
        if ((r3 instanceof g.c) == true) goto L7;
        Unit r4 = (Unit) r3;
        return kotlin.coroutines.jvm.internal.a.a(true);
    L7:
        return kotlin.coroutines.jvm.internal.a.a(false);
    }

    private final Object e1(E r3, boolean r4) {
        Object r0 = super.r(r3);
        if (g.i(r0) == false) goto L5;
    L16:
        return r0;
    L5:
        if (g.h(r0) == true) goto L16;
        if (r4 == false) goto L15;
        Function1<E, Unit> r5 = this.b;
        if (r5 == null) goto L15;
        UndeliveredElementException r6 = OnUndeliveredElementKt.d(r5, r3, null, 2, null);
        if (r6 == null) goto L15;
        throw r6;
    L15:
        return g.b.c(Unit.a);
    }

    private final Object f1(E r17) {
        Object r9 = BufferedChannelKt.d;
        i r0 = (i) BufferedChannel.g().get(this);
    L3:
        long r1 = BufferedChannel.h().getAndIncrement(this);
        long r10 = r1 & 1152921504606846975L;
        boolean r12 = BufferedChannel.j(this, r1);
        int r13 = BufferedChannelKt.b;
        long r2 = r10 / ((long) r13);
        int r14 = (int) (r10 % ((long) r13));
        if (r0.c == r2) goto L11;
        i r3 = BufferedChannel.c(this, r2, r0);
        if (r3 == null) goto L7;
        i r15 = r3;
    L12:
        int r4 = BufferedChannel.C(this, r15, r14, r17, r10, r9, r12);
        if (r4 == 0) goto L47;
        if (r4 == 1) goto L46;
        if (r4 == 2) goto L34;
        if (r4 == 3) goto L33;
        if (r4 == 4) goto L28;
        if (r4 != 5) goto L26;
        r15.b();
    L26:
        r0 = r15;
        goto L3
    L28:
        if (r10 >= V()) goto L31;
        r15.b();
    L31:
        return g.b.a(W());
    L33:
        throw new IllegalStateException("unexpected".toString());
    L34:
        if (r12 == false) goto L38;
        r15.p();
        return g.b.a(W());
    L38:
        if ((r9 instanceof m2) == false) goto L40;
        m2 r11 = (m2) r9;
    L41:
        if (r11 == null) goto L43;
        BufferedChannel.o(this, r11, r15, r14);
    L43:
        N((r15.c * ((long) r13)) + ((long) r14));
        return g.b.c(Unit.a);
    L40:
        r11 = null;
        goto L41
    L46:
        return g.b.c(Unit.a);
    L47:
        r15.b();
        return g.b.c(Unit.a);
    L7:
        if (r12 == false) goto L3;
        return g.b.a(W());
    L11:
        r15 = r0;
        goto L12
    }

    private final Object g1(E r3, boolean r4) {
        if (this.o != BufferOverflow.DROP_LATEST) goto L6;
        return e1(r3, r4);
    L6:
        return f1(r3);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.o
    @Nullable
    public Object G(E r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return c1(this, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected void G0(@NotNull kotlinx.coroutines.selects.k<?> r2, @Nullable Object r3) {
        Object r4 = r(r3);
        if ((r4 instanceof g.c) == true) goto L8;
        Unit r5 = (Unit) r4;
        Object r6 = Unit.a;
    L5:
        r2.c(r6);
        return;
    L8:
        if ((r4 instanceof g.a) == false) goto L11;
        g.e(r4);
        r6 = BufferedChannelKt.z();
        goto L5
    L11:
        throw new IllegalStateException("unreachable".toString());
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @Nullable
    public Object M0(E r1, @NotNull kotlin.coroutines.c<? super Boolean> r2) {
        return d1(this, r1, r2);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean Q0() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected boolean i0() {
        if (this.o != BufferOverflow.DROP_OLDEST) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.o
    @NotNull
    public Object r(E r2) {
        return g1(r2, false);
    }
}
