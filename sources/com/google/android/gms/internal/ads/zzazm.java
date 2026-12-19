package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazm extends zzazs {
    private final zzayl zzi;
    private long zzj;

    public zzazm(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, zzayl r14) {
        super(r8, "1LUIVO6lhWmBJfHw9DMAIriIU/Yodc7yYpCjENKu6ENqSuhgH3MJrJCpj/jKq6Pa", "V8P78mWO+MxnWR283vMX+BSDXEvrm8XlQCYXMpvUe5w=", r11, r12, 53);
        this.zzi = r14;
        if (r14 == null) goto L6;
        this.zzj = r14.zza();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzi == null) goto L6;
        this.zze.zzV(((Long) this.zzf.invoke(null, new Object[]{Long.valueOf(this.zzj)})).longValue());
        return;
    }
}
