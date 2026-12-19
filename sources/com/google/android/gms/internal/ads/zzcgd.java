package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcgd extends zzgv {
    private final Context zza;
    private final zzhb zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzbcy zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private com.google.common.util.concurrent.m zzo;
    private final AtomicLong zzp;
    private final zzcgo zzq;

    public zzcgd(Context r2, zzhb r3, String r4, int r5, zzie r6, zzcgo r7) {
        super(false);
        this.zza = r2;
        this.zzb = r3;
        this.zzq = r7;
        this.zzc = r4;
        this.zzd = r5;
        this.zzp = new AtomicLong(-1);
        this.zzo = null;
        zzbeg r8 = zzbep.zzbR;
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue();
        zzf(r6);
    }

    private final boolean zzr() {
        if (this.zze == true) goto L5;
        return false;
    L5:
        zzbeg r0 = zzbep.zzer;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
    L11:
        zzbeg r1 = zzbep.zzes;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L14;
    L16:
        return false;
    L14:
        if (this.zzm == true) goto L16;
        return true;
    L8:
        if (this.zzl == true) goto L11;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r2, int r3, int r4) throws IOException {
        if (this.zzg == false) goto L15;
        InputStream r0 = this.zzf;
        if (r0 == null) goto L7;
        int r5 = r0.read(r2, r3, r4);
    L9:
        if (this.zze == true) goto L11;
    L12:
        zzg(r5);
    L13:
        return r5;
    L11:
        if (this.zzf == null) goto L13;
    L7:
        r5 = this.zzb.zza(r2, r3, r4);
        goto L9
    L15:
        throw new IOException("Attempt to read closed GcacheDataSource.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcgq] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r14) throws IOException {
        String r0 = "ms";
        if (this.zzg == true) goto L62;
        ?? r2 = 1;
        this.zzg = true;
        this.zzh = r14.zza;
        if (this.zze == true) goto L7;
        zzj(r14);
    L7:
        this.zzi = zzbcy.zza(r14.zza);
        ?? r4 = -1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeo)).booleanValue() == false) goto L44;
        if (this.zzi == null) goto L56;
        this.zzi.zzh = r14.zze;
        this.zzi.zzi = zzfyv.zzc(this.zzc);
        this.zzi.zzj = this.zzd;
        if (this.zzi.zzg == false) goto L14;
        zzbeg r3 = zzbep.zzeq;
    L15:
        long r7 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).longValue();
        long r9 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        com.google.android.gms.ads.internal.zzu.zzd();
        Future r5 = zzbdj.zza(this.zza, this.zzi);
        zzbdk r8 = (zzbdk) r5.get(r7, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L29 InterruptedException -> L31 Throwable -> L34
        this.zzj = r8.zzd();     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
        this.zzl = r8.zzf();     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
        this.zzm = r8.zze();     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
        this.zzn = r8.zza();     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
        if (zzr() == true) goto L24;
        this.zzf = r8.zzc();     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
        if (this.zze == false) goto L22;
        zzj(r14);     // Catch: Throwable -> L25 InterruptedException -> L27 Throwable -> L28
    L22:
        long r6 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r9;
        this.zzq.zza.zzab(true, r6);
        this.zzk = true;
        com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + r6 + "ms");
        return -1;
    L24:
        long r10 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r9;
        this.zzq.zza.zzab(true, r10);
        this.zzk = true;
        r0 = "Cache connection took " + r10 + "ms";
    L38:
        com.google.android.gms.ads.internal.util.zze.zza(r0);
    L27:
        boolean r11 = true;
    L32:
        r5.cancel(true);     // Catch: Throwable -> L39
        Thread.currentThread().interrupt();     // Catch: Throwable -> L39
        long r12 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r9;
        this.zzq.zza.zzab(r11, r12);
        this.zzk = r11;
        r4 = new StringBuilder();
    L37:
        r4.append("Cache connection took ");
        r4.append(r12);
        r4.append("ms");
        r0 = r4.toString();
    L28:
        boolean r13 = true;
    L35:
        r5.cancel(true);     // Catch: Throwable -> L39
        r12 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r9;
        this.zzq.zza.zzab(r13, r12);
        this.zzk = r13;
        r4 = new StringBuilder();
    L25:
        th = th;
    L41:
        long r15 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r9;
        this.zzq.zza.zzab(r2, r15);
        this.zzk = r2;
        com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + r15 + r0);
        throw th;
    L39:
        th = th;
        r2 = r4;
    L31:
        r11 = false;
    L34:
        r13 = false;
    L29:
        th = th;
        r2 = 0;
        goto L41
    L14:
        r3 = zzbep.zzep;
    L56:
        this.zzk = false;
        if (this.zzi == null) goto L60;
        zzhf r16 = r14.zza();
        r16.zzd(Uri.parse(this.zzi.zza));
        r14 = r16.zze();
    L60:
        return this.zzb.zzb(r14);
    L44:
        if (this.zzi == null) goto L46;
        this.zzi.zzh = r14.zze;
        this.zzi.zzi = zzfyv.zzc(this.zzc);
        this.zzi.zzj = this.zzd;
        zzbcv r1 = com.google.android.gms.ads.internal.zzu.zzc().zzb(this.zzi);
    L47:
        if (r1 == null) goto L56;
        if (r1.zze() == false) goto L56;
        this.zzj = r1.zzd();
        this.zzl = r1.zzg();
        this.zzm = r1.zzf();
        this.zzn = r1.zza();
        this.zzk = true;
        if (zzr() == true) goto L56;
        this.zzf = r1.zzc();
        if (this.zze == false) goto L55;
        zzj(r14);
    L55:
        return -1;
    L46:
        r1 = null;
        goto L47
    L62:
        throw new IOException("Attempt to open an already open GcacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws IOException {
        if (this.zzg == false) goto L17;
        boolean r0 = false;
        this.zzg = false;
        this.zzh = null;
        if (this.zze == true) goto L7;
    L8:
        r0 = true;
    L9:
        InputStream r2 = this.zzf;
        if (r2 == null) goto L12;
        IOUtils.closeQuietly(r2);
        this.zzf = null;
    L13:
        if (r0 == false) goto L18;
        zzh();
        return;
    L18:
        return;
    L12:
        this.zzb.zzd();
        goto L13
    L7:
        if (this.zzf == null) goto L9;
    L17:
        throw new IOException("Attempt to close an already closed GcacheDataSource.");
    }

    public final long zzk() {
        return this.zzn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long zzl() {
        if (this.zzi != null) goto L6;
    L18:
        return -1;
    L6:
        if (this.zzp.get() != (-1)) goto L8;
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L11:
        if (this.zzo != null) goto L13;
        this.zzo = zzcci.zza.zzb(new zzcgc(this));     // Catch: Throwable -> L19
    L13:
        monitor-exit(this);     // Catch: Throwable -> L19
        if (this.zzo.isDone() == false) goto L18;
        this.zzp.compareAndSet(-1, ((Long) this.zzo.get()).longValue());     // Catch: Throwable -> L22
    L8:
        return this.zzp.get();
    }

    final /* synthetic */ Long zzm() throws Exception {
        return Long.valueOf(com.google.android.gms.ads.internal.zzu.zzc().zza(this.zzi));
    }

    public final boolean zzn() {
        return this.zzj;
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return this.zzl;
    }

    public final boolean zzq() {
        return this.zzk;
    }
}
