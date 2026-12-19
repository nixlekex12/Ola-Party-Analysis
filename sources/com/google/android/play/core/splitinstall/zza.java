package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends SplitInstallSessionState {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;
    private final long zze;
    private final List zzf;
    private final List zzg;
    private final PendingIntent zzh;
    private final List zzi;

    zza(int r1, int r2, int r3, long r4, long r6, @Nullable List r8, @Nullable List r9, @Nullable PendingIntent r10, @Nullable List r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long bytesDownloaded() {
        return this.zzd;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof SplitInstallSessionState) == false) goto L46;
        SplitInstallSessionState r9 = (SplitInstallSessionState) r8;
        if (this.zza != r9.sessionId()) goto L46;
        if (this.zzb != r9.status()) goto L46;
        if (this.zzc != r9.errorCode()) goto L46;
        if (this.zzd != r9.bytesDownloaded()) goto L46;
        if (this.zze != r9.totalBytesToDownload()) goto L46;
        List r1 = this.zzf;
        if (r1 != null) goto L23;
        if (r9.zzb() != null) goto L46;
    L24:
        List r2 = this.zzg;
        if (r2 != null) goto L30;
        if (r9.zza() != null) goto L46;
    L31:
        PendingIntent r3 = this.zzh;
        if (r3 != null) goto L37;
        if (r9.resolutionIntent() != null) goto L46;
    L38:
        List r4 = this.zzi;
        List r10 = r9.zzc();
        if (r4 != null) goto L43;
        if (r10 != null) goto L46;
    L45:
        return true;
    L43:
        if (r4.equals(r10) == true) goto L45;
    L37:
        if (r3.equals(r9.resolutionIntent()) == false) goto L46;
    L30:
        if (r2.equals(r9.zza()) == false) goto L46;
    L23:
        if (r1.equals(r9.zzb()) == true) goto L24;
    L46:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @SplitInstallErrorCode
    public final int errorCode() {
        return this.zzc;
    }

    public final int hashCode() {
        int r0 = ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
        long r2 = this.zzd;
        long r3 = r2 ^ (r2 >>> 32);
        long r5 = this.zze;
        long r4 = (r5 >>> 32) ^ r5;
        List r6 = this.zzf;
        int r7 = 0;
        if (r6 != null) goto L5;
        int r8 = 0;
    L6:
        int r9 = (int) r3;
        int r1 = ((r0 * 1000003) ^ r9) * 1000003;
        int r10 = (((r1 ^ ((int) r4)) * 1000003) ^ r8) * 1000003;
        List r11 = this.zzg;
        if (r11 != null) goto L9;
        int r12 = 0;
    L10:
        int r13 = (r10 ^ r12) * 1000003;
        PendingIntent r14 = this.zzh;
        if (r14 != null) goto L13;
        int r15 = 0;
    L14:
        int r16 = (r13 ^ r15) * 1000003;
        List r17 = this.zzi;
        if (r17 == null) goto L19;
        r7 = r17.hashCode();
    L19:
        return r16 ^ r7;
    L13:
        r15 = r14.hashCode();
        goto L14
    L9:
        r12 = r11.hashCode();
        goto L10
    L5:
        r8 = r6.hashCode();
        goto L6
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    @Deprecated
    public final PendingIntent resolutionIntent() {
        return this.zzh;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int sessionId() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @SplitInstallSessionStatus
    public final int status() {
        return this.zzb;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.zza + ", status=" + this.zzb + ", errorCode=" + this.zzc + ", bytesDownloaded=" + this.zzd + ", totalBytesToDownload=" + this.zze + ", moduleNamesNullable=" + String.valueOf(this.zzf) + ", languagesNullable=" + String.valueOf(this.zzg) + ", resolutionIntent=" + String.valueOf(this.zzh) + ", splitFileIntents=" + String.valueOf(this.zzi) + "}";
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long totalBytesToDownload() {
        return this.zze;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    final List zza() {
        return this.zzg;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    final List zzb() {
        return this.zzf;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    final List zzc() {
        return this.zzi;
    }
}
