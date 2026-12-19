package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzb;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private int a;
    private String b;

    public static class a {
        private int a;
        private String b;

        /* synthetic */ a(f0 r1) {
            this.b = "";
        }

        @NonNull
        public g a() {
            g r0 = new g();
            g.e(r0, this.a);
            g.d(r0, this.b);
            return r0;
        }

        @NonNull
        public a b(@NonNull String r1) {
            this.b = r1;
            return this;
        }

        @NonNull
        public a c(int r1) {
            this.a = r1;
            return this;
        }
    }

    public g() {
    }

    @NonNull
    public static a c() {
        return new a(null);
    }

    static /* bridge */ /* synthetic */ void d(g r0, String r1) {
        r0.b = r1;
    }

    static /* bridge */ /* synthetic */ void e(g r0, int r1) {
        r0.a = r1;
    }

    @NonNull
    public String a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + zzb.zzg(this.a) + ", Debug Message: " + this.b;
    }
}
