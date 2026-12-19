package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzjw {
    private static final Logger zza = null;
    private static final String zzb = null;

    static {
        zza = Logger.getLogger(zzjj.class.getName());
        zzb = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
    }

    zzjw() {
    }

    static zzjo zzb(Class r11) {
        ClassLoader r1 = zzjw.class.getClassLoader();
        if (r11.equals(zzjo.class) == false) goto L6;
        String r2 = zzb;
    L53:
    L24:
        Iterator r0 = ServiceLoader.load(zzjw.class, r1).iterator();
        ArrayList r3 = new ArrayList();
    L26:
        if (r0.hasNext() == false) goto L32;
        r3.add(r11.cast(((zzjw) r0.next()).zza()));     // Catch: ServiceConfigurationError -> L29
    L29:
        e = move-exception;
        zza.logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(r11.getSimpleName()), e);
        goto L26
    L32:
        if (r3.size() != 1) goto L36;
        return (zzjo) r3.get(0);
    L36:
        if (r3.size() != 0) goto L56;
        return null;
    L56:
        return (zzjo) r11.getMethod("combine", new Class[]{Collection.class}).invoke(null, new Object[]{r3});
    L43:
        e = move-exception;
        throw new IllegalStateException(e);
    L46:
        e = move-exception;
        throw new IllegalStateException(e);
    L40:
        e = move-exception;
        throw new IllegalStateException(e);
    L54:
    L11:
        return (zzjo) r11.cast(((zzjw) Class.forName(r2, true, r1).getConstructor(new Class[0]).newInstance(new Object[0])).zza());
    L15:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L24
    L12:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L24
    L18:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L24
    L21:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L24
    L6:
        if (r11.getPackage().equals(zzjw.class.getPackage()) == false) goto L50;
        r2 = String.format("%s.BlazeGenerated%sLoader", new Object[]{r11.getPackage().getName(), r11.getSimpleName()});
        goto L53
    L50:
        throw new IllegalArgumentException(r11.getName());
    }

    protected abstract zzjo zza();
}
