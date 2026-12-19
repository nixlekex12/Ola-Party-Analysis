package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzm;
import com.google.android.gms.internal.play_billing.zzu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BillingFlowParams {
    private boolean a;
    private String b;
    private String c;
    private SubscriptionUpdateParams d;
    private zzu e;
    private ArrayList f;
    private boolean g;

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    public @interface ProrationMode {
    }

    public static class SubscriptionUpdateParams {
        private String a;
        private String b;
        private int c;
        private int d;

        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
        }

        public static class a {
            private String a;
            private String b;
            private boolean c;
            private int d;
            private int e;

            /* synthetic */ a(a0 r1) {
            }

            static /* synthetic */ a b(a r1) {
                r1.c = true;
                return r1;
            }

            @NonNull
            public SubscriptionUpdateParams a() {
                b0 r1 = null;
                if (TextUtils.isEmpty(this.a) == true) goto L5;
            L8:
                boolean r0 = true;
            L9:
                boolean r2 = true ^ TextUtils.isEmpty(this.b);
                if (r0 == false) goto L16;
                if (r2 == false) goto L16;
                throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            L16:
                if (this.c == true) goto L22;
                if (r0 == true) goto L22;
                if (r2 == true) goto L22;
                throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            L22:
                SubscriptionUpdateParams r3 = new SubscriptionUpdateParams(r1);
                SubscriptionUpdateParams.f(r3, this.a);
                SubscriptionUpdateParams.h(r3, this.d);
                SubscriptionUpdateParams.i(r3, this.e);
                SubscriptionUpdateParams.g(r3, this.b);
                return r3;
            L5:
                if (TextUtils.isEmpty(null) == false) goto L8;
                r0 = false;
                goto L9
            }
        }

        /* synthetic */ SubscriptionUpdateParams(b0 r1) {
        }

        @NonNull
        public static a a() {
            return new a(null);
        }

        static /* bridge */ /* synthetic */ void f(SubscriptionUpdateParams r0, String r1) {
            r0.a = r1;
        }

        static /* bridge */ /* synthetic */ void g(SubscriptionUpdateParams r0, String r1) {
            r0.b = r1;
        }

        static /* bridge */ /* synthetic */ void h(SubscriptionUpdateParams r0, int r1) {
            r0.c = r1;
        }

        static /* bridge */ /* synthetic */ void i(SubscriptionUpdateParams r0, int r1) {
            r0.d = r1;
        }

        @Deprecated
        final int b() {
            return this.c;
        }

        final int c() {
            return this.d;
        }

        final String d() {
            return this.a;
        }

        final String e() {
            return this.b;
        }
    }

    public static class a {
        private String a;
        private String b;
        private List c;
        private ArrayList d;
        private boolean e;
        private SubscriptionUpdateParams.a f;

        /* synthetic */ a(x r1) {
            SubscriptionUpdateParams.a r2 = SubscriptionUpdateParams.a();
            SubscriptionUpdateParams.a.b(r2);
            this.f = r2;
        }

        @NonNull
        public BillingFlowParams a() {
            ArrayList r0 = this.d;
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            boolean r2 = false;
        L8:
            List r3 = this.c;
            if (r3 != null) goto L11;
        L13:
            boolean r4 = false;
        L14:
            if (r2 == true) goto L19;
            if (r4 == true) goto L19;
            throw new IllegalArgumentException("Details of the products must be provided.");
        L19:
            if (r2 == false) goto L24;
            if (r4 == false) goto L24;
            throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
        L24:
            c0 r5 = null;
            if (r2 == true) goto L27;
            b r6 = (b) this.c.get(0);
            int r7 = 0;
        L58:
            if (r7 >= this.c.size()) goto L72;
            b r8 = (b) this.c.get(r7);
            if (r8 == null) goto L71;
            if (r7 == 0) goto L69;
            if (r8.b().d().equals(r6.b().d()) == true) goto L69;
            if (r8.b().d().equals("play_pass_subs") == true) goto L69;
            throw new IllegalArgumentException("All products should have same ProductType.");
        L69:
            r7 = r7 + 1;
            goto L58
        L71:
            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
        L72:
            String r9 = r6.b().g();
            Iterator r10 = this.c.iterator();
        L74:
            if (r10.hasNext() == false) goto L84;
            b r11 = (b) r10.next();
            if (r6.b().d().equals("play_pass_subs") == true) goto L74;
            if (r11.b().d().equals("play_pass_subs") == true) goto L74;
            if (r9.equals(r11.b().g()) == true) goto L74;
            throw new IllegalArgumentException("All products must have the same package name.");
        L84:
            BillingFlowParams r12 = new BillingFlowParams(r5);
            if (r2 == true) goto L87;
        L88:
            if (r4 == true) goto L90;
        L92:
            r1 = false;
        L93:
            BillingFlowParams.j(r12, r1);
            BillingFlowParams.l(r12, this.a);
            BillingFlowParams.m(r12, this.b);
            BillingFlowParams.p(r12, this.f.a());
            ArrayList r13 = this.d;
            if (r13 == null) goto L96;
            ArrayList r14 = new ArrayList(r13);
        L97:
            BillingFlowParams.o(r12, r14);
            BillingFlowParams.k(r12, this.e);
            List r15 = this.c;
            if (r15 == null) goto L100;
            zzu r16 = zzu.zzj(r15);
        L101:
            BillingFlowParams.n(r12, r16);
            return r12;
        L100:
            r16 = zzu.zzk();
            goto L101
        L96:
            r14 = new ArrayList();
            goto L97
        L90:
            if (((b) this.c.get(0)).b().g().isEmpty() == true) goto L92;
        L87:
            if (((SkuDetails) this.d.get(0)).q().isEmpty() == false) goto L93;
        L27:
            if (this.d.contains(null) == true) goto L55;
            if (this.d.size() <= 1) goto L84;
            SkuDetails r17 = (SkuDetails) this.d.get(0);
            String r18 = r17.m();
            ArrayList r19 = this.d;
            int r20 = r19.size();
            int r110 = 0;
        L31:
            if (r110 >= r20) goto L42;
            SkuDetails r111 = (SkuDetails) r19.get(r110);
            if (r18.equals("play_pass_subs") == true) goto L41;
            if (r111.m().equals("play_pass_subs") == true) goto L41;
            if (r18.equals(r111.m()) == true) goto L41;
            throw new IllegalArgumentException("SKUs should have the same type.");
        L41:
            r110 = r110 + 1;
            goto L31
        L42:
            String r21 = r17.q();
            ArrayList r22 = this.d;
            int r23 = r22.size();
            int r112 = 0;
        L43:
            if (r112 >= r23) goto L84;
            SkuDetails r113 = (SkuDetails) r22.get(r112);
            if (r18.equals("play_pass_subs") == true) goto L53;
            if (r113.m().equals("play_pass_subs") == true) goto L53;
            if (r21.equals(r113.q()) == true) goto L53;
            throw new IllegalArgumentException("All SKUs must have the same package name.");
        L53:
            r112 = r112 + 1;
            goto L43
        L55:
            throw new IllegalArgumentException("SKU cannot be null.");
        L11:
            if (r3.isEmpty() == true) goto L13;
            r4 = true;
            goto L14
        L5:
            if (r0.isEmpty() == true) goto L7;
            r2 = true;
            goto L8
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

        @NonNull
        public a d(@NonNull List<b> r2) {
            this.c = new ArrayList(r2);
            return this;
        }

        @NonNull
        @Deprecated
        public a e(@NonNull SkuDetails r2) {
            ArrayList r0 = new ArrayList();
            r0.add(r2);
            this.d = r0;
            return this;
        }
    }

    public static final class b {
        private final ProductDetails a;
        private final String b;

        public static class a {
            private ProductDetails a;
            private String b;

            /* synthetic */ a(y r1) {
            }

            static /* bridge */ /* synthetic */ ProductDetails d(a r0) {
                return r0.a;
            }

            static /* bridge */ /* synthetic */ String e(a r0) {
                return r0.b;
            }

            @NonNull
            public b a() {
                zzm.zzc(this.a, "ProductDetails is required for constructing ProductDetailsParams.");
                zzm.zzc(this.b, "offerToken is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            @NonNull
            public a b(@NonNull String r1) {
                this.b = r1;
                return this;
            }

            @NonNull
            public a c(@NonNull ProductDetails r2) {
                this.a = r2;
                if (r2.b() == null) goto L5;
                r2.b().getClass();
                this.b = r2.b().d();
            L5:
                return this;
            }
        }

        /* synthetic */ b(a r1, z r2) {
            this.a = a.d(r1);
            this.b = a.e(r1);
        }

        @NonNull
        public static a a() {
            return new a(null);
        }

        @NonNull
        public final ProductDetails b() {
            return this.a;
        }

        @NonNull
        public final String c() {
            return this.b;
        }
    }

    /* synthetic */ BillingFlowParams(c0 r1) {
    }

    @NonNull
    public static a a() {
        return new a(null);
    }

    static /* bridge */ /* synthetic */ void j(BillingFlowParams r0, boolean r1) {
        r0.a = r1;
    }

    static /* bridge */ /* synthetic */ void k(BillingFlowParams r0, boolean r1) {
        r0.g = r1;
    }

    static /* bridge */ /* synthetic */ void l(BillingFlowParams r0, String r1) {
        r0.b = r1;
    }

    static /* bridge */ /* synthetic */ void m(BillingFlowParams r0, String r1) {
        r0.c = r1;
    }

    static /* bridge */ /* synthetic */ void n(BillingFlowParams r0, zzu r1) {
        r0.e = r1;
    }

    static /* bridge */ /* synthetic */ void o(BillingFlowParams r0, ArrayList r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void p(BillingFlowParams r0, SubscriptionUpdateParams r1) {
        r0.d = r1;
    }

    @Deprecated
    public final int b() {
        return this.d.b();
    }

    public final int c() {
        return this.d.c();
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    @Nullable
    public final String f() {
        return this.d.d();
    }

    @Nullable
    public final String g() {
        return this.d.e();
    }

    @NonNull
    public final ArrayList h() {
        ArrayList r0 = new ArrayList();
        r0.addAll(this.f);
        return r0;
    }

    @NonNull
    public final List i() {
        return this.e;
    }

    public final boolean q() {
        return this.g;
    }

    final boolean r() {
        if (this.b == null) goto L5;
        return true;
    L5:
        if (this.c == null) goto L7;
        return true;
    L7:
        if (this.d.e() == null) goto L9;
        return true;
    L9:
        if (this.d.b() == 0) goto L11;
        return true;
    L11:
        if (this.d.c() == 0) goto L13;
        return true;
    L13:
        if (this.a == false) goto L15;
        return true;
    L15:
        if (this.g == true) goto L25;
        return false;
    L25:
        return true;
    }
}
