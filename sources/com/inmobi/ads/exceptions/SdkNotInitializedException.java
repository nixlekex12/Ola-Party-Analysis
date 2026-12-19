package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class SdkNotInitializedException extends IllegalStateException {
    public SdkNotInitializedException(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "adType");
        super("Please initialize the SDK before creating " + r3 + " ad");
    }
}
