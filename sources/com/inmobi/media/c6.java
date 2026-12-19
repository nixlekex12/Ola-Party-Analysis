package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c6 {

    @NotNull
    public final JSONObject a;

    @NotNull
    public final JSONArray b;

    @NotNull
    public final g7 c;

    public c6(@NotNull JSONObject r2, @NotNull JSONArray r3, @NotNull g7 r4) {
        Intrinsics.checkNotNullParameter(r2, "vitals");
        Intrinsics.checkNotNullParameter(r3, "logs");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c6) == true) goto L8;
        return false;
    L8:
        c6 r6 = (c6) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncompleteLogData(vitals=" + this.a + ", logs=" + this.b + ", data=" + this.c + ')';
    }
}
