package com.yy.hiyo.app.web.request.base;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class NativeResponse {

    @NotNull
    private NativeStatus nativeStatus;

    @NotNull
    private Request request;

    @NotNull
    private Response response;
    private int status;
    private int timeConsume;

    public static final class a extends com.google.gson.reflect.a<NativeResponse> {
        a() {
        }
    }

    public NativeResponse() {
        this.nativeStatus = new NativeStatus();
        this.request = new Request();
        this.response = new Response();
    }

    @NotNull
    public final NativeStatus getNativeStatus() {
        return this.nativeStatus;
    }

    @NotNull
    public final Request getRequest() {
        return this.request;
    }

    @NotNull
    public final Response getResponse() {
        return this.response;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTimeConsume() {
        return this.timeConsume;
    }

    public final void setNativeStatus(@NotNull NativeStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nativeStatus = r2;
    }

    public final void setRequest(@NotNull Request r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.request = r2;
    }

    public final void setResponse(@NotNull Response r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.response = r2;
    }

    public final void setStatus(int r1) {
        this.status = r1;
    }

    public final void setTimeConsume(int r1) {
        this.timeConsume = r1;
    }

    @NotNull
    public final String toJsonStr() {
        String r0 = com.yy.base.utils.json.a.p(this, new a().getType());
        Intrinsics.checkNotNullExpressionValue(r0, "toJson(this, object : Ty…ativeResponse>() {}.type)");
        return r0;
    }
}
