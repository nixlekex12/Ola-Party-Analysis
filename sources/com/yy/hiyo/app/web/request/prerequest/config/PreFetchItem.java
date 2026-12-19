package com.yy.hiyo.app.web.request.prerequest.config;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.g;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class PreFetchItem {

    @Nullable
    private String body;

    @Nullable
    private Map<String, String> headers;

    @NotNull
    private String key;

    @NotNull
    private String method;

    @NotNull
    private String path;

    @Nullable
    private Boolean retry;

    @NotNull
    private String url;

    public PreFetchItem() {
        this.path = "";
        this.key = "";
        this.url = "";
        this.method = "";
        this.retry = Boolean.FALSE;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final Boolean getRetry() {
        return this.retry;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setBody(@Nullable String r1) {
        this.body = r1;
    }

    public final void setHeaders(@Nullable Map<String, String> r1) {
        this.headers = r1;
    }

    public final void setKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.key = r2;
    }

    public final void setMethod(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.method = r2;
    }

    public final void setPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.path = r2;
    }

    public final void setRetry(@Nullable Boolean r1) {
        this.retry = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }

    @NotNull
    public String toString() {
        if (g.e() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("PreFetchItem {path='");
        r0.append(this.path);
        r0.append("', key=");
        r0.append(this.key);
        r0.append(", url=");
        r0.append(this.url);
        r0.append(", method=");
        r0.append(this.method);
        r0.append(", headers=");
        Map<String, String> r1 = this.headers;
        if (r1 == null) goto L9;
        String r2 = r1.toString();
    L10:
        r0.append(r2);
        r0.append(", body='");
        r0.append(this.body);
        r0.append("', retry='");
        r0.append(this.retry);
        r0.append("'}");
        return r0.toString();
    L9:
        r2 = null;
        goto L10
    L5:
        return super.toString();
    }
}
