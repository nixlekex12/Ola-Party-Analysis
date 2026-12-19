package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.k;
import androidx.work.p;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class WorkManagerUtil extends zzbs {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    private static void zzb(Context r1) {
        p.e(r1.getApplicationContext(), new androidx.work.a.b().a());     // Catch: IllegalStateException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.internal.util.zzbt
    public final void zze(@NonNull IObjectWrapper r5) {
        Context r6 = (Context) ObjectWrapper.unwrap(r5);
        zzb(r6);
        p r7 = p.d(r6);     // Catch: IllegalStateException -> L6
        r7.a("offline_ping_sender_work");
        androidx.work.b r1 = new androidx.work.b.a().b(NetworkType.CONNECTED).a();
        r7.b(new k.a(OfflinePingSender.class).e(r1).a("offline_ping_sender_work").b());
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to instantiate WorkManager.", e);
    }

    @Override // com.google.android.gms.ads.internal.util.zzbt
    public final boolean zzf(@NonNull IObjectWrapper r3, @NonNull String r4, @NonNull String r5) {
        return zzg(r3, new com.google.android.gms.ads.internal.offline.buffering.zza(r4, r5, ""));
    }

    @Override // com.google.android.gms.ads.internal.util.zzbt
    public final boolean zzg(IObjectWrapper r5, com.google.android.gms.ads.internal.offline.buffering.zza r6) {
        Context r7 = (Context) ObjectWrapper.unwrap(r5);
        zzb(r7);
        androidx.work.b r0 = new androidx.work.b.a().b(NetworkType.CONNECTED).a();
        androidx.work.d r8 = new androidx.work.d.a().e("uri", r6.zza).e("gws_query_id", r6.zzb).e("image_url", r6.zzc).a();
        k r9 = new k.a(OfflineNotificationPoster.class).e(r0).f(r8).a("offline_notification_work").b();
        p.d(r7).b(r9);
        return true;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to instantiate WorkManager.", e);
        return false;
    }
}
