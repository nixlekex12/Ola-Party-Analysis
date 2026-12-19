package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzced {
    public final boolean zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final String zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final boolean zzj;
    public final boolean zzk;
    public final boolean zzl;
    public final boolean zzm;
    public final long zzn;
    public final long zzo;

    public zzced(String r4) {
        JSONObject r0 = null;
        if (r4 != null) goto L17;
    L7:
        this.zza = zza(r0, "aggressive_media_codec_release", zzbep.zzI);
        this.zzb = zzb(r0, "byte_buffer_precache_limit", zzbep.zzl);
        this.zzc = zzb(r0, "exo_cache_buffer_size", zzbep.zzw);
        this.zzd = zzb(r0, "exo_connect_timeout_millis", zzbep.zzh);
        zzbeg r1 = zzbep.zzg;
        if (r0 != null) goto L15;
    L11:
        String r5 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
    L12:
        this.zze = r5;
        this.zzf = zzb(r0, "exo_read_timeout_millis", zzbep.zzi);
        this.zzg = zzb(r0, "load_check_interval_bytes", zzbep.zzj);
        this.zzh = zzb(r0, "player_precache_limit", zzbep.zzk);
        this.zzi = zzb(r0, "socket_receive_buffer_size", zzbep.zzm);
        this.zzj = zza(r0, "use_cache_data_source", zzbep.zzen);
        zzb(r0, "min_retry_count", zzbep.zzn);
        this.zzk = zza(r0, "treat_load_exception_as_non_fatal", zzbep.zzq);
        this.zzl = zza(r0, "enable_multiple_video_playback", zzbep.zzbS);
        this.zzm = zza(r0, "use_range_http_data_source", zzbep.zzbU);
        this.zzn = zzc(r0, "range_http_data_source_high_water_mark", zzbep.zzbV);
        this.zzo = zzc(r0, "range_http_data_source_low_water_mark", zzbep.zzbW);
        return;
    L15:
        r5 = r0.getString("exo_player_version");     // Catch: JSONException -> L14
    L17:
        r0 = new JSONObject(r4);     // Catch: JSONException -> L6
        goto L7
    }

    private static final boolean zza(JSONObject r1, String r2, zzbeg r3) {
        boolean r4 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue();
        if (r1 == null) goto L9;
        return r1.getBoolean(r2);
    L10:
        return r4;
    L9:
        return r4;
    }

    private static final int zzb(JSONObject r0, String r1, zzbeg r2) {
        if (r0 == null) goto L6;
        return r0.getInt(r1);
    L6:
        return ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue();
    }

    private static final long zzc(JSONObject r0, String r1, zzbeg r2) {
        if (r0 == null) goto L6;
        return r0.getLong(r1);
    L6:
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).longValue();
    }
}
