package com.google.android.play.core.splitinstall;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallException extends ApiException {
    public SplitInstallException(@SplitInstallErrorCode int r5) {
        super(new Status(r5, String.format("Split Install Error(%d): %s", new Object[]{Integer.valueOf(r5), com.google.android.play.core.splitinstall.model.zza.zzb(r5)})));
        if (r5 == 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("errorCode should not be 0.");
    }

    @SplitInstallErrorCode
    public int getErrorCode() {
        return super.getStatusCode();
    }
}
