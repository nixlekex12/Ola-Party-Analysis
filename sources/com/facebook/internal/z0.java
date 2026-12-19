package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class z0 {

    @NotNull
    public static final z0 a = null;
    private static int b;
    private static long c;
    private static long d;
    private static long e;

    @NotNull
    private static String f;

    @NotNull
    private static String g;

    @NotNull
    private static String h;

    @Nullable
    private static String i;

    @Nullable
    private static Locale j;

    @Metadata
    public interface a {
        void a(@Nullable JSONObject r1);

        void b(@Nullable FacebookException r1);
    }

    static {
        a = new z0();
        c = -1;
        d = -1;
        e = -1;
        f = "";
        g = "";
        h = "NoCarrier";
        i = "";
    }

    private z0() {
    }

    @JvmStatic
    public static final long A(@NotNull Uri r8) {
        Intrinsics.checkNotNullParameter(r8, "contentUri");
        Cursor r0 = null;
        r0 = com.facebook.w.l().getContentResolver().query(r8, null, null, null, null);     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        return 0;
    L7:
        int r9 = r0.getColumnIndex("_size");     // Catch: Throwable -> L10
        r0.moveToFirst();     // Catch: Throwable -> L10
        long r1 = r0.getLong(r9);     // Catch: Throwable -> L10
        r0.close();
        return r1;
    L10:
        th = move-exception;
        if (r0 == null) goto L14;
        r0.close();
    L14:
        throw th;
    }

    private final void A0(Context r3) {
        if (Intrinsics.c(h, "NoCarrier") == true) goto L11;
        return;
    L11:
        Object r4 = r3.getSystemService("phone");     // Catch: Exception -> L10
        if (r4 == null) goto L8;
        String r5 = ((TelephonyManager) r4).getNetworkOperatorName();     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r5, "telephonyManager.networkOperatorName");     // Catch: Exception -> L10
        h = r5;     // Catch: Exception -> L10
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");     // Catch: Exception -> L10
    }

    @JvmStatic
    @NotNull
    public static final Locale B() {
        Locale r0 = O();
        if (r0 != null) goto L6;
        Locale r1 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r1, "getDefault()");
        return r1;
    L6:
        return r0;
    }

    private final void B0(Context r6) {
        if (c != (-1)) goto L5;
    L6:
        c = System.currentTimeMillis();
        C0();
        A0(r6);
        D0();
        x0();
        return;
    L5:
        if ((System.currentTimeMillis() - c) >= 1800000) goto L6;
    }

    private final String C() {
        AccessToken r0 = AccessToken.Companion.i();
        if (r0 != null) goto L5;
    L7:
        return "facebook";
    L5:
        if (r0.getGraphDomain() == null) goto L7;
        return r0.getGraphDomain();
    }

    private final void C0() {
        TimeZone r0 = TimeZone.getDefault();     // Catch: Throwable -> L4
        String r1 = r0.getDisplayName(r0.inDaylightTime(new Date()), 0);     // Catch: Throwable -> L4
        Intrinsics.checkNotNullExpressionValue(r1, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");     // Catch: Throwable -> L4
        f = r1;     // Catch: Throwable -> L4
        String r2 = r0.getID();     // Catch: Throwable -> L4
        Intrinsics.checkNotNullExpressionValue(r2, "tz.id");     // Catch: Throwable -> L4
        g = r2;     // Catch: Throwable -> L4
        return;
    }

    @JvmStatic
    @Nullable
    public static final JSONObject D() {
        if (com.facebook.internal.instrument.crashshield.a.d(z0.class) == false) goto L16;
        return null;
    L16:
        String r1 = com.facebook.w.l().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);     // Catch: Throwable -> L10
        if (r1 != null) goto L14;
    L9:
        return null;
    L14:
        return new JSONObject(r1);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, z0.class);
        return null;
    }

    private final void D0() {
        if (s() == false) goto L5;
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L7
        d = ((long) r1.getBlockCount()) * ((long) r1.getBlockSize());     // Catch: Exception -> L7
    L5:
        d = l(d);     // Catch: Exception -> L7
        return;
    }

    @JvmStatic
    public static final void E0(@Nullable Runnable r1) {
        com.facebook.w.u().execute(r1);     // Catch: Exception -> L4
        return;
    }

    @JvmStatic
    @NotNull
    public static final String F(@Nullable String r6) {
        String r0 = com.facebook.w.v();
        if (r6 != null) goto L6;
        return r0;
    L6:
        if (Intrinsics.c(r6, "gaming") == false) goto L10;
        boolean r3 = false;
        int r4 = 4;
        Object r5 = null;
        String r1 = "facebook.com";
        String r2 = "fb.gg";
    L12:
        return kotlin.text.h.J(r0, r1, r2, r3, r4, r5);
    L10:
        if (Intrinsics.c(r6, "instagram") == false) goto L13;
        r3 = false;
        r4 = 4;
        r5 = null;
        r1 = "facebook.com";
        r2 = "instagram.com";
        goto L12
    L13:
        return r0;
    }

    @JvmStatic
    public static final void F0(@NotNull JSONObject r3, @Nullable b r4, @Nullable String r5, boolean r6, @NotNull Context r7) throws JSONException {
        Intrinsics.checkNotNullParameter(r3, "params");
        Intrinsics.checkNotNullParameter(r7, "context");
        FeatureManager r0 = FeatureManager.a;
        FeatureManager.Feature r1 = FeatureManager.Feature.ServiceUpdateCompliance;
        if (FeatureManager.g(r1) == true) goto L5;
        r3.put("anon_id", r5);
    L5:
        boolean r2 = true;
        r3.put("application_tracking_enabled", !r6);
        r3.put("advertiser_id_collection_enabled", com.facebook.w.k());
        if (r4 != null) goto L8;
        return;
    L8:
        if (FeatureManager.g(r1) == false) goto L11;
        a.c(r3, r4, r5, r7);
    L11:
        if (r4.j() == null) goto L17;
        if (FeatureManager.g(r1) == false) goto L15;
        a.d(r3, r4, r7);
        goto L17
    L15:
        r3.put("attribution", r4.j());
    L17:
        if (r4.h() == null) goto L20;
        r3.put("advertiser_id", r4.h());
        r3.put("advertiser_tracking_enabled", !r4.l());
    L20:
        if (r4.l() == true) goto L28;
        String r8 = com.facebook.appevents.f0.b();
        if (r8.length() == 0) goto L25;
        r2 = false;
    L25:
        if (r2 == true) goto L28;
        r3.put("ud", r8);
    L28:
        if (r4.i() == null) goto L32;
        r3.put("installer_package", r4.i());
        return;
    }

    private final GraphRequest G(String r4) {
        Bundle r0 = new Bundle();
        r0.putString("fields", N(C()));
        r0.putString("access_token", r4);
        GraphRequest r5 = GraphRequest.n.y(null, null);
        r5.J(r0);
        r5.I(HttpMethod.GET);
        return r5;
    }

    @JvmStatic
    public static final void G0(@NotNull JSONObject r6, @NotNull Context r7) throws JSONException {
        Intrinsics.checkNotNullParameter(r6, "params");
        Intrinsics.checkNotNullParameter(r7, "appContext");
        JSONArray r0 = new JSONArray();
        r0.put("a2");
        a.B0(r7);
        String r1 = r7.getPackageName();
        int r2 = 0;
        int r3 = -1;
        PackageInfo r4 = r7.getPackageManager().getPackageInfo(r1, 0);     // Catch: PackageManager.NameNotFoundException -> L42
        if (r4 != null) goto L6;
        return;
    L6:
        r3 = r4.versionCode;     // Catch: PackageManager.NameNotFoundException -> L42
        i = r4.versionName;     // Catch: PackageManager.NameNotFoundException -> L42
    L7:
        r0.put(r1);
        r0.put(r3);
        r0.put(i);
        r0.put(Build.VERSION.RELEASE);
        r0.put(Build.MODEL);
        Locale r5 = r7.getResources().getConfiguration().locale;     // Catch: Exception -> L10
    L11:
        j = r5;
        StringBuilder r8 = new StringBuilder();
        Locale r9 = j;
        String r10 = "";
        if (r9 != null) goto L14;
    L13:
        String r11 = "";
    L17:
        r8.append(r11);
        r8.append('_');
        Locale r12 = j;
        if (r12 == null) goto L24;
        String r13 = r12.getCountry();
        if (r13 == null) goto L24;
        r10 = r13;
    L24:
        r8.append(r10);
        r0.put(r8.toString());
        r0.put(f);
        r0.put(h);
        double r14 = 0.0d;
        Object r15 = r7.getSystemService("display");     // Catch: Exception -> L44
        Display r16 = null;
        if ((r15 instanceof DisplayManager) == false) goto L28;
        DisplayManager r17 = (DisplayManager) r15;     // Catch: Exception -> L44
    L29:
        if (r17 == null) goto L32;
        r16 = r17.getDisplay(0);     // Catch: Exception -> L44
    L32:
        if (r16 == null) goto L39;
        DisplayMetrics r18 = new DisplayMetrics();     // Catch: Exception -> L44
        r16.getMetrics(r18);     // Catch: Exception -> L44
        int r19 = r18.widthPixels;     // Catch: Exception -> L44
        int r20 = r18.heightPixels;     // Catch: Exception -> L38
        r14 = r18.density;     // Catch: Exception -> L43
    L37:
        int r21 = r20;
        r2 = r19;
    L40:
        r0.put(r2);
        r0.put(r21);
        r0.put(new DecimalFormat("#.##").format(r14));
        r0.put(a.y0());
        r0.put(d);
        r0.put(e);
        r0.put(g);
        r6.put("extinfo", r0.toString());
        return;
    L38:
        r2 = r19;
        goto L39
    L28:
        r17 = null;
    L39:
        r21 = 0;
        goto L40
    L14:
        r11 = r9.getLanguage();
        if (r11 != null) goto L17;
    L10:
        r5 = Locale.getDefault();
        goto L11
    }

    @JvmStatic
    public static final void H(@NotNull final String r1, @NotNull final a r2) {
        Intrinsics.checkNotNullParameter(r1, "accessToken");
        Intrinsics.checkNotNullParameter(r2, "callback");
        JSONObject r0 = s0.a(r1);
        if (r0 == null) goto L6;
        r2.a(r0);
        return;
    L6:
        GraphRequest.b r3 = new x0(r2, r1);
        GraphRequest r4 = a.G(r1);
        r4.F(r3);
        r4.l();
    }

    @JvmStatic
    @Nullable
    public static final String H0(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        return a.U("SHA-1", r2);
    }

    private static final void I(a r1, String r2, GraphResponse r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$accessToken");
        Intrinsics.checkNotNullParameter(r3, "response");
        if (r3.b() == null) goto L5;
        r1.b(r3.b().getException());
        return;
    L5:
        s0 r0 = s0.a;
        JSONObject r4 = r3.d();
        if (r4 == null) goto L10;
        s0.b(r2, r4);
        r1.a(r3.d());
        return;
    L10:
        throw new IllegalStateException("Required value was null.".toString());
    }

    @JvmStatic
    @Nullable
    public static final String I0(@Nullable String r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        return a.T("SHA-256", r2);
    }

    @JvmStatic
    public static final void J0(@NotNull Parcel r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        if (r3 != null) goto L5;
        r2.writeInt(-1);
        return;
    L5:
        r2.writeInt(r3.size());
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<String, String> r0 = r4.next();
        String r1 = r0.getKey();
        String r5 = r0.getValue();
        r2.writeString(r1);
        r2.writeString(r5);
        goto L7
    }

    @JvmStatic
    @NotNull
    public static final String K(@Nullable Context r1) {
        a1.m(r1, "context");
        return com.facebook.w.m();
    }

    @JvmStatic
    public static final void K0(@NotNull Parcel r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        if (r3 != null) goto L5;
        r2.writeInt(-1);
        return;
    L5:
        r2.writeInt(r3.size());
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<String, String> r0 = r4.next();
        String r1 = r0.getKey();
        String r5 = r0.getValue();
        r2.writeString(r1);
        r2.writeString(r5);
        goto L7
    }

    @JvmStatic
    @Nullable
    public static final Method L(@NotNull Class<?> r1, @NotNull String r2, @NotNull Class<?>... r3) {
        Intrinsics.checkNotNullParameter(r1, "clazz");
        Intrinsics.checkNotNullParameter(r2, "methodName");
        Intrinsics.checkNotNullParameter(r3, "parameterTypes");
        return r1.getMethod(r2, (Class[]) Arrays.copyOf(r3, r3.length));
    L5:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method M(@NotNull String r1, @NotNull String r2, @NotNull Class<?>... r3) {
        Intrinsics.checkNotNullParameter(r1, "className");
        Intrinsics.checkNotNullParameter(r2, "methodName");
        Intrinsics.checkNotNullParameter(r3, "parameterTypes");
        Class<?> r4 = Class.forName(r1);     // Catch: ClassNotFoundException -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "clazz");     // Catch: ClassNotFoundException -> L5
        return L(r4, r2, (Class[]) Arrays.copyOf(r3, r3.length));
    L5:
        return null;
    }

    private final String N(String r2) {
        if (Intrinsics.c(r2, "instagram") == false) goto L5;
        return "id,name,profile_picture";
    L5:
        return "id,name,first_name,middle_name,last_name";
    }

    @JvmStatic
    @Nullable
    public static final Locale O() {
        return com.facebook.w.l().getResources().getConfiguration().locale;
    L4:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object P(@NotNull JSONObject r1, @Nullable String r2, @Nullable String r3) throws JSONException {
        Intrinsics.checkNotNullParameter(r1, "jsonObject");
        Object r4 = r1.opt(r2);
        if (r4 != null) goto L5;
    L7:
        if (r4 != null) goto L9;
        return r4;
    L9:
        if ((r4 instanceof JSONObject) == false) goto L11;
        return r4;
    L11:
        if ((r4 instanceof JSONArray) == true) goto L18;
        if (r3 == null) goto L15;
        JSONObject r5 = new JSONObject();
        r5.putOpt(r3, r4);
        return r5;
    L15:
        throw new FacebookException("Got an unexpected non-JSON object.");
    L18:
        return r4;
    L5:
        if ((r4 instanceof String) == false) goto L7;
        r4 = new JSONTokener((String) r4).nextValue();
        goto L7
    }

    @JvmStatic
    @Nullable
    public static final String Q(@Nullable Uri r0) {
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.toString();
    }

    private final String S(MessageDigest r6, byte[] r7) {
        r6.update(r7);
        byte[] r8 = r6.digest();
        StringBuilder r9 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(r8, "digest");
        int r0 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        byte r3 = r8[r2];
        r2 = r2 + 1;
        r9.append(Integer.toHexString((r3 >> 4) & 15));
        r9.append(Integer.toHexString((r3 >> 0) & 15));
        goto L3
    L5:
        String r10 = r9.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "builder.toString()");
        return r10;
    }

    private final String T(String r2, String r3) {
        Charset r0 = kotlin.text.b.b;
        if (r3 == null) goto L7;
        byte[] r4 = r3.getBytes(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "(this as java.lang.String).getBytes(charset)");
        return U(r2, r4);
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private final String U(String r2, byte[] r3) {
        MessageDigest r4 = MessageDigest.getInstance(r2);     // Catch: NoSuchAlgorithmException -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "hash");
        return S(r4, r3);
    L5:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object V(@Nullable Object r2, @NotNull Method r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r3, "method");
        Intrinsics.checkNotNullParameter(r4, "args");
        return r3.invoke(r2, Arrays.copyOf(r4, r4.length));
    L8:
        return null;
    }

    public static final boolean W() {
        Intent r1 = new Intent("android.intent.action.VIEW");     // Catch: Exception -> L10
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;     // Catch: Exception -> L10
        String r3 = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.w.m()}, 1));     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");     // Catch: Exception -> L10
        r1.setData(Uri.parse(r3));     // Catch: Exception -> L10
        Context r4 = com.facebook.w.l();     // Catch: Exception -> L10
        PackageManager r5 = r4.getPackageManager();     // Catch: Exception -> L10
        String r6 = r4.getPackageName();     // Catch: Exception -> L10
        List<ResolveInfo> r7 = r5.queryIntentActivities(r1, 65536);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r7, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");     // Catch: Exception -> L10
        Iterator<ResolveInfo> r8 = r7.iterator();     // Catch: Exception -> L10
    L5:
        if (r8.hasNext() == false) goto L9;
        if (Intrinsics.c(r6, r8.next().activityInfo.packageName) == false) goto L5;
        return true;
    L9:
        return false;
    }

    @JvmStatic
    public static final boolean X(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        AutofillManager r4 = (AutofillManager) androidx.appcompat.widget.j0.a(r3, AutofillManager.class);
        if (r4 != null) goto L8;
        return false;
    L8:
        if (v0.a(r4) == true) goto L10;
        return false;
    L10:
        if (w0.a(r4) == false) goto L15;
        return true;
    L15:
        return false;
    }

    @JvmStatic
    public static final boolean Y(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (Build.VERSION.SDK_INT >= 27) goto L12;
        String r3 = Build.DEVICE;
        if (r3 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r3, "DEVICE");
        if (new Regex(".+_cheets|cheets_.+").matches(r3) == false) goto L10;
        return true;
    L10:
        return false;
    L12:
        return r2.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    @JvmStatic
    public static final boolean Z(@Nullable Uri r2) {
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (kotlin.text.h.z(RemoteMessageConst.Notification.CONTENT, r2.getScheme(), true) == false) goto L7;
        return true;
    }

    public static /* synthetic */ void a(a r0, String r1, GraphResponse r2) {
        I(r0, r1, r2);
    }

    @JvmStatic
    public static final boolean a0(@Nullable AccessToken r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (Intrinsics.c(r1, AccessToken.Companion.i()) == false) goto L6;
        return true;
    }

    public static /* synthetic */ boolean b(File r0, String r1) {
        return z0(r0, r1);
    }

    @JvmStatic
    public static final boolean b0() {
        if (com.facebook.internal.instrument.crashshield.a.d(z0.class) == false) goto L23;
        return false;
    L23:
        JSONObject r1 = D();     // Catch: Throwable -> L19
        if (r1 != null) goto L25;
        return false;
    L25:
        JSONArray r2 = r1.getJSONArray("data_processing_options");     // Catch: Exception -> L22 Throwable -> L19
        int r3 = r2.length();     // Catch: Exception -> L22 Throwable -> L19
        if (r3 <= 0) goto L18;
        int r4 = 0;
    L11:
        int r5 = r4 + 1;     // Catch: Exception -> L22 Throwable -> L19
        String r6 = r2.getString(r4);     // Catch: Exception -> L22 Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r6, "options.getString(i)");     // Catch: Exception -> L22 Throwable -> L19
        String r7 = r6.toLowerCase();     // Catch: Exception -> L22 Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase()");     // Catch: Exception -> L22 Throwable -> L19
        if (Intrinsics.c(r7, "ldu") == true) goto L13;
        if (r5 >= r3) goto L18;
        r4 = r5;
        goto L11
    L13:
        return true;
    L18:
        return false;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, z0.class);
        return false;
    }

    private final void c(JSONObject r4, b r5, String r6, Context r7) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
    L8:
        r4.put("anon_id", r6);
        return;
    L5:
        if (d0(r7) == false) goto L8;
        if (r5.l() == false) goto L8;
    }

    @JvmStatic
    public static final boolean c0(@Nullable Uri r2) {
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (kotlin.text.h.z("file", r2.getScheme(), true) == false) goto L7;
        return true;
    }

    private final void d(JSONObject r4, b r5, Context r6) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
    L8:
        r4.put("attribution", r5.j());
        return;
    L5:
        if (d0(r6) == false) goto L8;
        if (r5.l() == false) goto L8;
    }

    private final boolean d0(Context r6) {
        Method r1 = M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", new Class[]{Context.class});
        if (r1 != null) goto L5;
        return false;
    L5:
        Object r7 = V(null, r1, new Object[]{r6});
        if ((r7 instanceof Integer) == true) goto L8;
    L10:
        return false;
    L8:
        if (Intrinsics.c(r7, 0) == false) goto L10;
        return true;
    }

    @JvmStatic
    public static final <T> boolean e(@Nullable T r0, @Nullable T r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return Intrinsics.c(r0, r1);
    }

    @JvmStatic
    public static final boolean e0(@Nullable String r2) {
        if (r2 != null) goto L5;
    L9:
        return true;
    L5:
        if (r2.length() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == true) goto L9;
        return false;
    L7:
        r3 = false;
        goto L8
    }

    @JvmStatic
    @Nullable
    public static final JSONObject f(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "accessToken");
        JSONObject r0 = s0.a(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        GraphResponse r2 = a.G(r1).k();
        if (r2.b() == null) goto L9;
        return null;
    L9:
        return r2.d();
    }

    @JvmStatic
    public static final boolean f0(@Nullable Collection<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    @JvmStatic
    @NotNull
    public static final Uri g(@Nullable String r3, @Nullable String r4, @Nullable Bundle r5) {
        Uri.Builder r0 = new Uri.Builder();
        r0.scheme("https");
        r0.authority(r3);
        r0.path(r4);
        if (r5 == null) goto L10;
        Iterator<String> r6 = r5.keySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        String r7 = r6.next();
        Object r1 = r5.get(r7);
        if ((r1 instanceof String) == false) goto L6;
        r0.appendQueryParameter(r7, (String) r1);
    L10:
        Uri r8 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r8, "builder.build()");
        return r8;
    }

    @JvmStatic
    public static final boolean g0(@Nullable Uri r3) {
        if (r3 != null) goto L5;
    L11:
        return false;
    L5:
        if (kotlin.text.h.z("http", r3.getScheme(), true) == false) goto L7;
        return true;
    L7:
        if (kotlin.text.h.z("https", r3.getScheme(), true) == false) goto L9;
        return true;
    L9:
        if (kotlin.text.h.z("fbstaging", r3.getScheme(), true) == false) goto L11;
        return true;
    }

    private final void h(Context r13, String r14) {
        CookieSyncManager.createInstance(r13).sync();
        CookieManager r15 = CookieManager.getInstance();
        String r0 = r15.getCookie(r14);
        if (r0 != null) goto L5;
        return;
    L5:
        Object[] r1 = kotlin.text.h.J0(r0, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
        if (r1 == null) goto L35;
        String[] r2 = (String[]) r1;
        int r3 = r2.length;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L32;
        String r5 = r2[r4];
        r4 = r4 + 1;
        Object[] r6 = kotlin.text.h.J0(r5, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, null).toArray(new String[0]);
        if (r6 == null) goto L31;
        String[] r7 = (String[]) r6;
        if (r7.length <= 0) goto L8;
        String r8 = r7[0];
        int r9 = r8.length() - 1;
        int r10 = 0;
        boolean r11 = false;
    L14:
        if (r10 > r9) goto L29;
        if (r11 == true) goto L17;
        int r12 = r10;
    L19:
        if (Intrinsics.h(r8.charAt(r12), 32) > 0) goto L21;
        boolean r16 = true;
    L22:
        if (r11 == false) goto L23;
        if (r16 == false) goto L29;
        r9 = r9 - 1;
        goto L14
    L23:
        if (r16 == false) goto L24;
        r10 = r10 + 1;
        goto L14
    L24:
        r11 = true;
        goto L14
    L21:
        r16 = false;
        goto L22
    L17:
        r12 = r9;
    L29:
        r15.setCookie(r14, Intrinsics.o(r8.subSequence(r10, r9 + 1).toString(), "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;"));
        goto L8
    L31:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L32:
        r15.removeExpiredCookie();
        return;
    L35:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @JvmStatic
    @NotNull
    public static final Set<String> h0(@NotNull JSONArray r5) throws JSONException {
        Intrinsics.checkNotNullParameter(r5, "jsonArray");
        HashSet r0 = new HashSet();
        int r1 = r5.length();
        if (r1 <= 0) goto L9;
        int r2 = 0;
    L5:
        int r3 = r2 + 1;
        String r4 = r5.getString(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "jsonArray.getString(i)");
        r0.add(r4);
        if (r3 >= r1) goto L9;
        r2 = r3;
    L9:
        return r0;
    }

    @JvmStatic
    public static final void i(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        z0 r0 = a;     // Catch: Exception -> L5
        r0.h(r2, "facebook.com");     // Catch: Exception -> L5
        r0.h(r2, ".facebook.com");     // Catch: Exception -> L5
        r0.h(r2, "https://facebook.com");     // Catch: Exception -> L5
        r0.h(r2, "https://.facebook.com");     // Catch: Exception -> L5
        return;
    }

    @JvmStatic
    @NotNull
    public static final List<String> i0(@NotNull JSONArray r4) throws JSONException {
        Intrinsics.checkNotNullParameter(r4, "jsonArray");
        ArrayList r0 = new ArrayList();
        int r1 = r4.length();
        if (r1 <= 0) goto L9;
        int r2 = 0;
    L5:
        int r3 = r2 + 1;
        r0.add(r4.getString(r2));
        if (r3 >= r1) goto L9;
        r2 = r3;
    L9:
        return r0;
    }

    @JvmStatic
    public static final void j(@Nullable Closeable r0) {
        if (r0 == null) goto L9;
        r0.close();     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> j0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "str");
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L20;
        HashMap r1 = new HashMap();     // Catch: JSONException -> L14
        JSONObject r2 = new JSONObject(r5);     // Catch: JSONException -> L14
        Iterator<String> r6 = r2.keys();     // Catch: JSONException -> L14
    L10:
        if (r6.hasNext() == false) goto L21;
        String r3 = r6.next();     // Catch: JSONException -> L14
        Intrinsics.checkNotNullExpressionValue(r3, "key");     // Catch: JSONException -> L14
        String r4 = r2.getString(r3);     // Catch: JSONException -> L14
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObject.getString(key)");     // Catch: JSONException -> L14
        r1.put(r3, r4);     // Catch: JSONException -> L14
    L21:
        return r1;
    L15:
        return new HashMap();
    L20:
        return new HashMap();
    L5:
        r0 = false;
        goto L6
    }

    @JvmStatic
    @Nullable
    public static final String k(@Nullable String r1, @Nullable String r2) {
        if (e0(r1) == true) goto L5;
        return r1;
    L5:
        return r2;
    }

    @JvmStatic
    public static final void k0(@Nullable String r0, @Nullable Exception r1) {
        com.facebook.w.E();
    }

    private final long l(double r3) {
        return Math.round(r3 / 1.073741824E9d);
    }

    @JvmStatic
    public static final void l0(@Nullable String r0, @Nullable String r1) {
        com.facebook.w.E();
    }

    @JvmStatic
    @Nullable
    public static final HashSet<String> m(@Nullable JSONArray r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length() == 0) goto L16;
        HashSet<String> r0 = new HashSet();
        int r1 = 0;
        int r2 = r5.length();
        if (r2 <= 0) goto L12;
    L8:
        int r3 = r1 + 1;
        String r4 = r5.getString(r1);
        Intrinsics.checkNotNullExpressionValue(r4, "jsonArray.getString(i)");
        r0.add(r4);
        if (r3 >= r2) goto L12;
        r1 = r3;
    L12:
        return r0;
    L16:
        return null;
    }

    @JvmStatic
    public static final void m0(@Nullable String r0, @Nullable String r1, @Nullable Throwable r2) {
        if (com.facebook.w.E() == false) goto L6;
        e0(r0);
        return;
    }

    @JvmStatic
    @NotNull
    public static final List<String> n(@NotNull JSONArray r5) {
        Intrinsics.checkNotNullParameter(r5, "jsonArray");
        ArrayList r0 = new ArrayList();     // Catch: JSONException -> L9
        int r1 = 0;
        int r2 = r5.length();     // Catch: JSONException -> L9
        if (r2 <= 0) goto L14;
    L5:
        int r3 = r1 + 1;     // Catch: JSONException -> L9
        String r4 = r5.getString(r1);     // Catch: JSONException -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "jsonArray.getString(i)");     // Catch: JSONException -> L9
        r0.add(r4);     // Catch: JSONException -> L9
        if (r3 >= r2) goto L15;
        r1 = r3;
        goto L5
    L15:
        return r0;
    L14:
        return r0;
    L10:
        return new ArrayList();
    }

    @JvmStatic
    @NotNull
    public static final String n0(@NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r4, "map");
        String r1 = "";
        if (r4.isEmpty() == false) goto L14;
    L12:
        return r1;
    L14:
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L13
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: JSONException -> L13
    L7:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<String, String> r2 = r5.next();     // Catch: JSONException -> L13
        r0.put(r2.getKey(), r2.getValue());     // Catch: JSONException -> L13
        goto L7
    L9:
        r1 = r0.toString();     // Catch: JSONException -> L13
    L11:
        Intrinsics.checkNotNullExpressionValue(r1, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        goto L12
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Object> o(@NotNull JSONObject r7) {
        Intrinsics.checkNotNullParameter(r7, "jsonObject");
        HashMap r0 = new HashMap();
        JSONArray r1 = r7.names();
        if (r1 != null) goto L5;
        return r0;
    L5:
        int r2 = 0;
        int r3 = r1.length();
        if (r3 <= 0) goto L17;
    L7:
        int r4 = r2 + 1;
        String r5 = r1.getString(r2);     // Catch: JSONException -> L13
        Intrinsics.checkNotNullExpressionValue(r5, "keys.getString(i)");     // Catch: JSONException -> L13
        Object r6 = r7.get(r5);     // Catch: JSONException -> L13
        if ((r6 instanceof JSONObject) == false) goto L11;
        r6 = o((JSONObject) r6);     // Catch: JSONException -> L13
    L11:
        Intrinsics.checkNotNullExpressionValue(r6, "value");     // Catch: JSONException -> L13
        r0.put(r5, r6);     // Catch: JSONException -> L13
    L14:
        if (r4 >= r3) goto L17;
        r2 = r4;
    L17:
        return r0;
    }

    @JvmStatic
    @Nullable
    public static final String o0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return a.T("MD5", r2);
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> p(@NotNull JSONObject r5) {
        Intrinsics.checkNotNullParameter(r5, "jsonObject");
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r5.keys();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        String r3 = r5.optString(r2);
        if (r3 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r2, "key");
        r0.put(r2, r3);
        goto L4
    L8:
        return r0;
    }

    @JvmStatic
    public static final boolean p0(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        return X(r1);
    }

    @JvmStatic
    public static final int q(@Nullable InputStream r6, @NotNull OutputStream r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "outputStream");
        BufferedInputStream r0 = null;
        BufferedInputStream r1 = new BufferedInputStream(r6);     // Catch: Throwable -> L17
        byte[] r2 = new byte[Segment.SIZE];     // Catch: Throwable -> L15
        int r3 = 0;
    L6:
        int r4 = r1.read(r2);     // Catch: Throwable -> L15
        if (r4 == (-1)) goto L10;
        r7.write(r2, 0, r4);     // Catch: Throwable -> L15
        r3 = r3 + r4;
        goto L6
    L10:
        r1.close();
        if (r6 == null) goto L14;
        r6.close();
    L14:
        return r3;
    L15:
        th = th;
        r0 = r1;
    L18:
        if (r0 == null) goto L21;
        r0.close();
    L21:
        if (r6 == null) goto L24;
        r6.close();
    L24:
        throw th;
    L17:
        th = th;
        goto L18
    }

    @JvmStatic
    @NotNull
    public static final Bundle q0(@Nullable String r11) {
        Bundle r0 = new Bundle();
        if (e0(r11) == true) goto L28;
        if (r11 == null) goto L27;
        Object[] r12 = kotlin.text.h.J0(r11, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, null).toArray(new String[0]);
        if (r12 == null) goto L25;
        String[] r13 = (String[]) r12;
        int r3 = r13.length;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L28;
        String r5 = r13[r4];
        r4 = r4 + 1;
        Object[] r6 = kotlin.text.h.J0(r5, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, null).toArray(new String[0]);
        if (r6 == null) goto L23;
        String[] r7 = (String[]) r6;
        if (r7.length == 2) goto L15;
        if (r7.length != 1) goto L8;
        r0.putString(URLDecoder.decode(r7[0], "UTF-8"), "");     // Catch: UnsupportedEncodingException -> L20
        goto L8
    L15:
        r0.putString(URLDecoder.decode(r7[0], "UTF-8"), URLDecoder.decode(r7[1], "UTF-8"));     // Catch: UnsupportedEncodingException -> L20
    L20:
        e = move-exception;
        k0("FacebookSDK", e);
        goto L8
    L23:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L25:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L27:
        throw new IllegalStateException("Required value was null.".toString());
    L28:
        return r0;
    }

    @JvmStatic
    public static final void r(@Nullable URLConnection r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ((r1 instanceof HttpURLConnection) == false) goto L8;
        ((HttpURLConnection) r1).disconnect();
        return;
    }

    @JvmStatic
    public static final boolean r0(@NotNull Bundle r2, @Nullable String r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r2, "bundle");
        if (r4 != null) goto L6;
        r2.remove(r3);
        return true;
    L6:
        if ((r4 instanceof Boolean) == false) goto L9;
        r2.putBoolean(r3, ((Boolean) r4).booleanValue());
        return true;
    L9:
        if ((r4 instanceof boolean[]) == false) goto L12;
        r2.putBooleanArray(r3, (boolean[]) r4);
        return true;
    L12:
        if ((r4 instanceof Double) == false) goto L15;
        r2.putDouble(r3, ((Number) r4).doubleValue());
        return true;
    L15:
        if ((r4 instanceof double[]) == false) goto L18;
        r2.putDoubleArray(r3, (double[]) r4);
        return true;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r2.putInt(r3, ((Number) r4).intValue());
        return true;
    L21:
        if ((r4 instanceof int[]) == false) goto L24;
        r2.putIntArray(r3, (int[]) r4);
        return true;
    L24:
        if ((r4 instanceof Long) == false) goto L27;
        r2.putLong(r3, ((Number) r4).longValue());
        return true;
    L27:
        if ((r4 instanceof long[]) == false) goto L30;
        r2.putLongArray(r3, (long[]) r4);
        return true;
    L30:
        if ((r4 instanceof String) == false) goto L34;
        String r5 = (String) r4;
    L32:
        r2.putString(r3, r5);
        return true;
    L34:
        if ((r4 instanceof JSONArray) == false) goto L37;
        r5 = ((JSONArray) r4).toString();
        goto L32
    L37:
        if ((r4 instanceof JSONObject) == false) goto L41;
        r5 = ((JSONObject) r4).toString();
        goto L32
    L41:
        return false;
    }

    private final boolean s() {
        return Intrinsics.c("mounted", Environment.getExternalStorageState());
    }

    @JvmStatic
    public static final void s0(@NotNull Bundle r1, @Nullable String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r1, "b");
        if (e0(r3) == true) goto L6;
        r1.putString(r2, r3);
        return;
    }

    @JvmStatic
    @NotNull
    public static final String t(int r2) {
        int r3 = r2 * 5;
        String r4 = new BigInteger(r3, new Random()).toString(32);
        Intrinsics.checkNotNullExpressionValue(r4, "BigInteger(length * 5, r).toString(32)");
        return r4;
    }

    @JvmStatic
    public static final void t0(@NotNull Bundle r1, @Nullable String r2, @Nullable Uri r3) {
        Intrinsics.checkNotNullParameter(r1, "b");
        if (r3 == null) goto L6;
        s0(r1, r2, r3.toString());
        return;
    }

    @JvmStatic
    @NotNull
    public static final String u(@Nullable Context r1) {
        if (r1 != null) goto L5;
        return "null";
    L5:
        if (r1 != r1.getApplicationContext()) goto L7;
        return "unknown";
    L7:
        String r2 = r1.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r2, "{\n      context.javaClass.simpleName\n    }");
        return r2;
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> u0(@NotNull Parcel r5) {
        Intrinsics.checkNotNullParameter(r5, "parcel");
        int r0 = r5.readInt();
        if (r0 >= 0) goto L6;
        return null;
    L6:
        HashMap r1 = new HashMap();
        int r2 = 0;
        if (r0 <= 0) goto L13;
    L8:
        r2 = r2 + 1;
        String r3 = r5.readString();
        String r4 = r5.readString();
        if (r3 == null) goto L12;
        if (r4 == null) goto L12;
        r1.put(r3, r4);
    L12:
        if (r2 < r0) goto L8;
    L13:
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String v(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        String r0 = com.facebook.w.n();     // Catch: Exception -> L11
        if (r0 == null) goto L6;
        return r0;
    L6:
        ApplicationInfo r1 = r2.getApplicationInfo();     // Catch: Exception -> L11
        int r3 = r1.labelRes;     // Catch: Exception -> L11
        if (r3 != 0) goto L9;
        String r4 = r1.nonLocalizedLabel.toString();     // Catch: Exception -> L11
    L13:
        return r4;
    L9:
        r4 = r2.getString(r3);     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r4, "context.getString(stringId)");     // Catch: Exception -> L11
    L11:
        return "";
    }

    @JvmStatic
    @NotNull
    public static final String v0(@Nullable InputStream r6) throws IOException {
        BufferedInputStream r1 = new BufferedInputStream(r6);     // Catch: Throwable -> L16
        InputStreamReader r7 = new InputStreamReader(r1);     // Catch: Throwable -> L14
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L12
        char[] r2 = new char[2048];     // Catch: Throwable -> L12
    L6:
        int r3 = r7.read(r2);     // Catch: Throwable -> L12
        if (r3 == (-1)) goto L9;
        r0.append(r2, 0, r3);     // Catch: Throwable -> L12
        goto L6
    L9:
        String r4 = r0.toString();     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");     // Catch: Throwable -> L12
        j(r1);
        j(r7);
        return r4;
    L12:
        Throwable th = th;
    L18:
        j(r1);
        j(r7);
        throw th;
    L14:
        th = move-exception;
        th = th;
        r7 = null;
    L16:
        th = move-exception;
        r1 = null;
        th = th;
        r7 = null;
        goto L18
    }

    @JvmStatic
    @Nullable
    public static final String w() {
        Context r0 = com.facebook.w.l();
        if (r0 != null) goto L5;
        return null;
    L5:
        String r2 = r0.getPackageName();
        PackageInfo r1 = r0.getPackageManager().getPackageInfo(r2, 0);     // Catch: PackageManager.NameNotFoundException -> L11
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.versionName;
    L11:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> w0(@NotNull Parcel r5) {
        Intrinsics.checkNotNullParameter(r5, "parcel");
        int r0 = r5.readInt();
        if (r0 >= 0) goto L6;
        return null;
    L6:
        HashMap r1 = new HashMap();
        int r2 = 0;
        if (r0 <= 0) goto L10;
    L8:
        r2 = r2 + 1;
        r1.put(r5.readString(), r5.readString());
        if (r2 < r0) goto L8;
    L10:
        return r1;
    }

    private final void x0() {
        if (s() == false) goto L5;
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L7
        e = ((long) r1.getAvailableBlocks()) * ((long) r1.getBlockSize());     // Catch: Exception -> L7
    L5:
        e = l(e);     // Catch: Exception -> L7
        return;
    }

    @JvmStatic
    @Nullable
    public static final Date y(@Nullable Bundle r5, @Nullable String r6, @NotNull Date r7) {
        Intrinsics.checkNotNullParameter(r7, "dateBase");
        if (r5 != null) goto L5;
        return null;
    L5:
        Object r8 = r5.get(r6);
        if ((r8 instanceof Long) == false) goto L9;
        long r9 = ((Number) r8).longValue();
    L12:
        if (r9 != 0) goto L15;
        return new Date(Long.MAX_VALUE);
    L15:
        return new Date(r7.getTime() + (r9 * 1000));
    L9:
        if ((r8 instanceof String) == true) goto L18;
    L16:
        return null;
    L18:
        r9 = Long.parseLong((String) r8);     // Catch: NumberFormatException -> L17
        goto L12
    }

    private final int y0() {
        int r0 = b;
        if (r0 <= 0) goto L15;
        return r0;
    L15:
        File[] r1 = new File("/sys/devices/system/cpu/").listFiles(new y0());     // Catch: Exception -> L9
        if (r1 == null) goto L11;
        b = r1.length;     // Catch: Exception -> L9
    L11:
        if (b > 0) goto L14;
        b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
    L14:
        return b;
    }

    private static final boolean z0(File r0, String r1) {
        return Pattern.matches("cpu[0-9]+", r1);
    }

    @NotNull
    public final String E() {
        return g;
    }

    @Nullable
    public final Locale J() {
        return j;
    }

    @Nullable
    public final String R() {
        return i;
    }

    public final long x() {
        return e;
    }

    @NotNull
    public final String z() {
        return h;
    }
}
