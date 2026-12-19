package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzak implements com.google.android.play.core.splitinstall.zzh {
    private final Context zza;
    private final com.google.android.play.core.splitcompat.zze zzb;
    private final zzam zzc;
    private final Executor zzd;
    private final com.google.android.play.core.splitcompat.zzs zze;

    public zzak(Context r1, Executor r2, zzam r3, com.google.android.play.core.splitcompat.zze r4, com.google.android.play.core.splitcompat.zzs r5) {
        this.zza = r1;
        this.zzb = r4;
        this.zzc = r3;
        this.zzd = r2;
        this.zze = r5;
    }

    static /* bridge */ /* synthetic */ zzam zza(zzak r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzb(zzak r0, List r1, com.google.android.play.core.splitinstall.zzf r2) {
        Integer r3 = r0.zze(r1);
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.intValue() != 0) goto L9;
        r2.zzc();
        return;
    L9:
        r2.zzb(r3.intValue());
    }

    static /* bridge */ /* synthetic */ void zzc(zzak r3, com.google.android.play.core.splitinstall.zzf r4) {
        if (SplitCompat.zzd(zzbr.zza(r3.zza)) == true) goto L7;
        Log.e("SplitCompat", "Emulating splits failed.");
        r4.zzb(-12);
        return;
    L7:
        Log.i("SplitCompat", "Splits installed.");
        r4.zza();
        return;
    L9:
        e = move-exception;
        Log.e("SplitCompat", "Error emulating splits.", e);
        r4.zzb(-12);
    }

    @Nullable
    @SplitInstallErrorCode
    private final Integer zze(List r15) {
        FileChannel r2 = new RandomAccessFile(this.zzb.zzd(), "rw").getChannel();     // Catch: Exception -> L93
        Integer r3 = null;
        FileLock r4 = r2.tryLock();     // Catch: Throwable -> L7 OverlappingFileLockException -> L9
    L10:
        if (r4 == null) goto L90;
        int r5 = 0;
        Log.i("SplitCompat", "Copying splits.");     // Catch: Throwable -> L7 Exception -> L79
        Iterator r16 = r15.iterator();     // Catch: Throwable -> L7 Exception -> L79
    L14:
        if (r16.hasNext() == false) goto L58;
        Intent r6 = (Intent) r16.next();     // Catch: Throwable -> L7 Exception -> L79
        String r7 = r6.getStringExtra("split_id");     // Catch: Throwable -> L7 Exception -> L79
        AssetFileDescriptor r8 = this.zza.getContentResolver().openAssetFileDescriptor(r6.getData(), "r");     // Catch: Throwable -> L7 Exception -> L79
        File r9 = this.zzb.zze(r7);     // Catch: Throwable -> L51
        if (r9.exists() == false) goto L22;
        if (r9.length() == r8.getLength()) goto L22;
    L24:
        if (this.zzb.zzg(r7).exists() == true) goto L48;
        BufferedInputStream r10 = new BufferedInputStream(r8.createInputStream());     // Catch: Throwable -> L51
        FileOutputStream r11 = new FileOutputStream(r9);     // Catch: Throwable -> L42
        byte[] r12 = new byte[4096];     // Catch: Throwable -> L36
    L29:
        int r13 = r10.read(r12);     // Catch: Throwable -> L36
        if (r13 <= 0) goto L33;
        r11.write(r12, 0, r13);     // Catch: Throwable -> L36
    L33:
        r11.close();     // Catch: Throwable -> L42
        r10.close();     // Catch: Throwable -> L51
    L36:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L39
    L41:
        throw th;     // Catch: Throwable -> L42
    L39:
        th = move-exception;
        zzai.zza(th, th);     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L45
    L47:
        throw th;     // Catch: Throwable -> L51
    L45:
        th = move-exception;
        zzai.zza(th, th);     // Catch: Throwable -> L51
    L48:
        if (r8 == null) goto L14;
        r8.close();     // Catch: Throwable -> L7 Exception -> L79
    L22:
        if (r9.exists() == true) goto L48;
    L51:
        th = move-exception;
        if (r8 != null) goto L96;
    L57:
        throw th;     // Catch: Throwable -> L7 Exception -> L79
    L96:
        r8.close();     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        zzai.zza(th, th);     // Catch: Throwable -> L7 Exception -> L79
        goto L57
    L58:
        Log.i("SplitCompat", "Splits copied.");     // Catch: Throwable -> L7 Exception -> L79
        File[] r17 = this.zzb.zzb().listFiles();     // Catch: Throwable -> L7 IOException -> L77
    L74:
        e = move-exception;
        Log.e("SplitCompat", "Error verifying splits.", e);     // Catch: Throwable -> L7
    L76:
        r5 = -11;
    L82:
        r3 = Integer.valueOf(r5);     // Catch: Throwable -> L7
        r4.release();     // Catch: Throwable -> L7
        goto L90
    L61:
        if (this.zzc.zzc(r17) == false) goto L73;
        if (this.zzc.zza(r17) == false) goto L73;
        File[] r18 = this.zzb.zzb().listFiles();     // Catch: Throwable -> L7 IOException -> L70
        Arrays.sort(r18);     // Catch: Throwable -> L7 IOException -> L70
        int r14 = r18.length;     // Catch: Throwable -> L7 IOException -> L70
    L65:
        r14 = r14 - 1;     // Catch: Throwable -> L7 IOException -> L70
        if (r14 < 0) goto L69;
        com.google.android.play.core.splitcompat.zze.zzm(r18[r14]);     // Catch: Throwable -> L7 IOException -> L70
        File r19 = r18[r14];     // Catch: Throwable -> L7 IOException -> L70
        r19.renameTo(this.zzb.zzf(r19));     // Catch: Throwable -> L7 IOException -> L70
        goto L65
    L69:
        Log.i("SplitCompat", "Splits verified.");     // Catch: Throwable -> L7
    L70:
        e = e;
        String r20 = "Cannot write verified split.";
    L72:
        Log.e("SplitCompat", r20, e);     // Catch: Throwable -> L7
        r5 = -13;
        goto L82
    L73:
        Log.e("SplitCompat", "Split verification failed.");     // Catch: Throwable -> L7
    L77:
        e = e;
        r20 = "Cannot access directory for unverified splits.";
    L79:
        e = e;
        r20 = "Error copying splits.";
    L90:
        if (r2 == null) goto L92;
        r2.close();     // Catch: Exception -> L93
    L92:
        return r3;
    L9:
        r4 = null;
    L7:
        th = move-exception;
        if (r2 != null) goto L116;
    L89:
        throw th;     // Catch: Exception -> L93
    L116:
        r2.close();     // Catch: Throwable -> L87
    L87:
        th = move-exception;
        zzai.zza(th, th);     // Catch: Exception -> L93
    L93:
        e = move-exception;
        Log.e("SplitCompat", "Error locking files.", e);
        return -13;
    }

    @Override // com.google.android.play.core.splitinstall.zzh
    public final void zzd(List r3, com.google.android.play.core.splitinstall.zzf r4) {
        if (SplitCompat.zze() == false) goto L7;
        this.zzd.execute(new zzaj(this, r3, r4));
        return;
    L7:
        throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
    }
}
