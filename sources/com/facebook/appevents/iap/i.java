package com.facebook.appevents.iap;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import com.facebook.w;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class i {

    @NotNull
    public static final i a = null;

    @NotNull
    private static final HashMap<String, Method> b = null;

    @NotNull
    private static final HashMap<String, Class<?>> c = null;
    private static final String d = null;
    private static final SharedPreferences e = null;
    private static final SharedPreferences f = null;

    static {
        a = new i();
        b = new HashMap();
        c = new HashMap();
        d = w.l().getPackageName();
        e = w.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
        f = w.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
    }

    private i() {
    }

    @JvmStatic
    @Nullable
    public static final Object a(@NotNull Context r9, @Nullable IBinder r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r9, "context");     // Catch: Throwable -> L7
        return a.n(r9, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{r10});
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    @JvmStatic
    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L17;
        return;
    L17:
        long r2 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L14
        SharedPreferences r4 = e;     // Catch: Throwable -> L14
        long r7 = r4.getLong("LAST_CLEARED_TIME", 0);     // Catch: Throwable -> L14
        if (r7 != 0) goto L10;
        SharedPreferences.Editor r1 = r4.edit().putLong("LAST_CLEARED_TIME", r2);     // Catch: Throwable -> L14
    L8:
        r1.apply();     // Catch: Throwable -> L14
        return;
    L10:
        if ((r2 - r7) <= 604800) goto L19;
        r1 = r4.edit().clear().putLong("LAST_CLEARED_TIME", r2);     // Catch: Throwable -> L14
        goto L8
    L19:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
    }

    private final ArrayList<String> c(ArrayList<String> r17) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return null;
    L23:
        ArrayList<String> r0 = new ArrayList();     // Catch: Throwable -> L19
        SharedPreferences.Editor r2 = f.edit();     // Catch: Throwable -> L19
        long r3 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L19
        Iterator<String> r7 = r17.iterator();     // Catch: Throwable -> L19
    L7:
        if (r7.hasNext() == false) goto L17;
        String r8 = r7.next();     // Catch: Throwable -> L19
        JSONObject r9 = new JSONObject(r8);     // Catch: JSONException -> L22 Throwable -> L19
        String r10 = r9.getString("productId");     // Catch: JSONException -> L22 Throwable -> L19
        long r11 = r9.getLong("purchaseTime");     // Catch: JSONException -> L22 Throwable -> L19
        String r12 = r9.getString("purchaseToken");     // Catch: JSONException -> L22 Throwable -> L19
        if ((r3 - (r11 / 1000)) > 86400) goto L7;
        if (Intrinsics.c(f.getString(r10, ""), r12) == true) goto L7;
        r2.putString(r10, r12);     // Catch: JSONException -> L22 Throwable -> L19
        r0.add(r8);     // Catch: JSONException -> L22 Throwable -> L19
        goto L7
    L17:
        r2.apply();     // Catch: Throwable -> L19
        return r0;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final Class<?> d(Context r4, String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
        return null;
    L15:
        HashMap<String, Class<?>> r0 = c;     // Catch: Throwable -> L12
        Class<?> r2 = r0.get(r5);     // Catch: Throwable -> L12
        if (r2 == null) goto L8;
        return r2;
    L8:
        Class<?> r6 = m.b(r4, r5);     // Catch: Throwable -> L12
        if (r6 == null) goto L11;
        r0.put(r5, r6);     // Catch: Throwable -> L12
    L11:
        return r6;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final Method e(Class<?> r12, String r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L42;
        return null;
    L42:
        HashMap<String, Method> r1 = b;     // Catch: Throwable -> L39
        Method r3 = r1.get(r13);     // Catch: Throwable -> L39
        if (r3 == null) goto L10;
        return r3;
    L10:
        switch(r13.hashCode()) {
            case -1801122596: goto L29;
            case -1450694211: goto L25;
            case -1123215065: goto L21;
            case -594356707: goto L17;
            case -573310373: goto L13;
            default: goto L32;
        };
    L32:
        Class[] r4 = null;
    L33:
        if (r4 != null) goto L35;
        Method r14 = m.c(r12, r13, new Class[]{null});     // Catch: Throwable -> L39
    L36:
        if (r14 == null) goto L38;
        r1.put(r13, r14);     // Catch: Throwable -> L39
    L38:
        return r14;
    L35:
        m r0 = m.a;     // Catch: Throwable -> L39
        r14 = m.c(r12, r13, (Class[]) Arrays.copyOf(r4, r4.length));     // Catch: Throwable -> L39
        goto L36
    L13:
        if (r13.equals("getSkuDetails") == false) goto L32;
        Class r5 = Integer.TYPE;     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r5, "TYPE");     // Catch: Throwable -> L39
        r4 = new Class[]{r5, String.class, String.class, Bundle.class};     // Catch: Throwable -> L39
        goto L33
    L17:
        if (r13.equals("getPurchaseHistory") == false) goto L32;
        Class r10 = Integer.TYPE;     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r10, "TYPE");     // Catch: Throwable -> L39
        r4 = new Class[]{r10, String.class, String.class, String.class, Bundle.class};     // Catch: Throwable -> L39
        goto L33
    L21:
        if (r13.equals("asInterface") == false) goto L32;
        r4 = new Class[]{IBinder.class};     // Catch: Throwable -> L39
        goto L33
    L25:
        if (r13.equals("isBillingSupported") == false) goto L32;
        Class r6 = Integer.TYPE;     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r6, "TYPE");     // Catch: Throwable -> L39
        r4 = new Class[]{r6, String.class, String.class};     // Catch: Throwable -> L39
        goto L33
    L29:
        if (r13.equals("getPurchases") == false) goto L32;
        Class r7 = Integer.TYPE;     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r7, "TYPE");     // Catch: Throwable -> L39
        r4 = new Class[]{r7, String.class, String.class, String.class};     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final ArrayList<String> f(Context r19, Object r20, String r21) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L38;
        return null;
    L38:
        ArrayList<String> r0 = new ArrayList();     // Catch: Throwable -> L32
        if (o(r19, r20, r21) == false) goto L31;
        String r3 = null;
        int r4 = 0;
        boolean r5 = false;
    L8:
        Object r6 = n(r19, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", r20, new Object[]{6, d, r21, r3, new Bundle()});     // Catch: Throwable -> L32
        if (r6 == null) goto L26;
        long r7 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L32
        Bundle r8 = (Bundle) r6;     // Catch: Throwable -> L32
        if (r8.getInt("RESPONSE_CODE") != 0) goto L26;
        ArrayList<String> r10 = r8.getStringArrayList("INAPP_PURCHASE_DATA_LIST");     // Catch: Throwable -> L32
        if (r10 == null) goto L26;
        Iterator<String> r11 = r10.iterator();     // Catch: Throwable -> L32
    L17:
        if (r11.hasNext() == false) goto L24;
        String r12 = r11.next();     // Catch: Throwable -> L32
        if ((r7 - (new JSONObject(r12).getLong("purchaseTime") / 1000)) > 1200) goto L21;
        r0.add(r12);     // Catch: JSONException -> L35 Throwable -> L32
        r4 = r4 + 1;
        goto L17
    L21:
        r5 = true;
    L24:
        r3 = r8.getString("INAPP_CONTINUATION_TOKEN");     // Catch: Throwable -> L32
    L28:
        if (r4 >= 30) goto L31;
        if (r3 == null) goto L31;
        if (r5 == false) goto L8;
    L26:
        r3 = null;
    L31:
        return r0;
    L32:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<String> g(@NotNull Context r6, @Nullable Object r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L19;
        return null;
    L19:
        Intrinsics.checkNotNullParameter(r6, "context");     // Catch: Throwable -> L16
        ArrayList<String> r1 = new ArrayList();     // Catch: Throwable -> L16
        if (r7 != null) goto L8;
        return r1;
    L8:
        i r3 = a;     // Catch: Throwable -> L16
        Class<?> r4 = r3.d(r6, "com.android.vending.billing.IInAppBillingService");     // Catch: Throwable -> L16
        if (r4 != null) goto L12;
        return r1;
    L12:
        if (r3.e(r4, "getPurchaseHistory") != null) goto L14;
        return r1;
    L14:
        return r3.c(r3.f(r6, r7, "inapp"));
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    private final ArrayList<String> h(Context r13, Object r14, String r15) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return null;
    L27:
        ArrayList<String> r0 = new ArrayList();     // Catch: Throwable -> L24
        if (r14 != null) goto L9;
        return r0;
    L9:
        if (o(r13, r14, r15) == false) goto L23;
        String r3 = null;
        int r4 = 0;
    L11:
        Object r5 = n(r13, "com.android.vending.billing.IInAppBillingService", "getPurchases", r14, new Object[]{3, d, r15, r3});     // Catch: Throwable -> L24
        if (r5 == null) goto L19;
        Bundle r6 = (Bundle) r5;     // Catch: Throwable -> L24
        if (r6.getInt("RESPONSE_CODE") != 0) goto L19;
        ArrayList<String> r7 = r6.getStringArrayList("INAPP_PURCHASE_DATA_LIST");     // Catch: Throwable -> L24
        if (r7 == null) goto L23;
        r4 = r4 + r7.size();     // Catch: Throwable -> L24
        r0.addAll(r7);     // Catch: Throwable -> L24
        r3 = r6.getString("INAPP_CONTINUATION_TOKEN");     // Catch: Throwable -> L24
    L21:
        if (r4 >= 30) goto L23;
        if (r3 != null) goto L11;
    L19:
        r3 = null;
    L23:
        return r0;
    L24:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<String> i(@NotNull Context r4, @Nullable Object r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r4, "context");     // Catch: Throwable -> L7
        i r1 = a;     // Catch: Throwable -> L7
        return r1.c(r1.h(r4, r5, "inapp"));
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<String> j(@NotNull Context r4, @Nullable Object r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r4, "context");     // Catch: Throwable -> L7
        i r1 = a;     // Catch: Throwable -> L7
        return r1.c(r1.h(r4, r5, "subs"));
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> k(@NotNull Context r6, @NotNull ArrayList<String> r7, @Nullable Object r8, boolean r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.checkNotNullParameter(r6, "context");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullParameter(r7, "skuList");     // Catch: Throwable -> L13
        Map<String, String> r1 = a.p(r7);     // Catch: Throwable -> L13
        ArrayList<String> r3 = new ArrayList();     // Catch: Throwable -> L13
        Iterator<String> r10 = r7.iterator();     // Catch: Throwable -> L13
    L7:
        if (r10.hasNext() == false) goto L11;
        String r4 = r10.next();     // Catch: Throwable -> L13
        if (r1.containsKey(r4) == true) goto L7;
        r3.add(r4);     // Catch: Throwable -> L13
        goto L7
    L11:
        r1.putAll(a.l(r6, r3, r8, r9));     // Catch: Throwable -> L13
        return r1;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    private final Map<String, String> l(Context r12, ArrayList<String> r13, Object r14, boolean r15) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L33;
        return null;
    L33:
        Map<String, String> r0 = new LinkedHashMap();     // Catch: Throwable -> L30
        if (r14 != null) goto L8;
    L29:
        return r0;
    L8:
        if (r13.isEmpty() == true) goto L29;
        Bundle r2 = new Bundle();     // Catch: Throwable -> L30
        r2.putStringArrayList("ITEM_ID_LIST", r13);     // Catch: Throwable -> L30
        Object[] r9 = new Object[4];     // Catch: Throwable -> L30
        int r10 = 0;
        r9[0] = 3;     // Catch: Throwable -> L30
        r9[1] = d;     // Catch: Throwable -> L30
        if (r15 == false) goto L13;
        Object r16 = "subs";
    L14:
        r9[2] = r16;     // Catch: Throwable -> L30
        r9[3] = r2;     // Catch: Throwable -> L30
        Object r17 = n(r12, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", r14, r9);     // Catch: Throwable -> L30
        if (r17 == null) goto L29;
        Bundle r18 = (Bundle) r17;     // Catch: Throwable -> L30
        if (r18.getInt("RESPONSE_CODE") != 0) goto L29;
        ArrayList<String> r19 = r18.getStringArrayList("DETAILS_LIST");     // Catch: Throwable -> L30
        if (r19 != null) goto L21;
    L28:
        q(r0);     // Catch: Throwable -> L30
        goto L29
    L21:
        if (r13.size() != r19.size()) goto L28;
        int r110 = r13.size() - 1;     // Catch: Throwable -> L30
        if (r110 < 0) goto L28;
    L24:
        int r111 = r10 + 1;     // Catch: Throwable -> L30
        String r3 = r13.get(r10);     // Catch: Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r3, "skuList[i]");     // Catch: Throwable -> L30
        String r4 = r19.get(r10);     // Catch: Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r4, "skuDetailsList[i]");     // Catch: Throwable -> L30
        r0.put(r3, r4);     // Catch: Throwable -> L30
        if (r111 > r110) goto L28;
        r10 = r111;
        goto L24
    L13:
        r16 = "inapp";
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final Object n(Context r3, String r4, String r5, Object r6, Object[] r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return null;
    L16:
        Class<?> r8 = d(r3, r4);     // Catch: Throwable -> L13
        if (r8 != null) goto L8;
        return null;
    L8:
        Method r9 = e(r8, r5);     // Catch: Throwable -> L13
        if (r9 != null) goto L11;
        return null;
    L11:
        m r10 = m.a;     // Catch: Throwable -> L13
        return m.e(r8, r9, r6, Arrays.copyOf(r7, r7.length));
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final boolean o(Context r10, Object r11, String r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return false;
    L5:
        if (r11 != null) goto L17;
        return false;
    L17:
        Object r13 = n(r10, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", r11, new Object[]{3, d, r12});     // Catch: Throwable -> L14
        if (r13 == null) goto L19;
        if (((Integer) r13).intValue() != 0) goto L20;
        return true;
    L20:
        return false;
    L19:
        return false;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final Map<String, String> p(ArrayList<String> r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return null;
    L18:
        LinkedHashMap r0 = new LinkedHashMap();     // Catch: Throwable -> L15
        long r2 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L15
        Iterator<String> r14 = r13.iterator();     // Catch: Throwable -> L15
    L7:
        if (r14.hasNext() == false) goto L14;
        String r4 = r14.next();     // Catch: Throwable -> L15
        String r6 = e.getString(r4, null);     // Catch: Throwable -> L15
        if (r6 == null) goto L7;
        List r5 = kotlin.text.h.J0(r6, new String[]{";"}, false, 2, 2, null);     // Catch: Throwable -> L15
        if ((r2 - Long.parseLong((String) r5.get(0))) >= 43200) goto L7;
        Intrinsics.checkNotNullExpressionValue(r4, "sku");     // Catch: Throwable -> L15
        r0.put(r4, r5.get(1));     // Catch: Throwable -> L15
        goto L7
    L14:
        return r0;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final void q(Map<String, String> r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return;
    L14:
        long r0 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L11
        SharedPreferences.Editor r2 = e.edit();     // Catch: Throwable -> L11
        Iterator<Map.Entry<String, String>> r9 = r8.entrySet().iterator();     // Catch: Throwable -> L11
    L7:
        if (r9.hasNext() == false) goto L9;
        Map.Entry<String, String> r3 = r9.next();     // Catch: Throwable -> L11
        r2.putString(r3.getKey(), r0 + ';' + r3.getValue());     // Catch: Throwable -> L11
        goto L7
    L9:
        r2.apply();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final boolean m(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return false;
    L21:
        Intrinsics.checkNotNullParameter(r3, "skuDetail");     // Catch: Throwable -> L15
        String r4 = new JSONObject(r3).optString("freeTrialPeriod");     // Catch: JSONException -> L18 Throwable -> L15
        if (r4 == null) goto L22;
        if (r4.length() <= 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L23;
        return true;
    L23:
        return false;
    L11:
        r5 = false;
        goto L12
        goto L24
    L22:
        return false;
    L24:
        return false;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
