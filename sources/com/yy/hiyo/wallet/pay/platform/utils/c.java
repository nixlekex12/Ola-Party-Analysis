package com.yy.hiyo.wallet.pay.platform.utils;

import android.app.Activity;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.LocationRequest;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    public static /* synthetic */ void a(Activity r0) {
        e(r0);
    }

    public static /* synthetic */ void b(Activity r0, int r1) {
        d(r0, r1);
    }

    public static void c(final Activity r1) {
        u.q(new a(r1));
    }

    private static /* synthetic */ void d(Activity r2, int r3) {
        GoogleApiAvailability.getInstance().getErrorDialog(r2, r3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).show();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("GPService", e);
    }

    private static /* synthetic */ void e(final Activity r2) {
    L8:
        e = move-exception;
        m.e("GPService", e);
        return;
    L3:
        if (d1.g("key_gp_service_dialog_show_enable", true) == false) goto L13;
        final int r0 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r2);     // Catch: Exception -> L8
        if (GoogleApiAvailability.getInstance().isUserResolvableError(r0) == false) goto L14;
        u.W(new b(r2, r0));     // Catch: Exception -> L8
        return;
    L14:
        return;
    }
}
