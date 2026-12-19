package com.yy.hiyo.game.utils;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class JsonParam<T> {

    @NotNull
    public static final a Companion = null;
    private final int code;

    @Nullable
    private final T data;

    @NotNull
    private final String msg;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final JsonParam<Object> a(int r2, @NotNull String r3, @NotNull Object r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            return new JsonParam(r2, r3, r4);
        }

        @NotNull
        public final JsonParam<?> b(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            return new JsonParam(r3, r4, null);
        }

        @NotNull
        public final JsonParam<Object> c(@NotNull Object r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            return new JsonParam(0, "success", r4);
        }
    }

    static {
        Companion = new a(null);
    }

    public JsonParam() {
        this(0, null, null, 7, null);
    }

    public JsonParam(int r2, @NotNull String r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.code = r2;
        this.msg = r3;
        this.data = r4;
    }

    public /* synthetic */ JsonParam(int r1, String r2, Object r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = "";
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = null;
    L11:
        this(r1, r2, r3);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }
}
