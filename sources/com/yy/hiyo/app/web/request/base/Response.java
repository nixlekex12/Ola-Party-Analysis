package com.yy.hiyo.app.web.request.base;

import com.yy.base.utils.DontProguardClass;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class Response {

    @NotNull
    private String body;

    @NotNull
    private Map<String, String> headers;

    public Response() {
        this.body = "";
        this.headers = new HashMap();
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final void setBody(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.body = r2;
    }

    public final void setHeaders(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.headers = r2;
    }
}
