package com.yy.hiyo.record.data;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.sticker.StickerData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends h {

    @NotNull
    private final StickerData b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    public f(@NotNull StickerData r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "stickerData");
        Intrinsics.checkNotNullParameter(r3, "filterPath");
        this.b = r2;
        this.c = r3;
        this.d = "";
    }

    public /* synthetic */ f(StickerData r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        this(r1, r2);
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        if (TextUtils.isEmpty(this.d) == false) goto L30;
        if (TextUtils.isEmpty(this.b.getExpendJson()) == false) goto L31;
        String r0 = this.b.getName();
        Intrinsics.checkNotNullExpressionValue(r0, "stickerData.name");
        this.d = r0;
    L27:
        if (TextUtils.isEmpty(this.d) == false) goto L30;
        String r1 = this.b.getName();
        Intrinsics.checkNotNullExpressionValue(r1, "stickerData.name");
        this.d = r1;
        goto L30
    L31:
        JSONObject r2 = com.yy.base.utils.json.a.f(this.b.getExpendJson()).optJSONObject("name");     // Catch: Exception -> L24
        String r3 = null;
        if (r2 == null) goto L11;
        String r4 = r2.optString(SystemUtils.f());     // Catch: Exception -> L24
    L12:
        String r5 = "";
        if (r4 != null) goto L15;
        r4 = "";
    L15:
        this.d = r4;     // Catch: Exception -> L24
        if (TextUtils.isEmpty(r4) == false) goto L27;
        if (r2 == null) goto L19;
        r3 = r2.optString("default");     // Catch: Exception -> L24
    L19:
        if (r3 == null) goto L22;
        r5 = r3;
    L22:
        this.d = r5;     // Catch: Exception -> L24
        goto L27
    L11:
        r4 = null;
    L24:
        e = move-exception;
        m.e("StickerAdapter", e);
    L30:
        return this.d;
    }

    @NotNull
    public final StickerData e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.b, r6.b) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.c, r6.c) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocalFilter(stickerData=" + this.b + ", filterPath=" + this.c + ')';
    }
}
