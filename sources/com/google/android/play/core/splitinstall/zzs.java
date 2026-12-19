package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs {
    public static final /* synthetic */ int zza = 0;
    private static final com.google.android.play.core.splitinstall.internal.zzu zzb = null;
    private final Context zzc;
    private final String zzd;

    static {
        zzb = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallInfoProvider");
    }

    zzs(Context r1) {
        this.zzc = r1;
        this.zzd = r1.getPackageName();
    }

    public zzs(Context r1, String r2) {
        this.zzc = r1;
        this.zzd = r2;
    }

    public static String zzb(String r2) {
        if (r2.startsWith("config.") == false) goto L7;
        return "";
    L7:
        return r2.split("\\.config\\.", 2)[0];
    }

    public static boolean zze(String r1) {
        if (r1.startsWith("config.") == false) goto L5;
        return true;
    L5:
        if (r1.contains(".config.") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static final Set zzf(PackageInfo r3) {
        HashSet r0 = new HashSet();
        Iterator r4 = zzh(r3).iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r1 = (String) r4.next();
        if (zze(r1) == true) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    @Nullable
    private final PackageInfo zzg() {
        return this.zzc.getPackageManager().getPackageInfo(this.zzd, TJ.FLAG_FORCESSE3);
    L4:
        zzb.zzb("App is not found in PackageManager", new Object[0]);
        return null;
    }

    private static final Set zzh(PackageInfo r5) {
        Bundle r0 = r5.applicationInfo.metaData;
        HashSet r1 = new HashSet();
        if (r0 == null) goto L12;
        String r2 = r0.getString("com.android.dynamic.apk.fused.modules");
        if (r2 != null) goto L8;
    L11:
        zzb.zza("App has no fused modules.", new Object[0]);
        goto L12
    L8:
        if (r2.isEmpty() == true) goto L11;
        Collections.addAll(r1, r2.split(",", -1));
        r1.remove("");
        r1.remove("base");
    L12:
        String[] r6 = r5.splitNames;
        if (r6 == null) goto L15;
        zzb.zza("Adding splits from package manager: %s", new Object[]{Arrays.toString(r6)});
        Collections.addAll(r1, r6);
    L16:
        zzq r7 = zzr.zza();
        if (r7 == null) goto L19;
        r1.addAll(r7.zza());
    L19:
        return r1;
    L15:
        zzb.zza("No splits are found or app cannot be found in package manager.", new Object[0]);
        goto L16
    }

    @Nullable
    public final zzk zza(@Nullable Bundle r4) {
        if (r4 != null) goto L6;
        zzb.zze("No metadata found in Context.", new Object[0]);
        return null;
    L6:
        int r5 = r4.getInt("com.android.vending.splits");
        if (r5 != 0) goto L17;
        zzb.zze("No metadata found in AndroidManifest.", new Object[0]);
        return null;
    L17:
        XmlResourceParser r6 = this.zzc.getResources().getXml(r5);     // Catch: Resources.NotFoundException -> L15
        zzk r7 = zzbg.zza(r6, new zzi());
        if (r7 != null) goto L14;
        zzb.zze("Can't parse languages metadata.", new Object[0]);
    L14:
        return r7;
    L15:
        zzb.zze("Resource with languages metadata doesn't exist.", new Object[0]);
        return null;
    }

    public final Set zzc() {
        PackageInfo r0 = zzg();
        if (r0 == null) goto L10;
        if (r0.applicationInfo == null) goto L10;
        return zzf(r0);
    L10:
        return new HashSet();
    }

    @Nullable
    public final Set zzd() {
        PackageInfo r0 = zzg();
        HashSet r1 = null;
        if (r0 == null) goto L16;
        ApplicationInfo r2 = r0.applicationInfo;
        if (r2 == null) goto L16;
        zzk r3 = zza(r2.metaData);
        if (r3 != null) goto L10;
        return null;
    L10:
        r1 = new HashSet();
        Set r4 = zzh(r0);
        r4.add("");
        Set r5 = zzf(r0);
        r5.add("");
        Iterator r6 = r3.zza(r5).entrySet().iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        Map.Entry r7 = (Map.Entry) r6.next();
        if (r4.containsAll((Collection) r7.getValue()) == false) goto L12;
        r1.add((String) r7.getKey());
    L16:
        return r1;
    }
}
