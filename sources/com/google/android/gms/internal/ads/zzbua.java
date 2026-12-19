package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.live.party.R;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbua extends zzbuj {
    private final Map zza;
    private final Context zzb;
    private final String zzc;
    private final long zzd;
    private final long zze;
    private final String zzf;
    private final String zzg;

    public zzbua(zzchd r2, Map r3) {
        super(r2, "createCalendarEvent");
        this.zza = r3;
        this.zzb = r2.zzi();
        this.zzc = zze("description");
        this.zzf = zze("summary");
        this.zzd = zzd("start_ticks");
        this.zze = zzd("end_ticks");
        this.zzg = zze("location");
    }

    static /* bridge */ /* synthetic */ Context zza(zzbua r0) {
        return r0.zzb;
    }

    private final long zzd(String r3) {
        String r4 = (String) this.zza.get(r3);
        if (r4 != null) goto L8;
        return -1;
    L8:
        return Long.parseLong(r4);
    L10:
        return -1;
    }

    private final String zze(String r2) {
        if (TextUtils.isEmpty((CharSequence) this.zza.get(r2)) == false) goto L6;
        return "";
    L6:
        return (String) this.zza.get(r2);
    }

    final Intent zzb() {
        Intent r0 = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        r0.putExtra("title", this.zzc);
        r0.putExtra("eventLocation", this.zzg);
        r0.putExtra("description", this.zzf);
        long r1 = this.zzd;
        if (r1 <= (-1)) goto L5;
        r0.putExtra("beginTime", r1);
    L5:
        long r2 = this.zze;
        if (r2 <= (-1)) goto L8;
        r0.putExtra("endTime", r2);
    L8:
        r0.setFlags(268435456);
        return r0;
    }

    public final void zzc() {
        if (this.zzb != null) goto L6;
        zzh("Activity context is not available.");
        return;
    L6:
        com.google.android.gms.ads.internal.zzu.zzp();
        if (new zzbdx(this.zzb).zzb() == true) goto L10;
        zzh("This feature is not available on the device.");
        return;
    L10:
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r0 = com.google.android.gms.ads.internal.util.zzt.zzK(this.zzb);
        Resources r1 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r1 == null) goto L13;
        String r2 = r1.getString(R.string.s5);
    L14:
        r0.setTitle(r2);
        if (r1 == null) goto L17;
        String r3 = r1.getString(R.string.s6);
    L18:
        r0.setMessage(r3);
        if (r1 == null) goto L21;
        String r4 = r1.getString(R.string.s3);
    L22:
        r0.setPositiveButton(r4, new zzbty(this));
        if (r1 == null) goto L25;
        String r5 = r1.getString(R.string.s4);
    L26:
        r0.setNegativeButton(r5, new zzbtz(this));
        r0.create().show();
        return;
    L25:
        r5 = "Decline";
        goto L26
    L21:
        r4 = "Accept";
        goto L22
    L17:
        r3 = "Allow Ad to create a calendar event?";
        goto L18
    L13:
        r2 = "Create calendar event";
        goto L14
    }
}
