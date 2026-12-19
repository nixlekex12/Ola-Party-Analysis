package com.yy.appbase.account.accountsync;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes5.dex */
public class AuthenticationService extends Service {
    private a a;

    public AuthenticationService() {
    }

    public a a() {
        if (this.a != null) goto L6;
        this.a = new a(this);
    L6:
        return this.a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return a().getIBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.a = new a(this);
    }
}
