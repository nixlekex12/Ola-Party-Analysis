package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
@InternalSerializationApi
public final class f<E> extends v<E, List<? extends E>, ArrayList<E>> {

    @NotNull
    private final kotlinx.serialization.descriptors.f b;

    public f(@NotNull kotlinx.serialization.c<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        super(r2);
        this.b = new e(r2.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object a() {
        return q();
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int b(Object r1) {
        return r((ArrayList) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void c(Object r1, int r2) {
        s((ArrayList) r1, r2);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.b;
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return u((List) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object l(Object r1) {
        return v((ArrayList) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.u
    public /* bridge */ /* synthetic */ void n(Object r1, int r2, Object r3) {
        t((ArrayList) r1, r2, r3);
    }

    @NotNull
    protected ArrayList<E> q() {
        return new ArrayList();
    }

    protected int r(@NotNull ArrayList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size();
    }

    protected void s(@NotNull ArrayList<E> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.ensureCapacity(r3);
    }

    protected void t(@NotNull ArrayList<E> r2, int r3, E r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.add(r3, r4);
    }

    @NotNull
    protected ArrayList<E> u(@NotNull List<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof ArrayList) == false) goto L5;
        ArrayList<E> r0 = (ArrayList) r2;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new ArrayList(r2);
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    protected List<E> v(@NotNull ArrayList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2;
    }
}
