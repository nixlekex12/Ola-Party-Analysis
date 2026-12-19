package com.applovin.impl.sdk;

import android.location.Location;
import android.location.LocationManager;
import android.provider.Settings;
import com.applovin.impl.oj;
import com.applovin.impl.x3;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private final k a;
    private final LocationManager b;
    private double c;
    private double d;
    private long e;

    s(k r2) {
        this.a = r2;
        this.b = (LocationManager) k.k().getSystemService("location");
    }

    private Location a(String r6, String r7) {
        if (x3.a(r7, k.k()) == true) goto L25;
        return null;
    L25:
        return this.b.getLastKnownLocation(r6);
    L15:
        e = e;
        this.a.L();
        if (t.a() == false) goto L24;
        t r3 = this.a.L();
        StringBuilder r4 = new StringBuilder();
        r4.append("Failed to retrieve location from ");
        r4.append(r6);
        String r8 = ": device does not support this location provider.";
    L23:
        r4.append(r8);
        r3.a("LocationManager", r4.toString(), e);
    L24:
        return null;
    L11:
        e = e;
        this.a.L();
        if (t.a() == false) goto L24;
        r3 = this.a.L();
        r4 = new StringBuilder();
        r4.append("Failed to retrieve location from ");
        r4.append(r6);
        r8 = ": location provider is not available.";
    L19:
        e = e;
        this.a.L();
        if (t.a() == false) goto L24;
        r3 = this.a.L();
        r4 = new StringBuilder();
        r4.append("Failed to retrieve location from ");
        r4.append(r6);
        r8 = ": access denied.";
    L7:
        e = th;
        this.a.L();
        if (t.a() == false) goto L24;
        r3 = this.a.L();
        r4 = new StringBuilder();
        r4.append("Failed to retrieve location from ");
        r4.append(r6);
        r8 = ".";
        goto L23
    }

    private boolean f() {
        long r0 = TimeUnit.MINUTES.toMillis(((Long) this.a.a(oj.J4)).longValue());
        if (this.e != 0) goto L5;
    L7:
        Location r1 = a("gps", "android.permission.ACCESS_FINE_LOCATION");
        if (r1 != null) goto L10;
        r1 = a("network", "android.permission.ACCESS_COARSE_LOCATION");
    L10:
        if (r1 != null) goto L12;
        return false;
    L12:
        this.c = r1.getLatitude();
        this.d = r1.getLongitude();
        this.e = System.currentTimeMillis();
        return true;
    L5:
        if ((System.currentTimeMillis() - this.e) >= r0) goto L7;
        return false;
    }

    public double a() {
        return this.c;
    }

    public double b() {
        return this.d;
    }

    public boolean c() {
        return x3.a("android.permission.ACCESS_COARSE_LOCATION", k.k());
    }

    public boolean d() {
        if (this.a.g0().isLocationCollectionEnabled() == true) goto L6;
        return false;
    L6:
        if (((Boolean) this.a.a(oj.I4)).booleanValue() == true) goto L9;
        return false;
    L9:
        if (c() == true) goto L12;
        return false;
    L12:
        if (f() == false) goto L14;
        return true;
    L14:
        if (this.e == 0) goto L18;
        return true;
    L18:
        return false;
    }

    public boolean e() {
        if (x3.j() == false) goto L7;
        return x1.a(this.b);
    L7:
        if (x3.e() == true) goto L9;
        return true;
    L9:
        if (Settings.Secure.getInt(k.k().getContentResolver(), "location_mode", 0) != 0) goto L14;
        return false;
    L14:
        return true;
    }
}
