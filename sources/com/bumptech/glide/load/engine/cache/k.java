package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private final com.bumptech.glide.util.h<com.bumptech.glide.load.c, String> a;
    private final androidx.core.util.e<b> b;

    class a implements com.bumptech.glide.util.pool.a.d<b> {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.util.pool.a.d
        public /* bridge */ /* synthetic */ b a() {
            return b();
        }

        public b b() {
            return new b(MessageDigest.getInstance("SHA-256"));
        L4:
            e = move-exception;
            throw new RuntimeException(e);
        }
    }

    private static final class b implements com.bumptech.glide.util.pool.a.f {
        final MessageDigest a;
        private final com.bumptech.glide.util.pool.c b;

        b(MessageDigest r2) {
            this.b = com.bumptech.glide.util.pool.c.a();
            this.a = r2;
        }

        @Override // com.bumptech.glide.util.pool.a.f
        @NonNull
        public com.bumptech.glide.util.pool.c f() {
            return this.b;
        }
    }

    public k() {
        this.a = new com.bumptech.glide.util.h(1000);
        this.b = com.bumptech.glide.util.pool.a.d(10, new a(this));
    }

    private String a(com.bumptech.glide.load.c r3) {
        b r0 = (b) l.d(this.b.a());
        r3.b(r0.a);     // Catch: Throwable -> L6
        String r4 = m.B(r0.a.digest());     // Catch: Throwable -> L6
        this.b.b(r0);
        return r4;
    L6:
        th = move-exception;
        this.b.b(r0);
        throw th;
    }

    public String b(com.bumptech.glide.load.c r4) {
        com.bumptech.glide.util.h<com.bumptech.glide.load.c, String> r0 = this.a;
        monitor-enter(r0);
        String r1 = this.a.h(r4);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        if (r1 != null) goto L8;
        r1 = a(r4);
    L8:
        com.bumptech.glide.util.h<com.bumptech.glide.load.c, String> r2 = this.a;
        monitor-enter(r2);
        this.a.m(r4, r1);     // Catch: Throwable -> L13
        monitor-exit(r2);     // Catch: Throwable -> L13
        return r1;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;
    }
}
