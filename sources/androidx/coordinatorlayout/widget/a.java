package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.h;
import androidx.core.util.e;
import androidx.core.util.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class a<T> {
    private final e<ArrayList<T>> a;
    private final h<T, ArrayList<T>> b;
    private final ArrayList<T> c;
    private final HashSet<T> d;

    public a() {
        this.a = new f(10);
        this.b = new h();
        this.c = new ArrayList();
        this.d = new HashSet();
    }

    private void e(T r5, ArrayList<T> r6, HashSet<T> r7) {
        if (r6.contains(r5) == false) goto L6;
        return;
    L6:
        if (r7.contains(r5) == true) goto L15;
        r7.add(r5);
        ArrayList<T> r0 = this.b.get(r5);
        if (r0 == null) goto L12;
        int r1 = 0;
        int r2 = r0.size();
    L10:
        if (r1 >= r2) goto L12;
        e(r0.get(r1), r6, r7);
        r1 = r1 + 1;
    L12:
        r7.remove(r5);
        r6.add(r5);
        return;
    L15:
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    @NonNull
    private ArrayList<T> f() {
        ArrayList<T> r0 = this.a.a();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList();
    }

    private void k(@NonNull ArrayList<T> r2) {
        r2.clear();
        this.a.b(r2);
    }

    public void a(@NonNull T r3, @NonNull T r4) {
        if (this.b.containsKey(r3) == false) goto L12;
        if (this.b.containsKey(r4) == false) goto L12;
        ArrayList<T> r0 = this.b.get(r3);
        if (r0 != null) goto L9;
        r0 = f();
        this.b.put(r3, r0);
    L9:
        r0.add(r4);
        return;
    L12:
        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
    }

    public void b(@NonNull T r3) {
        if (this.b.containsKey(r3) == true) goto L6;
        this.b.put(r3, null);
        return;
    }

    public void c() {
        int r0 = this.b.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        ArrayList<T> r2 = this.b.p(r1);
        if (r2 == null) goto L7;
        k(r2);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        this.b.clear();
    }

    public boolean d(@NonNull T r2) {
        return this.b.containsKey(r2);
    }

    @Nullable
    public List g(@NonNull T r2) {
        return this.b.get(r2);
    }

    @Nullable
    public List<T> h(@NonNull T r5) {
        int r0 = this.b.size();
        ArrayList r1 = null;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        ArrayList<T> r3 = this.b.p(r2);
        if (r3 == null) goto L11;
        if (r3.contains(r5) == false) goto L11;
        if (r1 != null) goto L10;
        r1 = new ArrayList();
    L10:
        r1.add(this.b.l(r2));
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        return r1;
    }

    @NonNull
    public ArrayList<T> i() {
        this.c.clear();
        this.d.clear();
        int r0 = this.b.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        e(this.b.l(r1), this.c, this.d);
        r1 = r1 + 1;
        goto L3
    L6:
        return this.c;
    }

    public boolean j(@NonNull T r5) {
        int r0 = this.b.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        ArrayList<T> r3 = this.b.p(r2);
        if (r3 == null) goto L10;
        if (r3.contains(r5) == false) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }
}
