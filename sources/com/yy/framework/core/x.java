package com.yy.framework.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t0;
import com.yy.base.utils.x0;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class x {

    public interface a {
        void loadUrl(String r1);
    }

    private static Intent a(String r2) {
        Intent r0 = new Intent();
        r0.setAction("android.intent.action.VIEW");
        r0.addFlags(268435456);
        r0.addFlags(2097152);
        r0.addFlags(67108864);
        r0.setData(Uri.parse(r2));     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        goto L7
    }

    @Nullable
    private static ResolveInfo b(Context r1, String r2, Intent r3) {
        Iterator<ResolveInfo> r4 = c(r1, r3).iterator();     // Catch: Exception -> L8
    L4:
        if (r4.hasNext() == false) goto L17;
        ResolveInfo r5 = r4.next();     // Catch: Exception -> L8
        if (r2.equals(r5.activityInfo.applicationInfo.packageName) == false) goto L4;
        return r5;
    L17:
        return null;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        return null;
    }

    public static List<ResolveInfo> c(Context r1, Intent r2) {
        return r1.getPackageManager().queryIntentActivities(r2, 0);
    }

    public static void d(Context r2, String r3) {
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.setData(Uri.parse(r3));
        l(r2, Intent.createChooser(r0, null));
    }

    public static boolean e(Context r1, String r2) {
        return g(null, r1, r2);
    }

    public static boolean f(Context r3, String r4, String r5) {
        if (r3 != null) goto L5;
    L17:
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse(r5));     // Catch: Exception -> L15
        r1.addFlags(268435456);     // Catch: Exception -> L15
        r1.addFlags(2097152);     // Catch: Exception -> L15
        r1.addFlags(67108864);     // Catch: Exception -> L15
        ResolveInfo r6 = b(r3, r4, r1);     // Catch: Exception -> L15
        if (r6 == null) goto L12;
        ActivityInfo r7 = r6.activityInfo;     // Catch: Exception -> L15
        r1.setComponent(new ComponentName(r7.applicationInfo.packageName, r7.name));     // Catch: Exception -> L15
        r3.startActivity(r1);     // Catch: Exception -> L15
        return true;
    L12:
        if (Build.VERSION.SDK_INT < 30) goto L17;
        r1.setPackage(r4);     // Catch: Exception -> L15
        r3.startActivity(r1);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        goto L17
    }

    public static boolean g(a r4, Context r5, String r6) {
        if (r5 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r6) == false) goto L7;
        return false;
    L7:
        if (r6.startsWith("intent://") == true) goto L26;
    L12:
        Intent r0 = a(r6);
    L14:
        if (Build.VERSION.SDK_INT >= 30) goto L20;
        if (o(r5, r6, r0) == false) goto L18;
    L23:
        return true;
    L18:
        return p(r4, r5, r0, r6);
    L20:
        if (n(r5, r0) == true) goto L23;
        return p(r4, r5, r0, r6);
    L26:
        r0 = Intent.parseUri(r6, 1);     // Catch: URISyntaxException -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        goto L12
    }

    public static boolean h(Context r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return j(r3, "market://details?id=" + r3.getPackageName());
    }

    public static boolean i(Context r1) {
        return j(r1, "https://play.google.com/store");
    }

    public static boolean j(Context r1, String r2) {
        return f(r1, "com.android.vending", r2);
    }

    private static String k(String r3) {
        int r0 = r3.indexOf("browser_fallback_url");
        if (r0 < 0) goto L9;
        int r1 = r3.indexOf(";", r0);
        if (r1 <= 0) goto L9;
        if (r1 >= r3.length()) goto L9;
        return r3.substring(r0, r1);
    L9:
        return "";
    }

    public static void l(Context r2, Intent r3) {
        ContextCompat.startActivity((Activity) r2, r3, androidx.core.app.f.a(r2, R.anim.activity_slide_in_from_right, R.anim.activity_slide_out_from_left).b());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.yy.base.logger.m.c(r2, "[kaede][start activity exception] parcel data too large!", th, new Object[0]);
    }

    public static void m(Activity r3, String r4) {
        if (p1.E(r4) == true) goto L11;
        if (r3 == null) goto L13;
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r4));
        if (r0.resolveActivity(com.yy.base.g.b.getPackageManager()) == null) goto L9;
        r3.startActivity(r0);
        return;
    L9:
        com.yy.base.logger.m.l("startDownload", "can not found activity by this intent:" + r0, new Object[0]);
        ToastUtils.q(r3, x0.k(R.string.download_game_fail), 0);
        return;
    L13:
        return;
    }

    private static boolean n(Context r0, Intent r1) {
        r0.startActivity(r1);     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        return false;
    }

    private static boolean o(Context r5, String r6, Intent r7) {
        String r2 = r7.getPackage();     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (t0.e(r2) == true) goto L10;
        com.yy.base.logger.m.d("NavigationUtils", "no install app %s", new Object[]{r2});     // Catch: Exception -> L15
        return false;
    L10:
        if (com.yy.base.utils.r.f(c(r5, r7)) == false) goto L13;
        com.yy.base.logger.m.d("NavigationUtils", "no app handle scheme %s", new Object[]{r6});     // Catch: Exception -> L15
        return false;
    L13:
        r5.startActivity(r7);     // Catch: Exception -> L15
        return true;
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("NavigationUtils", e);
        return false;
    }

    private static boolean p(a r2, Context r3, Intent r4, String r5) {
        String r6 = r4.getStringExtra("browser_fallback_url");     // Catch: Exception -> L20
        if (TextUtils.isEmpty(r6) == false) goto L7;
        r6 = k(r5);     // Catch: Exception -> L20
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L10;
        return false;
    L10:
        if (r6.startsWith("http://") == false) goto L12;
    L16:
        if (r2 == null) goto L22;
        r2.loadUrl(r6);     // Catch: Exception -> L20
        return true;
    L22:
        return false;
    L12:
        if (r6.startsWith("https://") == true) goto L16;
        return g(r2, r3, r6);
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("NavigationUtils", "tryFallbackUrl", e, new Object[0]);
        goto L22
    }
}
