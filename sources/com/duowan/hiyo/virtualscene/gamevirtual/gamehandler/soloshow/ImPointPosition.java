package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class ImPointPosition {
    private int code;

    @NotNull
    private final PositionData data;

    @NotNull
    private String msg;

    public ImPointPosition() {
        this.msg = "";
        this.data = new PositionData();
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final PositionData getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final void setCode(int r1) {
        this.code = r1;
    }

    public final void setMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.msg = r2;
    }
}
