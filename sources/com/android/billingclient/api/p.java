package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class p {
    private String a;
    private List b;

    public static class a {
        private String a;
        private List b;

        /* synthetic */ a(f1 r1) {
        }

        @NonNull
        public p a() {
            String r0 = this.a;
            if (r0 == null) goto L11;
            if (this.b == null) goto L9;
            p r1 = new p();
            p.d(r1, r0);
            p.e(r1, this.b);
            return r1;
        L9:
            throw new IllegalArgumentException("SKU list must be set");
        L11:
            throw new IllegalArgumentException("SKU type must be set");
        }

        @NonNull
        public a b(@NonNull List<String> r2) {
            this.b = new ArrayList(r2);
            return this;
        }

        @NonNull
        public a c(@NonNull String r1) {
            this.a = r1;
            return this;
        }
    }

    public p() {
    }

    @NonNull
    public static a c() {
        return new a(null);
    }

    static /* bridge */ /* synthetic */ void d(p r0, String r1) {
        r0.a = r1;
    }

    static /* bridge */ /* synthetic */ void e(p r0, List r1) {
        r0.b = r1;
    }

    @NonNull
    public String a() {
        return this.a;
    }

    @NonNull
    public List<String> b() {
        return this.b;
    }
}
