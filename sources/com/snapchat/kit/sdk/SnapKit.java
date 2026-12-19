package com.snapchat.kit.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class SnapKit {
    private static SnapKit a;
    private final SnapKitComponent b;

    private SnapKit(@NonNull Context r6) throws IllegalStateException {
        Bundle r0 = r6.getPackageManager().getApplicationInfo(r6.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L17
        if (r0 == null) goto L16;
        String r1 = r0.getString("com.snapchat.kit.sdk.clientId");     // Catch: PackageManager.NameNotFoundException -> L17
        String r2 = r0.getString("com.snapchat.kit.sdk.redirectUrl", "");     // Catch: PackageManager.NameNotFoundException -> L17
        int r3 = r0.getInt("com.snapchat.kit.sdk.scopes", 0);     // Catch: PackageManager.NameNotFoundException -> L17
        if (r3 != 0) goto L8;
        String[] r4 = new String[0];     // Catch: PackageManager.NameNotFoundException -> L17
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L14;
        this.b = c.a().a(new g(r6, r1, r2, Arrays.asList(r4))).a();     // Catch: PackageManager.NameNotFoundException -> L17
        return;
    L14:
        throw new IllegalStateException("client id must be set!");     // Catch: PackageManager.NameNotFoundException -> L17
    L8:
        r4 = r6.getResources().getStringArray(r3);     // Catch: PackageManager.NameNotFoundException -> L17
        goto L10
    L16:
        throw new IllegalStateException("No metadata for the current app!");     // Catch: PackageManager.NameNotFoundException -> L17
    L18:
        throw new IllegalStateException("Could not get metadata for current package");
    }

    @NonNull
    private static synchronized SnapKit a(@NonNull Context r2) {
        monitor-enter(SnapKit.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new SnapKit(r2.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        SnapKit r3 = a;     // Catch: Throwable -> L10
        monitor-exit(SnapKit.class);
        return r3;
    }

    static SnapKitComponent getComponent(@NonNull Context r0) {
        return a(r0).b;
    }
}
