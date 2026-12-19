package com.hgrouter.navigate.components;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c implements a {
    public static final c b = null;
    private boolean a;

    static {
        b = new c();
    }

    public c() {
    }

    @Override // com.hgrouter.navigate.components.a
    public int a(@NonNull com.hgrouter.navigate.core.h r10, @NonNull Intent r11) {
        if (r10 == null) goto L20;
        if (r11 == null) goto L22;
        Context r7 = r10.b();
        Bundle r1 = (Bundle) r10.c(Bundle.class, "com.hgrouter.navigate.activity.intent_extra");
        if (r1 == null) goto L9;
        r11.putExtras(r1);
    L9:
        Integer r2 = (Integer) r10.c(Integer.class, "com.hgrouter.navigate.activity.flags");
        if (r2 == null) goto L12;
        r11.setFlags(r2.intValue());
    L12:
        Integer r0 = (Integer) r10.c(Integer.class, "com.hgrouter.navigate.activity.request_code");
        boolean r8 = r10.a("com.hgrouter.navigate.activity.limit_package", false);
        r11.setPackage(r7.getPackageName());
        int r3 = f(r10, r11, r7, r0, true);
        if (r8 == false) goto L15;
    L19:
        return r3;
    L15:
        if (r3 == 200) goto L19;
        r11.setPackage(null);
        return f(r10, r11, r7, r0, false);
    L22:
        return 500;
    L20:
        return 500;
    }

    protected boolean b(Context r4, Intent r5) {
        if (this.a == true) goto L16;
        return true;
    L16:
        List<ResolveInfo> r6 = r4.getPackageManager().queryIntentActivities(r5, 65536);     // Catch: Exception -> L12
        if (r6 == null) goto L10;
        if (r6.size() <= 0) goto L10;
        return true;
    L10:
        return false;
    L12:
        e = move-exception;
        com.yy.base.a.h("DefaultActivityLauncher", e);
        return false;
    }

    protected void c(com.hgrouter.navigate.core.h r4) {
        Context r0 = r4.b();
        int[] r5 = (int[]) r4.c(int[].class, "com.hgrouter.navigate.activity.animation");
        if ((r0 instanceof Activity) == false) goto L9;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.length != 2) goto L11;
        ((Activity) r0).overridePendingTransition(r5[0], r5[1]);
        return;
    L11:
        return;
    }

    protected int d(@NonNull com.hgrouter.navigate.core.h r5, @NonNull Intent r6, boolean r7) {
        com.hgrouter.navigate.activity.d r1 = (com.hgrouter.navigate.activity.d) r5.c(com.hgrouter.navigate.activity.d.class, "com.hgrouter.navigate.activity.start_activity_action");     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        if (r1 != null) goto L6;
    L8:
        boolean r8 = false;
    L9:
        if (r8 == false) goto L17;
        c(r5);     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        if (r7 == false) goto L14;
        r5.m("com.hgrouter.navigate.activity.started_activity", 1);     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        com.yy.base.a.l("DefaultActivityLauncher", "    internal activity started by StartActivityAction, request = %s", new Object[]{r5});     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L14:
        r5.m("com.hgrouter.navigate.activity.started_activity", 2);     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        com.yy.base.a.l("DefaultActivityLauncher", "    external activity started by StartActivityAction, request = %s", new Object[]{r5});     // Catch: SecurityException -> L19 ActivityNotFoundException -> L22
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L17:
        return 500;
    L6:
        if (r1.a(r5, r6) == false) goto L8;
        r8 = true;
    L22:
        e = move-exception;
        com.yy.base.a.r("DefaultActivityLauncher", e);
        return 404;
    L19:
        e = move-exception;
        com.yy.base.a.r("DefaultActivityLauncher", e);
        return 403;
    }

    protected int e(@NonNull com.hgrouter.navigate.core.h r4, @NonNull Context r5, @NonNull Intent r6, Integer r7, boolean r8) {
        Bundle r1 = (Bundle) r4.c(Bundle.class, "com.hgrouter.navigate.activity.options");     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        if (r7 != null) goto L6;
    L8:
        ContextCompat.startActivity(r5, r6, r1);     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
    L9:
        c(r4);     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        if (r8 == false) goto L13;
        r4.m("com.hgrouter.navigate.activity.started_activity", 1);     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        com.yy.base.a.l("DefaultActivityLauncher", "    internal activity started, request = %s", new Object[]{r4});     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L13:
        r4.m("com.hgrouter.navigate.activity.started_activity", 2);     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        com.yy.base.a.l("DefaultActivityLauncher", "    external activity started, request = %s", new Object[]{r4});     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L6:
        if ((r5 instanceof Activity) == false) goto L8;
        androidx.core.app.b.k((Activity) r5, r6, r7.intValue(), r1);     // Catch: SecurityException -> L16 ActivityNotFoundException -> L19
    L19:
        e = move-exception;
        com.yy.base.a.r("DefaultActivityLauncher", e);
        return 404;
    L16:
        e = move-exception;
        com.yy.base.a.r("DefaultActivityLauncher", e);
        return 403;
    }

    protected int f(@NonNull com.hgrouter.navigate.core.h r7, @NonNull Intent r8, Context r9, Integer r10, boolean r11) {
        if (b(r9, r8) == true) goto L7;
        return 404;
    L7:
        if (d(r7, r8, r11) != 200) goto L10;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L10:
        return e(r7, r9, r8, r10, r11);
    }
}
