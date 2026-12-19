package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
@SourceDebugExtension
public class LockFreeLinkedListNode {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater b = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater c = null;

    @Volatile
    @Nullable
    private volatile Object _next;

    @Volatile
    @Nullable
    private volatile Object _prev;

    @Volatile
    @Nullable
    private volatile Object _removedRef;

    @PublishedApi
    public static abstract class a extends b<LockFreeLinkedListNode> {

        @JvmField
        @NotNull
        public final LockFreeLinkedListNode b;

        @JvmField
        @Nullable
        public LockFreeLinkedListNode c;

        public a(@NotNull LockFreeLinkedListNode r1) {
            this.b = r1;
        }

        @Override // kotlinx.coroutines.internal.b
        public /* bridge */ /* synthetic */ void b(LockFreeLinkedListNode r1, Object r2) {
            e(r1, r2);
        }

        public void e(@NotNull LockFreeLinkedListNode r3, @Nullable Object r4) {
            if (r4 != null) goto L4;
            boolean r5 = true;
        L5:
            if (r5 == false) goto L7;
            LockFreeLinkedListNode r0 = this.b;
        L8:
            if (r0 != null) goto L10;
            return;
        L10:
            if (androidx.concurrent.futures.a.a(LockFreeLinkedListNode.d(), r3, this, r0) == false) goto L15;
            if (r5 == false) goto L16;
            LockFreeLinkedListNode r6 = this.b;
            LockFreeLinkedListNode r7 = this.c;
            Intrinsics.e(r7);
            LockFreeLinkedListNode.c(r6, r7);
            return;
        L16:
            return;
        L15:
            return;
        L7:
            r0 = this.c;
            goto L8
        L4:
            r5 = false;
            goto L5
        }
    }

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
        b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
        c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    }

    public LockFreeLinkedListNode() {
        this._next = this;
        this._prev = this;
    }

    public static final /* synthetic */ void c(LockFreeLinkedListNode r0, LockFreeLinkedListNode r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater d() {
        return a;
    }

    private final LockFreeLinkedListNode f(w r9) {
    L2:
        LockFreeLinkedListNode r0 = (LockFreeLinkedListNode) b.get(this);
        LockFreeLinkedListNode r2 = r0;
    L3:
        LockFreeLinkedListNode r3 = null;
    L4:
        AtomicReferenceFieldUpdater r4 = a;
        Object r5 = r4.get(r2);
        if (r5 == this) goto L6;
        if (l() == true) goto L14;
        if (r5 == r9) goto L16;
        if ((r5 instanceof w) == true) goto L19;
        if ((r5 instanceof x) == true) goto L22;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        r3 = r2;
        r2 = (LockFreeLinkedListNode) r5;
        goto L4
    L22:
        if (r3 != null) goto L24;
        r2 = (LockFreeLinkedListNode) b.get(r2);
        goto L4
    L24:
        if (androidx.concurrent.futures.a.a(r4, r3, r2, ((x) r5).a) == false) goto L2;
        r2 = r3;
        goto L3
    L19:
        ((w) r5).a(r2);
        goto L2
    L16:
        return r2;
    L14:
        return null;
    L6:
        if (r0 == r2) goto L7;
        if (androidx.concurrent.futures.a.a(b, this, r0, r2) == false) goto L2;
        return r2;
    L7:
        return r2;
    }

    private final LockFreeLinkedListNode g(LockFreeLinkedListNode r2) {
    L3:
        if (r2.l() == false) goto L4;
        r2 = (LockFreeLinkedListNode) b.get(r2);
        goto L3
    L4:
        return r2;
    }

    private final void h(LockFreeLinkedListNode r4) {
        AtomicReferenceFieldUpdater r0 = b;
    L3:
        LockFreeLinkedListNode r1 = (LockFreeLinkedListNode) r0.get(r4);
        if (i() != r4) goto L5;
        if (androidx.concurrent.futures.a.a(b, r4, r1, this) == false) goto L3;
        if (l() == false) goto L15;
        r4.f(null);
        return;
    L15:
        return;
    }

    private final x o() {
        AtomicReferenceFieldUpdater r0 = c;
        x r1 = (x) r0.get(this);
        if (r1 != null) goto L6;
        x r2 = new x(this);
        r0.lazySet(this, r2);
        return r2;
    L6:
        return r1;
    }

    public final boolean e(@NotNull LockFreeLinkedListNode r2) {
        b.lazySet(r2, this);
        a.lazySet(r2, this);
    L4:
        if (i() != this) goto L5;
        if (androidx.concurrent.futures.a.a(a, this, this, r2) == false) goto L4;
        r2.h(this);
        return true;
    L5:
        return false;
    }

    @NotNull
    public final Object i() {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        Object r1 = r0.get(this);
        if ((r1 instanceof w) == false) goto L5;
        ((w) r1).a(this);
        goto L3
    L5:
        return r1;
    }

    @NotNull
    public final LockFreeLinkedListNode j() {
        return p.b(i());
    }

    @NotNull
    public final LockFreeLinkedListNode k() {
        LockFreeLinkedListNode r0 = f(null);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return g((LockFreeLinkedListNode) b.get(this));
    }

    public boolean l() {
        return i() instanceof x;
    }

    public boolean m() {
        if (n() != null) goto L5;
        return true;
    L5:
        return false;
    }

    @PublishedApi
    @Nullable
    public final LockFreeLinkedListNode n() {
    L2:
        Object r0 = i();
        if ((r0 instanceof x) == true) goto L5;
        if (r0 == this) goto L8;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode r1 = (LockFreeLinkedListNode) r0;
        x r2 = r1.o();
        if (androidx.concurrent.futures.a.a(a, this, r0, r2) == false) goto L2;
        r1.f(null);
        return null;
    L8:
        return (LockFreeLinkedListNode) r0;
    L5:
        return ((x) r0).a;
    }

    @PublishedApi
    public final int p(@NotNull LockFreeLinkedListNode r2, @NotNull LockFreeLinkedListNode r3, @NotNull a r4) {
        b.lazySet(r2, this);
        AtomicReferenceFieldUpdater r0 = a;
        r0.lazySet(r2, r3);
        r4.c = r3;
        if (androidx.concurrent.futures.a.a(r0, this, r3, r4) == true) goto L7;
        return 0;
    L7:
        if (r4.a(this) != null) goto L9;
        return 1;
    L9:
        return 2;
    }

    @NotNull
    public String toString() {
        return new AnonymousClass1(this) + '@' + kotlinx.coroutines.i0.b(this);
    }
}
