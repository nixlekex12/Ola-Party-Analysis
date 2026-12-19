package com.yy.sdk.crashreport.anr;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @NonNull
    private final Context a;

    @Nullable
    private final k b;
    private final long c;
    private final boolean d;

    /* JADX INFO: renamed from: com.yy.sdk.crashreport.anr.a$a, reason: collision with other inner class name */
    public static class C2690a {
        private final Context a;
        private k b;
        private long c;
        private boolean d;

        public C2690a(@NonNull Context r3) {
            this.c = 2147483647L;
            this.a = r3;
        }

        static /* synthetic */ Context a(C2690a r0) {
            return r0.a;
        }

        static /* synthetic */ k b(C2690a r0) {
            return r0.b;
        }

        static /* synthetic */ long c(C2690a r2) {
            return r2.c;
        }

        static /* synthetic */ boolean d(C2690a r0) {
            return r0.d;
        }

        public a e() {
            return new a(this);
        }

        public C2690a f(long r1) {
            this.c = r1;
            return this;
        }

        public C2690a g(boolean r1) {
            this.d = r1;
            return this;
        }
    }

    a(C2690a r3) {
        this.a = C2690a.a(r3);
        this.b = C2690a.b(r3);
        this.c = C2690a.c(r3);
        this.d = C2690a.d(r3);
    }

    @NonNull
    public Context a() {
        return this.a;
    }

    public long b() {
        return this.c;
    }

    @Nullable
    public k c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ANRDetectConfig{context=" + this.a + ", evilMethodCollector=" + this.b + ", dumpStackIntervalMillis=" + this.c + ", enableLooperTrace=" + this.d + '}';
    }
}
