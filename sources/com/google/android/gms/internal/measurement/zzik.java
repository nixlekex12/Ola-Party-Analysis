package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzik;
import com.google.android.gms.internal.measurement.zzil;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzik<MessageType extends zzil<MessageType, BuilderType>, BuilderType extends zzik<MessageType, BuilderType>> implements zzli {
    public zzik() {
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzau();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final /* synthetic */ zzli zzaA(byte[] r3, zzjo r4) throws zzkm {
        return zzax(r3, 0, r3.length, r4);
    }

    public abstract zzik zzau();

    protected abstract zzik zzav(zzil r1);

    public zzik zzaw(byte[] r1, int r2, int r3) throws zzkm {
        throw null;
    }

    public zzik zzax(byte[] r1, int r2, int r3, zzjo r4) throws zzkm {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final /* bridge */ /* synthetic */ zzli zzay(zzlj r2) {
        if (zzbR().getClass().isInstance(r2) == false) goto L7;
        return zzav((zzil) r2);
    L7:
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final /* synthetic */ zzli zzaz(byte[] r3) throws zzkm {
        return zzaw(r3, 0, r3.length);
    }
}
