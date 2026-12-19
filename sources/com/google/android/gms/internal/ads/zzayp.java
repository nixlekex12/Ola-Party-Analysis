package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayp extends zzazs {
    public zzayp(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "g3h/WBQ8k1SqFyNwcX6aXlyabMyZPKS0QgL4qcVfix1XI+70++CdiHkDZKRlUPQw", "8DR7pqgII7Dvg/rx7G/5VQ7MbFexA62WxQA5oVjQDIU=", r11, r12, 89);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        String r0 = (String) this.zzf.invoke(null, new Object[0]);
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzh(r0);     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
