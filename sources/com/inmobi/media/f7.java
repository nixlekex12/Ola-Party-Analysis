package com.inmobi.media;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"MissingPermission"})
public final class f7 implements LocationListener {

    @NotNull
    public static final f7 a = null;

    @Nullable
    public static LocationManager b;

    @NotNull
    public static final HandlerThread c = null;

    @Nullable
    public static GoogleApiClient d;
    public static final String e = null;
    public static boolean f;

    public static final class a implements GoogleApiClient.ConnectionCallbacks {
        public a() {
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnected(@Nullable Bundle r2) {
            Intrinsics.checkNotNullExpressionValue(f7.e, "TAG");
            f7.f = true;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnectionSuspended(int r2) {
            f7.f = false;
            Intrinsics.checkNotNullExpressionValue(f7.e, "TAG");
        }
    }

    static {
        a = new f7();
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("LThread", "\u200bcom.inmobi.media.f7", "com.inmobi.media.f7#<clinit>");
        c = r0;
        e = f7.class.getSimpleName();
        p4.a(r0, "LThread");
        Context r1 = vc.d();
        if (r1 == null) goto L10;
        Object r2 = r1.getSystemService("location");
        if ((r2 instanceof LocationManager) == false) goto L7;
        LocationManager r3 = (LocationManager) r2;
    L8:
        b = r3;
        return;
    L7:
        r3 = null;
        goto L8
    }

    public f7() {
    }

    public static final void a(ConnectionResult r1) {
        Intrinsics.checkNotNullParameter(r1, "it");
        f = false;
    }

    public final Location a(int r7, int r8) {
        Criteria r0 = new Criteria();
        r0.setAccuracy(r7);
        r0.setPowerRequirement(r8);
        boolean r9 = false;
        r0.setCostAllowed(false);
        LocationManager r1 = b;
        Location r2 = null;
        if (r1 == null) goto L42;
        String r3 = r1.getBestProvider(r0, true);
        if (r3 == null) goto L42;
        LocationManager r4 = b;     // Catch: Exception -> L11
        if (r4 == null) goto L12;
        Location r5 = r4.getLastKnownLocation(r3);     // Catch: Exception -> L11
    L13:
        if (r5 != null) goto L41;
        if (r7 == 1) goto L41;
        LocationManager r10 = b;
        if (r10 == null) goto L42;
        Intrinsics.e(r10);
        List<String> r11 = r10.getProviders(true);
        Intrinsics.checkNotNullExpressionValue(r11, "sLocationManager!!.getProviders(true)");
        int r6 = r11.size() - 1;
        if (r6 < 0) goto L42;
        Location r12 = null;
    L20:
        int r13 = r6 - 1;
        String r14 = r11.get(r6);
        LocationManager r15 = b;     // Catch: Exception -> L37
        if (r15 != null) goto L25;
    L27:
        boolean r16 = false;
    L28:
        if (r16 == false) goto L38;
        LocationManager r17 = b;     // Catch: SecurityException -> L34 Exception -> L37
        if (r17 != null) goto L32;
        r12 = null;
        goto L35
    L32:
        r12 = r17.getLastKnownLocation(r14);     // Catch: SecurityException -> L34 Exception -> L37
    L35:
        if (r12 == null) goto L38;
    L39:
        r2 = r12;
        goto L42
    L25:
        if (r15.isProviderEnabled(r14) != true) goto L27;
        r16 = true;
    L38:
        if (r13 < 0) goto L39;
        r6 = r13;
    L41:
        r2 = r5;
    L12:
        r5 = null;
    L42:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");
        if (r2 == null) goto L45;
        r9 = true;
    L45:
        Intrinsics.o("Location info provided by Location manager:", Boolean.valueOf(r9));
        return r2;
    }

    public final String a(Location r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r5.getLatitude());
        r0.append(',');
        r0.append(r5.getLongitude());
        r0.append(',');
        r0.append((int) r5.getAccuracy());
        return r0.toString();
    }

