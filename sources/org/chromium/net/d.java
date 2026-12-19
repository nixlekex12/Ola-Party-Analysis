package org.chromium.net;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d {
    private static final String a = "d";

    public static class a {
        protected final l a;

        /* JADX INFO: renamed from: org.chromium.net.d$a$a, reason: collision with other inner class name */
        class C2822a implements Comparator<e> {
            C2822a() {
            }

            public int a(e r5, e r6) {
                if ("Fallback-Cronet-Provider".equals(r5.e()) == false) goto L6;
                return 1;
            L6:
                if ("Fallback-Cronet-Provider".equals(r6.e()) == false) goto L9;
                return -1;
            L9:
                if ("App-Packaged-Cronet-Provider".equals(r5.e()) == false) goto L12;
                return -1;
            L12:
                if ("App-Packaged-Cronet-Provider".equals(r6.e()) == false) goto L15;
                return 1;
            L15:
                return -a.b(r5.f(), r6.f());
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(e r1, e r2) {
                return a(r1, r2);
            }
        }

        public static abstract class b {
            public b() {
            }

            public abstract void a(String r1);
        }

        public a(Context r1) {
            this(c(r1));
        }

        public a(l r1) {
            this.a = r1;
        }

        @VisibleForTesting
        static int b(String r5, String r6) {
            if (r5 == null) goto L20;
            if (r6 == null) goto L20;
            String[] r7 = r5.split("\\.");
            String[] r8 = r6.split("\\.");
            int r0 = 0;
        L6:
            if (r0 >= r7.length) goto L18;
            if (r0 >= r8.length) goto L18;
            int r1 = Integer.parseInt(r7[r0]);     // Catch: NumberFormatException -> L14
            int r2 = Integer.parseInt(r8[r0]);     // Catch: NumberFormatException -> L14
            if (r1 != r2) goto L11;
            r0 = r0 + 1;
            goto L6
        L11:
            return Integer.signum(r1 - r2);
        L14:
            e = move-exception;
            throw new IllegalArgumentException("Unable to convert version segments into integers: " + r7[r0] + " & " + r8[r0], e);
        L18:
            return Integer.signum(r7.length - r8.length);
        L20:
            throw new IllegalArgumentException("The input values cannot be null");
        }

        private static l c(Context r2) {
            e r3 = g(r2, new ArrayList(e.d(r2))).get(0);
            Log.isLoggable(d.a(), 3);
            return r3.c().a;
        }

        @VisibleForTesting
        static List<e> g(Context r1, List<e> r2) {
            if (r2.size() == 0) goto L17;
            Iterator<e> r3 = r2.iterator();
        L6:
            if (r3.hasNext() == false) goto L11;
            if (r3.next().g() == true) goto L6;
            r3.remove();
            goto L6
        L11:
            if (r2.size() == 0) goto L15;
            Collections.sort(r2, new C2822a());
            return r2;
        L15:
            throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
        L17:
            throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
        }

        public a a(String r2, int r3, int r4) {
            this.a.addQuicHint(r2, r3, r4);
            return this;
        }

        public a d(boolean r2) {
            this.a.enableHttp2(r2);
            return this;
        }

        public a e(int r2, long r3) {
            this.a.enableHttpCache(r2, r3);
            return this;
        }

        public a f(boolean r2) {
            this.a.enableQuic(r2);
            return this;
        }

        public a h(i r2) {
            this.a.hostResolver(r2);
            return this;
        }

        public a i(int r2) {
            this.a.logLevel(r2);
            return this;
        }

        public a j(String r2) {
            this.a.setStoragePath(r2);
            return this;
        }

        public a k(int r2) {
            this.a.setWebSocketBuffer(r2);
            return this;
        }
    }

    static {
    }

    public d() {
    }

    static /* synthetic */ String a() {
        return a;
    }

    public void b(String r1) {
    }

    public void c(String r1, String r2) {
    }

    public abstract f0 d(String r1, f0.a r2, List<String> r3, Map<String, String> r4);

    public abstract d0.a e(String r1, d0.b r2, Executor r3);

    public void f(int r1, String[] r2) {
    }
}
