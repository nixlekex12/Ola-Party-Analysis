package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzha extends zzen {
    private final zzli zza;
    private Boolean zzb;
    private String zzc;

    public zzha(zzli r1, String r2) {
        Preconditions.checkNotNull(r1);
        this.zza = r1;
        this.zzc = null;
    }

    private final void zzA(zzav r2, zzp r3) {
        this.zza.zzA();
        this.zza.zzD(r2, r3);
    }

    static /* bridge */ /* synthetic */ zzli zzc(zzha r0) {
        return r0.zza;
    }

    @BinderThread
    private final void zzy(zzp r2, boolean r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotEmpty(r2.zza);
        zzz(r2.zza, false);
        this.zza.zzv().zzX(r2.zzb, r2.zzq);
    }

    @BinderThread
    private final void zzz(String r4, boolean r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L92
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L4e
            java.lang.Boolean r5 = r3.zzb     // Catch: java.lang.SecurityException -> L7d
            if (r5 != 0) goto L46
            java.lang.String r5 = "com.google.android.gms"
            java.lang.String r2 = r3.zzc     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = r5.equals(r2)     // Catch: java.lang.SecurityException -> L7d
            if (r5 != 0) goto L3f
            com.google.android.gms.measurement.internal.zzli r5 = r3.zza     // Catch: java.lang.SecurityException -> L7d
            android.content.Context r5 = r5.zzav()     // Catch: java.lang.SecurityException -> L7d
            int r2 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = com.google.android.gms.common.util.UidVerifier.isGooglePlayServicesUid(r5, r2)     // Catch: java.lang.SecurityException -> L7d
            if (r5 != 0) goto L3f
            com.google.android.gms.measurement.internal.zzli r5 = r3.zza     // Catch: java.lang.SecurityException -> L7d
            android.content.Context r5 = r5.zzav()     // Catch: java.lang.SecurityException -> L7d
            com.google.android.gms.common.GoogleSignatureVerifier r5 = com.google.android.gms.common.GoogleSignatureVerifier.getInstance(r5)     // Catch: java.lang.SecurityException -> L7d
            int r2 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = r5.isUidGoogleSigned(r2)     // Catch: java.lang.SecurityException -> L7d
            if (r5 == 0) goto L3d
            goto L3f
        L3d:
            r5 = 0
            goto L40
        L3f:
            r5 = 1
        L40:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.SecurityException -> L7d
            r3.zzb = r5     // Catch: java.lang.SecurityException -> L7d
        L46:
            java.lang.Boolean r5 = r3.zzb     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = r5.booleanValue()     // Catch: java.lang.SecurityException -> L7d
            if (r5 != 0) goto L6c
        L4e:
            java.lang.String r5 = r3.zzc     // Catch: java.lang.SecurityException -> L7d
            if (r5 != 0) goto L64
            com.google.android.gms.measurement.internal.zzli r5 = r3.zza     // Catch: java.lang.SecurityException -> L7d
            android.content.Context r5 = r5.zzav()     // Catch: java.lang.SecurityException -> L7d
            int r2 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = com.google.android.gms.common.GooglePlayServicesUtilLight.uidHasPackageName(r5, r2, r4)     // Catch: java.lang.SecurityException -> L7d
            if (r5 == 0) goto L64
            r3.zzc = r4     // Catch: java.lang.SecurityException -> L7d
        L64:
            java.lang.String r5 = r3.zzc     // Catch: java.lang.SecurityException -> L7d
            boolean r5 = r4.equals(r5)     // Catch: java.lang.SecurityException -> L7d
            if (r5 == 0) goto L6d
        L6c:
            return
        L6d:
            java.lang.SecurityException r5 = new java.lang.SecurityException     // Catch: java.lang.SecurityException -> L7d
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.SecurityException -> L7d
            r1[r0] = r4     // Catch: java.lang.SecurityException -> L7d
            java.lang.String r0 = "Unknown calling package name '%s'."
            java.lang.String r0 = java.lang.String.format(r0, r1)     // Catch: java.lang.SecurityException -> L7d
            r5.<init>(r0)     // Catch: java.lang.SecurityException -> L7d
            throw r5     // Catch: java.lang.SecurityException -> L7d
        L7d:
            r5 = move-exception
            com.google.android.gms.measurement.internal.zzli r0 = r3.zza
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzaz()
            com.google.android.gms.measurement.internal.zzew r0 = r0.zzd()
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzey.zzn(r4)
            java.lang.String r1 = "Measurement Service called with invalid calling package. appId"
            r0.zzb(r1, r4)
            throw r5
        L92:
            com.google.android.gms.measurement.internal.zzli r4 = r3.zza
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzaz()
            com.google.android.gms.measurement.internal.zzew r4 = r4.zzd()
            java.lang.String r5 = "Measurement Service called without app package"
            r4.zza(r5)
            java.lang.SecurityException r4 = new java.lang.SecurityException
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzha.zzz(java.lang.String, boolean):void");
    }

    @VisibleForTesting
    final zzav zzb(zzav r9, zzp r10) {
        if ("_cmp".equals(r9.zza) == false) goto L15;
        zzat r11 = r9.zzb;
        if (r11 == null) goto L15;
        if (r11.zza() == 0) goto L15;
        String r12 = r9.zzb.zzg("_cis");
        if ("referrer broadcast".equals(r12) == false) goto L12;
    L13:
        this.zza.zzaz().zzi().zzb("Event has been filtered ", r9.toString());
        return new zzav("_cmpx", r9.zzb, r9.zzc, r9.zzd);
    L12:
        if ("referrer API".equals(r12) == true) goto L13;
    L15:
        return r9;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final String zzd(zzp r2) {
        zzy(r2, false);
        return this.zza.zzx(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final List zze(zzp r5, boolean r6) {
        zzy(r5, false);
        String r0 = r5.zza;
        Preconditions.checkNotNull(r0);
        List r1 = (List) this.zza.zzaA().zzh(new zzgx(this, r0)).get();     // Catch: Throwable -> L13 InterruptedException -> L15
        ArrayList r2 = new ArrayList(r1.size());     // Catch: Throwable -> L13 InterruptedException -> L15
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L13 InterruptedException -> L15
    L4:
        if (r3.hasNext() == false) goto L12;
        zzln r4 = (zzln) r3.next();     // Catch: Throwable -> L13 InterruptedException -> L15
        if (r6 == true) goto L10;
        if (zzlp.zzah(r4.zzc) == true) goto L4;
    L10:
        r2.add(new zzll(r4));     // Catch: Throwable -> L13 InterruptedException -> L15
        goto L4
    L12:
        return r2;
    L13:
        e = move-exception;
        this.zza.zzaz().zzd().zzc("Failed to get user properties. appId", zzey.zzn(r5.zza), e);
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final List zzf(String r3, String r4, zzp r5) {
        zzy(r5, false);
        String r6 = r5.zza;
        Preconditions.checkNotNull(r6);
        return (List) this.zza.zzaA().zzh(new zzgo(this, r6, r3, r4)).get();
    L7:
        e = move-exception;
        this.zza.zzaz().zzd().zzb("Failed to get conditional user properties", e);
        return Collections.emptyList();
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final List zzg(String r3, String r4, String r5) {
        zzz(r3, true);
        return (List) this.zza.zzaA().zzh(new zzgp(this, r3, r4, r5)).get();
    L5:
        e = move-exception;
        this.zza.zzaz().zzd().zzb("Failed to get conditional user properties as", e);
        return Collections.emptyList();
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final List zzh(String r4, String r5, boolean r6, zzp r7) {
        zzy(r7, false);
        String r0 = r7.zza;
        Preconditions.checkNotNull(r0);
        List r8 = (List) this.zza.zzaA().zzh(new zzgm(this, r0, r4, r5)).get();     // Catch: Throwable -> L13 InterruptedException -> L15
        ArrayList r9 = new ArrayList(r8.size());     // Catch: Throwable -> L13 InterruptedException -> L15
        Iterator r10 = r8.iterator();     // Catch: Throwable -> L13 InterruptedException -> L15
    L4:
        if (r10.hasNext() == false) goto L12;
        zzln r1 = (zzln) r10.next();     // Catch: Throwable -> L13 InterruptedException -> L15
        if (r6 == true) goto L10;
        if (zzlp.zzah(r1.zzc) == true) goto L4;
    L10:
        r9.add(new zzll(r1));     // Catch: Throwable -> L13 InterruptedException -> L15
        goto L4
    L12:
        return r9;
    L13:
        e = move-exception;
        this.zza.zzaz().zzd().zzc("Failed to query user properties. appId", zzey.zzn(r7.zza), e);
        return Collections.emptyList();
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final List zzi(String r3, String r4, String r5, boolean r6) {
        zzz(r3, true);
        List r7 = (List) this.zza.zzaA().zzh(new zzgn(this, r3, r4, r5)).get();     // Catch: Throwable -> L13 InterruptedException -> L15
        ArrayList r8 = new ArrayList(r7.size());     // Catch: Throwable -> L13 InterruptedException -> L15
        Iterator r9 = r7.iterator();     // Catch: Throwable -> L13 InterruptedException -> L15
    L4:
        if (r9.hasNext() == false) goto L12;
        zzln r0 = (zzln) r9.next();     // Catch: Throwable -> L13 InterruptedException -> L15
        if (r6 == true) goto L10;
        if (zzlp.zzah(r0.zzc) == true) goto L4;
    L10:
        r8.add(new zzll(r0));     // Catch: Throwable -> L13 InterruptedException -> L15
        goto L4
    L12:
        return r8;
    L13:
        e = move-exception;
        this.zza.zzaz().zzd().zzc("Failed to get user properties as. appId", zzey.zzn(r3), e);
        return Collections.emptyList();
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzj(zzp r2) {
        zzy(r2, false);
        zzx(new zzgy(this, r2));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzk(zzav r2, zzp r3) {
        Preconditions.checkNotNull(r2);
        zzy(r3, false);
        zzx(new zzgt(this, r2, r3));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzl(zzav r1, String r2, String r3) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotEmpty(r2);
        zzz(r2, true);
        zzx(new zzgu(this, r1, r2));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzm(zzp r3) {
        Preconditions.checkNotEmpty(r3.zza);
        zzz(r3.zza, false);
        zzx(new zzgq(this, r3));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzn(zzab r2, zzp r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r2.zzc);
        zzy(r3, false);
        zzab r0 = new zzab(r2);
        r0.zza = r3.zza;
        zzx(new zzgk(this, r0, r3));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzo(zzab r3) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r3.zzc);
        Preconditions.checkNotEmpty(r3.zza);
        zzz(r3.zza, true);
        zzx(new zzgl(this, new zzab(r3)));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzp(zzp r2) {
        Preconditions.checkNotEmpty(r2.zza);
        Preconditions.checkNotNull(r2.zzv);
        zzgs r0 = new zzgs(this, r2);
        Preconditions.checkNotNull(r0);
        if (this.zza.zzaA().zzs() == false) goto L6;
        r0.run();
        return;
    L6:
        this.zza.zzaA().zzq(r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzq(long r9, String r11, String r12, String r13) {
        zzx(new zzgz(this, r12, r13, r11, r9));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzr(final Bundle r2, zzp r3) {
        zzy(r3, false);
        final String r4 = r3.zza;
        Preconditions.checkNotNull(r4);
        zzx(new zzgj(this, r4, r2));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzs(zzp r2) {
        zzy(r2, false);
        zzx(new zzgr(this, r2));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final void zzt(zzll r2, zzp r3) {
        Preconditions.checkNotNull(r2);
        zzy(r3, false);
        zzx(new zzgw(this, r2, r3));
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    @BinderThread
    public final byte[] zzu(zzav r12, String r13) {
        Preconditions.checkNotEmpty(r13);
        Preconditions.checkNotNull(r12);
        zzz(r13, true);
        this.zza.zzaz().zzc().zzb("Log and bundle. event", this.zza.zzj().zzd(r12.zza));
        long r0 = this.zza.zzaw().nanoTime() / 1000000;
        byte[] r4 = (byte[]) this.zza.zzaA().zzi(new zzgv(this, r12, r13)).get();     // Catch: ExecutionException -> L8 Throwable -> L10
        if (r4 != null) goto L6;
        this.zza.zzaz().zzd().zzb("Log and bundle returned null. appId", zzey.zzn(r13));     // Catch: ExecutionException -> L8 Throwable -> L10
        r4 = new byte[0];     // Catch: ExecutionException -> L8 Throwable -> L10
    L6:
        long r5 = this.zza.zzaw().nanoTime();     // Catch: ExecutionException -> L8 Throwable -> L10
        this.zza.zzaz().zzc().zzd("Log and bundle processed. event, size, time_ms", this.zza.zzj().zzd(r12.zza), Integer.valueOf(r4.length), Long.valueOf((r5 / 1000000) - r0));     // Catch: ExecutionException -> L8 Throwable -> L10
        return r4;
    L10:
        e = move-exception;
        this.zza.zzaz().zzd().zzd("Failed to log and bundle. appId, event, error", zzey.zzn(r13), this.zza.zzj().zzd(r12.zza), e);
        return null;
    }

    final void zzv(zzav r7, zzp r8) {
        if (this.zza.zzo().zzo(r8.zza) == true) goto L6;
        zzA(r7, r8);
        return;
    L6:
        this.zza.zzaz().zzj().zzb("EES config found for", r8.zza);
        zzfz r0 = this.zza.zzo();
        String r1 = r8.zza;
        if (TextUtils.isEmpty(r1) == false) goto L9;
        com.google.android.gms.internal.measurement.zzc r2 = null;
    L10:
        if (r2 != null) goto L32;
        zzew r3 = this.zza.zzaz().zzj();
        String r4 = r8.zza;
        String r5 = "EES not loaded for";
    L29:
        r3.zzb(r5, r4);
        zzA(r7, r8);
        return;
    L32:
        Map r6 = this.zza.zzu().zzs(r7.zzb.zzc(), true);     // Catch: com.google.android.gms.internal.measurement.zzd -> L27
        String r9 = zzhf.zza(r7.zza);     // Catch: com.google.android.gms.internal.measurement.zzd -> L27
        if (r9 != null) goto L14;
        r9 = r7.zza;     // Catch: com.google.android.gms.internal.measurement.zzd -> L27
    L14:
        if (r2.zze(new com.google.android.gms.internal.measurement.zzaa(r9, r7.zzd, r6)) == true) goto L18;
    L28:
        r3 = this.zza.zzaz().zzj();
        r4 = r7.zza;
        r5 = "EES was not applied to event";
        goto L29
    L18:
        if (r2.zzg() == false) goto L20;
        this.zza.zzaz().zzj().zzb("EES edited event", r7.zza);
        r7 = this.zza.zzu().zzi(r2.zza().zzb());
    L20:
        zzA(r7, r8);
        if (r2.zzf() == false) goto L26;
        Iterator r10 = r2.zza().zzc().iterator();
    L24:
        if (r10.hasNext() == false) goto L35;
        com.google.android.gms.internal.measurement.zzaa r11 = (com.google.android.gms.internal.measurement.zzaa) r10.next();
        this.zza.zzaz().zzj().zzb("EES logging created event", r11.zzd());
        zzA(this.zza.zzu().zzi(r11), r8);
        goto L24
    L35:
        return;
    L26:
        return;
    L27:
        this.zza.zzaz().zzd().zzc("EES error. appId, eventName", r8.zzb, r7.zza);
        goto L28
    L9:
        r2 = (com.google.android.gms.internal.measurement.zzc) r0.zzd.get(r1);
        goto L10
    }

    final /* synthetic */ void zzw(String r13, Bundle r14) {
        zzal r0 = this.zza.zzi();
        r0.zzg();
        r0.zzW();
        zzaq r11 = new zzaq(r0.zzs, "", r13, "dep", 0, 0, r14);
        byte[] r15 = r0.zzf.zzu().zzj(r11).zzby();
        r0.zzs.zzaz().zzj().zzc("Saving default event parameters, appId, data size", r0.zzs.zzj().zzd(r13), Integer.valueOf(r15.length));
        ContentValues r1 = new ContentValues();
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, r13);
        r1.put("parameters", r15);
    L7:
        e = move-exception;
        r0.zzs.zzaz().zzd().zzc("Error storing default event parameters. appId", zzey.zzn(r13), e);
        return;
    L4:
        if (r0.zzh().insertWithOnConflict("default_event_params", null, r1, 5) != (-1)) goto L12;
        r0.zzs.zzaz().zzd().zzb("Failed to insert default event parameters (got -1). appId", zzey.zzn(r13));     // Catch: SQLiteException -> L7
        return;
    }

    @VisibleForTesting
    final void zzx(Runnable r2) {
        Preconditions.checkNotNull(r2);
        if (this.zza.zzaA().zzs() == false) goto L6;
        r2.run();
        return;
    L6:
        this.zza.zzaA().zzp(r2);
    }
}
