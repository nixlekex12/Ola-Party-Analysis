package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BroadcastChannelImpl<E> extends BufferedChannel<E> implements kotlinx.coroutines.channels.b<E> {
    private final int n;

    @NotNull
    private final ReentrantLock o;

    @NotNull
    private List<? extends BufferedChannel<E>> p;

    @Nullable
    private Object q;

    @NotNull
    private final HashMap<kotlinx.coroutines.selects.k<?>, Object> r;

    @SourceDebugExtension
    private final class a extends BufferedChannel<E> {
        final /* synthetic */ BroadcastChannelImpl<E> n;

        /* JADX WARN: Multi-variable type inference failed */
        public a(BroadcastChannelImpl r3) {
            this.n = r3;
            super(r3.f1(), null, 2, 0 == true ? 1 : 0);
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        public /* bridge */ /* synthetic */ boolean F(Throwable r1) {
            return c1(r1);
        }

        public boolean c1(@Nullable Throwable r3) {
            ReentrantLock r0 = BroadcastChannelImpl.c1(this.n);
            BroadcastChannelImpl<E> r1 = this.n;
            r0.lock();
            BroadcastChannelImpl.e1(r1, this);     // Catch: Throwable -> L6
            boolean r4 = super.F(r3);     // Catch: Throwable -> L6
            r0.unlock();
            return r4;
        L6:
            th = move-exception;
            r0.unlock();
            throw th;
        }
    }

    private final class b extends k<E> {
        final /* synthetic */ BroadcastChannelImpl<E> p;

        public b(BroadcastChannelImpl r7) {
            this.p = r7;
            int r1 = 1;
            super(r1, BufferOverflow.DROP_OLDEST, null, 4, null);
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        public /* bridge */ /* synthetic */ boolean F(Throwable r1) {
            return h1(r1);
        }

        public boolean h1(@Nullable Throwable r2) {
            BroadcastChannelImpl.e1(this.p, this);
            return super.F(r2);
        }
    }

    public static final /* synthetic */ ReentrantLock c1(BroadcastChannelImpl r0) {
        return r0.o;
    }

    public static final /* synthetic */ HashMap d1(BroadcastChannelImpl r0) {
        return r0.r;
    }

    public static final /* synthetic */ void e1(BroadcastChannelImpl r0, ReceiveChannel r1) {
        r0.h1(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h1(ReceiveChannel<? extends E> r6) {
        ReentrantLock r0 = this.o;
        r0.lock();
        List<? extends BufferedChannel<E>> r1 = this.p;     // Catch: Throwable -> L15
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L15
        Iterator<T> r3 = r1.iterator();     // Catch: Throwable -> L15
    L5:
        if (r3.hasNext() == false) goto L12;
        Object r4 = r3.next();     // Catch: Throwable -> L15
        if (((BufferedChannel) r4) == r6) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L5;
        r2.add(r4);     // Catch: Throwable -> L15
        goto L5
    L9:
        r5 = false;
        goto L10
    L12:
        this.p = r2;     // Catch: Throwable -> L15
        Unit r7 = Unit.a;     // Catch: Throwable -> L15
        r0.unlock();
        return;
    L15:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.o
    public boolean E(@Nullable Throwable r6) {
        ReentrantLock r0 = this.o;
        r0.lock();
        Iterator<T> r1 = this.p.iterator();     // Catch: Throwable -> L16
    L5:
        if (r1.hasNext() == false) goto L7;
        ((BufferedChannel) r1.next()).E(r6);     // Catch: Throwable -> L16
        goto L5
    L7:
        List<? extends BufferedChannel<E>> r2 = this.p;     // Catch: Throwable -> L16
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L16
        Iterator<T> r4 = r2.iterator();     // Catch: Throwable -> L16
    L9:
        if (r4.hasNext() == false) goto L13;
        Object r5 = r4.next();     // Catch: Throwable -> L16
        if (((BufferedChannel) r5).Y() == false) goto L9;
        r3.add(r5);     // Catch: Throwable -> L16
        goto L9
    L13:
        this.p = r3;     // Catch: Throwable -> L16
        boolean r7 = super.E(r6);     // Catch: Throwable -> L16
        r0.unlock();
        return r7;
    L16:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean F(@Nullable Throwable r4) {
        ReentrantLock r0 = this.o;
        r0.lock();
        Iterator<T> r1 = this.p.iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L7;
        ((BufferedChannel) r1.next()).F(r4);     // Catch: Throwable -> L10
        goto L5
    L7:
        this.q = c.a();     // Catch: Throwable -> L10
        boolean r5 = super.F(r4);     // Catch: Throwable -> L10
        r0.unlock();
        return r5;
    L10:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0078 -> B:28:0x007b). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.o
    @Nullable
    public Object G(E r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof BroadcastChannelImpl$send$1) == false) goto L7;
        BroadcastChannelImpl$send$1 r0 = (BroadcastChannelImpl$send$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Iterator r10 = (Iterator) r0.L$2;
        Object r4 = r0.L$1;
        BroadcastChannelImpl<E> r5 = (BroadcastChannelImpl) r0.L$0;
        kotlin.n.b(r9);
    L29:
        if (((Boolean) r9).booleanValue() == false) goto L31;
    L35:
        Object r11 = r4;
    L23:
        if (r10.hasNext() == false) goto L37;
        BufferedChannel r6 = (BufferedChannel) r10.next();
        r0.L$0 = r5;
        r0.L$1 = r11;
        r0.L$2 = r10;
        r0.label = 1;
        Object r12 = r6.M0(r11, r0);
        if (r12 != r2) goto L27;
        return r2;
    L27:
        r4 = r11;
        r9 = r12;
        goto L29
    L37:
        return Unit.a;
    L31:
        if (r5.g0() == false) goto L35;
        throw r5.W();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r9);
        ReentrantLock r13 = this.o;
        r13.lock();
    L40:
        th = move-exception;
        r13.unlock();
        throw th;
    L16:
        if (g0() == true) goto L39;
        if (this.n != (-1)) goto L20;
        this.q = r7;     // Catch: Throwable -> L40
    L20:
        List<? extends BufferedChannel<E>> r14 = this.p;     // Catch: Throwable -> L40
        r13.unlock();
        r5 = this;
        r11 = r7;
        r10 = r14.iterator();
        goto L23
    L39:
        throw W();     // Catch: Throwable -> L40
    L7:
        r0 = new BroadcastChannelImpl$send$1(this, r8);
        goto L8
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected void G0(@NotNull kotlinx.coroutines.selects.k<?> r8, @Nullable Object r9) {
        ReentrantLock r0 = this.o;
        r0.lock();
        Object r1 = this.r.remove(r8);     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        r8.c(r1);     // Catch: Throwable -> L11
        r0.unlock();
        return;
    L8:
        Unit r2 = Unit.a;     // Catch: Throwable -> L11
        r0.unlock();
        kotlinx.coroutines.g.d(h0.a(r8.getContext()), null, CoroutineStart.UNDISPATCHED, new BroadcastChannelImpl$registerSelectForSend$2(this, r9, r8, null), 1, null);
        return;
    L11:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    public final int f1() {
        return this.n;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean g0() {
        ReentrantLock r0 = this.o;
        r0.lock();
        boolean r1 = super.g0();     // Catch: Throwable -> L6
        r0.unlock();
        return r1;
    L6:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    public final E g1() {
        ReentrantLock r0 = this.o;
        r0.lock();
    L16:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (g0() == false) goto L10;
        Throwable r1 = T();     // Catch: Throwable -> L16
        if (r1 == null) goto L8;
        throw r1;     // Catch: Throwable -> L16
    L8:
        throw new IllegalStateException("This broadcast channel is closed");     // Catch: Throwable -> L16
    L10:
        if (this.q == c.a()) goto L15;
        E r2 = (E) this.q;
        r0.unlock();
        return r2;
    L15:
        throw new IllegalStateException("No value".toString());     // Catch: Throwable -> L16
    }

    @Override // kotlinx.coroutines.channels.b
    @NotNull
    public ReceiveChannel<E> l() {
        ReentrantLock r0 = this.o;
        r0.lock();
    L20:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (this.n != (-1)) goto L6;
        a r1 = new b(this);     // Catch: Throwable -> L20
    L8:
        if (g0() == false) goto L15;
        if (this.q != c.a()) goto L15;
        o r2 = (BufferedChannel) r1;
        r2.E(T());     // Catch: Throwable -> L20
        r0.unlock();
        return r1;
    L15:
        if (this.q == c.a()) goto L17;
        o r3 = (BufferedChannel) r1;
        r3.r(g1());     // Catch: Throwable -> L20
    L17:
        this.p = r.B0(this.p, r1);     // Catch: Throwable -> L20
        r0.unlock();
        return r1;
    L6:
        r1 = new a(this);     // Catch: Throwable -> L20
        goto L8
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.o
    @NotNull
    public Object r(E r5) {
        ReentrantLock r0 = this.o;
        r0.lock();
    L33:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (g0() == false) goto L8;
        Object r6 = super.r(r5);     // Catch: Throwable -> L33
        r0.unlock();
        return r6;
    L8:
        List<? extends BufferedChannel<E>> r1 = this.p;     // Catch: Throwable -> L33
        boolean r3 = false;
        if ((r1 instanceof Collection) == true) goto L11;
    L13:
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L33
    L15:
        if (r2.hasNext() == false) goto L19;
        if (((BufferedChannel) r2.next()).Q0() == false) goto L15;
        r3 = true;
    L19:
        if (r3 == false) goto L24;
        Object r7 = g.b.b();     // Catch: Throwable -> L33
        r0.unlock();
        return r7;
    L24:
        if (this.n != (-1)) goto L26;
        this.q = r5;     // Catch: Throwable -> L33
    L26:
        Iterator<T> r4 = this.p.iterator();     // Catch: Throwable -> L33
    L28:
        if (r4.hasNext() == false) goto L30;
        ((BufferedChannel) r4.next()).r(r5);     // Catch: Throwable -> L33
        goto L28
    L30:
        Object r8 = g.b.c(Unit.a);     // Catch: Throwable -> L33
        r0.unlock();
        return r8;
    L11:
        if (r1.isEmpty() == false) goto L13;
        goto L13
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.q == c.a()) goto L5;
        String r1 = "CONFLATED_ELEMENT=" + this.q + "; ";
    L6:
        r0.append(r1);
        r0.append("BROADCAST=<");
        r0.append(super.toString());
        r0.append(">; SUBSCRIBERS=");
        r0.append(r.r0(this.p, ";", "<", ">", 0, null, null, 56, null));
        return r0.toString();
    L5:
        r1 = "";
        goto L6
    }
}
