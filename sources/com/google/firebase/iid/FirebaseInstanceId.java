package com.google.firebase.iid;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FirebaseInstanceId {
    private static final Pattern API_KEY_FORMAT = null;
    private static final long MAX_DELAY_SEC = 0;
    private static Store store;

    @VisibleForTesting
    @GuardedBy
    static ScheduledExecutorService syncExecutor;
    private final FirebaseApp app;

    @VisibleForTesting
    final Executor fileIoExecutor;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final Metadata metadata;
    private final List<FirebaseInstanceIdInternal.NewTokenListener> newTokenListeners;
    private final RequestDeduplicator requestDeduplicator;
    private final GmsRpc rpc;

    @GuardedBy
    private boolean syncScheduledOrRunning;

    static {
        MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
        API_KEY_FORMAT = Pattern.compile("\\AA[\\w-]{38}\\z");
    }

    FirebaseInstanceId(FirebaseApp r8, Metadata r9, Executor r10, Executor r11, Provider<UserAgentPublisher> r12, Provider<HeartBeatInfo> r13, FirebaseInstallationsApi r14) {
        this.newTokenListeners = new ArrayList();
        if (Metadata.getDefaultSenderId(r8) == null) goto L16;
        monitor-enter(FirebaseInstanceId.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (store != null) goto L9;
        store = new Store(r8.getApplicationContext());     // Catch: Throwable -> L12
    L9:
        monitor-exit(FirebaseInstanceId.class);     // Catch: Throwable -> L12
        this.app = r8;
        this.metadata = r9;
        this.rpc = new GmsRpc(r8, r9, r12, r13, r14);
        this.fileIoExecutor = r11;
        this.requestDeduplicator = new RequestDeduplicator(r10);
        this.firebaseInstallations = r14;
        return;
    L16:
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    FirebaseInstanceId(FirebaseApp r9, Provider<UserAgentPublisher> r10, Provider<HeartBeatInfo> r11, FirebaseInstallationsApi r12) {
        this(r9, new Metadata(r9.getApplicationContext()), FirebaseIidExecutors.newCachedSingleThreadExecutor(), FirebaseIidExecutors.newCachedSingleThreadExecutor(), r10, r11, r12);
    }

    private <T> T awaitTask(Task<T> r4) throws IOException {
        return (T) Tasks.await(r4, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
    L6:
        e = move-exception;
        Throwable r0 = e.getCause();
        if ((r0 instanceof IOException) == false) goto L15;
        if ("INSTANCE_ID_RESET".equals(r0.getMessage()) == false) goto L13;
        resetStorage();
    L13:
        throw ((IOException) r0);
    L15:
        if ((r0 instanceof RuntimeException) == false) goto L19;
        throw ((RuntimeException) r0);
    L19:
        throw new IOException(e);
    L5:
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    private static <T> T awaitTaskAllowOnMainThread(@NonNull Task<T> r4) throws InterruptedException {
        Preconditions.checkNotNull(r4, "Task must not be null");
        final CountDownLatch r0 = new CountDownLatch(1);
        r4.addOnCompleteListener(FirebaseInstanceId$$Lambda$1.$instance, new FirebaseInstanceId$$Lambda$2(r0));
        r0.await(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
        return (T) getResultOrThrowException(r4);
    }

    private static void checkRequiredFirebaseOptions(@NonNull FirebaseApp r2) {
        Preconditions.checkNotEmpty(r2.getOptions().getProjectId(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        Preconditions.checkNotEmpty(r2.getOptions().getApplicationId(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        Preconditions.checkNotEmpty(r2.getOptions().getApiKey(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        Preconditions.checkArgument(isValidAppIdFormat(r2.getOptions().getApplicationId()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(isValidApiKeyFormat(r2.getOptions().getApiKey()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @VisibleForTesting
    @KeepForSdk
    public static synchronized void clearInstancesForTest() {
        monitor-enter(FirebaseInstanceId.class);
        ScheduledExecutorService r1 = syncExecutor;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.shutdownNow();     // Catch: Throwable -> L10
    L7:
        syncExecutor = null;     // Catch: Throwable -> L10
        store = null;     // Catch: Throwable -> L10
        monitor-exit(FirebaseInstanceId.class);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static FirebaseInstanceId getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    @Keep
    public static FirebaseInstanceId getInstance(@NonNull FirebaseApp r1) {
        checkRequiredFirebaseOptions(r1);
        FirebaseInstanceId r2 = (FirebaseInstanceId) r1.get(FirebaseInstanceId.class);
        Preconditions.checkNotNull(r2, "Firebase Instance ID component is not present");
        return r2;
    }

    private Task<InstanceIdResult> getInstanceId(final String r4, String r5) {
        final String r6 = rationaliseScope(r5);
        return Tasks.forResult(null).continueWithTask(this.fileIoExecutor, new FirebaseInstanceId$$Lambda$0(this, r4, r6));
    }

    private static <T> T getResultOrThrowException(@NonNull Task<T> r1) {
        if (r1.isSuccessful() == false) goto L7;
        return r1.getResult();
    L7:
        if (r1.isCanceled() == true) goto L15;
        if (r1.isComplete() == false) goto L13;
        throw new IllegalStateException(r1.getException());
    L13:
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    L15:
        throw new CancellationException("Task is already canceled");
    }

    private String getSubtype() {
        if ("[DEFAULT]".equals(this.app.getName()) == false) goto L6;
        return "";
    L6:
        return this.app.getPersistenceKey();
    }

    static boolean isDebugLogEnabled() {
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L5;
    L10:
        return true;
    L5:
        if (Build.VERSION.SDK_INT == 23) goto L7;
        return false;
    L7:
        if (Log.isLoggable("FirebaseInstanceId", 3) == true) goto L10;
        return false;
    }

    static boolean isValidApiKeyFormat(@Nonnull String r1) {
        return API_KEY_FORMAT.matcher(r1).matches();
    }

    static boolean isValidAppIdFormat(@Nonnull String r1) {
        return r1.contains(":");
    }

    static final /* synthetic */ void lambda$awaitTaskAllowOnMainThread$4$FirebaseInstanceId(CountDownLatch r0, Task r1) {
        r0.countDown();
    }

    private static String rationaliseScope(String r1) {
        if (r1.isEmpty() == false) goto L5;
        return "*";
    L5:
        if (r1.equalsIgnoreCase("fcm") == false) goto L7;
        return "*";
    L7:
        if (r1.equalsIgnoreCase("gcm") == true) goto L13;
        return r1;
    L13:
        return "*";
    }

    private void startSyncIfNecessary() {
        if (tokenNeedsRefresh(getTokenWithoutTriggeringSync()) == false) goto L6;
        startSync();
        return;
    }

    void addNewTokenListener(FirebaseInstanceIdInternal.NewTokenListener r2) {
        this.newTokenListeners.add(r2);
    }

    String blockingGetMasterToken() throws IOException {
        return getToken(Metadata.getDefaultSenderId(this.app), "*");
    }

    @WorkerThread
    @Deprecated
    public void deleteInstanceId() throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() == Looper.myLooper()) goto L7;
        awaitTask(this.firebaseInstallations.delete());
        resetStorage();
        return;
    L7:
        throw new IOException("MAIN_THREAD");
    }

    @WorkerThread
    @Deprecated
    public void deleteToken(@NonNull String r3, @NonNull String r4) throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() == Looper.myLooper()) goto L7;
        String r5 = rationaliseScope(r4);
        String r0 = getIdWithoutTriggeringSync();
        awaitTask(this.rpc.deleteToken(r0, r3, r5));
        store.deleteToken(getSubtype(), r3, r5);
        return;
    L7:
        throw new IOException("MAIN_THREAD");
    }

    void enqueueTaskWithDelaySeconds(Runnable r7, long r8) {
        monitor-enter(FirebaseInstanceId.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (syncExecutor != null) goto L7;
        syncExecutor = new c(1, new NamedThreadFactory("FirebaseInstanceId"), "\u200bcom.google.firebase.iid.FirebaseInstanceId", "com.google.firebase.iid.FirebaseInstanceId#enqueueTaskWithDelaySeconds");     // Catch: Throwable -> L10
    L7:
        syncExecutor.schedule(r7, r8, TimeUnit.SECONDS);     // Catch: Throwable -> L10
        monitor-exit(FirebaseInstanceId.class);     // Catch: Throwable -> L10
    }

    FirebaseApp getApp() {
        return this.app;
    }

    public long getCreationTime() {
        return store.getCreationTime(this.app.getPersistenceKey());
    }

    @NonNull
    @WorkerThread
    @Deprecated
    public String getId() {
        checkRequiredFirebaseOptions(this.app);
        startSyncIfNecessary();
        return getIdWithoutTriggeringSync();
    }

    String getIdWithoutTriggeringSync() {
        store.setCreationTime(this.app.getPersistenceKey());     // Catch: InterruptedException -> L4
        return (String) awaitTaskAllowOnMainThread(this.firebaseInstallations.getId());
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @NonNull
    @Deprecated
    public Task<InstanceIdResult> getInstanceId() {
        checkRequiredFirebaseOptions(this.app);
        return getInstanceId(Metadata.getDefaultSenderId(this.app), "*");
    }

    @Nullable
    @Deprecated
    public String getToken() {
        checkRequiredFirebaseOptions(this.app);
        Store.Token r0 = getTokenWithoutTriggeringSync();
        if (tokenNeedsRefresh(r0) == false) goto L6;
        startSync();
    L6:
        return Store.Token.getTokenOrNull(r0);
    }

    @Nullable
    @WorkerThread
    @Deprecated
    public String getToken(@NonNull String r3, @NonNull String r4) throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() == Looper.myLooper()) goto L7;
        return ((InstanceIdResult) awaitTask(getInstanceId(r3, r4))).getToken();
    L7:
        throw new IOException("MAIN_THREAD");
    }

    @Nullable
    Store.Token getTokenWithoutTriggeringSync() {
        return getTokenWithoutTriggeringSync(Metadata.getDefaultSenderId(this.app), "*");
    }

    @Nullable
    @VisibleForTesting
    Store.Token getTokenWithoutTriggeringSync(String r3, String r4) {
        return store.getToken(getSubtype(), r3, r4);
    }

    @VisibleForTesting
    @KeepForSdk
    public boolean isFcmAutoInitEnabled() {
        throw new IllegalStateException("FirebaseMessaging version not supported. Update to latest version.");
    }

    @VisibleForTesting
    public boolean isGmsCorePresent() {
        return this.metadata.isGmscorePresent();
    }

    final /* synthetic */ Task lambda$getInstanceId$0$FirebaseInstanceId(String r7, String r8, String r9, String r10) throws Exception {
        store.saveToken(getSubtype(), r7, r8, r10, this.metadata.getAppVersionCode());
        return Tasks.forResult(new InstanceIdResultImpl(r9, r10));
    }

    final /* synthetic */ void lambda$getInstanceId$1$FirebaseInstanceId(Store.Token r2, InstanceIdResult r3) {
        String r4 = r3.getToken();
        if (r2 != null) goto L5;
    L6:
        Iterator<FirebaseInstanceIdInternal.NewTokenListener> r5 = this.newTokenListeners.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        r5.next().onNewToken(r4);
        goto L8
    L12:
        return;
    L5:
        if (r4.equals(r2.token) == false) goto L6;
    }

    final /* synthetic */ Task lambda$getInstanceId$2$FirebaseInstanceId(final String r4, final String r5, final String r6, final Store.Token r7) {
        return this.rpc.getToken(r4, r5, r6).onSuccessTask(this.fileIoExecutor, new FirebaseInstanceId$$Lambda$4(this, r5, r6, r4)).addOnSuccessListener(FirebaseInstanceId$$Lambda$5.$instance, new FirebaseInstanceId$$Lambda$6(this, r7));
    }

    final /* synthetic */ Task lambda$getInstanceId$3$FirebaseInstanceId(final String r8, final String r9, Task r10) throws Exception {
        final String r2 = getIdWithoutTriggeringSync();
        final Store.Token r5 = getTokenWithoutTriggeringSync(r8, r9);
        if (tokenNeedsRefresh(r5) == true) goto L7;
        return Tasks.forResult(new InstanceIdResultImpl(r2, r5.token));
    L7:
        return this.requestDeduplicator.getOrStartGetTokenRequest(r8, r9, new FirebaseInstanceId$$Lambda$3(this, r2, r8, r9, r5));
    }

    synchronized void resetStorage() {
        monitor-enter(this);
        store.deleteAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    @KeepForSdk
    public void setFcmAutoInitEnabled(boolean r2) {
        throw new IllegalStateException("FirebaseMessaging version not supported. Update to latest version.");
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

    synchronized void startSync() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.syncScheduledOrRunning == true) goto L8;
        syncWithDelaySecondsInternal(0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }

    synchronized void syncWithDelaySecondsInternal(long r5) {
        monitor-enter(this);
        enqueueTaskWithDelaySeconds(new SyncTask(this, Math.min(Math.max(30, r5 + r5), MAX_DELAY_SEC)), r5);     // Catch: Throwable -> L7
        this.syncScheduledOrRunning = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    boolean tokenNeedsRefresh(@Nullable Store.Token r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.needsRefresh(this.metadata.getAppVersionCode()) == true) goto L10;
        return false;
    L10:
        return true;
    }
}
