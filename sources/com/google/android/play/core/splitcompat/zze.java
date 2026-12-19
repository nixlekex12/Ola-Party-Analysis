package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    private final long zza;
    private final Context zzb;
    private File zzc;

    public zze(Context r3) throws PackageManager.NameNotFoundException {
        this.zzb = r3;
        this.zza = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;
    }

    public static void zzl(File r4) throws IOException {
        if (r4.isDirectory() == false) goto L11;
        File[] r0 = r4.listFiles();
        if (r0 == null) goto L11;
        int r2 = 0;
    L8:
        if (r2 >= r0.length) goto L11;
        zzl(r0[r2]);
        r2 = r2 + 1;
    L11:
        if (r4.exists() == true) goto L13;
        return;
    L13:
        if (r4.delete() == false) goto L16;
        return;
    L16:
        throw new IOException(String.format("Failed to delete '%s'", new Object[]{r4.getAbsolutePath()}));
    }

    public static void zzm(File r2) {
        r2.setWritable(false, true);
        r2.setWritable(false, false);
    }

    public static boolean zzp(File r0) {
        if (r0.canWrite() == true) goto L6;
        return true;
    L6:
        return false;
    }

    private static File zzq(File r1, String r2) throws IOException {
        File r0 = new File(r1, r2);
        if (r0.getCanonicalPath().startsWith(r1.getCanonicalPath()) == false) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    private final File zzr() throws IOException {
        File r0 = new File(zzw(), "native-libraries");
        zzu(r0);
        return r0;
    }

    private final File zzs(String r2) throws IOException {
        File r3 = zzq(zzr(), r2);
        zzu(r3);
        return r3;
    }

    private final File zzt() throws IOException {
        File r0 = new File(zzw(), "verified-splits");
        zzu(r0);
        return r0;
    }

    private static File zzu(File r2) throws IOException {
        if (r2.exists() == true) goto L5;
        r2.mkdirs();
        if (r2.isDirectory() == false) goto L13;
        return r2;
    L13:
        throw new IOException("Unable to create directory: ".concat(String.valueOf(r2.getAbsolutePath())));
    L5:
        if (r2.isDirectory() == false) goto L8;
        return r2;
    L8:
        throw new IllegalArgumentException("File input must be directory when it exists.");
    }

    private final File zzv() throws IOException {
        if (this.zzc != null) goto L9;
        Context r0 = this.zzb;
        if (r0 == null) goto L8;
        this.zzc = r0.getFilesDir();
        goto L9
    L8:
        throw new IllegalStateException("context must be non-null to populate null filesDir");
    L9:
        File r1 = new File(this.zzc, "splitcompat");
        zzu(r1);
        return r1;
    }

    private final File zzw() throws IOException {
        File r0 = new File(zzv(), Long.toString(this.zza));
        zzu(r0);
        return r0;
    }

    private static String zzx(String r1) {
        return String.valueOf(r1).concat(".apk");
    }

    public final File zza(String r4) throws IOException {
        File r0 = new File(zzw(), "dex");
        zzu(r0);
        File r5 = zzq(r0, r4);
        zzu(r5);
        return r5;
    }

    public final File zzb() throws IOException {
        File r0 = new File(zzw(), "unverified-splits");
        zzu(r0);
        return r0;
    }

    public final File zzc(String r1, String r2) throws IOException {
        return zzq(zzs(r1), r2);
    }

    public final File zzd() throws IOException {
        return new File(zzw(), "lock.tmp");
    }

    public final File zze(String r2) throws IOException {
        return zzq(zzb(), zzx(r2));
    }

    public final File zzf(File r2) throws IOException {
        return zzq(zzt(), r2.getName());
    }

    public final File zzg(String r2) throws IOException {
        return zzq(zzt(), zzx(r2));
    }

    final List zzh() throws IOException {
        ArrayList r0 = new ArrayList();
        File[] r1 = zzr().listFiles();
        if (r1 == null) goto L11;
        int r2 = 0;
    L6:
        if (r2 >= r1.length) goto L11;
        File r3 = r1[r2];
        if (r3.isDirectory() == false) goto L10;
        r0.add(r3.getName());
    L10:
        r2 = r2 + 1;
    L11:
        return r0;
    }

    final Set zzi(String r5) throws IOException {
        HashSet r0 = new HashSet();
        File[] r6 = zzs(r5).listFiles();
        if (r6 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r6.length) goto L11;
        File r2 = r6[r1];
        if (r2.isFile() == false) goto L10;
        r0.add(r2);
    L10:
        r1 = r1 + 1;
    L11:
        return r0;
    }

    final Set zzj() throws IOException {
        File r0 = zzt();
        HashSet r1 = new HashSet();
        File[] r2 = r0.listFiles();
        if (r2 == null) goto L15;
        int r3 = 0;
    L6:
        if (r3 >= r2.length) goto L15;
        File r4 = r2[r3];
        if (r4.isFile() == false) goto L14;
        if (r4.getName().endsWith(".apk") == false) goto L14;
        if (zzp(r4) == false) goto L14;
        String r5 = r4.getName();
        r1.add(new zzb(r4, r5.substring(0, r5.length() - 4)));
    L14:
        r3 = r3 + 1;
    L15:
        return r1;
    }

    public final void zzk() throws IOException {
        File r0 = zzv();
        String[] r1 = r0.list();
        if (r1 == null) goto L11;
        int r2 = 0;
    L6:
        if (r2 >= r1.length) goto L15;
        String r3 = r1[r2];
        if (r3.equals(Long.toString(this.zza)) == true) goto L10;
        File r4 = new File(r0, r3);
        r4.toString();
        zzl(r4);
    L10:
        r2 = r2 + 1;
        goto L6
    L15:
        return;
    }

    final void zzn(String r1) throws IOException {
        zzl(zzs(r1));
    }

    final void zzo(File r3) throws IOException {
        if (r3.getParentFile().getParentFile().equals(zzr()) == false) goto L7;
        zzl(r3);
        return;
    L7:
        throw new IllegalStateException("File to remove is not a native library");
    }
}
