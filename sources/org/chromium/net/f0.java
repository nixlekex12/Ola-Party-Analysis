package org.chromium.net;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f0 {

    public interface a {
        void a(f0 r1, String r2);

        void b(f0 r1, byte[] r2);

        void c(f0 r1, int r2, String r3);

        void d(f0 r1, int r2, String r3);

        void e(f0 r1, b r2);

        void f(f0 r1, Throwable r2, @Nullable b r3);
    }

    public static abstract class b {
        public b() {
        }

        public abstract int a();

        public abstract Map<String, String> b();

        public abstract String c();

        public abstract long d();
    }

    public f0() {
    }

    public abstract boolean a(int r1, String r2);

    public abstract boolean b(String r1);

    public abstract boolean c(byte[] r1);
}
