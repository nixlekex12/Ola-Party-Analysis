package com.google.android.play.core.splitcompat;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn {
    private static final Pattern zza = null;
    private final zze zzb;

    static {
        zza = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    }

    zzn(zze r1) throws IOException {
        this.zzb = r1;
    }

    static /* bridge */ /* synthetic */ Set zza(zzn r2, Set r3, zzt r4, ZipFile r5) {
        HashSet r0 = new HashSet();
        r2.zzf(r4, r3, new zzj(r2, r0, r4, r5));
        return r0;
    }

    static /* bridge */ /* synthetic */ void zzd(zzn r0, zzt r1, Set r2, zzl r3) {
        r0.zzf(r1, r2, r3);
    }

    @RequiresApi
    private static void zze(zzt r8, zzk r9) throws IOException {
        ZipFile r0 = new ZipFile(r8.zza());     // Catch: IOException -> L28
        r8.zzb();     // Catch: IOException -> L26
        HashMap r10 = new HashMap();     // Catch: IOException -> L26
        Enumeration<? extends ZipEntry> r1 = r0.entries();     // Catch: IOException -> L26
    L5:
        if (r1.hasMoreElements() == false) goto L12;
        ZipEntry r2 = r1.nextElement();     // Catch: IOException -> L26
        String r3 = r2.getName();     // Catch: IOException -> L26
        Matcher r4 = zza.matcher(r3);     // Catch: IOException -> L26
        if (r4.matches() == false) goto L5;
        String r5 = r4.group(1);     // Catch: IOException -> L26
        String r6 = r4.group(2);     // Catch: IOException -> L26
        Set r7 = (Set) r10.get(r5);     // Catch: IOException -> L26
        if (r7 != null) goto L11;
        r7 = new HashSet();     // Catch: IOException -> L26
        r10.put(r5, r7);     // Catch: IOException -> L26
    L11:
        r7.add(new zzm(r2, r6));     // Catch: IOException -> L26
        goto L5
    L12:
        HashMap r11 = new HashMap();     // Catch: IOException -> L26
        String[] r12 = Build.SUPPORTED_ABIS;     // Catch: IOException -> L26
        int r13 = r12.length;     // Catch: IOException -> L26
        int r14 = 0;
    L13:
        if (r14 >= r13) goto L24;
        String r15 = r12[r14];     // Catch: IOException -> L26
        if (r10.containsKey(r15) == false) goto L23;
        Iterator r16 = ((Set) r10.get(r15)).iterator();     // Catch: IOException -> L26
    L18:
        if (r16.hasNext() == false) goto L23;
        zzm r17 = (zzm) r16.next();     // Catch: IOException -> L26
        if (r11.containsKey(r17.zza) == true) goto L18;
        r11.put(r17.zza, r17);     // Catch: IOException -> L26
    L23:
        r14 = r14 + 1;     // Catch: IOException -> L26
        goto L13
    L24:
        r9.zza(r0, new HashSet(r11.values()));     // Catch: IOException -> L26
        r0.close();     // Catch: IOException -> L26
        return;
    L26:
        e = e;
    L30:
        if (r0 != null) goto L36;
    L35:
        throw e;
    L36:
        r0.close();     // Catch: IOException -> L33
    L33:
        e = move-exception;
        zzf.zza(e, e);
    L28:
        e = e;
        r0 = null;
        goto L30
    }

    private final void zzf(zzt r9, Set r10, zzl r11) throws IOException {
        Iterator r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L13;
        zzm r0 = (zzm) r12.next();
        File r1 = this.zzb.zzc(r9.zzb(), r0.zza);
        boolean r3 = false;
        if (r1.exists() == false) goto L12;
        if (r1.length() != r0.zzb.getSize()) goto L12;
        if (zze.zzp(r1) == false) goto L12;
        r3 = true;
    L12:
        r11.zza(r0, r1, r3);
        goto L4
    }

    @Nullable
    @RequiresApi
    final Set zzb(zzt r4) throws IOException {
        AtomicBoolean r0 = new AtomicBoolean(true);
        HashSet r1 = new HashSet();
        zze(r4, new zzh(this, r4, r1, r0));
        if (r0.get() == false) goto L5;
        return r1;
    L5:
        return null;
    }

    @RequiresApi
    final Set zzc() throws IOException {
        Set r0 = this.zzb.zzj();
        Iterator r1 = this.zzb.zzh().iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        String r2 = (String) r1.next();
        Iterator r6 = r0.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        if (((zzt) r6.next()).zzb().equals(r2) == false) goto L7;
    L11:
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", new Object[]{r2}));
        this.zzb.zzn(r2);
        goto L4
    L12:
        HashSet r3 = new HashSet();
        Iterator r4 = r0.iterator();
    L14:
        if (r4.hasNext() == false) goto L22;
        zzt r5 = (zzt) r4.next();
        HashSet r7 = new HashSet();
        zze(r5, new zzi(this, r7, r5));
        Iterator r8 = this.zzb.zzi(r5.zzb()).iterator();
    L17:
        if (r8.hasNext() == false) goto L21;
        File r9 = (File) r8.next();
        if (r7.contains(r9) == true) goto L17;
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", new Object[]{r9.getAbsolutePath(), r5.zzb(), r5.zza().getAbsolutePath()}));
        this.zzb.zzo(r9);
        goto L17
    L21:
        r3.addAll(r7);
        goto L14
    L22:
        return r3;
    }
}
