package com.yy.hiyo.gamelist.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private String a;

    @Nullable
    private String b;

    public b() {
    }

    @NotNull
    public final String a() {
        JSONObject r0 = new JSONObject();
        if (CommonExtensionsKt.k(this.b) == false) goto L6;
        r0.put("gid", this.b);
    L6:
        if (CommonExtensionsKt.k(this.a) == false) goto L8;
        r0.put(RemoteMessageConst.Notification.URL, this.a);
    L8:
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jo.toString()");
        return r1;
    }

    public final void b(@Nullable String r1) {
        this.b = r1;
    }

    public final void c(@Nullable String r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "GameListDeepLinkData gid: " + this.b + ", url: " + this.a;
    }
}
