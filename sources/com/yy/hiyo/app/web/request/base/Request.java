package com.yy.hiyo.app.web.request.base;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class Request {

    @NotNull
    private String body;

    @NotNull
    private HashMap<String, String> headers;

    @NotNull
    private String method;

    @Nullable
    private Boolean retry;

    @NotNull
    private String url;

    public Request() {
        this.url = "";
        this.method = "";
        this.headers = new HashMap();
        this.body = "";
        this.retry = Boolean.FALSE;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final HashMap<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @Nullable
    public final Boolean getRetry() {
        return this.retry;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final boolean isGetRequest() {
        if (this.method.equals("GET") == false) goto L5;
    L8:
        return true;
    L5:
        if (this.method.equals("get") == true) goto L8;
        return false;
    }

    public final boolean isRequestValid() {
        if (p1.E(this.url) == false) goto L5;
        return false;
    L5:
        if (p1.E(this.method) == true) goto L11;
        return true;
    L11:
        return false;
    }

    public final void setBody(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.body = r2;
    }

    public final void setHeaders(@NotNull HashMap<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.headers = r2;
    }

    public final void setMethod(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.method = r2;
    }

    public final void setRetry(@Nullable Boolean r1) {
        this.retry = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }
}
