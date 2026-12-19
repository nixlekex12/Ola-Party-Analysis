package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private final Map<Class<?>, Object> a;

    static final class a {
        private final Map<Class<?>, Object> a;

        a() {
            this.a = new HashMap();
        }

        static /* synthetic */ Map a(a r0) {
            return r0.a;
        }

        f b() {
            return new f(this);
        }
    }

    f(a r2) {
        this.a = Collections.unmodifiableMap(new HashMap(a.a(r2)));
    }

    public boolean a(Class<Object> r2) {
        return this.a.containsKey(r2);
    }
}
