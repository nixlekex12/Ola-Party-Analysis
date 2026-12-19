package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ProductDetails {
    private final String a;
    private final JSONObject b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;

    @Nullable
    private final String k;

    @Nullable
    private final List l;

    @Nullable
    private final List m;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
    }

    public static final class a {
        private final String a;
        private final long b;
        private final String c;
        private final String d;
        private final String e;
        private final zzu f;

        @Nullable
        private final Long g;

        @Nullable
        private final t0 h;

        @Nullable
        private final v0 i;

        @Nullable
        private final u0 j;

        a(JSONObject r5) throws JSONException {
            this.a = r5.optString("formattedPrice");
            this.b = r5.optLong("priceAmountMicros");
            this.c = r5.optString("priceCurrencyCode");
            this.d = r5.optString("offerIdToken");
            this.e = r5.optString("offerId");
            r5.optInt("offerType");
            JSONArray r0 = r5.optJSONArray("offerTags");
            ArrayList r1 = new ArrayList();
            if (r0 == null) goto L8;
            int r2 = 0;
        L6:
            if (r2 >= r0.length()) goto L8;
            r1.add(r0.getString(r2));
            r2 = r2 + 1;
        L8:
            this.f = zzu.zzj(r1);
            u0 r3 = null;
            if (r5.has("fullPriceMicros") == false) goto L11;
            Long r4 = Long.valueOf(r5.optLong("fullPriceMicros"));
        L12:
            this.g = r4;
            JSONObject r6 = r5.optJSONObject("discountDisplayInfo");
            if (r6 != null) goto L15;
            t0 r7 = null;
        L16:
            this.h = r7;
            JSONObject r8 = r5.optJSONObject("validTimeWindow");
            if (r8 != null) goto L19;
            v0 r9 = null;
        L20:
            this.i = r9;
            JSONObject r10 = r5.optJSONObject("limitedQuantityInfo");
            if (r10 == null) goto L24;
            r3 = new u0(r10);
        L24:
            this.j = r3;
            return;
        L19:
            r9 = new v0(r8);
            goto L20
        L15:
            r7 = new t0(r6);
            goto L16
        L11:
            r4 = null;
            goto L12
        }

        @NonNull
        public String a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        @NonNull
        public String c() {
            return this.c;
        }

        @NonNull
        public final String d() {
            return this.d;
        }
    }

    public static final class b {
        private final String a;
        private final long b;
        private final String c;
        private final String d;
        private final int e;
        private final int f;

        b(JSONObject r3) {
            this.d = r3.optString("billingPeriod");
            this.c = r3.optString("priceCurrencyCode");
            this.a = r3.optString("formattedPrice");
            this.b = r3.optLong("priceAmountMicros");
            this.f = r3.optInt("recurrenceMode");
            this.e = r3.optInt("billingCycleCount");
        }

        public int a() {
            return this.e;
        }

        @NonNull
        public String b() {
            return this.d;
        }

        @NonNull
        public String c() {
            return this.a;
        }

        public long d() {
            return this.b;
        }

        @NonNull
        public String e() {
            return this.c;
        }
    }

    public static class c {
        private final List a;

        c(JSONArray r5) {
            ArrayList r0 = new ArrayList();
            if (r5 == null) goto L11;
            int r1 = 0;
        L6:
            if (r1 >= r5.length()) goto L11;
            JSONObject r2 = r5.optJSONObject(r1);
            if (r2 == null) goto L10;
            r0.add(new b(r2));
        L10:
            r1 = r1 + 1;
        L11:
            this.a = r0;
        }

        @NonNull
        public List<b> a() {
            return this.a;
        }
    }

    public static final class d {
        private final String a;

        @Nullable
        private final String b;
        private final String c;
        private final c d;
        private final List e;

        @Nullable
        private final s0 f;

        d(JSONObject r5) throws JSONException {
            this.a = r5.optString("basePlanId");
            String r0 = r5.optString("offerId");
            s0 r2 = null;
            if (true != r0.isEmpty()) goto L5;
            r0 = null;
        L5:
            this.b = r0;
            this.c = r5.getString("offerIdToken");
            this.d = new c(r5.getJSONArray("pricingPhases"));
            JSONObject r1 = r5.optJSONObject("installmentPlanDetails");
            if (r1 == null) goto L9;
            r2 = new s0(r1);
        L9:
            this.f = r2;
            ArrayList r3 = new ArrayList();
            JSONArray r6 = r5.optJSONArray("offerTags");
            if (r6 == null) goto L15;
            int r4 = 0;
        L13:
            if (r4 >= r6.length()) goto L15;
            r3.add(r6.getString(r4));
            r4 = r4 + 1;
        L15:
            this.e = r3;
        }

        @NonNull
        public String a() {
            return this.c;
        }

        @NonNull
        public c b() {
            return this.d;
        }
    }

    ProductDetails(String r7) throws JSONException {
        this.a = r7;
        JSONObject r0 = new JSONObject(r7);
        this.b = r0;
        String r8 = r0.optString("productId");
        this.c = r8;
        String r1 = r0.optString("type");
        this.d = r1;
        if (TextUtils.isEmpty(r8) == true) goto L36;
        if (TextUtils.isEmpty(r1) == true) goto L34;
        this.e = r0.optString("title");
        this.f = r0.optString("name");
        this.g = r0.optString("description");
        this.i = r0.optString("packageDisplayName");
        this.j = r0.optString("iconUrl");
        this.h = r0.optString("skuDetailsToken");
        this.k = r0.optString("serializedDocid");
        JSONArray r9 = r0.optJSONArray("subscriptionOfferDetails");
        int r2 = 0;
        if (r9 == null) goto L14;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L10:
        if (r4 >= r9.length()) goto L12;
        r3.add(new d(r9.getJSONObject(r4)));
        r4 = r4 + 1;
        goto L10
    L12:
        this.l = r3;
    L21:
        JSONObject r10 = this.b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray r5 = this.b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList r6 = new ArrayList();
        if (r5 != null) goto L24;
        if (r10 == null) goto L31;
        r6.add(new a(r10));
        this.m = r6;
        return;
    L31:
        this.m = null;
        return;
    L24:
        if (r2 >= r5.length()) goto L26;
        r6.add(new a(r5.getJSONObject(r2)));
        r2 = r2 + 1;
        goto L24
    L26:
        this.m = r6;
        return;
    L14:
        if (r1.equals("subs") == false) goto L16;
    L19:
        ArrayList r11 = new ArrayList();
    L20:
        this.l = r11;
        goto L21
    L16:
        if (r1.equals("play_pass_subs") == true) goto L19;
        r11 = null;
        goto L20
    L34:
        throw new IllegalArgumentException("Product type cannot be empty.");
    L36:
        throw new IllegalArgumentException("Product id cannot be empty.");
    }

    @NonNull
    public String a() {
        return this.g;
    }

    @Nullable
    public a b() {
        List r0 = this.m;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.isEmpty() == false) goto L7;
        return null;
    L7:
        return (a) this.m.get(0);
    }

    @NonNull
    public String c() {
        return this.c;
    }

    @NonNull
    public String d() {
        return this.d;
    }

    @Nullable
    public List<d> e() {
        return this.l;
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof ProductDetails) == true) goto L10;
        return false;
    L10:
        return TextUtils.equals(this.a, ((ProductDetails) r2).a);
    }

    @NonNull
    public String f() {
        return this.e;
    }

    @NonNull
    public final String g() {
        return this.b.optString("packageName");
    }

    final String h() {
        return this.h;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Nullable
    public String i() {
        return this.k;
    }

    @NonNull
    public String toString() {
        return "ProductDetails{jsonString='" + this.a + "', parsedJson=" + this.b.toString() + ", productId='" + this.c + "', productType='" + this.d + "', title='" + this.e + "', productDetailsToken='" + this.h + "', subscriptionOfferDetails=" + String.valueOf(this.l) + "}";
    }
}
