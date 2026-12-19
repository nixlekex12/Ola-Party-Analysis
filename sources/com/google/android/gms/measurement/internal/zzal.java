package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.facebook.ads.AdError;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zznz;
import com.google.android.gms.internal.measurement.zzpp;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzal extends zzkw {
    private static final String[] zza = null;
    private static final String[] zzb = null;
    private static final String[] zzc = null;
    private static final String[] zzd = null;
    private static final String[] zze = null;
    private static final String[] zzg = null;
    private static final String[] zzh = null;
    private static final String[] zzi = null;
    private final zzak zzj;
    private final zzks zzk;

    static {
        zza = new String[]{"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
        zzb = new String[]{"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
        zzc = new String[]{"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};
        zzd = new String[]{"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
        zze = new String[]{"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
        zzg = new String[]{"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
        zzh = new String[]{"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
        zzi = new String[]{"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    }

    zzal(zzli r3) {
        super(r3);
        this.zzk = new zzks(this.zzs.zzaw());
        this.zzs.zzf();
        this.zzj = new zzak(this, this.zzs.zzav(), "google_app_measurement.db");
    }

    static /* bridge */ /* synthetic */ String[] zzM() {
        return zzi;
    }

    static /* bridge */ /* synthetic */ String[] zzN() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ String[] zzO() {
        return zza;
    }

    static /* bridge */ /* synthetic */ String[] zzP() {
        return zzg;
    }

    static /* bridge */ /* synthetic */ String[] zzQ() {
        return zzh;
    }

    static /* bridge */ /* synthetic */ String[] zzR() {
        return zze;
    }

    static /* bridge */ /* synthetic */ String[] zzS() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ String[] zzT() {
        return zzb;
    }

    @WorkerThread
    static final void zzV(ContentValues r1, String r2, Object r3) {
        Preconditions.checkNotEmpty("value");
        Preconditions.checkNotNull(r3);
        if ((r3 instanceof String) == false) goto L7;
        r1.put("value", (String) r3);
        return;
    L7:
        if ((r3 instanceof Long) == false) goto L11;
        r1.put("value", (Long) r3);
        return;
    L11:
        if ((r3 instanceof Double) == false) goto L15;
        r1.put("value", (Double) r3);
        return;
    L15:
        throw new IllegalArgumentException("Invalid value type");
    }

    @WorkerThread
    private final long zzZ(String r4, String[] r5) {
        Cursor r1 = null;
        Cursor r2 = zzh().rawQuery(r4, r5);     // Catch: Throwable -> L10 SQLiteException -> L12
        if (r2.moveToFirst() == false) goto L9;
        long r6 = r2.getLong(0);     // Catch: Throwable -> L10 SQLiteException -> L12
        r2.close();
        return r6;
    L9:
        throw new SQLiteException("Database returned empty set");     // Catch: Throwable -> L10 SQLiteException -> L12
    L10:
        th = move-exception;
        if (0 == 0) goto L17;
        r1.close();
    L17:
        throw th;
    L12:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Database error", r4, e);     // Catch: Throwable -> L10
        throw e;     // Catch: Throwable -> L10
    }

    @WorkerThread
    private final long zzaa(String r3, String[] r4, long r5) {
        Cursor r1 = null;
        r1 = zzh().rawQuery(r3, r4);     // Catch: Throwable -> L10 SQLiteException -> L12
        if (r1.moveToFirst() == false) goto L8;
        long r6 = r1.getLong(0);     // Catch: Throwable -> L10 SQLiteException -> L12
        r1.close();
        return r6;
    L8:
        r1.close();
        return r5;
    L10:
        th = move-exception;
        if (r1 == null) goto L17;
        r1.close();
    L17:
        throw th;
    L12:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Database error", r3, e);     // Catch: Throwable -> L10
        throw e;     // Catch: Throwable -> L10
    }

    static /* bridge */ /* synthetic */ zzks zzo(zzal r0) {
        return r0.zzk;
    }

    @WorkerThread
    public final void zzA(String r5, String r6) {
        Preconditions.checkNotEmpty(r5);
        Preconditions.checkNotEmpty(r6);
        zzg();
        zzW();
        zzh().delete("user_attributes", "app_id=? and name=?", new String[]{r5, r6});     // Catch: SQLiteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzd().zzd("Error deleting user property. appId", zzey.zzn(r5), this.zzs.zzj().zzf(r6), e);
    }

    @WorkerThread
    final void zzB(String r24, List r25) {
        String r4 = "app_id=? and audience_id=?";
        Preconditions.checkNotNull(r25);
        int r8 = 0;
    L4:
        if (r8 >= r25.size()) goto L37;
        com.google.android.gms.internal.measurement.zzeg r9 = (com.google.android.gms.internal.measurement.zzeg) ((com.google.android.gms.internal.measurement.zzeh) r25.get(r8)).zzbB();
        if (r9.zza() == 0) goto L26;
        com.google.android.gms.internal.measurement.zzeg r12 = r9;
        int r11 = 0;
    L9:
        if (r11 >= r12.zza()) goto L25;
        com.google.android.gms.internal.measurement.zzei r13 = (com.google.android.gms.internal.measurement.zzei) r12.zze(r11).zzbB();
        com.google.android.gms.internal.measurement.zzei r14 = (com.google.android.gms.internal.measurement.zzei) r13.zzaB();
        String r15 = zzhf.zzb(r13.zze());
        if (r15 == null) goto L13;
        r14.zzb(r15);
        boolean r16 = true;
    L14:
        int r7 = 0;
    L16:
        if (r7 >= r13.zza()) goto L21;
        com.google.android.gms.internal.measurement.zzel r10 = r13.zzd(r7);
        com.google.android.gms.internal.measurement.zzei r17 = r13;
        String r18 = r4;
        String r1 = zzit.zzb(r10.zze(), zzhg.zza, zzhg.zzb);
        if (r1 == null) goto L20;
        com.google.android.gms.internal.measurement.zzek r5 = (com.google.android.gms.internal.measurement.zzek) r10.zzbB();
        r5.zza(r1);
        r14.zzc(r7, (com.google.android.gms.internal.measurement.zzel) r5.zzaE());
        r16 = true;
    L20:
        r7 = r7 + 1;
        r13 = r17;
        r4 = r18;
        goto L16
    L21:
        String r19 = r4;
        if (r16 == false) goto L24;
        r12.zzc(r11, r14);
        r25.set(r8, (com.google.android.gms.internal.measurement.zzeh) r9.zzaE());
        r12 = r9;
    L24:
        r11 = r11 + 1;
        r4 = r19;
        goto L9
    L13:
        r16 = false;
        goto L14
    L25:
        String r110 = r4;
    L28:
        if (r12.zzb() == 0) goto L36;
        int r2 = 0;
    L31:
        if (r2 >= r12.zzb()) goto L36;
        com.google.android.gms.internal.measurement.zzes r6 = r12.zzf(r2);
        String r20 = zzit.zzb(r6.zze(), zzhh.zza, zzhh.zzb);
        if (r20 == null) goto L35;
        com.google.android.gms.internal.measurement.zzer r21 = (com.google.android.gms.internal.measurement.zzer) r6.zzbB();
        r21.zza(r20);
        r12.zzd(r2, r21);
        r25.set(r8, (com.google.android.gms.internal.measurement.zzeh) r9.zzaE());
        r12 = r9;
    L35:
        r2 = r2 + 1;
    L36:
        r8 = r8 + 1;
        r4 = r110;
        goto L4
    L26:
        r110 = r4;
        r12 = r9;
        goto L28
    L37:
        String r111 = r4;
        zzW();
        zzg();
        Preconditions.checkNotEmpty(r24);
        Preconditions.checkNotNull(r25);
        SQLiteDatabase r3 = zzh();
        r3.beginTransaction();
        zzW();     // Catch: Throwable -> L141
        zzg();     // Catch: Throwable -> L141
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L141
        SQLiteDatabase r22 = zzh();     // Catch: Throwable -> L141
        r22.delete("property_filters", "app_id=?", new String[]{r24});     // Catch: Throwable -> L141
        r22.delete("event_filters", "app_id=?", new String[]{r24});     // Catch: Throwable -> L141
        Iterator r23 = r25.iterator();     // Catch: Throwable -> L141
    L40:
        if (r23.hasNext() == false) goto L113;
        com.google.android.gms.internal.measurement.zzeh r0 = (com.google.android.gms.internal.measurement.zzeh) r23.next();     // Catch: Throwable -> L141
        zzW();     // Catch: Throwable -> L141
        zzg();     // Catch: Throwable -> L141
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L141
        Preconditions.checkNotNull(r0);     // Catch: Throwable -> L141
        if (r0.zzk() == false) goto L147;
        int r112 = r0.zza();     // Catch: Throwable -> L139
        Iterator r113 = r0.zzg().iterator();     // Catch: Throwable -> L139
    L47:
        if (r113.hasNext() == false) goto L52;
        if (((com.google.android.gms.internal.measurement.zzej) r113.next()).zzp() == true) goto L47;
        zzew r26 = this.zzs.zzaz().zzk();     // Catch: Throwable -> L139
        String r27 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
        Object r28 = zzey.zzn(r24);     // Catch: Throwable -> L139
        Integer r114 = Integer.valueOf(r112);     // Catch: Throwable -> L139
    L51:
        r26.zzc(r27, r28, r114);     // Catch: Throwable -> L139
        goto L40
    L52:
        Iterator r115 = r0.zzh().iterator();     // Catch: Throwable -> L139
    L54:
        if (r115.hasNext() == false) goto L58;
        if (((com.google.android.gms.internal.measurement.zzes) r115.next()).zzj() == true) goto L54;
        r26 = this.zzs.zzaz().zzk();     // Catch: Throwable -> L139
        r27 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
        r28 = zzey.zzn(r24);     // Catch: Throwable -> L139
        r114 = Integer.valueOf(r112);     // Catch: Throwable -> L139
        goto L51
    L58:
        Iterator r116 = r0.zzg().iterator();     // Catch: Throwable -> L139
    L61:
        if (r116.hasNext() == false) goto L85;
        com.google.android.gms.internal.measurement.zzej r117 = (com.google.android.gms.internal.measurement.zzej) r116.next();     // Catch: Throwable -> L139
        zzW();     // Catch: Throwable -> L139
        zzg();     // Catch: Throwable -> L139
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L139
        Preconditions.checkNotNull(r117);     // Catch: Throwable -> L139
        if (TextUtils.isEmpty(r117.zzg()) == true) goto L64;
        byte[] r29 = r117.zzby();     // Catch: Throwable -> L139
        Iterator r210 = r23;
        ContentValues r30 = new ContentValues();     // Catch: Throwable -> L139
        r30.put(HiAnalyticsConstant.BI_KEY_APP_ID, r24);     // Catch: Throwable -> L139
        r30.put("audience_id", Integer.valueOf(r112));     // Catch: Throwable -> L139
        if (r117.zzp() == false) goto L72;
        Integer r31 = Integer.valueOf(r117.zzb());     // Catch: Throwable -> L139
    L73:
        r30.put("filter_id", r31);     // Catch: Throwable -> L139
        r30.put("event_name", r117.zzg());     // Catch: Throwable -> L139
        if (r117.zzq() == false) goto L76;
        Boolean r32 = Boolean.valueOf(r117.zzn());     // Catch: Throwable -> L139
    L77:
        r30.put("session_scoped", r32);     // Catch: Throwable -> L139
        r30.put(RemoteMessageConst.DATA, r29);     // Catch: Throwable -> L139
    L82:
        e = e;
        zzew r33 = this.zzs.zzaz().zzd();     // Catch: Throwable -> L139
        String r34 = "Error storing event filter. appId";
        Object r35 = zzey.zzn(r24);     // Catch: Throwable -> L139
    L84:
        r33.zzc(r34, r35, e);     // Catch: Throwable -> L139
    L111:
        zzW();     // Catch: Throwable -> L139
        zzg();     // Catch: Throwable -> L139
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L139
        SQLiteDatabase r36 = zzh();     // Catch: Throwable -> L139
        String r37 = r111;
        r36.delete("property_filters", r37, new String[]{r24, String.valueOf(r112)});     // Catch: Throwable -> L139
        r36.delete("event_filters", r37, new String[]{r24, String.valueOf(r112)});     // Catch: Throwable -> L139
        r111 = r37;
        r23 = r210;
    L139:
        th = th;
    L143:
        r3.endTransaction();
        throw th;
    L79:
        if (zzh().insertWithOnConflict("event_filters", null, r30, 5) != (-1)) goto L81;
        this.zzs.zzaz().zzd().zzb("Failed to insert event filter (got -1). appId", zzey.zzn(r24));     // Catch: SQLiteException -> L82 Throwable -> L139
    L81:
        r23 = r210;
        goto L61
    L76:
        r32 = null;
        goto L77
    L72:
        r31 = null;
        goto L73
    L64:
        zzew r38 = this.zzs.zzaz().zzk();     // Catch: Throwable -> L139
        Object r39 = zzey.zzn(r24);     // Catch: Throwable -> L139
        Integer r118 = Integer.valueOf(r112);     // Catch: Throwable -> L139
        if (r117.zzp() == false) goto L67;
        Integer r211 = Integer.valueOf(r117.zzb());     // Catch: Throwable -> L139
    L68:
        r38.zzd("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r39, r118, String.valueOf(r211));     // Catch: Throwable -> L139
        r210 = r23;
        goto L111
    L67:
        r211 = null;
        goto L68
    L85:
        r210 = r23;
        Iterator r40 = r0.zzh().iterator();     // Catch: Throwable -> L139
    L87:
        if (r40.hasNext() == false) goto L112;
        com.google.android.gms.internal.measurement.zzes r41 = (com.google.android.gms.internal.measurement.zzes) r40.next();     // Catch: Throwable -> L139
        zzW();     // Catch: Throwable -> L139
        zzg();     // Catch: Throwable -> L139
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L139
        Preconditions.checkNotNull(r41);     // Catch: Throwable -> L139
        if (TextUtils.isEmpty(r41.zze()) == true) goto L90;
        byte[] r42 = r41.zzby();     // Catch: Throwable -> L139
        ContentValues r119 = new ContentValues();     // Catch: Throwable -> L139
        r119.put(HiAnalyticsConstant.BI_KEY_APP_ID, r24);     // Catch: Throwable -> L139
        r119.put("audience_id", Integer.valueOf(r112));     // Catch: Throwable -> L139
        if (r41.zzj() == false) goto L98;
        Integer r120 = Integer.valueOf(r41.zza());     // Catch: Throwable -> L139
    L99:
        r119.put("filter_id", r120);     // Catch: Throwable -> L139
        Iterator r212 = r40;
        r119.put("property_name", r41.zze());     // Catch: Throwable -> L139
        if (r41.zzk() == false) goto L102;
        Boolean r43 = Boolean.valueOf(r41.zzi());     // Catch: Throwable -> L139
    L103:
        r119.put("session_scoped", r43);     // Catch: Throwable -> L139
        r119.put(RemoteMessageConst.DATA, r42);     // Catch: Throwable -> L139
    L109:
        e = e;
        r33 = this.zzs.zzaz().zzd();     // Catch: Throwable -> L139
        r34 = "Error storing property filter. appId";
        r35 = zzey.zzn(r24);     // Catch: Throwable -> L139
        goto L84
    L105:
        if (zzh().insertWithOnConflict("property_filters", null, r119, 5) == (-1)) goto L106;
        r40 = r212;
        goto L87
    L106:
        this.zzs.zzaz().zzd().zzb("Failed to insert property filter (got -1). appId", zzey.zzn(r24));     // Catch: SQLiteException -> L109 Throwable -> L139
    L102:
        r43 = null;
        goto L103
    L98:
        r120 = null;
        goto L99
    L90:
        zzew r44 = this.zzs.zzaz().zzk();     // Catch: Throwable -> L139
        Object r45 = zzey.zzn(r24);     // Catch: Throwable -> L139
        Integer r46 = Integer.valueOf(r112);     // Catch: Throwable -> L139
        if (r41.zzj() == false) goto L93;
        Integer r47 = Integer.valueOf(r41.zza());     // Catch: Throwable -> L139
    L94:
        r44.zzd("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r45, r46, String.valueOf(r47));     // Catch: Throwable -> L139
        goto L111
    L93:
        r47 = null;
        goto L94
    L112:
        r23 = r210;
        goto L40
    L147:
        this.zzs.zzaz().zzk().zzb("Audience with no ID. appId", zzey.zzn(r24));     // Catch: Throwable -> L139
        goto L40
    L113:
        ArrayList r48 = new ArrayList();     // Catch: Throwable -> L139
        Iterator r49 = r25.iterator();     // Catch: Throwable -> L139
    L115:
        if (r49.hasNext() == false) goto L121;
        com.google.android.gms.internal.measurement.zzeh r50 = (com.google.android.gms.internal.measurement.zzeh) r49.next();     // Catch: Throwable -> L139
        if (r50.zzk() == false) goto L119;
        Integer r51 = Integer.valueOf(r50.zza());     // Catch: Throwable -> L139
    L120:
        r48.add(r51);     // Catch: Throwable -> L139
        goto L115
    L119:
        r51 = null;
        goto L120
    L121:
        Preconditions.checkNotEmpty(r24);     // Catch: Throwable -> L139
        zzW();     // Catch: Throwable -> L139
        zzg();     // Catch: Throwable -> L139
        SQLiteDatabase r52 = zzh();     // Catch: Throwable -> L139
        long r53 = zzZ("select count(1) from audience_filter_values where app_id=?", new String[]{r24});     // Catch: SQLiteException -> L134 Throwable -> L139
        int r54 = Math.max(0, Math.min(AdError.SERVER_ERROR_CODE, this.zzs.zzf().zze(r24, zzel.zzE)));     // Catch: Throwable -> L139
        if (r53 <= r54) goto L136;
        ArrayList r55 = new ArrayList();     // Catch: Throwable -> L139
        int r56 = 0;
    L129:
        if (r56 >= r48.size()) goto L133;
        Integer r57 = (Integer) r48.get(r56);     // Catch: Throwable -> L139
        if (r57 == null) goto L136;
        r55.add(Integer.toString(r57.intValue()));     // Catch: Throwable -> L139
        r56 = r56 + 1;     // Catch: Throwable -> L139
        goto L129
    L133:
        String r58 = TextUtils.join(",", r55);     // Catch: Throwable -> L139
        StringBuilder r59 = new StringBuilder();     // Catch: Throwable -> L139
        r59.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");     // Catch: Throwable -> L139
        r59.append("(" + r58 + ")");     // Catch: Throwable -> L139
        r59.append(" order by rowid desc limit -1 offset ?)");     // Catch: Throwable -> L139
        r52.delete("audience_filter_values", r59.toString(), new String[]{r24, Integer.toString(r54)});     // Catch: Throwable -> L139
    L136:
        r3.setTransactionSuccessful();     // Catch: Throwable -> L139
        r3.endTransaction();
        return;
    L134:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Database error querying filters. appId", zzey.zzn(r24), e);     // Catch: Throwable -> L139
    L141:
        th = th;
        goto L143
    }

    @WorkerThread
    public final void zzC() {
        zzW();
        zzh().setTransactionSuccessful();
    }

    @WorkerThread
    public final void zzD(zzg r10) {
        Preconditions.checkNotNull(r10);
        zzg();
        zzW();
        String r1 = r10.zzt();
        Preconditions.checkNotNull(r1);
        ContentValues r2 = new ContentValues();
        r2.put(HiAnalyticsConstant.BI_KEY_APP_ID, r1);
        r2.put("app_instance_id", r10.zzu());
        r2.put("gmp_app_id", r10.zzy());
        r2.put("resettable_device_id_hash", r10.zzA());
        r2.put("last_bundle_index", Long.valueOf(r10.zzo()));
        r2.put("last_bundle_start_timestamp", Long.valueOf(r10.zzp()));
        r2.put("last_bundle_end_timestamp", Long.valueOf(r10.zzn()));
        r2.put("app_version", r10.zzw());
        r2.put("app_store", r10.zzv());
        r2.put("gmp_version", Long.valueOf(r10.zzm()));
        r2.put("dev_cert_hash", Long.valueOf(r10.zzj()));
        r2.put("measurement_enabled", Boolean.valueOf(r10.zzaj()));
        r2.put("day", Long.valueOf(r10.zzi()));
        r2.put("daily_public_events_count", Long.valueOf(r10.zzg()));
        r2.put("daily_events_count", Long.valueOf(r10.zzf()));
        r2.put("daily_conversions_count", Long.valueOf(r10.zzd()));
        r2.put("config_fetched_time", Long.valueOf(r10.zzc()));
        r2.put("failed_config_fetch_time", Long.valueOf(r10.zzl()));
        r2.put("app_version_int", Long.valueOf(r10.zzb()));
        r2.put("firebase_instance_id", r10.zzx());
        r2.put("daily_error_events_count", Long.valueOf(r10.zze()));
        r2.put("daily_realtime_events_count", Long.valueOf(r10.zzh()));
        r2.put("health_monitor_sample", r10.zzz());
        r2.put("android_id", Long.valueOf(r10.zza()));
        r2.put("adid_reporting_enabled", Boolean.valueOf(r10.zzai()));
        r2.put("admob_app_id", r10.zzr());
        r2.put("dynamite_version", Long.valueOf(r10.zzk()));
        r2.put("session_stitching_token", r10.zzB());
        List r11 = r10.zzC();
        if (r11 != null) goto L5;
    L8:
        zznz.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzay) == true) goto L11;
    L22:
        SQLiteDatabase r12 = zzh();     // Catch: SQLiteException -> L19
        if (r12.update("apps", r2, "app_id = ?", new String[]{r1}) == 0) goto L16;
        return;
    L16:
        if (r12.insertWithOnConflict("apps", null, r2, 5) != (-1)) goto L25;
        this.zzs.zzaz().zzd().zzb("Failed to insert/update app (got -1). appId", zzey.zzn(r1));     // Catch: SQLiteException -> L19
        return;
    L25:
        return;
    L19:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error storing app. appId", zzey.zzn(r1), e);
        return;
    L11:
        if (r2.containsKey("safelisted_events") == true) goto L22;
        r2.put("safelisted_events", null);
        goto L22
    L5:
        if (r11.isEmpty() == false) goto L7;
        this.zzs.zzaz().zzk().zzb("Safelisted events should not be an empty list. appId", r1);
        goto L8
    L7:
        r2.put("safelisted_events", TextUtils.join(",", r11));
        goto L8
    }

    @WorkerThread
    public final void zzE(zzar r6) {
        Preconditions.checkNotNull(r6);
        zzg();
        zzW();
        ContentValues r0 = new ContentValues();
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, r6.zza);
        r0.put("name", r6.zzb);
        r0.put("lifetime_count", Long.valueOf(r6.zzc));
        r0.put("current_bundle_count", Long.valueOf(r6.zzd));
        r0.put("last_fire_timestamp", Long.valueOf(r6.zzf));
        r0.put("last_bundled_timestamp", Long.valueOf(r6.zzg));
        r0.put("last_bundled_day", r6.zzh);
        r0.put("last_sampled_complex_event_id", r6.zzi);
        r0.put("last_sampling_rate", r6.zzj);
        r0.put("current_session_count", Long.valueOf(r6.zze));
        Boolean r1 = r6.zzk;
        if (r1 != null) goto L5;
    L7:
        Long r2 = null;
    L8:
        r0.put("last_exempt_from_sampling", r2);
    L13:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error storing event aggregates. appId", zzey.zzn(r6.zza), e);
        return;
    L10:
        if (zzh().insertWithOnConflict("events", null, r0, 5) != (-1)) goto L18;
        this.zzs.zzaz().zzd().zzb("Failed to insert/update event aggregates (got -1). appId", zzey.zzn(r6.zza));     // Catch: SQLiteException -> L13
        return;
    L18:
        return;
    L5:
        if (r1.booleanValue() == false) goto L7;
        r2 = 1L;
        goto L8
    }

    public final boolean zzF() {
        if (zzZ("select count(1) > 0 from raw_events", null) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzG() {
        if (zzZ("select count(1) > 0 from queue where has_realtime = 1", null) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzH() {
        if (zzZ("select count(1) > 0 from raw_events where realtime = 1", null) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @VisibleForTesting
    protected final boolean zzI() {
        Context r0 = this.zzs.zzav();
        this.zzs.zzf();
        return r0.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean zzJ(String r5, Long r6, long r7, com.google.android.gms.internal.measurement.zzfs r9) {
        zzg();
        zzW();
        Preconditions.checkNotNull(r9);
        Preconditions.checkNotEmpty(r5);
        Preconditions.checkNotNull(r6);
        byte[] r10 = r9.zzby();
        this.zzs.zzaz().zzj().zzc("Saving complex main event, appId, data size", this.zzs.zzj().zzd(r5), Integer.valueOf(r10.length));
        ContentValues r0 = new ContentValues();
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, r5);
        r0.put("event_id", r6);
        r0.put("children_to_process", Long.valueOf(r7));
        r0.put("main_event", r10);
    L9:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error storing complex main event. appId", zzey.zzn(r5), e);
        return false;
    L4:
        if (zzh().insertWithOnConflict("main_event_params", null, r0, 5) != (-1)) goto L7;
        this.zzs.zzaz().zzd().zzb("Failed to insert complex main event (got -1). appId", zzey.zzn(r5));     // Catch: SQLiteException -> L9
        return false;
    L7:
        return true;
    }

    @WorkerThread
    public final boolean zzK(zzab r9) {
        Preconditions.checkNotNull(r9);
        zzg();
        zzW();
        String r0 = r9.zza;
        Preconditions.checkNotNull(r0);
        if (zzp(r0, r9.zzc.zzb) != null) goto L8;
        long r4 = zzZ("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{r0});
        this.zzs.zzf();
        if (r4 < 1000) goto L8;
        return false;
    L8:
        ContentValues r1 = new ContentValues();
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, r0);
        r1.put("origin", r9.zzb);
        r1.put("name", r9.zzc.zzb);
        zzV(r1, "value", Preconditions.checkNotNull(r9.zzc.zza()));
        r1.put("active", Boolean.valueOf(r9.zze));
        r1.put("trigger_event_name", r9.zzf);
        r1.put("trigger_timeout", Long.valueOf(r9.zzh));
        r1.put("timed_out_event", this.zzs.zzv().zzao(r9.zzg));
        r1.put("creation_timestamp", Long.valueOf(r9.zzd));
        r1.put("triggered_event", this.zzs.zzv().zzao(r9.zzi));
        r1.put("triggered_timestamp", Long.valueOf(r9.zzc.zzc));
        r1.put("time_to_live", Long.valueOf(r9.zzj));
        r1.put("expired_event", this.zzs.zzv().zzao(r9.zzk));
    L13:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error storing conditional user property", zzey.zzn(r0), e);
    L15:
        return true;
    L10:
        if (zzh().insertWithOnConflict("conditional_properties", null, r1, 5) != (-1)) goto L15;
        this.zzs.zzaz().zzd().zzb("Failed to insert/update conditional user property (got -1)", zzey.zzn(r0));     // Catch: SQLiteException -> L13
        goto L15
    }

    @WorkerThread
    public final boolean zzL(zzln r10) {
        Preconditions.checkNotNull(r10);
        zzg();
        zzW();
        if (zzp(r10.zza, r10.zzc) == null) goto L5;
    L15:
        ContentValues r0 = new ContentValues();
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.zza);
        r0.put("origin", r10.zzb);
        r0.put("name", r10.zzc);
        r0.put("set_timestamp", Long.valueOf(r10.zzd));
        zzV(r0, "value", r10.zze);
    L20:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error storing user property. appId", zzey.zzn(r10.zza), e);
    L22:
        return true;
    L17:
        if (zzh().insertWithOnConflict("user_attributes", null, r0, 5) != (-1)) goto L22;
        this.zzs.zzaz().zzd().zzb("Failed to insert/update user property (got -1). appId", zzey.zzn(r10.zza));     // Catch: SQLiteException -> L20
        goto L22
    L5:
        if (zzlp.zzai(r10.zzc) == false) goto L11;
        if (zzZ("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{r10.zza}) < this.zzs.zzf().zzf(r10.zza, zzel.zzF, 25, 100)) goto L15;
        return false;
    L11:
        if ("_npa".equals(r10.zzc) == true) goto L15;
        long r3 = zzZ("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{r10.zza, r10.zzb});
        this.zzs.zzf();
        if (r3 < 25) goto L15;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0225: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:99:0x0225 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void zzU(String r21, long r22, long r24, zzlf r26) {
        Preconditions.checkNotNull(r26);
        zzg();
        zzW();
        Cursor r3 = null;
        String r4 = null;
        r4 = null;
        r4 = null;
        SQLiteDatabase r0 = zzh();     // Catch: Throwable -> L90 SQLiteException -> L92
        ?? r5 = TextUtils.isEmpty(null);     // Catch: Throwable -> L90 SQLiteException -> L92
        String r6 = "";
        if (r5 == 0) goto L22;
        if (r24 == (-1)) goto L9;
        String[] r7 = {String.valueOf(r24), String.valueOf(r22)};     // Catch: Throwable -> L90 SQLiteException -> L92
    L10:
        if (r24 == (-1)) goto L12;
        r6 = "rowid <= ? and ";
    L12:
        Cursor r8 = r0.rawQuery("select app_id, metadata_fingerprint from raw_events where " + r6 + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", r7);     // Catch: Throwable -> L90 SQLiteException -> L92
        if (r8.moveToFirst() == true) goto L17;
        r8.close();
        return;
    L17:
        r4 = r8.getString(0);     // Catch: SQLiteException -> L19 Throwable -> L98
        String r9 = r8.getString(1);     // Catch: SQLiteException -> L19 Throwable -> L98
        r8.close();     // Catch: SQLiteException -> L19 Throwable -> L98
    L33:
        Cursor r16 = r8;
        String r17 = r9;
        Cursor r12 = r0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r4, r17}, null, null, "rowid", "2");     // Catch: Throwable -> L86 SQLiteException -> L88
    L111:
    L83:
        e = e;
    L85:
        r5 = r12;
    L94:
        this.zzs.zzaz().zzd().zzc("Data loss. Error selecting raw event. appId", zzey.zzn(r4), e);     // Catch: Throwable -> L98
        if (r5 == 0) goto L115;
        r5.close();
        return;
    L115:
        return;
    L80:
        th = th;
    L82:
        r3 = r12;
    L100:
        if (r3 == null) goto L102;
        r3.close();
    L102:
        throw th;
    L36:
        if (r12.moveToFirst() == true) goto L103;
        this.zzs.zzaz().zzd().zzb("Raw event metadata record is missing. appId", zzey.zzn(r4));     // Catch: Throwable -> L80 SQLiteException -> L83
        r12.close();
        return;
    L103:
        com.google.android.gms.internal.measurement.zzgc r10 = (com.google.android.gms.internal.measurement.zzgc) ((com.google.android.gms.internal.measurement.zzgb) zzlk.zzl(com.google.android.gms.internal.measurement.zzgc.zzu(), r12.getBlob(0))).zzaE();     // Catch: IOException -> L71 Throwable -> L80 SQLiteException -> L83
    L43:
        if (r12.moveToNext() == false) goto L45;
        this.zzs.zzaz().zzk().zzb("Get multiple raw event metadata records, expected one. appId", zzey.zzn(r4));     // Catch: Throwable -> L80 SQLiteException -> L83
    L45:
        r12.close();     // Catch: Throwable -> L80 SQLiteException -> L83
        Preconditions.checkNotNull(r10);     // Catch: Throwable -> L80 SQLiteException -> L83
        r26.zza = r10;     // Catch: Throwable -> L80 SQLiteException -> L83
        if (r24 == (-1)) goto L48;
        String r11 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
        String[] r13 = {r4, r17, String.valueOf(r24)};     // Catch: Throwable -> L80 SQLiteException -> L83
    L51:
        Cursor r14 = r0.query("raw_events", new String[]{"rowid", "name", "timestamp", RemoteMessageConst.DATA}, r11, r13, null, null, "rowid", null);     // Catch: Throwable -> L76 SQLiteException -> L78
        if (r14.moveToFirst() == false) goto L68;
    L54:
        long r15 = r14.getLong(0);     // Catch: SQLiteException -> L19 Throwable -> L98
        com.google.android.gms.internal.measurement.zzfr r1 = (com.google.android.gms.internal.measurement.zzfr) zzlk.zzl(com.google.android.gms.internal.measurement.zzfs.zze(), r14.getBlob(3));     // Catch: SQLiteException -> L19 IOException -> L61 Throwable -> L98
        r1.zzi(r14.getString(1));     // Catch: SQLiteException -> L19 Throwable -> L98
        r1.zzm(r14.getLong(2));     // Catch: SQLiteException -> L19 Throwable -> L98
        if (r26.zza(r15, (com.google.android.gms.internal.measurement.zzfs) r1.zzaE()) == false) goto L59;
    L65:
        if (r14.moveToNext() == true) goto L54;
        r14.close();
        return;
    L59:
        r14.close();
        return;
    L61:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Data loss. Failed to merge raw event. appId", zzey.zzn(r4), e);     // Catch: SQLiteException -> L19 Throwable -> L98
        goto L65
    L68:
        this.zzs.zzaz().zzk().zzb("Raw event data disappeared while in transaction. appId", zzey.zzn(r4));     // Catch: SQLiteException -> L19 Throwable -> L98
        r14.close();
        return;
    L48:
        r11 = "app_id = ? and metadata_fingerprint = ?";
        r13 = new String[]{r4, r17};     // Catch: Throwable -> L80 SQLiteException -> L83
    L71:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Data loss. Failed to merge raw event metadata. appId", zzey.zzn(r4), e);     // Catch: Throwable -> L76 SQLiteException -> L78
        r12.close();
        return;
    L78:
        e = e;
    L76:
        th = th;
    L88:
        e = e;
        r5 = r16;
    L86:
        th = th;
        r3 = r16;
        goto L100
    L9:
        r7 = new String[]{String.valueOf(r22)};     // Catch: Throwable -> L90 SQLiteException -> L92
        goto L10
    L22:
        if (r24 == (-1)) goto L24;
        String[] r18 = {null, String.valueOf(r24)};     // Catch: Throwable -> L90 SQLiteException -> L92
    L25:
        if (r24 == (-1)) goto L27;
        r6 = " and rowid <= ?";
    L27:
        r8 = r0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + r6 + " order by rowid limit 1;", r18);     // Catch: Throwable -> L90 SQLiteException -> L92
        if (r8.moveToFirst() == true) goto L32;
        r8.close();
        return;
    L32:
        r9 = r8.getString(0);     // Catch: SQLiteException -> L19 Throwable -> L98
        r8.close();     // Catch: SQLiteException -> L19 Throwable -> L98
        goto L33
    L24:
        r18 = new String[]{null};     // Catch: Throwable -> L90 SQLiteException -> L92
    L19:
        e = e;
    L98:
        th = th;
        r3 = r4;
    L92:
        e = e;
        r5 = 0;
    L90:
        th = th;
        goto L100
    }

    @WorkerThread
    public final int zza(String r6, String r7) {
        Preconditions.checkNotEmpty(r6);
        Preconditions.checkNotEmpty(r7);
        zzg();
        zzW();
        return zzh().delete("conditional_properties", "app_id=? and name=?", new String[]{r6, r7});
    L5:
        e = move-exception;
        this.zzs.zzaz().zzd().zzd("Error deleting conditional property", zzey.zzn(r6), this.zzs.zzj().zzf(r7), e);
        return 0;
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    protected final long zzc(String r18, String r19) {
        Preconditions.checkNotEmpty(r18);
        Preconditions.checkNotEmpty("first_open_count");
        zzg();
        zzW();
        SQLiteDatabase r4 = zzh();
        r4.beginTransaction();
        long r5 = 0;
        long r12 = zzaa("select first_open_count from app2 where app_id=?", new String[]{r18}, -1);     // Catch: Throwable -> L21 SQLiteException -> L23
        if (r12 != (-1)) goto L29;
        ContentValues r13 = new ContentValues();     // Catch: Throwable -> L21 SQLiteException -> L23
        r13.put(HiAnalyticsConstant.BI_KEY_APP_ID, r18);     // Catch: Throwable -> L21 SQLiteException -> L23
        r13.put("first_open_count", 0);     // Catch: Throwable -> L21 SQLiteException -> L23
        r13.put("previous_install_count", 0);     // Catch: Throwable -> L21 SQLiteException -> L23
        if (r4.insertWithOnConflict("app2", null, r13, 5) != (-1)) goto L11;
        this.zzs.zzaz().zzd().zzc("Failed to insert column (got -1). appId", zzey.zzn(r18), "first_open_count");     // Catch: Throwable -> L21 SQLiteException -> L23
        r4.endTransaction();
        return -1;
    L11:
        r12 = 0;
    L29:
        ContentValues r14 = new ContentValues();     // Catch: SQLiteException -> L19 Throwable -> L21
        r14.put(HiAnalyticsConstant.BI_KEY_APP_ID, r18);     // Catch: SQLiteException -> L19 Throwable -> L21
        r14.put("first_open_count", Long.valueOf(1 + r12));     // Catch: SQLiteException -> L19 Throwable -> L21
        if (r4.update("app2", r14, "app_id = ?", new String[]{r18}) != 0) goto L17;
        this.zzs.zzaz().zzd().zzc("Failed to update column (got 0). appId", zzey.zzn(r18), "first_open_count");     // Catch: SQLiteException -> L19 Throwable -> L21
        r4.endTransaction();
        return -1;
    L17:
        r4.setTransactionSuccessful();     // Catch: SQLiteException -> L19 Throwable -> L21
        r4.endTransaction();
        return r12;
    L19:
        e = e;
        r5 = r12;
    L24:
        this.zzs.zzaz().zzd().zzd("Error inserting column. appId", zzey.zzn(r18), "first_open_count", e);     // Catch: Throwable -> L21
        r4.endTransaction();
        return r5;
    L23:
        e = e;
    L21:
        th = move-exception;
        r4.endTransaction();
        throw th;
    }

    @WorkerThread
    public final long zzd() {
        return zzaa("select max(bundle_end_timestamp) from queue", null, 0);
    }

    @WorkerThread
    public final long zze() {
        return zzaa("select max(timestamp) from raw_events", null, 0);
    }

    public final long zzf(String r4) {
        Preconditions.checkNotEmpty(r4);
        return zzaa("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{r4}, 0);
    }

    @VisibleForTesting
    @WorkerThread
    final SQLiteDatabase zzh() {
        zzg();
        return this.zzj.getWritableDatabase();
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error opening database", e);
        throw e;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00d6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:44:0x00d6 */
    public final Bundle zzi(String r8) {
        zzg();
        zzW();
        Cursor r0 = null;
        Cursor r1 = zzh().rawQuery("select parameters from default_event_params where app_id=?", new String[]{r8});     // Catch: Throwable -> L35 SQLiteException -> L37
    L33:
        e = e;
    L39:
        this.zzs.zzaz().zzd().zzb("Error selecting default event parameters", e);     // Catch: Throwable -> L43
        if (r1 == null) goto L42;
        r1.close();
    L42:
        return null;
    L5:
        if (r1.moveToFirst() == true) goto L50;
        this.zzs.zzaz().zzj().zza("Default event parameters not found");     // Catch: SQLiteException -> L33 Throwable -> L43
        r1.close();
        return null;
    L50:
        com.google.android.gms.internal.measurement.zzfs r2 = (com.google.android.gms.internal.measurement.zzfs) ((com.google.android.gms.internal.measurement.zzfr) zzlk.zzl(com.google.android.gms.internal.measurement.zzfs.zze(), r1.getBlob(0))).zzaE();     // Catch: IOException -> L29 SQLiteException -> L33 Throwable -> L43
        this.zzf.zzu();     // Catch: SQLiteException -> L33 Throwable -> L43
        List r9 = r2.zzi();     // Catch: SQLiteException -> L33 Throwable -> L43
        Bundle r3 = new Bundle();     // Catch: SQLiteException -> L33 Throwable -> L43
        Iterator r10 = r9.iterator();     // Catch: SQLiteException -> L33 Throwable -> L43
    L13:
        if (r10.hasNext() == false) goto L27;
        com.google.android.gms.internal.measurement.zzfw r4 = (com.google.android.gms.internal.measurement.zzfw) r10.next();     // Catch: SQLiteException -> L33 Throwable -> L43
        String r5 = r4.zzg();     // Catch: SQLiteException -> L33 Throwable -> L43
        if (r4.zzu() == true) goto L16;
        if (r4.zzv() == true) goto L19;
        if (r4.zzy() == true) goto L22;
        if (r4.zzw() == false) goto L13;
        r3.putLong(r5, r4.zzd());     // Catch: SQLiteException -> L33 Throwable -> L43
        goto L13
    L22:
        r3.putString(r5, r4.zzh());     // Catch: SQLiteException -> L33 Throwable -> L43
        goto L13
    L19:
        r3.putFloat(r5, r4.zzb());     // Catch: SQLiteException -> L33 Throwable -> L43
        goto L13
    L16:
        r3.putDouble(r5, r4.zza());     // Catch: SQLiteException -> L33 Throwable -> L43
        goto L13
    L27:
        r1.close();
        return r3;
    L29:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Failed to retrieve default event parameters. appId", zzey.zzn(r8), e);     // Catch: SQLiteException -> L33 Throwable -> L43
        r1.close();
        return null;
    L43:
        th = th;
        r0 = r1;
    L45:
        if (r0 == null) goto L47;
        r0.close();
    L47:
        throw th;
    L37:
        e = e;
        r1 = null;
    L35:
        th = th;
        goto L45
    }

    @WorkerThread
    public final zzg zzj(String r35) {
        Preconditions.checkNotEmpty(r35);
        zzg();
        zzW();
        Cursor r3 = null;
        boolean r0 = true;
        Cursor r4 = zzh().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{r35}, null, null, null);     // Catch: Throwable -> L49 SQLiteException -> L51
    L47:
        e = e;
    L53:
        this.zzs.zzaz().zzd().zzc("Error querying app. appId", zzey.zzn(r35), e);     // Catch: Throwable -> L57
        if (r4 == null) goto L56;
        r4.close();
    L56:
        return null;
    L57:
        th = th;
        r3 = r4;
    L59:
        if (r3 == null) goto L61;
        r3.close();
    L61:
        throw th;
    L5:
        if (r4.moveToFirst() == true) goto L8;
        r4.close();
        return null;
    L8:
        zzg r5 = new zzg(this.zzf.zzq(), r35);     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzI(r4.getString(0));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzX(r4.getString(1));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzaf(r4.getString(2));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzab(r4.getLong(3));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzac(r4.getLong(4));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzaa(r4.getLong(5));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzK(r4.getString(6));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzJ(r4.getString(7));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzY(r4.getLong(8));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzT(r4.getLong(9));     // Catch: SQLiteException -> L47 Throwable -> L57
        if (r4.isNull(10) == false) goto L11;
    L14:
        boolean r6 = true;
    L15:
        r5.zzad(r6);     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzS(r4.getLong(11));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzQ(r4.getLong(12));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzP(r4.getLong(13));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzN(r4.getLong(14));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzM(r4.getLong(15));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzV(r4.getLong(16));     // Catch: SQLiteException -> L47 Throwable -> L57
        if (r4.isNull(17) == false) goto L18;
        long r7 = -2147483648L;
    L19:
        r5.zzL(r7);     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzW(r4.getString(18));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzO(r4.getLong(19));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzR(r4.getLong(20));     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzZ(r4.getString(21));     // Catch: SQLiteException -> L47 Throwable -> L57
        long r8 = 0;
        if (this.zzs.zzf().zzs(null, zzel.zzah) == true) goto L27;
        if (r4.isNull(22) == false) goto L24;
        long r9 = 0;
    L25:
        r5.zzH(r9);     // Catch: SQLiteException -> L47 Throwable -> L57
        goto L27
    L24:
        r9 = r4.getLong(22);     // Catch: SQLiteException -> L47 Throwable -> L57
    L27:
        if (r4.isNull(23) == false) goto L29;
    L32:
        r5.zzG(r0);     // Catch: SQLiteException -> L47 Throwable -> L57
        r5.zzF(r4.getString(24));     // Catch: SQLiteException -> L47 Throwable -> L57
        if (r4.isNull(25) == true) goto L36;
        r8 = r4.getLong(25);     // Catch: SQLiteException -> L47 Throwable -> L57
    L36:
        r5.zzU(r8);     // Catch: SQLiteException -> L47 Throwable -> L57
        if (r4.isNull(26) == true) goto L39;
        r5.zzag(Arrays.asList(r4.getString(26).split(",", -1)));     // Catch: SQLiteException -> L47 Throwable -> L57
    L39:
        zzpp.zzc();     // Catch: SQLiteException -> L47 Throwable -> L57
        if (this.zzs.zzf().zzs(null, zzel.zzaH) == false) goto L42;
        r5.zzah(r4.getString(28));     // Catch: SQLiteException -> L47 Throwable -> L57
    L42:
        r5.zzD();     // Catch: SQLiteException -> L47 Throwable -> L57
        if (r4.moveToNext() == false) goto L45;
        this.zzs.zzaz().zzd().zzb("Got multiple records for app, expected one. appId", zzey.zzn(r35));     // Catch: SQLiteException -> L47 Throwable -> L57
    L45:
        r4.close();
        return r5;
    L29:
        if (r4.getInt(23) != 0) goto L32;
        r0 = false;
        goto L32
    L18:
        r7 = r4.getInt(17);     // Catch: SQLiteException -> L47 Throwable -> L57
        goto L19
    L11:
        if (r4.getInt(10) != 0) goto L14;
        r6 = false;
        goto L15
    L51:
        e = e;
        r4 = null;
    L49:
        th = th;
        goto L59
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0123: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:31:0x0123 */
    @WorkerThread
    public final zzab zzk(String r31, String r32) {
        Preconditions.checkNotEmpty(r31);
        Preconditions.checkNotEmpty(r32);
        zzg();
        zzW();
        Cursor r9 = null;
        Cursor r10 = zzh().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{r31, r32}, null, null, null);     // Catch: Throwable -> L22 SQLiteException -> L24
    L20:
        e = e;
    L26:
        this.zzs.zzaz().zzd().zzd("Error querying conditional property", zzey.zzn(r31), this.zzs.zzj().zzf(r32), e);     // Catch: Throwable -> L30
        if (r10 == null) goto L29;
        r10.close();
    L29:
        return null;
    L5:
        if (r10.moveToFirst() == true) goto L8;
        r10.close();
        return null;
    L8:
        String r4 = r10.getString(0);     // Catch: SQLiteException -> L20 Throwable -> L30
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        String r17 = r4;
        Object r6 = zzq(r10, 1);     // Catch: SQLiteException -> L20 Throwable -> L30
        if (r10.getInt(2) == 0) goto L14;
        boolean r21 = true;
    L15:
        String r22 = r10.getString(3);     // Catch: SQLiteException -> L20 Throwable -> L30
        long r24 = r10.getLong(4);     // Catch: SQLiteException -> L20 Throwable -> L30
        zzlk r0 = this.zzf.zzu();     // Catch: SQLiteException -> L20 Throwable -> L30
        byte[] r2 = r10.getBlob(5);     // Catch: SQLiteException -> L20 Throwable -> L30
        Parcelable.Creator<zzav> r3 = zzav.CREATOR;     // Catch: SQLiteException -> L20 Throwable -> L30
        zzav r23 = (zzav) r0.zzh(r2, r3);     // Catch: SQLiteException -> L20 Throwable -> L30
        zzab r1 = new zzab(r31, r17, new zzll(r32, r10.getLong(8), r6, r17), r10.getLong(6), r21, r22, r23, r24, (zzav) this.zzf.zzu().zzh(r10.getBlob(7), r3), r10.getLong(9), (zzav) this.zzf.zzu().zzh(r10.getBlob(10), r3));     // Catch: SQLiteException -> L20 Throwable -> L30
        if (r10.moveToNext() == false) goto L18;
        this.zzs.zzaz().zzd().zzc("Got multiple records for conditional property, expected one", zzey.zzn(r31), this.zzs.zzj().zzf(r32));     // Catch: SQLiteException -> L20 Throwable -> L30
    L18:
        r10.close();
        return r1;
    L14:
        r21 = false;
        goto L15
    L30:
        th = th;
        r9 = r10;
    L32:
        if (r9 == null) goto L34;
        r9.close();
    L34:
        throw th;
    L24:
        e = e;
        r10 = null;
    L22:
        th = th;
        goto L32
    }

    @WorkerThread
    public final zzaj zzl(long r12, String r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19) {
        return zzm(r12, r14, 1, false, false, r17, false, r19);
    }

    @WorkerThread
    public final zzaj zzm(long r16, String r18, long r19, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25) {
        Preconditions.checkNotEmpty(r18);
        zzg();
        zzW();
        String[] r2 = {r18};
        zzaj r4 = new zzaj();
        Cursor r5 = null;
        SQLiteDatabase r14 = zzh();     // Catch: Throwable -> L24 SQLiteException -> L26
        Cursor r6 = r14.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{r18}, null, null, null);     // Catch: Throwable -> L24 SQLiteException -> L26
        if (r6.moveToFirst() == true) goto L9;
        this.zzs.zzaz().zzk().zzb("Not updating daily counts, app is not known. appId", zzey.zzn(r18));     // Catch: Throwable -> L24 SQLiteException -> L26
        r6.close();
        return r4;
    L9:
        if (r6.getLong(0) != r16) goto L11;
        r4.zzb = r6.getLong(1);     // Catch: Throwable -> L24 SQLiteException -> L26
        r4.zza = r6.getLong(2);     // Catch: Throwable -> L24 SQLiteException -> L26
        r4.zzc = r6.getLong(3);     // Catch: Throwable -> L24 SQLiteException -> L26
        r4.zzd = r6.getLong(4);     // Catch: Throwable -> L24 SQLiteException -> L26
        r4.zze = r6.getLong(5);     // Catch: Throwable -> L24 SQLiteException -> L26
    L11:
        if (r21 == false) goto L13;
        r4.zzb += r19;     // Catch: Throwable -> L24 SQLiteException -> L26
    L13:
        if (r22 == false) goto L15;
        r4.zza += r19;     // Catch: Throwable -> L24 SQLiteException -> L26
    L15:
        if (r23 == false) goto L17;
        r4.zzc += r19;     // Catch: Throwable -> L24 SQLiteException -> L26
    L17:
        if (r24 == false) goto L19;
        r4.zzd += r19;     // Catch: Throwable -> L24 SQLiteException -> L26
    L19:
        if (r25 == false) goto L21;
        r4.zze += r19;     // Catch: Throwable -> L24 SQLiteException -> L26
    L21:
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("day", Long.valueOf(r16));     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("daily_public_events_count", Long.valueOf(r4.zza));     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("daily_events_count", Long.valueOf(r4.zzb));     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("daily_conversions_count", Long.valueOf(r4.zzc));     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("daily_error_events_count", Long.valueOf(r4.zzd));     // Catch: Throwable -> L24 SQLiteException -> L26
        r0.put("daily_realtime_events_count", Long.valueOf(r4.zze));     // Catch: Throwable -> L24 SQLiteException -> L26
        r14.update("apps", r0, "app_id=?", r2);     // Catch: Throwable -> L24 SQLiteException -> L26
        r6.close();
        return r4;
    L24:
        th = move-exception;
        if (0 == 0) goto L33;
        r5.close();
    L33:
        throw th;
    L26:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error updating daily counts. appId", zzey.zzn(r18), e);     // Catch: Throwable -> L24
        if (0 == 0) goto L30;
        r5.close();
    L30:
        return r4;
    }

    @WorkerThread
    public final zzar zzn(String r28, String r29) {
        Preconditions.checkNotEmpty(r28);
        Preconditions.checkNotEmpty(r29);
        zzg();
        zzW();
        Cursor r19 = null;
        boolean r10 = false;
        Cursor r13 = zzh().query("events", (String[]) new ArrayList(Arrays.asList(new String[]{"lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"})).toArray(new String[0]), "app_id=? and name=?", new String[]{r28, r29}, null, null, null);     // Catch: Throwable -> L52 SQLiteException -> L54
    L71:
    L49:
        e = e;
        Cursor r25 = r13;
    L51:
        Cursor r14 = r25;
    L65:
        this.zzs.zzaz().zzd().zzd("Error querying events. appId", zzey.zzn(r28), this.zzs.zzj().zzd(r29), e);     // Catch: Throwable -> L60
        if (r14 == null) goto L59;
        r14.close();
    L59:
        return null;
    L60:
        th = th;
        r19 = r14;
    L62:
        if (r19 == null) goto L64;
        r19.close();
    L64:
        throw th;
    L46:
        th = th;
        r25 = r13;
    L48:
        r19 = r25;
        goto L62
    L5:
        if (r13.moveToFirst() == true) goto L8;
        r13.close();
        return null;
    L8:
        long r5 = r13.getLong(0);     // Catch: Throwable -> L46 SQLiteException -> L49
        long r7 = r13.getLong(1);     // Catch: Throwable -> L46 SQLiteException -> L49
        long r16 = r13.getLong(2);     // Catch: Throwable -> L46 SQLiteException -> L49
        if (r13.isNull(3) == false) goto L11;
        long r20 = 0;
    L13:
        if (r13.isNull(4) == false) goto L15;
        Long r0 = null;
    L17:
        if (r13.isNull(5) == false) goto L19;
        Long r18 = null;
    L21:
        if (r13.isNull(6) == false) goto L23;
        Long r22 = null;
    L25:
        if (r13.isNull(7) == false) goto L27;
        Boolean r23 = null;
    L32:
        if (r13.isNull(8) == false) goto L34;
        long r9 = 0;
    L35:
        r25 = r13;
        zzar r24 = new zzar(r28, r29, r5, r7, r9, r16, r20, r0, r18, r22, r23);     // Catch: Throwable -> L42 SQLiteException -> L44
        if (r25.moveToNext() == false) goto L40;
        this.zzs.zzaz().zzd().zzb("Got multiple records for event aggregates, expected one. appId", zzey.zzn(r28));     // Catch: Throwable -> L42 SQLiteException -> L44
    L40:
        r25.close();
        return r24;
    L44:
        e = e;
    L42:
        th = th;
        goto L48
    L34:
        r9 = r13.getLong(8);     // Catch: Throwable -> L46 SQLiteException -> L49
        goto L35
    L27:
        if (r13.getLong(7) != 1) goto L29;
        r10 = true;
    L29:
        r23 = Boolean.valueOf(r10);     // Catch: Throwable -> L46 SQLiteException -> L49
        goto L32
    L23:
        r22 = Long.valueOf(r13.getLong(6));     // Catch: Throwable -> L46 SQLiteException -> L49
        goto L25
    L19:
        r18 = Long.valueOf(r13.getLong(5));     // Catch: Throwable -> L46 SQLiteException -> L49
        goto L21
    L15:
        r0 = Long.valueOf(r13.getLong(4));     // Catch: Throwable -> L46 SQLiteException -> L49
        goto L17
    L11:
        r20 = r13.getLong(3);     // Catch: Throwable -> L46 SQLiteException -> L49
    L54:
        e = e;
        r14 = null;
    L52:
        th = th;
        goto L62
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00a3: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:28:0x00a3 */
    @WorkerThread
    public final zzln zzp(String r20, String r21) {
        Preconditions.checkNotEmpty(r20);
        Preconditions.checkNotEmpty(r21);
        zzg();
        zzW();
        Cursor r10 = null;
        Cursor r11 = zzh().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{r20, r21}, null, null, null);     // Catch: Throwable -> L19 SQLiteException -> L21
    L17:
        e = e;
    L23:
        this.zzs.zzaz().zzd().zzd("Error querying user property. appId", zzey.zzn(r20), this.zzs.zzj().zzf(r21), e);     // Catch: Throwable -> L27
        if (r11 == null) goto L26;
        r11.close();
    L26:
        return null;
    L5:
        if (r11.moveToFirst() == true) goto L8;
        r11.close();
        return null;
    L8:
        long r6 = r11.getLong(0);     // Catch: SQLiteException -> L17 Throwable -> L27
        Object r8 = zzq(r11, 1);     // Catch: SQLiteException -> L17 Throwable -> L27
        if (r8 != null) goto L12;
        r11.close();
        return null;
    L12:
        zzln r0 = new zzln(r20, r11.getString(2), r21, r6, r8);     // Catch: SQLiteException -> L17 Throwable -> L27
        if (r11.moveToNext() == false) goto L15;
        this.zzs.zzaz().zzd().zzb("Got multiple records for user property, expected one. appId", zzey.zzn(r20));     // Catch: SQLiteException -> L17 Throwable -> L27
    L15:
        r11.close();
        return r0;
    L27:
        th = th;
        r10 = r11;
    L29:
        if (r10 == null) goto L31;
        r10.close();
    L31:
        throw th;
    L21:
        e = e;
        r11 = null;
    L19:
        th = th;
        goto L29
    }

    @VisibleForTesting
    @WorkerThread
    final Object zzq(Cursor r4, int r5) {
        int r0 = r4.getType(r5);
        if (r0 != 0) goto L5;
        this.zzs.zzaz().zzd().zza("Loaded invalid null value from database");
        return null;
    L5:
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L19;
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L14;
        this.zzs.zzaz().zzd().zzb("Loaded invalid unknown value type, ignoring it", Integer.valueOf(r0));
        return null;
    L14:
        this.zzs.zzaz().zzd().zza("Loaded invalid blob type value, ignoring it");
        return null;
    L17:
        return r4.getString(r5);
    L19:
        return Double.valueOf(r4.getDouble(r5));
    L21:
        return Long.valueOf(r4.getLong(r5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @WorkerThread
    public final String zzr() {
        SQLiteDatabase r0 = zzh();
        ?? r1 = 0;
        Cursor r2 = r0.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);     // Catch: Throwable -> L13 SQLiteException -> L15
    L11:
        SQLiteException e = e;
    L17:
        this.zzs.zzaz().zzd().zzb("Database error getting next bundle app id", e);     // Catch: Throwable -> L21
        if (r2 == null) goto L20;
        r2.close();
    L20:
        return null;
    L5:
        if (r2.moveToFirst() == false) goto L9;
        String r3 = r2.getString(0);     // Catch: SQLiteException -> L11 Throwable -> L21
        r2.close();
        return r3;
    L9:
        r2.close();
        return null;
    L21:
        th = move-exception;
        r1 = r0;
        th = th;
    L23:
        if (r1 == 0) goto L25;
        r1.close();
    L25:
        throw th;
    L15:
        e = move-exception;
        e = e;
        r2 = null;
    L13:
        th = th;
        goto L23
    }

    @WorkerThread
    public final List zzs(String r3, String r4, String r5) {
        Preconditions.checkNotEmpty(r3);
        zzg();
        zzW();
        ArrayList r0 = new ArrayList(3);
        r0.add(r3);
        StringBuilder r6 = new StringBuilder("app_id=?");
        if (TextUtils.isEmpty(r4) == true) goto L6;
        r0.add(r4);
        r6.append(" and origin=?");
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        r0.add(String.valueOf(r5).concat("*"));
        r6.append(" and name glob ?");
    L8:
        String[] r7 = (String[]) r0.toArray(new String[r0.size()]);
        return zzt(r6.toString(), r7);
    }

    public final List zzt(String r28, String[] r29) {
        zzg();
        zzW();
        ArrayList r0 = new ArrayList();
        Cursor r11 = null;
        SQLiteDatabase r2 = zzh();     // Catch: Throwable -> L18 SQLiteException -> L20
        String[] r4 = {HiAnalyticsConstant.BI_KEY_APP_ID, "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};     // Catch: Throwable -> L18 SQLiteException -> L20
        this.zzs.zzf();     // Catch: Throwable -> L18 SQLiteException -> L20
        r11 = r2.query("conditional_properties", r4, r28, r29, null, null, "rowid", "1001");     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r11.moveToFirst() == false) goto L16;
    L5:
        int r3 = r0.size();     // Catch: Throwable -> L18 SQLiteException -> L20
        this.zzs.zzf();     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r3 >= 1000) goto L7;
        String r13 = r11.getString(0);     // Catch: Throwable -> L18 SQLiteException -> L20
        String r14 = r11.getString(1);     // Catch: Throwable -> L18 SQLiteException -> L20
        String r5 = r11.getString(2);     // Catch: Throwable -> L18 SQLiteException -> L20
        Object r8 = zzq(r11, 3);     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r11.getInt(4) == 0) goto L11;
        boolean r18 = true;
    L12:
        String r19 = r11.getString(5);     // Catch: Throwable -> L18 SQLiteException -> L20
        long r21 = r11.getLong(6);     // Catch: Throwable -> L18 SQLiteException -> L20
        zzlk r6 = this.zzf.zzu();     // Catch: Throwable -> L18 SQLiteException -> L20
        byte[] r7 = r11.getBlob(7);     // Catch: Throwable -> L18 SQLiteException -> L20
        Parcelable.Creator<zzav> r9 = zzav.CREATOR;     // Catch: Throwable -> L18 SQLiteException -> L20
        zzav r20 = (zzav) r6.zzh(r7, r9);     // Catch: Throwable -> L18 SQLiteException -> L20
        long r16 = r11.getLong(8);     // Catch: Throwable -> L18 SQLiteException -> L20
        zzav r23 = (zzav) this.zzf.zzu().zzh(r11.getBlob(9), r9);     // Catch: Throwable -> L18 SQLiteException -> L20
        long r10 = r11.getLong(10);     // Catch: Throwable -> L18 SQLiteException -> L20
        long r24 = r11.getLong(11);     // Catch: Throwable -> L18 SQLiteException -> L20
        zzav r26 = (zzav) this.zzf.zzu().zzh(r11.getBlob(12), r9);     // Catch: Throwable -> L18 SQLiteException -> L20
        r0.add(new zzab(r13, r14, new zzll(r5, r10, r8, r14), r16, r18, r19, r20, r21, r23, r24, r26));     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r11.moveToNext() == true) goto L5;
    L14:
        r11.close();
        return r0;
    L11:
        r18 = false;
        goto L12
    L7:
        zzew r12 = this.zzs.zzaz().zzd();     // Catch: Throwable -> L18 SQLiteException -> L20
        this.zzs.zzf();     // Catch: Throwable -> L18 SQLiteException -> L20
        r12.zzb("Read more than the max allowed conditional properties, ignoring extra", 1000);     // Catch: Throwable -> L18 SQLiteException -> L20
    L16:
        r11.close();
        return r0;
    L18:
        th = move-exception;
        if (r11 == null) goto L27;
        r11.close();
    L27:
        throw th;
    L20:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Error querying conditional user property value", e);     // Catch: Throwable -> L18
        List r1 = Collections.emptyList();     // Catch: Throwable -> L18
        if (r11 == null) goto L24;
        r11.close();
    L24:
        return r1;
    }

    @WorkerThread
    public final List zzu(String r14) {
        Preconditions.checkNotEmpty(r14);
        zzg();
        zzW();
        ArrayList r0 = new ArrayList();
        Cursor r10 = null;
        this.zzs.zzf();     // Catch: Throwable -> L18 SQLiteException -> L20
        r10 = zzh().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{r14}, null, null, "rowid", "1000");     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r10.moveToFirst() == false) goto L16;
    L5:
        String r5 = r10.getString(0);     // Catch: Throwable -> L18 SQLiteException -> L20
        String r1 = r10.getString(1);     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        String r4 = r1;
        long r6 = r10.getLong(2);     // Catch: Throwable -> L18 SQLiteException -> L20
        Object r8 = zzq(r10, 3);     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r8 != null) goto L11;
        this.zzs.zzaz().zzd().zzb("Read invalid user property value, ignoring it. appId", zzey.zzn(r14));     // Catch: Throwable -> L18 SQLiteException -> L20
    L13:
        if (r10.moveToNext() == true) goto L5;
        r10.close();
        return r0;
    L11:
        r0.add(new zzln(r14, r4, r5, r6, r8));     // Catch: Throwable -> L18 SQLiteException -> L20
        goto L13
    L16:
        r10.close();
        return r0;
    L18:
        th = move-exception;
        if (r10 == null) goto L27;
        r10.close();
    L27:
        throw th;
    L20:
        e = move-exception;
        this.zzs.zzaz().zzd().zzc("Error querying user properties. appId", zzey.zzn(r14), e);     // Catch: Throwable -> L18
        List r15 = Collections.emptyList();     // Catch: Throwable -> L18
        if (r10 == null) goto L24;
        r10.close();
    L24:
        return r15;
    }

    @WorkerThread
    public final List zzv(String r18, String r19, String r20) {
        Preconditions.checkNotEmpty(r18);
        zzg();
        zzW();
        ArrayList r2 = new ArrayList();
        Cursor r12 = null;
        ArrayList r3 = new ArrayList(3);     // Catch: Throwable -> L31 SQLiteException -> L35
        r3.add(r18);     // Catch: Throwable -> L31 SQLiteException -> L33
        StringBuilder r4 = new StringBuilder("app_id=?");     // Catch: Throwable -> L31 SQLiteException -> L33
        if (TextUtils.isEmpty(r19) == true) goto L9;
        String r15 = r19;
        r3.add(r15);     // Catch: SQLiteException -> L29 Throwable -> L31
        r4.append(" and origin=?");     // Catch: SQLiteException -> L29 Throwable -> L31
    L11:
        if (TextUtils.isEmpty(r20) == true) goto L13;
        r3.add(r20 + "*");     // Catch: SQLiteException -> L29 Throwable -> L31
        r4.append(" and name glob ?");     // Catch: SQLiteException -> L29 Throwable -> L31
    L13:
        String[] r7 = (String[]) r3.toArray(new String[r3.size()]);     // Catch: SQLiteException -> L29 Throwable -> L31
        String r8 = r4.toString();     // Catch: SQLiteException -> L29 Throwable -> L31
        this.zzs.zzf();     // Catch: SQLiteException -> L29 Throwable -> L31
        r12 = zzh().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, r8, r7, null, null, "rowid", "1001");     // Catch: SQLiteException -> L29 Throwable -> L31
        if (r12.moveToFirst() == true) goto L17;
        r12.close();
        return r2;
    L17:
        int r5 = r2.size();     // Catch: SQLiteException -> L29 Throwable -> L31
        this.zzs.zzf();     // Catch: SQLiteException -> L29 Throwable -> L31
        if (r5 >= 1000) goto L19;
        String r9 = r12.getString(0);     // Catch: SQLiteException -> L29 Throwable -> L31
        long r10 = r12.getLong(1);     // Catch: SQLiteException -> L29 Throwable -> L31
        Object r11 = zzq(r12, 2);     // Catch: SQLiteException -> L29 Throwable -> L31
        r15 = r12.getString(3);     // Catch: SQLiteException -> L29 Throwable -> L31
        if (r11 != null) goto L23;
        this.zzs.zzaz().zzd().zzd("(2)Read invalid user property value, ignoring it", zzey.zzn(r18), r15, r20);     // Catch: SQLiteException -> L29 Throwable -> L31
    L25:
        if (r12.moveToNext() == true) goto L17;
    L27:
        r12.close();
        return r2;
    L23:
        r2.add(new zzln(r18, r15, r9, r10, r11));     // Catch: SQLiteException -> L29 Throwable -> L31
        goto L25
    L19:
        zzew r0 = this.zzs.zzaz().zzd();     // Catch: SQLiteException -> L29 Throwable -> L31
        this.zzs.zzf();     // Catch: SQLiteException -> L29 Throwable -> L31
        r0.zzb("Read more than the max allowed user properties, ignoring excess", 1000);     // Catch: SQLiteException -> L29 Throwable -> L31
    L29:
        e = e;
    L38:
        this.zzs.zzaz().zzd().zzd("(2)Error querying user properties", zzey.zzn(r18), r15, e);     // Catch: Throwable -> L31
        List r1 = Collections.emptyList();     // Catch: Throwable -> L31
        if (r12 == null) goto L41;
        r12.close();
    L41:
        return r1;
    L9:
        r15 = r19;
    L33:
        e = e;
    L37:
        r15 = r19;
    L31:
        th = move-exception;
        if (0 == 0) goto L44;
        r12.close();
    L44:
        throw th;
    L35:
        e = e;
        goto L37
    }

    @WorkerThread
    public final void zzw() {
        zzW();
        zzh().beginTransaction();
    }

    @WorkerThread
    public final void zzx() {
        zzW();
        zzh().endTransaction();
    }

    @VisibleForTesting
    @WorkerThread
    final void zzy(List r6) {
        zzg();
        zzW();
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotZero(r6.size());
        if (zzI() == true) goto L5;
        return;
    L5:
        String r7 = "(" + TextUtils.join(",", r6) + ")";
        if (zzZ("SELECT COUNT(1) FROM queue WHERE rowid IN " + r7 + " AND retry_count =  2147483647 LIMIT 1", null) <= 0) goto L13;
        this.zzs.zzaz().zzk().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
    L13:
        zzh().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + r7 + " AND (retry_count IS NULL OR retry_count < 2147483647)");     // Catch: SQLiteException -> L10
        return;
    L10:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Error incrementing retry count. error", e);
    }

    @WorkerThread
    final void zzz() {
        zzg();
        zzW();
        if (zzI() == false) goto L13;
        long r0 = this.zzf.zzs().zza.zza();
        long r2 = this.zzs.zzaw().elapsedRealtime();
        long r1 = Math.abs(r2 - r0);
        this.zzs.zzf();
        if (r1 <= ((Long) zzel.zzx.zza(null)).longValue()) goto L14;
        this.zzf.zzs().zza.zzb(r2);
        zzg();
        zzW();
        if (zzI() == false) goto L16;
        SQLiteDatabase r3 = zzh();
        this.zzs.zzf();
        int r4 = r3.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.zzs.zzaw().currentTimeMillis()), String.valueOf(zzaf.zzA())});
        if (r4 <= 0) goto L15;
        this.zzs.zzaz().zzj().zzb("Deleted stale rows. rowsDeleted", Integer.valueOf(r4));
        return;
    L15:
        return;
    L16:
        return;
    L14:
        return;
    }
}
