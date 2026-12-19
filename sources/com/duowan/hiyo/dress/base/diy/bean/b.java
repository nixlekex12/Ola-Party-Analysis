package com.duowan.hiyo.dress.base.diy.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @SerializedName(RemoteMessageConst.Notification.COLOR)
    @NotNull
    private String a;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "c");
        this.a = r2;
    }
}
