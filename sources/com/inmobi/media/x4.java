package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class x4 {

    @NotNull
    public static final x4 a = null;

    @Nullable
    public static InMobiUserDataModel b;

    static {
        a = new x4();
        Intrinsics.checkNotNullExpressionValue(x4.class.getSimpleName(), "HashedPII::class.java.simpleName");
    }

    public x4() {
    }

    public final InMobiUserDataTypes a(InMobiUserDataTypes r2) {
        if (r2 != null) goto L5;
    L10:
        return null;
    L5:
        if (r2.getMd5() == null) goto L7;
        return r2;
    L7:
        if (r2.getSha1() == null) goto L9;
        return r2;
    L9:
        if (r2.getSha256() == null) goto L10;
        return r2;
    }

    @NotNull
    public String toString() {
        return String.valueOf(b);
    }
}
