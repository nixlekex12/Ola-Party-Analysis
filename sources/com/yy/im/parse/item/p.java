package com.yy.im.parse.item;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends com.yy.im.parse.a {

    @NotNull
    private com.yy.im.parse.b a;

    public p(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r6) {
        if (r6 != null) goto L18;
        return null;
    L18:
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("", e);
    L16:
        return null;
    L6:
        if (com.yy.base.g.t == true) goto L17;
        String r2 = r6.h();     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r2) == true) goto L17;
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L14
        String r4 = r3.optString("push_source");     // Catch: Exception -> L14
        if (r3.has("display_front") == false) goto L12;
        boolean r0 = r3.optBoolean("display_front");     // Catch: Exception -> L14
        this.a.a(r6, r4, r0);     // Catch: Exception -> L14
        goto L17
    L12:
        this.a.a(r6, r4, false);     // Catch: Exception -> L14
    L17:
        goto L16
    }
}
