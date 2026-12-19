package com.inmobi.ads;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdMetaInfo {

    @NotNull
    public final String a;

    @Nullable
    public final JSONObject b;

    public AdMetaInfo(@NotNull String r2, @Nullable JSONObject r3) {
        Intrinsics.checkNotNullParameter(r2, "creativeID");
        this.a = r2;
        this.b = r3;
    }

    public final double getBid() {
        JSONObject r0 = this.b;
        if (r0 != null) goto L6;
        return 0.0d;
    L6:
        return r0.optDouble("buyerPrice");
    }

    @NotNull
    public final JSONObject getBidInfo() {
        JSONObject r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new JSONObject();
    }

    @Nullable
    public final String getBidKeyword() {
        JSONObject r0 = this.b;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.optString("bidKeyword");
    }

    @NotNull
    public final String getCreativeID() {
        return this.a;
    }
}
