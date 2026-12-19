package com.facebook.appevents.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.c0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.t;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class h {

    @NotNull
    public static final h a = null;
    private static final String b = null;

    @NotNull
    private static final c0 c = null;

    @Metadata
    private static final class a {

        @NotNull
        private BigDecimal a;

        @NotNull
        private Currency b;

        @NotNull
        private Bundle c;

        public a(@NotNull BigDecimal r2, @NotNull Currency r3, @NotNull Bundle r4) {
            Intrinsics.checkNotNullParameter(r2, "purchaseAmount");
            Intrinsics.checkNotNullParameter(r3, "currency");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final Currency a() {
            return this.b;
        }

        @NotNull
        public final Bundle b() {
            return this.c;
        }

        @NotNull
        public final BigDecimal c() {
            return this.a;
        }
    }

    static {
        a = new h();
        b = h.class.getCanonicalName();
        c = new c0(w.l());
    }

    private h() {
    }

    private final a a(String r2, String r3) {
        return b(r2, r3, new HashMap());
    }

    private final a b(String r7, String r8, Map<String, String> r9) {
        JSONObject r1 = new JSONObject(r7);     // Catch: JSONException -> L17
        JSONObject r10 = new JSONObject(r8);     // Catch: JSONException -> L17
        boolean r2 = true;
        Bundle r11 = new Bundle(1);     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_product_id", r1.getString("productId"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_purchase_time", r1.getString("purchaseTime"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_purchase_token", r1.getString("purchaseToken"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_package_name", r1.optString("packageName"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_product_title", r10.optString("title"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_product_description", r10.optString("description"));     // Catch: JSONException -> L17
        String r3 = r10.optString("type");     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_product_type", r3);     // Catch: JSONException -> L17
        if (Intrinsics.c(r3, "subs") == false) goto L11;
        r11.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(r1.optBoolean("autoRenewing", false)));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_iap_subs_period", r10.optString("subscriptionPeriod"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_free_trial_period", r10.optString("freeTrialPeriod"));     // Catch: JSONException -> L17
        String r4 = r10.optString("introductoryPriceCycles");     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r4, "introductoryPriceCycles");     // Catch: JSONException -> L17
        if (r4.length() == 0) goto L9;
        r2 = false;
    L9:
        if (r2 == true) goto L11;
        r11.putCharSequence("fb_intro_price_amount_micros", r10.optString("introductoryPriceAmountMicros"));     // Catch: JSONException -> L17
        r11.putCharSequence("fb_intro_price_cycles", r4);     // Catch: JSONException -> L17
    L11:
        Iterator<Map.Entry<String, String>> r12 = r9.entrySet().iterator();     // Catch: JSONException -> L17
    L13:
        if (r12.hasNext() == false) goto L15;
        Map.Entry<String, String> r0 = r12.next();     // Catch: JSONException -> L17
        r11.putCharSequence(r0.getKey(), r0.getValue());     // Catch: JSONException -> L17
        goto L13
    L15:
        BigDecimal r5 = new BigDecimal(r10.getLong("price_amount_micros") / 1000000.0d);     // Catch: JSONException -> L17
        Currency r13 = Currency.getInstance(r10.getString("price_currency_code"));     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r13, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");     // Catch: JSONException -> L17
        return new a(r5, r13, r11);
    L17:
        e = move-exception;
        Log.e(b, "Error parsing in-app subscription data.", e);
        return null;
    }

    @JvmStatic
    public static final boolean c() {
        t r0 = FetchedAppSettingsManager.f(w.m());
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (w.p() == false) goto L9;
        if (r0.g() == false) goto L9;
        return true;
    }

    @JvmStatic
    public static final void d() {
        Context r0 = w.l();
        String r1 = w.m();
        if (w.p() == true) goto L5;
        return;
    L5:
        if ((r0 instanceof Application) == false) goto L7;
        AppEventsLogger.b.a((Application) r0, r1);
        return;
    L7:
        Log.w(b, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
    }

    @JvmStatic
    public static final void e(@Nullable String r4, long r5) {
        Context r0 = w.l();
        t r1 = FetchedAppSettingsManager.q(w.m(), false);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.a() == true) goto L7;
        return;
    L7:
        if (r5 <= 0) goto L12;
        c0 r2 = new c0(r0);
        Bundle r3 = new Bundle(1);
        r3.putCharSequence("fb_aa_time_spent_view_name", r4);
        r2.c("fb_aa_time_spent_on_view", r5, r3);
        return;
    }

    @JvmStatic
    public static final void f(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "purchase");
        Intrinsics.checkNotNullParameter(r3, "skuDetails");
        if (c() == true) goto L5;
        return;
    L5:
        a r5 = a.a(r2, r3);
        if (r5 != null) goto L8;
        return;
    L8:
        boolean r0 = false;
        if (r4 == false) goto L13;
        s r6 = s.a;
        if (s.d("app_events_if_auto_log_subs", w.m(), false) == false) goto L13;
        r0 = true;
    L13:
        if (r0 == true) goto L15;
        c.j(r5.c(), r5.a(), r5.b());
        return;
    L15:
        if (com.facebook.appevents.iap.i.a.m(r3) == false) goto L17;
        String r7 = "StartTrial";
    L18:
        c.i(r7, r5.c(), r5.a(), r5.b());
        return;
    L17:
        r7 = "Subscribe";
        goto L18
    }
}
