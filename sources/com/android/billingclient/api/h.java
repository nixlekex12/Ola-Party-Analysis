package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    private String a;

    public static final class a {
        private String a;

        /* synthetic */ a(h0 r1) {
        }

        @NonNull
        public h a() {
            String r0 = this.a;
            if (r0 == null) goto L7;
            h r1 = new h(null);
            h.c(r1, r0);
            return r1;
        L7:
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public a b(@NonNull String r1) {
            this.a = r1;
            return this;
        }
    }

    /* synthetic */ h(i0 r1) {
    }

    @NonNull
    public static a b() {
        return new a(null);
    }

    static /* bridge */ /* synthetic */ void c(h r0, String r1) {
        r0.a = r1;
    }

    @NonNull
    public String a() {
        return this.a;
    }
}
