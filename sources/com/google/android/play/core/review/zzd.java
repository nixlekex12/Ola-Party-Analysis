package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
public final class zzd implements ReviewManager {
    private final zzi zza;
    private final Handler zzb;

    zzd(zzi r3) {
        this.zzb = new Handler(Looper.getMainLooper());
        this.zza = r3;
    }

    @Override // com.google.android.play.core.review.ReviewManager
    @NonNull
    public final Task<Void> launchReviewFlow(@NonNull Activity r4, @NonNull ReviewInfo r5) {
        if (r5.zzb() == true) goto L5;
        Intent r0 = new Intent(r4, PlayCoreDialogWrapperActivity.class);
        r0.putExtra("confirmation_intent", r5.zza());
        r0.putExtra("window_flags", r4.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource r6 = new TaskCompletionSource();
        r0.putExtra("result_receiver", new zzc(this, this.zzb, r6));
        r4.startActivity(r0);
        return r6.getTask();
    L5:
        return Tasks.forResult(null);
    }

    @Override // com.google.android.play.core.review.ReviewManager
    @NonNull
    public final Task<ReviewInfo> requestReviewFlow() {
        return this.zza.zza();
    }
}
