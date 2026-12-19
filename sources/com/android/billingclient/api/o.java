package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    private final String a;

    public static class a {
        private String a;

        /* synthetic */ a(d1 r1) {
        }

        static /* bridge */ /* synthetic */ String c(a r0) {
            return r0.a;
        }

        @NonNull
        public o a() {
            if (this.a == null) goto L7;
            return new o(this, null);
        L7:
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public a b(@NonNull String r1) {
            this.a = r1;
            return this;
        }
    }

    /* synthetic */ o(a r1, e1 r2) {
        this.a = a.c(r1);
    }

    @NonNull
    public static a a() {
        return new a(null);
    }

    @NonNull
    public final String b() {
        return this.a;
    }
}
