package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
class zzhb implements zzhd {
    protected final zzgi zzs;

    zzhb(zzgi r1) {
        Preconditions.checkNotNull(r1);
        this.zzs = r1;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzgf zzaA() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final Context zzav() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final Clock zzaw() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzaa zzax() {
        throw null;
    }

    public void zzay() {
        this.zzs.zzaA().zzay();
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    @Pure
    public final zzey zzaz() {
        throw null;
    }

    public void zzg() {
        this.zzs.zzaA().zzg();
    }
}
