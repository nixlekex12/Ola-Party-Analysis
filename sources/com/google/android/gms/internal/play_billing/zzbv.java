package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzbv {
    private static final Logger zza = null;
    private static final String zzb = null;

    static {
        zza = Logger.getLogger(zzbi.class.getName());
        zzb = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
    }

    zzbv() {
    }

    static zzbn zzb(Class r11) {
        ClassLoader r2 = zzbv.class.getClassLoader();
        if (r11.equals(zzbn.class) == false) goto L6;
        String r1 = zzb;
    L53:
    L24:
        Iterator r0 = ServiceLoader.load(zzbv.class, r2).iterator();
        ArrayList r3 = new ArrayList();
    L26:
        if (r0.hasNext() == false) goto L32;
        r3.add((zzbn) r11.cast(((zzbv) r0.next()).zza()));     // Catch: ServiceConfigurationError -> L29
    L29:
        e = move-exception;
        zza.logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(r11.getSimpleName()), e);
        goto L26
    L32:
        if (r3.size() != 1) goto L36;
        return (zzbn) r3.get(0);
    L36:
        if (r3.size() != 0) goto L56;
        return null;
    L56:
        return (zzbn) r11.getMethod("combine", new Class[]{Collection.class}).invoke(null, new Object[]{r3});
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
        return (zzbn) r11.cast(((zzbv) Class.forName(r1, true, r2).getConstructor(new Class[0]).newInstance(new Object[0])).zza());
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
        if (r11.getPackage().equals(zzbv.class.getPackage()) == false) goto L50;
        r1 = String.format("%s.BlazeGenerated%sLoader", new Object[]{r11.getPackage().getName(), r11.getSimpleName()});
        goto L53
    L50:
        throw new IllegalArgumentException(r11.getName());
    }

    protected abstract zzbn zza();
}
