package com.hiyo.networkcronet.impl;

import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.h0;
import com.hiyo.grace.v0;
import com.yy.hago.urlconnection.CancelException;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import org.chromium.net.NetworkException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f implements h0 {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @Override // com.hiyo.grace.h0
    public int a(@Nullable Object r4) {
        if ((r4 instanceof Throwable) == false) goto L20;
        Throwable r5 = (Throwable) r4;
        if ((r5 instanceof GraceCodeException) == false) goto L8;
        return (int) ((GraceCodeException) r5).getCode();
    L8:
        if (v0.d(v0.a, null, 1, null) == true) goto L11;
        return 250;
    L11:
        if ((r5 instanceof NetworkException) == false) goto L15;
        return com.hiyo.netlibbase.a.a.a(((NetworkException) r5).getCronetInternalErrorCode());
    L15:
        if ((r5 instanceof SocketTimeoutException) == false) goto L18;
        return 99;
    L18:
        if ((r5 instanceof CancelException) == false) goto L20;
        return 32;
    L20:
        return 31;
    }

    @Override // com.hiyo.grace.h0
    @Nullable
    public Boolean b(@Nullable Object r4) {
        if (v0.d(v0.a, null, 1, null) == true) goto L7;
        return Boolean.FALSE;
    L7:
        if ((r4 instanceof GraceCodeException) == false) goto L11;
        boolean r5 = ((GraceCodeException) r4).getCanRetry();
    L17:
        return Boolean.valueOf(r5);
    L11:
        if ((r4 instanceof NetworkException) == false) goto L14;
        r5 = ((NetworkException) r4).immediatelyRetryable();
        goto L17
    L14:
        if ((r4 instanceof SocketTimeoutException) == true) goto L16;
        return null;
    L16:
        return Boolean.TRUE;
    }
}
