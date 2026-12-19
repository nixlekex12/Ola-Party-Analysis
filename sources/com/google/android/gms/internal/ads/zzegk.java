package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzegk extends zzbuy {

    @VisibleForTesting
    final Map zza;
    private final Context zzb;
    private final zzdvc zzc;
    private final com.google.android.gms.ads.internal.util.client.zzr zzd;
    private final zzefz zze;
    private String zzf;
    private String zzg;

    @VisibleForTesting
    public zzegk(Context r2, zzefz r3, com.google.android.gms.ads.internal.util.client.zzr r4, zzdvc r5) {
        this.zza = new HashMap();
        this.zzb = r2;
        this.zzc = r5;
        this.zzd = r4;
        this.zze = r3;
    }

    public static void zzc(Context r6, zzdvc r7, zzefz r8, String r9, String r10, Map r11) {
        if (true == com.google.android.gms.ads.internal.zzu.zzo().zzA(r6)) goto L5;
        String r12 = "offline";
    L6:
        if (r7 == null) goto L12;
        zzdvb r13 = r7.zza();
        r13.zzb("gqi", r9);
        r13.zzb("action", r10);
        r13.zzb("device_connectivity", r12);
        r13.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()));
        Iterator r14 = r11.entrySet().iterator();
    L9:
        if (r14.hasNext() == false) goto L11;
        Map.Entry r15 = (Map.Entry) r14.next();
        r13.zzb((String) r15.getKey(), (String) r15.getValue());
        goto L9
    L11:
        String r16 = r13.zze();
    L13:
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        r8.zzd(new zzegb(r1, r9, r16, 2));
        return;
    L12:
        r16 = "";
        goto L13
    L5:
        r12 = "online";
        goto L6
    }

    @VisibleForTesting
    public static final PendingIntent zzq(Context r2, String r3, String r4, String r5) {
        Intent r0 = new Intent();
        r0.setAction(r3);
        r0.putExtra("offline_notification_action", r3);
        r0.putExtra("gws_query_id", r4);
        r0.putExtra("uri", r5);
        if (Build.VERSION.SDK_INT >= 29) goto L5;
    L8:
        r0.setClassName(r2, "com.google.android.gms.ads.AdService");
        return zzfvl.zzb(r2, 0, r0, zzfvl.zza | 1073741824, 0);
    L5:
        if (r3.equals("offline_notification_clicked") == false) goto L8;
        r0.setClassName(r2, "com.google.android.gms.ads.NotificationHandlerActivity");
        return zzfvl.zza(r2, 0, r0, 201326592);
    }

    private final String zzr() {
        zzefr r0 = (zzefr) this.zza.get(this.zzf);
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.zzb();
    }

    private static String zzs(int r1, String r2) {
        Resources r0 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0.getString(r1);
    }

    private final void zzt(String r7, String r8, Map r9) {
        zzc(this.zzb, this.zzc, this.zze, r7, r8, r9);
    }

    private final void zzu() {
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: RemoteException -> L12
        com.google.android.gms.ads.internal.util.zzbt r0 = com.google.android.gms.ads.internal.util.zzt.zzz(this.zzb);     // Catch: RemoteException -> L12
        IObjectWrapper r1 = ObjectWrapper.wrap(this.zzb);     // Catch: RemoteException -> L12
        String r3 = this.zzg;     // Catch: RemoteException -> L12
        String r4 = this.zzf;     // Catch: RemoteException -> L12
        zzefr r5 = (zzefr) this.zza.get(r4);     // Catch: RemoteException -> L12
        if (r5 != null) goto L5;
        String r6 = "";
    L6:
        boolean r2 = r0.zzg(r1, new com.google.android.gms.ads.internal.offline.buffering.zza(r3, r4, r6));     // Catch: RemoteException -> L12
        if (r2 == false) goto L20;
    L15:
        if (r2 == true) goto L22;
        this.zze.zzc(this.zzf);
        zzt(this.zzf, "offline_notification_worker_not_scheduled", zzgbf.zzd());
        return;
    L22:
        return;
    L20:
        r2 = r0.zzf(ObjectWrapper.wrap(this.zzb), this.zzg, this.zzf);     // Catch: RemoteException -> L10
    L10:
        e = e;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to schedule offline notification poster.", e);
        goto L15
    L5:
        r6 = r5.zzc();     // Catch: RemoteException -> L12
    L12:
        e = e;
        r2 = false;
        goto L14
    }

    private final void zzv(final Activity r5, @Nullable final com.google.android.gms.ads.internal.overlay.zzm r6) {
        com.google.android.gms.ads.internal.zzu.zzp();
        if (androidx.core.app.u0.d(r5).a() == false) goto L5;
        zzu();
        zzw(r5, r6);
        return;
    L5:
        if (Build.VERSION.SDK_INT >= 33) goto L8;
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r0 = com.google.android.gms.ads.internal.util.zzt.zzK(r5);
        r0.setTitle(zzs(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(zzs(R.string.notifications_permission_confirm, "Allow"), new zzegd(this, r5, r6)).setNegativeButton(zzs(R.string.notifications_permission_decline, "Don't allow"), new zzege(this, r6)).setOnCancelListener(new zzegf(this, r6));
        r0.create().show();
        zzt(this.zzf, "rtsdi", zzgbf.zzd());
        return;
    L8:
        androidx.core.app.c.a(r5, new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
        zzt(this.zzf, "asnpdi", zzgbf.zzd());
    }

    private final void zzw(Activity r6, @Nullable final com.google.android.gms.ads.internal.overlay.zzm r7) {
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r0 = com.google.android.gms.ads.internal.util.zzt.zzK(r6).setOnCancelListener(new zzegc(r7));
        Resources r1 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        Drawable r2 = null;
        if (r1 != null) goto L5;
        XmlResourceParser r3 = null;
    L6:
        if (r3 != null) goto L8;
        r0.setMessage(zzs(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
        AlertDialog r8 = r0.create();
    L18:
        r8.show();
        com.yy.base.taskexecutor.hook.h r4 = new com.yy.base.taskexecutor.hook.h("\u200bcom.google.android.gms.internal.ads.zzegk", "com.google.android.gms.internal.ads.zzegk#zzw");
        r4.schedule(new zzegj(this, r8, r4, r7), 3000);
        return;
    L8:
        View r9 = r6.getLayoutInflater().inflate(r3, null);
        r0.setView(r9);
        String r5 = zzr();
        if (r5.isEmpty() == true) goto L11;
        TextView r10 = (TextView) r9.findViewById(R.id.offline_dialog_advertiser_name);
        r10.setVisibility(0);
        r10.setText(r5);
    L11:
        zzefr r11 = (zzefr) this.zza.get(this.zzf);
        if (r11 == null) goto L15;
        r2 = r11.zza();
    L15:
        if (r2 == null) goto L17;
        ((ImageView) r9.findViewById(R.id.offline_dialog_image)).setImageDrawable(r2);
    L17:
        r8 = r0.create();
        r8.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        goto L18
    L5:
        r3 = r1.getLayout(R.layout.offline_ads_dialog);
        goto L6
    }

    final /* synthetic */ void zzd(Activity r2, com.google.android.gms.ads.internal.overlay.zzm r3, DialogInterface r4, int r5) {
        HashMap r6 = new HashMap();
        r6.put("dialog_action", "confirm");
        zzt(this.zzf, "rtsdc", r6);
        r2.startActivity(com.google.android.gms.ads.internal.zzu.zzq().zzf(r2));
        zzu();
        if (r3 == null) goto L6;
        r3.zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zze(Intent r11) {
        String r2 = r11.getStringExtra("offline_notification_action");
        if (r2.equals("offline_notification_clicked") == false) goto L5;
    L8:
        String r4 = r11.getStringExtra("gws_query_id");
        String r12 = r11.getStringExtra("uri");
        Context r6 = this.zzb;
        boolean r7 = com.google.android.gms.ads.internal.zzu.zzo().zzA(r6);
        HashMap r8 = new HashMap();
        char r9 = 2;
        if (r2.equals("offline_notification_clicked") == false) goto L21;
        r8.put("offline_notification_action", "offline_notification_clicked");
        if (true != r7) goto L14;
        r9 = 1;
    L14:
        r8.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
        r8.put("olaih", String.valueOf(r12.startsWith("http")));
        Intent r3 = this.zzb.getPackageManager().getLaunchIntentForPackage(r12);     // Catch: ActivityNotFoundException -> L20
        if (r3 != null) goto L18;
        r3 = new Intent("android.intent.action.VIEW");     // Catch: ActivityNotFoundException -> L20
        r3.setData(Uri.parse(r12));     // Catch: ActivityNotFoundException -> L20
    L18:
        r3.addFlags(268435456);     // Catch: ActivityNotFoundException -> L20
        this.zzb.startActivity(r3);     // Catch: ActivityNotFoundException -> L20
        r8.put("olaa", "olas");     // Catch: ActivityNotFoundException -> L20
    L22:
        zzt(r4, "offline_notification_action", r8);
        SQLiteDatabase r13 = this.zze.getWritableDatabase();     // Catch: SQLiteException -> L29
        if (r9 != 1) goto L27;
        this.zze.zzg(r13, this.zzd, r4);
        return;
    L27:
        zzefz.zzi(r13, r4);
        return;
    L29:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get writable offline buffering database: ".concat(e.toString()));
        return;
    L20:
        r8.put("olaa", "olaf");
        goto L22
    L21:
        r8.put("offline_notification_action", "offline_notification_dismissed");
        goto L22
    L5:
        if (r2.equals("offline_notification_dismissed") == true) goto L8;
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzf(String[] r4, int[] r5, IObjectWrapper r6) {
        int r0 = 0;
    L4:
        if (r0 >= r4.length) goto L18;
        if (r4[r0].equals("android.permission.POST_NOTIFICATIONS") == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        zzegm r7 = (zzegm) ObjectWrapper.unwrap(r6);
        Activity r8 = r7.zza();
        com.google.android.gms.ads.internal.overlay.zzm r9 = r7.zzb();
        HashMap r1 = new HashMap();
        if (r5[r0] != 0) goto L11;
        r1.put("dialog_action", "confirm");
        zzu();
        zzw(r8, r9);
    L14:
        zzt(this.zzf, "asnpdc", r1);
        return;
    L11:
        r1.put("dialog_action", "dismiss");
        if (r9 == null) goto L14;
        r9.zzb();
        goto L14
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzg(IObjectWrapper r6) {
        zzegm r7 = (zzegm) ObjectWrapper.unwrap(r6);
        final Activity r0 = r7.zza();
        final com.google.android.gms.ads.internal.overlay.zzm r1 = r7.zzb();
        this.zzf = r7.zzc();
        this.zzg = r7.zzd();
        zzbeg r8 = zzbep.zziA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == true) goto L6;
        zzt(this.zzf, "dialog_impression", zzgbf.zzd());
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r9 = com.google.android.gms.ads.internal.util.zzt.zzK(r0);
        r9.setTitle(zzs(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(zzs(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(zzs(R.string.offline_opt_in_confirm, "OK"), new zzegg(this, r0, r1)).setNegativeButton(zzs(R.string.offline_opt_in_decline, "No thanks"), new zzegh(this, r1)).setOnCancelListener(new zzegi(this, r1));
        r9.create().show();
        return;
    L6:
        zzv(r0, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzh() {
        final com.google.android.gms.ads.internal.util.client.zzr r1 = this.zzd;
        zzfkw r0 = new zzefs(r1);
        this.zze.zze(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzi(IObjectWrapper r3, String r4, String r5) {
        zzj(r3, new com.google.android.gms.ads.internal.offline.buffering.zza(r4, r5, ""));
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzj(IObjectWrapper r10, com.google.android.gms.ads.internal.offline.buffering.zza r11) {
        Context r12 = (Context) ObjectWrapper.unwrap(r10);
        String r0 = r11.zza;
        String r1 = r11.zzb;
        String r13 = r11.zzc;
        String r2 = zzr();
        com.google.android.gms.ads.internal.zzu.zzq().zzh(r12, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent r3 = zzq(r12, "offline_notification_clicked", r1, r0);
        PendingIntent r4 = zzq(r12, "offline_notification_dismissed", r1, r0);
        NotificationCompat.d r5 = new NotificationCompat.d(r12, "offline_notification_channel");
        if (r2.isEmpty() == true) goto L5;
        String r6 = String.format(zzs(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), new Object[]{r2});
    L6:
        r5.r(r6);
        r5.l(true).w(r4).p(r3).I(r12.getApplicationInfo().icon).F(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziB)).intValue());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziD)).booleanValue() == true) goto L9;
    L13:
        Bitmap r14 = null;
    L14:
        if (r14 != null) goto L26;
    L16:
        NotificationManager r15 = (NotificationManager) r12.getSystemService(RemoteMessageConst.NOTIFICATION);
        HashMap r16 = new HashMap();
        r15.notify(r1, 54321, r5.b());     // Catch: IllegalArgumentException -> L19
        String r17 = "offline_notification_impression";
    L21:
        zzt(r1, r17, r16);
        return;
    L19:
        e = move-exception;
        r16.put("notification_not_shown_reason", e.getMessage());
        r17 = "offline_notification_failed";
        goto L21
    L26:
        r5.A(r14).K(new NotificationCompat.a().r(r14).q(null));     // Catch: Resources.NotFoundException -> L23
        goto L16
    L9:
        if (r13.isEmpty() == true) goto L13;
        r14 = BitmapFactory.decodeStream(new URL(r13).openConnection().getInputStream());     // Catch: IOException -> L12
    L5:
        r6 = zzs(R.string.offline_notification_title, "You are back online! Let's pick up where we left off");
        goto L6
    }

    final /* synthetic */ void zzk(com.google.android.gms.ads.internal.overlay.zzm r2, DialogInterface r3, int r4) {
        this.zze.zzc(this.zzf);
        HashMap r5 = new HashMap();
        r5.put("dialog_action", "dismiss");
        zzt(this.zzf, "rtsdc", r5);
        if (r2 == null) goto L6;
        r2.zzb();
        return;
    }

    final /* synthetic */ void zzl(com.google.android.gms.ads.internal.overlay.zzm r3, DialogInterface r4) {
        this.zze.zzc(this.zzf);
        HashMap r5 = new HashMap();
        r5.put("dialog_action", "dismiss");
        zzt(this.zzf, "rtsdc", r5);
        if (r3 == null) goto L6;
        r3.zzb();
        return;
    }

    final /* synthetic */ void zzm(Activity r2, com.google.android.gms.ads.internal.overlay.zzm r3, DialogInterface r4, int r5) {
        HashMap r6 = new HashMap();
        r6.put("dialog_action", "confirm");
        zzt(this.zzf, "dialog_click", r6);
        zzv(r2, r3);
    }

    final /* synthetic */ void zzn(com.google.android.gms.ads.internal.overlay.zzm r2, DialogInterface r3, int r4) {
        this.zze.zzc(this.zzf);
        HashMap r5 = new HashMap();
        r5.put("dialog_action", "dismiss");
        zzt(this.zzf, "dialog_click", r5);
        if (r2 == null) goto L6;
        r2.zzb();
        return;
    }

    final /* synthetic */ void zzo(com.google.android.gms.ads.internal.overlay.zzm r3, DialogInterface r4) {
        this.zze.zzc(this.zzf);
        HashMap r5 = new HashMap();
        r5.put("dialog_action", "dismiss");
        zzt(this.zzf, "dialog_click", r5);
        if (r3 == null) goto L6;
        r3.zzb();
        return;
    }

    public final void zzp(String r4, zzdlt r5) {
        String r1 = "";
        if (TextUtils.isEmpty(r5.zzx()) == true) goto L6;
        String r0 = r5.zzx();
    L9:
        zzbhv r2 = r5.zzm();
        if (r2 != null) goto L27;
    L15:
        zzbhv r6 = r5.zzn();
        Drawable r3 = null;
        if (r6 != null) goto L25;
    L22:
        zzefn r7 = new zzefn(r0, r1, r3);
        this.zza.put(r4, r7);
        return;
    L25:
        IObjectWrapper r8 = r6.zzf();     // Catch: RemoteException -> L24
        if (r8 == null) goto L22;
        r3 = (Drawable) ObjectWrapper.unwrap(r8);     // Catch: RemoteException -> L24
        goto L22
    L27:
        r1 = r2.zze().toString();     // Catch: RemoteException -> L14
        goto L15
    L6:
        if (r5.zzB() == null) goto L8;
        r0 = r5.zzB();
        goto L9
    L8:
        r0 = "";
        goto L9
    }
}
