package com.yy.hiyo.app.web.request.base;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class NativeStatus {
    private int code;

    @NotNull
    private String message;

    public NativeStatus() {
        this.code = -1;
        this.message = "";
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final void setCode(int r1) {
        this.code = r1;
    }

    public final void setMessage(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.message = r2;
    }
}
