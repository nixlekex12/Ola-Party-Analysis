package com.facebook.appevents.iap;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.RestrictTo;
import com.facebook.internal.FeatureManager;
import com.facebook.w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class k {

    @NotNull
    public static final k a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    static {
        a = new k();
        b = new AtomicBoolean(false);
    }

    private k() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        b.set(true);     // Catch: Throwable -> L7
        b();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L17;
        return;
    L17:
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
        return;
    L6:
        if (b.get() == true) goto L8;
        return;
    L8:
        if (a.c() == false) goto L12;
        FeatureManager r1 = FeatureManager.a;     // Catch: Throwable -> L14
        if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib2) == false) goto L12;
        f r2 = f.a;     // Catch: Throwable -> L14
        f.d(w.l());     // Catch: Throwable -> L14
        return;
    L12:
        a.g();     // Catch: Throwable -> L14
    }

    private final boolean c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return false;
    L17:
        Context r0 = w.l();     // Catch: Throwable -> L13 Exception -> L16
        ApplicationInfo r1 = r0.getPackageManager().getApplicationInfo(r0.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L13 Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r1, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");     // Catch: Throwable -> L13 Exception -> L16
        String r3 = r1.metaData.getString("com.google.android.play.billingclient.version");     // Catch: Throwable -> L13 Exception -> L16
        if (r3 != null) goto L8;
        return false;
    L8:
        goto L15
    L10:
        if (Integer.parseInt((String) kotlin.text.h.J0(r3, new String[]{"."}, false, 3, 2, null).get(0)) < 2) goto L19;
        return true;
    L19:
        return false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    L15:
        return false;
    }
}
