package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.internal.zzt;
import com.google.android.play.core.review.internal.zzw;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
public final class zzi {
    private static final com.google.android.play.core.review.internal.zzi zzb = null;

    @Nullable
    @VisibleForTesting
    zzt zza;
    private final String zzc;

    static {
        zzb = new com.google.android.play.core.review.internal.zzi("ReviewService");
    }

    public zzi(Context r11) {
        this.zzc = r11.getPackageName();
        if (zzw.zza(r11) == false) goto L6;
        Intent r6 = new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending");
        this.zza = new zzt(r11, zzb, "com.google.android.finsky.inappreviewservice.InAppReviewService", r6, zze.zza, null, null);
        return;
    }

    static /* bridge */ /* synthetic */ com.google.android.play.core.review.internal.zzi zzb() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ String zzc(zzi r0) {
        return r0.zzc;
    }

    public final Task zza() {
        com.google.android.play.core.review.internal.zzi r0 = zzb;
        r0.zzd("requestInAppReview (%s)", new Object[]{this.zzc});
        if (this.zza != null) goto L6;
        r0.zzb("Play Store app is either not installed or not the official version", new Object[0]);
        return Tasks.forException(new ReviewException(-1));
    L6:
        TaskCompletionSource r1 = new TaskCompletionSource();
        this.zza.zzp(new zzf(this, r1, r1), r1);
        return r1.getTask();
    }
}
