package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Lazy;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {
    private static final ThreadFactory THREAD_FACTORY = null;
    private static final Object lockGenerateFid = null;
    private final ExecutorService backgroundExecutor;

    @GuardedBy
    private String cachedFid;
    private final RandomFidGenerator fidGenerator;

    @GuardedBy
    private Set<FidListener> fidListeners;
    private final FirebaseApp firebaseApp;
    private final Lazy<IidStore> iidStore;

    @GuardedBy
    private final List<StateListener> listeners;
    private final Object lock;
    private final Executor networkExecutor;
    private final PersistedInstallation persistedInstallation;
    private final FirebaseInstallationServiceClient serviceClient;
    private final Utils utils;

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode = null;
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode = null;

        static {
            int[] r0 = new int[TokenResult.ResponseCode.values().length];
            $SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode = r0;
            r0[TokenResult.ResponseCode.OK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L16:
            $SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L18:
            $SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L7:
            int[] r2 = new int[InstallationResponse.ResponseCode.values().length];
            $SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode = r2;
            r2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L24:
            $SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
        lockGenerateFid = new Object();
        THREAD_FACTORY = new AnonymousClass1();
    }

    @SuppressLint({"ThreadPoolCreation"})
    FirebaseInstallations(final FirebaseApp r10, @NonNull Provider<HeartBeatController> r11, @NonNull ExecutorService r12, @NonNull Executor r13) {
        this(r12, r13, r10, new FirebaseInstallationServiceClient(r10.getApplicationContext(), r11), new PersistedInstallation(r10), Utils.getInstance(), new Lazy(new e(r10)), new RandomFidGenerator());
    }

    @SuppressLint({"ThreadPoolCreation"})
    FirebaseInstallations(ExecutorService r2, Executor r3, FirebaseApp r4, FirebaseInstallationServiceClient r5, PersistedInstallation r6, Utils r7, Lazy<IidStore> r8, RandomFidGenerator r9) {
        this.lock = new Object();
        this.fidListeners = new HashSet();
        this.listeners = new ArrayList();
        this.firebaseApp = r4;
        this.serviceClient = r5;
        this.persistedInstallation = r6;
        this.utils = r7;
        this.iidStore = r8;
        this.fidGenerator = r9;
        this.backgroundExecutor = r2;
        this.networkExecutor = r3;
    }

    public static /* synthetic */ IidStore a(FirebaseApp r0) {
        return lambda$new$0(r0);
    }

    static /* synthetic */ Set access$000(FirebaseInstallations r0) {
        return r0.fidListeners;
    }

    private Task<InstallationTokenResult> addGetAuthTokenListener() {
        TaskCompletionSource r0 = new TaskCompletionSource();
        addStateListeners(new GetAuthTokenListener(this.utils, r0));
        return r0.getTask();
    }

    private Task<String> addGetIdListener() {
        TaskCompletionSource r0 = new TaskCompletionSource();
        addStateListeners(new GetIdListener(r0));
        return r0.getTask();
    }

    private void addStateListeners(StateListener r3) {
        Object r0 = this.lock;
        monitor-enter(r0);
        this.listeners.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void b(FirebaseInstallations r0) {
        r0.lambda$getId$1();
    }

    public static /* synthetic */ void c(FirebaseInstallations r0, boolean r1) {
        r0.lambda$doRegistrationOrRefresh$3(r1);
    }

    public static /* synthetic */ void d(FirebaseInstallations r0, boolean r1) {
        r0.lambda$getToken$2(r1);
    }

    private Void deleteFirebaseInstallationId() throws FirebaseInstallationsException {
        updateCacheFid(null);
        PersistedInstallationEntry r1 = getMultiProcessSafePrefs();
        if (r1.isRegistered() == false) goto L5;
        this.serviceClient.deleteFirebaseInstallation(getApiKey(), r1.getFirebaseInstallationId(), getProjectIdentifier(), r1.getRefreshToken());
    L5:
        insertOrUpdatePrefs(r1.withNoGeneratedFid());
        return null;
    }

    private void doNetworkCallIfNecessary(boolean r3) {
        PersistedInstallationEntry r0 = getMultiProcessSafePrefs();
    L27:
        e = move-exception;
        triggerOnException(e);
        return;
    L4:
        if (r0.isErrored() == false) goto L6;
    L14:
        PersistedInstallationEntry r4 = registerFidWithServer(r0);     // Catch: FirebaseInstallationsException -> L27
    L15:
        insertOrUpdatePrefs(r4);
        updateFidListener(r0, r4);
        if (r4.isRegistered() == false) goto L19;
        updateCacheFid(r4.getFirebaseInstallationId());
    L19:
        if (r4.isErrored() == false) goto L23;
        Exception r5 = new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG);
    L21:
        triggerOnException(r5);
        return;
    L23:
        if (r4.isNotGenerated() == false) goto L25;
        r5 = new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request.");
        goto L21
    L25:
        triggerOnStateReached(r4);
        return;
    L6:
        if (r0.isUnregistered() == true) goto L14;
        if (r3 == false) goto L10;
    L13:
        r4 = fetchAuthTokenFromServer(r0);     // Catch: FirebaseInstallationsException -> L27
        goto L15
    L10:
        if (this.utils.isAuthTokenExpired(r0) == true) goto L13;
    }

    private final void doRegistrationOrRefresh(final boolean r3) {
        PersistedInstallationEntry r0 = getPrefsWithGeneratedIdMultiProcessSafe();
        if (r3 == false) goto L5;
        r0 = r0.withClearedAuthToken();
    L5:
        triggerOnStateReached(r0);
        this.networkExecutor.execute(new a(this, r3));
    }

    public static /* synthetic */ Void e(FirebaseInstallations r0) {
        return r0.deleteFirebaseInstallationId();
    }

    private PersistedInstallationEntry fetchAuthTokenFromServer(@NonNull PersistedInstallationEntry r7) throws FirebaseInstallationsException {
        TokenResult r0 = this.serviceClient.generateAuthToken(getApiKey(), r7.getFirebaseInstallationId(), getProjectIdentifier(), r7.getRefreshToken());
        int r1 = AnonymousClass3.$SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode[r0.getResponseCode().ordinal()];
        if (r1 == 1) goto L15;
        if (r1 == 2) goto L13;
        if (r1 != 3) goto L11;
        updateCacheFid(null);
        return r7.withNoGeneratedFid();
    L11:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    L13:
        return r7.withFisError("BAD CONFIG");
    L15:
        return r7.withAuthToken(r0.getToken(), r0.getTokenExpirationTimestamp(), this.utils.currentTimeInSecs());
    }

    private synchronized String getCacheFid() {
        monitor-enter(this);
        String r0 = this.cachedFid;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private IidStore getIidStore() {
        return this.iidStore.get();
    }

    @NonNull
    public static FirebaseInstallations getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    public static FirebaseInstallations getInstance(@NonNull FirebaseApp r2) {
        if (r2 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "Null is not a valid value of FirebaseApp.");
        return (FirebaseInstallations) r2.get(FirebaseInstallationsApi.class);
    L4:
        r0 = false;
        goto L5
    }

    private PersistedInstallationEntry getMultiProcessSafePrefs() {
        Object r0 = lockGenerateFid;
        monitor-enter(r0);
        CrossProcessLock r1 = CrossProcessLock.acquire(this.firebaseApp.getApplicationContext(), "generatefid.lock");     // Catch: Throwable -> L14
        PersistedInstallationEntry r2 = this.persistedInstallation.readPersistedInstallationEntryValue();     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r1.releaseAndClose();     // Catch: Throwable -> L14
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L10:
        th = move-exception;
        if (r1 == null) goto L13;
        r1.releaseAndClose();     // Catch: Throwable -> L14
    L13:
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private PersistedInstallationEntry getPrefsWithGeneratedIdMultiProcessSafe() {
        Object r0 = lockGenerateFid;
        monitor-enter(r0);
        CrossProcessLock r1 = CrossProcessLock.acquire(this.firebaseApp.getApplicationContext(), "generatefid.lock");     // Catch: Throwable -> L16
        PersistedInstallationEntry r2 = this.persistedInstallation.readPersistedInstallationEntryValue();     // Catch: Throwable -> L12
        if (r2.isNotGenerated() == false) goto L8;
        String r3 = readExistingIidOrCreateFid(r2);     // Catch: Throwable -> L12
        r2 = this.persistedInstallation.insertOrUpdatePersistedInstallationEntry(r2.withUnregisteredFid(r3));     // Catch: Throwable -> L12
    L8:
        if (r1 == null) goto L10;
        r1.releaseAndClose();     // Catch: Throwable -> L16
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L12:
        th = move-exception;
        if (r1 == null) goto L15;
        r1.releaseAndClose();     // Catch: Throwable -> L16
    L15:
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    private void insertOrUpdatePrefs(PersistedInstallationEntry r4) {
        Object r0 = lockGenerateFid;
        monitor-enter(r0);
        CrossProcessLock r1 = CrossProcessLock.acquire(this.firebaseApp.getApplicationContext(), "generatefid.lock");     // Catch: Throwable -> L14
        this.persistedInstallation.insertOrUpdatePersistedInstallationEntry(r4);     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r1.releaseAndClose();     // Catch: Throwable -> L14
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        th = move-exception;
        if (r1 == null) goto L13;
        r1.releaseAndClose();     // Catch: Throwable -> L14
    L13:
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$doRegistrationOrRefresh$3(boolean r1) {
        doNetworkCallIfNecessary(r1);
    }

    private /* synthetic */ void lambda$getId$1() {
        doRegistrationOrRefresh(false);
    }

    private /* synthetic */ void lambda$getToken$2(boolean r1) {
        doRegistrationOrRefresh(r1);
    }

    private static /* synthetic */ IidStore lambda$new$0(FirebaseApp r1) {
        return new IidStore(r1);
    }

    private void preConditionChecks() {
        Preconditions.checkNotEmpty(getApplicationId(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(getProjectIdentifier(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(getApiKey(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.isValidAppIdFormat(getApplicationId()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.isValidApiKeyFormat(getApiKey()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String readExistingIidOrCreateFid(PersistedInstallationEntry r3) {
        if (this.firebaseApp.getName().equals("CHIME_ANDROID_SDK") == true) goto L7;
        if (this.firebaseApp.isDefaultApp() == true) goto L7;
    L9:
        return this.fidGenerator.createRandomFid();
    L7:
        if (r3.shouldAttemptMigration() == false) goto L9;
        String r4 = getIidStore().readIid();
        if (TextUtils.isEmpty(r4) == true) goto L13;
        return r4;
    L13:
        return this.fidGenerator.createRandomFid();
    }

    private PersistedInstallationEntry registerFidWithServer(PersistedInstallationEntry r11) throws FirebaseInstallationsException {
        if (r11.getFirebaseInstallationId() != null) goto L5;
    L7:
        String r0 = null;
    L8:
        FirebaseInstallationServiceClient r1 = this.serviceClient;
        String r2 = getApiKey();
        String r3 = r11.getFirebaseInstallationId();
        String r4 = getProjectIdentifier();
        String r5 = getApplicationId();
        InstallationResponse r6 = r1.createFirebaseInstallation(r2, r3, r4, r5, r0);
        int r7 = AnonymousClass3.$SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode[r6.getResponseCode().ordinal()];
        if (r7 == 1) goto L17;
        if (r7 != 2) goto L15;
        return r11.withFisError("BAD CONFIG");
    L15:
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    L17:
        return r11.withRegisteredFid(r6.getFid(), r6.getRefreshToken(), this.utils.currentTimeInSecs(), r6.getAuthToken().getToken(), r6.getAuthToken().getTokenExpirationTimestamp());
    L5:
        if (r11.getFirebaseInstallationId().length() != 11) goto L7;
        r0 = getIidStore().readToken();
        goto L8
    }

    private void triggerOnException(Exception r4) {
        Object r0 = this.lock;
        monitor-enter(r0);
        Iterator<StateListener> r1 = this.listeners.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().onException(r4) == false) goto L6;
        r1.remove();     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void triggerOnStateReached(PersistedInstallationEntry r4) {
        Object r0 = this.lock;
        monitor-enter(r0);
        Iterator<StateListener> r1 = this.listeners.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().onStateReached(r4) == false) goto L6;
        r1.remove();     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private synchronized void updateCacheFid(String r1) {
        monitor-enter(this);
        this.cachedFid = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void updateFidListener(PersistedInstallationEntry r3, PersistedInstallationEntry r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.fidListeners.size() != 0) goto L6;
    L12:
        monitor-exit(this);
        return;
    L6:
        if (TextUtils.equals(r3.getFirebaseInstallationId(), r4.getFirebaseInstallationId()) == true) goto L12;
        Iterator<FidListener> r5 = this.fidListeners.iterator();     // Catch: Throwable -> L14
    L9:
        if (r5.hasNext() == false) goto L12;
        r5.next().onFidChanged(r4.getFirebaseInstallationId());     // Catch: Throwable -> L14
        goto L9
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<Void> delete() {
        return Tasks.call(this.backgroundExecutor, new b(this));
    }

    @Nullable
    String getApiKey() {
        return this.firebaseApp.getOptions().getApiKey();
    }

    @VisibleForTesting
    String getApplicationId() {
        return this.firebaseApp.getOptions().getApplicationId();
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<String> getId() {
        preConditionChecks();
        String r0 = getCacheFid();
        if (r0 != null) goto L5;
        Task<String> r1 = addGetIdListener();
        this.backgroundExecutor.execute(new d(this));
        return r1;
    L5:
        return Tasks.forResult(r0);
    }

    @VisibleForTesting
    String getName() {
        return this.firebaseApp.getName();
    }

    @Nullable
    String getProjectIdentifier() {
        return this.firebaseApp.getOptions().getProjectId();
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<InstallationTokenResult> getToken(final boolean r4) {
        preConditionChecks();
        Task<InstallationTokenResult> r0 = addGetAuthTokenListener();
        this.backgroundExecutor.execute(new c(this, r4));
        return r0;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public synchronized FidListenerHandle registerFidListener(@NonNull final FidListener r2) {
        monitor-enter(this);
        this.fidListeners.add(r2);     // Catch: Throwable -> L6
        FidListenerHandle r0 = new AnonymousClass2(this, r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
