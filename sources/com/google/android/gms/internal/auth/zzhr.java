package com.google.android.gms.internal.auth;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhr extends zzeu implements zzfx {
    private static final zzhr zzb = null;
    private zzey zzd;

    static {
        zzhr r0 = new zzhr();
        zzb = r0;
        zzeu.zzg(zzhr.class, r0);
    }

    private zzhr() {
        this.zzd = zzeu.zzc();
    }

    static /* synthetic */ zzhr zzj() {
        return zzb;
    }

    public static zzhr zzk(byte[] r1) throws zzfa {
        return (zzhr) zzeu.zzb(zzb, r1);
    }

    @Override // com.google.android.gms.internal.auth.zzeu
    protected final Object zzi(int r1, Object r2, Object r3) {
        int r4 = r1 - 1;
        if (r4 == 0) goto L22;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        zzhp r5 = null;
        if (r4 == 4) goto L16;
        if (r4 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzhq(r5);
    L18:
        return new zzhr();
    L20:
        return zzeu.zzf(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
    L22:
        return (byte) 1;
    }

    public final List zzl() {
        return this.zzd;
    }
}
