package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class BidderTokenProvider {
    public BidderTokenProvider() {
    }

    @WorkerThread
    public static String getBidderToken(Context r1) {
        Preconditions.checkNotNull(r1, "Context can not be null.");
        return DynamicLoaderFactory.makeLoader(r1).createBidderTokenProviderApi().getBidderToken(r1);
    }
}
