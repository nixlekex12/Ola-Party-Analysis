package com.yy.appbase.permission.setting;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import com.yy.appbase.permission.j;
import com.yy.appbase.permission.source.b;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class a implements j {
    private static final String b = null;
    private b a;

    static {
        b = Build.MANUFACTURER.toLowerCase();
    }

    public a(@NonNull b r1) {
        this.a = r1;
    }

    private static Intent a(Context r3) {
        Intent r0 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r0.setData(Uri.fromParts("package", r3.getPackageName(), null));
        return r0;
    }

    private static Intent b(Context r3) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        Intent r4 = new Intent();
        r4.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
        return r4;
    L5:
        return a(r3);
    }

    private static Intent c(Context r3) {
        if (Build.VERSION.SDK_INT >= 25) goto L5;
        Intent r0 = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        r0.putExtra("packageName", r3.getPackageName());
        r0.setComponent(new ComponentName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity"));
        return r0;
    L5:
        return a(r3);
    }

    private Intent d() {
        String r0 = b;
        if (r0.contains("huawei") == false) goto L7;
        return b(this.a.a());
    L7:
        if (r0.contains("xiaomi") == false) goto L11;
        return i(this.a.a());
    L11:
        if (r0.contains("oppo") == false) goto L15;
        return e(this.a.a());
    L15:
        if (r0.contains("vivo") == false) goto L19;
        return h(this.a.a());
    L19:
        if (r0.contains("samsung") == false) goto L23;
        return f(this.a.a());
    L23:
        if (r0.contains("meizu") == false) goto L27;
        return c(this.a.a());
    L27:
        if (r0.contains("smartisan") == false) goto L31;
        return g(this.a.a());
    L31:
        return a(this.a.a());
    }

    private static Intent e(Context r0) {
        return a(r0);
    }

    private static Intent f(Context r0) {
        return a(r0);
    }

    private static Intent g(Context r0) {
        return a(r0);
    }

    private static Intent h(Context r3) {
        Intent r0 = new Intent();
        r0.putExtra("packagename", r3.getPackageName());
        if (Build.VERSION.SDK_INT < 25) goto L5;
        ComponentName r4 = new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
    L6:
        r0.setComponent(r4);
        return r0;
    L5:
        r4 = new ComponentName("com.iqoo.secure", "com.iqoo.secure.safeguard.SoftPermissionDetailActivity");
        goto L6
    }

    private static Intent i(Context r3) {
        Intent r0 = new Intent();
        r0.addFlags(268435456);
        r0.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        r0.setData(Uri.fromParts("package", r3.getPackageName(), null));
        return r0;
    }

    @Override // com.yy.appbase.permission.j
    public void cancel() {
    }

    @Override // com.yy.appbase.permission.j
    public void execute() {
        Intent r0 = d();
        this.a.d(r0);     // Catch: Exception -> L5
        return;
    L5:
        b r1 = this.a;     // Catch: Exception -> L7
        r1.d(a(r1.a()));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.e("PermissionSetting", e);
    }
}
