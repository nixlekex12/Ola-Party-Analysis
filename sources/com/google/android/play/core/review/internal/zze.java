package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zze extends zzb implements zzf {
    public static zzf zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        if ((r0 instanceof zzf) == false) goto L10;
        return (zzf) r0;
    L10:
        return new zzd(r2);
    }
}
