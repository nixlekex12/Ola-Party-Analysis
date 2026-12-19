package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzz extends zzkw {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzz(zzli r1) {
        super(r1);
    }

    private final zzt zzd(Integer r4) {
        if (this.zzc.containsKey(r4) == true) goto L5;
        zzt r0 = new zzt(this, this.zza, null);
        this.zzc.put(r4, r0);
        return r0;
    L5:
        return (zzt) this.zzc.get(r4);
    }

    private final boolean zzf(int r2, int r3) {
        zzt r4 = (zzt) this.zzc.get(Integer.valueOf(r2));
        if (r4 != null) goto L7;
        return false;
    L7:
        return zzt.zzb(r4).get(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v45, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v41, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    @WorkerThread
    final List zza(String r66, List r67, List r68, Long r69, Long r70) {
        String r11 = "current_results";
        Preconditions.checkNotEmpty(r66);
        Preconditions.checkNotNull(r67);
        Preconditions.checkNotNull(r68);
        this.zza = r66;
        this.zzb = new HashSet();
        this.zzc = new a();
        this.zzd = r69;
        this.zze = r70;
        Iterator r0 = r67.iterator();
    L3:
        int r12 = 0;
        int r13 = 1;
        if (r0.hasNext() == false) goto L8;
        if ("_s".equals(((com.google.android.gms.internal.measurement.zzfs) r0.next()).zzh()) == false) goto L3;
        boolean r1 = true;
    L9:
        zzoi.zzc();
        boolean r14 = this.zzs.zzf().zzs(this.zza, zzel.zzX);
        zzoi.zzc();
        boolean r15 = this.zzs.zzf().zzs(this.zza, zzel.zzW);
        if (r1 == false) goto L16;
        zzal r2 = this.zzf.zzi();
        String r3 = this.zza;
        r2.zzW();
        r2.zzg();
        Preconditions.checkNotEmpty(r3);
        ContentValues r4 = new ContentValues();
        ?? r5 = "current_session_count";
        r4.put("current_session_count", 0);
        r5 = new String[]{r3};     // Catch: SQLiteException -> L14
        r2.zzh().update("events", r4, "app_id = ?", r5);     // Catch: SQLiteException -> L14
        ?? r6 = r5;
    L14:
        e = move-exception;
        r2.zzs.zzaz().zzd().zzc("Error resetting session-scoped event counts. appId", zzey.zzn(r3), e);
        r6 = r5;
    L16:
        Map r7 = Collections.emptyMap();
        String r9 = "Failed to merge filter. appId";
        String r8 = "Database error querying filters. appId";
        String r10 = RemoteMessageConst.DATA;
        String r16 = "audience_id";
        if (r15 == false) goto L55;
        if (r14 == false) goto L55;
        zzal r17 = this.zzf.zzi();
        String r18 = this.zza;
        Preconditions.checkNotEmpty(r18);
        a r19 = new a();
        Cursor r20 = r17.zzh().query("event_filters", new String[]{"audience_id", RemoteMessageConst.DATA}, "app_id=?", new String[]{r18}, null, null, null);     // Catch: Throwable -> L45 SQLiteException -> L47
    L43:
        e = e;
    L49:
        r17.zzs.zzaz().zzd().zzc("Database error querying filters. appId", zzey.zzn(r18), e);     // Catch: Throwable -> L41
        r7 = Collections.emptyMap();     // Catch: Throwable -> L41
        if (r20 == null) goto L55;
    L40:
        r20.close();
        goto L55
    L22:
        if (r20.moveToFirst() == true) goto L438;
        r7 = Collections.emptyMap();     // Catch: Throwable -> L41 SQLiteException -> L43
    L438:
        com.google.android.gms.internal.measurement.zzej r21 = (com.google.android.gms.internal.measurement.zzej) ((com.google.android.gms.internal.measurement.zzei) zzlk.zzl(com.google.android.gms.internal.measurement.zzej.zzc(), r20.getBlob(r13))).zzaE();     // Catch: IOException -> L33 Throwable -> L41 SQLiteException -> L43
        if (r21.zzo() == false) goto L36;
        Integer r110 = Integer.valueOf(r20.getInt(r12));     // Catch: Throwable -> L41 SQLiteException -> L43
        List r111 = (List) r19.get(r110);     // Catch: Throwable -> L41 SQLiteException -> L43
        if (r111 != null) goto L31;
        List r112 = new ArrayList();     // Catch: Throwable -> L41 SQLiteException -> L43
        r19.put(r110, r112);     // Catch: Throwable -> L41 SQLiteException -> L43
    L32:
        r112.add(r21);     // Catch: Throwable -> L41 SQLiteException -> L43
        goto L36
    L31:
        r112 = r111;
    L36:
        if (r20.moveToNext() == false) goto L37;
        r12 = 0;
        r13 = 1;
        goto L438
    L37:
        r20.close();
        Map r113 = r19;
    L56:
        zzal r22 = this.zzf.zzi();
        String r23 = this.zza;
        r22.zzW();
        r22.zzg();
        Preconditions.checkNotEmpty(r23);
        Cursor r24 = r22.zzh().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r23}, null, null, null);     // Catch: Throwable -> L83 SQLiteException -> L85
    L80:
        e = e;
        String r114 = "audience_id";
    L82:
        r10 = r10;
    L87:
        r22.zzs.zzaz().zzd().zzc("Database error querying filter results. appId", zzey.zzn(r23), e);     // Catch: Throwable -> L412
        Map r25 = Collections.emptyMap();     // Catch: Throwable -> L412
        if (r24 == null) goto L90;
        r24.close();
    L90:
        Map r115 = r25;
    L92:
        if (r115.isEmpty() == false) goto L94;
    L93:
        String r116 = r8;
        String r30 = r9;
        String r28 = r114;
        String r29 = r10;
        zzu r117 = null;
        if (r67.isEmpty() == false) goto L225;
    L224:
        String r26 = r11;
        if (r68.isEmpty() == false) goto L313;
    L312:
        String r118 = r28;
        ArrayList r27 = new ArrayList();
        Set r31 = this.zzc.keySet();
        r31.removeAll(this.zzb);
        Iterator r32 = r31.iterator();
    L397:
        if (r32.hasNext() == false) goto L411;
        int r33 = ((Integer) r32.next()).intValue();
        Map r34 = this.zzc;
        Integer r35 = Integer.valueOf(r33);
        zzt r36 = (zzt) r34.get(r35);
        Preconditions.checkNotNull(r36);
        com.google.android.gms.internal.measurement.zzfo r37 = r36.zza(r33);
        r27.add(r37);
        zzal r38 = this.zzf.zzi();
        String r39 = this.zza;
        com.google.android.gms.internal.measurement.zzgh r40 = r37.zzd();
        r38.zzW();
        r38.zzg();
        Preconditions.checkNotEmpty(r39);
        Preconditions.checkNotNull(r40);
        byte[] r41 = r40.zzby();
        ContentValues r42 = new ContentValues();
        r42.put(HiAnalyticsConstant.BI_KEY_APP_ID, r39);
        r42.put(r118, r35);
        String r43 = r26;
        r42.put(r43, r41);
    L405:
        e = e;
    L409:
        r38.zzs.zzaz().zzd().zzc("Error storing filter results. appId", zzey.zzn(r39), e);
    L410:
        r26 = r43;
        goto L397
    L402:
        if (r38.zzh().insertWithOnConflict("audience_filter_values", null, r42, 5) != (-1)) goto L410;
        r38.zzs.zzaz().zzd().zzb("Failed to insert filter results (got -1). appId", zzey.zzn(r39));     // Catch: SQLiteException -> L405
    L407:
        e = e;
        goto L409
    L411:
        return r27;
    L313:
        a r44 = new a();
        Iterator r45 = r68.iterator();
    L315:
        if (r45.hasNext() == false) goto L312;
        com.google.android.gms.internal.measurement.zzgl r46 = (com.google.android.gms.internal.measurement.zzgl) r45.next();
        String r47 = r46.zzf();
        Map r48 = (Map) r44.get(r47);
        if (r48 != null) goto L358;
        zzal r49 = this.zzf.zzi();
        String r50 = this.zza;
        r49.zzW();
        r49.zzg();
        Preconditions.checkNotEmpty(r50);
        Preconditions.checkNotEmpty(r47);
        a r51 = new a();
        String r119 = r28;
        String r52 = r29;
        Cursor r120 = r49.zzh().query("property_filters", new String[]{r119, r52}, "app_id=? AND property_name=?", new String[]{r50, r47}, null, null, null);     // Catch: Throwable -> L345 SQLiteException -> L347
        if (r120.moveToFirst() == true) goto L418;
        r45 = r45;
        r48 = Collections.emptyMap();     // Catch: SQLiteException -> L341 Throwable -> L353
    L340:
        r120.close();
    L352:
        r44.put(r47, r48);
    L359:
        Iterator r53 = r48.keySet().iterator();
    L361:
        if (r53.hasNext() == false) goto L394;
        int r54 = ((Integer) r53.next()).intValue();
        Set r55 = this.zzb;
        Integer r56 = Integer.valueOf(r54);
        if (r55.contains(r56) == true) goto L364;
        Iterator r57 = ((List) r48.get(r56)).iterator();
        boolean r58 = true;
    L367:
        if (r57.hasNext() == false) goto L390;
        com.google.android.gms.internal.measurement.zzes r59 = (com.google.android.gms.internal.measurement.zzes) r57.next();
        if (Log.isLoggable(this.zzs.zzaz().zzq(), 2) == false) goto L377;
        zzew r60 = this.zzs.zzaz().zzj();
        Integer r121 = Integer.valueOf(r54);
        if (r59.zzj() == false) goto L373;
        Integer r122 = Integer.valueOf(r59.zza());
    L374:
        r60.zzd("Evaluating filter. audience, filter, property", r121, r122, this.zzs.zzj().zzf(r59.zze()));
        this.zzs.zzaz().zzj().zzb("Filter definition", this.zzf.zzu().zzp(r59));
        goto L377
    L373:
        r122 = null;
    L377:
        if (r59.zzj() == false) goto L385;
        if (r59.zza() > 256) goto L385;
        zzy r61 = new zzy(this, this.zza, r54, r59);
        r58 = r61.zzd(this.zzd, this.zze, r46, zzf(r54, r59.zza()));
        if (r58 == false) goto L384;
        zzd(Integer.valueOf(r54)).zzc(r61);
        r48 = r48;
        goto L367
    L384:
        this.zzb.add(Integer.valueOf(r54));
    L391:
        if (r58 == true) goto L393;
    L392:
        this.zzb.add(Integer.valueOf(r54));
    L393:
        r48 = r48;
    L385:
        zzew r62 = this.zzs.zzaz().zzk();
        Object r63 = zzey.zzn(this.zza);
        if (r59.zzj() == false) goto L388;
        Integer r64 = Integer.valueOf(r59.zza());
    L389:
        r62.zzc("Invalid property filter ID. appId, id", r63, String.valueOf(r64));
        goto L392
    L388:
        r64 = null;
        goto L389
    L390:
        r48 = r48;
        goto L391
    L364:
        this.zzs.zzaz().zzj().zzb("Skipping failed audience ID", r56);
    L394:
        r45 = r45;
        r29 = r52;
        r28 = r119;
    L418:
        com.google.android.gms.internal.measurement.zzes r65 = (com.google.android.gms.internal.measurement.zzes) ((com.google.android.gms.internal.measurement.zzer) zzlk.zzl(com.google.android.gms.internal.measurement.zzes.zzc(), r120.getBlob(1))).zzaE();     // Catch: IOException -> L330 SQLiteException -> L343 Throwable -> L353
        Integer r123 = Integer.valueOf(r120.getInt(0));     // Catch: SQLiteException -> L343 Throwable -> L353
        List r124 = (List) r51.get(r123);     // Catch: SQLiteException -> L343 Throwable -> L353
        if (r124 != null) goto L328;
        List r125 = new ArrayList();     // Catch: SQLiteException -> L343 Throwable -> L353
        r51.put(r123, r125);     // Catch: SQLiteException -> L343 Throwable -> L353
    L329:
        r125.add(r65);     // Catch: SQLiteException -> L343 Throwable -> L353
    L443:
        if (r120.moveToNext() == false) goto L336;
        r45 = r45;
        goto L418
    L336:
        r120.close();
        r48 = r51;
    L341:
        e = e;
    L349:
        r49.zzs.zzaz().zzd().zzc(r116, zzey.zzn(r50), e);     // Catch: Throwable -> L353
        r48 = Collections.emptyMap();     // Catch: Throwable -> L353
        if (r120 == null) goto L352;
    L328:
        r125 = r124;
    L330:
        e = move-exception;
        r49.zzs.zzaz().zzd().zzc("Failed to merge filter", zzey.zzn(r50), e);     // Catch: SQLiteException -> L341 Throwable -> L353
        goto L443
    L343:
        e = e;
        r45 = r45;
    L353:
        th = th;
        Cursor r71 = r120;
    L355:
        if (r71 == null) goto L357;
        r71.close();
    L357:
        throw th;
    L347:
        e = e;
        r45 = r45;
        r120 = null;
    L345:
        th = th;
        r71 = null;
        goto L355
    L358:
        r45 = r45;
        r119 = r28;
        r52 = r29;
        goto L359
    L225:
        zzv r72 = new zzv(this, r117);
        a r73 = new a();
        Iterator r74 = r67.iterator();
    L227:
        if (r74.hasNext() == false) goto L224;
        com.google.android.gms.internal.measurement.zzfs r75 = (com.google.android.gms.internal.measurement.zzfs) r74.next();
        com.google.android.gms.internal.measurement.zzfs r76 = r72.zza(this.zza, r75);
        if (r76 == null) goto L227;
        zzal r77 = this.zzf.zzi();
        String r78 = this.zza;
        String r79 = r76.zzh();
        zzar r80 = r77.zzn(r78, r75.zzh());
        if (r80 != null) goto L233;
        r77.zzs.zzaz().zzk().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzey.zzn(r78), r77.zzs.zzj().zzd(r79));
        zzar r81 = new zzar(r78, r75.zzh(), 1, 1, 1, r75.zzd(), 0, null, null, null, null);
    L234:
        this.zzf.zzi().zzE(r81);
        long r82 = r81.zzc;
        String r83 = r76.zzh();
        Map r84 = (Map) r73.get(r83);
        if (r84 != null) goto L290;
        zzal r126 = this.zzf.zzi();
        String r127 = this.zza;
        r126.zzW();
        r126.zzg();
        Preconditions.checkNotEmpty(r127);
        Preconditions.checkNotEmpty(r83);
        a r128 = new a();
        r28 = r28;
        r29 = r29;
        String r210 = r11;
        Cursor r129 = r126.zzh().query("event_filters", new String[]{r28, r29}, "app_id=? AND event_name=?", new String[]{r127, r83}, null, null, null);     // Catch: SQLiteException -> L274 Throwable -> L276
        if (r129.moveToFirst() == false) goto L265;
        r29 = r29;
    L454:
    L263:
        e = e;
    L272:
        r28 = r28;
    L273:
        String r130 = r30;
    L281:
        r126.zzs.zzaz().zzd().zzc(r116, zzey.zzn(r127), e);     // Catch: Throwable -> L285
        r84 = Collections.emptyMap();     // Catch: Throwable -> L285
        if (r129 != null) goto L267;
    L284:
        r73.put(r83, r84);
    L291:
        Iterator r85 = r84.keySet().iterator();
    L293:
        if (r85.hasNext() == false) goto L308;
        int r86 = ((Integer) r85.next()).intValue();
        Set r87 = this.zzb;
        Integer r131 = Integer.valueOf(r86);
        if (r87.contains(r131) == true) goto L296;
        Iterator r88 = ((List) r84.get(r131)).iterator();
        boolean r132 = true;
    L299:
        if (r88.hasNext() == false) goto L304;
        com.google.android.gms.internal.measurement.zzej r133 = (com.google.android.gms.internal.measurement.zzej) r88.next();
        zzw r134 = new zzw(this, this.zza, r86, r133);
        Map r211 = r84;
        Iterator r212 = r85;
        r132 = r134.zzd(this.zzd, this.zze, r76, r82, r81, zzf(r86, r133.zzb()));
        if (r132 == false) goto L303;
        zzd(Integer.valueOf(r86)).zzc(r134);
        r84 = r211;
        r85 = r212;
        goto L299
    L303:
        this.zzb.add(Integer.valueOf(r86));
    L305:
        if (r132 == true) goto L307;
        this.zzb.add(Integer.valueOf(r86));
    L307:
        r84 = r211;
        r85 = r212;
        goto L293
    L304:
        r211 = r84;
        r212 = r85;
        goto L305
    L296:
        this.zzs.zzaz().zzj().zzb("Skipping failed audience ID", r131);
        goto L293
    L308:
        r74 = r74;
        r30 = r130;
        r72 = r72;
        r11 = r210;
    L267:
        r129.close();
        goto L284
    L450:
        com.google.android.gms.internal.measurement.zzej r89 = (com.google.android.gms.internal.measurement.zzej) ((com.google.android.gms.internal.measurement.zzei) zzlk.zzl(com.google.android.gms.internal.measurement.zzej.zzc(), r129.getBlob(1))).zzaE();     // Catch: IOException -> L253 SQLiteException -> L263 Throwable -> L285
        Integer r90 = Integer.valueOf(r129.getInt(0));     // Catch: SQLiteException -> L263 Throwable -> L285
        List r135 = (List) r128.get(r90);     // Catch: SQLiteException -> L263 Throwable -> L285
        if (r135 != null) goto L251;
        r28 = r28;
        List r91 = new ArrayList();     // Catch: SQLiteException -> L261 Throwable -> L285
        r128.put(r90, r91);     // Catch: SQLiteException -> L261 Throwable -> L285
    L252:
        r91.add(r89);     // Catch: SQLiteException -> L261 Throwable -> L285
        r130 = r30;
    L434:
        if (r129.moveToNext() == false) goto L259;
        r30 = r130;
        r128 = r128;
        r28 = r28;
        goto L454
    L259:
        r129.close();
        r84 = r128;
    L268:
        e = e;
    L261:
        e = e;
        goto L273
    L251:
        r28 = r28;
        r91 = r135;
    L253:
        e = move-exception;
        r28 = r28;
        r130 = r30;
        r126.zzs.zzaz().zzd().zzc(r130, zzey.zzn(r127), e);     // Catch: SQLiteException -> L268 Throwable -> L285
        goto L434
    L265:
        r29 = r29;
        r28 = r28;
        r130 = r30;
        r84 = Collections.emptyMap();     // Catch: SQLiteException -> L268 Throwable -> L285
        goto L267
    L270:
        e = e;
        r29 = r29;
    L285:
        th = th;
        Cursor r92 = r129;
    L287:
        if (r92 == null) goto L289;
        r92.close();
    L289:
        throw th;
    L274:
        e = e;
    L280:
        r130 = r30;
        r129 = null;
    L276:
        th = th;
        r92 = null;
    L278:
        e = e;
        r210 = r11;
        goto L280
    L290:
        r210 = r11;
        r130 = r30;
        goto L291
    L233:
        r81 = new zzar(r80.zza, r80.zzb, r80.zzc + 1, r80.zzd + 1, r80.zze + 1, r80.zzf, r80.zzg, r80.zzh, r80.zzi, r80.zzj, r80.zzk);
        goto L234
    L94:
        HashSet r93 = new HashSet(r115.keySet());
        if (r1 == false) goto L154;
        String r94 = this.zza;
        Preconditions.checkNotEmpty(r94);
        Preconditions.checkNotNull(r115);
        a r95 = new a();
        if (r115.isEmpty() == true) goto L150;
        zzal r96 = this.zzf.zzi();
        r96.zzW();
        r96.zzg();
        Preconditions.checkNotEmpty(r94);
        Map r97 = new a();
        ?? r98 = r96.zzh();
        Cursor r99 = r98.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{r94, r94});     // Catch: Throwable -> L115 SQLiteException -> L117
    L113:
        e = e;
    L119:
        r96.zzs.zzaz().zzd().zzc("Database error querying scoped filters. appId", zzey.zzn(r94), e);     // Catch: Throwable -> L111
        r97 = Collections.emptyMap();     // Catch: Throwable -> L111
        if (r99 != null) goto L108;
    L122:
        Iterator r100 = r115.keySet().iterator();
    L124:
        if (r100.hasNext() == false) goto L150;
        int r101 = ((Integer) r100.next()).intValue();
        Integer r102 = Integer.valueOf(r101);
        com.google.android.gms.internal.measurement.zzgh r103 = (com.google.android.gms.internal.measurement.zzgh) r115.get(r102);
        List r104 = (List) r97.get(r102);
        if (r104 == null) goto L148;
        if (r104.isEmpty() == true) goto L148;
        Map r136 = r97;
        List r105 = this.zzf.zzu().zzq(r103.zzk(), r104);
        if (r105.isEmpty() == false) goto L132;
        r97 = r136;
        goto L124
    L132:
        com.google.android.gms.internal.measurement.zzgg r106 = (com.google.android.gms.internal.measurement.zzgg) r103.zzbB();
        r106.zze();
        r106.zzb(r105);
        List r107 = this.zzf.zzu().zzq(r103.zzn(), r104);
        r106.zzf();
        r106.zzd(r107);
        int r108 = 0;
    L134:
        if (r108 >= r103.zza()) goto L139;
        if (r104.contains(Integer.valueOf(r103.zze(r108).zza())) == false) goto L138;
        r106.zzg(r108);
    L138:
        r108 = r108 + 1;
        goto L134
    L139:
        int r109 = 0;
    L141:
        if (r109 >= r103.zzc()) goto L146;
        if (r104.contains(Integer.valueOf(r103.zzi(r109).zzb())) == false) goto L145;
        r106.zzh(r109);
    L145:
        r109 = r109 + 1;
        goto L141
    L146:
        r95.put(Integer.valueOf(r101), (com.google.android.gms.internal.measurement.zzgh) r106.zzaE());
    L149:
        r97 = r136;
        r100 = r100;
    L148:
        r136 = r97;
        r95.put(r102, r103);
    L108:
        r99.close();
        goto L122
    L102:
        if (r99.moveToFirst() == false) goto L109;
    L103:
        Integer r137 = Integer.valueOf(r99.getInt(0));     // Catch: Throwable -> L111 SQLiteException -> L113
        List r138 = (List) r97.get(r137);     // Catch: Throwable -> L111 SQLiteException -> L113
        if (r138 != null) goto L106;
        r138 = new ArrayList();     // Catch: Throwable -> L111 SQLiteException -> L113
        r97.put(r137, r138);     // Catch: Throwable -> L111 SQLiteException -> L113
    L106:
        r138.add(Integer.valueOf(r99.getInt(1)));     // Catch: Throwable -> L111 SQLiteException -> L113
        if (r99.moveToNext() == true) goto L103;
    L109:
        r97 = Collections.emptyMap();     // Catch: Throwable -> L111 SQLiteException -> L113
        goto L108
    L111:
        th = th;
    L151:
        if (r98 == 0) goto L153;
        r98.close();
    L153:
        throw th;
    L117:
        e = e;
        r99 = null;
    L115:
        th = th;
        r98 = 0;
    L150:
        Map r139 = r95;
    L155:
        Iterator r140 = r93.iterator();
    L157:
        if (r140.hasNext() == false) goto L93;
        int r213 = ((Integer) r140.next()).intValue();
        com.google.android.gms.internal.measurement.zzgh r141 = (com.google.android.gms.internal.measurement.zzgh) r139.get(Integer.valueOf(r213));
        BitSet r142 = new BitSet();
        BitSet r143 = new BitSet();
        a r144 = new a();
        if (r141 != null) goto L161;
    L173:
        a r145 = new a();
        if (r141 != null) goto L176;
    L186:
        Map r214 = r139;
        if (r141 == null) goto L199;
        int r146 = 0;
    L190:
        if (r146 >= (r141.zzd() * 64)) goto L199;
        if (zzlk.zzv(r141.zzn(), r146) == false) goto L196;
        String r215 = r8;
        String r216 = r9;
        this.zzs.zzaz().zzj().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(r213), Integer.valueOf(r146));
        r143.set(r146);
        if (zzlk.zzv(r141.zzk(), r146) == false) goto L197;
        r142.set(r146);
    L198:
        r146 = r146 + 1;
        r8 = r215;
        r9 = r216;
    L197:
        r144.remove(Integer.valueOf(r146));
        goto L198
    L196:
        r215 = r8;
        r216 = r9;
    L199:
        String r217 = r8;
        String r218 = r9;
        Integer r147 = Integer.valueOf(r213);
        com.google.android.gms.internal.measurement.zzgh r148 = (com.google.android.gms.internal.measurement.zzgh) r115.get(r147);
        if (r15 == false) goto L221;
        if (r14 == false) goto L221;
        List r149 = (List) r113.get(r147);
        if (r149 == null) goto L221;
        if (this.zze == null) goto L221;
        if (this.zzd == null) goto L221;
        Iterator r150 = r149.iterator();
    L211:
        if (r150.hasNext() == false) goto L221;
        com.google.android.gms.internal.measurement.zzej r151 = (com.google.android.gms.internal.measurement.zzej) r150.next();
        int r152 = r151.zzb();
        long r219 = this.zze.longValue() / 1000;
        if (r151.zzm() == false) goto L215;
        r219 = this.zzd.longValue() / 1000;
    L215:
        Integer r153 = Integer.valueOf(r152);
        if (r144.containsKey(r153) == false) goto L219;
        r144.put(r153, Long.valueOf(r219));
    L219:
        if (r145.containsKey(r153) == false) goto L211;
        r145.put(r153, Long.valueOf(r219));
    L221:
        this.zzc.put(Integer.valueOf(r213), new zzt(this, this.zza, r148, r142, r143, r144, r145, null));
        r115 = r115;
        r8 = r217;
        r113 = r113;
        r139 = r214;
        r9 = r218;
        goto L157
    L176:
        if (r141.zzc() == 0) goto L186;
        Iterator r154 = r141.zzm().iterator();
    L180:
        if (r154.hasNext() == false) goto L186;
        com.google.android.gms.internal.measurement.zzgj r155 = (com.google.android.gms.internal.measurement.zzgj) r154.next();
        if (r155.zzi() == false) goto L180;
        if (r155.zza() <= 0) goto L180;
        r145.put(Integer.valueOf(r155.zzb()), Long.valueOf(r155.zzc(r155.zza() - 1)));
        r139 = r139;
        r154 = r154;
        goto L180
    L161:
        if (r141.zza() == 0) goto L173;
        Iterator r156 = r141.zzj().iterator();
    L165:
        if (r156.hasNext() == false) goto L173;
        com.google.android.gms.internal.measurement.zzfq r157 = (com.google.android.gms.internal.measurement.zzfq) r156.next();
        if (r157.zzh() == false) goto L165;
        Integer r158 = Integer.valueOf(r157.zza());
        if (r157.zzg() == false) goto L171;
        Long r159 = Long.valueOf(r157.zzb());
    L172:
        r144.put(r158, r159);
        goto L165
    L171:
        r159 = null;
        goto L172
    L154:
        r139 = r115;
    L412:
        th = th;
        Cursor r160 = r24;
    L414:
        if (r160 == null) goto L416;
        r160.close();
    L416:
        throw th;
    L59:
        if (r24.moveToFirst() == true) goto L62;
        Map r161 = Collections.emptyMap();     // Catch: SQLiteException -> L80 Throwable -> L412
        r24.close();
        r115 = r161;
        r114 = "audience_id";
        r10 = RemoteMessageConst.DATA;
        goto L92
    L62:
        a r162 = new a();     // Catch: SQLiteException -> L80 Throwable -> L412
    L63:
        int r163 = r24.getInt(0);     // Catch: SQLiteException -> L80 Throwable -> L412
        r162.put(Integer.valueOf(r163), (com.google.android.gms.internal.measurement.zzgh) ((com.google.android.gms.internal.measurement.zzgg) zzlk.zzl(com.google.android.gms.internal.measurement.zzgh.zzf(), r24.getBlob(1))).zzaE());     // Catch: SQLiteException -> L80 Throwable -> L412
        r114 = r16;
    L424:
        if (r24.moveToNext() == false) goto L74;
        r162 = r162;
        r16 = r114;
        r10 = r10;
        goto L63
    L74:
        r24.close();
        r115 = r162;
    L76:
        e = e;
    L66:
        e = move-exception;
        r114 = r16;
        r22.zzs.zzaz().zzd().zzd("Failed to merge filter results. appId, audienceId, error", zzey.zzn(r23), Integer.valueOf(r163), e);     // Catch: SQLiteException -> L76 Throwable -> L412
    L78:
        e = e;
        goto L82
    L85:
        e = e;
        r114 = "audience_id";
        r10 = RemoteMessageConst.DATA;
        r24 = null;
    L83:
        th = th;
        r160 = null;
    L33:
        e = move-exception;
        r17.zzs.zzaz().zzd().zzc("Failed to merge filter. appId", zzey.zzn(r18), e);     // Catch: Throwable -> L41 SQLiteException -> L43
        goto L36
    L41:
        th = th;
    L52:
        if (r6 == 0) goto L54;
        r6.close();
    L54:
        throw th;
    L47:
        e = e;
        r20 = null;
    L45:
        th = th;
        r6 = 0;
    L55:
        r113 = r7;
        goto L56
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }
}
