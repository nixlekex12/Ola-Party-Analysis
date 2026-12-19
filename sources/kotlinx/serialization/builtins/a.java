package kotlinx.serialization.builtins;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.b0;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.p;
import kotlin.t;
import kotlin.u;
import kotlin.w;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.c;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.internal.g2;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.h2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.j2;
import kotlinx.serialization.internal.k;
import kotlinx.serialization.internal.k2;
import kotlinx.serialization.internal.l;
import kotlinx.serialization.internal.m2;
import kotlinx.serialization.internal.n2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.o2;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.q;
import kotlinx.serialization.internal.r;
import kotlinx.serialization.internal.s1;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x1;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.y1;
import kotlinx.serialization.internal.z;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {
    @NotNull
    public static final c<Byte> A(@NotNull m r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return l.a;
    }

    @NotNull
    public static final c<Character> B(@NotNull n r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r.a;
    }

    @NotNull
    public static final c<Double> C(@NotNull kotlin.jvm.internal.r r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return a0.a;
    }

    @NotNull
    public static final c<Float> D(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return f0.a;
    }

    @NotNull
    public static final c<Integer> E(@NotNull v r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return p0.a;
    }

    @NotNull
    public static final c<Long> F(@NotNull x r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return z0.a;
    }

    @NotNull
    public static final c<Short> G(@NotNull b0 r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return y1.a;
    }

    @NotNull
    public static final c<String> H(@NotNull d0 r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return z1.a;
    }

    @NotNull
    public static final c<kotlin.time.a> I(@NotNull kotlin.time.a.C2795a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlinx.serialization.internal.b0.a;
    }

    @ExperimentalSerializationApi
    @NotNull
    public static final <T, E extends T> c<E[]> a(@NotNull kotlin.reflect.c<T> r1, @NotNull c<E> r2) {
        Intrinsics.checkNotNullParameter(r1, "kClass");
        Intrinsics.checkNotNullParameter(r2, "elementSerializer");
        return new s1(r1, r2);
    }

    @NotNull
    public static final c<boolean[]> b() {
        return h.c;
    }

    @NotNull
    public static final c<byte[]> c() {
        return k.c;
    }

    @NotNull
    public static final c<char[]> d() {
        return q.c;
    }

    @NotNull
    public static final c<double[]> e() {
        return z.c;
    }

    @NotNull
    public static final c<float[]> f() {
        return e0.c;
    }

    @NotNull
    public static final c<int[]> g() {
        return o0.c;
    }

    @NotNull
    public static final <T> c<List<T>> h(@NotNull c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "elementSerializer");
        return new f(r1);
    }

    @NotNull
    public static final c<long[]> i() {
        return y0.c;
    }

    @NotNull
    public static final <K, V> c<Map.Entry<K, V>> j(@NotNull c<K> r1, @NotNull c<V> r2) {
        Intrinsics.checkNotNullParameter(r1, "keySerializer");
        Intrinsics.checkNotNullParameter(r2, "valueSerializer");
        return new MapEntrySerializer(r1, r2);
    }

    @NotNull
    public static final <K, V> c<Map<K, V>> k(@NotNull c<K> r1, @NotNull c<V> r2) {
        Intrinsics.checkNotNullParameter(r1, "keySerializer");
        Intrinsics.checkNotNullParameter(r2, "valueSerializer");
        return new t0(r1, r2);
    }

    @NotNull
    public static final <K, V> c<Pair<K, V>> l(@NotNull c<K> r1, @NotNull c<V> r2) {
        Intrinsics.checkNotNullParameter(r1, "keySerializer");
        Intrinsics.checkNotNullParameter(r2, "valueSerializer");
        return new PairSerializer(r1, r2);
    }

    @NotNull
    public static final <T> c<Set<T>> m(@NotNull c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "elementSerializer");
        return new v0(r1);
    }

    @NotNull
    public static final c<short[]> n() {
        return x1.c;
    }

    @NotNull
    public static final <A, B, C> c<Triple<A, B, C>> o(@NotNull c<A> r1, @NotNull c<B> r2, @NotNull c<C> r3) {
        Intrinsics.checkNotNullParameter(r1, "aSerializer");
        Intrinsics.checkNotNullParameter(r2, "bSerializer");
        Intrinsics.checkNotNullParameter(r3, "cSerializer");
        return new TripleSerializer(r1, r2, r3);
    }

    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final c<kotlin.q> p() {
        return d2.c;
    }

    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final c<kotlin.s> q() {
        return g2.c;
    }

    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final c<u> r() {
        return j2.c;
    }

    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final c<kotlin.x> s() {
        return m2.c;
    }

    @NotNull
    public static final <T> c<T> t(@NotNull c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.getDescriptor().b() == false) goto L6;
        return r1;
    L6:
        return new f1(r1);
    }

    @NotNull
    public static final c<p> u(@NotNull p.a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return e2.a;
    }

    @NotNull
    public static final c<kotlin.r> v(@NotNull kotlin.r.a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return h2.a;
    }

    @NotNull
    public static final c<t> w(@NotNull t.a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return k2.a;
    }

    @NotNull
    public static final c<w> x(@NotNull w.a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return n2.a;
    }

    @NotNull
    public static final c<Unit> y(@NotNull Unit r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return o2.b;
    }

    @NotNull
    public static final c<Boolean> z(@NotNull kotlin.jvm.internal.l r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return i.a;
    }
}
