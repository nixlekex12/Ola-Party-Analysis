package kotlinx.serialization.internal;

import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class k0<E> extends v<E, Set<? extends E>, HashSet<E>> {

    @NotNull
    private final kotlinx.serialization.descriptors.f b;

    public k0(@NotNull kotlinx.serialization.c<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "eSerializer");
        super(r2);
        this.b = new j0(r2.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object a() {
        return q();
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int b(Object r1) {
        return r((HashSet) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void c(Object r1, int r2) {
        s((HashSet) r1, r2);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.b;
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return u((Set) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object l(Object r1) {
        return v((HashSet) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.u
    public /* bridge */ /* synthetic */ void n(Object r1, int r2, Object r3) {
        t((HashSet) r1, r2, r3);
    }

    @NotNull
    protected HashSet<E> q() {
        return new HashSet();
    }

    protected int r(@NotNull HashSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size();
    }

    protected void s(@NotNull HashSet<E> r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
    }

    protected void t(@NotNull HashSet<E> r1, int r2, E r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.add(r3);
    }

    @NotNull
    protected HashSet<E> u(@NotNull Set<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof HashSet) == false) goto L5;
        HashSet<E> r0 = (HashSet) r2;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new HashSet(r2);
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    protected Set<E> v(@NotNull HashSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2;
    }
}
