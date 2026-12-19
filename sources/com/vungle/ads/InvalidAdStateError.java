package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InvalidAdStateError extends VungleError {
    public InvalidAdStateError() {
        this(0, null, null, null, null, null, 63, null);
    }

    public InvalidAdStateError(int r10, @Nullable Sdk$SDKError.Reason r11, @NotNull String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15) {
        Intrinsics.checkNotNullParameter(r12, "errorMessage");
        super(Integer.valueOf(r10), r11, r12, r13, r14, r15, null);
    }

    public /* synthetic */ InvalidAdStateError(int r5, Sdk$SDKError.Reason r6, String r7, String r8, String r9, String r10, int r11, DefaultConstructorMarker r12) {
        if ((r11 & 1) == 0) goto L5;
        r5 = 10042;
    L5:
        String r0 = null;
        if ((r11 & 2) == 0) goto L8;
        Sdk$SDKError.Reason r13 = null;
    L10:
        if ((r11 & 4) == 0) goto L12;
        r7 = "Ad state is invalid";
    L12:
        String r1 = r7;
        if ((r11 & 8) == 0) goto L15;
        String r2 = null;
    L17:
        if ((r11 & 16) == 0) goto L19;
        String r3 = null;
    L21:
        if ((r11 & 32) != 0) goto L24;
        r0 = r10;
    L24:
        this(r5, r13, r1, r2, r3, r0);
        return;
    L19:
        r3 = r9;
        goto L21
    L15:
        r2 = r8;
        goto L17
    L8:
        r13 = r6;
        goto L10
    }
}
