package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    private final long zza;

    @KeepForSdk
    public NativeOnCompleteListener(long r1) {
        this.zza = r1;
    }

    @KeepForSdk
    public static void createAndAddCallback(@NonNull Task<Object> r1, long r2) {
        r1.addOnCompleteListener(new NativeOnCompleteListener(r2));
    }

    @KeepForSdk
    public native void nativeOnComplete(long r1, @Nullable Object r3, boolean r4, boolean r5, @Nullable String r6);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    @KeepForSdk
    public void onComplete(@NonNull Task<Object> r10) {
        if (r10.isSuccessful() == false) goto L6;
        Object r5 = r10.getResult();
        String r8 = null;
    L11:
        nativeOnComplete(this.zza, r5, r10.isSuccessful(), r10.isCanceled(), r8);
        return;
    L6:
        if (r10.isCanceled() == true) goto L10;
        Exception r0 = r10.getException();
        if (r0 == null) goto L10;
        r8 = r0.getMessage();
        r5 = null;
    L10:
        r5 = null;
        r8 = null;
        goto L11
    }
}
