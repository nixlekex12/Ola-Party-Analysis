package com.yy.appbase.http.wrap;

import com.hiyo.grace.g;
import com.yy.appbase.http.BaseResponseBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpResultFail<RES> implements HttpResult<RES> {

    @Nullable
    private final g<?> call;

    @Nullable
    private final Exception e;

    public HttpResultFail(@Nullable g<?> r1, @Nullable Exception r2) {
        this.call = r1;
        this.e = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResultFail copy$default(HttpResultFail r0, g r1, Exception r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.call;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.e;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final g<?> component1() {
        return this.call;
    }

    @Nullable
    public final Exception component2() {
        return this.e;
    }

    @NotNull
    public final HttpResultFail<RES> copy(@Nullable g<?> r2, @Nullable Exception r3) {
        return new HttpResultFail(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpResultFail) == true) goto L8;
        return false;
    L8:
        HttpResultFail r6 = (HttpResultFail) r5;
        if (Intrinsics.c(this.call, r6.call) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.e, r6.e) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final g<?> getCall() {
        return this.call;
    }

    @Nullable
    public final Exception getE() {
        return this.e;
    }

    public int hashCode() {
        g<?> r0 = this.call;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        Exception r4 = this.e;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @Override // com.yy.appbase.http.wrap.HttpResult
    @NotNull
    public HttpResult<RES> onError(@NotNull Function1<? super Exception, Unit> r1) {
        return HttpResult.DefaultImpls.onError(this, r1);
    }

    @Override // com.yy.appbase.http.wrap.HttpResult
    @NotNull
    public HttpResult<RES> onSuccess(@NotNull Function1<? super BaseResponseBean<RES>, Unit> r1) {
        return HttpResult.DefaultImpls.onSuccess(this, r1);
    }

    @NotNull
    public String toString() {
        return "HttpResultFail(call=" + this.call + ", e=" + this.e + ')';
    }
}
