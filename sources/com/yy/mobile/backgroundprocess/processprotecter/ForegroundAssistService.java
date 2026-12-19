package com.yy.mobile.backgroundprocess.processprotecter;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

/* JADX INFO: loaded from: classes10.dex */
public class ForegroundAssistService extends Service {

    public class a extends Binder {
        final /* synthetic */ ForegroundAssistService a;

        public a(ForegroundAssistService r1) {
            this.a = r1;
        }
    }

    public ForegroundAssistService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return new a(this);
    }
}
