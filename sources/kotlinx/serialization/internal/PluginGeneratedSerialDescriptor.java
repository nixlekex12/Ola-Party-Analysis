package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public class PluginGeneratedSerialDescriptor implements kotlinx.serialization.descriptors.f, n {

    @NotNull
    private final String a;

    @Nullable
    private final g0<?> b;
    private final int c;
    private int d;

    @NotNull
    private final String[] e;

    @NotNull
    private final List<Annotation>[] f;

    @Nullable
    private List<Annotation> g;

    @NotNull
    private final boolean[] h;

    @NotNull
    private Map<String, Integer> i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    public PluginGeneratedSerialDescriptor(@NotNull String r2, @Nullable g0<?> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "serialName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = -1;
        String[] r5 = new String[r4];
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r5[r6] = "[UNINITIALIZED]";
        r6 = r6 + 1;
        goto L3
    L5:
        this.e = r5;
        int r7 = this.c;
        this.f = new List[r7];
        this.h = new boolean[r7];
        this.i = kotlin.collections.j0.h();
        LazyThreadSafetyMode r8 = LazyThreadSafetyMode.PUBLICATION;
        this.j = kotlin.k.a(r8, new PluginGeneratedSerialDescriptor$childSerializers$2(this));
        this.k = kotlin.k.a(r8, new PluginGeneratedSerialDescriptor$typeParameterDescriptors$2(this));
        this.l = kotlin.k.a(r8, new PluginGeneratedSerialDescriptor$_hashCode$2(this));
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String r1, g0 r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ g0 k(PluginGeneratedSerialDescriptor r0) {
        return r0.b;
    }

    public static /* synthetic */ void m(PluginGeneratedSerialDescriptor r0, String r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.l(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
    }

    private final Map<String, Integer> n() {
        HashMap r0 = new HashMap();
        int r1 = this.e.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        Integer r3 = Integer.valueOf(r2);
        r0.put(this.e[r2], r3);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private final kotlinx.serialization.c<?>[] o() {
        return (kotlinx.serialization.c[]) this.j.getValue();
    }

    private final int q() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.internal.n
    @NotNull
    public Set<String> a() {
        return this.i.keySet();
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return kotlinx.serialization.descriptors.f.a.c(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Integer r3 = this.i.get(r2);
        if (r3 != null) goto L7;
        return -3;
    L7:
        return r3.intValue();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.f d(int r2) {
        return o()[r2].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.h e() {
        return kotlinx.serialization.descriptors.i.a.a;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof PluginGeneratedSerialDescriptor) == true) goto L8;
    L7:
        return false;
    L8:
        kotlinx.serialization.descriptors.f r3 = (kotlinx.serialization.descriptors.f) r7;
        if (Intrinsics.c(i(), r3.i()) == false) goto L7;
        if (Arrays.equals(p(), ((PluginGeneratedSerialDescriptor) r7).p()) == false) goto L7;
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
    public final int f() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String g(int r2) {
        return this.e[r2];
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> getAnnotations() {
        List<Annotation> r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return kotlin.collections.r.m();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> h(int r2) {
        List<Annotation> r3 = this.f[r2];
        if (r3 == null) goto L5;
        return r3;
    L5:
        return kotlin.collections.r.m();
    }

    public int hashCode() {
        return q();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return kotlinx.serialization.descriptors.f.a.b(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean j(int r2) {
        return this.h[r2];
    }

    public final void l(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        String[] r0 = this.e;
        int r1 = this.d + 1;
        this.d = r1;
        r0[r1] = r3;
        this.h[r1] = r4;
        this.f[r1] = null;
        if (r1 != (this.c - 1)) goto L6;
        this.i = n();
        return;
    }

    @NotNull
    public final kotlinx.serialization.descriptors.f[] p() {
        return (kotlinx.serialization.descriptors.f[]) this.k.getValue();
    }

    public final void r(@NotNull Annotation r4) {
        Intrinsics.checkNotNullParameter(r4, "annotation");
        List<Annotation> r0 = this.f[this.d];
        if (r0 != null) goto L5;
        r0 = new ArrayList(1);
        this.f[this.d] = r0;
    L5:
        r0.add(r4);
    }

    @NotNull
    public String toString() {
        return kotlin.collections.r.r0(kotlin.ranges.l.o(0, this.c), ", ", i() + '(', ")", 0, null, new AnonymousClass1(this), 24, null);
    }
}
