package com.yy.appbase.http.wrap;

import com.yy.appbase.http.BaseResponseBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpResult<RES> {

    public static final class DefaultImpls {
        @NotNull
        public static <RES> HttpResult<RES> onError(@NotNull HttpResult<RES> r1, @NotNull Function1<? super Exception, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "errorBlock");
            if ((r1 instanceof HttpResultFail) == false) goto L5;
            r2.invoke(((HttpResultFail) r1).getE());
        L5:
            return r1;
        }

        @NotNull
        public static <RES> HttpResult<RES> onSuccess(@NotNull HttpResult<RES> r1, @NotNull Function1<? super BaseResponseBean<RES>, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "successBlock");
            if ((r1 instanceof HttpResultSuccess) == false) goto L5;
            r2.invoke(((HttpResultSuccess) r1).getRes());
        L5:
            return r1;
        }
    }

    @NotNull
    HttpResult<RES> onError(@NotNull Function1<? super Exception, Unit> r1);

    @NotNull
    HttpResult<RES> onSuccess(@NotNull Function1<? super BaseResponseBean<RES>, Unit> r1);
}
