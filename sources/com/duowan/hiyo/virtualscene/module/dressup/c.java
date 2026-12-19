package com.duowan.hiyo.virtualscene.module.dressup;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    @SerializedName("code")
    private final int a;

    @SerializedName(RemoteMessageConst.MessageBody.MSG)
    @NotNull
    private final String b;

    @SerializedName(RemoteMessageConst.DATA)
    @NotNull
    private final a c;

    public c() {
        this.a = -1;
        this.b = "";
        this.c = new a();
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final a b() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "DressScreenshotResponse(code=" + this.a + ", msg='" + this.b + "', data=" + this.c + ')';
    }
}
