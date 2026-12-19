package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class j implements Callable<AAIDResult> {
    public Context a;

    public j(Context r1) {
        this.a = r1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public AAIDResult call() throws Exception {
        Context r0 = this.a;
        if (r0 == null) goto L7;
        String r1 = o.c(r0);
        AAIDResult r2 = new AAIDResult();
        r2.setId(r1);
        return r2;
    L7:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ AAIDResult call() throws Exception {
        return call();
    }
}
