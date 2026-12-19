package com.applovin.impl.sdk.array;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.x3;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ArrayService extends IAppHubDirectDownloadServiceCallback.Stub {

    @Nullable
    private String appHubPackageName;

    @Nullable
    private IAppHubService appHubService;

    @Nullable
    private final Intent appHubServiceIntent;
    private long appHubVersionCode;

    @Nullable
    private DirectDownloadState currentDownloadState;
    private int currentRetryCount;
    private final ArrayDataCollector dataCollector;

    @Nullable
    private Boolean isDirectDownloadEnabled;
    private final t logger;

    @Nullable
    private String randomUserToken;
    private final k sdk;

    public interface DirectDownloadListener {
        void onAppDetailsDismissed();

        void onAppDetailsDisplayed();

        void onFailure();
    }

    private static class DirectDownloadState {
        private final String adToken;
        private final AtomicBoolean errorCallbackInvoked;
        private final DirectDownloadListener listener;

        @Nullable
        private final Bundle parameters;

        public DirectDownloadState(String r2, @Nullable Bundle r3, DirectDownloadListener r4) {
            this.errorCallbackInvoked = new AtomicBoolean();
            this.adToken = r2;
            this.parameters = r3;
            this.listener = r4;
        }

        static /* synthetic */ String access$300(DirectDownloadState r0) {
            return r0.adToken;
        }

        static /* synthetic */ DirectDownloadListener access$400(DirectDownloadState r0) {
            return r0.listener;
        }

        static /* synthetic */ Bundle access$500(DirectDownloadState r0) {
            return r0.parameters;
        }

        static /* synthetic */ AtomicBoolean access$600(DirectDownloadState r0) {
            return r0.errorCallbackInvoked;
        }

        protected boolean canEqual(Object r1) {
            return r1 instanceof DirectDownloadState;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof DirectDownloadState) == true) goto L8;
            return false;
        L8:
            DirectDownloadState r6 = (DirectDownloadState) r5;
            if (r6.canEqual(this) == true) goto L11;
            return false;
        L11:
            AtomicBoolean r1 = getErrorCallbackInvoked();
            AtomicBoolean r3 = r6.getErrorCallbackInvoked();
            if (r1 != null) goto L16;
            if (r3 != null) goto L17;
        L18:
            String r2 = getAdToken();
            String r4 = r6.getAdToken();
            if (r2 != null) goto L23;
            if (r4 != null) goto L24;
        L25:
            Bundle r7 = getParameters();
            Bundle r8 = r6.getParameters();
            if (r7 != null) goto L30;
            if (r8 != null) goto L31;
        L32:
            DirectDownloadListener r9 = getListener();
            DirectDownloadListener r10 = r6.getListener();
            if (r9 != null) goto L37;
            if (r10 != null) goto L38;
        L39:
            return true;
        L38:
            return false;
        L37:
            if (r9.equals(r10) == true) goto L39;
        L31:
            return false;
        L30:
            if (r7.equals(r8) == true) goto L32;
        L24:
            return false;
        L23:
            if (r2.equals(r4) == true) goto L25;
        L17:
            return false;
        L16:
            if (r1.equals(r3) == true) goto L18;
            goto L17
        }

        public String getAdToken() {
            return this.adToken;
        }

        public AtomicBoolean getErrorCallbackInvoked() {
            return this.errorCallbackInvoked;
        }

        public DirectDownloadListener getListener() {
            return this.listener;
        }

        @Nullable
        public Bundle getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            AtomicBoolean r0 = getErrorCallbackInvoked();
            int r1 = 43;
            if (r0 != null) goto L5;
            int r2 = 43;
        L6:
            String r3 = getAdToken();
            int r4 = (r2 + 59) * 59;
            if (r3 != null) goto L9;
            int r5 = 43;
        L10:
            int r6 = r4 + r5;
            Bundle r7 = getParameters();
            int r8 = r6 * 59;
            if (r7 != null) goto L13;
            int r9 = 43;
        L14:
            int r10 = r8 + r9;
            DirectDownloadListener r11 = getListener();
            int r12 = r10 * 59;
            if (r11 == null) goto L19;
            r1 = r11.hashCode();
        L19:
            return r12 + r1;
        L13:
            r9 = r7.hashCode();
            goto L14
        L9:
            r5 = r3.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        public String toString() {
            return "ArrayService.DirectDownloadState(errorCallbackInvoked=" + getErrorCallbackInvoked() + ", adToken=" + getAdToken() + ", parameters=" + getParameters() + ", listener=" + getListener() + ")";
        }
    }

    public ArrayService(k r3) {
        this.appHubVersionCode = -1;
        this.sdk = r3;
        this.logger = r3.L();
        this.dataCollector = new ArrayDataCollector(r3);
        Intent r0 = createAppHubServiceIntent();
        this.appHubServiceIntent = r0;
        if (r0 == null) goto L5;
        bindAppHubService();
    L5:
        r3.e().a(new AnonymousClass1(this));
    }

    static /* synthetic */ DirectDownloadState access$000(ArrayService r0) {
        return r0.currentDownloadState;
    }

    static /* synthetic */ DirectDownloadState access$002(ArrayService r0, DirectDownloadState r1) {
        r0.currentDownloadState = r1;
        return r1;
    }

    static /* synthetic */ IAppHubService access$100(ArrayService r0) {
        return r0.appHubService;
    }

    static /* synthetic */ IAppHubService access$102(ArrayService r0, IAppHubService r1) {
        r0.appHubService = r1;
        return r1;
    }

    static /* synthetic */ t access$200(ArrayService r0) {
        return r0.logger;
    }

    static /* synthetic */ void access$700(ArrayService r0) {
        r0.bindAppHubService();
    }

    private void bindAppHubService() {
        if (this.currentRetryCount <= 3) goto L9;
        if (t.a() == false) goto L28;
        this.logger.k("ArrayService", "Exceeded maximum retry count");
        return;
    L28:
        return;
    L9:
        if (t.a() == false) goto L11;
        this.logger.a("ArrayService", "Attempting connection to App Hub service...");
    L11:
        int r2 = 1;
        this.currentRetryCount++;
    L21:
        th = move-exception;
        if (t.a() == false) goto L31;
        this.logger.a("ArrayService", "Failed to bind to service", th);
        return;
    L31:
        return;
    L13:
        if (x3.c() == false) goto L16;
        r2 = 513;
    L16:
        if (k.k().bindService(this.appHubServiceIntent, new AnonymousClass2(this), r2) == false) goto L18;
        return;
    L18:
        if (t.a() == false) goto L30;
        this.logger.k("ArrayService", "App Hub not available");     // Catch: Throwable -> L21
        return;
    }

    @Nullable
    private Intent createAppHubServiceIntent() {
        Intent r0 = new Intent("com.applovin.am.intent.action.APPHUB_SERVICE");
        List<ResolveInfo> r1 = k.k().getPackageManager().queryIntentServices(r0, 0);
        if (r1 == null) goto L10;
        if (r1.isEmpty() == true) goto L10;
        String r2 = r1.get(0).serviceInfo.packageName;
        this.appHubPackageName = r2;
        r0.setClassName(r2, "com.applovin.oem.am.android.external.AppHubService");
        return r0;
    L10:
        if (t.a() == false) goto L14;
        this.logger.k("ArrayService", "App Hub not available");
        return null;
    L14:
        return null;
    }

    public void collectAppHubData() {
        if (isAppHubInstalled() == true) goto L6;
        return;
    L6:
        if (t.a() == false) goto L9;
        this.logger.a("ArrayService", "Collecting data...");
    L9:
        if (this.isDirectDownloadEnabled != null) goto L14;
        if (((Boolean) this.sdk.a(oj.c0)).booleanValue() == false) goto L14;
        this.isDirectDownloadEnabled = this.dataCollector.collectDirectDownloadEnabled(this.appHubService);
    L14:
        if (this.appHubVersionCode != (-1)) goto L19;
        if (((Boolean) this.sdk.a(oj.b0)).booleanValue() == false) goto L19;
        this.appHubVersionCode = this.dataCollector.collectAppHubVersionCode(this.appHubService);
    L19:
        if (TextUtils.isEmpty(this.randomUserToken) == true) goto L21;
        return;
    L21:
        if (((Boolean) this.sdk.a(oj.d0)).booleanValue() == false) goto L25;
        this.randomUserToken = this.dataCollector.collectRandomUserToken(this.appHubService);
        return;
    }

    @Nullable
    public String getAppHubPackageName() {
        return this.appHubPackageName;
    }

    public long getAppHubVersionCode() {
        return this.appHubVersionCode;
    }

    @Nullable
    public Boolean getIsDirectDownloadEnabled() {
        return this.isDirectDownloadEnabled;
    }

    @Nullable
    public String getRandomUserToken() {
        return this.randomUserToken;
    }

    public boolean isAppHubInstalled() {
        if (this.appHubService == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
    public void onAppDetailsDismissed(String r3) {
        if (t.a() == false) goto L5;
        this.logger.a("ArrayService", "App details dismissed");
    L5:
        DirectDownloadState r4 = this.currentDownloadState;
        if (r4 != null) goto L8;
        return;
    L8:
        DirectDownloadState.access$400(r4).onAppDetailsDismissed();
        this.currentDownloadState = null;
    }

    @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
    public void onAppDetailsShown(String r3) {
        if (t.a() == false) goto L5;
        this.logger.a("ArrayService", "App details shown");
    L5:
        DirectDownloadState r4 = this.currentDownloadState;
        if (r4 != null) goto L8;
        return;
    L8:
        DirectDownloadState.access$400(r4).onAppDetailsDisplayed();
    }

    @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
    public void onDownloadStarted(String r3) {
        if (t.a() == false) goto L6;
        this.logger.a("ArrayService", "Download started");
        return;
    }

    @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
    public void onError(String r3, String r4) {
        if (t.a() == false) goto L5;
        this.logger.b("ArrayService", "Encountered error: " + r4);
    L5:
        DirectDownloadState r5 = this.currentDownloadState;
        if (r5 != null) goto L9;
        return;
    L9:
        if (DirectDownloadState.access$600(r5).compareAndSet(false, true) == false) goto L12;
        DirectDownloadState.access$400(r5).onFailure();
        this.currentDownloadState = null;
        return;
    }

    public void startDirectInstallOrDownloadProcess(ArrayDirectDownloadAd r5, @Nullable Bundle r6, DirectDownloadListener r7) {
        if (this.appHubService != null) goto L10;
        if (t.a() == false) goto L7;
        this.logger.b("ArrayService", "Cannot begin Direct Install / Download process - service disconnected");
    L7:
        r7.onFailure();
        return;
    L10:
        if (r5.isDirectDownloadEnabled() == false) goto L12;
        Bundle r0 = r5.getDirectDownloadParameters();     // Catch: Throwable -> L30
        if (r6 == null) goto L19;
        r0.putAll(r6);     // Catch: Throwable -> L30
    L19:
        this.currentDownloadState = new DirectDownloadState(r5.getDirectDownloadToken(), r0, r7);     // Catch: Throwable -> L30
        if (t.a() == false) goto L23;
        this.logger.a("ArrayService", "Starting Direct Download Activity");     // Catch: Throwable -> L30
    L23:
        if (this.appHubVersionCode < 21) goto L25;
        this.appHubService.showDirectDownloadAppDetailsWithExtra(DirectDownloadState.access$300(this.currentDownloadState), DirectDownloadState.access$500(this.currentDownloadState), this);     // Catch: Throwable -> L30
    L27:
        if (t.a() == false) goto L38;
        this.logger.a("ArrayService", "Activity started");     // Catch: Throwable -> L30
        return;
    L38:
        return;
    L25:
        this.appHubService.showDirectDownloadAppDetails(DirectDownloadState.access$300(this.currentDownloadState), this);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        if (t.a() == false) goto L34;
        this.logger.a("ArrayService", "Failed to execute Direct Install / Download process", th);
    L34:
        this.sdk.B().a("ArrayService", "directInstallDownload", th);
        this.currentDownloadState = null;
        r7.onFailure();
        return;
    L12:
        if (t.a() == false) goto L14;
        this.logger.b("ArrayService", "Cannot begin Direct Install / Download process - missing token");
    L14:
        r7.onFailure();
    }
}
