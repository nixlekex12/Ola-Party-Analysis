package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class s1<ElementKlass, Element extends ElementKlass> extends u<Element, Element[], ArrayList<Element>> {

    @NotNull
    private final kotlin.reflect.c<ElementKlass> b;

    @NotNull
    private final kotlinx.serialization.descriptors.f c;

    public s1(@NotNull kotlin.reflect.c<ElementKlass> r2, @NotNull kotlinx.serialization.c<Element> r3) {
        Intrinsics.checkNotNullParameter(r2, "kClass");
        Intrinsics.checkNotNullParameter(r3, "eSerializer");
        super(r3, null);
        this.b = r2;
        this.c = new d(r3.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object a() {
        return o();
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int b(Object r1) {
        return p((ArrayList) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void c(Object r1, int r2) {
        q((ArrayList) r1, r2);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Iterator d(Object r1) {
        return r((Object[]) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return s((Object[]) r1);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.c;
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return u((Object[]) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object l(Object r1) {
        return v((ArrayList) r1);
    }

    @Override // kotlinx.serialization.internal.u
    public /* bridge */ /* synthetic */ void n(Object r1, int r2, Object r3) {
        t((ArrayList) r1, r2, r3);
    }

    @NotNull
    protected ArrayList<Element> o() {
        return new ArrayList();
    }

    protected int p(@NotNull ArrayList<Element> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size();
    }

    protected void q(@NotNull ArrayList<Element> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.ensureCapacity(r3);
    }

    @NotNull
    protected Iterator<Element> r(@NotNull Element[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.jvm.internal.h.a(r2);
    }

    protected int s(@NotNull Element[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.length;
    }

    protected void t(@NotNull ArrayList<Element> r2, int r3, Element r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.add(r3, r4);
    }

    @NotNull
    protected ArrayList<Element> u(@NotNull Element[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new ArrayList(kotlin.collections.j.d(r2));
    }

    @NotNull
    protected Element[] v(@NotNull ArrayList<Element> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return (Element[]) i1.n(r2, this.b);
    }
}
