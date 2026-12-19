package com.bykv.vk.openvk.preload.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class l<IN, OUT> extends d<IN, OUT> {
    Map<String, a> g;

    public static final class a {
        List<h> a;

        public a() {
            this.a = new ArrayList();
        }

        public final a a(h r2) {
            this.a.add(r2);
            return this;
        }

        public final a a(List<h> r2) {
            this.a.addAll(r2);
            return this;
        }
    }

    public static final class b {
        private Map<String, a> a;
        private com.bykv.vk.openvk.preload.b.b.a b;

        public b() {
            this.a = new HashMap();
        }

        public final h a(Class<? extends l> r4) {
            h.a r5 = new h.a().a(r4);
            r5.c = new Object[]{this.a};
            r5.b = this.b;
            return r5.a();
        }

        public final a a(String r3) {
            if (this.a.containsKey(r3) == true) goto L7;
            a r0 = new a();
            this.a.put(r3, r0);
            return r0;
        L7:
            throw new IllegalArgumentException("duplicated branch name");
        }
    }

    l() {
    }

    static boolean a(List<h> r3) {
        if (r3.isEmpty() == false) goto L6;
        return false;
    L6:
        if (r3.get(r3.size() - 1).a != f.class) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    protected final void a(Object... r3) {
        super.a(r3);
        if (r3 == null) goto L14;
        if (r3.length != 1) goto L14;
        Object r4 = r3[0];
        if (r4 == null) goto L14;
        this.g = (Map) r4;     // Catch: ClassCastException -> L10
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L14:
        throw new IllegalStateException("args error");
    }
}
