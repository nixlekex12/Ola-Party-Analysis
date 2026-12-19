package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SkuDetails {
    private final String a;
    private final JSONObject b;

    public SkuDetails(@NonNull String r2) throws JSONException {
        this.a = r2;
        JSONObject r0 = new JSONObject(r2);
        this.b = r0;
        if (TextUtils.isEmpty(r0.optString("productId")) == true) goto L10;
        if (TextUtils.isEmpty(r0.optString("type")) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("SkuType cannot be empty.");
    L10:
        throw new IllegalArgumentException("SKU cannot be empty.");
    }

    @NonNull
    public String a() {
        return this.b.optString("description");
    }

    @NonNull
    public String b() {
        return this.b.optString("freeTrialPeriod");
    }

    @NonNull
    public String c() {
        return this.b.optString("introductoryPrice");
    }

    public long d() {
        return this.b.optLong("introductoryPriceAmountMicros");
    }

    public int e() {
        return this.b.optInt("introductoryPriceCycles");
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof SkuDetails) == true) goto L10;
        return false;
    L10:
        return TextUtils.equals(this.a, ((SkuDetails) r2).a);
    }

    @NonNull
    public String f() {
        return this.b.optString("introductoryPricePeriod");
    }

    @NonNull
    public String g() {
        return this.b.optString("price");
    }

    public long h() {
        return this.b.optLong("price_amount_micros");
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String i() {
        return this.b.optString("price_currency_code");
    }

    @NonNull
    public String j() {
        return this.b.optString("productId");
    }

    @NonNull
    public String k() {
        return this.b.optString("subscriptionPeriod");
    }

    @NonNull
    public String l() {
        return this.b.optString("title");
    }

    @NonNull
    public String m() {
        return this.b.optString("type");
    }

    public int n() {
        return this.b.optInt("offer_type");
    }

    @NonNull
    public String o() {
        return this.b.optString("offer_id");
    }

    @NonNull
    public String p() {
        String r0 = this.b.optString("offerIdToken");
        if (r0.isEmpty() == true) goto L5;
        return r0;
    L5:
        return this.b.optString("offer_id_token");
    }

    @NonNull
    public final String q() {
        return this.b.optString("packageName");
    }

    @NonNull
    public String r() {
        return this.b.optString("serializedDocid");
    }

    final String s() {
        return this.b.optString("skuDetailsToken");
    }

    @NonNull
    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.a));
    }
}
