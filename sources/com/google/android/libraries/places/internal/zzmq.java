package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmq {
    private static final Comparator zza = null;
    private static final Comparator zzb = null;
    private static final zzmq zzc = null;
    private final zzmo zzd;

    static {
        zza = new zzmi();
        zzb = new zzmj();
        zzc = new zzmq(new zzmo(Collections.emptyList()));
    }

    private zzmq(zzmo r1) {
        this.zzd = r1;
    }

    public static zzmq zza() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ Comparator zzb() {
        return zza;
    }

    public final boolean equals(@NullableDecl Object r2) {
        if ((r2 instanceof zzmq) == true) goto L5;
        return false;
    L5:
        if (((zzmq) r2).zzd.equals(this.zzd) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return ~this.zzd.hashCode();
    }

    public final String toString() {
        return this.zzd.toString();
    }
}
