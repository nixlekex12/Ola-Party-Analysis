package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class r {
    private final ArrayList<Fragment> a;
    private final HashMap<String, p> b;
    private m c;

    r() {
        this.a = new ArrayList();
        this.b = new HashMap();
    }

    void a(@NonNull Fragment r4) {
        if (this.a.contains(r4) == true) goto L14;
        ArrayList<Fragment> r0 = this.a;
        monitor-enter(r0);
        this.a.add(r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        r4.mAdded = true;
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new IllegalStateException("Fragment already added: " + r4);
    }

    void b() {
        this.b.values().removeAll(Collections.singleton(null));
    }

    boolean c(@NonNull String r2) {
        if (this.b.get(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    void d(int r3) {
        Iterator<p> r0 = this.b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        p r1 = r0.next();
        if (r1 == null) goto L4;
        r1.u(r3);
        goto L4
    }

    void e(@NonNull String r4, @Nullable FileDescriptor r5, @NonNull PrintWriter r6, @Nullable String[] r7) {
        String r0 = r4 + "    ";
        if (this.b.isEmpty() == true) goto L11;
        r6.print(r4);
        r6.println("Active Fragments:");
        Iterator<p> r1 = this.b.values().iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        p r2 = r1.next();
        r6.print(r4);
        if (r2 != null) goto L9;
        r6.println("null");
        goto L6
    L9:
        Fragment r3 = r2.k();
        r6.println(r3);
        r3.dump(r0, r5, r6, r7);
    L11:
        int r8 = this.a.size();
        if (r8 <= 0) goto L16;
        r6.print(r4);
        r6.println("Added Fragments:");
        int r9 = 0;
    L14:
        if (r9 >= r8) goto L24;
        Fragment r10 = this.a.get(r9);
        r6.print(r4);
        r6.print("  #");
        r6.print(r9);
        r6.print(": ");
        r6.println(r10.toString());
        r9 = r9 + 1;
        goto L14
    L24:
        return;
    }

    @Nullable
    Fragment f(@NonNull String r2) {
        p r3 = this.b.get(r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.k();
    }

    @Nullable
    Fragment g(@IdRes int r4) {
        int r0 = this.a.size() - 1;
    L3:
        if (r0 < 0) goto L10;
        Fragment r1 = this.a.get(r0);
        if (r1 == null) goto L9;
        if (r1.mFragmentId != r4) goto L9;
        return r1;
    L9:
        r0 = r0 - 1;
        goto L3
    L10:
        Iterator<p> r2 = this.b.values().iterator();
    L12:
        if (r2.hasNext() == false) goto L18;
        p r3 = r2.next();
        if (r3 == null) goto L12;
        Fragment r5 = r3.k();
        if (r5.mFragmentId != r4) goto L12;
        return r5;
    L18:
        return null;
    }

    @Nullable
    Fragment h(@Nullable String r4) {
        if (r4 == null) goto L11;
        int r0 = this.a.size() - 1;
    L4:
        if (r0 < 0) goto L11;
        Fragment r1 = this.a.get(r0);
        if (r1 == null) goto L10;
        if (r4.equals(r1.mTag) == false) goto L10;
        return r1;
    L10:
        r0 = r0 - 1;
    L11:
        if (r4 == null) goto L20;
        Iterator<p> r2 = this.b.values().iterator();
    L14:
        if (r2.hasNext() == false) goto L32;
        p r3 = r2.next();
        if (r3 == null) goto L14;
        Fragment r5 = r3.k();
        if (r4.equals(r5.mTag) == false) goto L14;
        return r5;
    L32:
        return null;
    L20:
        return null;
    }

    @Nullable
    Fragment i(@NonNull String r3) {
        Iterator<p> r0 = this.b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        p r1 = r0.next();
        if (r1 == null) goto L4;
        Fragment r2 = r1.k().findFragmentByWho(r3);
        if (r2 == null) goto L4;
        return r2;
    L10:
        return null;
    }

    int j(@NonNull Fragment r6) {
        ViewGroup r0 = r6.mContainer;
        if (r0 != null) goto L5;
        return -1;
    L5:
        int r7 = this.a.indexOf(r6);
        int r2 = r7 - 1;
    L6:
        if (r2 < 0) goto L14;
        Fragment r3 = this.a.get(r2);
        if (r3.mContainer != r0) goto L13;
        View r4 = r3.mView;
        if (r4 == null) goto L13;
        return r0.indexOfChild(r4) + 1;
    L13:
        r2 = r2 - 1;
    L14:
        r7 = r7 + 1;
        if (r7 >= this.a.size()) goto L23;
        Fragment r5 = this.a.get(r7);
        if (r5.mContainer != r0) goto L14;
        View r8 = r5.mView;
        if (r8 == null) goto L14;
        return r0.indexOfChild(r8);
    L23:
        return -1;
    }

    int k() {
        return this.b.size();
    }

    @NonNull
    List<p> l() {
        ArrayList r0 = new ArrayList();
        Iterator<p> r1 = this.b.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        p r2 = r1.next();
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    @NonNull
    List<Fragment> m() {
        ArrayList r0 = new ArrayList();
        Iterator<p> r1 = this.b.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        p r2 = r1.next();
        if (r2 == null) goto L8;
        Fragment r3 = r2.k();
    L9:
        r0.add(r3);
        goto L4
    L8:
        r3 = null;
        goto L9
    L10:
        return r0;
    }

    @Nullable
    p n(@NonNull String r2) {
        return this.b.get(r2);
    }

    @NonNull
    List<Fragment> o() {
        if (this.a.isEmpty() == true) goto L5;
        ArrayList<Fragment> r0 = this.a;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.a);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L11:
        th = move-exception;
        throw th;
    L5:
        return Collections.emptyList();
    }

    m p() {
        return this.c;
    }

    void q(@NonNull p r4) {
        Fragment r0 = r4.k();
        if (c(r0.mWho) == false) goto L5;
        return;
    L5:
        this.b.put(r0.mWho, r4);
        if (r0.mRetainInstanceChangedWhileDetached == true) goto L8;
    L12:
        FragmentManager.isLoggingEnabled(2);
        return;
    L8:
        if (r0.mRetainInstance == false) goto L10;
        this.c.Xe(r0);
    L11:
        r0.mRetainInstanceChangedWhileDetached = false;
        goto L12
    L10:
        this.c.gf(r0);
        goto L11
    }

    void r(@NonNull p r3) {
        Fragment r4 = r3.k();
        if (r4.mRetainInstance == false) goto L6;
        this.c.gf(r4);
    L6:
        if (this.b.put(r4.mWho, null) != null) goto L8;
        return;
    L8:
        FragmentManager.isLoggingEnabled(2);
    }

    void s() {
        Iterator<Fragment> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Fragment r1 = r0.next();
        p r2 = this.b.get(r1.mWho);
        if (r2 == null) goto L4;
        r2.m();
        goto L4
    L8:
        Iterator<p> r3 = this.b.values().iterator();
    L10:
        if (r3.hasNext() == false) goto L21;
        p r4 = r3.next();
        if (r4 == null) goto L10;
        r4.m();
        Fragment r5 = r4.k();
        if (r5.mRemoving == true) goto L16;
    L18:
        boolean r6 = false;
    L19:
        if (r6 == false) goto L10;
        r(r4);
        goto L10
    L16:
        if (r5.isInBackStack() == true) goto L18;
        r6 = true;
        goto L19
    }

    void t(@NonNull Fragment r3) {
        ArrayList<Fragment> r0 = this.a;
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r3.mAdded = false;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void u() {
        this.b.clear();
    }

    void v(@Nullable List<String> r4) {
        this.a.clear();
        if (r4 == null) goto L12;
        Iterator<String> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L15;
        String r0 = r5.next();
        Fragment r1 = f(r0);
        if (r1 == null) goto L11;
        FragmentManager.isLoggingEnabled(2);
        a(r1);
        goto L6
    L11:
        throw new IllegalStateException("No instantiated fragment for (" + r0 + ")");
    L15:
        return;
    }

    @NonNull
    ArrayList<FragmentState> w() {
        ArrayList<FragmentState> r0 = new ArrayList(this.b.size());
        Iterator<p> r1 = this.b.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        p r2 = r1.next();
        if (r2 == null) goto L4;
        r2.k();
        r0.add(r2.s());
        FragmentManager.isLoggingEnabled(2);
        goto L4
    L8:
        return r0;
    }

    @Nullable
    ArrayList<String> x() {
        ArrayList<Fragment> r0 = this.a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.a.isEmpty() == true) goto L7;
        ArrayList<String> r1 = new ArrayList(this.a.size());     // Catch: Throwable -> L15
        Iterator<Fragment> r2 = this.a.iterator();     // Catch: Throwable -> L15
    L11:
        if (r2.hasNext() == false) goto L13;
        r1.add(r2.next().mWho);     // Catch: Throwable -> L15
        FragmentManager.isLoggingEnabled(2);     // Catch: Throwable -> L15
        goto L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return null;
    }

    void y(@NonNull m r1) {
        this.c = r1;
    }
}
