package com.android.volley;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.android.volley.a$a, reason: collision with other inner class name */
    public static class C0104a {
        public byte[] a;
        public String b;
        public long c;
        public long d;
        public long e;
        public long f;
        public Map<String, String> g;
        public List<e> h;

        public C0104a() {
            this.g = Collections.emptyMap();
        }

        public boolean a() {
            return b(System.currentTimeMillis());
        }

        boolean b(long r4) {
            if (this.e >= r4) goto L5;
            return true;
        L5:
            return false;
        }

        boolean c(long r4) {
            if (this.f >= r4) goto L5;
            return true;
        L5:
            return false;
        }
    }

    void a(String r1, boolean r2);

    void b(String r1, C0104a r2);

    @Nullable
    C0104a get(String r1);

    void initialize();
}
