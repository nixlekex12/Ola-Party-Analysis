package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzv {
    final /* synthetic */ zzz zza;
    private com.google.android.gms.internal.measurement.zzfs zzb;
    private Long zzc;
    private long zzd;

    /* synthetic */ zzv(zzz r1, zzu r2) {
        this.zza = r1;
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01df: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:66:0x01df */
    final com.google.android.gms.internal.measurement.zzfs zza(String r18, com.google.android.gms.internal.measurement.zzfs r19) {
        String r0 = r19.zzh();
        List r9 = r19.zzi();
        this.zza.zzf.zzu();
        Long r4 = (Long) zzlk.zzC(r19, "_eid");
        if (r4 != null) goto L5;
    L77:
        com.google.android.gms.internal.measurement.zzfr r2 = (com.google.android.gms.internal.measurement.zzfr) r19.zzbB();
        r2.zzi(r0);
        r2.zzg();
        r2.zzd(r9);
        return (com.google.android.gms.internal.measurement.zzfs) r2.zzaE();
    L5:
        if (r0.equals("_ep") == false) goto L70;
        Preconditions.checkNotNull(r4);
        this.zza.zzf.zzu();
        String r10 = (String) zzlk.zzC(r19, "_en");
        if (TextUtils.isEmpty(r10) == false) goto L11;
        this.zza.zzs.zzaz().zzh().zzb("Extra parameter without an event name. eventId", r4);
        return null;
    L11:
        if (this.zzb != null) goto L13;
    L16:
        zzal r13 = this.zza.zzf.zzi();
        r13.zzg();
        r13.zzW();
        Cursor r14 = r13.zzh().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{r18, r4.toString()});     // Catch: Throwable -> L31 SQLiteException -> L33
    L29:
        e = e;
    L35:
        r13.zzs.zzaz().zzd().zzb("Error selecting main event", e);     // Catch: Throwable -> L65
        if (r14 == null) goto L38;
    L37:
        r14.close();
    L38:
        Pair r1 = null;
    L39:
        if (r1 == null) goto L63;
        Object r5 = r1.first;
        if (r5 == null) goto L63;
        this.zzb = (com.google.android.gms.internal.measurement.zzfs) r5;
        this.zzd = ((Long) r1.second).longValue();
        this.zza.zzf.zzu();
        this.zzc = (Long) zzlk.zzC(this.zzb, "_eid");
    L44:
        long r12 = this.zzd - 1;
        this.zzd = r12;
        if (r12 > 0) goto L51;
        zzal r3 = this.zza.zzf.zzi();
        r3.zzg();
        r3.zzs.zzaz().zzj().zzb("Clearing complex main event info. appId", r18);
        r3.zzh().execSQL("delete from main_event_params where app_id=?", new String[]{r18});     // Catch: SQLiteException -> L49
    L52:
        ArrayList r6 = new ArrayList();
        Iterator r7 = this.zzb.zzi().iterator();
    L54:
        if (r7.hasNext() == false) goto L59;
        com.google.android.gms.internal.measurement.zzfw r8 = (com.google.android.gms.internal.measurement.zzfw) r7.next();
        this.zza.zzf.zzu();
        if (zzlk.zzB(r19, r8.zzg()) != null) goto L54;
        r6.add(r8);
        goto L54
    L59:
        if (r6.isEmpty() == true) goto L61;
        r6.addAll(r9);
        r9 = r6;
    L62:
        r0 = r10;
        goto L77
    L61:
        this.zza.zzs.zzaz().zzh().zzb("No unique parameters in main event. eventName", r10);
    L49:
        e = move-exception;
        r3.zzs.zzaz().zzd().zzb("Error clearing complex main event", e);
        goto L52
    L51:
        this.zza.zzf.zzi().zzJ(r18, r4, this.zzd, this.zzb);
    L63:
        this.zza.zzs.zzaz().zzh().zzc("Extra parameter without existing main event. eventName, eventId", r10, r4);
        return null;
    L19:
        if (r14.moveToFirst() == true) goto L80;
        r13.zzs.zzaz().zzj().zza("Main event not found");     // Catch: SQLiteException -> L29 Throwable -> L65
        r14.close();
        r1 = null;
        goto L39
    L80:
        r1 = Pair.create((com.google.android.gms.internal.measurement.zzfs) ((com.google.android.gms.internal.measurement.zzfr) zzlk.zzl(com.google.android.gms.internal.measurement.zzfs.zze(), r14.getBlob(0))).zzaE(), Long.valueOf(r14.getLong(1)));     // Catch: SQLiteException -> L29 Throwable -> L65
        r14.close();
    L26:
        e = move-exception;
        r13.zzs.zzaz().zzd().zzd("Failed to merge main event. appId, eventId", zzey.zzn(r18), r4, e);     // Catch: SQLiteException -> L29 Throwable -> L65
        goto L37
    L65:
        th = th;
        Cursor r11 = r14;
    L67:
        if (r11 == null) goto L69;
        r11.close();
    L69:
        throw th;
    L33:
        e = e;
        r14 = null;
    L31:
        th = th;
        r11 = null;
        goto L67
    L13:
        if (this.zzc == null) goto L16;
        if (r4.longValue() == this.zzc.longValue()) goto L44;
    L70:
        this.zzc = r4;
        this.zzb = r19;
        this.zza.zzf.zzu();
        Object r15 = 0L;
        Object r16 = zzlk.zzC(r19, "_epc");
        if (r16 == null) goto L73;
        r15 = r16;
    L73:
        long r17 = ((Long) r15).longValue();
        this.zzd = r17;
        if (r17 > 0) goto L76;
        this.zza.zzs.zzaz().zzh().zzb("Complex event with zero extra param count. eventName", r0);
        goto L77
    L76:
        this.zza.zzf.zzi().zzJ(r18, (Long) Preconditions.checkNotNull(r4), this.zzd, r19);
        goto L77
    }
}
