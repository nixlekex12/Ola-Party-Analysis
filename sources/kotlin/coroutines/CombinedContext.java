package kotlin.coroutines;

import java.io.Serializable;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@SourceDebugExtension
public final class CombinedContext implements CoroutineContext, Serializable {

    @NotNull
    private final CoroutineContext.Element element;

    @NotNull
    private final CoroutineContext left;

    @SourceDebugExtension
    private static final class Serialized implements Serializable {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 0;

        @NotNull
        private final CoroutineContext[] elements;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public Serialized(@NotNull CoroutineContext[] r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            this.elements = r2;
        }

        private final Object readResolve() {
            CoroutineContext[] r0 = this.elements;
            CoroutineContext r1 = EmptyCoroutineContext.INSTANCE;
            int r2 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            r1 = r1.plus(r0[r3]);
            r3 = r3 + 1;
            goto L3
        L5:
            return r1;
        }

        @NotNull
        public final CoroutineContext[] getElements() {
            return this.elements;
        }
    }

    public CombinedContext(@NotNull CoroutineContext r2, @NotNull CoroutineContext.Element r3) {
        Intrinsics.checkNotNullParameter(r2, "left");
        Intrinsics.checkNotNullParameter(r3, "element");
        this.left = r2;
        this.element = r3;
    }

    private final boolean contains(CoroutineContext.Element r2) {
        return Intrinsics.c(get(r2.getKey()), r2);
    }

    private final boolean containsAll(CombinedContext r2) {
    L3:
        if (contains(r2.element) == false) goto L4;
        CoroutineContext r3 = r2.left;
        if ((r3 instanceof CombinedContext) == false) goto L9;
        r2 = (CombinedContext) r3;
        goto L3
    L9:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
        return contains((CoroutineContext.Element) r3);
    L4:
        return false;
    }

    private final int size() {
        int r0 = 2;
        CombinedContext r1 = this;
    L3:
        CoroutineContext r2 = r1.left;
        if ((r2 instanceof CombinedContext) == false) goto L6;
        r1 = (CombinedContext) r2;
    L7:
        if (r1 == null) goto L8;
        r0 = r0 + 1;
        goto L3
    L8:
        return r0;
    L6:
        r1 = null;
        goto L7
    }

    private final Object writeReplace() {
        int r0 = size();
        final CoroutineContext[] r1 = new CoroutineContext[r0];
        final Ref$IntRef r2 = new Ref$IntRef();
        fold(Unit.a, new C40731(r1, r2));
        if (r2.element != r0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L10;
        return new Serialized(r1);
    L10:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        r3 = false;
        goto L6
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L4;
    L11:
        return true;
    L4:
        if ((r3 instanceof CombinedContext) == false) goto L10;
        CombinedContext r4 = (CombinedContext) r3;
        if (r4.size() != size()) goto L10;
        if (r4.containsAll(this) == true) goto L11;
    L10:
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r2, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> r3) {
        Intrinsics.checkNotNullParameter(r3, "operation");
        return r3.invoke((Object) this.left.fold(r2, r3), this.element);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a<E> r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        CombinedContext r0 = this;
    L3:
        E r1 = (E) r0.element.get(r3);
        if (r1 != null) goto L5;
        CoroutineContext r2 = r0.left;
        if ((r2 instanceof CombinedContext) == false) goto L10;
        r0 = (CombinedContext) r2;
        goto L3
    L10:
        return (E) r2.get(r3);
    L5:
        return r1;
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        if (this.element.get(r3) != null) goto L5;
        CoroutineContext r4 = this.left.minusKey(r3);
        if (r4 != this.left) goto L10;
        return this;
    L10:
        if (r4 != EmptyCoroutineContext.INSTANCE) goto L13;
        return this.element;
    L13:
        return new CombinedContext(r4, this.element);
    L5:
        return this.left;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext r1) {
        return CoroutineContext.DefaultImpls.a(this, r1);
    }

    @NotNull
    public String toString() {
        return '[' + ((String) fold("", AnonymousClass1.INSTANCE)) + ']';
    }
}
