package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzc extends zzv {
    private final Integer zzb;
    private final Map zzc;

    /* synthetic */ zzc(Integer r1, Map r2, zzb r3) {
        this.zzb = r1;
        this.zzc = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzv) == false) goto L17;
        zzv r6 = (zzv) r5;
        Integer r1 = this.zzb;
        if (r1 != null) goto L13;
        if (r6.zza() != null) goto L17;
    L15:
        if (this.zzc.equals(r6.zzb()) == false) goto L17;
        return true;
    L13:
        if (r1.equals(r6.zza()) == true) goto L15;
    L17:
        return false;
    }

    public final int hashCode() {
        Integer r0 = this.zzb;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return ((r1 ^ 1000003) * 1000003) ^ this.zzc.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.zzb + ", splitInstallErrorCodeByModule=" + String.valueOf(this.zzc) + "}";
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    @Nullable
    @SplitInstallErrorCode
    public final Integer zza() {
        return this.zzb;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    public final Map zzb() {
        return this.zzc;
    }
}
