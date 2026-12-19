package com.google.android.play.core.review.testing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;

/* JADX INFO: loaded from: classes3.dex */
public class FakeReviewManager implements ReviewManager {
    private final Context zza;
    private ReviewInfo zzb;

    public FakeReviewManager(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.review.ReviewManager
    @NonNull
    public Task<Void> launchReviewFlow(@NonNull Activity r1, @NonNull ReviewInfo r2) {
        if (r2 == this.zzb) goto L7;
        return Tasks.forException(new ReviewException(-2));
    L7:
        return Tasks.forResult(null);
    }

    @Override // com.google.android.play.core.review.ReviewManager
    @NonNull
    public Task<ReviewInfo> requestReviewFlow() {
        Context r0 = this.zza;
        Intent r1 = new Intent();
        if (Build.VERSION.SDK_INT < 23) goto L5;
        int r2 = 67108864;
    L6:
        ReviewInfo r3 = ReviewInfo.zzc(PendingIntent.getBroadcast(r0, 0, r1, r2), false);
        this.zzb = r3;
        return Tasks.forResult(r3);
    L5:
        r2 = 0;
        goto L6
    }
}
