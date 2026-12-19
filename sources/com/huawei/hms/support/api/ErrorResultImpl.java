package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.gentyref.GenericTypeReflector;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ErrorResultImpl<R extends Result> extends PendingResult<R> {
    private R a;
    private int b;

    class a implements Runnable {
        final /* synthetic */ ResultCallback a;
        final /* synthetic */ ErrorResultImpl b;
        final /* synthetic */ ErrorResultImpl c;

        a(ErrorResultImpl r1, ResultCallback r2, ErrorResultImpl r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultCallback r0 = this.a;
            ErrorResultImpl r1 = this.c;
            r0.onResult(ErrorResultImpl.a(r1, ErrorResultImpl.a(r1), this.b));
        }
    }

    public ErrorResultImpl(int r2) {
        this.a = null;
        this.b = r2;
    }

    static /* synthetic */ int a(ErrorResultImpl r0) {
        return r0.b;
    }

    private R a(int r3, ErrorResultImpl r4) {
        Type r5 = r4.getClass().getGenericSuperclass();
        if (r5 != null) goto L14;
        return null;
    L14:
        R r6 = (R) GenericTypeReflector.getType(((ParameterizedType) r5).getActualTypeArguments()[0]).newInstance();     // Catch: IllegalAccessException -> L7 InstantiationException -> L8
        this.a = r6;     // Catch: IllegalAccessException -> L7 InstantiationException -> L8
        r6.setStatus(new Status(r3));     // Catch: IllegalAccessException -> L7 InstantiationException -> L8
    L11:
        return this.a;
    L7:
        String r7 = "IllegalAccessException";
    L9:
        HMSLog.e("ErrorResultImpl", r7);
    L8:
        r7 = "InstantiationException";
        goto L9
    }

    static /* synthetic */ Result a(ErrorResultImpl r0, int r1, ErrorResultImpl r2) {
        return r0.a(r1, r2);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final R await() {
        return (R) await(0, null);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public R await(long r1, TimeUnit r3) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L7;
        return (R) a(this.b, this);
    L7:
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void cancel() {
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public boolean isCanceled() {
        return false;
    }

    protected void postRunnable(Looper r2, ResultCallback<R> r3, ErrorResultImpl r4) {
        if (r2 != null) goto L5;
        r2 = Looper.myLooper();
    L5:
        new Handler(r2).post(new a(this, r3, r4));
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(Looper r1, ResultCallback<R> r2) {
        postRunnable(r1, r2, this);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(ResultCallback<R> r2) {
        setResultCallback(Looper.getMainLooper(), r2);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void setResultCallback(ResultCallback<R> r1, long r2, TimeUnit r4) {
        setResultCallback(r1);
    }
}
