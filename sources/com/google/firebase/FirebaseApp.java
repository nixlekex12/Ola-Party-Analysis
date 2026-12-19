package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.q;
import com.facebook.internal.u;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.events.Publisher;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.DataCollectionConfigStorage;
import com.google.firebase.provider.FirebaseInitProvider;
import com.google.firebase.tracing.ComponentMonitor;
import com.google.firebase.tracing.FirebaseTrace;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseApp {

    @GuardedBy
    static final Map<String, FirebaseApp> INSTANCES = null;
    private static final Object LOCK = null;
    private final Context applicationContext;
    private final AtomicBoolean automaticResourceManagementEnabled;
    private final List<BackgroundStateChangeListener> backgroundStateChangeListeners;
    private final ComponentRuntime componentRuntime;
    private final Lazy<DataCollectionConfigStorage> dataCollectionConfigStorage;
    private final Provider<DefaultHeartBeatController> defaultHeartBeatController;
    private final AtomicBoolean deleted;
    private final List<FirebaseAppLifecycleListener> lifecycleListeners;
    private final String name;
    private final FirebaseOptions options;

    @KeepForSdk
    public interface BackgroundStateChangeListener {
        @KeepForSdk
        void onBackgroundStateChanged(boolean r1);
    }

    @TargetApi(14)
    private static class GlobalBackgroundStateListener implements BackgroundDetector.BackgroundStateChangeListener {
        private static AtomicReference<GlobalBackgroundStateListener> INSTANCE;

        static {
            INSTANCE = new AtomicReference();
        }

        private GlobalBackgroundStateListener() {
        }

        static /* synthetic */ void access$000(Context r0) {
            ensureBackgroundStateListenerRegistered(r0);
        }

        private static void ensureBackgroundStateListenerRegistered(Context r3) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() == true) goto L5;
            return;
        L5:
            if ((r3.getApplicationContext() instanceof Application) == false) goto L16;
            Application r4 = (Application) r3.getApplicationContext();
            if (INSTANCE.get() != null) goto L14;
            GlobalBackgroundStateListener r0 = new GlobalBackgroundStateListener();
            if (u.a(INSTANCE, null, r0) == false) goto L15;
            BackgroundDetector.initialize(r4);
            BackgroundDetector.getInstance().addListener(r0);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean r5) {
            Object r0 = FirebaseApp.access$200();
            monitor-enter(r0);
            Iterator r1 = new ArrayList(FirebaseApp.INSTANCES.values()).iterator();     // Catch: Throwable -> L12
        L6:
            if (r1.hasNext() == false) goto L10;
            FirebaseApp r2 = (FirebaseApp) r1.next();     // Catch: Throwable -> L12
            if (FirebaseApp.access$400(r2).get() == false) goto L6;
            FirebaseApp.access$500(r2, r5);     // Catch: Throwable -> L12
            goto L6
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            throw th;
        }
    }

    @TargetApi(24)
    private static class UserUnlockReceiver extends BroadcastReceiver {
        private static AtomicReference<UserUnlockReceiver> INSTANCE;
        private final Context applicationContext;

        static {
            INSTANCE = new AtomicReference();
        }

        public UserUnlockReceiver(Context r1) {
            this.applicationContext = r1;
        }

        static /* synthetic */ void access$100(Context r0) {
            ensureReceiverRegistered(r0);
        }

        private static void ensureReceiverRegistered(Context r3) {
            if (INSTANCE.get() != null) goto L8;
            UserUnlockReceiver r0 = new UserUnlockReceiver(r3);
            if (u.a(INSTANCE, null, r0) == false) goto L9;
            r3.registerReceiver(r0, new IntentFilter("android.intent.action.USER_UNLOCKED"));
            return;
        L9:
            return;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            Object r4 = FirebaseApp.access$200();
            monitor-enter(r4);
            Iterator<FirebaseApp> r5 = FirebaseApp.INSTANCES.values().iterator();     // Catch: Throwable -> L11
        L6:
            if (r5.hasNext() == false) goto L8;
            FirebaseApp.access$300(r5.next());     // Catch: Throwable -> L11
            goto L6
        L8:
            monitor-exit(r4);     // Catch: Throwable -> L11
            unregister();
            return;
        L11:
            th = move-exception;
            throw th;
        }

        public void unregister() {
            this.applicationContext.unregisterReceiver(this);
        }
    }

    static {
        LOCK = new Object();
        INSTANCES = new androidx.collection.a();
    }

    protected FirebaseApp(final Context r5, String r6, FirebaseOptions r7) {
        this.automaticResourceManagementEnabled = new AtomicBoolean(false);
        this.deleted = new AtomicBoolean();
        this.backgroundStateChangeListeners = new CopyOnWriteArrayList();
        this.lifecycleListeners = new CopyOnWriteArrayList();
        this.applicationContext = (Context) Preconditions.checkNotNull(r5);
        this.name = Preconditions.checkNotEmpty(r6);
        this.options = (FirebaseOptions) Preconditions.checkNotNull(r7);
        StartupTime r8 = FirebaseInitProvider.getStartupTime();
        FirebaseTrace.pushTrace("Firebase");
        FirebaseTrace.pushTrace("ComponentDiscovery");
        List<Provider<ComponentRegistrar>> r0 = ComponentDiscovery.forContext(r5, ComponentDiscoveryService.class).discoverLazy();
        FirebaseTrace.popTrace();
        FirebaseTrace.pushTrace("Runtime");
        ComponentRuntime.Builder r9 = ComponentRuntime.builder(UiExecutor.INSTANCE).addLazyComponentRegistrars(r0).addComponentRegistrar(new FirebaseCommonRegistrar()).addComponentRegistrar(new ExecutorsRegistrar()).addComponent(Component.of(r5, Context.class, new Class[0])).addComponent(Component.of(this, FirebaseApp.class, new Class[0])).addComponent(Component.of(r7, FirebaseOptions.class, new Class[0])).setProcessor(new ComponentMonitor());
        if (q.a(r5) == true) goto L5;
    L7:
        ComponentRuntime r10 = r9.build();
        this.componentRuntime = r10;
        FirebaseTrace.popTrace();
        this.dataCollectionConfigStorage = new Lazy(new a(this, r5));
        this.defaultHeartBeatController = r10.getProvider(DefaultHeartBeatController.class);
        addBackgroundStateChangeListener(new b(this));
        FirebaseTrace.popTrace();
        return;
    L5:
        if (FirebaseInitProvider.isCurrentlyInitializing() == false) goto L7;
        r9.addComponent(Component.of(r8, StartupTime.class, new Class[0]));
        goto L7
    }

    public static /* synthetic */ void a(FirebaseApp r0, boolean r1) {
        r0.lambda$new$1(r1);
    }

    static /* synthetic */ Object access$200() {
        return LOCK;
    }

    static /* synthetic */ void access$300(FirebaseApp r0) {
        r0.initializeAllApis();
    }

    static /* synthetic */ AtomicBoolean access$400(FirebaseApp r0) {
        return r0.automaticResourceManagementEnabled;
    }

    static /* synthetic */ void access$500(FirebaseApp r0, boolean r1) {
        r0.notifyBackgroundStateChangeListeners(r1);
    }

    public static /* synthetic */ DataCollectionConfigStorage b(FirebaseApp r0, Context r1) {
        return r0.lambda$new$0(r1);
    }

    private void checkNotDeleted() {
        Preconditions.checkState(!this.deleted.get(), "FirebaseApp was deleted");
    }

    @VisibleForTesting
    public static void clearInstancesForTest() {
        Object r0 = LOCK;
        monitor-enter(r0);
        INSTANCES.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static List<String> getAllAppNames() {
        ArrayList r0 = new ArrayList();
        Object r1 = LOCK;
        monitor-enter(r1);
        Iterator<FirebaseApp> r2 = INSTANCES.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.add(r2.next().getName());     // Catch: Throwable -> L11
        goto L6
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L11
        Collections.sort(r0);
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static List<FirebaseApp> getApps(@NonNull Context r2) {
        Object r3 = LOCK;
        monitor-enter(r3);
        ArrayList r0 = new ArrayList(INSTANCES.values());     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static FirebaseApp getInstance() {
        Object r0 = LOCK;
        monitor-enter(r0);
        FirebaseApp r1 = INSTANCES.get("[DEFAULT]");     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L9:
        throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static FirebaseApp getInstance(@NonNull String r5) {
        Object r0 = LOCK;
        monitor-enter(r0);
        FirebaseApp r1 = INSTANCES.get(normalize(r5));     // Catch: Throwable -> L15
        if (r1 == null) goto L9;
        r1.defaultHeartBeatController.get().registerHeartBeat();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L9:
        List<String> r2 = getAllAppNames();     // Catch: Throwable -> L15
        if (r2.isEmpty() == false) goto L12;
        String r3 = "";
    L14:
        throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", new Object[]{r5, r3}));     // Catch: Throwable -> L15
    L12:
        r3 = "Available app names: " + TextUtils.join(", ", r2);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public static String getPersistenceKey(String r2, FirebaseOptions r3) {
        return Base64Utils.encodeUrlSafeNoPadding(r2.getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(r3.getApplicationId().getBytes(Charset.defaultCharset()));
    }

    private void initializeAllApis() {
        if ((!q.a(this.applicationContext)) == false) goto L5;
        Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + getName());
        UserUnlockReceiver.access$100(this.applicationContext);
        return;
    L5:
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + getName());
        this.componentRuntime.initializeEagerComponents(isDefaultApp());
        this.defaultHeartBeatController.get().registerHeartBeat();
    }

    @Nullable
    public static FirebaseApp initializeApp(@NonNull Context r3) {
        Object r0 = LOCK;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (INSTANCES.containsKey("[DEFAULT]") == false) goto L9;
        FirebaseApp r4 = getInstance();     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r4;
    L9:
        FirebaseOptions r1 = FirebaseOptions.fromResource(r3);     // Catch: Throwable -> L17
        if (r1 != null) goto L14;
        Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return null;
    L14:
        FirebaseApp r5 = initializeApp(r3, r1);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r5;
    }

    @NonNull
    public static FirebaseApp initializeApp(@NonNull Context r1, @NonNull FirebaseOptions r2) {
        return initializeApp(r1, r2, "[DEFAULT]");
    }

    @NonNull
    public static FirebaseApp initializeApp(@NonNull Context r5, @NonNull FirebaseOptions r6, @NonNull String r7) {
        GlobalBackgroundStateListener.access$000(r5);
        String r8 = normalize(r7);
        if (r5.getApplicationContext() == null) goto L6;
        r5 = r5.getApplicationContext();
    L6:
        Object r0 = LOCK;
        monitor-enter(r0);
        Map<String, FirebaseApp> r1 = INSTANCES;     // Catch: Throwable -> L16
        if (r1.containsKey(r8) == true) goto L11;
        boolean r2 = true;
    L12:
        Preconditions.checkState(r2, "FirebaseApp name " + r8 + " already exists!");     // Catch: Throwable -> L16
        Preconditions.checkNotNull(r5, "Application context cannot be null.");     // Catch: Throwable -> L16
        FirebaseApp r3 = new FirebaseApp(r5, r8, r6);     // Catch: Throwable -> L16
        r1.put(r8, r3);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        r3.initializeAllApis();
        return r3;
    L11:
        r2 = false;
    L16:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ DataCollectionConfigStorage lambda$new$0(Context r5) {
        return new DataCollectionConfigStorage(r5, getPersistenceKey(), (Publisher) this.componentRuntime.get(Publisher.class));
    }

    private /* synthetic */ void lambda$new$1(boolean r1) {
        if (r1 == true) goto L5;
        this.defaultHeartBeatController.get().registerHeartBeat();
        return;
    }

    private static String normalize(@NonNull String r0) {
        return r0.trim();
    }

    private void notifyBackgroundStateChangeListeners(boolean r3) {
        Iterator<BackgroundStateChangeListener> r0 = this.backgroundStateChangeListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onBackgroundStateChanged(r3);
        goto L4
    }

    private void notifyOnAppDeleted() {
        Iterator<FirebaseAppLifecycleListener> r0 = this.lifecycleListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onDeleted(this.name, this.options);
        goto L4
    }

    @KeepForSdk
    public void addBackgroundStateChangeListener(BackgroundStateChangeListener r2) {
        checkNotDeleted();
        if (this.automaticResourceManagementEnabled.get() == true) goto L5;
    L7:
        this.backgroundStateChangeListeners.add(r2);
        return;
    L5:
        if (BackgroundDetector.getInstance().isInBackground() == false) goto L7;
        r2.onBackgroundStateChanged(true);
        goto L7
    }

    @KeepForSdk
    public void addLifecycleEventListener(@NonNull FirebaseAppLifecycleListener r2) {
        checkNotDeleted();
        Preconditions.checkNotNull(r2);
        this.lifecycleListeners.add(r2);
    }

    public void delete() {
        if (this.deleted.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        Object r0 = LOCK;
        monitor-enter(r0);
        INSTANCES.remove(this.name);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        notifyOnAppDeleted();
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof FirebaseApp) == true) goto L7;
        return false;
    L7:
        return this.name.equals(((FirebaseApp) r2).getName());
    }

    @KeepForSdk
    public <T> T get(Class<T> r2) {
        checkNotDeleted();
        return (T) this.componentRuntime.get(r2);
    }

    @NonNull
    public Context getApplicationContext() {
        checkNotDeleted();
        return this.applicationContext;
    }

    @NonNull
    public String getName() {
        checkNotDeleted();
        return this.name;
    }

    @NonNull
    public FirebaseOptions getOptions() {
        checkNotDeleted();
        return this.options;
    }

    @KeepForSdk
    public String getPersistenceKey() {
        return Base64Utils.encodeUrlSafeNoPadding(getName().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(getOptions().getApplicationId().getBytes(Charset.defaultCharset()));
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @RestrictTo
    @VisibleForTesting
    void initializeAllComponents() {
        this.componentRuntime.initializeAllComponentsForTests();
    }

    @KeepForSdk
    public boolean isDataCollectionDefaultEnabled() {
        checkNotDeleted();
        return this.dataCollectionConfigStorage.get().isEnabled();
    }

    @KeepForSdk
    @VisibleForTesting
    public boolean isDefaultApp() {
        return "[DEFAULT]".equals(getName());
    }

    @KeepForSdk
    public void removeBackgroundStateChangeListener(BackgroundStateChangeListener r2) {
        checkNotDeleted();
        this.backgroundStateChangeListeners.remove(r2);
    }

    @KeepForSdk
    public void removeLifecycleEventListener(@NonNull FirebaseAppLifecycleListener r2) {
        checkNotDeleted();
        Preconditions.checkNotNull(r2);
        this.lifecycleListeners.remove(r2);
    }

    public void setAutomaticResourceManagementEnabled(boolean r3) {
        checkNotDeleted();
        if (this.automaticResourceManagementEnabled.compareAndSet(!r3, r3) == false) goto L12;
        boolean r0 = BackgroundDetector.getInstance().isInBackground();
        if (r3 == false) goto L9;
        if (r0 == false) goto L9;
        boolean r4 = true;
    L8:
        notifyBackgroundStateChangeListeners(r4);
        return;
    L9:
        if (r3 == true) goto L14;
        if (r0 == false) goto L15;
        r4 = false;
        goto L8
    L15:
        return;
    L14:
        return;
    }

    @KeepForSdk
    public void setDataCollectionDefaultEnabled(Boolean r2) {
        checkNotDeleted();
        this.dataCollectionConfigStorage.get().setEnabled(r2);
    }

    @KeepForSdk
    @Deprecated
    public void setDataCollectionDefaultEnabled(boolean r1) {
        setDataCollectionDefaultEnabled(Boolean.valueOf(r1));
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.name).add("options", this.options).toString();
    }
}
