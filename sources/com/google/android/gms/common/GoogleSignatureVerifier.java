package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
@ShowFirstParty
@KeepForSdk
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GoogleSignatureVerifier {

    @Nullable
    private static GoogleSignatureVerifier zza;

    @Nullable
    private static volatile Set zzb;
    private final Context zzc;
    private volatile String zzd;

    public GoogleSignatureVerifier(@NonNull Context r1) {
        this.zzc = r1.getApplicationContext();
    }

    @NonNull
    @KeepForSdk
    public static GoogleSignatureVerifier getInstance(@NonNull Context r2) {
        Preconditions.checkNotNull(r2);
        monitor-enter(GoogleSignatureVerifier.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zzn.zze(r2);     // Catch: Throwable -> L10
        zza = new GoogleSignatureVerifier(r2);     // Catch: Throwable -> L10
    L7:
        monitor-exit(GoogleSignatureVerifier.class);     // Catch: Throwable -> L10
        return zza;
    }

    @Nullable
    static final zzj zza(PackageInfo r3, zzj... r4) {
        Signature[] r0 = r3.signatures;
        if (r0 != null) goto L6;
    L17:
        return null;
    L6:
        if (r0.length == 1) goto L9;
        Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
        return null;
    L9:
        int r2 = 0;
        zzk r1 = new zzk(r3.signatures[0].toByteArray());
    L11:
        if (r2 >= r4.length) goto L17;
        if (r4[r2].equals(r1) == true) goto L15;
        r2 = r2 + 1;
        goto L11
    L15:
        return r4[r2];
    }

    public static final boolean zzb(@NonNull PackageInfo r4, boolean r5) {
        if (r5 == false) goto L16;
        if (r4 != null) goto L6;
        PackageInfo r2 = null;
    L17:
        if (r4 != null) goto L19;
    L25:
        return false;
    L19:
        if (r2.signatures == null) goto L25;
        if (r5 == false) goto L22;
        zzj r6 = zza(r2, zzm.zza);
    L23:
        if (r6 == null) goto L25;
        return true;
    L22:
        r6 = zza(r2, new zzj[]{zzm.zza[0]});
        goto L23
    L6:
        if ("com.android.vending".equals(r4.packageName) == false) goto L8;
    L9:
        ApplicationInfo r7 = r4.applicationInfo;
        if (r7 != null) goto L13;
    L11:
        r5 = false;
        goto L16
    L13:
        if ((r7.flags & 129) == 0) goto L11;
        r5 = true;
        goto L16
    L8:
        if ("com.google.android.gms".equals(r4.packageName) == true) goto L9;
    L16:
        r2 = r4;
        goto L17
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private final zzx zzc(@Nullable String r6, boolean r7, boolean r8) {
        String r9 = "null pkg";
        if (r6 != null) goto L7;
        return zzx.zzc("null pkg");
    L7:
        if (r6.equals(this.zzd) == true) goto L39;
        if (zzn.zzg() == false) goto L40;
        zzx r10 = zzn.zzb(r6, GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzc), false, false);
    L32:
        if (r10.zza == false) goto L34;
        this.zzd = r6;
    L34:
        return r10;
    L40:
        PackageInfo r11 = this.zzc.getPackageManager().getPackageInfo(r6, 64);     // Catch: PackageManager.NameNotFoundException -> L35
        boolean r1 = GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzc);
        if (r11 != null) goto L15;
    L14:
        r10 = zzx.zzc(r9);
        goto L32
    L15:
        Signature[] r12 = r11.signatures;
        if (r12 != null) goto L18;
    L30:
        r9 = "single cert required";
        goto L14
    L18:
        if (r12.length != 1) goto L30;
        zzk r13 = new zzk(r11.signatures[0].toByteArray());
        String r3 = r11.packageName;
        zzx r2 = zzn.zza(r3, r13, r1, false);
        if (r2.zza == false) goto L29;
        ApplicationInfo r14 = r11.applicationInfo;
        if (r14 == null) goto L29;
        if ((r14.flags & 2) == 0) goto L29;
        if (zzn.zza(r3, r13, false, true).zza == false) goto L29;
        r9 = "debuggable release cert app rejected";
    L29:
        r10 = r2;
    L35:
        e = move-exception;
        return zzx.zzd("no pkg ".concat(r6), e);
    L39:
        return zzx.zzb();
    }

    @KeepForSdk
    public boolean isGooglePublicSignedPackage(@NonNull PackageInfo r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (zzb(r4, false) == false) goto L9;
        return true;
    L9:
        if (zzb(r4, true) == true) goto L11;
    L14:
        return false;
    L11:
        if (GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzc) == false) goto L13;
        return true;
    L13:
        Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        goto L14
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isPackageGoogleSigned(@Nullable String r2) {
        zzx r3 = zzc(r2, false, false);
        r3.zze();
        return r3.zza;
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isUidGoogleSigned(int r6) {
        String[] r7 = this.zzc.getPackageManager().getPackagesForUid(r6);
        if (r7 == null) goto L14;
        int r0 = r7.length;
        if (r0 == 0) goto L14;
        zzx r1 = null;
        int r3 = 0;
    L8:
        if (r3 >= r0) goto L13;
        r1 = zzc(r7[r3], false, false);
        if (r1.zza == true) goto L15;
        r3 = r3 + 1;
    L15:
        r1.zze();
        return r1.zza;
    L13:
        Preconditions.checkNotNull(r1);
    L14:
        r1 = zzx.zzc("no pkgs");
        goto L15
    }
}
