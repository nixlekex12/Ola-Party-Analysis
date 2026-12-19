package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.o;
import kotlin.ranges.l;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SerialDescriptorImpl implements f, n {

    @NotNull
    private final String a;

    @NotNull
    private final h b;
    private final int c;

    @NotNull
    private final List<Annotation> d;

    @NotNull
    private final Set<String> e;

    @NotNull
    private final String[] f;

    @NotNull
    private final f[] g;

    @NotNull
    private final List<Annotation>[] h;

    @NotNull
    private final boolean[] i;

    @NotNull
    private final Map<String, Integer> j;

    @NotNull
    private final f[] k;

    @NotNull
    private final j l;

    public SerialDescriptorImpl(@NotNull String r2, @NotNull h r3, int r4, @NotNull List<? extends f> r5, @NotNull a r6) {
        Intrinsics.checkNotNullParameter(r2, "serialName");
        Intrinsics.checkNotNullParameter(r3, "kind");
        Intrinsics.checkNotNullParameter(r5, "typeParameters");
        Intrinsics.checkNotNullParameter(r6, "builder");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6.c();
        this.e = r.S0(r6.f());
        Object[] r7 = r6.f().toArray(new String[0]);
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] r8 = (String[]) r7;
        this.f = r8;
        this.g = j1.b(r6.e());
        Object[] r9 = r6.d().toArray(new List[0]);
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.h = (List[]) r9;
        this.i = r.P0(r6.g());
        Iterable r10 = kotlin.collections.j.o0(r8);
        ArrayList r11 = new ArrayList(r.w(r10, 10));
        Iterator r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        IndexedValue r13 = (IndexedValue) r12.next();
        r11.add(o.a(r13.b(), Integer.valueOf(r13.a())));
        goto L4
    L6:
        this.j = j0.t(r11);
        this.k = j1.b(r5);
        this.l = k.b(new SerialDescriptorImpl$_hashCode$2(this));
    }

    public static final /* synthetic */ f[] k(SerialDescriptorImpl r0) {
        return r0.k;
    }

    private final int l() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.internal.n
    @NotNull
    public Set<String> a() {
        return this.e;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return f.a.c(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Integer r3 = this.j.get(r2);
        if (r3 != null) goto L7;
        return -3;
    L7:
        return r3.intValue();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public f d(int r2) {
        return this.g[r2];
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public h e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof SerialDescriptorImpl) == true) goto L8;
    L7:
        return false;
    L8:
        f r3 = (f) r7;
        if (Intrinsics.c(i(), r3.i()) == false) goto L7;
        if (Arrays.equals(this.k, ((SerialDescriptorImpl) r7).k) == false) goto L7;
        if (f() != r3.f()) goto L7;
        int r8 = f();
        int r2 = 0;
    L18:
        if (r2 >= r8) goto L31;
        if (Intrinsics.c(d(r2).i(), r3.d(r2).i()) == false) goto L7;
        if (Intrinsics.c(d(r2).e(), r3.d(r2).e()) == false) goto L7;
        r2 = r2 + 1;
        goto L18
    L31:
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int f() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String g(int r2) {
        return this.f[r2];
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.d;
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> h(int r2) {
        return this.h[r2];
    }

    public int hashCode() {
        return l();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return f.a.b(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean j(int r2) {
        return this.i[r2];
    }

    @NotNull
    public String toString() {
        return r.r0(l.o(0, f()), ", ", i() + '(', ")", 0, null, new AnonymousClass1(this), 24, null);
    }
}
