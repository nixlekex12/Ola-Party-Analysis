package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
final class UploadDataReq {

    @SerializedName(RemoteMessageConst.DATA)
    @NotNull
    private final String data;

    @SerializedName("encode")
    @NotNull
    private final String encode;

    @SerializedName("name")
    @NotNull
    private final String name;

    public UploadDataReq() {
        this(null, null, null, 7, null);
    }

    public UploadDataReq(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "encode");
        Intrinsics.checkNotNullParameter(r4, "name");
        this.data = r2;
        this.encode = r3;
        this.name = r4;
    }

    public /* synthetic */ UploadDataReq(String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getEncode() {
        return this.encode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
