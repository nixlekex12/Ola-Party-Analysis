package com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameRpcProxyNotify {

    @NotNull
    private String data;
    private long listenerId;

    @NotNull
    private String sName;

    public GameRpcProxyNotify() {
        this.sName = "";
        this.listenerId = -1;
        this.data = "";
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    public final long getListenerId() {
        return this.listenerId;
    }

    @NotNull
    public final String getSName() {
        return this.sName;
    }

    public final void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.data = r2;
    }

    public final void setListenerId(long r1) {
        this.listenerId = r1;
    }

    public final void setSName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sName = r2;
    }
}
