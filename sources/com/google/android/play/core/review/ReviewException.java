package com.google.android.play.core.review;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewException extends ApiException {
    public ReviewException(int r6) {
        super(new Status(r6, String.format(Locale.getDefault(), "Review Error(%d): %s", new Object[]{Integer.valueOf(r6), com.google.android.play.core.review.model.zza.zza(r6)})));
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
