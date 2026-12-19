package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MAX_DELAY_SEC = 0;

    @GuardedBy
    private static Store store;

    @GuardedBy
    @VisibleForTesting
    static ScheduledExecutorService syncExecutor;

    @Nullable
    @SuppressLint({"FirebaseUnknownNullness"})
    @VisibleForTesting
    static TransportFactory transportFactory;
    private final AutoInit autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi fis;
    private final GmsRpc gmsRpc;

    @Nullable
    private final FirebaseInstanceIdInternal iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final Metadata metadata;
    private final RequestDeduplicator requestDeduplicator;

    @GuardedBy
    private boolean syncScheduledOrRunning;
    private final Executor taskExecutor;
    private final Task<TopicsSubscriber> topicsSubscriberTask;

    private class AutoInit {

        @Nullable
        @GuardedBy
        private Boolean autoInitEnabled;

        @Nullable
        @GuardedBy
        private EventHandler<DataCollectionDefaultChange> dataCollectionDefaultChangeEventHandler;

        @GuardedBy
        private boolean initialized;
        private final Subscriber subscriber;
        final /* synthetic */ FirebaseMessaging this$0;

        AutoInit(FirebaseMessaging r1, Subscriber r2) {
            this.this$0 = r1;
            this.subscriber = r2;
        }

        public static /* synthetic */ void a(AutoInit r0, Event r1) {
            r0.lambda$initialize$0(r1);
        }

        private /* synthetic */ void lambda$initialize$0(Event r1) {
            if (isEnabled() == false) goto L6;
            FirebaseMessaging.access$100(this.this$0);
            return;
        }

        @Nullable
        private Boolean readEnabled() {
            Context r1 = FirebaseMessaging.access$000(this.this$0).getApplicationContext();
            SharedPreferences r2 = r1.getSharedPreferences("com.google.firebase.messaging", 0);
            if (r2.contains("auto_init") == true) goto L5;
            PackageManager r3 = r1.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L18
            if (r3 == null) goto L16;
            ApplicationInfo r4 = r3.getApplicationInfo(r1.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L18
            if (r4 == null) goto L21;
            Bundle r5 = r4.metaData;     // Catch: PackageManager.NameNotFoundException -> L18
            if (r5 != null) goto L13;
            return null;
        L13:
            if (r5.containsKey("firebase_messaging_auto_init_enabled") == false) goto L23;
            return Boolean.valueOf(r4.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        L23:
            return null;
        L21:
            return null;
        L16:
            return null;
        L24:
            return null;
        L5:
            return Boolean.valueOf(r2.getBoolean("auto_init", false));
        }

        synchronized void initialize() {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (this.initialized == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            Boolean r0 = readEnabled();     // Catch: Throwable -> L13
            this.autoInitEnabled = r0;     // Catch: Throwable -> L13
            if (r0 != null) goto L10;
            EventHandler<DataCollectionDefaultChange> r1 = new r(this);     // Catch: Throwable -> L13
            this.dataCollectionDefaultChangeEventHandler = r1;     // Catch: Throwable -> L13
            this.subscriber.subscribe(DataCollectionDefaultChange.class, r1);     // Catch: Throwable -> L13
        L10:
            this.initialized = true;     // Catch: Throwable -> L13
            monitor-exit(this);
        }

        synchronized boolean isEnabled() {
            monitor-enter(this);
            initialize();     // Catch: Throwable -> L9
            Boolean r0 = this.autoInitEnabled;     // Catch: Throwable -> L9
            if (r0 == null) goto L6;
            boolean r1 = r0.booleanValue();     // Catch: Throwable -> L9
        L7:
            monitor-exit(this);
            return r1;
        L6:
            r1 = FirebaseMessaging.access$000(this.this$0).isDataCollectionDefaultEnabled();     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            throw th;
        }

        synchronized void setEnabled(boolean r4) {
            monitor-enter(this);
            initialize();     // Catch: Throwable -> L12
            EventHandler<DataCollectionDefaultChange> r0 = this.dataCollectionDefaultChangeEventHandler;     // Catch: Throwable -> L12
            if (r0 == null) goto L6;
            this.subscriber.unsubscribe(DataCollectionDefaultChange.class, r0);     // Catch: Throwable -> L12
            this.dataCollectionDefaultChangeEventHandler = null;     // Catch: Throwable -> L12
        L6:
            SharedPreferences.Editor r1 = FirebaseMessaging.access$000(this.this$0).getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit();     // Catch: Throwable -> L12
            r1.putBoolean("auto_init", r4);     // Catch: Throwable -> L12
            r1.apply();     // Catch: Throwable -> L12
            if (r4 == false) goto L9;
            FirebaseMessaging.access$100(this.this$0);     // Catch: Throwable -> L12
        L9:
            this.autoInitEnabled = Boolean.valueOf(r4);     // Catch: Throwable -> L12
            monitor-exit(this);
            return;
        L12:
            th = move-exception;
            throw th;
        }
    }

    static {
        MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    }

    FirebaseMessaging(FirebaseApp r10, @Nullable FirebaseInstanceIdInternal r11, Provider<UserAgentPublisher> r12, Provider<HeartBeatInfo> r13, FirebaseInstallationsApi r14, @Nullable TransportFactory r15, Subscriber r16) {
        this(r10, r11, r12, r13, r14, r15, r16, new Metadata(r10.getApplicationContext()));
    }

    FirebaseMessaging(FirebaseApp r12, @Nullable FirebaseInstanceIdInternal r13, Provider<UserAgentPublisher> r14, Provider<HeartBeatInfo> r15, FirebaseInstallationsApi r16, @Nullable TransportFactory r17, Subscriber r18, Metadata r19) {
        this(r12, r13, r16, r17, r18, r19, new GmsRpc(r12, r19, r14, r15, r16), FcmExecutors.newTaskExecutor(), FcmExecutors.newInitExecutor(), FcmExecutors.newFileIOExecutor());
    }

    FirebaseMessaging(FirebaseApp r1, @Nullable FirebaseInstanceIdInternal r2, FirebaseInstallationsApi r3, @Nullable TransportFactory r4, Subscriber r5, Metadata r6, GmsRpc r7, Executor r8, Executor r9, Executor r10) {
        transportFactory = r4;
        this.firebaseApp = r1;
        this.iid = r2;
        this.fis = r3;
        this.autoInit = new AutoInit(this, r5);
        Context r11 = r1.getApplicationContext();
        this.context = r11;
        FcmLifecycleCallbacks r12 = new FcmLifecycleCallbacks();
        this.lifecycleCallbacks = r12;
        this.metadata = r6;
        this.taskExecutor = r8;
        this.gmsRpc = r7;
        this.requestDeduplicator = new RequestDeduplicator(r8);
        this.initExecutor = r9;
        this.fileExecutor = r10;
        Context r13 = r1.getApplicationContext();
        if ((r13 instanceof Application) == false) goto L5;
        ((Application) r13).registerActivityLifecycleCallbacks(r12);
    L6:
        if (r2 == null) goto L8;
        r2.addNewTokenListener(new i(this));
    L8:
        r9.execute(new j(this));
        Task<TopicsSubscriber> r14 = TopicsSubscriber.createInstance(this, r6, r7, r11, FcmExecutors.newTopicsSyncExecutor());
        this.topicsSubscriberTask = r14;
        r14.addOnSuccessListener(r9, new k(this));
        r9.execute(new l(this));
        return;
    L5:
        Log.w("FirebaseMessaging", "Context " + r13 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        goto L6
    }

    public static /* synthetic */ Task a(FirebaseMessaging r0, String r1, Store.Token r2) {
        return r0.lambda$blockingGetToken$10(r1, r2);
    }

    static /* synthetic */ FirebaseApp access$000(FirebaseMessaging r0) {
        return r0.firebaseApp;
    }

    static /* synthetic */ void access$100(FirebaseMessaging r0) {
        r0.startSyncIfNecessary();
    }

    public static /* synthetic */ Task b(FirebaseMessaging r0, String r1, Store.Token r2, String r3) {
        return r0.lambda$blockingGetToken$9(r1, r2, r3);
    }

    public static /* synthetic */ void c(FirebaseMessaging r0) {
        r0.lambda$new$3();
    }

    @VisibleForTesting
    static synchronized void clearStoreForTest() {
        monitor-enter(FirebaseMessaging.class);
        store = null;     // Catch: Throwable -> L8
        monitor-exit(FirebaseMessaging.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static void clearTransportFactoryForTest() {
        transportFactory = null;
    }

    public static /* synthetic */ Task d(String r0, TopicsSubscriber r1) {
        return lambda$unsubscribeFromTopic$8(r0, r1);
    }

    public static /* synthetic */ void e(FirebaseMessaging r0, TaskCompletionSource r1) {
        r0.lambda$deleteToken$5(r1);
    }

    public static /* synthetic */ void f(FirebaseMessaging r0, String r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void g(FirebaseMessaging r0, TopicsSubscriber r1) {
        r0.lambda$new$2(r1);
    }

    @NonNull
    public static synchronized FirebaseMessaging getInstance() {
        monitor-enter(FirebaseMessaging.class);
        FirebaseMessaging r1 = getInstance(FirebaseApp.getInstance());     // Catch: Throwable -> L7
        monitor-exit(FirebaseMessaging.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @Keep
    static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp r2) {
        monitor-enter(FirebaseMessaging.class);
        FirebaseMessaging r3 = (FirebaseMessaging) r2.get(FirebaseMessaging.class);     // Catch: Throwable -> L7
        Preconditions.checkNotNull(r3, "Firebase Messaging component is not present");     // Catch: Throwable -> L7
        monitor-exit(FirebaseMessaging.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    private static synchronized Store getStore(Context r2) {
        monitor-enter(FirebaseMessaging.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (store != null) goto L7;
        store = new Store(r2);     // Catch: Throwable -> L10
    L7:
        Store r3 = store;     // Catch: Throwable -> L10
        monitor-exit(FirebaseMessaging.class);
        return r3;
    }

    private String getSubtype() {
        if ("[DEFAULT]".equals(this.firebaseApp.getName()) == false) goto L6;
        return "";
    L6:
        return this.firebaseApp.getPersistenceKey();
    }

    @Nullable
    public static TransportFactory getTransportFactory() {
        return transportFactory;
    }

    public static /* synthetic */ void h(FirebaseMessaging r0) {
        r0.lambda$new$1();
    }

    public static /* synthetic */ void i(FirebaseMessaging r0, TaskCompletionSource r1) {
        r0.lambda$getToken$4(r1);
    }

    private void invokeOnTokenRefresh(String r3) {
        if ("[DEFAULT]".equals(this.firebaseApp.getName()) == false) goto L6;
        Log.isLoggable("FirebaseMessaging", 3);
        Intent r0 = new Intent("com.google.firebase.messaging.NEW_TOKEN");
        r0.putExtra("token", r3);
        new FcmBroadcastProcessor(this.context).process(r0);
        return;
    }

    public static /* synthetic */ void j(FirebaseMessaging r0, TaskCompletionSource r1) {
        r0.lambda$deleteToken$6(r1);
    }

    public static /* synthetic */ Task k(String r0, TopicsSubscriber r1) {
        return lambda$subscribeToTopic$7(r0, r1);
    }

    private /* synthetic */ Task lambda$blockingGetToken$10(final String r4, final Store.Token r5) {
        return this.gmsRpc.getToken().onSuccessTask(this.fileExecutor, new h(this, r4, r5));
    }

    private /* synthetic */ Task lambda$blockingGetToken$9(String r4, Store.Token r5, String r6) throws Exception {
        getStore(this.context).saveToken(getSubtype(), r4, r6, this.metadata.getAppVersionCode());
        if (r5 != null) goto L5;
    L6:
        invokeOnTokenRefresh(r6);
    L8:
        return Tasks.forResult(r6);
    L5:
        if (r6.equals(r5.token) == true) goto L8;
        goto L6
    }

    private /* synthetic */ void lambda$deleteToken$5(TaskCompletionSource r4) {
        this.iid.deleteToken(Metadata.getDefaultSenderId(this.firebaseApp), INSTANCE_ID_SCOPE);     // Catch: Exception -> L4
        r4.setResult(null);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.setException(e);
    }

    private /* synthetic */ void lambda$deleteToken$6(TaskCompletionSource r4) {
        Tasks.await(this.gmsRpc.deleteToken());     // Catch: Exception -> L4
        getStore(this.context).deleteToken(getSubtype(), Metadata.getDefaultSenderId(this.firebaseApp));     // Catch: Exception -> L4
        r4.setResult(null);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.setException(e);
    }

    private /* synthetic */ void lambda$getToken$4(TaskCompletionSource r2) {
        r2.setResult(blockingGetToken());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r2.setException(e);
    }

    private /* synthetic */ void lambda$new$0(String r1) {
        invokeOnTokenRefresh(r1);
    }

    private /* synthetic */ void lambda$new$1() {
        if (isAutoInitEnabled() == false) goto L6;
        startSyncIfNecessary();
        return;
    }

    private /* synthetic */ void lambda$new$2(TopicsSubscriber r2) {
        if (isAutoInitEnabled() == false) goto L6;
        r2.startTopicsSyncIfNecessary();
        return;
    }

    private /* synthetic */ void lambda$new$3() {
        ProxyNotificationInitializer.initialize(this.context);
    }

    private static /* synthetic */ Task lambda$subscribeToTopic$7(String r0, TopicsSubscriber r1) throws Exception {
        return r1.subscribeToTopic(r0);
    }

    private static /* synthetic */ Task lambda$unsubscribeFromTopic$8(String r0, TopicsSubscriber r1) throws Exception {
        return r1.unsubscribeFromTopic(r0);
    }

    private synchronized void startSync() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.syncScheduledOrRunning == true) goto L6;
        syncWithDelaySecondsInternal(0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private void startSyncIfNecessary() {
        FirebaseInstanceIdInternal r0 = this.iid;
        if (r0 == null) goto L7;
        r0.getToken();
        return;
    L7:
        if (tokenNeedsRefresh(getTokenWithoutTriggeringSync()) == false) goto L10;
        startSync();
        return;
    }

    String blockingGetToken() throws IOException {
        FirebaseInstanceIdInternal r0 = this.iid;
        if (r0 != null) goto L23;
        final Store.Token r1 = getTokenWithoutTriggeringSync();
        if (tokenNeedsRefresh(r1) == false) goto L14;
        final String r2 = Metadata.getDefaultSenderId(this.firebaseApp);
        return (String) Tasks.await(this.requestDeduplicator.getOrStartGetTokenRequest(r2, new n(this, r2, r1)));
    L18:
        e = move-exception;
        throw new IOException(e);
    L14:
        return r1.token;
    L23:
        return (String) Tasks.await(r0.getTokenTask());
    L6:
        e = move-exception;
        throw new IOException(e);
    }

    @NonNull
    public Task<Void> deleteToken() {
        if (this.iid == null) goto L7;
        final TaskCompletionSource r0 = new TaskCompletionSource();
        this.initExecutor.execute(new o(this, r0));
        return r0.getTask();
    L7:
        if (getTokenWithoutTriggeringSync() == null) goto L9;
        final TaskCompletionSource r1 = new TaskCompletionSource();
        FcmExecutors.newNetworkIOExecutor().execute(new p(this, r1));
        return r1.getTask();
    L9:
        return Tasks.forResult(null);
    }

    @NonNull
    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled();
    }

    @SuppressLint({"ThreadPoolCreation"})
    void enqueueTaskWithDelaySeconds(Runnable r7, long r8) {
        monitor-enter(FirebaseMessaging.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (syncExecutor != null) goto L7;
        syncExecutor = new com.yy.base.taskexecutor.hook.c(1, new NamedThreadFactory("TAG"), "\u200bcom.google.firebase.messaging.FirebaseMessaging", "com.google.firebase.messaging.FirebaseMessaging#enqueueTaskWithDelaySeconds");     // Catch: Throwable -> L10
    L7:
        syncExecutor.schedule(r7, r8, TimeUnit.SECONDS);     // Catch: Throwable -> L10
        monitor-exit(FirebaseMessaging.class);     // Catch: Throwable -> L10
    }

    Context getApplicationContext() {
        return this.context;
    }

    @NonNull
    public Task<String> getToken() {
        FirebaseInstanceIdInternal r0 = this.iid;
        if (r0 != null) goto L5;
        final TaskCompletionSource r1 = new TaskCompletionSource();
        this.initExecutor.execute(new q(this, r1));
        return r1.getTask();
    L5:
        return r0.getTokenTask();
    }

    @Nullable
    @VisibleForTesting
    Store.Token getTokenWithoutTriggeringSync() {
        return getStore(this.context).getToken(getSubtype(), Metadata.getDefaultSenderId(this.firebaseApp));
    }

    Task<TopicsSubscriber> getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        return this.autoInit.isEnabled();
    }

    @VisibleForTesting
    boolean isGmsCorePresent() {
        return this.metadata.isGmscorePresent();
    }

    public boolean isNotificationDelegationEnabled() {
        return ProxyNotificationInitializer.isProxyNotificationEnabled(this.context);
    }

    public void send(@NonNull RemoteMessage r7) {
        if (TextUtils.isEmpty(r7.getTo()) == true) goto L11;
        Intent r0 = new Intent("com.google.android.gcm.intent.SEND");
        Intent r1 = new Intent();
        r1.setPackage("com.google.example.invalidpackage");
        Context r2 = this.context;
        if (Build.VERSION.SDK_INT < 23) goto L7;
        int r3 = 67108864;
    L8:
        r0.putExtra("app", PendingIntent.getBroadcast(r2, 0, r1, r3));
        r0.setPackage("com.google.android.gms");
        r7.populateSendMessageIntent(r0);
        this.context.sendOrderedBroadcast(r0, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
        return;
    L7:
        r3 = 0;
        goto L8
    L11:
        throw new IllegalArgumentException("Missing 'to'");
    }

    public void setAutoInitEnabled(boolean r2) {
        this.autoInit.setEnabled(r2);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean r1) {
        MessagingAnalytics.setDeliveryMetricsExportToBigQuery(r1);
    }

    @NonNull
    public Task<Void> setNotificationDelegationEnabled(boolean r3) {
        return ProxyNotificationInitializer.setEnableProxyNotification(this.initExecutor, this.context, r3);
    }

    synchronized void setSyncScheduledOrRunning(boolean r1) {
        monitor-enter(this);
        this.syncScheduledOrRunning = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task<Void> subscribeToTopic(@NonNull final String r3) {
        return this.topicsSubscriberTask.onSuccessTask(new m(r3));
    }

    synchronized void syncWithDelaySecondsInternal(long r5) {
        monitor-enter(this);
        enqueueTaskWithDelaySeconds(new SyncTask(this, Math.min(Math.max(30, 2 * r5), MAX_DELAY_SEC)), r5);     // Catch: Throwable -> L7
        this.syncScheduledOrRunning = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    boolean tokenNeedsRefresh(@Nullable Store.Token r2) {
        if (r2 != null) goto L4;
    L7:
        return true;
    L4:
        if (r2.needsRefresh(this.metadata.getAppVersionCode()) == true) goto L7;
        return false;
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task<Void> unsubscribeFromTopic(@NonNull final String r3) {
        return this.topicsSubscriberTask.onSuccessTask(new g(r3));
    }
}
