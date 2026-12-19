package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfs extends zzcfp {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = null;
    private static final DecimalFormat zzf = null;
    private File zzg;
    private boolean zzh;

    static {
        zze = Collections.synchronizedSet(new HashSet());
        zzf = new DecimalFormat("#,###");
    }

    public zzcfs(zzcee r4) {
        super(r4);
        File r5 = this.zza.getCacheDir();
        if (r5 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Context.getCacheDir() returned null");
        return;
    L6:
        File r0 = new File(zzftv.zza(zzftu.zza(), r5, "admobVideoStreams"));
        this.zzg = r0;
        if (r0.isDirectory() == true) goto L14;
        if (this.zzg.mkdirs() == true) goto L14;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not create preload cache directory at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
        this.zzg = null;
        return;
    L14:
        if (this.zzg.setReadable(true, false) == true) goto L16;
    L19:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not set cache file permissions at ".concat(String.valueOf(this.zzg.getAbsolutePath())));
        this.zzg = null;
        return;
    L16:
        if (this.zzg.setExecutable(true, false) == false) goto L19;
    }

    private final File zza(File r5) {
        return new File(zzftv.zza(zzftu.zza(), this.zzg, String.valueOf(r5.getName()).concat(".done")));
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzf() {
        this.zzh = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzt(final String r30) {
        FileOutputStream r11 = null;
        if (this.zzg == null) goto L182;
    L4:
        File r0 = this.zzg;
        if (r0 != null) goto L7;
        int r3 = 0;
    L14:
        if (r3 <= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzu)).intValue()) goto L34;
        File r1 = this.zzg;
        if (r1 == null) goto L32;
        File[] r2 = r1.listFiles();
        int r4 = r2.length;
        long r5 = Long.MAX_VALUE;
        File r6 = null;
        int r7 = 0;
    L19:
        if (r7 >= r4) goto L26;
        File r8 = r2[r7];
        if (r8.getName().endsWith(".done") == true) goto L25;
        long r12 = r8.lastModified();
        if (r12 >= r5) goto L25;
        r6 = r8;
        r5 = r12;
    L25:
        r7 = r7 + 1;
        goto L19
    L26:
        if (r6 == null) goto L30;
        boolean r9 = r6.delete();
        File r10 = zza(r6);
        if (r10.isFile() == false) goto L31;
        r9 = r9 & r10.delete();
    L31:
        if (r9 == true) goto L4;
    L30:
        r9 = false;
    L32:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to expire stream cache");
        zzg(r30, null, "expireFailed", null);
        return false;
    L34:
        File r13 = new File(zzftv.zza(zzftu.zza(), this.zzg, com.google.android.gms.ads.internal.util.client.zzf.zzf(r30)));
        File r14 = zza(r13);
        if (r13.isFile() == true) goto L37;
    L41:
        String r15 = String.valueOf(this.zzg.getAbsolutePath());
        String r16 = String.valueOf(r30);
        Set r17 = zze;
        String r18 = r15.concat(r16);
        monitor-enter(r17);
    L179:
        th = move-exception;
        throw th;
    L44:
        if (r17.contains(r18) == false) goto L48;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Stream cache already in progress at " + r30);     // Catch: Throwable -> L179
        zzg(r30, r13.getAbsolutePath(), "inProgress", null);     // Catch: Throwable -> L179
        monitor-exit(r17);     // Catch: Throwable -> L179
        return false;
    L48:
        r17.add(r18);     // Catch: Throwable -> L179
        monitor-exit(r17);     // Catch: Throwable -> L179
        String r19 = "error";
        HttpURLConnection r20 = zzfue.zza().zzn(new zzcfr(r30), 265, -1);     // Catch: RuntimeException -> L157 Throwable -> L159
        if ((r20 instanceof HttpURLConnection) == false) goto L69;
        int r21 = r20.getResponseCode();     // Catch: RuntimeException -> L157 Throwable -> L159
        if (r21 < 400) goto L69;
        r19 = "badUrl";
        String r22 = "HTTP request failed. Code: " + Integer.toString(r21);     // Catch: RuntimeException -> L64 Throwable -> L66
    L60:
        e = e;
        String r23 = r22;
    L68:
        String r24 = r18;
        String r25 = r23;
    L162:
        if ((e instanceof RuntimeException) == false) goto L184;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoStreamFullFileCache.preload");
    L184:
        r11.close();     // Catch: Throwable -> L166
    L168:
        if (this.zzh == false) goto L170;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Preload aborted for URL \"" + r30 + "\"");
    L172:
        if (r13.exists() == true) goto L174;
    L176:
        zzg(r30, r13.getAbsolutePath(), r19, r25);
        zze.remove(r24);
        return false;
    L174:
        if (r13.delete() == true) goto L176;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not delete partial cache file at ".concat(String.valueOf(r13.getAbsolutePath())));
        goto L176
    L170:
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Preload failed for URL \"" + r30 + "\"", e);
        goto L172
    L59:
        throw new IOException("HTTP status code " + r21 + " at " + r30);     // Catch: Throwable -> L60 IOException -> L62
    L66:
        e = e;
        r23 = null;
    L69:
        int r26 = r20.getContentLength();     // Catch: RuntimeException -> L157 Throwable -> L159
        if (r26 >= 0) goto L73;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Stream cache aborted, missing content-length header at " + r30);     // Catch: RuntimeException -> L157 Throwable -> L159
        zzg(r30, r13.getAbsolutePath(), "contentLengthMissing", null);     // Catch: RuntimeException -> L157 Throwable -> L159
        r17.remove(r18);     // Catch: RuntimeException -> L157 Throwable -> L159
        return false;
    L73:
        String r27 = zzf.format(r26);     // Catch: RuntimeException -> L157 Throwable -> L159
        int r28 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzv)).intValue();     // Catch: RuntimeException -> L157 Throwable -> L159
        if (r26 <= r28) goto L77;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Content length " + r27 + " exceeds limit at " + r30);     // Catch: RuntimeException -> L157 Throwable -> L159
        StringBuilder r29 = new StringBuilder();     // Catch: RuntimeException -> L157 Throwable -> L159
        r29.append("File too big for full file cache. Size: ");     // Catch: RuntimeException -> L157 Throwable -> L159
        r29.append(r27);     // Catch: RuntimeException -> L157 Throwable -> L159
        zzg(r30, r13.getAbsolutePath(), "sizeExceeded", r29.toString());     // Catch: RuntimeException -> L157 Throwable -> L159
        r17.remove(r18);     // Catch: RuntimeException -> L157 Throwable -> L159
        return false;
    L77:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Caching " + r27 + " bytes from " + r30);     // Catch: RuntimeException -> L157 Throwable -> L159
        ReadableByteChannel r31 = Channels.newChannel(r20.getInputStream());     // Catch: RuntimeException -> L157 Throwable -> L159
        FileOutputStream r32 = new FileOutputStream(r13);     // Catch: RuntimeException -> L157 Throwable -> L159
        FileChannel r33 = r32.getChannel();     // Catch: Throwable -> L151 IOException -> L153
        ByteBuffer r34 = ByteBuffer.allocate(1048576);     // Catch: Throwable -> L151 IOException -> L153
        Clock r110 = com.google.android.gms.ads.internal.zzu.zzB();     // Catch: Throwable -> L151 IOException -> L153
        long r111 = r110.currentTimeMillis();     // Catch: Throwable -> L151 IOException -> L153
        com.google.android.gms.ads.internal.util.zzcb r35 = new com.google.android.gms.ads.internal.util.zzcb(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzy)).longValue());     // Catch: Throwable -> L151 IOException -> L153
        zzbeg r112 = zzbep.zzx;     // Catch: Throwable -> L151 IOException -> L153
        zzben r113 = com.google.android.gms.ads.internal.client.zzba.zzc();     // Catch: Throwable -> L151 IOException -> L153
        long r114 = ((Long) r113.zza(r112)).longValue();     // Catch: Throwable -> L151 IOException -> L153
        int r115 = 0;
    L79:
        int r116 = r31.read(r34);     // Catch: Throwable -> L151 IOException -> L153
        if (r116 < 0) goto L129;
        r115 = r115 + r116;
        if (r115 > r28) goto L118;
        r34.flip();     // Catch: RuntimeException -> L111 Throwable -> L113
    L85:
        if (r33.write(r34) > 0) goto L85;
        r34.clear();     // Catch: RuntimeException -> L111 Throwable -> L113
        if ((r110.currentTimeMillis() - r111) > (1000 * r114)) goto L108;
        ByteBuffer r117 = r34;
        if (this.zzh == true) goto L105;
        if (r35.zzb() == false) goto L101;
        String r210 = r13.getAbsolutePath();     // Catch: RuntimeException -> L111 Throwable -> L113
        String r211 = r19;
        String r212 = r18;
        r32 = r32;
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfj(this, r30, r210, r115, r26, false));     // Catch: RuntimeException -> L147 IOException -> L149
    L102:
        r34 = r117;
        r31 = r31;
        r19 = r211;
        r35 = r35;
        r18 = r212;
        r33 = r33;
        r32 = r32;
        r28 = r28;
        r26 = r26;
    L149:
        e = e;
    L150:
        r24 = r212;
    L155:
        r19 = r211;
    L156:
        r11 = r32;
        r25 = 0;
    L147:
        e = e;
        goto L150
    L99:
        e = e;
    L115:
        r24 = r18;
    L97:
        e = e;
        goto L115
    L101:
        r32 = r32;
        r212 = r18;
        r211 = r19;
        goto L102
    L105:
        throw new IOException("abort requested");     // Catch: RuntimeException -> L125 Throwable -> L127
    L108:
        String r36 = "Timeout exceeded. Limit: " + Long.toString(r114) + " sec";     // Catch: RuntimeException -> L125 Throwable -> L127
        throw new IOException("stream cache time limit exceeded");     // Catch: Throwable -> L121 IOException -> L123
    L113:
        e = e;
        r211 = r19;
        goto L115
    L118:
        String r37 = "File too big for full file cache. Size: " + Integer.toString(r115);     // Catch: RuntimeException -> L125 Throwable -> L127
        throw new IOException("stream cache file size limit exceeded");     // Catch: Throwable -> L121 IOException -> L123
    L127:
        e = e;
        r24 = r212;
    L121:
        e = e;
        r25 = r113;
        r24 = r212;
        r11 = r32;
        goto L162
    L129:
        r32 = r32;
        r212 = r18;
        r211 = r19;
        r32.close();     // Catch: RuntimeException -> L147 IOException -> L149
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3) == false) goto L133;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Preloaded " + zzf.format(r115) + " bytes from " + r30);     // Catch: RuntimeException -> L147 IOException -> L149
    L133:
        r13.setReadable(true, false);     // Catch: RuntimeException -> L147 IOException -> L149
        if (r14.isFile() == false) goto L186;
        r14.setLastModified(System.currentTimeMillis());     // Catch: RuntimeException -> L147 IOException -> L149
    L138:
        zzh(r30, r13.getAbsolutePath(), r115);     // Catch: RuntimeException -> L147 IOException -> L149
        r24 = r212;
        zze.remove(r24);     // Catch: RuntimeException -> L143 IOException -> L145
        return true;
    L145:
        e = e;
    L143:
        e = e;
        goto L155
    L186:
        r14.createNewFile();     // Catch: IOException -> L183 RuntimeException -> L147
    L151:
        e = e;
        r32 = r32;
        r24 = r18;
        r211 = r19;
    L159:
        e = e;
        r24 = r18;
        r19 = "error";
        r25 = 0;
        r11 = null;
        goto L162
    L37:
        if (r14.isFile() == false) goto L41;
        int r38 = (int) r13.length();
        com.google.android.gms.ads.internal.util.client.zzm.zze("Stream cache hit at ".concat(String.valueOf(r30)));
        zzh(r30, r13.getAbsolutePath(), r38);
        return true;
    L7:
        File[] r39 = r0.listFiles();
        int r40 = r39.length;
        int r41 = 0;
        r3 = 0;
    L8:
        if (r41 >= r40) goto L14;
        if (r39[r41].getName().endsWith(".done") == true) goto L12;
        r3 = r3 + 1;
    L12:
        r41 = r41 + 1;
        goto L8
    L182:
        zzg(r30, null, "noCacheDir", null);
        return false;
    }
}
