package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.content.pm.d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam {
    private final com.google.android.play.core.splitcompat.zze zza;
    private final zzah zzb;
    private final Context zzc;
    private final zzal zzd;

    @Nullable
    private PackageInfo zze;

    public zzam(Context r3, com.google.android.play.core.splitcompat.zze r4, zzah r5) {
        zzal r0 = new zzal(new com.google.android.play.core.splitcompat.zza(r4));
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r3;
        this.zzd = r0;
    }

    @Nullable
    private final PackageInfo zzd() {
        if (this.zze != null) goto L9;
        this.zze = this.zzc.getPackageManager().getPackageInfo(this.zzc.getPackageName(), 64);     // Catch: PackageManager.NameNotFoundException -> L6
    L6:
        return null;
    L9:
        return this.zze;
    }

    @Nullable
    private static X509Certificate zze(Signature r2) {
        return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(r2.toByteArray()));
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Cannot decode certificate.", e);
        return null;
    }

    public final boolean zza(File[] r8) throws IOException, XmlPullParserException {
        PackageInfo r0 = zzd();
        if (Build.VERSION.SDK_INT < 28) goto L5;
        long r1 = d.a(r0);
    L6:
        AssetManager r2 = (AssetManager) zzbk.zzc(AssetManager.class);
        int r3 = r8.length;
    L7:
        r3 = r3 - 1;
        if (r3 < 0) goto L13;
        this.zzd.zzb(r2, r8[r3]);
        if (r1 == this.zzd.zza()) goto L7;
        return false;
    L13:
        return true;
    L5:
        r1 = r0.versionCode;
        goto L6
    }

    public final boolean zzb(List r3) throws IOException {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        String r0 = ((Intent) r4.next()).getStringExtra("split_id");
        if (this.zza.zzg(r0).exists() == true) goto L4;
        return false;
    L9:
        return true;
    }

    public final boolean zzc(File[] r13) {
        PackageInfo r2 = zzd();
        ArrayList r3 = null;
        if (r2 == null) goto L14;
        if (r2.signatures == null) goto L14;
        r3 = new ArrayList();
        Signature[] r4 = r2.signatures;
        int r5 = r4.length;
        int r6 = 0;
    L8:
        if (r6 >= r5) goto L14;
        X509Certificate r7 = zze(r4[r6]);
        if (r7 == null) goto L12;
        r3.add(r7);
    L12:
        r6 = r6 + 1;
    L14:
        if (r3 != null) goto L16;
    L53:
        Log.e("SplitCompat", "No app certificates found.");
        return false;
    L16:
        if (r3.isEmpty() == true) goto L53;
        int r8 = r13.length;
    L19:
        r8 = r8 - 1;
        if (r8 < 0) goto L51;
        String r9 = r13[r8].getAbsolutePath();     // Catch: Exception -> L48
        X509Certificate[][] r10 = zzi.zza(r9);     // Catch: Exception -> L44
        if (r10 == null) goto L43;
        if (r10.length == 0) goto L43;
        if (r10[0].length == 0) goto L43;
        if (r3.isEmpty() == true) goto L32;
        Iterator r11 = r3.iterator();     // Catch: Exception -> L48
    L36:
        if (r11.hasNext() == false) goto L19;
        X509Certificate r12 = (X509Certificate) r11.next();     // Catch: Exception -> L48
        int r14 = r10.length;     // Catch: Exception -> L48
        int r15 = 0;
    L38:
        if (r15 >= r14) goto L42;
        if (r10[r15][0].equals(r12) == true) goto L36;
        r15 = r15 + 1;     // Catch: Exception -> L48
        goto L38
    L42:
        Log.i("SplitCompat", "There's an app certificate that doesn't sign the split.");     // Catch: Exception -> L48
    L46:
        Log.e("SplitCompat", "Split verification failure.");     // Catch: Exception -> L48
        return false;
    L32:
        String r16 = "No certificates found for app.";
    L33:
        Log.e("SplitCompat", r16);     // Catch: Exception -> L48
    L43:
        r16 = "Downloaded split " + r9 + " is not signed.";     // Catch: Exception -> L48
        goto L33
    L44:
        e = move-exception;
        Log.e("SplitCompat", "Downloaded split " + r9 + " is not signed.", e);     // Catch: Exception -> L48
    L48:
        e = move-exception;
        Log.e("SplitCompat", "Split verification error.", e);
        return false;
    L51:
        return true;
    }
}
