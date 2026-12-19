package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import androidx.collection.f;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzpg;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfz extends zzkw implements zzae {

    @VisibleForTesting
    final Map zza;

    @VisibleForTesting
    final Map zzb;

    @VisibleForTesting
    final Map zzc;

    @VisibleForTesting
    final f zzd;
    final com.google.android.gms.internal.measurement.zzr zze;
    private final Map zzg;
    private final Map zzh;
    private final Map zzi;
    private final Map zzj;
    private final Map zzk;
    private final Map zzl;

    zzfz(zzli r2) {
        super(r2);
        this.zzg = new a();
        this.zza = new a();
        this.zzb = new a();
        this.zzc = new a();
        this.zzh = new a();
        this.zzj = new a();
        this.zzk = new a();
        this.zzl = new a();
        this.zzi = new a();
        this.zzd = new zzfw(this, 20);
        this.zze = new zzfx(this);
    }

    @WorkerThread
    private final com.google.android.gms.internal.measurement.zzfe zzA(String r8, byte[] r9) {
        if (r9 == null) goto L5;
        com.google.android.gms.internal.measurement.zzfe r10 = (com.google.android.gms.internal.measurement.zzfe) ((com.google.android.gms.internal.measurement.zzfd) zzlk.zzl(com.google.android.gms.internal.measurement.zzfe.zze(), r9)).zzaE();     // Catch: Throwable -> L15 com.google.android.gms.internal.measurement.zzkm -> L18
        zzew r1 = this.zzs.zzaz().zzj();     // Catch: Throwable -> L15 com.google.android.gms.internal.measurement.zzkm -> L18
        String r4 = null;
        if (r10.zzs() == false) goto L9;
        Long r3 = Long.valueOf(r10.zzc());     // Catch: Throwable -> L15 com.google.android.gms.internal.measurement.zzkm -> L18
    L11:
        if (r10.zzr() == false) goto L13;
        r4 = r10.zzh();     // Catch: Throwable -> L15 com.google.android.gms.internal.measurement.zzkm -> L18
    L13:
        r1.zzc("Parsed config. version, gmp_app_id", r3, r4);     // Catch: Throwable -> L15 com.google.android.gms.internal.measurement.zzkm -> L18
        return r10;
    L9:
        r3 = null;
    L15:
        e = move-exception;
        this.zzs.zzaz().zzk().zzc("Unable to merge remote config. appId", zzey.zzn(r8), e);
        return com.google.android.gms.internal.measurement.zzfe.zzg();
    L5:
        return com.google.android.gms.internal.measurement.zzfe.zzg();
    }

    private final void zzB(String r10, com.google.android.gms.internal.measurement.zzfd r11) {
        HashSet r0 = new HashSet();
        a r1 = new a();
        a r2 = new a();
        a r3 = new a();
        if (r11 == null) goto L38;
        zzpg.zzc();
        int r5 = 0;
        if (this.zzs.zzf().zzs(null, zzel.zzaB) == false) goto L11;
        Iterator r4 = r11.zzg().iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        r0.add(((com.google.android.gms.internal.measurement.zzfa) r4.next()).zzb());
    L11:
        if (r5 >= r11.zza()) goto L38;
        com.google.android.gms.internal.measurement.zzfb r6 = (com.google.android.gms.internal.measurement.zzfb) r11.zzb(r5).zzbB();
        if (TextUtils.isEmpty(r6.zzc()) == false) goto L15;
        this.zzs.zzaz().zzk().zza("EventConfig contained null event name");
    L37:
        r5 = r5 + 1;
        goto L11
    L15:
        String r7 = r6.zzc();
        String r8 = zzhf.zzb(r6.zzc());
        if (TextUtils.isEmpty(r8) == true) goto L19;
        r6.zzb(r8);
        r11.zzd(r5, r6);
    L19:
        if (r6.zzf() == false) goto L24;
        if (r6.zzd() == false) goto L24;
        r1.put(r7, Boolean.TRUE);
    L24:
        if (r6.zzg() == false) goto L29;
        if (r6.zze() == false) goto L29;
        r2.put(r6.zzc(), Boolean.TRUE);
    L29:
        if (r6.zzh() == false) goto L37;
        if (r6.zza() >= 2) goto L33;
    L36:
        this.zzs.zzaz().zzk().zzc("Invalid sampling rate. Event name, sample rate", r6.zzc(), Integer.valueOf(r6.zza()));
        goto L37
    L33:
        if (r6.zza() > 65535) goto L36;
        r3.put(r6.zzc(), Integer.valueOf(r6.zza()));
    L38:
        this.zza.put(r10, r0);
        this.zzb.put(r10, r1);
        this.zzc.put(r10, r2);
        this.zzi.put(r10, r3);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0122: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:36:0x0122 */
    @WorkerThread
    private final void zzC(String r13) {
        zzW();
        zzg();
        Preconditions.checkNotEmpty(r13);
        if (this.zzh.get(r13) != null) goto L40;
        zzal r0 = this.zzf.zzi();
        Preconditions.checkNotEmpty(r13);
        r0.zzg();
        r0.zzW();
        Cursor r1 = null;
        String r2 = null;
        Cursor r3 = r0.zzh().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{r13}, null, null, null);     // Catch: Throwable -> L22 SQLiteException -> L24
    L20:
        SQLiteException e = e;
    L26:
        r0.zzs.zzaz().zzd().zzc("Error querying remote config. appId", zzey.zzn(r13), e);     // Catch: Throwable -> L35
        if (r3 == null) goto L29;
    L28:
        r3.close();
    L29:
        zzai r6 = null;
    L30:
        if (r6 != null) goto L34;
        this.zzg.put(r13, null);
        this.zzb.put(r13, null);
        this.zza.put(r13, null);
        this.zzc.put(r13, null);
        this.zzh.put(r13, null);
        this.zzj.put(r13, null);
        this.zzk.put(r13, null);
        this.zzl.put(r13, null);
        Map r4 = this.zzi;
    L32:
        r4.put(r13, r2);
        return;
    L34:
        com.google.android.gms.internal.measurement.zzfd r5 = (com.google.android.gms.internal.measurement.zzfd) zzA(r13, r6.zza).zzbB();
        zzB(r13, r5);
        this.zzg.put(r13, zzE((com.google.android.gms.internal.measurement.zzfe) r5.zzaE()));
        this.zzh.put(r13, (com.google.android.gms.internal.measurement.zzfe) r5.zzaE());
        zzD(r13, (com.google.android.gms.internal.measurement.zzfe) r5.zzaE());
        this.zzj.put(r13, r5.zze());
        this.zzk.put(r13, r6.zzb);
        r4 = this.zzl;
        r2 = r6.zzc;
        goto L32
    L7:
        if (r3.moveToFirst() == false) goto L28;
        byte[] r7 = r3.getBlob(0);     // Catch: SQLiteException -> L20 Throwable -> L35
        String r8 = r3.getString(1);     // Catch: SQLiteException -> L20 Throwable -> L35
        if (r0.zzs.zzf().zzs(null, zzel.zzaM) == false) goto L12;
        String r9 = r3.getString(2);     // Catch: SQLiteException -> L20 Throwable -> L35
    L14:
        if (r3.moveToNext() == false) goto L16;
        r0.zzs.zzaz().zzd().zzb("Got multiple records for app config, expected one. appId", zzey.zzn(r13));     // Catch: SQLiteException -> L20 Throwable -> L35
    L16:
        if (r7 == null) goto L28;
        r6 = new zzai(r7, r8, r9);     // Catch: SQLiteException -> L20 Throwable -> L35
        r3.close();
        goto L30
    L12:
        r9 = null;
        goto L14
    L35:
        th = th;
        r1 = r2;
    L37:
        if (r1 == null) goto L39;
        r1.close();
    L39:
        throw th;
    L24:
        e = move-exception;
        e = e;
        r3 = null;
    L22:
        th = th;
        goto L37
    }

    @WorkerThread
    private final void zzD(final String r4, com.google.android.gms.internal.measurement.zzfe r5) {
        if (r5.zza() == 0) goto L13;
        this.zzs.zzaz().zzj().zzb("EES programs found", Integer.valueOf(r5.zza()));
        com.google.android.gms.internal.measurement.zzgs r6 = (com.google.android.gms.internal.measurement.zzgs) r5.zzm().get(0);
        com.google.android.gms.internal.measurement.zzc r0 = new com.google.android.gms.internal.measurement.zzc();     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        r0.zzd("internal.remoteConfig", new zzft(this, r4));     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        r0.zzd("internal.appMetadata", new zzfv(this, r4));     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        r0.zzd("internal.logger", new zzfs(this));     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        r0.zzc(r6);     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        this.zzd.put(r4, r0);     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        this.zzs.zzaz().zzj().zzc("EES program loaded for appId, activities", r4, Integer.valueOf(r6.zza().zza()));     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        Iterator r7 = r6.zza().zzd().iterator();     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
    L7:
        if (r7.hasNext() == false) goto L10;
        com.google.android.gms.internal.measurement.zzgq r1 = (com.google.android.gms.internal.measurement.zzgq) r7.next();     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        this.zzs.zzaz().zzj().zzb("EES program activity", r1.zzb());     // Catch: com.google.android.gms.internal.measurement.zzd -> L11
        goto L7
    L10:
        return;
    L11:
        this.zzs.zzaz().zzd().zzb("Failed to load EES program. appId", r4);
        return;
    L13:
        this.zzd.remove(r4);
    }

    private static final Map zzE(com.google.android.gms.internal.measurement.zzfe r3) {
        a r0 = new a();
        if (r3 == null) goto L8;
        Iterator r4 = r3.zzn().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        com.google.android.gms.internal.measurement.zzfi r1 = (com.google.android.gms.internal.measurement.zzfi) r4.next();
        r0.put(r1.zzb(), r1.zzc());
    L8:
        return r0;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.zzc zzd(zzfz r1, String r2) {
        r1.zzW();
        Preconditions.checkNotEmpty(r2);
        if (r1.zzo(r2) == true) goto L6;
        return null;
    L6:
        if (r1.zzh.containsKey(r2) == true) goto L8;
    L10:
        r1.zzC(r2);
    L12:
        return (com.google.android.gms.internal.measurement.zzc) r1.zzd.snapshot().get(r2);
    L8:
        if (r1.zzh.get(r2) == null) goto L10;
        r1.zzD(r2, (com.google.android.gms.internal.measurement.zzfe) r1.zzh.get(r2));
        goto L12
    }

    static /* bridge */ /* synthetic */ Map zzj(zzfz r0) {
        return r0.zzg;
    }

    @Override // com.google.android.gms.measurement.internal.zzae
    @WorkerThread
    public final String zza(String r2, String r3) {
        zzg();
        zzC(r2);
        Map r4 = (Map) this.zzg.get(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (String) r4.get(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }

    @WorkerThread
    final int zzc(String r2, String r3) {
        zzg();
        zzC(r2);
        Map r4 = (Map) this.zzi.get(r2);
        if (r4 == null) goto L9;
        Integer r5 = (Integer) r4.get(r3);
        if (r5 != null) goto L8;
        return 1;
    L8:
        return r5.intValue();
    L9:
        return 1;
    }

    @WorkerThread
    protected final com.google.android.gms.internal.measurement.zzfe zze(String r2) {
        zzW();
        zzg();
        Preconditions.checkNotEmpty(r2);
        zzC(r2);
        return (com.google.android.gms.internal.measurement.zzfe) this.zzh.get(r2);
    }

    @WorkerThread
    protected final String zzf(String r2) {
        zzg();
        return (String) this.zzl.get(r2);
    }

    @WorkerThread
    protected final String zzh(String r2) {
        zzg();
        return (String) this.zzk.get(r2);
    }

    @WorkerThread
    final String zzi(String r2) {
        zzg();
        zzC(r2);
        return (String) this.zzj.get(r2);
    }

    @WorkerThread
    final Set zzk(String r2) {
        zzg();
        zzC(r2);
        return (Set) this.zza.get(r2);
    }

    @WorkerThread
    protected final void zzl(String r3) {
        zzg();
        this.zzk.put(r3, null);
    }

    @WorkerThread
    final void zzm(String r2) {
        zzg();
        this.zzh.remove(r2);
    }

    @WorkerThread
    final boolean zzn(String r1) {
        zzg();
        com.google.android.gms.internal.measurement.zzfe r2 = zze(r1);
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.zzq();
    }

    public final boolean zzo(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        com.google.android.gms.internal.measurement.zzfe r4 = (com.google.android.gms.internal.measurement.zzfe) this.zzh.get(r3);
        if (r4 != null) goto L9;
        return false;
    L9:
        if (r4.zza() == 0) goto L12;
        return true;
    L12:
        return false;
    }

    final boolean zzp(String r2) {
        return "1".equals(zza(r2, "measurement.upload.blacklist_internal"));
    }

    @WorkerThread
    final boolean zzq(String r3, String r4) {
        zzg();
        zzC(r3);
        if (FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(r4) == false) goto L6;
        return true;
    L6:
        if ("purchase".equals(r4) == false) goto L8;
    L18:
        return true;
    L8:
        if ("refund".equals(r4) == true) goto L18;
        Map r5 = (Map) this.zzc.get(r3);
        if (r5 == null) goto L17;
        Boolean r6 = (Boolean) r5.get(r4);
        if (r6 != null) goto L16;
        return false;
    L16:
        return r6.booleanValue();
    L17:
        return false;
    }

    @WorkerThread
    final boolean zzr(String r3, String r4) {
        zzg();
        zzC(r3);
        if (zzp(r3) == false) goto L9;
        if (zzlp.zzah(r4) == false) goto L9;
        return true;
    L9:
        if (zzs(r3) == true) goto L11;
    L14:
        Map r5 = (Map) this.zzb.get(r3);
        if (r5 == null) goto L21;
        Boolean r6 = (Boolean) r5.get(r4);
        if (r6 != null) goto L20;
        return false;
    L20:
        return r6.booleanValue();
    L21:
        return false;
    L11:
        if (zzlp.zzai(r4) == false) goto L14;
        return true;
    }

    final boolean zzs(String r2) {
        return "1".equals(zza(r2, "measurement.upload.blacklist_public"));
    }

    @WorkerThread
    protected final boolean zzt(String r7, byte[] r8, String r9, String r10) {
        zzW();
        zzg();
        Preconditions.checkNotEmpty(r7);
        com.google.android.gms.internal.measurement.zzfd r0 = (com.google.android.gms.internal.measurement.zzfd) zzA(r7, r8).zzbB();
        if (r0 != null) goto L5;
        return false;
    L5:
        zzB(r7, r0);
        zzD(r7, (com.google.android.gms.internal.measurement.zzfe) r0.zzaE());
        this.zzh.put(r7, (com.google.android.gms.internal.measurement.zzfe) r0.zzaE());
        this.zzj.put(r7, r0.zze());
        this.zzk.put(r7, r9);
        this.zzl.put(r7, r10);
        this.zzg.put(r7, zzE((com.google.android.gms.internal.measurement.zzfe) r0.zzaE()));
        this.zzf.zzi().zzB(r7, new ArrayList(r0.zzf()));
        r0.zzc();     // Catch: RuntimeException -> L8
        r8 = ((com.google.android.gms.internal.measurement.zzfe) r0.zzaE()).zzby();     // Catch: RuntimeException -> L8
    L10:
        zzal r2 = this.zzf.zzi();
        Preconditions.checkNotEmpty(r7);
        r2.zzg();
        r2.zzW();
        ContentValues r3 = new ContentValues();
        r3.put("remote_config", r8);
        r3.put("config_last_modified_time", r9);
        if (r2.zzs.zzf().zzs(null, zzel.zzaM) == false) goto L22;
        r3.put("e_tag", r10);
    L22:
    L18:
        e = move-exception;
        r2.zzs.zzaz().zzd().zzc("Error storing remote config. appId", zzey.zzn(r7), e);
    L20:
        this.zzh.put(r7, (com.google.android.gms.internal.measurement.zzfe) r0.zzaE());
        return true;
    L15:
        if (r2.zzh().update("apps", r3, "app_id = ?", new String[]{r7}) != 0) goto L20;
        r2.zzs.zzaz().zzd().zzb("Failed to update remote config (got 0). appId", zzey.zzn(r7));     // Catch: SQLiteException -> L18
    L8:
        e = move-exception;
        this.zzs.zzaz().zzk().zzc("Unable to serialize reduced-size config. Storing full config instead. appId", zzey.zzn(r7), e);
        goto L10
    }

    @WorkerThread
    final boolean zzu(String r2) {
        zzg();
        zzC(r2);
        if (this.zza.get(r2) != null) goto L5;
        return false;
    L5:
        if (((Set) this.zza.get(r2)).contains("app_instance_id") == false) goto L10;
        return true;
    L10:
        return false;
    }

    @WorkerThread
    final boolean zzv(String r5) {
        zzg();
        zzC(r5);
        if (this.zza.get(r5) != null) goto L5;
    L10:
        return false;
    L5:
        if (((Set) this.zza.get(r5)).contains("device_model") == false) goto L7;
        return true;
    L7:
        if (((Set) this.zza.get(r5)).contains("device_info") == false) goto L10;
        return true;
    }

    @WorkerThread
    final boolean zzw(String r2) {
        zzg();
        zzC(r2);
        if (this.zza.get(r2) != null) goto L5;
        return false;
    L5:
        if (((Set) this.zza.get(r2)).contains("enhanced_user_id") == false) goto L10;
        return true;
    L10:
        return false;
    }

    @WorkerThread
    final boolean zzx(String r2) {
        zzg();
        zzC(r2);
        if (this.zza.get(r2) != null) goto L5;
        return false;
    L5:
        if (((Set) this.zza.get(r2)).contains("google_signals") == false) goto L10;
        return true;
    L10:
        return false;
    }

    @WorkerThread
    final boolean zzy(String r5) {
        zzg();
        zzC(r5);
        if (this.zza.get(r5) != null) goto L5;
    L10:
        return false;
    L5:
        if (((Set) this.zza.get(r5)).contains("os_version") == false) goto L7;
        return true;
    L7:
        if (((Set) this.zza.get(r5)).contains("device_info") == false) goto L10;
        return true;
    }

    @WorkerThread
    final boolean zzz(String r2) {
        zzg();
        zzC(r2);
        if (this.zza.get(r2) != null) goto L5;
        return false;
    L5:
        if (((Set) this.zza.get(r2)).contains("user_id") == false) goto L10;
        return true;
    L10:
        return false;
    }
}
