package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class CommonResp {
    private final int code;

    @NotNull
    private final String msg;

    /* JADX WARN: Multi-variable type inference failed */
    public CommonResp() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public CommonResp(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.code = r2;
        this.msg = r3;
    }

    public /* synthetic */ CommonResp(int r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = "";
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ CommonResp copy$default(CommonResp r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.code;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.msg;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    @NotNull
    public final CommonResp copy(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        return new CommonResp(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonResp) == true) goto L8;
        return false;
    L8:
        CommonResp r6 = (CommonResp) r5;
        if (this.code == r6.code) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.msg, r6.msg) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        return (this.code * 31) + this.msg.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommonResp(code=" + this.code + ", msg=" + this.msg + ')';
    }
}
