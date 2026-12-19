package tv.athena.live.base.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
class c {
    private Map<String, androidx.collection.a<String, Integer>> a;

    c() {
        this.a = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(List<f> r2, String r3, androidx.collection.a<String, Integer> r4) {
        f r0 = new f();     // Catch: Throwable -> L9 ClassNotFoundException -> L11
        r0.c(Class.forName(r3));     // Catch: Throwable -> L9 ClassNotFoundException -> L11
        if (r4 != null) goto L5;
    L7:
        r2.add(r0);     // Catch: Throwable -> L9 ClassNotFoundException -> L11
        return;
    L5:
        if (r4.size() <= 0) goto L7;
        r0.d(r4);     // Catch: Throwable -> L9 ClassNotFoundException -> L11
    L9:
        e = move-exception;
        e.printStackTrace();
    }

    public c a(String r3) {
        this.a.put(r3, new androidx.collection.a());
        return this;
    }

    public List<f> c() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = this.a.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        b(r0, r2, this.a.get(r2));
        goto L4
    L6:
        return r0;
    }
}