    public final HashMap<String, Object> a(Location r8, boolean r9, Location r10) {
        HashMap<String, Object> r0 = new HashMap();
        Context r1 = vc.d();
        if (r1 != null) goto L5;
        return r0;
    L5:
        if (r8 == null) goto L11;
        if (r8.getTime() <= 0) goto L9;
        r0.put("u-ll-ts", Long.valueOf(r8.getTime()));
    L9:
        r0.put("u-latlong-accu", a(r8));
        r0.put("sdk-collected", Integer.valueOf(r9 ? 1 : 0));
    L11:
        if (yc.a.b() == false) goto L13;
        r0.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
    L13:
        if (r10 == null) goto L16;
        r0.put("u-latlong-accu-fine", a(r10));
        r0.put("u-ll-ts-fine", Long.valueOf(r10.getTime()));
    L16:
        if (e() == true) goto L18;
    L22:
        String r11 = "none";
    L23:
        r0.put("loc-granularity", r11);
    L24:
        return r0;
    L18:
        if (d() == false) goto L22;
        if (cb.a(r1, "android.permission.ACCESS_COARSE_LOCATION") == false) goto L24;
        r11 = "coarse";
        goto L23
    }

    public final Unit a() {
        if (b == null) goto L16;
        Criteria r0 = new Criteria();
        r0.setBearingAccuracy(2);
        r0.setPowerRequirement(2);
        r0.setCostAllowed(false);
        LocationManager r1 = b;
        if (r1 != null) goto L7;
        String r2 = null;
    L9:
        if (r2 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");
        Intrinsics.o("Trying to get location fix. Provider being used:", r2);
        LocationManager r3 = b;
        if (r3 == null) goto L16;
        r3.requestSingleUpdate(r2, this, c.getLooper());
        goto L16
    L14:
        String r4 = e;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        goto L16
    L7:
        r2 = r1.getBestProvider(r0, true);
    L16:
        return Unit.a;
    }

    public final void a(Context r3) {
        GoogleApiClient r1 = d;     // Catch: Exception -> L11
        if (r1 != null) goto L9;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Exception -> L11
        Intrinsics.e(r3);     // Catch: Exception -> L11
        GoogleApiClient r4 = new GoogleApiClient.Builder(r3).addConnectionCallbacks(new a()).addOnConnectionFailedListener(new kg()).addApi(LocationServices.API).build();     // Catch: Exception -> L11
        d = r4;     // Catch: Exception -> L11
        if (r4 == null) goto L13;
        r4.connect();     // Catch: Exception -> L11
    L13:
        return;
    L9:
        r1.connect();     // Catch: Exception -> L11
    L11:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");
    }

    public final Location b() {
        Context r1 = vc.d();     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        Intrinsics.e(r1);     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        FusedLocationProviderClient r2 = LocationServices.getFusedLocationProviderClient(r1);     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "getFusedLocationProvider…ext.applicationContext!!)");     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        Task<Location> r3 = r2.getLastLocation();     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r3, "mFusedLocationClient.lastLocation");     // Catch: IncompatibleClassChangeError -> L5 Exception -> L8
        goto L12
    L11:
        return r3.getResult();
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");
        Intrinsics.o("Handling getLocationFromGoogleApiClient encountered an unexpected error. ", e);
        return null;
    L12:
        return null;
    }

