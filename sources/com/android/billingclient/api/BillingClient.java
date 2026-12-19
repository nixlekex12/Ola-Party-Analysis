package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class BillingClient {

    @Retention(RetentionPolicy.SOURCE)
    public @interface BillingResponseCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FeatureType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProductType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    public @interface SkuType {
    }

    @AnyThread
    public static final class a {
        private volatile r0 a;
        private final Context b;
        private volatile m c;
        private volatile c d;

        /* synthetic */ a(Context r1, l1 r2) {
            this.b = r1;
        }

        @NonNull
        public BillingClient a() {
            if (this.b == null) goto L26;
            if (this.c == null) goto L24;
            if (this.a == null) goto L22;
            if (this.c != null) goto L16;
            if (this.d == null) goto L16;
            throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling Alternative Billing.");
        L16:
            if (this.c == null) goto L20;
            return new e(null, this.a, this.b, this.c, this.d, null);
        L20:
            return new e(null, this.a, this.b, null, null);
        L22:
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        L24:
            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
        L26:
            throw new IllegalArgumentException("Please provide a valid Context.");
        }

        @NonNull
        public a b() {
            p0 r0 = new p0(null);
            r0.a();
            this.a = r0.b();
            return this;
        }

        @NonNull
        public a c(@NonNull m r1) {
            this.c = r1;
            return this;
        }
    }

    public BillingClient() {
    }

    @NonNull
    @AnyThread
    public static a f(@NonNull Context r2) {
        return new a(r2, null);
    }

    @AnyThread
    public abstract void a(@NonNull com.android.billingclient.api.a r1, @NonNull b r2);

    @AnyThread
    public abstract void b(@NonNull h r1, @NonNull i r2);

    @NonNull
    @AnyThread
    public abstract g c(@NonNull String r1);

    @AnyThread
    public abstract boolean d();

    @NonNull
    @UiThread
    public abstract g e(@NonNull Activity r1, @NonNull BillingFlowParams r2);

    @AnyThread
    public abstract void g(@NonNull n r1, @NonNull k r2);

    @AnyThread
    public abstract void h(@NonNull o r1, @NonNull l r2);

    @AnyThread
    @Deprecated
    public abstract void i(@NonNull p r1, @NonNull q r2);

    @AnyThread
    public abstract void j(@NonNull f r1);
}
