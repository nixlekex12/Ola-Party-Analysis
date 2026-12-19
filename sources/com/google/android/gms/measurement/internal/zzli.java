package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzne;
import com.google.android.gms.internal.measurement.zznz;
import com.google.android.gms.internal.measurement.zzpg;
import com.google.android.gms.internal.measurement.zzpm;
import com.google.android.gms.internal.measurement.zzpp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzli implements zzhd {
    private static volatile zzli zzb;
    private long zzA;
    private final Map zzB;
    private final Map zzC;
    private zziu zzD;
    private String zzE;
    private final zzlo zzF;

    @VisibleForTesting
    long zza;
    private final zzfz zzc;
    private final zzfe zzd;
    private zzal zze;
    private zzfg zzf;
    private zzku zzg;
    private zzz zzh;
    private final zzlk zzi;
    private zzis zzj;
    private zzkd zzk;
    private final zzkx zzl;
    private zzfq zzm;
    private final zzgi zzn;
    private boolean zzo;
    private boolean zzp;
    private List zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private FileLock zzw;
    private FileChannel zzx;
    private List zzy;
    private List zzz;

    zzli(zzlj r3, zzgi r4) {
        this.zzF = new zzld(this);
        Preconditions.checkNotNull(r3);
        this.zzn = zzgi.zzp(r3.zza, null, null);
        this.zzA = -1;
        this.zzl = new zzkx(this);
        zzlk r5 = new zzlk(this);
        r5.zzX();
        this.zzi = r5;
        zzfe r6 = new zzfe(this);
        r6.zzX();
        this.zzd = r6;
        zzfz r7 = new zzfz(this);
        r7.zzX();
        this.zzc = r7;
        this.zzB = new HashMap();
        this.zzC = new HashMap();
        zzaA().zzp(new zzky(this, r3));
    }

    @VisibleForTesting
    static final void zzZ(com.google.android.gms.internal.measurement.zzfr r4, int r5, String r6) {
        List r0 = r4.zzp();
        int r1 = 0;
    L4:
        if (r1 >= r0.size()) goto L9;
        if ("_err".equals(((com.google.android.gms.internal.measurement.zzfw) r0.get(r1)).zzg()) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return;
    L9:
        com.google.android.gms.internal.measurement.zzfv r2 = com.google.android.gms.internal.measurement.zzfw.zze();
        r2.zzj("_err");
        r2.zzi(Long.valueOf(r5).longValue());
        com.google.android.gms.internal.measurement.zzfw r7 = (com.google.android.gms.internal.measurement.zzfw) r2.zzaE();
        com.google.android.gms.internal.measurement.zzfv r3 = com.google.android.gms.internal.measurement.zzfw.zze();
        r3.zzj("_ev");
        r3.zzk(r6);
        com.google.android.gms.internal.measurement.zzfw r8 = (com.google.android.gms.internal.measurement.zzfw) r3.zzaE();
        r4.zzf(r7);
        r4.zzf(r8);
    }

    @VisibleForTesting
    static final void zzaa(com.google.android.gms.internal.measurement.zzfr r3, @NonNull String r4) {
        List r0 = r3.zzp();
        int r1 = 0;
    L4:
        if (r1 >= r0.size()) goto L10;
        if (r4.equals(((com.google.android.gms.internal.measurement.zzfw) r0.get(r1)).zzg()) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        r3.zzh(r1);
        return;
    }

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
    @WorkerThread
    private final zzp zzab(String r34) {
        String r2 = r34;
        zzal r1 = this.zze;
        zzak(r1);
        zzg r15 = r1.zzj(r2);
        if (r15 != null) goto L5;
    L16:
        String r4 = "No app data available; dropping";
        Object r3 = r2;
        zzew r5 = zzaz().zzc();
    L12:
        r5.zzb(r4, r3);
        return null;
    L5:
        if (TextUtils.isEmpty(r15.zzw()) == true) goto L16;
        Boolean r6 = zzac(r15);
        if (r6 == null) goto L15;
        if (r6.booleanValue() == true) goto L15;
        zzew r7 = zzaz().zzd();
        r4 = "App version does not match; dropping. appId";
        r3 = zzey.zzn(r34);
        r5 = r7;
    L15:
        return new zzp(r34, r15.zzy(), r15.zzw(), r15.zzb(), r15.zzv(), r15.zzm(), r15.zzj(), null, r15.zzaj(), false, r15.zzx(), r15.zza(), 0, 0, r15.zzai(), false, r15.zzr(), r15.zzq(), r15.zzk(), r15.zzC(), null, zzh(r34).zzh(), "", null);
    }

    @WorkerThread
    private final Boolean zzac(zzg r7) {
    L16:
        return null;
    L3:
        if (r7.zzb() != (-2147483648L)) goto L5;
        String r0 = Wrappers.packageManager(this.zzn.zzav()).getPackageInfo(r7.zzt(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L16
        String r8 = r7.zzw();     // Catch: PackageManager.NameNotFoundException -> L16
        if (r8 != null) goto L11;
    L15:
        return Boolean.FALSE;
    L11:
        if (r8.equals(r0) == false) goto L15;
        return Boolean.TRUE;
    L5:
        if (r7.zzb() != Wrappers.packageManager(this.zzn.zzav()).getPackageInfo(r7.zzt(), 0).versionCode) goto L15;
        return Boolean.TRUE;
    }

    @WorkerThread
    private final void zzad() {
        zzaA().zzg();
        if (this.zzt == false) goto L5;
    L18:
        zzaz().zzj().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzt), Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv));
        return;
    L5:
        if (this.zzu == true) goto L18;
        if (this.zzv == true) goto L18;
        zzaz().zzj().zza("Stopping uploading service(s)");
        List r0 = this.zzq;
        if (r0 != null) goto L12;
        return;
    L12:
        Iterator r1 = r0.iterator();
    L14:
        if (r1.hasNext() == false) goto L16;
        ((Runnable) r1.next()).run();
        goto L14
    L16:
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    @VisibleForTesting
    private final void zzae(com.google.android.gms.internal.measurement.zzgb r11, long r12, boolean r14) {
        if (true == r14) goto L5;
        String r1 = "_lte";
    L6:
        zzal r2 = this.zze;
        zzak(r2);
        zzln r3 = r2.zzp(r11.zzaq(), r1);
        if (r3 != null) goto L9;
    L12:
        String r5 = r1;
        zzln r9 = new zzln(r11.zzaq(), "auto", r5, zzaw().currentTimeMillis(), Long.valueOf(r12));
    L13:
        com.google.android.gms.internal.measurement.zzgk r4 = com.google.android.gms.internal.measurement.zzgl.zzd();
        r4.zzf(r1);
        r4.zzg(zzaw().currentTimeMillis());
        r4.zze(((Long) r9.zze).longValue());
        com.google.android.gms.internal.measurement.zzgl r6 = (com.google.android.gms.internal.measurement.zzgl) r4.zzaE();
        int r7 = zzlk.zza(r11, r1);
        if (r7 < 0) goto L16;
        r11.zzan(r7, r6);
    L18:
        if (r12 <= 0) goto L25;
        zzal r13 = this.zze;
        zzak(r13);
        r13.zzL(r9);
        if (true == r14) goto L22;
        String r15 = "lifetime";
    L23:
        zzaz().zzj().zzc("Updated engagement user property. scope, value", r15, r9.zze);
        return;
    L22:
        r15 = "session-scoped";
        goto L23
    L25:
        return;
    L16:
        r11.zzm(r6);
        goto L18
    L9:
        if (r3.zze == null) goto L12;
        String r8 = r1;
        r9 = new zzln(r11.zzaq(), "auto", r8, zzaw().currentTimeMillis(), Long.valueOf(((Long) r3.zze).longValue() + r12));
        goto L13
    L5:
        r1 = "_se";
        goto L6
    }

    @WorkerThread
    private final void zzaf() {
        zzaA().zzg();
        zzB();
        if (this.zza <= 0) goto L10;
        long r1 = 3600000 - Math.abs(zzaw().elapsedRealtime() - this.zza);
        if (r1 <= 0) goto L8;
        zzaz().zzj().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(r1));
        zzm().zzc();
        zzku r2 = this.zzg;
        zzak(r2);
        r2.zza();
        return;
    L8:
        this.zza = 0;
    L10:
        if (this.zzn.zzM() == true) goto L12;
    L65:
        zzaz().zzj().zza("Nothing to upload or uploading impossible");
        zzm().zzc();
        zzku r3 = this.zzg;
        zzak(r3);
        r3.zza();
        return;
    L12:
        if (zzah() == false) goto L65;
        long r4 = zzaw().currentTimeMillis();
        zzg();
        long r7 = Math.max(0, ((Long) zzel.zzz.zza(null)).longValue());
        zzal r5 = this.zze;
        zzak(r5);
        boolean r10 = true;
        if (r5.zzH() == true) goto L20;
        zzal r6 = this.zze;
        zzak(r6);
        if (r6.zzG() == true) goto L20;
        r10 = false;
    L20:
        if (r10 == false) goto L27;
        String r8 = zzg().zzl();
        if (TextUtils.isEmpty(r8) == false) goto L24;
    L26:
        zzg();
        zzek r9 = zzel.zzt;
    L28:
        long r11 = Math.max(0, ((Long) r9.zza(null)).longValue());
        long r13 = this.zzk.zzc.zza();
        long r15 = this.zzk.zzd.zza();
        zzal r12 = this.zze;
        zzak(r12);
        boolean r17 = r10;
        long r14 = r12.zzd();
        zzal r16 = this.zze;
        zzak(r16);
        long r18 = Math.max(r14, r16.zze());
        if (r18 != 0) goto L31;
    L30:
        long r19 = 0;
    L50:
        if (r19 == 0) goto L63;
        zzfe r20 = this.zzd;
        zzak(r20);
        if (r20.zza() == false) goto L61;
        long r21 = this.zzk.zzb.zza();
        zzg();
        long r22 = Math.max(0, ((Long) zzel.zzq.zza(null)).longValue());
        zzlk r23 = this.zzi;
        zzak(r23);
        if (r23.zzw(r21, r22) == true) goto L56;
        r19 = Math.max(r19, r21 + r22);
    L56:
        zzm().zzc();
        long r24 = r19 - zzaw().currentTimeMillis();
        if (r24 > 0) goto L59;
        zzg();
        r24 = Math.max(0, ((Long) zzel.zzv.zza(null)).longValue());
        this.zzk.zzc.zzb(zzaw().currentTimeMillis());
    L59:
        zzaz().zzj().zzb("Upload scheduled in approximately ms", Long.valueOf(r24));
        zzku r25 = this.zzg;
        zzak(r25);
        r25.zzd(r24);
        return;
    L61:
        zzaz().zzj().zza("No network");
        zzm().zzb();
        zzku r26 = this.zzg;
        zzak(r26);
        r26.zza();
        return;
    L63:
        zzaz().zzj().zza("Next upload time is 0");
        zzm().zzc();
        zzku r27 = this.zzg;
        zzak(r27);
        r27.zza();
        return;
    L31:
        long r28 = r4 - Math.abs(r18 - r4);
        long r29 = Math.abs(r13 - r4);
        long r30 = r4 - Math.abs(r15 - r4);
        long r31 = Math.max(r4 - r29, r30);
        r19 = r28 + r7;
        if (r17 == true) goto L34;
    L36:
        zzlk r110 = this.zzi;
        zzak(r110);
        if (r110.zzw(r31, r11) == true) goto L40;
        r19 = r31 + r11;
    L40:
        if (r30 == 0) goto L50;
        if (r30 < r28) goto L50;
        int r32 = 0;
    L44:
        zzg();
        if (r32 >= Math.min(20, Math.max(0, ((Integer) zzel.zzB.zza(null)).intValue()))) goto L30;
        zzg();
        r19 = r19 + (Math.max(0, ((Long) zzel.zzA.zza(null)).longValue()) * (1 << r32));
        if (r19 > r30) goto L50;
        r32 = r32 + 1;
        goto L44
    L34:
        if (r31 <= 0) goto L36;
        r19 = Math.min(r28, r31) + r11;
        goto L36
    L24:
        if (".none.".equals(r8) == true) goto L26;
        zzg();
        r9 = zzel.zzu;
        goto L28
    L27:
        zzg();
        r9 = zzel.zzs;
        goto L28
    }

    @WorkerThread
    private final boolean zzag(String r42, long r43) {
        String r2 = "_npa";
        String r3 = "_ai";
        zzal r4 = this.zze;
        zzak(r4);
        r4.zzw();
        zzlf r5 = new zzlf(this, null);     // Catch: Throwable -> L411
        zzal r6 = this.zze;     // Catch: Throwable -> L411
        zzak(r6);     // Catch: Throwable -> L411
        r6.zzU(null, r43, this.zzA, r5);     // Catch: Throwable -> L411
        List r7 = r5.zzc;     // Catch: Throwable -> L411
        if (r7 != null) goto L6;
    L408:
        zzal r8 = this.zze;     // Catch: Throwable -> L411
        zzak(r8);     // Catch: Throwable -> L411
        r8.zzC();     // Catch: Throwable -> L411
        zzal r9 = this.zze;
        zzak(r9);
        r9.zzx();
        return false;
    L6:
        if (r7.isEmpty() == true) goto L408;
        com.google.android.gms.internal.measurement.zzgb r10 = (com.google.android.gms.internal.measurement.zzgb) r5.zza.zzbB();     // Catch: Throwable -> L411
        r10.zzr();     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfr r11 = null;
        com.google.android.gms.internal.measurement.zzfr r13 = null;
        int r12 = 0;
        int r14 = 0;
        int r15 = -1;
        int r16 = -1;
        int r17 = 0;
    L10:
        int r18 = r17;
        String r19 = r2;
        String r110 = r3;
        if (r12 >= r5.zzc.size()) goto L174;
        com.google.android.gms.internal.measurement.zzfr r20 = (com.google.android.gms.internal.measurement.zzfr) ((com.google.android.gms.internal.measurement.zzfs) r5.zzc.get(r12)).zzbB();     // Catch: Throwable -> L411
        zzfz r111 = this.zzc;     // Catch: Throwable -> L411
        zzak(r111);     // Catch: Throwable -> L411
        int r21 = r14;
        if (r111.zzr(r5.zza.zzy(), r20.zzo()) == false) goto L25;
        zzaz().zzk().zzc("Dropping blocked raw event. appId", zzey.zzn(r5.zza.zzy()), this.zzn.zzj().zzd(r20.zzo()));     // Catch: Throwable -> L411
        zzfz r22 = this.zzc;     // Catch: Throwable -> L411
        zzak(r22);     // Catch: Throwable -> L411
        if (r22.zzp(r5.zza.zzy()) == true) goto L23;
        zzfz r23 = this.zzc;     // Catch: Throwable -> L411
        zzak(r23);     // Catch: Throwable -> L411
        if (r23.zzs(r5.zza.zzy()) == true) goto L23;
        if ("_err".equals(r20.zzo()) == true) goto L23;
        zzv().zzN(this.zzF, r5.zza.zzy(), 11, "_ev", r20.zzo(), 0);     // Catch: Throwable -> L411
    L23:
        int r24 = r12;
        com.google.android.gms.internal.measurement.zzfr r25 = r11;
        r17 = r18;
        r14 = r21;
        com.google.android.gms.internal.measurement.zzgb r112 = r10;
    L173:
        r12 = r24 + 1;     // Catch: Throwable -> L411
        r10 = r112;
        r2 = r19;
        r3 = r110;
        r11 = r25;
        goto L10
    L25:
        if (r20.zzo().equals(zzhf.zza(r110)) == false) goto L39;
        r20.zzi(r110);     // Catch: Throwable -> L411
        r110 = r110;
        zzaz().zzj().zza("Renaming ad_impression to _ai");     // Catch: Throwable -> L411
        if (Log.isLoggable(zzaz().zzq(), 5) == false) goto L39;
        int r26 = 0;
    L30:
        if (r26 >= r20.zza()) goto L39;
        int r27 = r12;
        if ("ad_platform".equals(r20.zzn(r26).zzg()) == false) goto L38;
        if (TextUtils.isEmpty(r20.zzn(r26).zzh()) == true) goto L38;
        if ("admob".equalsIgnoreCase(r20.zzn(r26).zzh()) == false) goto L38;
        zzaz().zzl().zza("AdMob ad impression logged from app. Potentially duplicative.");     // Catch: Throwable -> L411
    L38:
        r26 = r26 + 1;     // Catch: Throwable -> L411
        r12 = r27;
    L39:
        int r28 = r12;
        zzfz r29 = this.zzc;     // Catch: Throwable -> L411
        zzak(r29);     // Catch: Throwable -> L411
        boolean r30 = r29.zzq(r5.zza.zzy(), r20.zzo());     // Catch: Throwable -> L411
        if (r30 == true) goto L66;
        zzak(this.zzi);     // Catch: Throwable -> L411
        String r113 = r20.zzo();     // Catch: Throwable -> L411
        Preconditions.checkNotEmpty(r113);     // Catch: Throwable -> L411
        int r210 = r15;
        int r114 = r113.hashCode();     // Catch: Throwable -> L411
        r25 = r11;
        if (r114 == 94660) goto L57;
        if (r114 == 95025) goto L54;
        if (r114 == 95027) goto L51;
    L59:
        byte r115 = -1;
    L60:
        if (r115 != 0) goto L62;
    L67:
        String r211 = "_et";
        int r116 = 0;
        boolean r117 = false;
        boolean r118 = false;
    L69:
        com.google.android.gms.internal.measurement.zzgb r212 = r10;
        if (r116 >= r20.zza()) goto L78;
        if ("_c".equals(r20.zzn(r116).zzg()) == false) goto L74;
        com.google.android.gms.internal.measurement.zzfv r31 = (com.google.android.gms.internal.measurement.zzfv) r20.zzn(r116).zzbB();     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfr r32 = r13;
        int r119 = r16;
        r31.zzi(1);     // Catch: Throwable -> L411
        r20.zzk(r116, (com.google.android.gms.internal.measurement.zzfw) r31.zzaE());     // Catch: Throwable -> L411
        r117 = true;
    L77:
        r116 = r116 + 1;     // Catch: Throwable -> L411
        r13 = r32;
        r16 = r119;
        r10 = r212;
        goto L69
    L74:
        r32 = r13;
        r119 = r16;
        if ("_r".equals(r20.zzn(r116).zzg()) == false) goto L77;
        com.google.android.gms.internal.measurement.zzfv r33 = (com.google.android.gms.internal.measurement.zzfv) r20.zzn(r116).zzbB();     // Catch: Throwable -> L411
        r33.zzi(1);     // Catch: Throwable -> L411
        r20.zzk(r116, (com.google.android.gms.internal.measurement.zzfw) r33.zzaE());     // Catch: Throwable -> L411
        r118 = true;
        goto L77
    L78:
        com.google.android.gms.internal.measurement.zzfr r34 = r13;
        int r120 = r16;
        if (r117 == true) goto L82;
        if (r30 == false) goto L82;
        zzaz().zzj().zzb("Marking event as conversion", this.zzn.zzj().zzd(r20.zzo()));     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfv r121 = com.google.android.gms.internal.measurement.zzfw.zze();     // Catch: Throwable -> L411
        r121.zzj("_c");     // Catch: Throwable -> L411
        r121.zzi(1);     // Catch: Throwable -> L411
        r20.zze(r121);     // Catch: Throwable -> L411
    L82:
        if (r118 == true) goto L84;
        zzaz().zzj().zzb("Marking event as real-time", this.zzn.zzj().zzd(r20.zzo()));     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfv r122 = com.google.android.gms.internal.measurement.zzfw.zze();     // Catch: Throwable -> L411
        r122.zzj("_r");     // Catch: Throwable -> L411
        r122.zzi(1);     // Catch: Throwable -> L411
        r20.zze(r122);     // Catch: Throwable -> L411
    L84:
        zzal r123 = this.zze;     // Catch: Throwable -> L411
        zzak(r123);     // Catch: Throwable -> L411
        if (r123.zzl(zza(), r5.zza.zzy(), false, false, false, false, true).zze <= zzg().zze(r5.zza.zzy(), zzel.zzn)) goto L87;
        zzaa(r20, "_r");     // Catch: Throwable -> L411
    L89:
        if (zzlp.zzai(r20.zzo()) == false) goto L110;
        if (r30 == false) goto L110;
        zzal r35 = this.zze;     // Catch: Throwable -> L411
        zzak(r35);     // Catch: Throwable -> L411
        if (r35.zzl(zza(), r5.zza.zzy(), false, false, true, false, false).zzc <= zzg().zze(r5.zza.zzy(), zzel.zzm)) goto L110;
        zzaz().zzk().zzb("Too many conversions. Not logging as conversion. appId", zzey.zzn(r5.zza.zzy()));     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfv r36 = null;
        int r124 = 0;
        boolean r125 = false;
        int r126 = -1;
    L95:
        if (r124 >= r20.zza()) goto L103;
        com.google.android.gms.internal.measurement.zzfw r127 = r20.zzn(r124);     // Catch: Throwable -> L411
        if ("_c".equals(r127.zzg()) == false) goto L100;
        r36 = (com.google.android.gms.internal.measurement.zzfv) r127.zzbB();     // Catch: Throwable -> L411
        r126 = r124;
    L102:
        r124 = r124 + 1;     // Catch: Throwable -> L411
        goto L95
    L100:
        if ("_err".equals(r127.zzg()) == false) goto L102;
        r125 = true;
        goto L102
    L103:
        if (r125 == false) goto L107;
        if (r36 == null) goto L106;
        r20.zzh(r126);     // Catch: Throwable -> L411
        goto L110
    L106:
        r36 = null;
    L107:
        if (r36 == null) goto L109;
        com.google.android.gms.internal.measurement.zzfv r37 = (com.google.android.gms.internal.measurement.zzfv) r36.zzaB();     // Catch: Throwable -> L411
        r37.zzj("_err");     // Catch: Throwable -> L411
        r37.zzi(10);     // Catch: Throwable -> L411
        r20.zzk(r126, (com.google.android.gms.internal.measurement.zzfw) r37.zzaE());     // Catch: Throwable -> L411
        goto L110
    L109:
        zzaz().zzd().zzb("Did not find conversion parameter. appId", zzey.zzn(r5.zza.zzy()));     // Catch: Throwable -> L411
    L110:
        if (r30 == false) goto L144;
        ArrayList r38 = new ArrayList(r20.zzp());     // Catch: Throwable -> L411
        int r39 = 0;
        int r40 = -1;
        int r128 = -1;
    L114:
        if (r39 >= r38.size()) goto L123;
        if ("value".equals(((com.google.android.gms.internal.measurement.zzfw) r38.get(r39)).zzg()) == false) goto L119;
        r40 = r39;
    L121:
        r39 = r39 + 1;     // Catch: Throwable -> L411
        goto L114
    L119:
        if ("currency".equals(((com.google.android.gms.internal.measurement.zzfw) r38.get(r39)).zzg()) == false) goto L121;
        r128 = r39;
        goto L121
    L123:
        if (r40 == (-1)) goto L144;
        if (((com.google.android.gms.internal.measurement.zzfw) r38.get(r40)).zzw() == true) goto L131;
        if (((com.google.android.gms.internal.measurement.zzfw) r38.get(r40)).zzu() == true) goto L131;
        zzaz().zzl().zza("Value must be specified with a numeric type.");     // Catch: Throwable -> L411
        r20.zzh(r40);     // Catch: Throwable -> L411
        zzaa(r20, "_c");     // Catch: Throwable -> L411
        zzZ(r20, 18, "value");     // Catch: Throwable -> L411
    L131:
        if (r128 == (-1)) goto L141;
        String r41 = ((com.google.android.gms.internal.measurement.zzfw) r38.get(r128)).zzh();     // Catch: Throwable -> L411
        if (r41.length() != 3) goto L141;
        int r129 = 0;
    L137:
        if (r129 >= r41.length()) goto L144;
        int r130 = r41.codePointAt(r129);     // Catch: Throwable -> L411
        if (Character.isLetter(r130) == false) goto L141;
        r129 = r129 + Character.charCount(r130);     // Catch: Throwable -> L411
    L141:
        zzaz().zzl().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");     // Catch: Throwable -> L411
        r20.zzh(r40);     // Catch: Throwable -> L411
        zzaa(r20, "_c");     // Catch: Throwable -> L411
        zzZ(r20, 19, "currency");     // Catch: Throwable -> L411
    L144:
        if ("_e".equals(r20.zzo()) == false) goto L157;
        zzak(this.zzi);     // Catch: Throwable -> L411
        if (zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r20.zzaE(), "_fr") != null) goto L156;
        if (r34 != null) goto L149;
    L155:
        r112 = r212;
        r25 = r20;
        r16 = r120;
        r13 = r34;
        r15 = r21;
    L172:
        r24 = r28;
        r5.zzc.set(r24, (com.google.android.gms.internal.measurement.zzfs) r20.zzaE());     // Catch: Throwable -> L411
        r14 = r21 + 1;     // Catch: Throwable -> L411
        r112.zzk(r20);     // Catch: Throwable -> L411
        r17 = r18;
        goto L173
    L149:
        if (Math.abs(r34.zzc() - r20.zzc()) > 1000) goto L155;
        com.google.android.gms.internal.measurement.zzfr r44 = (com.google.android.gms.internal.measurement.zzfr) r34.zzaB();     // Catch: Throwable -> L411
        if (zzai(r20, r44) == false) goto L153;
        int r45 = r120;
        r112 = r212;
        r112.zzT(r45, r44);     // Catch: Throwable -> L411
        r15 = r210;
        com.google.android.gms.internal.measurement.zzfr r46 = null;
        r13 = null;
    L154:
        r25 = r46;
        r16 = r45;
        goto L172
    L153:
        r45 = r120;
        r112 = r212;
        r46 = r20;
        r13 = r34;
        r15 = r21;
        goto L154
    L156:
        int r47 = r120;
        r112 = r212;
    L170:
        int r48 = r210;
        r16 = r47;
        r13 = r34;
    L171:
        r15 = r48;
        goto L172
    L157:
        r47 = r120;
        r112 = r212;
        if ("_vs".equals(r20.zzo()) == false) goto L170;
        zzak(this.zzi);     // Catch: Throwable -> L411
        if (zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r20.zzaE(), r211) != null) goto L170;
        if (r25 != null) goto L163;
    L169:
        r13 = r20;
        r15 = r210;
        r16 = r21;
        goto L172
    L163:
        if (Math.abs(r25.zzc() - r20.zzc()) > 1000) goto L169;
        com.google.android.gms.internal.measurement.zzfr r49 = (com.google.android.gms.internal.measurement.zzfr) r25.zzaB();     // Catch: Throwable -> L411
        if (zzai(r49, r20) == false) goto L167;
        r48 = r210;
        r112.zzT(r48, r49);     // Catch: Throwable -> L411
        r16 = r47;
        com.google.android.gms.internal.measurement.zzfr r50 = null;
        r25 = null;
    L168:
        r13 = r50;
        goto L171
    L167:
        r48 = r210;
        r50 = r20;
        r16 = r21;
        goto L168
    L87:
        r18 = 1;
        goto L89
    L62:
        if (r115 == 1) goto L67;
        if (r115 == 2) goto L67;
        r212 = r10;
        r211 = "_et";
        r34 = r13;
        r120 = r16;
        r30 = false;
        goto L110
    L51:
        if (r113.equals("_ui") == false) goto L59;
        r115 = 1;
        goto L60
    L54:
        if (r113.equals("_ug") == false) goto L59;
        r115 = 2;
        goto L60
    L57:
        if (r113.equals("_in") == false) goto L59;
        r115 = 0;
        goto L60
    L66:
        r25 = r11;
        r210 = r15;
        goto L67
    L174:
        com.google.android.gms.internal.measurement.zzgb r131 = r10;
        long r51 = 0;
        int r52 = 0;
    L175:
        if (r52 >= r14) goto L192;
        com.google.android.gms.internal.measurement.zzfs r132 = r131.zze(r52);     // Catch: Throwable -> L411
        if ("_e".equals(r132.zzh()) == false) goto L181;
        zzak(this.zzi);     // Catch: Throwable -> L411
        if (zzlk.zzB(r132, "_fr") == null) goto L181;
        r131.zzA(r52);     // Catch: Throwable -> L411
        r14 = r14 - 1;     // Catch: Throwable -> L411
        r52 = r52 - 1;     // Catch: Throwable -> L411
    L191:
        r52 = r52 + 1;     // Catch: Throwable -> L411
    L181:
        zzak(this.zzi);     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfw r133 = zzlk.zzB(r132, "_et");     // Catch: Throwable -> L411
        if (r133 == null) goto L191;
        if (r133.zzw() == false) goto L186;
        Long r134 = Long.valueOf(r133.zzd());     // Catch: Throwable -> L411
    L187:
        if (r134 == null) goto L191;
        if (r134.longValue() <= 0) goto L191;
        r51 = r51 + r134.longValue();     // Catch: Throwable -> L411
        goto L191
    L186:
        r134 = null;
        goto L187
    L192:
        zzae(r131, r51, false);     // Catch: Throwable -> L411
        Iterator r53 = r131.zzas().iterator();     // Catch: Throwable -> L411
    L195:
        if (r53.hasNext() == false) goto L200;
        if ("_s".equals(((com.google.android.gms.internal.measurement.zzfs) r53.next()).zzh()) == false) goto L195;
        zzal r54 = this.zze;     // Catch: Throwable -> L411
        zzak(r54);     // Catch: Throwable -> L411
        r54.zzA(r131.zzaq(), "_se");     // Catch: Throwable -> L411
    L200:
        if (zzlk.zza(r131, "_sid") < 0) goto L202;
        zzae(r131, r51, true);     // Catch: Throwable -> L411
    L205:
        zzlk r55 = this.zzi;     // Catch: Throwable -> L411
        zzak(r55);     // Catch: Throwable -> L411
        r55.zzs.zzaz().zzj().zza("Checking account type status for ad personalization signals");     // Catch: Throwable -> L411
        zzfz r56 = r55.zzf.zzc;     // Catch: Throwable -> L411
        zzak(r56);     // Catch: Throwable -> L411
        if (r56.zzn(r131.zzaq()) == false) goto L221;
        zzal r57 = r55.zzf.zze;     // Catch: Throwable -> L411
        zzak(r57);     // Catch: Throwable -> L411
        zzg r58 = r57.zzj(r131.zzaq());     // Catch: Throwable -> L411
        if (r58 == null) goto L221;
        if (r58.zzai() == false) goto L221;
        if (r55.zzs.zzg().zze() == false) goto L221;
        r55.zzs.zzaz().zzc().zza("Turning off ad personalization due to account type");     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzgk r59 = com.google.android.gms.internal.measurement.zzgl.zzd();     // Catch: Throwable -> L411
        r59.zzf(r19);     // Catch: Throwable -> L411
        r59.zzg(r55.zzs.zzg().zza());     // Catch: Throwable -> L411
        r59.zze(1);     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzgl r60 = (com.google.android.gms.internal.measurement.zzgl) r59.zzaE();     // Catch: Throwable -> L411
        int r61 = 0;
    L215:
        if (r61 >= r131.zzb()) goto L220;
        if (r19.equals(r131.zzap(r61).zzf()) == true) goto L218;
        r61 = r61 + 1;     // Catch: Throwable -> L411
        goto L215
    L218:
        r131.zzan(r61, r60);     // Catch: Throwable -> L411
        goto L221
    L220:
        r131.zzm(r60);     // Catch: Throwable -> L411
    L221:
        r131.zzaj(Long.MAX_VALUE);     // Catch: Throwable -> L411
        r131.zzR(Long.MIN_VALUE);     // Catch: Throwable -> L411
        int r62 = 0;
    L223:
        if (r62 >= r131.zza()) goto L231;
        com.google.android.gms.internal.measurement.zzfs r63 = r131.zze(r62);     // Catch: Throwable -> L411
        if (r63.zzd() >= r131.zzd()) goto L228;
        r131.zzaj(r63.zzd());     // Catch: Throwable -> L411
    L228:
        if (r63.zzd() <= r131.zzc()) goto L230;
        r131.zzR(r63.zzd());     // Catch: Throwable -> L411
    L230:
        r62 = r62 + 1;     // Catch: Throwable -> L411
        goto L223
    L231:
        r131.zzz();     // Catch: Throwable -> L411
        r131.zzo();     // Catch: Throwable -> L411
        zzz r64 = this.zzh;     // Catch: Throwable -> L411
        zzak(r64);     // Catch: Throwable -> L411
        r131.zzf(r64.zza(r131.zzaq(), r131.zzas(), r131.zzat(), Long.valueOf(r131.zzd()), Long.valueOf(r131.zzc())));     // Catch: Throwable -> L411
        if (zzg().zzw(r5.zza.zzy()) == false) goto L334;
        HashMap r65 = new HashMap();     // Catch: Throwable -> L411
        ArrayList r66 = new ArrayList();     // Catch: Throwable -> L411
        SecureRandom r67 = zzv().zzG();     // Catch: Throwable -> L411
        int r68 = 0;
    L235:
        if (r68 >= r131.zza()) goto L326;
        com.google.android.gms.internal.measurement.zzfr r69 = (com.google.android.gms.internal.measurement.zzfr) r131.zze(r68).zzbB();     // Catch: Throwable -> L411
        if (r69.zzo().equals("_ep") == false) goto L259;
        zzak(this.zzi);     // Catch: Throwable -> L411
        String r135 = (String) zzlk.zzC((com.google.android.gms.internal.measurement.zzfs) r69.zzaE(), "_en");     // Catch: Throwable -> L411
        zzar r136 = (zzar) r65.get(r135);     // Catch: Throwable -> L411
        if (r136 != null) goto L244;
        zzal r137 = this.zze;     // Catch: Throwable -> L411
        zzak(r137);     // Catch: Throwable -> L411
        r136 = r137.zzn(r5.zza.zzy(), (String) Preconditions.checkNotNull(r135));     // Catch: Throwable -> L411
        if (r136 == null) goto L244;
        r65.put(r135, r136);     // Catch: Throwable -> L411
    L244:
        if (r136 != null) goto L246;
    L258:
        r131.zzT(r68, r69);     // Catch: Throwable -> L411
        r5 = r5;
        r67 = r67;
        r131 = r131;
        HashMap r70 = r65;
    L325:
        r68 = r68 + 1;     // Catch: Throwable -> L411
        r131 = r131;
        r65 = r70;
        r67 = r67;
        r5 = r5;
        goto L235
    L246:
        if (r136.zzi != null) goto L258;
        Long r71 = r136.zzj;     // Catch: Throwable -> L411
        if (r71 != null) goto L250;
    L252:
        Boolean r72 = r136.zzk;     // Catch: Throwable -> L411
        if (r72 != null) goto L255;
    L257:
        r66.add((com.google.android.gms.internal.measurement.zzfs) r69.zzaE());     // Catch: Throwable -> L411
        goto L258
    L255:
        if (r72.booleanValue() == false) goto L257;
        zzak(this.zzi);     // Catch: Throwable -> L411
        zzlk.zzz(r69, "_efs", 1L);     // Catch: Throwable -> L411
        goto L257
    L250:
        if (r71.longValue() <= 1) goto L252;
        zzak(this.zzi);     // Catch: Throwable -> L411
        zzlk.zzz(r69, "_sr", r136.zzj);     // Catch: Throwable -> L411
        goto L252
    L259:
        zzfz r73 = this.zzc;     // Catch: Throwable -> L411
        zzak(r73);     // Catch: Throwable -> L411
        String r74 = r5.zza.zzy();     // Catch: Throwable -> L411
        String r138 = r73.zza(r74, "measurement.account.time_zone_offset_minutes");     // Catch: Throwable -> L411
        if (TextUtils.isEmpty(r138) == false) goto L416;
    L266:
        long r75 = 0;
    L267:
        long r139 = zzv().zzr(r69.zzc(), r75);     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfs r140 = (com.google.android.gms.internal.measurement.zzfs) r69.zzaE();     // Catch: Throwable -> L411
        Long r141 = 1L;     // Catch: Throwable -> L411
        long r142 = r75;
        if (TextUtils.isEmpty("_dbg") == true) goto L279;
        Iterator r76 = r140.zzi().iterator();     // Catch: Throwable -> L411
    L271:
        if (r76.hasNext() == false) goto L279;
        com.google.android.gms.internal.measurement.zzfw r143 = (com.google.android.gms.internal.measurement.zzfw) r76.next();     // Catch: Throwable -> L411
        Iterator r213 = r76;
        if ("_dbg".equals(r143.zzg()) == true) goto L275;
        r76 = r213;
        goto L271
    L275:
        if (r141.equals(Long.valueOf(r143.zzd())) == false) goto L279;
        int r77 = 1;
    L280:
        if (r77 > 0) goto L282;
        zzaz().zzk().zzc("Sample rate must be positive. event, rate", r69.zzo(), Integer.valueOf(r77));     // Catch: Throwable -> L411
        r66.add((com.google.android.gms.internal.measurement.zzfs) r69.zzaE());     // Catch: Throwable -> L411
        goto L258
    L282:
        zzar r78 = (zzar) r65.get(r69.zzo());     // Catch: Throwable -> L411
        if (r78 != null) goto L288;
        zzal r79 = this.zze;     // Catch: Throwable -> L411
        zzak(r79);     // Catch: Throwable -> L411
        r78 = r79.zzn(r5.zza.zzy(), r69.zzo());     // Catch: Throwable -> L411
        if (r78 != null) goto L288;
        zzaz().zzk().zzc("Event being bundled has no eventAggregate. appId, eventName", r5.zza.zzy(), r69.zzo());     // Catch: Throwable -> L411
        r78 = new zzar(r5.zza.zzy(), r69.zzo(), 1, 1, 1, r69.zzc(), 0, null, null, null, null);     // Catch: Throwable -> L411
    L288:
        zzak(this.zzi);     // Catch: Throwable -> L411
        Long r144 = (Long) zzlk.zzC((com.google.android.gms.internal.measurement.zzfs) r69.zzaE(), "_eid");     // Catch: Throwable -> L411
        if (r144 == null) goto L291;
        boolean r145 = true;
    L292:
        Boolean r146 = Boolean.valueOf(r145);     // Catch: Throwable -> L411
        if (r77 != 1) goto L304;
        r66.add((com.google.android.gms.internal.measurement.zzfs) r69.zzaE());     // Catch: Throwable -> L411
        if (r146.booleanValue() == false) goto L258;
        if (r78.zzi == null) goto L299;
    L302:
        r65.put(r69.zzo(), r78.zza(null, null, null));     // Catch: Throwable -> L411
        goto L258
    L299:
        if (r78.zzj != null) goto L302;
        if (r78.zzk == null) goto L258;
    L304:
        if (r67.nextInt(r77) != 0) goto L309;
        zzak(this.zzi);     // Catch: Throwable -> L411
        Long r80 = Long.valueOf(r77);     // Catch: Throwable -> L411
        zzlk.zzz(r69, "_sr", r80);     // Catch: Throwable -> L411
        r66.add((com.google.android.gms.internal.measurement.zzfs) r69.zzaE());     // Catch: Throwable -> L411
        if (r146.booleanValue() == false) goto L308;
        r78 = r78.zza(null, r80, null);     // Catch: Throwable -> L411
    L308:
        r65.put(r69.zzo(), r78.zzb(r69.zzc(), r139));     // Catch: Throwable -> L411
        r5 = r5;
        r70 = r65;
    L324:
        r131.zzT(r68, r69);     // Catch: Throwable -> L411
        goto L325
    L309:
        Long r81 = r78.zzh;     // Catch: Throwable -> L411
        if (r81 == null) goto L312;
        long r147 = r81.longValue();     // Catch: Throwable -> L411
    L314:
        if (r147 == r139) goto L320;
        zzak(this.zzi);     // Catch: Throwable -> L411
        zzlk.zzz(r69, "_efs", 1L);     // Catch: Throwable -> L411
        zzak(this.zzi);     // Catch: Throwable -> L411
        Long r82 = Long.valueOf(r77);     // Catch: Throwable -> L411
        zzlk.zzz(r69, "_sr", r82);     // Catch: Throwable -> L411
        r66.add((com.google.android.gms.internal.measurement.zzfs) r69.zzaE());     // Catch: Throwable -> L411
        if (r146.booleanValue() == false) goto L318;
        r78 = r78.zza(null, r82, Boolean.TRUE);     // Catch: Throwable -> L411
    L318:
        String r83 = r69.zzo();     // Catch: Throwable -> L411
        zzar r84 = r78.zzb(r69.zzc(), r139);     // Catch: Throwable -> L411
        r70 = r65;
    L319:
        r70.put(r83, r84);     // Catch: Throwable -> L411
        goto L324
    L320:
        r70 = r65;
        if (r146.booleanValue() == false) goto L324;
        r83 = r69.zzo();     // Catch: Throwable -> L411
        r84 = r78.zza(r144, null, null);     // Catch: Throwable -> L411
        goto L319
    L312:
        r147 = zzv().zzr(r69.zzb(), r142);     // Catch: Throwable -> L411
        goto L314
    L291:
        r145 = false;
    L279:
        zzfz r85 = this.zzc;     // Catch: Throwable -> L411
        zzak(r85);     // Catch: Throwable -> L411
        r77 = r85.zzc(r5.zza.zzy(), r69.zzo());     // Catch: Throwable -> L411
        goto L280
    L416:
        r75 = Long.parseLong(r138);     // Catch: NumberFormatException -> L263 Throwable -> L411
    L263:
        e = move-exception;
        r73.zzs.zzaz().zzk().zzc("Unable to parse timezone offset. appId", zzey.zzn(r74), e);     // Catch: Throwable -> L411
        goto L266
    L326:
        zzlf r214 = r5;
        HashMap r86 = r65;
        com.google.android.gms.internal.measurement.zzgb r87 = r131;
        if (r66.size() >= r87.zza()) goto L329;
        r87.zzr();     // Catch: Throwable -> L411
        r87.zzg(r66);     // Catch: Throwable -> L411
    L329:
        Iterator r88 = r86.entrySet().iterator();     // Catch: Throwable -> L411
    L331:
        if (r88.hasNext() == false) goto L333;
        Map.Entry r89 = (Map.Entry) r88.next();     // Catch: Throwable -> L411
        zzal r90 = this.zze;     // Catch: Throwable -> L411
        zzak(r90);     // Catch: Throwable -> L411
        r90.zzE((zzar) r89.getValue());     // Catch: Throwable -> L411
        goto L331
    L333:
        zzlf r91 = r214;
    L335:
        String r92 = r91.zza.zzy();     // Catch: Throwable -> L411
        zzal r93 = this.zze;     // Catch: Throwable -> L411
        zzak(r93);     // Catch: Throwable -> L411
        zzg r94 = r93.zzj(r92);     // Catch: Throwable -> L411
        if (r94 != null) goto L339;
        zzaz().zzd().zzb("Bundling raw events w/o app info. appId", zzey.zzn(r91.zza.zzy()));     // Catch: Throwable -> L411
    L358:
        if (r87.zza() <= 0) goto L389;
        this.zzn.zzax();     // Catch: Throwable -> L411
        zzfz r95 = this.zzc;     // Catch: Throwable -> L411
        zzak(r95);     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzfe r96 = r95.zze(r91.zza.zzy());     // Catch: Throwable -> L411
        if (r96 == null) goto L366;
        if (r96.zzs() == false) goto L366;
        r87.zzL(r96.zzc());     // Catch: Throwable -> L411
    L369:
        zzal r97 = this.zze;     // Catch: Throwable -> L411
        zzak(r97);     // Catch: Throwable -> L411
        com.google.android.gms.internal.measurement.zzgc r98 = (com.google.android.gms.internal.measurement.zzgc) r87.zzaE();     // Catch: Throwable -> L411
        r97.zzg();     // Catch: Throwable -> L411
        r97.zzW();     // Catch: Throwable -> L411
        Preconditions.checkNotNull(r98);     // Catch: Throwable -> L411
        Preconditions.checkNotEmpty(r98.zzy());     // Catch: Throwable -> L411
        Preconditions.checkState(r98.zzbh());     // Catch: Throwable -> L411
        r97.zzz();     // Catch: Throwable -> L411
        long r99 = r97.zzs.zzaw().currentTimeMillis();     // Catch: Throwable -> L411
        long r148 = r98.zzm();     // Catch: Throwable -> L411
        r97.zzs.zzf();     // Catch: Throwable -> L411
        if (r148 < (r99 - zzaf.zzA())) goto L373;
        long r149 = r98.zzm();     // Catch: Throwable -> L411
        r97.zzs.zzf();     // Catch: Throwable -> L411
        if (r149 > (zzaf.zzA() + r99)) goto L373;
    L374:
        byte[] r100 = r98.zzby();     // Catch: Throwable -> L411
        zzlk r101 = r97.zzf.zzi;     // Catch: IOException -> L387 Throwable -> L411
        zzak(r101);     // Catch: IOException -> L387 Throwable -> L411
        byte[] r102 = r101.zzy(r100);     // Catch: IOException -> L387 Throwable -> L411
        r97.zzs.zzaz().zzj().zzb("Saving bundle, size", Integer.valueOf(r102.length));     // Catch: Throwable -> L411
        ContentValues r103 = new ContentValues();     // Catch: Throwable -> L411
        r103.put(HiAnalyticsConstant.BI_KEY_APP_ID, r98.zzy());     // Catch: Throwable -> L411
        r103.put("bundle_end_timestamp", Long.valueOf(r98.zzm()));     // Catch: Throwable -> L411
        r103.put(RemoteMessageConst.DATA, r102);     // Catch: Throwable -> L411
        r103.put("has_realtime", Integer.valueOf(r18));     // Catch: Throwable -> L411
        if (r98.zzbn() == false) goto L418;
        r103.put("retry_count", Integer.valueOf(r98.zze()));     // Catch: Throwable -> L411
    L418:
    L383:
        e = move-exception;
        Object r104 = e;
        zzew r105 = r97.zzs.zzaz().zzd();     // Catch: Throwable -> L411
        String r106 = "Error storing bundle. appId";
        Object r107 = zzey.zzn(r98.zzy());     // Catch: Throwable -> L411
    L386:
        r105.zzc(r106, r107, r104);     // Catch: Throwable -> L411
        goto L389
    L380:
        if (r97.zzh().insert("queue", null, r103) != (-1)) goto L389;
        r97.zzs.zzaz().zzd().zzb("Failed to insert bundle (got -1). appId", zzey.zzn(r98.zzy()));     // Catch: SQLiteException -> L383 Throwable -> L411
    L387:
        e = move-exception;
        r104 = e;
        r105 = r97.zzs.zzaz().zzd();     // Catch: Throwable -> L411
        r106 = "Data loss. Failed to serialize bundle. appId";
        r107 = zzey.zzn(r98.zzy());     // Catch: Throwable -> L411
    L373:
        r97.zzs.zzaz().zzk().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzey.zzn(r98.zzy()), Long.valueOf(r99), Long.valueOf(r98.zzm()));     // Catch: Throwable -> L411
    L366:
        if (TextUtils.isEmpty(r91.zza.zzG()) == false) goto L368;
        r87.zzL(-1);     // Catch: Throwable -> L411
        goto L369
    L368:
        zzaz().zzk().zzb("Did not find measurement config or missing version info. appId", zzey.zzn(r91.zza.zzy()));     // Catch: Throwable -> L411
    L389:
        zzal r108 = this.zze;     // Catch: Throwable -> L411
        zzak(r108);     // Catch: Throwable -> L411
        List r109 = r91.zzb;     // Catch: Throwable -> L411
        Preconditions.checkNotNull(r109);     // Catch: Throwable -> L411
        r108.zzg();     // Catch: Throwable -> L411
        r108.zzW();     // Catch: Throwable -> L411
        StringBuilder r150 = new StringBuilder("rowid in (");     // Catch: Throwable -> L411
        int r151 = 0;
    L391:
        if (r151 >= r109.size()) goto L395;
        if (r151 == 0) goto L394;
        r150.append(",");     // Catch: Throwable -> L411
    L394:
        r150.append(((Long) r109.get(r151)).longValue());     // Catch: Throwable -> L411
        r151 = r151 + 1;     // Catch: Throwable -> L411
        goto L391
    L395:
        r150.append(")");     // Catch: Throwable -> L411
        int r152 = r108.zzh().delete("raw_events", r150.toString(), null);     // Catch: Throwable -> L411
        if (r152 == r109.size()) goto L398;
        r108.zzs.zzaz().zzd().zzc("Deleted fewer rows from raw events table than expected", Integer.valueOf(r152), Integer.valueOf(r109.size()));     // Catch: Throwable -> L411
    L398:
        zzal r153 = this.zze;     // Catch: Throwable -> L411
        zzak(r153);     // Catch: Throwable -> L411
        r153.zzh().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{r92, r92});     // Catch: SQLiteException -> L402 Throwable -> L411
    L405:
        zzal r154 = this.zze;     // Catch: Throwable -> L411
        zzak(r154);     // Catch: Throwable -> L411
        r154.zzC();     // Catch: Throwable -> L411
        zzal r155 = this.zze;
        zzak(r155);
        r155.zzx();
        return true;
    L402:
        e = move-exception;
        r153.zzs.zzaz().zzd().zzc("Failed to remove unused event metadata. appId", zzey.zzn(r92), e);     // Catch: Throwable -> L411
        goto L405
    L339:
        if (r87.zza() <= 0) goto L358;
        long r156 = r94.zzn();     // Catch: Throwable -> L411
        if (r156 == 0) goto L343;
        r87.zzac(r156);     // Catch: Throwable -> L411
    L344:
        long r157 = r94.zzp();     // Catch: Throwable -> L411
        if (r157 == 0) goto L349;
        r156 = r157;
    L349:
        if (r156 == 0) goto L351;
        r87.zzad(r156);     // Catch: Throwable -> L411
    L352:
        r94.zzE();     // Catch: Throwable -> L411
        r87.zzJ((int) r94.zzo());     // Catch: Throwable -> L411
        r94.zzac(r87.zzd());     // Catch: Throwable -> L411
        r94.zzaa(r87.zzc());     // Catch: Throwable -> L411
        String r158 = r94.zzs();     // Catch: Throwable -> L411
        if (r158 == null) goto L355;
        r87.zzX(r158);     // Catch: Throwable -> L411
    L356:
        zzal r159 = this.zze;     // Catch: Throwable -> L411
        zzak(r159);     // Catch: Throwable -> L411
        r159.zzD(r94);     // Catch: Throwable -> L411
        goto L358
    L355:
        r87.zzs();     // Catch: Throwable -> L411
        goto L356
    L351:
        r87.zzw();     // Catch: Throwable -> L411
        goto L352
    L343:
        r87.zzv();     // Catch: Throwable -> L411
        goto L344
    L334:
        r87 = r131;
        r91 = r5;
        goto L335
    L202:
        int r160 = zzlk.zza(r131, "_se");     // Catch: Throwable -> L411
        if (r160 < 0) goto L205;
        r131.zzB(r160);     // Catch: Throwable -> L411
        zzaz().zzd().zzb("Session engagement user property is in the bundle without session ID. appId", zzey.zzn(r5.zza.zzy()));     // Catch: Throwable -> L411
    L411:
        th = move-exception;
        zzal r161 = this.zze;
        zzak(r161);
        r161.zzx();
        throw th;
    }

    private final boolean zzah() {
        zzaA().zzg();
        zzB();
        zzal r0 = this.zze;
        zzak(r0);
        if (r0.zzF() == true) goto L9;
        zzal r1 = this.zze;
        zzak(r1);
        if (TextUtils.isEmpty(r1.zzr()) == false) goto L11;
        return false;
    L11:
        return true;
    L9:
        return true;
    }

    private final boolean zzai(com.google.android.gms.internal.measurement.zzfr r10, com.google.android.gms.internal.measurement.zzfr r11) {
        Preconditions.checkArgument("_e".equals(r10.zzo()));
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfw r0 = zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r10.zzaE(), "_sc");
        String r2 = null;
        if (r0 != null) goto L5;
        String r1 = null;
    L6:
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfw r3 = zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r11.zzaE(), "_pc");
        if (r3 == null) goto L10;
        r2 = r3.zzh();
    L10:
        if (r2 != null) goto L12;
        return false;
    L12:
        if (r2.equals(r1) == false) goto L33;
        Preconditions.checkArgument("_e".equals(r10.zzo()));
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfw r4 = zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r10.zzaE(), "_et");
        if (r4 != null) goto L16;
        return true;
    L16:
        if (r4.zzw() == true) goto L18;
        return true;
    L18:
        if (r4.zzd() <= 0) goto L32;
        long r5 = r4.zzd();
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfw r6 = zzlk.zzB((com.google.android.gms.internal.measurement.zzfs) r11.zzaE(), "_et");
        if (r6 != null) goto L23;
    L25:
        zzak(this.zzi);
        zzlk.zzz(r11, "_et", Long.valueOf(r5));
        zzak(this.zzi);
        zzlk.zzz(r10, "_fr", 1L);
        return true;
    L23:
        if (r6.zzd() <= 0) goto L25;
        r5 = r5 + r6.zzd();
        goto L25
    L32:
        return true;
    L33:
        return false;
    L5:
        r1 = r0.zzh();
        goto L6
    }

    private static final boolean zzaj(zzp r1) {
        if (TextUtils.isEmpty(r1.zzb) == true) goto L5;
        return true;
    L5:
        if (TextUtils.isEmpty(r1.zzq) == false) goto L11;
        return false;
    L11:
        return true;
    }

    private static final zzkw zzak(zzkw r2) {
        if (r2 == null) goto L9;
        if (r2.zzY() == false) goto L7;
        return r2;
    L7:
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(r2.getClass())));
    L9:
        throw new IllegalStateException("Upload Component not created");
    }

    static /* bridge */ /* synthetic */ zzgi zzp(zzli r0) {
        return r0.zzn;
    }

    public static zzli zzt(Context r3) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r3.getApplicationContext());
        if (zzb != null) goto L15;
        monitor-enter(zzli.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzb != null) goto L9;
        zzb = new zzli((zzlj) Preconditions.checkNotNull(new zzlj(r3)), null);     // Catch: Throwable -> L11
    L9:
        monitor-exit(zzli.class);     // Catch: Throwable -> L11
    L15:
        return zzb;
    }

    static /* bridge */ /* synthetic */ void zzy(zzli r3, zzlj r4) {
        r3.zzaA().zzg();
        r3.zzm = new zzfq(r3);
        zzal r5 = new zzal(r3);
        r5.zzX();
        r3.zze = r5;
        r3.zzg().zzq((zzae) Preconditions.checkNotNull(r3.zzc));
        zzkd r6 = new zzkd(r3);
        r6.zzX();
        r3.zzk = r6;
        zzz r7 = new zzz(r3);
        r7.zzX();
        r3.zzh = r7;
        zzis r8 = new zzis(r3);
        r8.zzX();
        r3.zzj = r8;
        zzku r9 = new zzku(r3);
        r9.zzX();
        r3.zzg = r9;
        r3.zzf = new zzfg(r3);
        if (r3.zzr == r3.zzs) goto L5;
        r3.zzaz().zzd().zzc("Not all upload components initialized", Integer.valueOf(r3.zzr), Integer.valueOf(r3.zzs));
    L5:
        r3.zzo = true;
    }

    @VisibleForTesting
    @WorkerThread
    final void zzA() {
        zzaA().zzg();
        zzB();
        if (this.zzp == true) goto L42;
        this.zzp = true;
        if (zzY() == false) goto L48;
        FileChannel r1 = this.zzx;
        zzaA().zzg();
        int r6 = 0;
        if (r1 != null) goto L9;
    L21:
        zzaz().zzd().zza("Bad channel to read from");
    L22:
        int r2 = this.zzn.zzh().zzi();
        zzaA().zzg();
        if (r6 <= r2) goto L27;
        zzew r0 = zzaz().zzd();
        Integer r3 = Integer.valueOf(r6);
        Integer r4 = Integer.valueOf(r2);
        String r5 = "Panic: can't downgrade version. Previous, current version";
    L25:
        r0.zzc(r5, r3, r4);
        return;
    L27:
        if (r6 >= r2) goto L49;
        FileChannel r7 = this.zzx;
        zzaA().zzg();
        if (r7 != null) goto L31;
    L40:
        zzaz().zzd().zza("Bad channel to read from");
    L41:
        r0 = zzaz().zzd();
        r3 = Integer.valueOf(r6);
        r4 = Integer.valueOf(r2);
        r5 = "Storage version upgrade failed. Previous, current version";
        goto L25
    L31:
        if (r7.isOpen() == false) goto L40;
        ByteBuffer r8 = ByteBuffer.allocate(4);
        r8.putInt(r2);
        r8.flip();
        r7.truncate(0);     // Catch: IOException -> L38
        r7.write(r8);     // Catch: IOException -> L38
        r7.force(true);     // Catch: IOException -> L38
        if (r7.size() == 4) goto L37;
        zzaz().zzd().zzb("Error writing to channel. Bytes written", Long.valueOf(r7.size()));     // Catch: IOException -> L38
    L37:
        r0 = zzaz().zzj();
        r3 = Integer.valueOf(r6);
        r4 = Integer.valueOf(r2);
        r5 = "Storage version upgraded. Previous, current version";
    L38:
        e = move-exception;
        zzaz().zzd().zzb("Failed to write to channel", e);
        goto L41
    L49:
        return;
    L9:
        if (r1.isOpen() == false) goto L21;
        ByteBuffer r9 = ByteBuffer.allocate(4);
        r1.position(0);     // Catch: IOException -> L19
        int r10 = r1.read(r9);     // Catch: IOException -> L19
        if (r10 != 4) goto L15;
        r9.flip();     // Catch: IOException -> L19
        r6 = r9.getInt();     // Catch: IOException -> L19
    L43:
        goto L22
    L15:
        if (r10 == (-1)) goto L43;
        zzaz().zzk().zzb("Unexpected data length. Bytes read", Integer.valueOf(r10));     // Catch: IOException -> L19
    L19:
        e = move-exception;
        zzaz().zzd().zzb("Failed to read from channel", e);
        goto L22
    L48:
        return;
    }

    final void zzB() {
        if (this.zzo == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("UploadController is not initialized");
    }

    @WorkerThread
    final void zzC(zzg r13) {
        zzaA().zzg();
        if (TextUtils.isEmpty(r13.zzy()) == true) goto L5;
    L9:
        zzkx r0 = this.zzl;
        Uri.Builder r1 = new Uri.Builder();
        String r2 = r13.zzy();
        if (TextUtils.isEmpty(r2) == false) goto L12;
        r2 = r13.zzr();
    L12:
        a r4 = null;
        Uri.Builder r3 = r1.scheme((String) zzel.zzd.zza(null)).encodedAuthority((String) zzel.zze.zza(null)).path("config/app/".concat(String.valueOf(r2))).appendQueryParameter("platform", "android");
        r0.zzs.zzf().zzh();
        r3.appendQueryParameter("gmp_version", String.valueOf(61000)).appendQueryParameter("runtime_version", "0");
        zzpg.zzc();
        if (r0.zzs.zzf().zzs(r13.zzt(), zzel.zzaA) == true) goto L15;
        r1.appendQueryParameter("app_instance_id", r13.zzu());
    L15:
        String r5 = r1.build().toString();
        String r7 = (String) Preconditions.checkNotNull(r13.zzt());     // Catch: MalformedURLException -> L33
        URL r8 = new URL(r5);     // Catch: MalformedURLException -> L33
        zzaz().zzj().zzb("Fetching remote configuration", r7);     // Catch: MalformedURLException -> L33
        zzfz r6 = this.zzc;     // Catch: MalformedURLException -> L33
        zzak(r6);     // Catch: MalformedURLException -> L33
        com.google.android.gms.internal.measurement.zzfe r9 = r6.zze(r7);     // Catch: MalformedURLException -> L33
        zzfz r10 = this.zzc;     // Catch: MalformedURLException -> L33
        zzak(r10);     // Catch: MalformedURLException -> L33
        String r11 = r10.zzh(r7);     // Catch: MalformedURLException -> L33
        if (r9 != null) goto L19;
    L30:
        a r12 = r4;
    L31:
        this.zzt = true;     // Catch: MalformedURLException -> L33
        zzfe r14 = this.zzd;     // Catch: MalformedURLException -> L33
        zzak(r14);     // Catch: MalformedURLException -> L33
        zzla r15 = new zzla(this);     // Catch: MalformedURLException -> L33
        r14.zzg();     // Catch: MalformedURLException -> L33
        r14.zzW();     // Catch: MalformedURLException -> L33
        Preconditions.checkNotNull(r8);     // Catch: MalformedURLException -> L33
        Preconditions.checkNotNull(r15);     // Catch: MalformedURLException -> L33
        r14.zzs.zzaA().zzo(new zzfd(r14, r7, r8, null, r12, r15));     // Catch: MalformedURLException -> L33
        return;
    L19:
        if (TextUtils.isEmpty(r11) == true) goto L21;
        a r16 = new a();     // Catch: MalformedURLException -> L33
        r16.put("If-Modified-Since", r11);     // Catch: MalformedURLException -> L33
    L22:
        zzpg.zzc();     // Catch: MalformedURLException -> L33
        if (zzg().zzs(null, zzel.zzaM) == false) goto L29;
        zzfz r17 = this.zzc;     // Catch: MalformedURLException -> L33
        zzak(r17);     // Catch: MalformedURLException -> L33
        String r18 = r17.zzf(r7);     // Catch: MalformedURLException -> L33
        if (TextUtils.isEmpty(r18) == true) goto L29;
        if (r16 != null) goto L28;
        r16 = new a();     // Catch: MalformedURLException -> L33
    L28:
        r4 = r16;
        r4.put("If-None-Match", r18);     // Catch: MalformedURLException -> L33
    L29:
        r12 = r16;
        goto L31
    L21:
        r16 = null;
    L33:
        zzaz().zzd().zzc("Failed to parse config URL. Not fetching. appId", zzey.zzn(r13.zzt()), r5);
        return;
    L5:
        if (TextUtils.isEmpty(r13.zzr()) == false) goto L9;
        zzH((String) Preconditions.checkNotNull(r13.zzt()), MaxErrorCodes.NO_FILL, null, null, null);
    }

    @WorkerThread
    final void zzD(zzav r19, zzp r20) {
        Preconditions.checkNotNull(r20);
        Preconditions.checkNotEmpty(r20.zza);
        zzaA().zzg();
        zzB();
        String r2 = r20.zza;
        zzav r3 = r19;
        long r10 = r3.zzd;
        zzpm.zzc();
        zziu r6 = null;
        if (zzg().zzs(null, zzel.zzat) == false) goto L13;
        zzez r4 = zzez.zzb(r19);
        zzaA().zzg();
        if (this.zzD == null) goto L12;
        String r5 = this.zzE;
        if (r5 == null) goto L12;
        if (r5.equals(r2) == false) goto L12;
        r6 = this.zzD;
    L12:
        zzlp.zzK(r6, r4.zzd, false);
        r3 = r4.zza();
    L13:
        zzak(this.zzi);
        if (zzlk.zzA(r3, r20) == true) goto L17;
        return;
    L17:
        if (r20.zzh == true) goto L20;
        zzd(r20);
        return;
    L20:
        List r7 = r20.zzt;
        if (r7 != null) goto L23;
        zzav r12 = r3;
    L28:
        zzal r8 = this.zze;
        zzak(r8);
        r8.zzw();
        zzal r9 = this.zze;     // Catch: Throwable -> L84
        zzak(r9);     // Catch: Throwable -> L84
        Preconditions.checkNotEmpty(r2);     // Catch: Throwable -> L84
        r9.zzg();     // Catch: Throwable -> L84
        r9.zzW();     // Catch: Throwable -> L84
        if (r10 >= 0) goto L32;
        r9.zzs.zzaz().zzk().zzc("Invalid time querying timed out conditional properties", zzey.zzn(r2), Long.valueOf(r10));     // Catch: Throwable -> L84
        List r11 = Collections.emptyList();     // Catch: Throwable -> L84
    L33:
        Iterator r13 = r11.iterator();     // Catch: Throwable -> L84
    L35:
        if (r13.hasNext() == false) goto L42;
        zzab r14 = (zzab) r13.next();     // Catch: Throwable -> L84
        if (r14 == null) goto L35;
        zzaz().zzj().zzd("User property timed out", r14.zza, this.zzn.zzj().zzf(r14.zzc.zzb), r14.zzc.zza());     // Catch: Throwable -> L84
        zzav r15 = r14.zzg;     // Catch: Throwable -> L84
        if (r15 == null) goto L41;
        zzX(new zzav(r15, r10), r20);     // Catch: Throwable -> L84
    L41:
        zzal r16 = this.zze;     // Catch: Throwable -> L84
        zzak(r16);     // Catch: Throwable -> L84
        r16.zza(r2, r14.zzc.zzb);     // Catch: Throwable -> L84
        goto L35
    L42:
        zzal r17 = this.zze;     // Catch: Throwable -> L84
        zzak(r17);     // Catch: Throwable -> L84
        Preconditions.checkNotEmpty(r2);     // Catch: Throwable -> L84
        r17.zzg();     // Catch: Throwable -> L84
        r17.zzW();     // Catch: Throwable -> L84
        if (r10 >= 0) goto L45;
        r17.zzs.zzaz().zzk().zzc("Invalid time querying expired conditional properties", zzey.zzn(r2), Long.valueOf(r10));     // Catch: Throwable -> L84
        List r18 = Collections.emptyList();     // Catch: Throwable -> L84
    L46:
        ArrayList r21 = new ArrayList(r18.size());     // Catch: Throwable -> L84
        Iterator r22 = r18.iterator();     // Catch: Throwable -> L84
    L48:
        if (r22.hasNext() == false) goto L55;
        zzab r23 = (zzab) r22.next();     // Catch: Throwable -> L84
        if (r23 == null) goto L48;
        zzaz().zzj().zzd("User property expired", r23.zza, this.zzn.zzj().zzf(r23.zzc.zzb), r23.zzc.zza());     // Catch: Throwable -> L84
        zzal r24 = this.zze;     // Catch: Throwable -> L84
        zzak(r24);     // Catch: Throwable -> L84
        r24.zzA(r2, r23.zzc.zzb);     // Catch: Throwable -> L84
        zzav r25 = r23.zzk;     // Catch: Throwable -> L84
        if (r25 == null) goto L54;
        r21.add(r25);     // Catch: Throwable -> L84
    L54:
        zzal r26 = this.zze;     // Catch: Throwable -> L84
        zzak(r26);     // Catch: Throwable -> L84
        r26.zza(r2, r23.zzc.zzb);     // Catch: Throwable -> L84
        goto L48
    L55:
        Iterator r27 = r21.iterator();     // Catch: Throwable -> L84
    L57:
        if (r27.hasNext() == false) goto L59;
        zzX(new zzav((zzav) r27.next(), r10), r20);     // Catch: Throwable -> L84
        goto L57
    L59:
        zzal r28 = this.zze;     // Catch: Throwable -> L84
        zzak(r28);     // Catch: Throwable -> L84
        String r29 = r12.zza;     // Catch: Throwable -> L84
        Preconditions.checkNotEmpty(r2);     // Catch: Throwable -> L84
        Preconditions.checkNotEmpty(r29);     // Catch: Throwable -> L84
        r28.zzg();     // Catch: Throwable -> L84
        r28.zzW();     // Catch: Throwable -> L84
        if (r10 >= 0) goto L62;
        r28.zzs.zzaz().zzk().zzd("Invalid time querying triggered conditional properties", zzey.zzn(r2), r28.zzs.zzj().zzd(r29), Long.valueOf(r10));     // Catch: Throwable -> L84
        List r30 = Collections.emptyList();     // Catch: Throwable -> L84
    L63:
        ArrayList r110 = new ArrayList(r30.size());     // Catch: Throwable -> L84
        Iterator r31 = r30.iterator();     // Catch: Throwable -> L84
    L65:
        if (r31.hasNext() == false) goto L77;
        zzab r111 = (zzab) r31.next();     // Catch: Throwable -> L84
        if (r111 == null) goto L65;
        zzll r32 = r111.zzc;     // Catch: Throwable -> L84
        zzln r112 = new zzln((String) Preconditions.checkNotNull(r111.zza), r111.zzb, r32.zzb, r10, Preconditions.checkNotNull(r32.zza()));     // Catch: Throwable -> L84
        zzal r33 = this.zze;     // Catch: Throwable -> L84
        zzak(r33);     // Catch: Throwable -> L84
        if (r33.zzL(r112) == false) goto L72;
        zzew r34 = zzaz().zzj();     // Catch: Throwable -> L84
        String r35 = "User property triggered";
        Object r36 = r111.zza;     // Catch: Throwable -> L84
        String r37 = this.zzn.zzj().zzf(r112.zzc);     // Catch: Throwable -> L84
        Object r38 = r112.zze;     // Catch: Throwable -> L84
    L71:
        r34.zzd(r35, r36, r37, r38);     // Catch: Throwable -> L84
        zzav r39 = r111.zzi;     // Catch: Throwable -> L84
        if (r39 == null) goto L76;
        r110.add(r39);     // Catch: Throwable -> L84
    L76:
        r111.zzc = new zzll(r112);     // Catch: Throwable -> L84
        r111.zze = true;     // Catch: Throwable -> L84
        zzal r40 = this.zze;     // Catch: Throwable -> L84
        zzak(r40);     // Catch: Throwable -> L84
        r40.zzK(r111);     // Catch: Throwable -> L84
        goto L65
    L72:
        r34 = zzaz().zzd();     // Catch: Throwable -> L84
        r35 = "Too many active user properties, ignoring";
        r36 = zzey.zzn(r111.zza);     // Catch: Throwable -> L84
        r37 = this.zzn.zzj().zzf(r112.zzc);     // Catch: Throwable -> L84
        r38 = r112.zze;     // Catch: Throwable -> L84
        goto L71
    L77:
        zzX(r12, r20);     // Catch: Throwable -> L84
        Iterator r41 = r110.iterator();     // Catch: Throwable -> L84
    L79:
        if (r41.hasNext() == false) goto L81;
        zzX(new zzav((zzav) r41.next(), r10), r20);     // Catch: Throwable -> L84
        goto L79
    L81:
        zzal r0 = this.zze;     // Catch: Throwable -> L84
        zzak(r0);     // Catch: Throwable -> L84
        r0.zzC();     // Catch: Throwable -> L84
        zzal r1 = this.zze;
        zzak(r1);
        r1.zzx();
        return;
    L62:
        r30 = r28.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{r2, r29, String.valueOf(r10)});     // Catch: Throwable -> L84
        goto L63
    L45:
        r18 = r17.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{r2, String.valueOf(r10)});     // Catch: Throwable -> L84
        goto L46
    L32:
        r11 = r9.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{r2, String.valueOf(r10)});     // Catch: Throwable -> L84
    L84:
        th = move-exception;
        zzal r42 = this.zze;
        zzak(r42);
        r42.zzx();
        throw th;
    L23:
        if (r7.contains(r3.zza) == false) goto L25;
        Bundle r43 = r3.zzb.zzc();
        r43.putLong("ga_safelisted", 1);
        r12 = new zzav(r3.zza, new zzat(r43), r3.zzc, r3.zzd);
        goto L28
    L25:
        zzaz().zzc().zzd("Dropping non-safelisted event. appId, event name, origin", r2, r3.zza, r3.zzc);
    }

    @WorkerThread
    final void zzE(zzav r35, String r36) {
        zzal r2 = this.zze;
        zzak(r2);
        zzg r15 = r2.zzj(r36);
        if (r15 != null) goto L5;
    L18:
        zzaz().zzc().zzb("No app data available; dropping event", r36);
        return;
    L5:
        if (TextUtils.isEmpty(r15.zzw()) == true) goto L18;
        Boolean r3 = zzac(r15);
        if (r3 != null) goto L13;
        if ("_ui".equals(r35.zza) == true) goto L16;
        zzaz().zzk().zzb("Could not find package. appId", zzey.zzn(r36));
    L16:
        zzF(r35, new zzp(r36, r15.zzy(), r15.zzw(), r15.zzb(), r15.zzv(), r15.zzm(), r15.zzj(), null, r15.zzaj(), false, r15.zzx(), r15.zza(), 0, 0, r15.zzai(), false, r15.zzr(), r15.zzq(), r15.zzk(), r15.zzC(), null, zzh(r36).zzh(), "", null));
        return;
    L13:
        if (r3.booleanValue() == true) goto L16;
        zzaz().zzd().zzb("App version does not match; dropping event. appId", zzey.zzn(r36));
    }

    @WorkerThread
    final void zzF(zzav r9, zzp r10) {
        Preconditions.checkNotEmpty(r10.zza);
        zzez r11 = zzez.zzb(r9);
        zzlp r0 = zzv();
        Bundle r1 = r11.zzd;
        zzal r2 = this.zze;
        zzak(r2);
        r0.zzL(r1, r2.zzi(r10.zza));
        zzv().zzM(r11, zzg().zzd(r10.zza));
        zzav r12 = r11.zza();
        if ("_cmp".equals(r12.zza) == true) goto L6;
    L10:
        zzD(r12, r10);
        return;
    L6:
        if ("referrer API v2".equals(r12.zzb.zzg("_cis")) == false) goto L10;
        String r6 = r12.zzb.zzg("gclid");
        if (TextUtils.isEmpty(r6) == true) goto L10;
        zzV(new zzll("_lgclid", r12.zzd, r6, "auto"), r10);
        goto L10
    }

    final void zzG() {
        this.zzs++;
    }

    @VisibleForTesting
    @WorkerThread
    final void zzH(String r9, int r10, Throwable r11, byte[] r12, Map r13) {
        zzaA().zzg();
        zzB();
        Preconditions.checkNotEmpty(r9);
        if (r12 == null) goto L80;
    L5:
        zzew r1 = zzaz().zzj();     // Catch: Throwable -> L75
        Integer r2 = Integer.valueOf(r12.length);     // Catch: Throwable -> L75
        r1.zzb("onConfigFetched. Response size", r2);     // Catch: Throwable -> L75
        zzal r3 = this.zze;     // Catch: Throwable -> L75
        zzak(r3);     // Catch: Throwable -> L75
        r3.zzw();     // Catch: Throwable -> L75
        zzal r4 = this.zze;     // Catch: Throwable -> L72
        zzak(r4);     // Catch: Throwable -> L72
        zzg r5 = r4.zzj(r9);     // Catch: Throwable -> L72
        if (r10 != 200) goto L9;
    L12:
        if (r11 != null) goto L14;
        boolean r6 = true;
    L15:
        if (r5 != null) goto L18;
        zzaz().zzk().zzb("App does not exist in onConfigFetched. appId", zzey.zzn(r9));     // Catch: Throwable -> L72
    L70:
        zzal r14 = this.zze;     // Catch: Throwable -> L72
        zzak(r14);     // Catch: Throwable -> L72
        r14.zzC();     // Catch: Throwable -> L72
        zzal r15 = this.zze;     // Catch: Throwable -> L75
        zzak(r15);     // Catch: Throwable -> L75
    L52:
        r15.zzx();     // Catch: Throwable -> L75
        this.zzt = false;
        zzad();
        return;
    L18:
        if (r6 == true) goto L28;
        if (r10 == 404) goto L28;
        r5.zzV(zzaw().currentTimeMillis());     // Catch: Throwable -> L72
        zzal r16 = this.zze;     // Catch: Throwable -> L72
        zzak(r16);     // Catch: Throwable -> L72
        r16.zzD(r5);     // Catch: Throwable -> L72
        zzaz().zzj().zzc("Fetching config failed. code, error", Integer.valueOf(r10), r11);     // Catch: Throwable -> L72
        zzfz r17 = this.zzc;     // Catch: Throwable -> L72
        zzak(r17);     // Catch: Throwable -> L72
        r17.zzl(r9);     // Catch: Throwable -> L72
        this.zzk.zzd.zzb(zzaw().currentTimeMillis());     // Catch: Throwable -> L72
        if (r10 != 503) goto L24;
    L25:
        this.zzk.zzb.zzb(zzaw().currentTimeMillis());     // Catch: Throwable -> L72
    L26:
        zzaf();     // Catch: Throwable -> L72
        goto L70
    L24:
        if (r10 != 429) goto L26;
    L28:
        if (r13 == null) goto L30;
        List r7 = (List) r13.get("Last-Modified");     // Catch: Throwable -> L72
    L31:
        if (r7 != null) goto L33;
    L35:
        String r8 = null;
    L36:
        zzpg.zzc();     // Catch: Throwable -> L72
        if (zzg().zzs(null, zzel.zzaM) == false) goto L45;
        if (r13 == null) goto L40;
        List r18 = (List) r13.get("ETag");     // Catch: Throwable -> L72
    L41:
        if (r18 == null) goto L45;
        if (r18.isEmpty() == true) goto L45;
        String r19 = (String) r18.get(0);     // Catch: Throwable -> L72
    L46:
        if (r10 == 404) goto L55;
        if (r10 == 304) goto L55;
        zzfz r110 = this.zzc;     // Catch: Throwable -> L72
        zzak(r110);     // Catch: Throwable -> L72
        if (r110.zzt(r9, r12, r8, r19) == true) goto L61;
        r15 = this.zze;     // Catch: Throwable -> L75
        zzak(r15);     // Catch: Throwable -> L75
    L61:
        r5.zzM(zzaw().currentTimeMillis());     // Catch: Throwable -> L72
        zzal r111 = this.zze;     // Catch: Throwable -> L72
        zzak(r111);     // Catch: Throwable -> L72
        r111.zzD(r5);     // Catch: Throwable -> L72
        if (r10 != 404) goto L64;
        zzaz().zzl().zzb("Config not found. Using empty config. appId", r9);     // Catch: Throwable -> L72
    L65:
        zzfe r20 = this.zzd;     // Catch: Throwable -> L72
        zzak(r20);     // Catch: Throwable -> L72
        if (r20.zza() == false) goto L26;
        if (zzah() == false) goto L26;
        zzW();     // Catch: Throwable -> L72
        goto L70
    L64:
        zzaz().zzj().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(r10), r2);     // Catch: Throwable -> L72
    L55:
        zzfz r112 = this.zzc;     // Catch: Throwable -> L72
        zzak(r112);     // Catch: Throwable -> L72
        if (r112.zze(r9) != null) goto L61;
        zzfz r113 = this.zzc;     // Catch: Throwable -> L72
        zzak(r113);     // Catch: Throwable -> L72
        if (r113.zzt(r9, null, null, null) == true) goto L61;
        r15 = this.zze;     // Catch: Throwable -> L75
        zzak(r15);     // Catch: Throwable -> L75
        goto L52
    L40:
        r18 = null;
    L45:
        r19 = null;
        goto L46
    L33:
        if (r7.isEmpty() == true) goto L35;
        r8 = (String) r7.get(0);     // Catch: Throwable -> L72
        goto L36
    L30:
        r7 = null;
    L14:
        r6 = false;
        goto L15
    L9:
        if (r10 == 204) goto L12;
        if (r10 != 304) goto L14;
        r10 = 304;
    L72:
        th = move-exception;
        zzal r114 = this.zze;     // Catch: Throwable -> L75
        zzak(r114);     // Catch: Throwable -> L75
        r114.zzx();     // Catch: Throwable -> L75
        throw th;     // Catch: Throwable -> L75
    L75:
        th = move-exception;
        this.zzt = false;
        zzad();
        throw th;
    L80:
        r12 = new byte[0];     // Catch: Throwable -> L75
        goto L5
    }

    final void zzI(boolean r1) {
        zzaf();
    }

    @VisibleForTesting
    @WorkerThread
    final void zzJ(int r9, Throwable r10, byte[] r11, String r12) {
        zzaA().zzg();
        zzB();
        if (r11 == null) goto L59;
    L5:
        List r0 = (List) Preconditions.checkNotNull(this.zzy);     // Catch: Throwable -> L53
        this.zzy = null;     // Catch: Throwable -> L53
        if (r9 == 200) goto L10;
        if (r9 != 204) goto L45;
        r9 = MaxErrorCodes.NO_FILL;
    L45:
        zzaz().zzj().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(r9), r10);     // Catch: Throwable -> L53
        this.zzk.zzd.zzb(zzaw().currentTimeMillis());     // Catch: Throwable -> L53
        if (r9 != 503) goto L48;
    L49:
        this.zzk.zzb.zzb(zzaw().currentTimeMillis());     // Catch: Throwable -> L53
    L50:
        zzal r13 = this.zze;     // Catch: Throwable -> L53
        zzak(r13);     // Catch: Throwable -> L53
        r13.zzy(r0);     // Catch: Throwable -> L53
        zzaf();     // Catch: Throwable -> L53
    L51:
        this.zzu = false;
        zzad();
        return;
    L48:
        if (r9 != 429) goto L50;
    L10:
        if (r10 != null) goto L45;
        this.zzk.zzc.zzb(zzaw().currentTimeMillis());     // Catch: SQLiteException -> L43 Throwable -> L53
        this.zzk.zzd.zzb(0);     // Catch: SQLiteException -> L43 Throwable -> L53
        zzaf();     // Catch: SQLiteException -> L43 Throwable -> L53
        zzaz().zzj().zzc("Successful upload. Got network response. code, size", Integer.valueOf(r9), Integer.valueOf(r11.length));     // Catch: SQLiteException -> L43 Throwable -> L53
        zzal r14 = this.zze;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzak(r14);     // Catch: SQLiteException -> L43 Throwable -> L53
        r14.zzw();     // Catch: SQLiteException -> L43 Throwable -> L53
        Iterator r15 = r0.iterator();     // Catch: Throwable -> L40
    L14:
        if (r15.hasNext() == false) goto L32;
        Long r16 = (Long) r15.next();     // Catch: Throwable -> L40
        zzal r17 = this.zze;     // Catch: SQLiteException -> L25 Throwable -> L40
        zzak(r17);     // Catch: SQLiteException -> L25 Throwable -> L40
        long r4 = r16.longValue();     // Catch: SQLiteException -> L25 Throwable -> L40
        r17.zzg();     // Catch: SQLiteException -> L25 Throwable -> L40
        r17.zzW();     // Catch: SQLiteException -> L25 Throwable -> L40
    L22:
        e = move-exception;
        r17.zzs.zzaz().zzd().zzb("Failed to delete a bundle in a queue table", e);     // Catch: SQLiteException -> L25 Throwable -> L40
        throw e;     // Catch: SQLiteException -> L25 Throwable -> L40
    L18:
        if (r17.zzh().delete("queue", "rowid=?", new String[]{String.valueOf(r4)}) == 1) goto L14;
        throw new SQLiteException("Deleted fewer rows from queue than expected");     // Catch: SQLiteException -> L22 Throwable -> L40
    L25:
        e = move-exception;
        List r1 = this.zzz;     // Catch: Throwable -> L40
        if (r1 == null) goto L31;
        if (r1.contains(r16) == true) goto L14;
    L31:
        throw e;     // Catch: Throwable -> L40
    L32:
        zzal r18 = this.zze;     // Catch: Throwable -> L40
        zzak(r18);     // Catch: Throwable -> L40
        r18.zzC();     // Catch: Throwable -> L40
        zzal r19 = this.zze;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzak(r19);     // Catch: SQLiteException -> L43 Throwable -> L53
        r19.zzx();     // Catch: SQLiteException -> L43 Throwable -> L53
        this.zzz = null;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzfe r20 = this.zzd;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzak(r20);     // Catch: SQLiteException -> L43 Throwable -> L53
        if (r20.zza() == true) goto L36;
    L38:
        this.zzA = -1;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzaf();     // Catch: SQLiteException -> L43 Throwable -> L53
    L39:
        this.zza = 0;     // Catch: SQLiteException -> L43 Throwable -> L53
        goto L51
    L36:
        if (zzah() == false) goto L38;
        zzW();     // Catch: SQLiteException -> L43 Throwable -> L53
    L40:
        th = move-exception;
        zzal r110 = this.zze;     // Catch: SQLiteException -> L43 Throwable -> L53
        zzak(r110);     // Catch: SQLiteException -> L43 Throwable -> L53
        r110.zzx();     // Catch: SQLiteException -> L43 Throwable -> L53
        throw th;     // Catch: SQLiteException -> L43 Throwable -> L53
    L43:
        e = move-exception;
        zzaz().zzd().zzb("Database error while trying to delete uploaded bundles", e);     // Catch: Throwable -> L53
        this.zza = zzaw().elapsedRealtime();     // Catch: Throwable -> L53
        zzaz().zzj().zzb("Disable upload, time", Long.valueOf(this.zza));     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        this.zzu = false;
        zzad();
        throw th;
    L59:
        r11 = new byte[0];     // Catch: Throwable -> L53
        goto L5
    }

    @WorkerThread
    final void zzK(zzp r24) {
        zzaA().zzg();
        zzB();
        Preconditions.checkNotNull(r24);
        Preconditions.checkNotEmpty(r24.zza);
        if (zzaj(r24) == false) goto L181;
        zzal r8 = this.zze;
        zzak(r8);
        zzg r9 = r8.zzj(r24.zza);
        if (r9 == null) goto L12;
        if (TextUtils.isEmpty(r9.zzy()) == false) goto L12;
        if (TextUtils.isEmpty(r24.zzb) == true) goto L12;
        r9.zzM(0);
        zzal r11 = this.zze;
        zzak(r11);
        r11.zzD(r9);
        zzfz r10 = this.zzc;
        zzak(r10);
        r10.zzm(r24.zza);
    L12:
        if (r24.zzh == true) goto L15;
        zzd(r24);
        return;
    L15:
        long r12 = r24.zzm;
        if (r12 != 0) goto L18;
        r12 = zzaw().currentTimeMillis();
    L18:
        this.zzn.zzg().zzd();
        int r13 = r24.zzn;
        if (r13 == 0) goto L22;
        if (r13 == 1) goto L22;
        zzaz().zzk().zzc("Incorrect app type, assuming installed app. appId, appType", zzey.zzn(r24.zza), Integer.valueOf(r13));
        r13 = 0;
    L22:
        zzal r14 = this.zze;
        zzak(r14);
        r14.zzw();
        zzal r15 = this.zze;     // Catch: Throwable -> L178
        zzak(r15);     // Catch: Throwable -> L178
        zzln r16 = r15.zzp(r24.zza, "_npa");     // Catch: Throwable -> L178
        if (r16 == null) goto L30;
        if ("auto".equals(r16.zzb) == true) goto L30;
        String r21 = "_sysu";
        String r22 = "_sys";
        int r4 = 1;
    L43:
        zzal r17 = this.zze;     // Catch: Throwable -> L178
        zzak(r17);     // Catch: Throwable -> L178
        zzg r18 = r17.zzj((String) Preconditions.checkNotNull(r24.zza));     // Catch: Throwable -> L178
        if (r18 != null) goto L46;
    L55:
        if (r18 != null) goto L57;
        String r3 = "com.android.vending";
    L74:
        zzd(r24);     // Catch: Throwable -> L178
        if (r13 != 0) goto L77;
        zzal r0 = this.zze;     // Catch: Throwable -> L178
        zzak(r0);     // Catch: Throwable -> L178
        zzar r1 = r0.zzn(r24.zza, "_f");     // Catch: Throwable -> L178
        boolean r19 = false;
    L78:
        if (r1 != null) goto L173;
        long r20 = ((r12 / 3600000) + 1) * 3600000;
        if (r19 == true) goto L167;
        long r110 = r12;
        zzV(new zzll("_fot", r110, Long.valueOf(r20), "auto"), r24);     // Catch: Throwable -> L178
        zzaA().zzg();     // Catch: Throwable -> L178
        zzfq r111 = (zzfq) Preconditions.checkNotNull(this.zzm);     // Catch: Throwable -> L178
        String r2 = r24.zza;     // Catch: Throwable -> L178
        if (r2 != null) goto L85;
    L118:
        zzew r5 = r111.zza.zzaz().zzm();     // Catch: Throwable -> L178
        String r6 = "Install Referrer Reporter was called with invalid app package name";
    L90:
        r5.zza(r6);     // Catch: Throwable -> L178
    L119:
        zzaA().zzg();     // Catch: Throwable -> L178
        zzB();     // Catch: Throwable -> L178
        Bundle r7 = new Bundle();     // Catch: Throwable -> L178
        r7.putLong("_c", 1);     // Catch: Throwable -> L178
        r7.putLong("_r", 1);     // Catch: Throwable -> L178
        r7.putLong("_uwa", 0);     // Catch: Throwable -> L178
        r7.putLong("_pfo", 0);     // Catch: Throwable -> L178
        String r112 = r22;
        r7.putLong(r112, 0);     // Catch: Throwable -> L178
        String r113 = r21;
        r7.putLong(r113, 0);     // Catch: Throwable -> L178
        r7.putLong("_et", 1);     // Catch: Throwable -> L178
        if (r24.zzp == false) goto L122;
        r7.putLong("_dac", 1);     // Catch: Throwable -> L178
    L122:
        String r23 = (String) Preconditions.checkNotNull(r24.zza);     // Catch: Throwable -> L178
        zzal r25 = this.zze;     // Catch: Throwable -> L178
        zzak(r25);     // Catch: Throwable -> L178
        Preconditions.checkNotEmpty(r23);     // Catch: Throwable -> L178
        r25.zzg();     // Catch: Throwable -> L178
        r25.zzW();     // Catch: Throwable -> L178
        long r26 = r25.zzc(r23, "first_open_count");     // Catch: Throwable -> L178
        if (this.zzn.zzav().getPackageManager() != null) goto L186;
        zzaz().zzd().zzb("PackageManager is null, first open report might be inaccurate. appId", zzey.zzn(r23));     // Catch: Throwable -> L178
        String r27 = "_pfo";
    L164:
        if (r26 < 0) goto L166;
        r7.putLong(r27, r26);     // Catch: Throwable -> L178
    L166:
        zzF(new zzav("_f", new zzat(r7), "auto", r12), r24);     // Catch: Throwable -> L178
    L175:
        zzal r28 = this.zze;     // Catch: Throwable -> L178
        zzak(r28);     // Catch: Throwable -> L178
        r28.zzC();     // Catch: Throwable -> L178
        zzal r29 = this.zze;
        zzak(r29);
        r29.zzx();
        return;
    L186:
        PackageInfo r30 = Wrappers.packageManager(this.zzn.zzav()).getPackageInfo(r23, 0);     // Catch: PackageManager.NameNotFoundException -> L129 Throwable -> L178
    L131:
        if (r30 == null) goto L151;
        long r114 = r30.firstInstallTime;     // Catch: Throwable -> L178
        r27 = "_pfo";
        if (r114 != 0) goto L135;
        String r31 = r113;
    L182:
        ApplicationInfo r32 = Wrappers.packageManager(this.zzn.zzav()).getApplicationInfo(r23, 0);     // Catch: PackageManager.NameNotFoundException -> L154 Throwable -> L178
    L156:
        if (r32 == null) goto L164;
        if ((r32.flags & 1) == 0) goto L161;
        r7.putLong(r112, 1);     // Catch: Throwable -> L178
    L161:
        if ((r32.flags & TJ.FLAG_FORCESSE3) == 0) goto L164;
        r7.putLong(r31, 1);     // Catch: Throwable -> L178
        goto L164
    L154:
        e = move-exception;
        zzaz().zzd().zzc("Application info is null, first open report might be inaccurate. appId", zzey.zzn(r23), e);     // Catch: Throwable -> L178
        r32 = null;
        goto L156
    L135:
        if (r114 != r30.lastUpdateTime) goto L137;
        boolean r33 = true;
    L145:
        if (true == r33) goto L147;
        long r115 = 0;
    L148:
        r31 = r113;
        long r116 = r12;
        zzV(new zzll("_fi", r116, Long.valueOf(r115), "auto"), r24);     // Catch: Throwable -> L178
        goto L182
    L147:
        r115 = 1;
        goto L148
    L137:
        if (zzg().zzs(null, zzel.zzac) == true) goto L139;
        r7.putLong("_uwa", 1);     // Catch: Throwable -> L178
    L141:
        r33 = false;
        goto L145
    L139:
        if (r26 != 0) goto L141;
        r7.putLong("_uwa", 1);     // Catch: Throwable -> L178
        r33 = false;
        r26 = 0;
        goto L145
    L151:
        r27 = "_pfo";
        r31 = r113;
        goto L182
    L129:
        e = move-exception;
        zzaz().zzd().zzc("Package info is null, first open report might be inaccurate. appId", zzey.zzn(r23), e);     // Catch: Throwable -> L178
        r30 = null;
        goto L131
    L85:
        if (r2.isEmpty() == true) goto L118;
        r111.zza.zzaA().zzg();     // Catch: Throwable -> L178
        if (r111.zza() == true) goto L91;
        r5 = r111.zza.zzaz().zzi();     // Catch: Throwable -> L178
        r6 = "Install Referrer Reporter is not available";
        goto L90
    L91:
        zzfp r117 = new zzfp(r111, r2);     // Catch: Throwable -> L178
        r111.zza.zzaA().zzg();     // Catch: Throwable -> L178
        Intent r34 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");     // Catch: Throwable -> L178
        r34.setComponent(new ComponentName(r3, "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));     // Catch: Throwable -> L178
        PackageManager r118 = r111.zza.zzav().getPackageManager();     // Catch: Throwable -> L178
        if (r118 != null) goto L94;
        r5 = r111.zza.zzaz().zzm();     // Catch: Throwable -> L178
        r6 = "Failed to obtain Package Manager to verify binding conditions for Install Referrer";
        goto L90
    L94:
        List<ResolveInfo> r119 = r118.queryIntentServices(r34, 0);     // Catch: Throwable -> L178
        if (r119 != null) goto L97;
    L117:
        r5 = r111.zza.zzaz().zzi();     // Catch: Throwable -> L178
        r6 = "Play Service for fetching Install Referrer is unavailable on device";
        goto L90
    L97:
        if (r119.isEmpty() == true) goto L117;
        ServiceInfo r120 = r119.get(0).serviceInfo;     // Catch: Throwable -> L178
        if (r120 == null) goto L119;
        String r121 = r120.packageName;     // Catch: Throwable -> L178
        if (r120.name != null) goto L103;
    L116:
        r5 = r111.zza.zzaz().zzk();     // Catch: Throwable -> L178
        r6 = "Play Store version 8.3.73 or higher required for Install Referrer";
        goto L90
    L103:
        if (r3.equals(r121) == false) goto L116;
        if (r111.zza() == false) goto L116;
        Intent r35 = new Intent(r34);     // Catch: Throwable -> L178
        boolean r36 = ConnectionTracker.getInstance().bindService(r111.zza.zzav(), r35, r117, 1);     // Catch: RuntimeException -> L114 Throwable -> L178
        zzew r37 = r111.zza.zzaz().zzj();     // Catch: RuntimeException -> L114 Throwable -> L178
        String r122 = "available";
        if (true == r36) goto L112;
        r122 = "not available";
    L112:
        r37.zzb("Install Referrer Service is", r122);     // Catch: RuntimeException -> L114 Throwable -> L178
    L114:
        e = move-exception;
        r111.zza.zzaz().zzd().zzb("Exception occurred while binding to Install Referrer Service", e.getMessage());     // Catch: Throwable -> L178
        goto L119
    L167:
        long r123 = r12;
        zzV(new zzll("_fvt", r123, Long.valueOf(r20), "auto"), r24);     // Catch: Throwable -> L178
        zzaA().zzg();     // Catch: Throwable -> L178
        zzB();     // Catch: Throwable -> L178
        Bundle r38 = new Bundle();     // Catch: Throwable -> L178
        r38.putLong("_c", 1);     // Catch: Throwable -> L178
        r38.putLong("_r", 1);     // Catch: Throwable -> L178
        r38.putLong("_et", 1);     // Catch: Throwable -> L178
        if (r24.zzp == false) goto L170;
        r38.putLong("_dac", 1);     // Catch: Throwable -> L178
    L170:
        zzav r39 = new zzav("_v", new zzat(r38), "auto", r12);     // Catch: Throwable -> L178
    L171:
        zzF(r39, r24);     // Catch: Throwable -> L178
        goto L175
    L173:
        if (r24.zzi == false) goto L175;
        r39 = new zzav("_cd", new zzat(new Bundle()), "auto", r12);     // Catch: Throwable -> L178
        goto L171
    L77:
        zzal r40 = this.zze;     // Catch: Throwable -> L178
        zzak(r40);     // Catch: Throwable -> L178
        r1 = r40.zzn(r24.zza, "_v");     // Catch: Throwable -> L178
        r19 = true;
        goto L78
    L57:
        if (r18.zzb() == (-2147483648L)) goto L61;
        r3 = "com.android.vending";
        if (r18.zzb() == r24.zzj) goto L62;
        boolean r41 = true;
    L63:
        String r42 = r18.zzw();     // Catch: Throwable -> L178
        if (r18.zzb() != (-2147483648L)) goto L69;
        if (r42 == null) goto L69;
        if (r42.equals(r24.zzc) == true) goto L69;
        boolean r124 = true;
    L71:
        if ((r41 | r124) == false) goto L74;
        Bundle r43 = new Bundle();     // Catch: Throwable -> L178
        r43.putString("_pv", r42);     // Catch: Throwable -> L178
        zzD(new zzav("_au", new zzat(r43), "auto", r12), r24);     // Catch: Throwable -> L178
    L69:
        r124 = false;
    L62:
        r41 = false;
        goto L63
    L61:
        r3 = "com.android.vending";
        goto L62
    L46:
        if (zzv().zzan(r24.zzb, r18.zzy(), r24.zzq, r18.zzr()) == false) goto L55;
        zzaz().zzk().zzb("New GMP App Id passed in. Removing cached database data. appId", zzey.zzn(r18.zzt()));     // Catch: Throwable -> L178
        zzal r44 = this.zze;     // Catch: Throwable -> L178
        zzak(r44);     // Catch: Throwable -> L178
        String r45 = r18.zzt();     // Catch: Throwable -> L178
        r44.zzW();     // Catch: Throwable -> L178
        r44.zzg();     // Catch: Throwable -> L178
        Preconditions.checkNotEmpty(r45);     // Catch: Throwable -> L178
        SQLiteDatabase r125 = r44.zzh();     // Catch: SQLiteException -> L52 Throwable -> L178
        String[] r126 = new String[r4];     // Catch: SQLiteException -> L52 Throwable -> L178
        r126[0] = r45;     // Catch: SQLiteException -> L52 Throwable -> L178
        int r127 = ((((((((r125.delete("events", "app_id=?", r126) + r125.delete("user_attributes", "app_id=?", r126)) + r125.delete("conditional_properties", "app_id=?", r126)) + r125.delete("apps", "app_id=?", r126)) + r125.delete("raw_events", "app_id=?", r126)) + r125.delete("raw_events_metadata", "app_id=?", r126)) + r125.delete("event_filters", "app_id=?", r126)) + r125.delete("property_filters", "app_id=?", r126)) + r125.delete("audience_filter_values", "app_id=?", r126)) + r125.delete("consent_settings", "app_id=?", r126);     // Catch: SQLiteException -> L52 Throwable -> L178
        if (r127 <= 0) goto L54;
        r44.zzs.zzaz().zzj().zzc("Deleted application data. app, records", r45, Integer.valueOf(r127));     // Catch: SQLiteException -> L52 Throwable -> L178
    L54:
        r18 = null;
    L52:
        e = move-exception;
        r44.zzs.zzaz().zzd().zzc("Error deleting application data. appId, error", zzey.zzn(r45), e);     // Catch: Throwable -> L178
    L30:
        if (r24.zzr != null) goto L32;
        r21 = "_sysu";
        r22 = "_sys";
        r4 = 1;
        if (r16 == null) goto L43;
        zzO(new zzll("_npa", r12, null, "auto"), r24);     // Catch: Throwable -> L178
        goto L43
    L32:
        if (true == r24.zzr.booleanValue()) goto L34;
        long r128 = 0;
    L35:
        r21 = "_sysu";
        r22 = "_sys";
        r4 = 1;
        long r129 = r12;
        zzll r130 = new zzll("_npa", r129, Long.valueOf(r128), "auto");     // Catch: Throwable -> L178
        if (r16 != null) goto L38;
    L39:
        zzV(r130, r24);     // Catch: Throwable -> L178
        goto L43
    L38:
        if (r16.zze.equals(r130.zzd) == true) goto L43;
    L34:
        r128 = 1;
    L178:
        th = move-exception;
        zzal r46 = this.zze;
        zzak(r46);
        r46.zzx();
        throw th;
    }

    final void zzL() {
        this.zzr++;
    }

    @WorkerThread
    final void zzM(zzab r2) {
        zzp r0 = zzab((String) Preconditions.checkNotNull(r2.zza));
        if (r0 == null) goto L6;
        zzN(r2, r0);
        return;
    }

    @WorkerThread
    final void zzN(zzab r11, zzp r12) {
        Preconditions.checkNotNull(r11);
        Preconditions.checkNotEmpty(r11.zza);
        Preconditions.checkNotNull(r11.zzc);
        Preconditions.checkNotEmpty(r11.zzc.zzb);
        zzaA().zzg();
        zzB();
        if (zzaj(r12) == true) goto L6;
        return;
    L6:
        if (r12.zzh == false) goto L27;
        zzal r0 = this.zze;
        zzak(r0);
        r0.zzw();
        zzd(r12);     // Catch: Throwable -> L24
        String r2 = (String) Preconditions.checkNotNull(r11.zza);     // Catch: Throwable -> L24
        zzal r1 = this.zze;     // Catch: Throwable -> L24
        zzak(r1);     // Catch: Throwable -> L24
        zzab r3 = r1.zzk(r2, r11.zzc.zzb);     // Catch: Throwable -> L24
        if (r3 == null) goto L20;
        zzaz().zzc().zzc("Removing conditional user property", r11.zza, this.zzn.zzj().zzf(r11.zzc.zzb));     // Catch: Throwable -> L24
        zzal r4 = this.zze;     // Catch: Throwable -> L24
        zzak(r4);     // Catch: Throwable -> L24
        r4.zza(r2, r11.zzc.zzb);     // Catch: Throwable -> L24
        if (r3.zze == false) goto L13;
        zzal r5 = this.zze;     // Catch: Throwable -> L24
        zzak(r5);     // Catch: Throwable -> L24
        r5.zzA(r2, r11.zzc.zzb);     // Catch: Throwable -> L24
    L13:
        zzav r6 = r11.zzk;     // Catch: Throwable -> L24
        if (r6 == null) goto L21;
        zzat r7 = r6.zzb;     // Catch: Throwable -> L24
        if (r7 == null) goto L18;
        Bundle r8 = r7.zzc();     // Catch: Throwable -> L24
    L19:
        Bundle r9 = r8;
        zzX((zzav) Preconditions.checkNotNull(zzv().zzz(r2, ((zzav) Preconditions.checkNotNull(r11.zzk)).zza, r9, r3.zzb, r11.zzk.zzd, true, true)), r12);     // Catch: Throwable -> L24
        goto L21
    L18:
        r8 = null;
    L21:
        zzal r13 = this.zze;     // Catch: Throwable -> L24
        zzak(r13);     // Catch: Throwable -> L24
        r13.zzC();     // Catch: Throwable -> L24
        zzal r14 = this.zze;
        zzak(r14);
        r14.zzx();
        return;
    L20:
        zzaz().zzk().zzc("Conditional user property doesn't exist", zzey.zzn(r11.zza), this.zzn.zzj().zzf(r11.zzc.zzb));     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        zzal r15 = this.zze;
        zzak(r15);
        r15.zzx();
        throw th;
    L27:
        zzd(r12);
    }

    @WorkerThread
    final void zzO(zzll r8, zzp r9) {
        zzaA().zzg();
        zzB();
        if (zzaj(r9) == true) goto L6;
        return;
    L6:
        if (r9.zzh == true) goto L10;
        zzd(r9);
        return;
    L10:
        if ("_npa".equals(r8.zzb) == true) goto L12;
    L19:
        zzaz().zzc().zzb("Removing user property", this.zzn.zzj().zzf(r8.zzb));
        zzal r0 = this.zze;
        zzak(r0);
        r0.zzw();
        zzd(r9);     // Catch: Throwable -> L30
        zzne.zzc();     // Catch: Throwable -> L30
        if (this.zzn.zzf().zzs(null, zzel.zzan) == true) goto L23;
    L27:
        zzal r1 = this.zze;     // Catch: Throwable -> L30
        zzak(r1);     // Catch: Throwable -> L30
        r1.zzA((String) Preconditions.checkNotNull(r9.zza), r8.zzb);     // Catch: Throwable -> L30
        zzal r10 = this.zze;     // Catch: Throwable -> L30
        zzak(r10);     // Catch: Throwable -> L30
        r10.zzC();     // Catch: Throwable -> L30
        zzaz().zzc().zzb("User property removed", this.zzn.zzj().zzf(r8.zzb));     // Catch: Throwable -> L30
        zzal r11 = this.zze;
        zzak(r11);
        r11.zzx();
        return;
    L23:
        if (this.zzn.zzf().zzs(null, zzel.zzap) == false) goto L27;
        if ("_id".equals(r8.zzb) == false) goto L27;
        zzal r2 = this.zze;     // Catch: Throwable -> L30
        zzak(r2);     // Catch: Throwable -> L30
        r2.zzA((String) Preconditions.checkNotNull(r9.zza), "_lair");     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        zzal r12 = this.zze;
        zzak(r12);
        r12.zzx();
        throw th;
    L12:
        if (r9.zzr == null) goto L19;
        zzaz().zzc().zza("Falling back to manifest metadata value for ad personalization");
        long r3 = zzaw().currentTimeMillis();
        if (true == r9.zzr.booleanValue()) goto L16;
        long r4 = 0;
    L17:
        zzV(new zzll("_npa", r3, Long.valueOf(r4), "auto"), r9);
        return;
    L16:
        r4 = 1;
        goto L17
    }

    @VisibleForTesting
    @WorkerThread
    final void zzP(zzp r8) {
        if (this.zzy == null) goto L5;
        ArrayList r1 = new ArrayList();
        this.zzz = r1;
        r1.addAll(this.zzy);
    L5:
        zzal r2 = this.zze;
        zzak(r2);
        String r3 = (String) Preconditions.checkNotNull(r8.zza);
        Preconditions.checkNotEmpty(r3);
        r2.zzg();
        r2.zzW();
        SQLiteDatabase r4 = r2.zzh();     // Catch: SQLiteException -> L10
        String[] r5 = {r3};     // Catch: SQLiteException -> L10
        int r6 = ((((((((r4.delete("apps", "app_id=?", r5) + r4.delete("events", "app_id=?", r5)) + r4.delete("user_attributes", "app_id=?", r5)) + r4.delete("conditional_properties", "app_id=?", r5)) + r4.delete("raw_events", "app_id=?", r5)) + r4.delete("raw_events_metadata", "app_id=?", r5)) + r4.delete("queue", "app_id=?", r5)) + r4.delete("audience_filter_values", "app_id=?", r5)) + r4.delete("main_event_params", "app_id=?", r5)) + r4.delete("default_event_params", "app_id=?", r5);     // Catch: SQLiteException -> L10
        if (r6 <= 0) goto L13;
        r2.zzs.zzaz().zzj().zzc("Reset analytics data. app, records", r3, Integer.valueOf(r6));     // Catch: SQLiteException -> L10
    L13:
        if (r8.zzh == false) goto L18;
        zzK(r8);
        return;
    L18:
        return;
    L10:
        e = move-exception;
        r2.zzs.zzaz().zzd().zzc("Error resetting analytics data. appId, error", zzey.zzn(r3), e);
        goto L13
    }

    @WorkerThread
    public final void zzQ(String r2, zziu r3) {
        zzaA().zzg();
        String r0 = this.zzE;
        if (r0 != null) goto L5;
    L9:
        this.zzE = r2;
        this.zzD = r3;
        return;
    L5:
        if (r0.equals(r2) == true) goto L9;
        if (r3 != null) goto L9;
    }

    @WorkerThread
    protected final void zzR() {
        zzaA().zzg();
        zzal r0 = this.zze;
        zzak(r0);
        r0.zzz();
        if (this.zzk.zzc.zza() != 0) goto L5;
        this.zzk.zzc.zzb(zzaw().currentTimeMillis());
    L5:
        zzaf();
    }

    @WorkerThread
    final void zzS(zzab r2) {
        zzp r0 = zzab((String) Preconditions.checkNotNull(r2.zza));
        if (r0 == null) goto L6;
        zzT(r2, r0);
        return;
    }

    @WorkerThread
    final void zzT(zzab r11, zzp r12) {
        Preconditions.checkNotNull(r11);
        Preconditions.checkNotEmpty(r11.zza);
        Preconditions.checkNotNull(r11.zzb);
        Preconditions.checkNotNull(r11.zzc);
        Preconditions.checkNotEmpty(r11.zzc.zzb);
        zzaA().zzg();
        zzB();
        if (zzaj(r12) == true) goto L6;
        return;
    L6:
        if (r12.zzh == true) goto L9;
        zzd(r12);
        return;
    L9:
        zzab r0 = new zzab(r11);
        boolean r13 = false;
        r0.zze = false;
        zzal r1 = this.zze;
        zzak(r1);
        r1.zzw();
        zzal r2 = this.zze;     // Catch: Throwable -> L42
        zzak(r2);     // Catch: Throwable -> L42
        zzab r3 = r2.zzk((String) Preconditions.checkNotNull(r0.zza), r0.zzc.zzb);     // Catch: Throwable -> L42
        if (r3 == null) goto L16;
        if (r3.zzb.equals(r0.zzb) == true) goto L16;
        zzaz().zzk().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzj().zzf(r0.zzc.zzb), r0.zzb, r3.zzb);     // Catch: Throwable -> L42
    L16:
        if (r3 == null) goto L21;
        if (r3.zze == false) goto L21;
        r0.zzb = r3.zzb;     // Catch: Throwable -> L42
        r0.zzd = r3.zzd;     // Catch: Throwable -> L42
        r0.zzh = r3.zzh;     // Catch: Throwable -> L42
        r0.zzf = r3.zzf;     // Catch: Throwable -> L42
        r0.zzi = r3.zzi;     // Catch: Throwable -> L42
        r0.zze = true;     // Catch: Throwable -> L42
        zzll r4 = r0.zzc;     // Catch: Throwable -> L42
        r0.zzc = new zzll(r4.zzb, r3.zzc.zzc, r4.zza(), r3.zzc.zzf);     // Catch: Throwable -> L42
    L24:
        if (r0.zze == false) goto L34;
        zzll r5 = r0.zzc;     // Catch: Throwable -> L42
        zzln r9 = new zzln((String) Preconditions.checkNotNull(r0.zza), r0.zzb, r5.zzb, r5.zzc, Preconditions.checkNotNull(r5.zza()));     // Catch: Throwable -> L42
        zzal r6 = this.zze;     // Catch: Throwable -> L42
        zzak(r6);     // Catch: Throwable -> L42
        if (r6.zzL(r9) == false) goto L29;
        zzew r7 = zzaz().zzc();     // Catch: Throwable -> L42
        String r8 = "User property updated immediately";
        Object r10 = r0.zza;     // Catch: Throwable -> L42
        String r14 = this.zzn.zzj().zzf(r9.zzc);     // Catch: Throwable -> L42
        Object r15 = r9.zze;     // Catch: Throwable -> L42
    L28:
        r7.zzd(r8, r10, r14, r15);     // Catch: Throwable -> L42
        if (r13 == false) goto L34;
        if (r0.zzi == null) goto L34;
        zzX(new zzav(r0.zzi, r0.zzd), r12);     // Catch: Throwable -> L42
        goto L34
    L29:
        r7 = zzaz().zzd();     // Catch: Throwable -> L42
        r8 = "(2)Too many active user properties, ignoring";
        r10 = zzey.zzn(r0.zza);     // Catch: Throwable -> L42
        r14 = this.zzn.zzj().zzf(r9.zzc);     // Catch: Throwable -> L42
        r15 = r9.zze;     // Catch: Throwable -> L42
    L34:
        zzal r16 = this.zze;     // Catch: Throwable -> L42
        zzak(r16);     // Catch: Throwable -> L42
        if (r16.zzK(r0) == false) goto L38;
        zzew r17 = zzaz().zzc();     // Catch: Throwable -> L42
        String r18 = "Conditional property added";
        Object r19 = r0.zza;     // Catch: Throwable -> L42
        String r20 = this.zzn.zzj().zzf(r0.zzc.zzb);     // Catch: Throwable -> L42
        Object r21 = r0.zzc.zza();     // Catch: Throwable -> L42
    L37:
        r17.zzd(r18, r19, r20, r21);     // Catch: Throwable -> L42
        zzal r110 = this.zze;     // Catch: Throwable -> L42
        zzak(r110);     // Catch: Throwable -> L42
        r110.zzC();     // Catch: Throwable -> L42
        zzal r111 = this.zze;
        zzak(r111);
        r111.zzx();
        return;
    L38:
        r17 = zzaz().zzd();     // Catch: Throwable -> L42
        r18 = "Too many conditional properties, ignoring";
        r19 = zzey.zzn(r0.zza);     // Catch: Throwable -> L42
        r20 = this.zzn.zzj().zzf(r0.zzc.zzb);     // Catch: Throwable -> L42
        r21 = r0.zzc.zza();     // Catch: Throwable -> L42
    L21:
        if (TextUtils.isEmpty(r0.zzf) == false) goto L24;
        zzll r22 = r0.zzc;     // Catch: Throwable -> L42
        r0.zzc = new zzll(r22.zzb, r0.zzd, r22.zza(), r0.zzc.zzf);     // Catch: Throwable -> L42
        r0.zze = true;     // Catch: Throwable -> L42
        r13 = true;
    L42:
        th = move-exception;
        zzal r112 = this.zze;
        zzak(r112);
        r112.zzx();
        throw th;
    }

    @WorkerThread
    final void zzU(String r6, zzah r7) {
        zzaA().zzg();
        zzB();
        this.zzB.put(r6, r7);
        zzal r0 = this.zze;
        zzak(r0);
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotNull(r7);
        r0.zzg();
        r0.zzW();
        ContentValues r1 = new ContentValues();
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, r6);
        r1.put("consent_state", r7.zzh());
    L7:
        e = move-exception;
        r0.zzs.zzaz().zzd().zzc("Error storing consent setting. appId, error", zzey.zzn(r6), e);
        return;
    L4:
        if (r0.zzh().insertWithOnConflict("consent_settings", null, r1, 5) != (-1)) goto L12;
        r0.zzs.zzaz().zzd().zzb("Failed to insert/update consent setting (got -1). appId", zzey.zzn(r6));     // Catch: SQLiteException -> L7
        return;
    }

    @WorkerThread
    final void zzV(zzll r18, zzp r19) {
        zzaA().zzg();
        zzB();
        if (zzaj(r19) == true) goto L6;
        return;
    L6:
        if (r19.zzh == true) goto L9;
        zzd(r19);
        return;
    L9:
        int r9 = zzv().zzl(r18.zzb);
        if (r9 == 0) goto L17;
        zzlp r3 = zzv();
        String r7 = r18.zzb;
        zzg();
        String r11 = r3.zzD(r7, 24, true);
        String r0 = r18.zzb;
        if (r0 == null) goto L14;
        int r12 = r0.length();
    L15:
        zzv().zzN(this.zzF, r19.zza, r9, "_ev", r11, r12);
        return;
    L14:
        r12 = 0;
        goto L15
    L17:
        int r13 = zzv().zzd(r18.zzb, r18.zza());
        if (r13 == 0) goto L29;
        zzlp r4 = zzv();
        String r8 = r18.zzb;
        zzg();
        String r15 = r4.zzD(r8, 24, true);
        Object r1 = r18.zza();
        if (r1 != null) goto L22;
    L26:
        int r16 = 0;
    L27:
        zzv().zzN(this.zzF, r19.zza, r13, "_ev", r15, r16);
        return;
    L22:
        if ((r1 instanceof String) == false) goto L24;
    L25:
        r16 = r1.toString().length();
        goto L27
    L24:
        if ((r1 instanceof CharSequence) == false) goto L26;
    L29:
        Object r5 = zzv().zzB(r18.zzb, r18.zza());
        if (r5 != null) goto L33;
        return;
    L33:
        if ("_sid".equals(r18.zzb) == false) goto L46;
        long r10 = r18.zzc;
        String r14 = r18.zzf;
        String r6 = (String) Preconditions.checkNotNull(r19.zza);
        zzal r17 = this.zze;
        zzak(r17);
        zzln r20 = r17.zzp(r6, "_sno");
        if (r20 == null) goto L39;
        Object r21 = r20.zze;
        if ((r21 instanceof Long) == false) goto L39;
        long r22 = ((Long) r21).longValue();
    L45:
        zzV(new zzll("_sno", r10, Long.valueOf(r22 + 1), r14), r19);
    L39:
        if (r20 == null) goto L41;
        zzaz().zzk().zzb("Retrieved last session number from database does not contain a valid (long) value", r20.zze);
    L41:
        zzal r23 = this.zze;
        zzak(r23);
        zzar r24 = r23.zzn(r6, "_s");
        if (r24 == null) goto L44;
        r22 = r24.zzc;
        zzaz().zzj().zzb("Backfill the session number. Last used session number", Long.valueOf(r22));
        goto L45
    L44:
        r22 = 0;
    L46:
        zzln r25 = new zzln((String) Preconditions.checkNotNull(r19.zza), (String) Preconditions.checkNotNull(r18.zzf), r18.zzb, r18.zzc, r5);
        zzaz().zzj().zzc("Setting user property", this.zzn.zzj().zzf(r25.zzc), r5);
        zzal r2 = this.zze;
        zzak(r2);
        r2.zzw();
        zzne.zzc();     // Catch: Throwable -> L66
        if (this.zzn.zzf().zzs(null, zzel.zzan) == true) goto L50;
    L61:
        zzd(r19);     // Catch: Throwable -> L66
        zzal r26 = this.zze;     // Catch: Throwable -> L66
        zzak(r26);     // Catch: Throwable -> L66
        boolean r27 = r26.zzL(r25);     // Catch: Throwable -> L66
        zzal r28 = this.zze;     // Catch: Throwable -> L66
        zzak(r28);     // Catch: Throwable -> L66
        r28.zzC();     // Catch: Throwable -> L66
        if (r27 == true) goto L64;
        zzaz().zzd().zzc("Too many unique user properties are set. Ignoring user property", this.zzn.zzj().zzf(r25.zzc), r25.zze);     // Catch: Throwable -> L66
        zzv().zzN(this.zzF, r19.zza, 9, null, null, 0);     // Catch: Throwable -> L66
    L64:
        zzal r29 = this.zze;
        zzak(r29);
        r29.zzx();
        return;
    L50:
        if ("_id".equals(r25.zzc) == false) goto L61;
        if (this.zzn.zzf().zzs(null, zzel.zzaq) == false) goto L60;
        zzal r30 = this.zze;     // Catch: Throwable -> L66
        zzak(r30);     // Catch: Throwable -> L66
        zzln r31 = r30.zzp(r19.zza, "_id");     // Catch: Throwable -> L66
        if (r31 == null) goto L61;
        if (r25.zze.equals(r31.zze) == true) goto L61;
        zzal r32 = this.zze;     // Catch: Throwable -> L66
        zzak(r32);     // Catch: Throwable -> L66
        String r33 = r19.zza;     // Catch: Throwable -> L66
    L59:
        r32.zzA(r33, "_lair");     // Catch: Throwable -> L66
        goto L61
    L60:
        r32 = this.zze;     // Catch: Throwable -> L66
        zzak(r32);     // Catch: Throwable -> L66
        r33 = r19.zza;     // Catch: Throwable -> L66
    L66:
        th = move-exception;
        zzal r34 = this.zze;
        zzak(r34);
        r34.zzx();
        throw th;
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x06a1: MOVE (r10 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:281:0x06a0 */
    @WorkerThread
    final void zzW() {
        zzaA().zzg();
        zzB();
        int r2 = 1;
        this.zzv = true;
        boolean r3 = false;
        int r4 = 0;
        this.zzn.zzax();     // Catch: Throwable -> L287
        Boolean r5 = this.zzn.zzt().zzj();     // Catch: Throwable -> L287
        if (r5 != null) goto L11;
        zzew r6 = zzaz().zzk();     // Catch: Throwable -> L287
        String r7 = "Upload data called on the client side before use of service was decided";
    L6:
        r6.zza(r7);     // Catch: Throwable -> L287
    L7:
        this.zzv = false;
    L8:
        zzad();
        return;
    L11:
        if (r5.booleanValue() == false) goto L14;
        r6 = zzaz().zzd();     // Catch: Throwable -> L287
        r7 = "Upload called in the client side when service should be used";
        goto L6
    L14:
        if (this.zza <= 0) goto L16;
    L15:
        zzaf();     // Catch: Throwable -> L287
        goto L7
    L16:
        zzaA().zzg();     // Catch: Throwable -> L287
        if (this.zzy == null) goto L19;
        r6 = zzaz().zzj();     // Catch: Throwable -> L287
        r7 = "Uploading requested multiple times";
        goto L6
    L19:
        zzfe r8 = this.zzd;     // Catch: Throwable -> L287
        zzak(r8);     // Catch: Throwable -> L287
        if (r8.zza() == true) goto L22;
        zzaz().zzj().zza("Network not connected, ignoring upload request");     // Catch: Throwable -> L287
        goto L15
    L22:
        long r9 = zzaw().currentTimeMillis();     // Catch: Throwable -> L287
        Cursor r10 = null;
        int r11 = zzg().zze(null, zzel.zzP);     // Catch: Throwable -> L287
        zzg();     // Catch: Throwable -> L287
        long r12 = r9 - zzaf.zzz();     // Catch: Throwable -> L287
        int r13 = 0;
    L23:
        if (r13 >= r11) goto L27;
        if (zzag(null, r12) == false) goto L27;
        r13 = r13 + 1;     // Catch: Throwable -> L287
    L27:
        long r14 = this.zzk.zzc.zza();     // Catch: Throwable -> L287
        if (r14 == 0) goto L30;
        zzaz().zzc().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(r9 - r14)));     // Catch: Throwable -> L287
    L30:
        zzal r15 = this.zze;     // Catch: Throwable -> L287
        zzak(r15);     // Catch: Throwable -> L287
        String r16 = r15.zzr();     // Catch: Throwable -> L287
        long r17 = -1;
        if (TextUtils.isEmpty(r16) == false) goto L33;
        this.zzA = -1;     // Catch: Throwable -> L285
        zzal r18 = this.zze;     // Catch: Throwable -> L285
        zzak(r18);     // Catch: Throwable -> L285
        zzg();     // Catch: Throwable -> L285
        long r19 = r9 - zzaf.zzz();     // Catch: Throwable -> L285
        r18.zzg();     // Catch: Throwable -> L285
        r18.zzW();     // Catch: Throwable -> L285
        Cursor r110 = r18.zzh().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(r19)});     // Catch: Throwable -> L266 SQLiteException -> L268
    L264:
        e = move-exception;
        SQLiteException r20 = e;
    L270:
        r18.zzs.zzaz().zzd().zzb("Error selecting expired configs", r20);     // Catch: Throwable -> L280
        if (r110 != null) goto L258;
    L273:
        String r111 = null;
    L275:
        if (TextUtils.isEmpty(r111) == true) goto L279;
        zzal r21 = this.zze;     // Catch: Throwable -> L285
        zzak(r21);     // Catch: Throwable -> L285
        zzg r22 = r21.zzj(r111);     // Catch: Throwable -> L285
        if (r22 == null) goto L279;
        zzC(r22);     // Catch: Throwable -> L285
    L279:
        this.zzv = false;
    L258:
        r110.close();     // Catch: Throwable -> L285
        goto L273
    L256:
        if (r110.moveToFirst() == true) goto L261;
        r18.zzs.zzaz().zzj().zza("No expired configs for apps with pending events");     // Catch: SQLiteException -> L264 Throwable -> L280
        goto L258
    L261:
        r111 = r110.getString(0);     // Catch: SQLiteException -> L264 Throwable -> L280
        r110.close();     // Catch: Throwable -> L285
        goto L275
    L268:
        e = move-exception;
        r20 = e;
        r110 = null;
    L266:
        th = move-exception;
        Throwable r23 = th;
        Cursor r112 = null;
    L282:
        if (r112 == null) goto L338;
        r112.close();     // Catch: Throwable -> L285
        throw r23;     // Catch: Throwable -> L285
    L338:
        throw r23;     // Catch: Throwable -> L285
    L280:
        th = move-exception;
        r23 = th;
        r112 = r12;
        goto L282
    L33:
        if (this.zzA != (-1)) goto L57;
        zzal r24 = this.zze;     // Catch: Throwable -> L287
        zzak(r24);     // Catch: Throwable -> L287
        Cursor r113 = r24.zzh().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);     // Catch: Throwable -> L44 SQLiteException -> L46
    L42:
        e = move-exception;
        SQLiteException r114 = e;
    L48:
        r24.zzs.zzaz().zzd().zzb("Error querying raw events", r114);     // Catch: Throwable -> L52
        if (r113 != null) goto L38;
    L51:
        this.zzA = r17;     // Catch: Throwable -> L287
    L38:
        r113.close();     // Catch: Throwable -> L287
    L52:
        th = move-exception;
        Throwable r25 = th;
        r10 = r113;
    L54:
        if (r10 == null) goto L336;
        r10.close();     // Catch: Throwable -> L287
        throw r25;     // Catch: Throwable -> L287
    L336:
        throw r25;     // Catch: Throwable -> L287
    L37:
        if (r113.moveToFirst() == false) goto L38;
        r17 = r113.getLong(0);     // Catch: SQLiteException -> L42 Throwable -> L52
        goto L38
    L46:
        e = move-exception;
        r114 = e;
        r113 = null;
    L44:
        th = move-exception;
        r25 = th;
    L57:
        int r26 = zzg().zze(r16, zzel.zzf);     // Catch: Throwable -> L287
        int r27 = Math.max(0, zzg().zze(r16, zzel.zzg));     // Catch: Throwable -> L287
        zzal r28 = this.zze;     // Catch: Throwable -> L287
        zzak(r28);     // Catch: Throwable -> L287
        r28.zzg();     // Catch: Throwable -> L287
        r28.zzW();     // Catch: Throwable -> L287
        if (r26 <= 0) goto L60;
        boolean r115 = true;
    L61:
        Preconditions.checkArgument(r115);     // Catch: Throwable -> L287
        if (r27 <= 0) goto L64;
        boolean r116 = true;
    L65:
        Preconditions.checkArgument(r116);     // Catch: Throwable -> L287
        Preconditions.checkNotEmpty(r16);     // Catch: Throwable -> L287
        Cursor r29 = r28.zzh().query("queue", new String[]{"rowid", RemoteMessageConst.DATA, "retry_count"}, "app_id=?", new String[]{r16}, null, null, "rowid", String.valueOf(r26));     // Catch: Throwable -> L127 SQLiteException -> L129
    L248:
        th = move-exception;
        Throwable r30 = th;
        Cursor r117 = r29;
    L250:
        if (r117 == null) goto L337;
        r117.close();     // Catch: Throwable -> L285
        throw r30;     // Catch: Throwable -> L285
    L337:
        throw r30;     // Catch: Throwable -> L285
    L124:
        e = e;
        long r210 = r9;
    L126:
        SQLiteException r31 = e;
    L131:
        r28.zzs.zzaz().zzd().zzc("Error querying bundles. appId", zzey.zzn(r16), r31);     // Catch: Throwable -> L248
        List r32 = Collections.emptyList();     // Catch: Throwable -> L248
        if (r29 == null) goto L135;
        r29.close();     // Catch: Throwable -> L285
    L135:
        if (r32.isEmpty() == true) goto L279;
        if (zzh(r16).zzi(zzag.zza) == false) goto L156;
        Iterator r33 = r32.iterator();     // Catch: Throwable -> L285
    L140:
        if (r33.hasNext() == false) goto L144;
        com.google.android.gms.internal.measurement.zzgc r34 = (com.google.android.gms.internal.measurement.zzgc) ((Pair) r33.next()).first;     // Catch: Throwable -> L285
        if (TextUtils.isEmpty(r34.zzK()) == true) goto L140;
        String r35 = r34.zzK();     // Catch: Throwable -> L285
    L145:
        if (r35 == null) goto L156;
        int r36 = 0;
    L148:
        if (r36 >= r32.size()) goto L156;
        com.google.android.gms.internal.measurement.zzgc r37 = (com.google.android.gms.internal.measurement.zzgc) ((Pair) r32.get(r36)).first;     // Catch: Throwable -> L285
        if (TextUtils.isEmpty(r37.zzK()) == false) goto L153;
    L155:
        r36 = r36 + 1;     // Catch: Throwable -> L285
        goto L148
    L153:
        if (r37.zzK().equals(r35) == true) goto L155;
        r32 = r32.subList(0, r36);     // Catch: Throwable -> L285
        goto L156
    L144:
        r35 = null;
    L156:
        com.google.android.gms.internal.measurement.zzfz r38 = com.google.android.gms.internal.measurement.zzga.zza();     // Catch: Throwable -> L285
        int r39 = r32.size();     // Catch: Throwable -> L285
        ArrayList r40 = new ArrayList(r32.size());     // Catch: Throwable -> L285
        if (zzg().zzt(r16) == true) goto L159;
    L161:
        boolean r41 = false;
    L162:
        boolean r42 = zzh(r16).zzi(zzag.zza);     // Catch: Throwable -> L285
        boolean r43 = zzh(r16).zzi(zzag.zzb);     // Catch: Throwable -> L285
        zzpp.zzc();     // Catch: Throwable -> L285
        boolean r118 = zzg().zzs(null, zzel.zzaH);     // Catch: Throwable -> L285
        int r119 = 0;
    L163:
        if (r119 >= r39) goto L223;
        com.google.android.gms.internal.measurement.zzgb r120 = (com.google.android.gms.internal.measurement.zzgb) ((com.google.android.gms.internal.measurement.zzgc) ((Pair) r32.get(r119)).first).zzbB();     // Catch: Throwable -> L285
        r40.add((Long) ((Pair) r32.get(r119)).second);     // Catch: Throwable -> L285
        zzg().zzh();     // Catch: Throwable -> L285
        r120.zzam(61000);     // Catch: Throwable -> L285
        long r121 = r210;
        r120.zzal(r121);     // Catch: Throwable -> L285
        this.zzn.zzax();     // Catch: Throwable -> L285
        r120.zzah(false);     // Catch: Throwable -> L285
        if (r41 == true) goto L167;
        r120.zzq();     // Catch: Throwable -> L285
    L167:
        if (r42 == true) goto L169;
        r120.zzx();     // Catch: Throwable -> L285
        r120.zzt();     // Catch: Throwable -> L285
    L169:
        if (r43 == true) goto L171;
        r120.zzn();     // Catch: Throwable -> L285
    L171:
        zzpg.zzc();     // Catch: Throwable -> L285
        boolean r211 = r41;
        if (zzg().zzs(r16, zzel.zzaC) == false) goto L177;
        zzfz r44 = this.zzc;     // Catch: Throwable -> L285
        zzak(r44);     // Catch: Throwable -> L285
        Set r45 = r44.zzk(r16);     // Catch: Throwable -> L285
        if (r45 == null) goto L177;
        r120.zzi(r45);     // Catch: Throwable -> L285
    L177:
        if (zzg().zzs(r16, zzel.zzaE) == false) goto L185;
        zzfz r46 = this.zzc;     // Catch: Throwable -> L285
        zzak(r46);     // Catch: Throwable -> L285
        if (r46.zzv(r16) == false) goto L181;
        r120.zzp();     // Catch: Throwable -> L285
    L181:
        zzfz r47 = this.zzc;     // Catch: Throwable -> L285
        zzak(r47);     // Catch: Throwable -> L285
        if (r47.zzy(r16) == false) goto L185;
        r120.zzu();     // Catch: Throwable -> L285
    L185:
        if (zzg().zzs(r16, zzel.zzaF) == false) goto L192;
        zzfz r48 = this.zzc;     // Catch: Throwable -> L285
        zzak(r48);     // Catch: Throwable -> L285
        if (r48.zzz(r16) == false) goto L192;
        int r49 = zzlk.zza(r120, "_id");     // Catch: Throwable -> L285
        if (r49 == (-1)) goto L192;
        r120.zzB(r49);     // Catch: Throwable -> L285
    L192:
        if (zzg().zzs(r16, zzel.zzaG) == false) goto L197;
        zzfz r50 = this.zzc;     // Catch: Throwable -> L285
        zzak(r50);     // Catch: Throwable -> L285
        if (r50.zzx(r16) == false) goto L197;
        r120.zzq();     // Catch: Throwable -> L285
    L197:
        if (zzg().zzs(r16, zzel.zzaJ) == false) goto L211;
        zzfz r51 = this.zzc;     // Catch: Throwable -> L285
        zzak(r51);     // Catch: Throwable -> L285
        if (r51.zzu(r16) == false) goto L211;
        r120.zzn();     // Catch: Throwable -> L285
        if (zzg().zzs(r16, zzel.zzaK) == false) goto L211;
        zzlh r52 = (zzlh) this.zzC.get(r16);     // Catch: Throwable -> L285
        if (r52 == null) goto L208;
        boolean r212 = r42;
        List r122 = r32;
        boolean r213 = r43;
        if ((r52.zzb + zzg().zzi(r16, zzel.zzR)) < zzaw().elapsedRealtime()) goto L209;
        zzlh r53 = r52;
    L210:
        r120.zzS(r53.zza);     // Catch: Throwable -> L285
    L213:
        if (zzg().zzs(r16, zzel.zzaL) == false) goto L217;
        zzfz r54 = this.zzc;     // Catch: Throwable -> L285
        zzak(r54);     // Catch: Throwable -> L285
        if (r54.zzw(r16) == false) goto L217;
        r120.zzy();     // Catch: Throwable -> L285
    L217:
        if (r118 == true) goto L220;
        r120.zzy();     // Catch: Throwable -> L285
    L220:
        if (zzg().zzs(r16, zzel.zzU) == false) goto L222;
        byte[] r55 = ((com.google.android.gms.internal.measurement.zzgc) r120.zzaE()).zzby();     // Catch: Throwable -> L285
        zzlk r56 = this.zzi;     // Catch: Throwable -> L285
        zzak(r56);     // Catch: Throwable -> L285
        r120.zzK(r56.zzd(r55));     // Catch: Throwable -> L285
    L222:
        r38.zza(r120);     // Catch: Throwable -> L285
        r119 = r119 + 1;     // Catch: Throwable -> L285
        r32 = r122;
        r41 = r211;
        r42 = r212;
        r43 = r213;
        r210 = r121;
    L209:
        r53 = new zzlh(this, null);     // Catch: Throwable -> L285
        this.zzC.put(r16, r53);     // Catch: Throwable -> L285
        goto L210
    L208:
        r212 = r42;
        r122 = r32;
        r213 = r43;
    L211:
        r212 = r42;
        r122 = r32;
        r213 = r43;
        goto L213
    L223:
        long r123 = r210;
        if (Log.isLoggable(zzaz().zzq(), 2) == false) goto L226;
        zzlk r57 = this.zzi;     // Catch: Throwable -> L285
        zzak(r57);     // Catch: Throwable -> L285
        String r124 = r57.zzm((com.google.android.gms.internal.measurement.zzga) r38.zzaE());     // Catch: Throwable -> L285
    L227:
        zzak(this.zzi);     // Catch: Throwable -> L285
        byte[] r125 = ((com.google.android.gms.internal.measurement.zzga) r38.zzaE()).zzby();     // Catch: Throwable -> L285
        zzkx r58 = this.zzl;     // Catch: Throwable -> L285
        zzpg.zzc();     // Catch: Throwable -> L285
        if (r58.zzs.zzf().zzs(r16, zzel.zzaD) == false) goto L234;
        zzfz r59 = r58.zzf.zzc;     // Catch: Throwable -> L285
        zzak(r59);     // Catch: Throwable -> L285
        String r60 = r59.zzi(r16);     // Catch: Throwable -> L285
        if (TextUtils.isEmpty(r60) == true) goto L232;
        Uri r61 = Uri.parse((String) zzel.zzp.zza(null));     // Catch: Throwable -> L285
        Uri.Builder r62 = r61.buildUpon();     // Catch: Throwable -> L285
        r62.authority(r60 + "." + r61.getAuthority());     // Catch: Throwable -> L285
        String r63 = r62.build().toString();     // Catch: Throwable -> L285
    L303:
        URL r64 = new URL(r63);     // Catch: MalformedURLException -> L247 Throwable -> L285
        Preconditions.checkArgument(!r40.isEmpty());     // Catch: MalformedURLException -> L247 Throwable -> L285
        if (this.zzy == null) goto L239;
        zzaz().zzd().zza("Set uploading progress before finishing the previous upload");     // Catch: MalformedURLException -> L247 Throwable -> L285
    L240:
        this.zzk.zzd.zzb(r123);     // Catch: MalformedURLException -> L247 Throwable -> L285
        String r65 = "?";
        if (r39 > 0) goto L244;
    L245:
        zzaz().zzj().zzd("Uploading data. app, uncompressed size, data", r65, Integer.valueOf(r125.length), r124);     // Catch: MalformedURLException -> L247 Throwable -> L285
        this.zzu = true;     // Catch: MalformedURLException -> L247 Throwable -> L285
        zzfe r126 = this.zzd;     // Catch: MalformedURLException -> L247 Throwable -> L285
        zzak(r126);     // Catch: MalformedURLException -> L247 Throwable -> L285
        zzkz r66 = new zzkz(this, r16);     // Catch: MalformedURLException -> L247 Throwable -> L285
        r126.zzg();     // Catch: MalformedURLException -> L247 Throwable -> L285
        r126.zzW();     // Catch: MalformedURLException -> L247 Throwable -> L285
        Preconditions.checkNotNull(r64);     // Catch: MalformedURLException -> L247 Throwable -> L285
        Preconditions.checkNotNull(r125);     // Catch: MalformedURLException -> L247 Throwable -> L285
        Preconditions.checkNotNull(r66);     // Catch: MalformedURLException -> L247 Throwable -> L285
        r126.zzs.zzaA().zzo(new zzfd(r126, r16, r64, r125, null, r66));     // Catch: MalformedURLException -> L247 Throwable -> L285
    L244:
        r65 = r38.zzb(0).zzy();     // Catch: MalformedURLException -> L247 Throwable -> L285
        goto L245
    L239:
        this.zzy = new ArrayList(r40);     // Catch: MalformedURLException -> L247 Throwable -> L285
    L247:
        zzaz().zzd().zzc("Failed to parse upload URL. Not uploading. appId", zzey.zzn(r16), r63);     // Catch: Throwable -> L285
        goto L279
    L232:
        Object r67 = zzel.zzp.zza(null);     // Catch: Throwable -> L285
    L233:
        r63 = (String) r67;     // Catch: Throwable -> L285
        goto L303
    L234:
        r67 = zzel.zzp.zza(null);     // Catch: Throwable -> L285
        goto L233
    L226:
        r124 = null;
        goto L227
    L159:
        if (zzh(r16).zzi(zzag.zza) == false) goto L161;
        r41 = true;
        goto L162
    L68:
        if (r29.moveToFirst() == false) goto L291;
        ArrayList r127 = new ArrayList();     // Catch: SQLiteException -> L124 Throwable -> L248
        int r128 = 0;
    L75:
        long r129 = r29.getLong(r4);     // Catch: SQLiteException -> L124 Throwable -> L248
        byte[] r130 = r29.getBlob(r2);     // Catch: IOException -> L111 SQLiteException -> L124 Throwable -> L248
        zzlk r68 = r28.zzf.zzi;     // Catch: IOException -> L111 SQLiteException -> L124 Throwable -> L248
        zzak(r68);     // Catch: IOException -> L111 SQLiteException -> L124 Throwable -> L248
        ByteArrayInputStream r69 = new ByteArrayInputStream(r130);     // Catch: IOException -> L104 SQLiteException -> L124 Throwable -> L248
        GZIPInputStream r131 = new GZIPInputStream(r69);     // Catch: IOException -> L104 SQLiteException -> L124 Throwable -> L248
        ByteArrayOutputStream r132 = new ByteArrayOutputStream();     // Catch: IOException -> L104 SQLiteException -> L124 Throwable -> L248
        r210 = r9;
        byte[] r70 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
    L80:
        int r71 = r131.read(r70);     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
        if (r71 <= 0) goto L82;
        ByteArrayInputStream r214 = r69;
        r132.write(r70, 0, r71);     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
        r69 = r214;
        goto L80
    L82:
        r131.close();     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
        r69.close();     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
        byte[] r72 = r132.toByteArray();     // Catch: IOException -> L102 SQLiteException -> L122 Throwable -> L248
        if (r127.isEmpty() == false) goto L87;
    L296:
        com.google.android.gms.internal.measurement.zzgb r73 = (com.google.android.gms.internal.measurement.zzgb) zzlk.zzl(com.google.android.gms.internal.measurement.zzgc.zzu(), r72);     // Catch: IOException -> L95 SQLiteException -> L122 Throwable -> L248
        if (r29.isNull(2) == true) goto L94;
        r73.zzag(r29.getInt(2));     // Catch: SQLiteException -> L122 Throwable -> L248
    L94:
        r128 = r128 + r72.length;     // Catch: SQLiteException -> L122 Throwable -> L248
        r127.add(Pair.create((com.google.android.gms.internal.measurement.zzgc) r73.zzaE(), Long.valueOf(r129)));     // Catch: SQLiteException -> L122 Throwable -> L248
    L116:
        if (r29.moveToNext() == false) goto L120;
        if (r128 > r27) goto L120;
        r9 = r210;
        r2 = 1;
        r4 = 0;
    L120:
        r29.close();     // Catch: Throwable -> L285
        r32 = r127;
    L95:
        e = move-exception;
        IOException r74 = e;
        zzew r75 = r28.zzs.zzaz().zzd();     // Catch: SQLiteException -> L122 Throwable -> L248
        String r76 = "Failed to merge queued bundle. appId";
        Object r77 = zzey.zzn(r16);     // Catch: SQLiteException -> L122 Throwable -> L248
    L97:
        r75.zzc(r76, r77, r74);     // Catch: SQLiteException -> L122 Throwable -> L248
        goto L116
    L87:
        if ((r72.length + r128) <= r27) goto L296;
    L102:
        e = e;
    L106:
        IOException r78 = e;
        r68.zzs.zzaz().zzd().zzb("Failed to ungzip content", r78);     // Catch: IOException -> L109 SQLiteException -> L122 Throwable -> L248
        throw r78;     // Catch: IOException -> L109 SQLiteException -> L122 Throwable -> L248
    L109:
        e = e;
    L113:
        r74 = e;
        r75 = r28.zzs.zzaz().zzd();     // Catch: SQLiteException -> L122 Throwable -> L248
        r76 = "Failed to unzip queued bundle. appId";
        r77 = zzey.zzn(r16);     // Catch: SQLiteException -> L122 Throwable -> L248
    L122:
        e = e;
        goto L126
    L104:
        e = e;
        r210 = r9;
    L111:
        e = e;
        r210 = r9;
        goto L113
    L291:
        r32 = Collections.emptyList();     // Catch: SQLiteException -> L72 Throwable -> L248
        r29.close();     // Catch: Throwable -> L287
        r210 = r9;
    L72:
        e = move-exception;
        r31 = e;
        r210 = r9;
        goto L131
    L129:
        e = move-exception;
        r210 = r9;
        r31 = e;
        r29 = null;
    L127:
        th = move-exception;
        r30 = th;
        r117 = null;
        goto L250
    L64:
        r116 = false;
        goto L65
    L60:
        r115 = false;
    L285:
        th = move-exception;
        Throwable r79 = th;
        r3 = false;
    L289:
        this.zzv = r3;
        zzad();
        throw r79;
    L287:
        th = move-exception;
        r79 = th;
        goto L289
    }

    @WorkerThread
    final void zzX(zzav r35, zzp r36) {
        String r4 = "metadata_fingerprint";
        Preconditions.checkNotNull(r36);
        Preconditions.checkNotEmpty(r36.zza);
        long r8 = System.nanoTime();
        zzaA().zzg();
        zzB();
        String r10 = r36.zza;
        zzak(this.zzi);
        if (zzlk.zzA(r35, r36) == true) goto L6;
        return;
    L6:
        if (r36.zzh == false) goto L298;
        zzfz r11 = this.zzc;
        zzak(r11);
        String r15 = "_err";
        if (r11.zzr(r10, r35.zza) == false) goto L24;
        zzaz().zzk().zzc("Dropping blocked event. appId", zzey.zzn(r10), this.zzn.zzj().zzd(r35.zza));
        zzfz r3 = this.zzc;
        zzak(r3);
        if (r3.zzp(r10) == true) goto L18;
        zzfz r5 = this.zzc;
        zzak(r5);
        if (r5.zzs(r10) == true) goto L18;
        if ("_err".equals(r35.zza) == true) goto L336;
        zzv().zzN(this.zzF, r10, 11, "_ev", r35.zza, 0);
        return;
    L336:
        return;
    L18:
        zzal r2 = this.zze;
        zzak(r2);
        zzg r6 = r2.zzj(r10);
        if (r6 == null) goto L337;
        long r7 = Math.abs(zzaw().currentTimeMillis() - Math.max(r6.zzl(), r6.zzc()));
        zzg();
        if (r7 <= ((Long) zzel.zzy.zza(null)).longValue()) goto L338;
        zzaz().zzc().zza("Fetching config for blocked app");
        zzC(r6);
        return;
    L338:
        return;
    L337:
        return;
    L24:
        zzez r9 = zzez.zzb(r35);
        zzv().zzM(r9, zzg().zzd(r10));
        zzav r12 = r9.zza();
        if (Log.isLoggable(zzaz().zzq(), 2) == false) goto L27;
        zzaz().zzj().zzb("Logging event", this.zzn.zzj().zzc(r12));
    L27:
        zzal r13 = this.zze;
        zzak(r13);
        r13.zzw();
        zzd(r36);     // Catch: Throwable -> L295
        zzne.zzc();     // Catch: Throwable -> L295
        if (zzg().zzs(null, zzel.zzan) == true) goto L35;
        if (zzg().zzs(null, zzel.zzao) == false) goto L35;
        zzal r14 = this.zze;     // Catch: Throwable -> L295
        zzak(r14);     // Catch: Throwable -> L295
        r14.zzA(r36.zza, "_lair");     // Catch: Throwable -> L295
    L35:
        if (FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(r12.zza) == false) goto L37;
    L42:
        boolean r16 = true;
    L44:
        if ("_iap".equals(r12.zza) == true) goto L49;
        if (r16 == false) goto L47;
        r16 = true;
        goto L49
    L47:
        String r17 = "_err";
    L99:
        boolean r18 = zzlp.zzai(r12.zza);     // Catch: Throwable -> L295
        boolean r19 = r17.equals(r12.zza);     // Catch: Throwable -> L295
        zzv();     // Catch: Throwable -> L295
        zzat r110 = r12.zzb;     // Catch: Throwable -> L295
        if (r110 != null) goto L102;
        long r111 = 0;
    L108:
        zzal r112 = this.zze;     // Catch: Throwable -> L295
        zzak(r112);     // Catch: Throwable -> L295
        zzaj r113 = r112.zzm(zza(), r10, r111 + 1, true, r18, false, r19, false);     // Catch: Throwable -> L295
        long r114 = r113.zzb;     // Catch: Throwable -> L295
        zzg();     // Catch: Throwable -> L295
        long r115 = r114 - ((long) ((Integer) zzel.zzj.zza(null)).intValue());     // Catch: Throwable -> L295
        if (r115 > 0) goto L111;
        if (r18 == false) goto L126;
        long r116 = r113.zza;     // Catch: Throwable -> L295
        zzg();     // Catch: Throwable -> L295
        long r117 = r116 - ((long) ((Integer) zzel.zzl.zza(null)).intValue());     // Catch: Throwable -> L295
        if (r117 <= 0) goto L126;
        if ((r117 % 1000) != 1) goto L122;
        zzaz().zzd().zzc("Data loss. Too many public events logged. appId, count", zzey.zzn(r10), Long.valueOf(r113.zza));     // Catch: Throwable -> L295
    L122:
        zzv().zzN(this.zzF, r10, 16, "_ev", r12.zza, 0);     // Catch: Throwable -> L295
        zzal r20 = this.zze;     // Catch: Throwable -> L295
        zzak(r20);     // Catch: Throwable -> L295
        r20.zzC();     // Catch: Throwable -> L295
        zzal r21 = this.zze;
        zzak(r21);
        r21.zzx();
        return;
    L126:
        if (r19 == false) goto L135;
        long r118 = r113.zzd - ((long) Math.max(0, Math.min(1000000, zzg().zze(r36.zza, zzel.zzk))));     // Catch: Throwable -> L295
        if (r118 <= 0) goto L135;
        if (r118 != 1) goto L132;
        zzaz().zzd().zzc("Too many error events logged. appId, count", zzey.zzn(r10), Long.valueOf(r113.zzd));     // Catch: Throwable -> L295
    L132:
        zzal r22 = this.zze;     // Catch: Throwable -> L295
        zzak(r22);     // Catch: Throwable -> L295
        r22.zzC();     // Catch: Throwable -> L295
        zzal r23 = this.zze;
        zzak(r23);
        r23.zzx();
        return;
    L135:
        Bundle r24 = r12.zzb.zzc();     // Catch: Throwable -> L295
        zzv().zzO(r24, "_o", r12.zzc);     // Catch: Throwable -> L295
        if (zzv().zzae(r10) == false) goto L140;
        zzv().zzO(r24, "_dbg", 1L);     // Catch: Throwable -> L295
        zzv().zzO(r24, "_r", 1L);     // Catch: Throwable -> L295
    L140:
        if ("_s".equals(r12.zza) == false) goto L146;
        zzal r25 = this.zze;     // Catch: Throwable -> L295
        zzak(r25);     // Catch: Throwable -> L295
        zzln r26 = r25.zzp(r36.zza, "_sno");     // Catch: Throwable -> L295
        if (r26 == null) goto L146;
        if ((r26.zze instanceof Long) == false) goto L146;
        zzv().zzO(r24, "_sno", r26.zze);     // Catch: Throwable -> L295
    L146:
        zzal r27 = this.zze;     // Catch: Throwable -> L295
        zzak(r27);     // Catch: Throwable -> L295
        Preconditions.checkNotEmpty(r10);     // Catch: Throwable -> L295
        r27.zzg();     // Catch: Throwable -> L295
        r27.zzW();     // Catch: Throwable -> L295
        long r28 = r27.zzh().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{r10, String.valueOf(Math.max(0, Math.min(1000000, r27.zzs.zzf().zze(r10, zzel.zzo))))});     // Catch: SQLiteException -> L151 Throwable -> L295
    L158:
        if (r28 <= 0) goto L160;
        zzaz().zzk().zzc("Data lost. Too many events stored on disk, deleted. appId", zzey.zzn(r10), Long.valueOf(r28));     // Catch: Throwable -> L295
    L160:
        zzaq r29 = new zzaq(this.zzn, r12.zzc, r10, r12.zza, r12.zzd, 0, r24);     // Catch: Throwable -> L295
        zzal r30 = this.zze;     // Catch: Throwable -> L295
        zzak(r30);     // Catch: Throwable -> L295
        zzar r31 = r30.zzn(r10, r29.zzb);     // Catch: Throwable -> L295
        if (r31 != null) goto L169;
        zzal r32 = this.zze;     // Catch: Throwable -> L295
        zzak(r32);     // Catch: Throwable -> L295
        if (r32.zzf(r10) < zzg().zzb(r10)) goto L168;
        if (r18 == false) goto L168;
        zzaz().zzd().zzd("Too many event names used, ignoring event. appId, name, supported count", zzey.zzn(r10), this.zzn.zzj().zzd(r29.zzb), Integer.valueOf(zzg().zzb(r10)));     // Catch: Throwable -> L295
        zzv().zzN(this.zzF, r10, 8, null, null, 0);     // Catch: Throwable -> L295
        zzal r33 = this.zze;
        zzak(r33);
        r33.zzx();
        return;
    L168:
        zzar r34 = new zzar(r10, r29.zzb, 0, 0, 0, r29.zzd, 0, null, null, null, null);     // Catch: Throwable -> L295
    L170:
        zzal r37 = this.zze;     // Catch: Throwable -> L295
        zzak(r37);     // Catch: Throwable -> L295
        r37.zzE(r34);     // Catch: Throwable -> L295
        zzaA().zzg();     // Catch: Throwable -> L295
        zzB();     // Catch: Throwable -> L295
        Preconditions.checkNotNull(r29);     // Catch: Throwable -> L295
        Preconditions.checkNotNull(r36);     // Catch: Throwable -> L295
        Preconditions.checkNotEmpty(r29.zza);     // Catch: Throwable -> L295
        Preconditions.checkArgument(r29.zza.equals(r36.zza));     // Catch: Throwable -> L295
        com.google.android.gms.internal.measurement.zzgb r38 = com.google.android.gms.internal.measurement.zzgc.zzu();     // Catch: Throwable -> L295
        r38.zzae(1);     // Catch: Throwable -> L295
        r38.zzaa("android");     // Catch: Throwable -> L295
        if (TextUtils.isEmpty(r36.zza) == true) goto L174;
        r38.zzE(r36.zza);     // Catch: Throwable -> L295
    L174:
        if (TextUtils.isEmpty(r36.zzd) == true) goto L177;
        r38.zzG(r36.zzd);     // Catch: Throwable -> L295
    L177:
        if (TextUtils.isEmpty(r36.zzc) == true) goto L179;
        r38.zzH(r36.zzc);     // Catch: Throwable -> L295
    L179:
        zzpp.zzc();     // Catch: Throwable -> L295
        if (zzg().zzs(null, zzel.zzaH) == true) goto L182;
    L184:
        long r39 = r36.zzj;     // Catch: Throwable -> L295
        if (r39 == (-2147483648L)) goto L187;
        r38.zzI((int) r39);     // Catch: Throwable -> L295
    L187:
        r38.zzW(r36.zze);     // Catch: Throwable -> L295
        if (TextUtils.isEmpty(r36.zzb) == true) goto L190;
        r38.zzV(r36.zzb);     // Catch: Throwable -> L295
    L190:
        r38.zzM(zzh((String) Preconditions.checkNotNull(r36.zza)).zzc(zzah.zzb(r36.zzv)).zzh());     // Catch: Throwable -> L295
        if (TextUtils.isEmpty(r38.zzar()) == true) goto L193;
    L195:
        long r40 = r36.zzf;     // Catch: Throwable -> L295
        if (r40 == 0) goto L198;
        r38.zzN(r40);     // Catch: Throwable -> L295
    L198:
        r38.zzQ(r36.zzs);     // Catch: Throwable -> L295
        zzlk r41 = this.zzi;     // Catch: Throwable -> L295
        zzak(r41);     // Catch: Throwable -> L295
        Map r42 = zzel.zzc(r41.zzf.zzn.zzav());     // Catch: Throwable -> L295
        if (r42 != null) goto L201;
    L219:
        ArrayList r119 = null;
    L220:
        if (r119 == null) goto L222;
        r38.zzh(r119);     // Catch: Throwable -> L295
    L222:
        zzah r43 = zzh((String) Preconditions.checkNotNull(r36.zza)).zzc(zzah.zzb(r36.zzv));     // Catch: Throwable -> L295
        zzag r44 = zzag.zza;     // Catch: Throwable -> L295
        if (r43.zzi(r44) == false) goto L231;
        Pair r120 = this.zzk.zzd(r36.zza, r43);     // Catch: Throwable -> L295
        if (TextUtils.isEmpty((CharSequence) r120.first) == true) goto L231;
        if (r36.zzo == false) goto L231;
        r38.zzaf((String) r120.first);     // Catch: Throwable -> L295
        Object r121 = r120.second;     // Catch: Throwable -> L295
        if (r121 == null) goto L231;
        r38.zzY(((Boolean) r121).booleanValue());     // Catch: Throwable -> L295
    L231:
        this.zzn.zzg().zzu();     // Catch: Throwable -> L295
        r38.zzO(Build.MODEL);     // Catch: Throwable -> L295
        this.zzn.zzg().zzu();     // Catch: Throwable -> L295
        r38.zzZ(Build.VERSION.RELEASE);     // Catch: Throwable -> L295
        r38.zzak((int) this.zzn.zzg().zzb());     // Catch: Throwable -> L295
        r38.zzao(this.zzn.zzg().zzc());     // Catch: Throwable -> L295
        zzaf r122 = zzg();     // Catch: Throwable -> L295
        zzek r123 = zzel.zzah;     // Catch: Throwable -> L295
        if (r122.zzs(null, r123) == true) goto L235;
        r38.zzD(r36.zzl);     // Catch: Throwable -> L295
    L235:
        if (this.zzn.zzJ() == false) goto L239;
        r38.zzaq();     // Catch: Throwable -> L295
        if (TextUtils.isEmpty(null) == true) goto L239;
        r38.zzP(null);     // Catch: Throwable -> L295
    L239:
        zzal r124 = this.zze;     // Catch: Throwable -> L295
        zzak(r124);     // Catch: Throwable -> L295
        zzg r125 = r124.zzj(r36.zza);     // Catch: Throwable -> L295
        if (r125 != null) goto L249;
        r125 = new zzg(this.zzn, r36.zza);     // Catch: Throwable -> L295
        r125.zzI(zzw(r43));     // Catch: Throwable -> L295
        r125.zzW(r36.zzk);     // Catch: Throwable -> L295
        r125.zzX(r36.zzb);     // Catch: Throwable -> L295
        if (r43.zzi(r44) == false) goto L244;
        r125.zzaf(this.zzk.zzf(r36.zza));     // Catch: Throwable -> L295
    L244:
        r125.zzab(0);     // Catch: Throwable -> L295
        r125.zzac(0);     // Catch: Throwable -> L295
        r125.zzaa(0);     // Catch: Throwable -> L295
        r125.zzK(r36.zzc);     // Catch: Throwable -> L295
        r125.zzL(r36.zzj);     // Catch: Throwable -> L295
        r125.zzJ(r36.zzd);     // Catch: Throwable -> L295
        r125.zzY(r36.zze);     // Catch: Throwable -> L295
        r125.zzT(r36.zzf);     // Catch: Throwable -> L295
        r125.zzad(r36.zzh);     // Catch: Throwable -> L295
        if (zzg().zzs(null, r123) == true) goto L247;
        r125.zzH(r36.zzl);     // Catch: Throwable -> L295
    L247:
        r125.zzU(r36.zzs);     // Catch: Throwable -> L295
        zzal r45 = this.zze;     // Catch: Throwable -> L295
        zzak(r45);     // Catch: Throwable -> L295
        r45.zzD(r125);     // Catch: Throwable -> L295
    L249:
        if (r43.zzi(zzag.zzb) == false) goto L254;
        if (TextUtils.isEmpty(r125.zzu()) == true) goto L254;
        r38.zzF((String) Preconditions.checkNotNull(r125.zzu()));     // Catch: Throwable -> L295
    L254:
        if (TextUtils.isEmpty(r125.zzx()) == true) goto L256;
        r38.zzU((String) Preconditions.checkNotNull(r125.zzx()));     // Catch: Throwable -> L295
    L256:
        zzal r46 = this.zze;     // Catch: Throwable -> L295
        zzak(r46);     // Catch: Throwable -> L295
        List r47 = r46.zzu(r36.zza);     // Catch: Throwable -> L295
        int r126 = 0;
    L258:
        if (r126 >= r47.size()) goto L306;
        com.google.android.gms.internal.measurement.zzgk r48 = com.google.android.gms.internal.measurement.zzgl.zzd();     // Catch: Throwable -> L295
        r48.zzf(((zzln) r47.get(r126)).zzc);     // Catch: Throwable -> L295
        r48.zzg(((zzln) r47.get(r126)).zzd);     // Catch: Throwable -> L295
        zzlk r49 = this.zzi;     // Catch: Throwable -> L295
        zzak(r49);     // Catch: Throwable -> L295
        r49.zzu(r48, ((zzln) r47.get(r126)).zze);     // Catch: Throwable -> L295
        r38.zzl(r48);     // Catch: Throwable -> L295
        r126 = r126 + 1;
        goto L258
    L306:
        zzal r50 = this.zze;     // Catch: IOException -> L289 Throwable -> L295
        zzak(r50);     // Catch: IOException -> L289 Throwable -> L295
        com.google.android.gms.internal.measurement.zzgc r51 = (com.google.android.gms.internal.measurement.zzgc) r38.zzaE();     // Catch: IOException -> L289 Throwable -> L295
        r50.zzg();     // Catch: IOException -> L289 Throwable -> L295
        r50.zzW();     // Catch: IOException -> L289 Throwable -> L295
        Preconditions.checkNotNull(r51);     // Catch: IOException -> L289 Throwable -> L295
        Preconditions.checkNotEmpty(r51.zzy());     // Catch: IOException -> L289 Throwable -> L295
        byte[] r52 = r51.zzby();     // Catch: IOException -> L289 Throwable -> L295
        zzlk r127 = r50.zzf.zzi;     // Catch: IOException -> L289 Throwable -> L295
        zzak(r127);     // Catch: IOException -> L289 Throwable -> L295
        long r128 = r127.zzd(r52);     // Catch: IOException -> L289 Throwable -> L295
        ContentValues r129 = new ContentValues();     // Catch: IOException -> L289 Throwable -> L295
        r129.put(HiAnalyticsConstant.BI_KEY_APP_ID, r51.zzy());     // Catch: IOException -> L289 Throwable -> L295
        String r130 = r4;
        r129.put(r130, Long.valueOf(r128));     // Catch: IOException -> L289 Throwable -> L295
        r129.put("metadata", r52);     // Catch: IOException -> L289 Throwable -> L295
        r50.zzh().insertWithOnConflict("raw_events_metadata", null, r129, 4);     // Catch: SQLiteException -> L285 IOException -> L289 Throwable -> L295
        zzal r53 = this.zze;     // Catch: Throwable -> L295
        zzak(r53);     // Catch: Throwable -> L295
        zzas r54 = new zzas(r29.zzf);     // Catch: Throwable -> L295
    L265:
        if (r54.hasNext() == false) goto L269;
        if ("_r".equals(r54.zza()) == false) goto L265;
    L268:
        int r131 = 1;
    L275:
        r53.zzg();     // Catch: Throwable -> L295
        r53.zzW();     // Catch: Throwable -> L295
        Preconditions.checkNotNull(r29);     // Catch: Throwable -> L295
        Preconditions.checkNotEmpty(r29.zza);     // Catch: Throwable -> L295
        zzlk r55 = r53.zzf.zzi;     // Catch: Throwable -> L295
        zzak(r55);     // Catch: Throwable -> L295
        byte[] r56 = r55.zzj(r29).zzby();     // Catch: Throwable -> L295
        ContentValues r57 = new ContentValues();     // Catch: Throwable -> L295
        r57.put(HiAnalyticsConstant.BI_KEY_APP_ID, r29.zza);     // Catch: Throwable -> L295
        r57.put("name", r29.zzb);     // Catch: Throwable -> L295
        r57.put("timestamp", Long.valueOf(r29.zzd));     // Catch: Throwable -> L295
        r57.put(r130, Long.valueOf(r128));     // Catch: Throwable -> L295
        r57.put(RemoteMessageConst.DATA, r56);     // Catch: Throwable -> L295
        r57.put("realtime", Integer.valueOf(r131));     // Catch: Throwable -> L295
    L282:
        e = move-exception;
        r53.zzs.zzaz().zzd().zzc("Error storing raw event. appId", zzey.zzn(r29.zza), e);     // Catch: Throwable -> L295
    L292:
        zzal r58 = this.zze;     // Catch: Throwable -> L295
        zzak(r58);     // Catch: Throwable -> L295
        r58.zzC();     // Catch: Throwable -> L295
        zzal r59 = this.zze;
        zzak(r59);
        r59.zzx();
        zzaf();
        zzaz().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - r8) + 500000) / 1000000));
        return;
    L277:
        if (r53.zzh().insert("raw_events", null, r57) != (-1)) goto L281;
        r53.zzs.zzaz().zzd().zzb("Failed to insert raw event (got -1). appId", zzey.zzn(r29.zza));     // Catch: SQLiteException -> L282 Throwable -> L295
    L281:
        this.zza = 0;     // Catch: Throwable -> L295
        goto L292
    L269:
        zzfz r60 = this.zzc;     // Catch: Throwable -> L295
        zzak(r60);     // Catch: Throwable -> L295
        boolean r61 = r60.zzq(r29.zza, r29.zzb);     // Catch: Throwable -> L295
        zzal r62 = this.zze;     // Catch: Throwable -> L295
        zzak(r62);     // Catch: Throwable -> L295
        zzaj r63 = r62.zzl(zza(), r29.zza, false, false, false, false, false);     // Catch: Throwable -> L295
        if (r61 == true) goto L272;
    L274:
        r131 = 0;
        goto L275
    L272:
        if (r63.zze >= zzg().zze(r29.zza, zzel.zzn)) goto L274;
    L285:
        e = move-exception;
        r50.zzs.zzaz().zzd().zzc("Error storing raw event metadata. appId", zzey.zzn(r51.zzy()), e);     // Catch: IOException -> L289 Throwable -> L295
        throw e;     // Catch: IOException -> L289 Throwable -> L295
    L289:
        e = move-exception;
        zzaz().zzd().zzc("Data loss. Failed to insert raw event metadata. appId", zzey.zzn(r38.zzaq()), e);     // Catch: Throwable -> L295
        goto L292
    L201:
        if (r42.size() == 0) goto L219;
        r119 = new ArrayList();     // Catch: Throwable -> L295
        int r132 = ((Integer) zzel.zzO.zza(null)).intValue();     // Catch: Throwable -> L295
        Iterator r64 = r42.entrySet().iterator();     // Catch: Throwable -> L295
    L205:
        if (r64.hasNext() == false) goto L218;
        Map.Entry r133 = (Map.Entry) r64.next();     // Catch: Throwable -> L295
        if (((String) r133.getKey()).startsWith("measurement.id.") == false) goto L205;
        int r134 = Integer.parseInt((String) r133.getValue());     // Catch: NumberFormatException -> L214 Throwable -> L295
        if (r134 == 0) goto L205;
        r119.add(Integer.valueOf(r134));     // Catch: NumberFormatException -> L214 Throwable -> L295
        if (r119.size() < r132) goto L205;
        r41.zzs.zzaz().zzk().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(r119.size()));     // Catch: NumberFormatException -> L214 Throwable -> L295
    L214:
        e = move-exception;
        r41.zzs.zzaz().zzk().zzb("Experiment ID NumberFormatException", e);     // Catch: Throwable -> L295
    L218:
        if (r119.size() != 0) goto L220;
    L193:
        if (TextUtils.isEmpty(r36.zzq) == true) goto L195;
        r38.zzC(r36.zzq);     // Catch: Throwable -> L295
        goto L195
    L182:
        if (TextUtils.isEmpty(r36.zzx) == true) goto L184;
        r38.zzai(r36.zzx);     // Catch: Throwable -> L295
        goto L184
    L169:
        r29 = r29.zza(this.zzn, r31.zzf);     // Catch: Throwable -> L295
        r34 = r31.zzc(r29.zzd);     // Catch: Throwable -> L295
    L151:
        e = e;
    L156:
        r27.zzs.zzaz().zzd().zzc("Error deleting over the limit events. appId", zzey.zzn(r10), e);     // Catch: Throwable -> L295
        r28 = 0;
    L153:
        e = e;
        goto L156
    L111:
        if ((r115 % 1000) != 1) goto L113;
        zzaz().zzd().zzc("Data loss. Too many events logged. appId, count", zzey.zzn(r10), Long.valueOf(r113.zzb));     // Catch: Throwable -> L295
    L113:
        zzal r65 = this.zze;     // Catch: Throwable -> L295
        zzak(r65);     // Catch: Throwable -> L295
        r65.zzC();     // Catch: Throwable -> L295
        zzal r66 = this.zze;
        zzak(r66);
        r66.zzx();
        return;
    L102:
        zzas r135 = new zzas(r110);     // Catch: Throwable -> L295
        r111 = 0;
    L104:
        if (r135.hasNext() == false) goto L108;
        Object r136 = r110.zzf(r135.zza());     // Catch: Throwable -> L295
        if ((r136 instanceof Parcelable[]) == false) goto L104;
        r111 = r111 + ((long) ((Parcelable[]) r136).length);     // Catch: Throwable -> L295
    L49:
        String r137 = r12.zzb.zzg("currency");     // Catch: Throwable -> L295
        if (r16 == false) goto L66;
        double r138 = r12.zzb.zzd("value").doubleValue() * 1000000.0d;     // Catch: Throwable -> L295
        if (r138 != 0.0d) goto L57;
        r138 = r12.zzb.zze("value").longValue() * 1000000.0d;     // Catch: Throwable -> L295
    L57:
        if (r138 <= 9.223372036854776E18d) goto L59;
    L63:
        zzaz().zzk().zzc("Data lost. Currency value is too big. appId", zzey.zzn(r10), Double.valueOf(r138));     // Catch: Throwable -> L295
        zzal r67 = this.zze;     // Catch: Throwable -> L295
        zzak(r67);     // Catch: Throwable -> L295
        r67.zzC();     // Catch: Throwable -> L295
        zzal r68 = this.zze;
        zzak(r68);
        r68.zzx();
        return;
    L59:
        if (r138 < (-9.223372036854776E18d)) goto L63;
        long r139 = Math.round(r138);     // Catch: Throwable -> L295
        if ("refund".equals(r12.zza) == false) goto L69;
        r139 = -r139;
    L69:
        if (TextUtils.isEmpty(r137) == true) goto L98;
        String r69 = r137.toUpperCase(Locale.US);     // Catch: Throwable -> L295
        if (r69.matches("[A-Z]{3}") == false) goto L98;
        String r70 = "_ltv_".concat(r69);     // Catch: Throwable -> L295
        zzal r140 = this.zze;     // Catch: Throwable -> L295
        zzak(r140);     // Catch: Throwable -> L295
        zzln r141 = r140.zzp(r10, r70);     // Catch: Throwable -> L295
        if (r141 == null) goto L78;
        Object r142 = r141.zze;     // Catch: Throwable -> L295
        if ((r142 instanceof Long) == false) goto L78;
        r4 = "metadata_fingerprint";
        r17 = r15;
        zzln r71 = new zzln(r10, r12.zzc, r70, zzaw().currentTimeMillis(), Long.valueOf(((Long) r142).longValue() + r139));     // Catch: Throwable -> L295
    L95:
        zzal r143 = this.zze;     // Catch: Throwable -> L295
        zzak(r143);     // Catch: Throwable -> L295
        if (r143.zzL(r71) == true) goto L99;
        zzaz().zzd().zzd("Too many unique user properties are set. Ignoring user property. appId", zzey.zzn(r10), this.zzn.zzj().zzf(r71.zzc), r71.zze);     // Catch: Throwable -> L295
        zzv().zzN(this.zzF, r10, 9, null, null, 0);     // Catch: Throwable -> L295
    L78:
        String r144 = r15;
        zzal r145 = this.zze;     // Catch: Throwable -> L295
        zzak(r145);     // Catch: Throwable -> L295
        int r72 = zzg().zze(r10, zzel.zzD) - 1;     // Catch: Throwable -> L295
        Preconditions.checkNotEmpty(r10);     // Catch: Throwable -> L295
        r145.zzg();     // Catch: Throwable -> L295
        r145.zzW();     // Catch: Throwable -> L295
        SQLiteDatabase r146 = r145.zzh();     // Catch: SQLiteException -> L89 Throwable -> L295
        String r210 = r144;
        String[] r147 = new String[3];     // Catch: SQLiteException -> L87 Throwable -> L295
        r147[0] = r10;     // Catch: SQLiteException -> L87 Throwable -> L295
        r147[1] = r10;     // Catch: SQLiteException -> L87 Throwable -> L295
        r4 = "metadata_fingerprint";
        r147[2] = String.valueOf(r72);     // Catch: SQLiteException -> L85 Throwable -> L295
        r146.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", r147);     // Catch: SQLiteException -> L85 Throwable -> L295
    L94:
        r17 = r210;
        r71 = new zzln(r10, r12.zzc, r70, zzaw().currentTimeMillis(), Long.valueOf(r139));     // Catch: Throwable -> L295
    L85:
        e = e;
    L93:
        r145.zzs.zzaz().zzd().zzc("Error pruning currencies. appId", zzey.zzn(r10), e);     // Catch: Throwable -> L295
    L87:
        e = e;
    L89:
        e = e;
        r210 = r144;
    L98:
        r17 = r15;
        goto L99
    L66:
        r15 = "_err";
        r139 = r12.zzb.zze("value").longValue();     // Catch: Throwable -> L295
        goto L69
    L37:
        if ("purchase".equals(r12.zza) == true) goto L42;
        if ("refund".equals(r12.zza) == true) goto L42;
        r16 = false;
    L295:
        th = move-exception;
        zzal r73 = this.zze;
        zzak(r73);
        r73.zzx();
        throw th;
    L298:
        zzd(r36);
    }

    @VisibleForTesting
    @WorkerThread
    final boolean zzY() {
        zzaA().zzg();
        FileLock r0 = this.zzw;
        if (r0 != null) goto L5;
    L9:
        this.zze.zzs.zzf();
        FileChannel r1 = new RandomAccessFile(new File(this.zzn.zzav().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        this.zzx = r1;     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        FileLock r2 = r1.tryLock();     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        this.zzw = r2;     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        if (r2 == null) goto L14;
        zzaz().zzj().zza("Storage concurrent access okay");     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        return true;
    L14:
        zzaz().zzd().zza("Storage concurrent data access panic");     // Catch: OverlappingFileLockException -> L16 IOException -> L18 FileNotFoundException -> L20
        return false;
    L20:
        e = e;
        zzew r3 = zzaz().zzd();
        String r4 = "Failed to acquire storage lock";
    L22:
        r3.zzb(r4, e);
        return false;
    L18:
        e = e;
        r3 = zzaz().zzd();
        r4 = "Failed to access storage lock file";
    L16:
        e = e;
        r3 = zzaz().zzk();
        r4 = "Storage lock already acquired";
        goto L22
    L5:
        if (r0.isValid() == false) goto L9;
        zzaz().zzj().zza("Storage concurrent access okay");
        return true;
    }

    final long zza() {
        long r0 = zzaw().currentTimeMillis();
        zzkd r2 = this.zzk;
        r2.zzW();
        r2.zzg();
        long r3 = r2.zze.zza();
        if (r3 != 0) goto L6;
        r3 = ((long) r2.zzs.zzv().zzG().nextInt(86400000)) + 1;
        r2.zze.zzb(r3);
    L6:
        return ((((r0 + r3) / 1000) / 60) / 60) / 24;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    public final zzgf zzaA() {
        return ((zzgi) Preconditions.checkNotNull(this.zzn)).zzaA();
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    public final Context zzav() {
        return this.zzn.zzav();
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    public final Clock zzaw() {
        return ((zzgi) Preconditions.checkNotNull(this.zzn)).zzaw();
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    public final zzaa zzax() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzhd
    public final zzey zzaz() {
        return ((zzgi) Preconditions.checkNotNull(this.zzn)).zzaz();
    }

    @WorkerThread
    final zzg zzd(zzp r11) {
        zzaA().zzg();
        zzB();
        Preconditions.checkNotNull(r11);
        Preconditions.checkNotEmpty(r11.zza);
        zzpg.zzc();
        zzlg r1 = null;
        if (zzg().zzs(r11.zza, zzel.zzaJ) == true) goto L5;
    L7:
        zzal r0 = this.zze;
        zzak(r0);
        zzg r2 = r0.zzj(r11.zza);
        zzah r3 = zzh(r11.zza).zzc(zzah.zzb(r11.zzv));
        zzag r4 = zzag.zza;
        if (r3.zzi(r4) == false) goto L10;
        String r5 = this.zzk.zzf(r11.zza);
    L11:
        if (r2 != null) goto L19;
        r2 = new zzg(this.zzn, r11.zza);
        if (r3.zzi(zzag.zzb) == false) goto L16;
        r2.zzI(zzw(r3));
    L16:
        if (r3.zzi(r4) == false) goto L44;
        r2.zzaf(r5);
    L44:
        r2.zzX(r11.zzb);
        r2.zzF(r11.zzq);
        if (TextUtils.isEmpty(r11.zzk) == true) goto L47;
        r2.zzW(r11.zzk);
    L47:
        long r6 = r11.zze;
        if (r6 == 0) goto L51;
        r2.zzY(r6);
    L51:
        if (TextUtils.isEmpty(r11.zzc) == true) goto L53;
        r2.zzK(r11.zzc);
    L53:
        r2.zzL(r11.zzj);
        String r7 = r11.zzd;
        if (r7 == null) goto L56;
        r2.zzJ(r7);
    L56:
        r2.zzT(r11.zzf);
        r2.zzad(r11.zzh);
        if (TextUtils.isEmpty(r11.zzg) == true) goto L60;
        r2.zzZ(r11.zzg);
    L60:
        if (zzg().zzs(null, zzel.zzah) == true) goto L62;
        r2.zzH(r11.zzl);
    L62:
        r2.zzG(r11.zzo);
        r2.zzae(r11.zzr);
        r2.zzU(r11.zzs);
        zzpp.zzc();
        if (zzg().zzs(null, zzel.zzaH) == false) goto L65;
        r2.zzah(r11.zzx);
    L65:
        zznz.zzc();
        if (zzg().zzs(null, zzel.zzaz) == false) goto L68;
        r2.zzag(r11.zzt);
    L72:
        if (r2.zzak() == false) goto L74;
        zzal r12 = this.zze;
        zzak(r12);
        r12.zzD(r2);
    L74:
        return r2;
    L68:
        zznz.zzc();
        if (zzg().zzs(null, zzel.zzay) == false) goto L72;
        r2.zzag(null);
        goto L72
    L19:
        if (r3.zzi(r4) == false) goto L40;
        if (r5 == null) goto L40;
        if (r5.equals(r2.zzA()) == true) goto L40;
        r2.zzaf(r5);
        zzne.zzc();
        zzaf r8 = zzg();
        zzek r9 = zzel.zzan;
        if (r8.zzs(null, r9) == true) goto L26;
    L29:
        r2.zzI(zzw(r3));
    L30:
        zzne.zzc();
        if (zzg().zzs(null, r9) == false) goto L44;
        if ("00000000-0000-0000-0000-000000000000".equals(this.zzk.zzd(r11.zza, r3).first) == true) goto L44;
        zzal r10 = this.zze;
        zzak(r10);
        if (r10.zzp(r11.zza, "_id") == null) goto L44;
        zzal r13 = this.zze;
        zzak(r13);
        if (r13.zzp(r11.zza, "_lair") != null) goto L44;
        long r14 = zzaw().currentTimeMillis();
        zzln r15 = new zzln(r11.zza, "auto", "_lair", r14, 1L);
        zzal r16 = this.zze;
        zzak(r16);
        r16.zzL(r15);
        goto L44
    L26:
        if (zzg().zzs(null, zzel.zzas) == false) goto L29;
        if ("00000000-0000-0000-0000-000000000000".equals(this.zzk.zzd(r11.zza, r3).first) == true) goto L30;
    L40:
        if (TextUtils.isEmpty(r2.zzu()) == false) goto L44;
        if (r3.zzi(zzag.zzb) == false) goto L44;
        r2.zzI(zzw(r3));
        goto L44
    L10:
        r5 = "";
        goto L11
    L5:
        if (r11.zzw.isEmpty() == true) goto L7;
        this.zzC.put(r11.zza, new zzlh(this, r11.zzw, r1));
        goto L7
    }

    public final zzz zzf() {
        zzz r0 = this.zzh;
        zzak(r0);
        return r0;
    }

    public final zzaf zzg() {
        return ((zzgi) Preconditions.checkNotNull(this.zzn)).zzf();
    }

    @WorkerThread
    final zzah zzh(String r7) {
        zzah r0 = zzah.zza;
        zzaA().zzg();
        zzB();
        zzah r1 = (zzah) this.zzB.get(r7);
        if (r1 != null) goto L19;
        zzal r2 = this.zze;
        zzak(r2);
        Preconditions.checkNotNull(r7);
        r2.zzg();
        r2.zzW();
        Cursor r5 = null;
        r5 = r2.zzh().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{r7});     // Catch: Throwable -> L11 SQLiteException -> L13
        if (r5.moveToFirst() == false) goto L9;
        String r3 = r5.getString(0);     // Catch: Throwable -> L11 SQLiteException -> L13
        r5.close();
    L10:
        zzah r4 = zzah.zzb(r3);
        zzU(r7, r4);
        return r4;
    L9:
        r5.close();
        r3 = "G1";
    L11:
        th = move-exception;
        if (r5 == null) goto L18;
        r5.close();
    L18:
        throw th;
    L13:
        e = move-exception;
        r2.zzs.zzaz().zzd().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);     // Catch: Throwable -> L11
        throw e;     // Catch: Throwable -> L11
    L19:
        return r1;
    }

    public final zzal zzi() {
        zzal r0 = this.zze;
        zzak(r0);
        return r0;
    }

    public final zzet zzj() {
        return this.zzn.zzj();
    }

    public final zzfe zzl() {
        zzfe r0 = this.zzd;
        zzak(r0);
        return r0;
    }

    public final zzfg zzm() {
        zzfg r0 = this.zzf;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzfz zzo() {
        zzfz r0 = this.zzc;
        zzak(r0);
        return r0;
    }

    final zzgi zzq() {
        return this.zzn;
    }

    public final zzis zzr() {
        zzis r0 = this.zzj;
        zzak(r0);
        return r0;
    }

    public final zzkd zzs() {
        return this.zzk;
    }

    public final zzlk zzu() {
        zzlk r0 = this.zzi;
        zzak(r0);
        return r0;
    }

    public final zzlp zzv() {
        return ((zzgi) Preconditions.checkNotNull(this.zzn)).zzv();
    }

    @WorkerThread
    final String zzw(zzah r5) {
        if (r5.zzi(zzag.zzb) == false) goto L6;
        byte[] r6 = new byte[16];
        zzv().zzG().nextBytes(r6);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, r6)});
    L6:
        return null;
    }

    final String zzx(zzp r5) {
        Future r0 = zzaA().zzh(new zzlb(this, r5));
        return (String) r0.get(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
    L9:
        e = move-exception;
        zzaz().zzd().zzc("Failed to get app instance id. appId", zzey.zzn(r5.zza), e);
        return null;
    }

    @WorkerThread
    final void zzz(Runnable r2) {
        zzaA().zzg();
        if (this.zzq != null) goto L5;
        this.zzq = new ArrayList();
    L5:
        this.zzq.add(r2);
    }
}
