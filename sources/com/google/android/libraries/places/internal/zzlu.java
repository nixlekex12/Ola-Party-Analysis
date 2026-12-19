package com.google.android.libraries.places.internal;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlu extends zzlp {
    private static final boolean zza = false;
    private static final boolean zzb = false;
    private static final zzlo zzc = null;

    final class zza {
        zza() {
        }

        static boolean zza() {
            return zzlu.zzt();
        }
    }

    static {
        zza = zza.zza();
        String r0 = Build.FINGERPRINT;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        zzb = r1;
        zzc = new AnonymousClass1();
        return;
    L5:
        if ("robolectric".equals(r0) == true) goto L8;
        r1 = false;
        goto L8
    }

    public zzlu() {
    }

    static Class<?> zzp() {
        return VMStack.getStackClass2();
    }

    static String zzq() {
        return VMStack.getStackClass2().getName();
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ boolean zzr() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ boolean zzs() {
        return zza;
    }

    static boolean zzt() {
        Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", new Class[0]);     // Catch: Throwable -> L5
        String r1 = zzq();     // Catch: Throwable -> L5
        return zza.class.getName().equals(r1);
    L8:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzlp
    protected zzky zze(String r1) {
        return zzlx.zzb(r1);
    }

    @Override // com.google.android.libraries.places.internal.zzlp
    protected zzlo zzh() {
        return zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzlp
    protected zzmd zzj() {
        return zzly.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzlp
    protected String zzm() {
        return "platform: Android";
    }
}
