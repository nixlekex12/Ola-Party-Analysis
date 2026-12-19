package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Purchase {
    private final String a;
    private final String b;
    private final JSONObject c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PurchaseState {
    }

    public Purchase(@NonNull String r1, @NonNull String r2) throws JSONException {
        this.a = r1;
        this.b = r2;
        this.c = new JSONObject(r1);
    }

    @NonNull
    public String a() {
        return this.a;
    }

    public int b() {
        if (this.c.optInt("purchaseState", 1) == 4) goto L5;
        return 1;
    L5:
        return 2;
    }

    @NonNull
    public String c() {
        JSONObject r0 = this.c;
        return r0.optString("token", r0.optString("purchaseToken"));
    }

    @NonNull
    public String d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Purchase) == true) goto L8;
        return false;
    L8:
        Purchase r6 = (Purchase) r5;
        if (TextUtils.equals(this.a, r6.a()) == true) goto L11;
    L13:
        return false;
    L11:
        if (TextUtils.equals(this.b, r6.d()) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.a));
    }
}
