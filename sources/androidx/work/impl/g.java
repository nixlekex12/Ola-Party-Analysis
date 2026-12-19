package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.ExistingWorkPolicy;
import androidx.work.l;
import androidx.work.o;
import androidx.work.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class g extends o {
    private static final String j = null;
    private final j a;
    private final String b;
    private final ExistingWorkPolicy c;
    private final List<? extends q> d;
    private final List<String> e;
    private final List<String> f;
    private final List<g> g;
    private boolean h;
    private l i;

    static {
        j = androidx.work.j.f("WorkContinuationImpl");
    }

    public g(@NonNull j r1, @Nullable String r2, @NonNull ExistingWorkPolicy r3, @NonNull List<? extends q> r4, @Nullable List<g> r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.g = r5;
        this.e = new ArrayList(r4.size());
        this.f = new ArrayList();
        if (r5 == null) goto L8;
        Iterator<g> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        g r7 = r6.next();
        this.f.addAll(r7.f);
    L8:
        int r8 = 0;
    L10:
        if (r8 >= r4.size()) goto L12;
        String r9 = r4.get(r8).a();
        this.e.add(r9);
        this.f.add(r9);
        r8 = r8 + 1;
        goto L10
    }

    public g(@NonNull j r7, @NonNull List<? extends q> r8) {
        this(r7, null, ExistingWorkPolicy.KEEP, r8, null);
    }

    @RestrictTo
    private static boolean i(@NonNull g r4, @NonNull Set<String> r5) {
        r5.addAll(r4.c());
        Set<String> r0 = l(r4);
        Iterator<String> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        if (r0.contains(r1.next()) == false) goto L4;
        return true;
    L8:
        List<g> r2 = r4.e();
        if (r2 != null) goto L11;
    L18:
        r5.removeAll(r4.c());
        return false;
    L11:
        if (r2.isEmpty() == true) goto L18;
        Iterator<g> r3 = r2.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        if (i(r3.next(), r5) == false) goto L14;
        return true;
    }

    @NonNull
    @RestrictTo
    public static Set<String> l(g r2) {
        HashSet r0 = new HashSet();
        List<g> r3 = r2.e();
        if (r3 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r3.isEmpty() == true) goto L10;
        Iterator<g> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r0.addAll(r4.next().c());
        goto L8
    }

    @NonNull
    public l a() {
        if (this.h == true) goto L5;
        androidx.work.impl.utils.b r0 = new androidx.work.impl.utils.b(this);
        this.a.p().b(r0);
        this.i = r0.d();
    L7:
        return this.i;
    L5:
        androidx.work.j.c().h(j, String.format("Already enqueued work ids (%s)", new Object[]{TextUtils.join(", ", this.e)}), new Throwable[0]);
        goto L7
    }

    public ExistingWorkPolicy b() {
        return this.c;
    }

    @NonNull
    public List<String> c() {
        return this.e;
    }

    @Nullable
    public String d() {
        return this.b;
    }

    public List<g> e() {
        return this.g;
    }

    @NonNull
    public List<? extends q> f() {
        return this.d;
    }

    @NonNull
    public j g() {
        return this.a;
    }

    @RestrictTo
    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.h;
    }

    public void k() {
        this.h = true;
    }
}
