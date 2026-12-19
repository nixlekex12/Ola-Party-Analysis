package com.huawei.hms.api;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HuaweiApiClient implements AidlApiClient {

    public static final class Builder {
        private final Context a;
        private final List<Scope> b;
        private final List<PermissionInfo> c;
        private final Map<Api<?>, Api.ApiOptions> d;
        private OnConnectionFailedListener e;
        private ConnectionCallbacks f;
        private int g;
        private Activity h;

        public Builder(Context r3) throws NullPointerException {
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = new HashMap();
            Checker.checkNonNull(r3, "context must not be null.");
            Context r0 = r3.getApplicationContext();
            this.a = r0;
            this.g = -1;
            ResourceLoaderUtil.setmContext(r0);
            a(r3);
        }

        private void a(Context r1) {
            HMSBIInitializer.getInstance(r1).initBI();
        }

        private void a(HuaweiApiClient r3) {
            AutoLifecycleFragment.getInstance(this.h).startAutoMange(this.g, r3);
        }

        public Builder addApi(Api<? extends Api.ApiOptions.NotRequiredOptions> r5) {
            this.d.put(r5, null);
            if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(r5.getApiName()) == false) goto L5;
            HiAnalyticsUtil.getInstance().onEvent(this.a.getApplicationContext(), HiAnalyticsConstant.KeyAndValue.GAME_INIT_KEY, HiAnalyticsConstant.REPORT_VAL_SEPARATOR + System.currentTimeMillis());
        L5:
            return this;
        }

        public <O extends Api.ApiOptions.HasOptions> Builder addApi(Api<O> r3, O r4) {
            Checker.checkNonNull(r3, "Api must not be null");
            Checker.checkNonNull(r4, "Null options are not permitted for this Api");
            this.d.put(r3, r4);
            if (r3.getOptions() == null) goto L5;
            List<Scope> r0 = r3.getOptions().getScopeList(r4);
            this.b.addAll(r0);
            List<PermissionInfo> r5 = r3.getOptions().getPermissionInfoList(r4);
            this.c.addAll(r5);
        L5:
            return this;
        }

        public <O extends Api.ApiOptions.HasOptions> Builder addApiWithScope(Api<O> r3, O r4, Scope... r5) {
            Checker.checkNonNull(r3, "Api must not be null");
            Checker.checkNonNull(r4, "Null options are not permitted for this Api");
            Checker.checkNonNull(r5, "Scopes must not be null");
            this.d.put(r3, r4);
            if (r3.getOptions() == null) goto L5;
            List<Scope> r0 = r3.getOptions().getScopeList(r4);
            this.b.addAll(r0);
            List<PermissionInfo> r6 = r3.getOptions().getPermissionInfoList(r4);
            this.c.addAll(r6);
        L5:
            ArrayList r7 = new ArrayList(Arrays.asList(r5));
            this.b.addAll(r7);
            return this;
        }

        public Builder addApiWithScope(Api<? extends Api.ApiOptions.NotRequiredOptions> r3, Scope... r4) {
            Checker.checkNonNull(r3, "Api must not be null");
            Checker.checkNonNull(r4, "Scopes must not be null");
            this.d.put(r3, null);
            ArrayList r5 = new ArrayList(Arrays.asList(r4));
            this.b.addAll(r5);
            return this;
        }

        public Builder addConnectionCallbacks(ConnectionCallbacks r2) {
            Checker.checkNonNull(r2, "listener must not be null.");
            this.f = r2;
            return this;
        }

        public Builder addOnConnectionFailedListener(OnConnectionFailedListener r2) {
            Checker.checkNonNull(r2, "listener must not be null.");
            this.e = r2;
            return this;
        }

        public Builder addScope(Scope r2) {
            Checker.checkNonNull(r2, "scope must not be null.");
            this.b.add(r2);
            return this;
        }

        public Builder allowLifeCycleManagement(Activity r1, int r2, OnConnectionFailedListener r3) {
            if (r2 < 0) goto L6;
            this.g = r2;
            this.h = (Activity) Preconditions.checkNotNull(r1, "activity must not be Null.");
            return this;
        L6:
            throw new IllegalArgumentException("allowLifeCycleManagement id should be positive");
        }

        public Builder allowLifeCycleManagement(Activity r2, OnConnectionFailedListener r3) {
            return allowLifeCycleManagement(r2, 0, r3);
        }

        public Builder applyDefaultAccount() {
            return this;
        }

        public HuaweiApiClient build() {
            addApi(new Api("Core.API"));
            HuaweiApiClientImpl r0 = new HuaweiApiClientImpl(this.a);
            r0.setScopes(this.b);
            r0.setPermissionInfos(this.c);
            r0.setApiMap(this.d);
            r0.setConnectionCallbacks(this.f);
            r0.setConnectionFailedListener(this.e);
            r0.setAutoLifecycleClientId(this.g);
            if (this.g < 0) goto L5;
            a(r0);
        L5:
            return r0;
        }

        public Builder setAccountName(String r1) {
            return this;
        }

        public Builder setHandler(Handler r1) {
            return this;
        }

        public Builder setPopupsGravity(int r1) {
            return this;
        }

        public Builder setViewForPopups(View r1) {
            return this;
        }
    }

    public interface ConnectionCallbacks {
        public static final int CAUSE_API_CLIENT_EXPIRED = 3;
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected();

        void onConnectionSuspended(int r1);
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult r1);
    }

    public HuaweiApiClient() {
    }

    public abstract void checkUpdate(Activity r1, CheckUpdatelistener r2);

    public void connect(int r1) {
        throw new UnsupportedOperationException();
    }

    public abstract void connect(Activity r1);

    public abstract void connectForeground();

    public abstract void disableLifeCycleManagement(Activity r1);

    public abstract PendingResult<Status> discardAndReconnect();

    public abstract void disconnect();

    public abstract Map<Api<?>, Api.ApiOptions> getApiMap();

    public abstract ConnectionResult getConnectionResult(Api<?> r1);

    public abstract List<PermissionInfo> getPermissionInfos();

    public abstract List<Scope> getScopes();

    public abstract Activity getTopActivity();

    public abstract boolean hasConnectedApi(Api<?> r1);

    public abstract boolean hasConnectionFailureListener(OnConnectionFailedListener r1);

    public abstract boolean hasConnectionSuccessListener(ConnectionCallbacks r1);

    public abstract ConnectionResult holdUpConnect();

    public abstract ConnectionResult holdUpConnect(long r1, TimeUnit r3);

    @Override // com.huawei.hms.support.api.client.ApiClient
    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract void onPause(Activity r1);

    public abstract void onResume(Activity r1);

    public abstract void print(String r1, FileDescriptor r2, PrintWriter r3, String[] r4);

    public abstract void reconnect();

    public abstract void removeConnectionFailureListener(OnConnectionFailedListener r1);

    public abstract void removeConnectionSuccessListener(ConnectionCallbacks r1);

    public abstract void setConnectionCallbacks(ConnectionCallbacks r1);

    public abstract void setConnectionFailedListener(OnConnectionFailedListener r1);

    public abstract boolean setSubAppInfo(SubAppInfo r1);
}
