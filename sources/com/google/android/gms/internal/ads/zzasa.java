package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasa implements zzaqo {
    private final Map zza;
    private long zzb;
    private final zzarz zzc;
    private final int zzd;

    public zzasa(zzarz r4, int r5) {
        this.zza = new LinkedHashMap(16, 0.75f, true);
        this.zzb = 0;
        this.zzc = r4;
        this.zzd = 5242880;
    }

    public zzasa(File r4, int r5) {
        this.zza = new LinkedHashMap(16, 0.75f, true);
        this.zzb = 0;
        this.zzc = new zzarw(this, r4);
        this.zzd = 20971520;
    }

    static int zze(InputStream r2) throws IOException {
        int r0 = zzn(r2) | (zzn(r2) << 8);
        int r1 = zzn(r2) << 16;
        return (zzn(r2) << 24) | (r0 | r1);
    }

    static long zzf(InputStream r18) throws IOException {
        return (((((((zzn(r18) & 255) | ((zzn(r18) & 255) << 8)) | ((zzn(r18) & 255) << 16)) | ((zzn(r18) & 255) << 24)) | ((zzn(r18) & 255) << 32)) | ((zzn(r18) & 255) << 40)) | ((zzn(r18) & 255) << 48)) | ((((long) zzn(r18)) & 255) << 56);
    }

    static String zzh(zzary r2) throws IOException {
        return new String(zzm(r2, zzf(r2)), "UTF-8");
    }

    static void zzj(OutputStream r1, int r2) throws IOException {
        r1.write(r2 & 255);
        r1.write((r2 >> 8) & 255);
        r1.write((r2 >> 16) & 255);
        r1.write((r2 >> 24) & 255);
    }

    static void zzk(OutputStream r2, long r3) throws IOException {
        r2.write((byte) r3);
        r2.write((byte) (r3 >>> 8));
        r2.write((byte) (r3 >>> 16));
        r2.write((byte) (r3 >>> 24));
        r2.write((byte) (r3 >>> 32));
        r2.write((byte) (r3 >>> 40));
        r2.write((byte) (r3 >>> 48));
        r2.write((byte) (r3 >>> 56));
    }

    static void zzl(OutputStream r3, String r4) throws IOException {
        byte[] r5 = r4.getBytes("UTF-8");
        int r0 = r5.length;
        zzk(r3, r0);
        r3.write(r5, 0, r0);
    }

    @VisibleForTesting
    static byte[] zzm(zzary r6, long r7) throws IOException {
        long r0 = r6.zza();
        if (r7 < 0) goto L11;
        if (r7 > r0) goto L11;
        int r2 = (int) r7;
        if (r2 != r7) goto L11;
        byte[] r8 = new byte[r2];
        new DataInputStream(r6).readFully(r8);
        return r8;
    L11:
        throw new IOException("streamToBytes length=" + r7 + ", maxLength=" + r0);
    }

    private static int zzn(InputStream r1) throws IOException {
        int r2 = r1.read();
        if (r2 == (-1)) goto L6;
        return r2;
    L6:
        throw new EOFException();
    }

    private final void zzo(String r8, zzarx r9) {
        if (this.zza.containsKey(r8) == true) goto L5;
        this.zzb += r9.zza;
    L6:
        this.zza.put(r8, r9);
        return;
    L5:
        this.zzb += r9.zza - ((zzarx) this.zza.get(r8)).zza;
        goto L6
    }

    private final void zzp(String r5) {
        zzarx r6 = (zzarx) this.zza.remove(r5);
        if (r6 == null) goto L6;
        this.zzb -= r6.zza;
        return;
    }

    private static final String zzq(String r2) {
        int r0 = r2.length() / 2;
        String r1 = String.valueOf(r2.substring(0, r0).hashCode());
        String r3 = String.valueOf(r2.substring(r0).hashCode());
        return String.valueOf(r1).concat(String.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzaqo
    public final synchronized zzaqn zza(String r13) {
        monitor-enter(this);
        zzarx r0 = (zzarx) this.zza.get(r13);     // Catch: Throwable -> L32
        if (r0 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        File r2 = zzg(r13);     // Catch: Throwable -> L32
        zzary r6 = new zzary(new BufferedInputStream(new FileInputStream(r2)), r2.length());     // Catch: IOException -> L28 Throwable -> L32
        zzarx r7 = zzarx.zza(r6);     // Catch: Throwable -> L25
        if (TextUtils.equals(r13, r7.zzb) == true) goto L17;
        zzarq.zza("%s: key=%s, found=%s", new Object[]{r2.getAbsolutePath(), r13, r7.zzb});     // Catch: Throwable -> L25
        zzp(r13);     // Catch: Throwable -> L25
        r6.close();     // Catch: IOException -> L28 Throwable -> L32
        monitor-exit(this);
        return null;
    L17:
        byte[] r8 = zzm(r6, r6.zza());     // Catch: Throwable -> L25
        zzaqn r9 = new zzaqn();     // Catch: Throwable -> L25
        r9.zza = r8;     // Catch: Throwable -> L25
        r9.zzb = r0.zzc;     // Catch: Throwable -> L25
        r9.zzc = r0.zzd;     // Catch: Throwable -> L25
        r9.zzd = r0.zze;     // Catch: Throwable -> L25
        r9.zze = r0.zzf;     // Catch: Throwable -> L25
        r9.zzf = r0.zzg;     // Catch: Throwable -> L25
        List r10 = r0.zzh;     // Catch: Throwable -> L25
        TreeMap r11 = new TreeMap(String.CASE_INSENSITIVE_ORDER);     // Catch: Throwable -> L25
        Iterator r12 = r10.iterator();     // Catch: Throwable -> L25
    L19:
        if (r12.hasNext() == false) goto L21;
        zzaqw r14 = (zzaqw) r12.next();     // Catch: Throwable -> L25
        r11.put(r14.zza(), r14.zzb());     // Catch: Throwable -> L25
        goto L19
    L21:
        r9.zzg = r11;     // Catch: Throwable -> L25
        r9.zzh = Collections.unmodifiableList(r0.zzh);     // Catch: Throwable -> L25
        r6.close();     // Catch: IOException -> L28 Throwable -> L32
        monitor-exit(this);
        return r9;
    L25:
        th = move-exception;
        r6.close();     // Catch: IOException -> L28 Throwable -> L32
        throw th;     // Catch: IOException -> L28 Throwable -> L32
    L28:
        e = move-exception;
        zzarq.zza("%s: %s", new Object[]{r2.getAbsolutePath(), e.toString()});     // Catch: Throwable -> L32
        zzi(r13);     // Catch: Throwable -> L32
        return null;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzaqo
    public final synchronized void zzb() {
        monitor-enter(this);
        File r0 = this.zzc.zza();     // Catch: Throwable -> L25
        int r2 = 0;
        if (r0.exists() == false) goto L6;
        File[] r1 = r0.listFiles();     // Catch: Throwable -> L25
        if (r1 != null) goto L13;
    L23:
        monitor-exit(this);
        return;
    L13:
        if (r2 >= r1.length) goto L23;
        File r3 = r1[r2];     // Catch: Throwable -> L25
        long r4 = r3.length();     // Catch: IOException -> L21 Throwable -> L25
        zzary r5 = new zzary(new BufferedInputStream(new FileInputStream(r3)), r4);     // Catch: IOException -> L21 Throwable -> L25
        zzarx r6 = zzarx.zza(r5);     // Catch: Throwable -> L18
        r6.zza = r4;     // Catch: Throwable -> L18
        zzo(r6.zzb, r6);     // Catch: Throwable -> L18
        r5.close();     // Catch: IOException -> L21 Throwable -> L25
    L22:
        r2 = r2 + 1;
    L18:
        th = move-exception;
        r5.close();     // Catch: IOException -> L21 Throwable -> L25
        throw th;     // Catch: IOException -> L21 Throwable -> L25
    L21:
        r3.delete();     // Catch: Throwable -> L25
        goto L22
    L6:
        if (r0.mkdirs() == true) goto L23;
        zzarq.zzb("Unable to create cache dir %s", new Object[]{r0.getAbsolutePath()});     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzaqo
    public final synchronized void zzc(String r3, boolean r4) {
        monitor-enter(this);
        zzaqn r5 = zza(r3);     // Catch: Throwable -> L10
        if (r5 == null) goto L8;
        r5.zzf = 0;     // Catch: Throwable -> L10
        r5.zze = 0;     // Catch: Throwable -> L10
        zzd(r3, r5);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzaqo
    public final synchronized void zzd(String r16, zzaqn r17) {
        monitor-enter(this);
        long r3 = this.zzb;     // Catch: Throwable -> L59
        int r5 = r17.zza.length;     // Catch: Throwable -> L59
        long r4 = r3 + ((long) r5);     // Catch: Throwable -> L59
        int r6 = this.zzd;     // Catch: Throwable -> L59
        if (r4 > r6) goto L7;
    L8:
        File r7 = zzg(r16);     // Catch: Throwable -> L59
        BufferedOutputStream r8 = new BufferedOutputStream(new FileOutputStream(r7));     // Catch: IOException -> L49 Throwable -> L59
        zzarx r9 = new zzarx(r16, r17);     // Catch: IOException -> L49 Throwable -> L59
        zzj(r8, 538247942);     // Catch: IOException -> L46 Throwable -> L59
        zzl(r8, r9.zzb);     // Catch: IOException -> L46 Throwable -> L59
        String r10 = r9.zzc;     // Catch: IOException -> L46 Throwable -> L59
        if (r10 != null) goto L15;
        r10 = "";
    L15:
        zzl(r8, r10);     // Catch: IOException -> L46 Throwable -> L59
        zzk(r8, r9.zzd);     // Catch: IOException -> L46 Throwable -> L59
        zzk(r8, r9.zze);     // Catch: IOException -> L46 Throwable -> L59
        zzk(r8, r9.zzf);     // Catch: IOException -> L46 Throwable -> L59
        zzk(r8, r9.zzg);     // Catch: IOException -> L46 Throwable -> L59
        List r11 = r9.zzh;     // Catch: IOException -> L46 Throwable -> L59
        if (r11 == null) goto L21;
        zzj(r8, r11.size());     // Catch: IOException -> L46 Throwable -> L59
        Iterator r12 = r11.iterator();     // Catch: IOException -> L46 Throwable -> L59
    L19:
        if (r12.hasNext() == false) goto L22;
        zzaqw r13 = (zzaqw) r12.next();     // Catch: IOException -> L46 Throwable -> L59
        zzl(r8, r13.zza());     // Catch: IOException -> L46 Throwable -> L59
        zzl(r8, r13.zzb());     // Catch: IOException -> L46 Throwable -> L59
    L22:
        r8.flush();     // Catch: IOException -> L46 Throwable -> L59
        r8.write(r17.zza);     // Catch: IOException -> L49 Throwable -> L59
        r8.close();     // Catch: IOException -> L49 Throwable -> L59
        r9.zza = r7.length();     // Catch: IOException -> L49 Throwable -> L59
        zzo(r16, r9);     // Catch: IOException -> L49 Throwable -> L59
        if (this.zzb >= this.zzd) goto L27;
    L57:
        monitor-exit(this);
        return;
    L27:
        if (zzarq.zzb == false) goto L29;
        zzarq.zzd("Pruning old cache entries.", new Object[0]);     // Catch: IOException -> L49 Throwable -> L59
    L29:
        long r14 = this.zzb;     // Catch: IOException -> L49 Throwable -> L59
        long r15 = SystemClock.elapsedRealtime();     // Catch: IOException -> L49 Throwable -> L59
        Iterator r0 = this.zza.entrySet().iterator();     // Catch: IOException -> L49 Throwable -> L59
        int r2 = 0;
    L31:
        if (r0.hasNext() == false) goto L40;
        zzarx r18 = (zzarx) ((Map.Entry) r0.next()).getValue();     // Catch: IOException -> L49 Throwable -> L59
        if (zzg(r18.zzb).delete() == false) goto L35;
        this.zzb -= r18.zza;     // Catch: IOException -> L49 Throwable -> L59
    L36:
        r0.remove();     // Catch: IOException -> L49 Throwable -> L59
        r2 = r2 + 1;     // Catch: IOException -> L49 Throwable -> L59
        if (this.zzb < (this.zzd * 0.9f)) goto L42;
        r15 = r15;
    L42:
        if (zzarq.zzb == false) goto L57;
        zzarq.zzd("pruned %d files, %d bytes, %d ms", new Object[]{Integer.valueOf(r2), Long.valueOf(this.zzb - r14), Long.valueOf(SystemClock.elapsedRealtime() - r15)});     // Catch: IOException -> L49 Throwable -> L59
        monitor-exit(this);
        return;
    L35:
        String r19 = r18.zzb;     // Catch: IOException -> L49 Throwable -> L59
        zzarq.zza("Could not delete cache entry for key=%s, filename=%s", new Object[]{r19, zzq(r19)});     // Catch: IOException -> L49 Throwable -> L59
        goto L36
    L40:
        r15 = r15;
        goto L42
    L21:
        zzj(r8, 0);     // Catch: IOException -> L46 Throwable -> L59
    L46:
        e = move-exception;
        zzarq.zza("%s", new Object[]{e.toString()});     // Catch: IOException -> L49 Throwable -> L59
        r8.close();     // Catch: IOException -> L49 Throwable -> L59
        zzarq.zza("Failed to write header for %s", new Object[]{r7.getAbsolutePath()});     // Catch: IOException -> L49 Throwable -> L59
        throw new IOException();     // Catch: IOException -> L49 Throwable -> L59
    L50:
        if (r7.delete() == true) goto L53;
        zzarq.zza("Could not clean up file %s", new Object[]{r7.getAbsolutePath()});     // Catch: Throwable -> L59
    L53:
        if (this.zzc.zza().exists() == true) goto L57;
        zzarq.zza("Re-initializing cache after external clearing.", new Object[0]);     // Catch: Throwable -> L59
        this.zza.clear();     // Catch: Throwable -> L59
        this.zzb = 0;     // Catch: Throwable -> L59
        zzb();     // Catch: Throwable -> L59
        return;
    L7:
        if (r5 > (r6 * 0.9f)) goto L57;
    L59:
        th = move-exception;
        throw th;
    }

    public final File zzg(String r3) {
        return new File(this.zzc.zza(), zzq(r3));
    }

    public final synchronized void zzi(String r3) {
        monitor-enter(this);
        boolean r0 = zzg(r3).delete();     // Catch: Throwable -> L10
        zzp(r3);     // Catch: Throwable -> L10
        if (r0 == true) goto L8;
        zzarq.zza("Could not delete cache entry for key=%s, filename=%s", new Object[]{r3, zzq(r3)});     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