    @NotNull
    public final synchronized HashMap<String, String> c() {
        monitor-enter(this);
        HashMap<String, String> r0 = new HashMap();     // Catch: Throwable -> L88
        Location r3 = null;
        if (yc.a.b() == true) goto L95;
    L74:
        Location r1 = null;
    L75:
        if (r1 != null) goto L77;
        HashMap<String, Object> r2 = a(lb.a.k(), false, null);     // Catch: Throwable -> L88
    L81:
        Iterator<Map.Entry<String, Object>> r4 = r2.entrySet().iterator();     // Catch: Throwable -> L88
    L82:
        if (r4.hasNext() == false) goto L86;
        Map.Entry<String, Object> r5 = r4.next();     // Catch: Throwable -> L88
        r0.put(r5.getKey(), r5.getValue().toString());     // Catch: Throwable -> L88
        goto L82
    L86:
        monitor-exit(this);
        return r0;
    L77:
        if (cb.a(vc.d(), "android.permission.ACCESS_FINE_LOCATION") == false) goto L79;
        r3 = a(1, 3);     // Catch: Throwable -> L88
    L79:
        r2 = a(r1, true, r3);     // Catch: Throwable -> L88
        goto L81
    L95:
    L25:
        e = e;
        Location r6 = null;
    L27:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        Intrinsics.o("SDK encountered unexpected error in getting a location fix; ", e.getMessage());     // Catch: Throwable -> L88
        r1 = r6;
    L21:
        Location r7 = null;
    L28:
        if (r1 != null) goto L31;
        if (r7 != null) goto L31;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
    L31:
        if (r1 != null) goto L36;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        Objects.toString(r7);     // Catch: Throwable -> L88
        if (r7 == null) goto L72;
    L35:
        r7.getTime();     // Catch: Throwable -> L88
    L72:
        r1 = r7;
        goto L75
    L36:
        if (r7 != null) goto L39;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        r1.toString();     // Catch: Throwable -> L88
    L38:
        r1.getTime();     // Catch: Throwable -> L88
        goto L75
    L39:
        long r8 = r1.getTime() - r7.getTime();     // Catch: Throwable -> L88
        if (r8 <= 120000) goto L42;
        boolean r9 = true;
    L44:
        if (r8 >= (-120000)) goto L46;
        boolean r10 = true;
    L48:
        if (r8 <= 0) goto L50;
        boolean r11 = true;
    L51:
        if (r9 == false) goto L53;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        r1.toString();     // Catch: Throwable -> L88
        goto L38
    L53:
        if (r10 == false) goto L55;
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        r7.toString();     // Catch: Throwable -> L88
        goto L35
    L55:
        int r12 = (int) (r1.getAccuracy() - r7.getAccuracy());     // Catch: Throwable -> L88
        if (r12 <= 0) goto L58;
        boolean r13 = true;
    L59:
        if (r12 >= 0) goto L61;
        boolean r14 = true;
    L63:
        if (r12 <= 200) goto L65;
        boolean r15 = true;
    L66:
        if (r14 == true) goto L73;
        if (r11 == false) goto L71;
        if (r13 == false) goto L73;
        if (r15 == false) goto L73;
    L71:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        r7.toString();     // Catch: Throwable -> L88
    L73:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Throwable -> L88
        r1.toString();     // Catch: Throwable -> L88
        goto L38
    L65:
        r15 = false;
        goto L66
    L61:
        r14 = false;
        goto L63
    L58:
        r13 = false;
        goto L59
    L50:
        r11 = false;
        goto L51
    L46:
        r10 = false;
        goto L48
    L42:
        r9 = false;
        goto L44
    L7:
        if (e() == true) goto L9;
    L24:
        r1 = null;
        r7 = null;
        goto L28
    L9:
        if (d() == false) goto L24;
        if (f == false) goto L14;
        r1 = b();     // Catch: Exception -> L25 Throwable -> L88
    L91:
    L22:
        e = move-exception;
        r6 = r1;
        e = e;
        goto L27
    L16:
        if (b == null) goto L21;
        if (cb.a(vc.d(), "android.permission.ACCESS_COARSE_LOCATION") == false) goto L21;
        r7 = a(2, 2);     // Catch: Exception -> L22 Throwable -> L88
        goto L28
    L14:
        r1 = null;
    L88:
        th = move-exception;
        throw th;
    }

    public final boolean d() {
    L8:
        Intrinsics.checkNotNullExpressionValue(e, "TAG");
        return false;
    L4:
        if (cb.a(vc.d(), "android.permission.ACCESS_FINE_LOCATION") == true) goto L7;
        if (cb.a(vc.d(), "android.permission.ACCESS_COARSE_LOCATION") == true) goto L7;
        return false;
    L7:
        return true;
    }

    @SuppressLint({"newApi"})
    @TargetApi(com.huawei.hms.api.ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final boolean e() {
        Context r0 = vc.d();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 28) goto L20;
        LocationManager r1 = b;
        if (r1 != null) goto L11;
        return false;
    L11:
        if (com.applovin.impl.sdk.x1.a(r1) != true) goto L22;
        return true;
    L22:
        return false;
    L20:
        int r2 = Settings.Secure.getInt(r0.getContentResolver(), "location_mode");     // Catch: Settings.SettingNotFoundException -> L16
    L17:
        if (r2 == 0) goto L24;
        return true;
    L24:
        return false;
    L16:
        r2 = 0;
        goto L17
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(@NotNull Location r3) {
        Intrinsics.checkNotNullParameter(r3, "location");
        Intrinsics.checkNotNullExpressionValue(e, "TAG");     // Catch: Exception -> L10
        r3.getTime();     // Catch: Exception -> L10
        r3.getLatitude();     // Catch: Exception -> L10
        r3.getLongitude();     // Catch: Exception -> L10
        r3.getAccuracy();     // Catch: Exception -> L10
        if (d() == false) goto L15;
        LocationManager r4 = b;     // Catch: Exception -> L10
        if (r4 == null) goto L16;
        r4.removeUpdates(this);     // Catch: Exception -> L10
        return;
    L16:
        return;
    L15:
        return;
    L10:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(@Nullable String r1, int r2, @Nullable Bundle r3) {
    }
}
