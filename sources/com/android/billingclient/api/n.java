package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    private final zzu a;

    public static class a {
        private zzu a;

        /* synthetic */ a(z0 r1) {
        }

        static /* bridge */ /* synthetic */ zzu c(a r0) {
            return r0.a;
        }

        @NonNull
        public n a() {
            return new n(this, null);
        }

        @NonNull
        public a b(@NonNull List<b> r6) {
            if (r6 == null) goto L18;
            if (r6.isEmpty() == true) goto L18;
            HashSet r0 = new HashSet();
            Iterator<b> r1 = r6.iterator();
        L7:
            if (r1.hasNext() == false) goto L12;
            b r2 = r1.next();
            if ("play_pass_subs".equals(r2.c()) == true) goto L7;
            r0.add(r2.c());
            goto L7
        L12:
            if (r0.size() > 1) goto L16;
            this.a = zzu.zzj(r6);
            return this;
        L16:
            throw new IllegalArgumentException("All products should be of the same product type.");
        L18:
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
    }

    public static class b {
        private final String a;
        private final String b;

        public static class a {
            private String a;
            private String b;

            /* synthetic */ a(a1 r1) {
            }

            static /* bridge */ /* synthetic */ String d(a r0) {
                return r0.a;
            }

            static /* bridge */ /* synthetic */ String e(a r0) {
                return r0.b;
            }

            @NonNull
            public b a() {
                if ("first_party".equals(this.b) == true) goto L15;
                if (this.a == null) goto L13;
                if (this.b == null) goto L11;
                return new b(this, null);
            L11:
                throw new IllegalArgumentException("Product type must be provided.");
            L13:
                throw new IllegalArgumentException("Product id must be provided.");
            L15:
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }

            @NonNull
            public a b(@NonNull String r1) {
                this.a = r1;
                return this;
            }

            @NonNull
            public a c(@NonNull String r1) {
                this.b = r1;
                return this;
            }
        }

        /* synthetic */ b(a r1, b1 r2) {
            this.a = a.d(r1);
            this.b = a.e(r1);
        }

        @NonNull
        public static a a() {
            return new a(null);
        }

        @NonNull
        public final String b() {
            return this.a;
        }

        @NonNull
        public final String c() {
            return this.b;
        }
    }

    /* synthetic */ n(a r1, c1 r2) {
        this.a = a.c(r1);
    }

    @NonNull
    public static a a() {
        return new a(null);
    }

    public final zzu b() {
        return this.a;
    }

    @NonNull
    public final String c() {
        return ((b) this.a.get(0)).c();
    }
}
