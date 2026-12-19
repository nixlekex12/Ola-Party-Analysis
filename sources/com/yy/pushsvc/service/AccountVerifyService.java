package com.yy.pushsvc.service;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: classes10.dex */
public class AccountVerifyService extends Service {
    private AccountAuthenticator mAuthenticator;

    class AccountAuthenticator extends AbstractAccountAuthenticator {
        Context mContext;
        final /* synthetic */ AccountVerifyService this$0;

        public AccountAuthenticator(AccountVerifyService r1, Context r2) {
            this.this$0 = r1;
            super(r2);
            this.mContext = r2;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle addAccount(AccountAuthenticatorResponse r1, String r2, String r3, String[] r4, Bundle r5) {
            Context r6 = this.mContext;     // Catch: Throwable -> L8
            if (r6 == null) goto L14;
            Intent r7 = r6.getApplicationContext().getPackageManager().getLaunchIntentForPackage(this.mContext.getPackageName());     // Catch: Throwable -> L8
            Bundle r8 = new Bundle();     // Catch: Throwable -> L8
            if (r7 == null) goto L15;
            r7.putExtra("accountAuthenticatorResponse", r1);     // Catch: Throwable -> L8
            r8.putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r7);     // Catch: Throwable -> L8
            return r8;
        L15:
            return null;
        L14:
            return null;
        L8:
            th = move-exception;
            Log.e("AccountVerifyService", "addAccount: " + th);
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle confirmCredentials(AccountAuthenticatorResponse r1, Account r2, Bundle r3) {
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle editProperties(AccountAuthenticatorResponse r1, String r2) {
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle getAuthToken(AccountAuthenticatorResponse r1, Account r2, String r3, Bundle r4) {
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public String getAuthTokenLabel(String r1) {
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle hasFeatures(AccountAuthenticatorResponse r1, Account r2, String[] r3) {
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle updateCredentials(AccountAuthenticatorResponse r1, Account r2, String r3, Bundle r4) {
            return null;
        }
    }

    public AccountVerifyService() {
    }

    private AccountAuthenticator getAuthenticator() {
        if (this.mAuthenticator != null) goto L6;
        this.mAuthenticator = new AccountAuthenticator(this, this);
    L6:
        return this.mAuthenticator;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return getAuthenticator().getIBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        this.mAuthenticator = new AccountAuthenticator(this, this);
    }
}
