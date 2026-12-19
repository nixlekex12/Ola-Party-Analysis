package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private String a;

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    public static final class C0103a {
        private String a;

        /* synthetic */ C0103a(r r1) {
        }

        @NonNull
        public a a() {
            String r0 = this.a;
            if (r0 == null) goto L7;
            a r1 = new a(null);
            a.c(r1, r0);
            return r1;
        L7:
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public C0103a b(@NonNull String r1) {
            this.a = r1;
            return this;
        }
    }

    /* synthetic */ a(n0 r1) {
    }

    @NonNull
    public static C0103a b() {
        return new C0103a(null);
    }

    static /* bridge */ /* synthetic */ void c(a r0, String r1) {
        r0.a = r1;
    }

    @NonNull
    public String a() {
        return this.a;
    }
}
