package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MraidJsError extends VungleError {
    /* JADX WARN: Multi-variable type inference failed */
    public MraidJsError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MraidJsError(@Nullable String r11) {
        super(130, Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, r11, null, null, null, 56, null);
    }

    public /* synthetic */ MraidJsError(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }
}
