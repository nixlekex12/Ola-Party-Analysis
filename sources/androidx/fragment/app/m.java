package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class m extends d0 {
    private static final f0.b i = null;
    private final HashMap<String, Fragment> a;
    private final HashMap<String, m> b;
    private final HashMap<String, h0> c;
    private final boolean d;
    private boolean f;
    private boolean g;
    private boolean h;

    class a implements f0.b {
        a() {
        }

        @Override // androidx.lifecycle.f0.b
        @NonNull
        public <T extends d0> T create(@NonNull Class<T> r2) {
            return new m(true);
        }
    }

    static {
        i = new a();
    }

    m(boolean r2) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = false;
        this.g = false;
        this.h = false;
        this.d = r2;
    }

    @NonNull
    static m bf(h0 r2) {
        return (m) new f0(r2, i).a(m.class);
    }

    void Xe(@NonNull Fragment r4) {
        if (this.h == false) goto L7;
        FragmentManager.isLoggingEnabled(2);
        return;
    L7:
        if (this.a.containsKey(r4.mWho) == false) goto L9;
        return;
    L9:
        this.a.put(r4.mWho, r4);
        FragmentManager.isLoggingEnabled(2);
    }

    void Ye(@NonNull Fragment r3) {
        FragmentManager.isLoggingEnabled(3);
        m r0 = this.b.get(r3.mWho);
        if (r0 == null) goto L5;
        r0.onCleared();
        this.b.remove(r3.mWho);
    L5:
        h0 r1 = this.c.get(r3.mWho);
        if (r1 == null) goto L9;
        r1.a();
        this.c.remove(r3.mWho);
        return;
    }

    @Nullable
    Fragment Ze(String r2) {
        return this.a.get(r2);
    }

    @NonNull
    m af(@NonNull Fragment r3) {
        m r0 = this.b.get(r3.mWho);
        if (r0 != null) goto L6;
        m r1 = new m(this.d);
        this.b.put(r3.mWho, r1);
        return r1;
    L6:
        return r0;
    }

    @NonNull
    Collection<Fragment> cf() {
        return new ArrayList(this.a.values());
    }

    @Nullable
    @Deprecated
    l df() {
        if (this.a.isEmpty() == true) goto L5;
    L9:
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<String, m>> r2 = this.b.entrySet().iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        Map.Entry<String, m> r3 = r2.next();
        l r4 = r3.getValue().df();
        if (r4 == null) goto L11;
        r0.put(r3.getKey(), r4);
        goto L11
    L15:
        this.g = true;
        if (this.a.isEmpty() == false) goto L23;
        if (r0.isEmpty() == false) goto L23;
        if (this.c.isEmpty() == false) goto L23;
        return null;
    L23:
        return new l(new ArrayList(this.a.values()), r0, new HashMap(this.c));
    L5:
        if (this.b.isEmpty() == false) goto L9;
        if (this.c.isEmpty() == false) goto L9;
        return null;
    }

    @NonNull
    h0 ef(@NonNull Fragment r3) {
        h0 r0 = this.c.get(r3.mWho);
        if (r0 != null) goto L6;
        h0 r1 = new h0();
        this.c.put(r3.mWho, r1);
        return r1;
    L6:
        return r0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (m.class != r5.getClass()) goto L19;
        m r6 = (m) r5;
        if (this.a.equals(r6.a) == true) goto L13;
    L17:
        return false;
    L13:
        if (this.b.equals(r6.b) == false) goto L17;
        if (this.c.equals(r6.c) == false) goto L17;
        return true;
    }

    boolean ff() {
        return this.f;
    }

    void gf(@NonNull Fragment r3) {
        if (this.h == false) goto L7;
        FragmentManager.isLoggingEnabled(2);
        return;
    L7:
        if (this.a.remove(r3.mWho) == null) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == false) goto L13;
        FragmentManager.isLoggingEnabled(2);
        return;
    L13:
        return;
    L9:
        r4 = false;
        goto L10
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @Deprecated
    void hf(@Nullable l r5) {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        if (r5 == null) goto L21;
        Collection<Fragment> r0 = r5.b();
        if (r0 == null) goto L12;
        Iterator<Fragment> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        Fragment r2 = r1.next();
        if (r2 == null) goto L8;
        this.a.put(r2.mWho, r2);
    L12:
        Map<String, l> r3 = r5.a();
        if (r3 == null) goto L18;
        Iterator<Map.Entry<String, l>> r4 = r3.entrySet().iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        Map.Entry<String, l> r6 = r4.next();
        m r7 = new m(this.d);
        r7.hf(r6.getValue());
        this.b.put(r6.getKey(), r7);
    L18:
        Map<String, h0> r8 = r5.c();
        if (r8 == null) goto L21;
        this.c.putAll(r8);
    L21:
        this.g = false;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    void m0if(boolean r1) {
        this.h = r1;
    }

    boolean jf(@NonNull Fragment r2) {
        if (this.a.containsKey(r2.mWho) == true) goto L6;
        return true;
    L6:
        if (this.d == false) goto L10;
        return this.f;
    L10:
        return !this.g;
    }

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        FragmentManager.isLoggingEnabled(3);
        this.f = true;
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder("FragmentManagerViewModel{");
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append("} Fragments (");
        Iterator<Fragment> r1 = this.a.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        r0.append(r1.next());
        if (r1.hasNext() == false) goto L4;
        r0.append(", ");
        goto L4
    L8:
        r0.append(") Child Non Config (");
        Iterator<String> r2 = this.b.keySet().iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        r0.append(r2.next());
        if (r2.hasNext() == false) goto L10;
        r0.append(", ");
        goto L10
    L14:
        r0.append(") ViewModelStores (");
        Iterator<String> r3 = this.c.keySet().iterator();
    L16:
        if (r3.hasNext() == false) goto L20;
        r0.append(r3.next());
        if (r3.hasNext() == false) goto L16;
        r0.append(", ");
        goto L16
    L20:
        r0.append(')');
        return r0.toString();
    }
}
