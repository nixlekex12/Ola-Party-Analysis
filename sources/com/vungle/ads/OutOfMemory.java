package com.vungle.ads;

import com.facebook.ads.AdError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class OutOfMemory extends VungleError {
    /* JADX WARN: Multi-variable type inference failed */
    public OutOfMemory() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OutOfMemory(@Nullable String r11) {
        super(Integer.valueOf(AdError.MEDIATION_ERROR_CODE), Sdk$SDKError.Reason.OUT_OF_MEMORY, r11, null, null, null, 56, null);
    }

    public /* synthetic */ OutOfMemory(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }
}
