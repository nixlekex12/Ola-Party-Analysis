package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhbg {
    public zzhbg() {
    }

    static zzhay zzb(Class r11) {
        ClassLoader r2 = zzhbg.class.getClassLoader();
        if (r11.equals(zzhay.class) == false) goto L6;
        String r1 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
    L53:
    L24:
        Iterator r0 = ServiceLoader.load(zzhbg.class, r2).iterator();
        ArrayList r3 = new ArrayList();
    L26:
        if (r0.hasNext() == false) goto L32;
        r3.add((zzhay) r11.cast(((zzhbg) r0.next()).zza()));     // Catch: ServiceConfigurationError -> L29
    L29:
        e = move-exception;
        Logger.getLogger(zzhat.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(r11.getSimpleName()), e);
        goto L26
    L32:
        if (r3.size() != 1) goto L36;
        return (zzhay) r3.get(0);
    L36:
        if (r3.size() != 0) goto L56;
        return null;
    L56:
        return (zzhay) r11.getMethod("combine", new Class[]{Collection.class}).invoke(null, new Object[]{r3});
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
        return (zzhay) r11.cast(((zzhbg) Class.forName(r1, true, r2).getConstructor(new Class[0]).newInstance(new Object[0])).zza());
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
        if (r11.getPackage().equals(zzhbg.class.getPackage()) == false) goto L50;
        r1 = String.format("%s.BlazeGenerated%sLoader", new Object[]{r11.getPackage().getName(), r11.getSimpleName()});
        goto L53
    L50:
        throw new IllegalArgumentException(r11.getName());
    }

    protected abstract zzhay zza();
}
