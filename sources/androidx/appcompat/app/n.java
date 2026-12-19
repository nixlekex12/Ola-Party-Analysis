package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class n {
    private static n d;
    private final Context a;
    private final LocationManager b;
    private final a c;

    private static class a {
        boolean a;
        long b;
        long c;
        long d;
        long e;
        long f;

        a() {
        }
    }

    @VisibleForTesting
    n(@NonNull Context r2, @NonNull LocationManager r3) {
        this.c = new a();
        this.a = r2;
        this.b = r3;
    }

    static n a(@NonNull Context r2) {
        if (d != null) goto L6;
        Context r3 = r2.getApplicationContext();
        d = new n(r3, (LocationManager) r3.getSystemService("location"));
    L6:
        return d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location r1 = null;
        if (PermissionChecker.c(this.a, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L5;
        Location r0 = c("network");
    L7:
        if (PermissionChecker.c(this.a, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L9;
        r1 = c("gps");
    L9:
        if (r1 == null) goto L15;
        if (r0 == null) goto L15;
        if (r1.getTime() > r0.getTime()) goto L14;
        return r0;
    L14:
        return r1;
    L15:
        if (r1 != null) goto L17;
        return r0;
    L17:
        return r1;
    L5:
        r0 = null;
        goto L7
    }

    @RequiresPermission
    private Location c(String r2) {
        if (this.b.isProviderEnabled(r2) == false) goto L6;
        return this.b.getLastKnownLocation(r2);
    L6:
        return null;
    L11:
        return null;
    }

    private boolean e() {
        if (this.c.f <= System.currentTimeMillis()) goto L5;
        return true;
    L5:
        return false;
    }

    private void f(@NonNull Location r23) {
        a r1 = this.c;
        long r9 = System.currentTimeMillis();
        m r11 = m.b();
        r11.a(r9 - 86400000, r23.getLatitude(), r23.getLongitude());
        long r14 = r11.a;
        r11.a(r9, r23.getLatitude(), r23.getLongitude());
        if (r11.c != 1) goto L5;
        boolean r7 = true;
    L6:
        long r5 = r11.b;
        long r3 = r11.a;
        boolean r0 = r7;
        r11.a(86400000 + r9, r23.getLatitude(), r23.getLongitude());
        long r2 = r11.b;
        if (r5 != (-1)) goto L9;
    L19:
        long r4 = 43200000 + r9;
    L20:
        r1.a = r0;
        r1.b = r14;
        r1.c = r5;
        r1.d = r3;
        r1.e = r2;
        r1.f = r4;
        return;
    L9:
        if (r3 == (-1)) goto L19;
        if (r9 <= r3) goto L15;
        long r6 = 0 + r2;
    L18:
        r4 = r6 + 60000;
        goto L20
    L15:
        if (r9 <= r5) goto L17;
        r6 = 0 + r3;
        goto L18
    L17:
        r6 = 0 + r5;
        goto L18
    L5:
        r7 = false;
        goto L6
    }

    boolean d() {
        a r0 = this.c;
        if (e() == true) goto L5;
        Location r1 = b();
        if (r1 == null) goto L10;
        f(r1);
        return r0.a;
    L10:
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int r2 = Calendar.getInstance().get(11);
        if (r2 >= 6) goto L13;
    L16:
        return true;
    L13:
        if (r2 >= 22) goto L16;
        return false;
    L5:
        return r0.a;
    }
}
