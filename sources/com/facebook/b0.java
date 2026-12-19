package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b0 extends AbstractList<GraphRequest> {

    @NotNull
    public static final b h = null;

    @NotNull
    private static final AtomicInteger i = null;

    @Nullable
    private Handler a;
    private int b;

    @NotNull
    private final String c;

    @NotNull
    private List<GraphRequest> d;

    @NotNull
    private List<a> f;

    @Nullable
    private String g;

    @Metadata
    public interface a {
        void a(@NotNull b0 r1);
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface c extends a {
        void b(@NotNull b0 r1, long r2, long r4);
    }

    static {
        h = new b(null);
        i = new AtomicInteger();
    }

    public b0(@NotNull Collection<GraphRequest> r2) {
        Intrinsics.checkNotNullParameter(r2, "requests");
        this.c = String.valueOf(Integer.valueOf(i.incrementAndGet()));
        this.f = new ArrayList();
        this.d = new ArrayList(r2);
    }

    public b0(@NotNull GraphRequest... r2) {
        Intrinsics.checkNotNullParameter(r2, "requests");
        this.c = String.valueOf(Integer.valueOf(i.incrementAndGet()));
        this.f = new ArrayList();
        this.d = new ArrayList(kotlin.collections.j.d(r2));
    }

    private final List<GraphResponse> f() {
        return GraphRequest.n.i(this);
    }

    private final a0 h() {
        return GraphRequest.n.l(this);
    }

    public void a(int r2, @NotNull GraphRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "element");
        this.d.add(r2, r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
        a(r1, (GraphRequest) r2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return b((GraphRequest) r1);
    }

    public boolean b(@NotNull GraphRequest r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.d.add(r2);
    }

    public final void c(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (this.f.contains(r2) == true) goto L6;
        this.f.add(r2);
        return;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return false;
    L9:
        return d((GraphRequest) r2);
    L4:
        r0 = r2 instanceof GraphRequest;
        goto L5
    }

    public /* bridge */ boolean d(GraphRequest r1) {
        return super.contains(r1);
    }

    @NotNull
    public final List<GraphResponse> e() {
        return f();
    }

    @NotNull
    public final a0 g() {
        return h();
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return i(r1);
    }

    @NotNull
    public GraphRequest i(int r2) {
        return this.d.get(r2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return -1;
    L9:
        return q((GraphRequest) r2);
    L4:
        r0 = r2 instanceof GraphRequest;
        goto L5
    }

    @Nullable
    public final String j() {
        return this.g;
    }

    @Nullable
    public final Handler k() {
        return this.a;
    }

    @NotNull
    public final List<a> l() {
        return this.f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return -1;
    L9:
        return r((GraphRequest) r2);
    L4:
        r0 = r2 instanceof GraphRequest;
        goto L5
    }

    @NotNull
    public final String m() {
        return this.c;
    }

    @NotNull
    public final List<GraphRequest> n() {
        return this.d;
    }

    public int o() {
        return this.d.size();
    }

    public final int p() {
        return this.b;
    }

    public /* bridge */ int q(GraphRequest r1) {
        return super.indexOf(r1);
    }

    public /* bridge */ int r(GraphRequest r1) {
        return super.lastIndexOf(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r1) {
        return s(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return false;
    L9:
        return t((GraphRequest) r2);
    L4:
        r0 = r2 instanceof GraphRequest;
        goto L5
    }

    public final /* bridge */ GraphRequest s(int r1) {
        return u(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return v(r1, (GraphRequest) r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return o();
    }

    public /* bridge */ boolean t(GraphRequest r1) {
        return super.remove(r1);
    }

    @NotNull
    public GraphRequest u(int r2) {
        return this.d.remove(r2);
    }

    @NotNull
    public GraphRequest v(int r2, @NotNull GraphRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "element");
        return this.d.set(r2, r3);
    }

    public final void w(@Nullable Handler r1) {
        this.a = r1;
    }
}
