package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h0 {
    private final HashMap<String, d0> a;

    public h0() {
        this.a = new HashMap();
    }

    public final void a() {
        Iterator<d0> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().clear();
        goto L4
    L6:
        this.a.clear();
    }

    final d0 b(String r2) {
        return this.a.get(r2);
    }

    Set<String> c() {
        return new HashSet(this.a.keySet());
    }

    final void d(String r2, d0 r3) {
        d0 r4 = this.a.put(r2, r3);
        if (r4 == null) goto L6;
        r4.onCleared();
        return;
    }
}
