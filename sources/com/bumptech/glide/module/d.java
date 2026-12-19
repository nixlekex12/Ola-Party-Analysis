package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d {
    private final Context a;

    public d(Context r1) {
        this.a = r1;
    }

    private static b b(String r3) {
        Class<?> r4 = Class.forName(r3);     // Catch: ClassNotFoundException -> L20
        Object r0 = null;
        r0 = r4.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L6 NoSuchMethodException -> L8 IllegalAccessException -> L10 InstantiationException -> L12
    L15:
        if ((r0 instanceof b) == false) goto L19;
        return (b) r0;
    L19:
        throw new RuntimeException("Expected instanceof GlideModule, but found: " + r0);
    L6:
        e = move-exception;
        c(r4, e);
    L20:
        e = move-exception;
        throw new IllegalArgumentException("Unable to find GlideModule implementation", e);
    }

    private static void c(Class<?> r3, Exception r4) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + r3, r4);
    }

    public List<b> a() {
        m.u("ManifestParser", 3);
        ArrayList r2 = new ArrayList();
        ApplicationInfo r3 = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L16
        if (r3.metaData != null) goto L7;
        m.u("ManifestParser", 3);     // Catch: PackageManager.NameNotFoundException -> L16
        return r2;
    L7:
        m.u("ManifestParser", 2);     // Catch: PackageManager.NameNotFoundException -> L16
        Iterator<String> r4 = r3.metaData.keySet().iterator();     // Catch: PackageManager.NameNotFoundException -> L16
    L9:
        if (r4.hasNext() == false) goto L14;
        String r5 = r4.next();     // Catch: PackageManager.NameNotFoundException -> L16
        if ("GlideModule".equals(r3.metaData.get(r5)) == false) goto L9;
        r2.add(b(r5));     // Catch: PackageManager.NameNotFoundException -> L16
        m.u("ManifestParser", 3);     // Catch: PackageManager.NameNotFoundException -> L16
        goto L9
    L14:
        m.u("ManifestParser", 3);
        return r2;
    L16:
        e = move-exception;
        throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
    }
}
