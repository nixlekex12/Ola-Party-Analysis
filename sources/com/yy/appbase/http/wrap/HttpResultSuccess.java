package com.yy.appbase.http.wrap;

import com.yy.appbase.http.BaseResponseBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpResultSuccess<RES> implements HttpResult<RES> {

    @NotNull
    private final BaseResponseBean<RES> res;

    public HttpResultSuccess(@NotNull BaseResponseBean<RES> r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        this.res = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResultSuccess copy$default(HttpResultSuccess r0, BaseResponseBean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.res;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final BaseResponseBean<RES> component1() {
        return this.res;
    }

    @NotNull
    public final HttpResultSuccess<RES> copy(@NotNull BaseResponseBean<RES> r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        return new HttpResultSuccess(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof HttpResultSuccess) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.res, ((HttpResultSuccess) r4).res) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final BaseResponseBean<RES> getRes() {
        return this.res;
    }

    public int hashCode() {
        return this.res.hashCode();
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
        return "HttpResultSuccess(res=" + this.res + ')';
    }
}
