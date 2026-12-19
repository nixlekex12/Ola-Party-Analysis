package com.yy.location;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class f {

    class a implements Runnable {
        final /* synthetic */ String[] a;
        final /* synthetic */ g b;

        /* JADX INFO: renamed from: com.yy.location.f$a$a, reason: collision with other inner class name */
        class RunnableC2641a implements Runnable {
            final /* synthetic */ Address a;
            final /* synthetic */ a b;

            RunnableC2641a(a r1, Address r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.a(this.a.getLocality());
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b.a("");
            }
        }

        class c implements Runnable {
            final /* synthetic */ a a;

            c(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b.a("");
            }
        }

        a(String[] r1, g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Geocoder r0 = new Geocoder(com.yy.base.g.b, Locale.getDefault());
            List<Address> r1 = r0.getFromLocation(p1.T(this.a[1]), p1.T(this.a[0]), 1);     // Catch: IOException -> L12
            if (r1 != null) goto L6;
        L10:
            u.W(new b(this));     // Catch: IOException -> L12
        L15:
            return;
        L6:
            if (r1.size() <= 0) goto L10;
            Address r2 = r1.get(0);     // Catch: IOException -> L12
            if (this.b == null) goto L15;
            u.W(new RunnableC2641a(this, r2));     // Catch: IOException -> L12
        L12:
            e = move-exception;
            m.e("LocationService", e);
            u.W(new c(this));
        }
    }

    class b implements Runnable {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a("");
        }
    }

    class c implements Runnable {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a("");
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a("");
        }
    }

    public static boolean a(Context r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT >= 23) goto L20;
        if (PermissionChecker.c(r6, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L10;
        boolean r1 = true;
    L12:
        if (PermissionChecker.c(r6, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L14;
        boolean r7 = true;
    L15:
        if (r1 == true) goto L17;
        if (r7 == true) goto L17;
        return false;
    L17:
        return true;
    L14:
        r7 = false;
        goto L15
    L10:
        r1 = false;
        goto L12
    L20:
        if (r6.getApplicationInfo().targetSdkVersion >= 23) goto L34;
        if (PermissionChecker.c(r6, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L24;
        boolean r2 = true;
    L26:
        if (PermissionChecker.c(r6, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L28;
        boolean r8 = true;
    L29:
        if (r2 == true) goto L31;
        if (r8 == true) goto L31;
        return false;
    L31:
        return true;
    L28:
        r8 = false;
        goto L29
    L24:
        r2 = false;
        goto L26
    L34:
        if (ContextCompat.checkSelfPermission(r6, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L36;
        boolean r3 = true;
    L38:
        if (ContextCompat.checkSelfPermission(r6, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L40;
        boolean r9 = true;
    L41:
        if (r3 == true) goto L43;
        if (r9 == true) goto L43;
        return false;
    L43:
        return true;
    L40:
        r9 = false;
        goto L41
    L36:
        r3 = false;
        goto L38
    }

    public static double b(double r10, double r12, double r14, double r16) {
        float[] r0 = new float[1];
        Location.distanceBetween(r10, r12, r14, r16, r0);
        return r0[0] / 1000.0f;
    }

    public static void c(long r0, String r2, g r3) {
        if (TextUtils.isEmpty(r2) == true) goto L15;
        String[] r1 = r2.split("_");
        if (Geocoder.isPresent() == false) goto L14;
        if (r1 != null) goto L8;
    L12:
        if (r3 == null) goto L20;
        Runnable r4 = new b(r3);
    L17:
        u.W(r4);
        return;
    L20:
        return;
    L8:
        if (r1.length <= 1) goto L12;
        if (d(r1) == false) goto L12;
        u.q(new a(r1, r3));
        return;
    L14:
        r4 = new c(r3);
        goto L17
    L15:
        if (r3 == null) goto L21;
        r4 = new d(r3);
        goto L17
    }

    private static boolean d(String[] r7) {
        if (p1.T(r7[1]) >= (-90.0d)) goto L5;
    L12:
        return false;
    L5:
        if (p1.T(r7[1]) > 90.0d) goto L12;
        if (p1.T(r7[0]) < (-180.0d)) goto L12;
        if (p1.T(r7[0]) > 180.0d) goto L12;
        return true;
    }

    private static void e(Context r4) {
        Intent r0 = new Intent();     // Catch: Exception -> L4
        r0.addFlags(268435456);     // Catch: Exception -> L4
        r0.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");     // Catch: Exception -> L4
        r0.setData(Uri.fromParts("package", r4.getPackageName(), null));     // Catch: Exception -> L4
        r4.startActivity(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("LocationService", e);
    }

    public static void f(Context r6) {
    L26:
        e(r6);
        return;
    L3:
        if (Build.VERSION.SDK_INT >= 23) goto L5;
    L4:
        e(r6);     // Catch: Exception -> L26
        return;
    L5:
        String r0 = Build.MANUFACTURER;     // Catch: Exception -> L26
        if (r0.equalsIgnoreCase("Meizu") == false) goto L11;
        Intent r1 = new Intent("com.meizu.safe.security.SHOW_APPSEC");     // Catch: Exception -> L26
        r1.addCategory("android.intent.category.DEFAULT");     // Catch: Exception -> L26
        r1.putExtra("packageName", r6.getPackageName());     // Catch: Exception -> L26
    L8:
        r6.startActivity(r1);     // Catch: Exception -> L26
        return;
    L11:
        if (r0.equalsIgnoreCase("VIVO") == false) goto L15;
        r1 = new Intent();     // Catch: Exception -> L26
        r1.setFlags(268435456);     // Catch: Exception -> L26
        r1.putExtra("package", r6.getPackageName());     // Catch: Exception -> L26
        r1.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.PurviewTabActivity"));     // Catch: Exception -> L26
        goto L8
    L15:
        if (r0.equalsIgnoreCase("OPPO") == false) goto L19;
        r1 = new Intent();     // Catch: Exception -> L26
        r1.addFlags(268435456);     // Catch: Exception -> L26
        r1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");     // Catch: Exception -> L26
        Uri r2 = Uri.fromParts("package", r6.getPackageName(), null);     // Catch: Exception -> L26
    L17:
        r1.setData(r2);     // Catch: Exception -> L26
        goto L8
    L19:
        if (r0.equalsIgnoreCase("HUAWEI") == false) goto L22;
        r1 = new Intent();     // Catch: Exception -> L26
        r1.addFlags(268435456);     // Catch: Exception -> L26
        r1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");     // Catch: Exception -> L26
        r2 = Uri.fromParts("package", r6.getPackageName(), null);     // Catch: Exception -> L26
        goto L17
    L22:
        if (r0.equalsIgnoreCase("xiaomi") == true) goto L4;
        r1 = new Intent();     // Catch: Exception -> L26
        r1.addFlags(268435456);     // Catch: Exception -> L26
        r1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");     // Catch: Exception -> L26
        r2 = Uri.fromParts("package", r6.getPackageName(), null);     // Catch: Exception -> L26
        goto L17
    }
}
