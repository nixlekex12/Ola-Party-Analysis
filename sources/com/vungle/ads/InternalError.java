package com.vungle.ads;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InternalError extends VungleError {
    public InternalError(int r10, @Nullable String r11) {
        super(Integer.valueOf(r10), null, r11, null, null, null, 58, null);
    }

    public /* synthetic */ InternalError(int r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.vungle.ads.VungleError
    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(InternalError.class, r2) == true) goto L12;
        return false;
    L12:
        int r1 = getCode();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.vungle.ads.InternalError");
        if (r1 == ((InternalError) r5).getCode()) goto L17;
        return false;
    L17:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @Override // com.vungle.ads.VungleError
    public int hashCode() {
        return InternalError.class.hashCode();
    }
}
