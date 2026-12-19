package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseService extends Service {
    private a a;

    public static class a extends Handler {
        private WeakReference<BaseService> a;

        public a(WeakReference<BaseService> r1) {
            this.a = r1;
        }

        public void a() {
            if (hasMessages(1001) == false) goto L5;
            removeMessages(1001);
        L5:
            sendEmptyMessageDelayed(1001, 1000);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            if (r4.what != 1001) goto L17;
            WeakReference<BaseService> r5 = this.a;
            if (r5 == null) goto L14;
            BaseService r6 = r5.get();
            if (r6 == null) goto L15;
            com.xiaomi.channel.commonutils.logger.b.c("TimeoutHandler " + r6.toString() + " kill self");
            if (r6.mo194a() == true) goto L12;
            r6.stopSelf();
            return;
        L12:
            com.xiaomi.channel.commonutils.logger.b.c("TimeoutHandler has job");
            sendEmptyMessageDelayed(1001, 1000);
            return;
        L15:
            return;
        L14:
            return;
        }
    }

    public BaseService() {
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo194a();

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent r1, int r2) {
        super.onStart(r1, r2);
        if (this.a != null) goto L5;
        this.a = new a(new WeakReference(this));
    L5:
        this.a.a();
    }
}
