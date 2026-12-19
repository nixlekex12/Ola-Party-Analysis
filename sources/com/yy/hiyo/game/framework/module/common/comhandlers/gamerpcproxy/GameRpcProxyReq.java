package com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy;

import com.yy.base.utils.DontProguardClass;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameRpcProxyReq {

    @Nullable
    private String data;

    @NotNull
    private Map<String, String> header;

    @NotNull
    private String methodName;

    @NotNull
    private String sName;

    public GameRpcProxyReq() {
        this.sName = "";
        this.methodName = "";
        this.header = new LinkedHashMap();
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final Map<String, String> getHeader() {
        return this.header;
    }

    @NotNull
    public final String getMethodName() {
        return this.methodName;
    }

    @NotNull
    public final String getSName() {
        return this.sName;
    }

    public final void setData(@Nullable String r1) {
        this.data = r1;
    }

    public final void setHeader(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.header = r2;
    }

    public final void setMethodName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.methodName = r2;
    }

    public final void setSName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sName = r2;
    }
}
