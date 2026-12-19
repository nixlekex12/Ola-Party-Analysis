package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.installreferrer.commons.InstallReferrerCommons;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
class InstallReferrerClientImpl extends InstallReferrerClient {
    private int a;
    private final Context b;
    private IGetInstallReferrerService c;
    private ServiceConnection d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ClientState {
    }

    static /* synthetic */ class a {
    }

    private final class b implements ServiceConnection {
        private final InstallReferrerStateListener a;
        final /* synthetic */ InstallReferrerClientImpl b;

        private b(InstallReferrerClientImpl r1, InstallReferrerStateListener r2) {
            this.b = r1;
            if (r2 == null) goto L7;
            this.a = r2;
            return;
        L7:
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }

        /* synthetic */ b(InstallReferrerClientImpl r1, InstallReferrerStateListener r2, a r3) {
            this(r1, r2);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r2, IBinder r3) {
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
            InstallReferrerClientImpl.a(this.b, IGetInstallReferrerService.Stub.a(r3));
            InstallReferrerClientImpl.b(this.b, 2);
            this.a.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r2) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
            InstallReferrerClientImpl.a(this.b, null);
            InstallReferrerClientImpl.b(this.b, 0);
            this.a.onInstallReferrerServiceDisconnected();
        }
    }

    public InstallReferrerClientImpl(Context r1) {
        this.b = r1.getApplicationContext();
    }

    static /* synthetic */ IGetInstallReferrerService a(InstallReferrerClientImpl r0, IGetInstallReferrerService r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ int b(InstallReferrerClientImpl r0, int r1) {
        r0.a = r1;
        return r1;
    }

    private boolean c() {
        if (this.b.getPackageManager().getPackageInfo("com.android.vending", TJ.FLAG_FORCESSE3).versionCode < 80837300) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.a = 3;
        if (this.d == null) goto L5;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Unbinding from service.");
        this.b.unbindService(this.d);
        this.d = null;
    L5:
        this.c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() throws RemoteException {
        if (isReady() == false) goto L11;
        Bundle r0 = new Bundle();
        r0.putString("package_name", this.b.getPackageName());
        return new ReferrerDetails(this.c.a(r0));
    L7:
        e = move-exception;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "RemoteException getting install referrer information");
        this.a = 0;
        throw e;
    L11:
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        if (this.a == 2) goto L5;
        return false;
    L5:
        if (this.c != null) goto L7;
        return false;
    L7:
        if (this.d == null) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void startConnection(InstallReferrerStateListener r9) {
        if (isReady() == false) goto L6;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
        r9.onInstallReferrerSetupFinished(0);
        return;
    L6:
        int r0 = this.a;
        if (r0 != 1) goto L10;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Client is already in the process of connecting to the service.");
        r9.onInstallReferrerSetupFinished(3);
        return;
    L10:
        if (r0 != 3) goto L13;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
        r9.onInstallReferrerSetupFinished(3);
        return;
    L13:
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Starting install referrer service setup.");
        Intent r1 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        r1.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> r3 = this.b.getPackageManager().queryIntentServices(r1, 0);
        if (r3 != null) goto L16;
    L32:
        this.a = 0;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service unavailable on device.");
        r9.onInstallReferrerSetupFinished(2);
        return;
    L16:
        if (r3.isEmpty() == true) goto L32;
        ServiceInfo r4 = r3.get(0).serviceInfo;
        if (r4 == null) goto L32;
        String r7 = r4.packageName;
        String r5 = r4.name;
        if ("com.android.vending".equals(r7) == false) goto L30;
        if (r5 == null) goto L30;
        if (c() == false) goto L30;
        Intent r6 = new Intent(r1);
        b r2 = new b(this, r9, null);
        this.d = r2;
        if (this.b.bindService(r6, r2, 1) == false) goto L28;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service was bonded successfully.");
        return;
    L28:
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Connection to service is blocked.");
        this.a = 0;
        r9.onInstallReferrerSetupFinished(1);
        return;
    L30:
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.a = 0;
        r9.onInstallReferrerSetupFinished(2);
    }
}
