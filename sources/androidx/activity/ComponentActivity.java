package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.f;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import androidx.savedstate.SavedStateRegistry;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements i0, i, androidx.savedstate.b, androidx.activity.c, androidx.activity.result.c {
    private final ActivityResultRegistry mActivityResultRegistry;

    @LayoutRes
    private int mContentLayoutId;
    final androidx.activity.contextaware.a mContextAwareHelper;
    private f0.b mDefaultFactory;
    private final o mLifecycleRegistry;
    private final AtomicInteger mNextLocalRequestCode;
    private final OnBackPressedDispatcher mOnBackPressedDispatcher;
    final androidx.savedstate.a mSavedStateRegistryController;
    private h0 mViewModelStore;

    class a implements Runnable {
        final /* synthetic */ ComponentActivity a;

        a(ComponentActivity r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.access$001(this.a);     // Catch: IllegalStateException -> L4
            return;
        L4:
            e = move-exception;
            if (TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState") == false) goto L8;
            return;
        L8:
            throw e;
        }
    }

    class b extends ActivityResultRegistry {
        final /* synthetic */ ComponentActivity i;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ androidx.activity.result.contract.a.C0020a b;
            final /* synthetic */ b c;

            a(b r1, int r2, androidx.activity.result.contract.a.C0020a r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.c(this.a, this.b.a());
            }
        }

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$b$b, reason: collision with other inner class name */
        class RunnableC0019b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ IntentSender.SendIntentException b;
            final /* synthetic */ b c;

            RunnableC0019b(b r1, int r2, IntentSender.SendIntentException r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b(this.a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.b));
            }
        }

        b(ComponentActivity r1) {
            this.i = r1;
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        public <I, O> void f(int r9, @NonNull androidx.activity.result.contract.a<I, O> r10, I r11, @Nullable f r12) {
            ComponentActivity r0 = this.i;
            androidx.activity.result.contract.a.C0020a<O> r1 = r10.b(r0, r11);
            if (r1 == null) goto L6;
            new Handler(Looper.getMainLooper()).post(new a(this, r9, r1));
            return;
        L6:
            Intent r13 = r10.a(r0, r11);
            Bundle r14 = null;
            if (r13.getExtras() == null) goto L12;
            if (r13.getExtras().getClassLoader() != null) goto L12;
            r13.setExtrasClassLoader(r0.getClassLoader());
        L12:
            if (r13.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE") == false) goto L14;
            r14 = r13.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            r13.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        L16:
            Bundle r7 = r14;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(r13.getAction()) == false) goto L23;
            String[] r15 = r13.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (r15 != null) goto L21;
            r15 = new String[0];
        L21:
            androidx.core.app.b.g(r0, r15, r9);
            return;
        L23:
            if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(r13.getAction()) == false) goto L29;
            IntentSenderRequest r16 = (IntentSenderRequest) r13.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            androidx.core.app.b.l(r0, r16.getIntentSender(), r9, r16.getFillInIntent(), r16.getFlagsMask(), r16.getFlagsValues(), 0, r7);     // Catch: IntentSender.SendIntentException -> L27
            return;
        L27:
            e = move-exception;
            new Handler(Looper.getMainLooper()).post(new RunnableC0019b(this, r9, e));
            return;
        L29:
            androidx.core.app.b.k(r0, r13, r9, r7);
            return;
        L14:
            if (r12 == null) goto L16;
            r14 = r12.b();
            goto L16
        }
    }

    class c implements SavedStateRegistry.b {
        final /* synthetic */ ComponentActivity a;

        c(ComponentActivity r1) {
            this.a = r1;
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @NonNull
        @SuppressLint({"SyntheticAccessor"})
        public Bundle a() {
            Bundle r0 = new Bundle();
            ComponentActivity.access$100(this.a).h(r0);
            return r0;
        }
    }

    class d implements androidx.activity.contextaware.b {
        final /* synthetic */ ComponentActivity a;

        d(ComponentActivity r1) {
            this.a = r1;
        }

        @Override // androidx.activity.contextaware.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(@NonNull Context r2) {
            Bundle r3 = this.a.getSavedStateRegistry().a("android:support:activity-result");
            if (r3 == null) goto L6;
            ComponentActivity.access$100(this.a).g(r3);
            return;
        }
    }

    static final class e {
        Object a;
        h0 b;

        e() {
        }
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new androidx.activity.contextaware.a();
        this.mLifecycleRegistry = new o(this);
        this.mSavedStateRegistryController = androidx.savedstate.a.a(this);
        this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new a(this));
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new b(this);
        if (getLifecycle() == null) goto L10;
        int r0 = Build.VERSION.SDK_INT;
        getLifecycle().a(new AnonymousClass3(this));
        getLifecycle().a(new AnonymousClass4(this));
        getLifecycle().a(new AnonymousClass5(this));
        if (r0 > 23) goto L7;
        getLifecycle().a(new ImmLeaksCleaner(this));
    L7:
        getSavedStateRegistry().d("android:support:activity-result", new c(this));
        addOnContextAvailableListener(new d(this));
        return;
    L10:
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @ContentView
    public ComponentActivity(@LayoutRes int r1) {
        this();
        this.mContentLayoutId = r1;
    }

    static /* synthetic */ void access$001(ComponentActivity r0) {
        super.onBackPressed();
    }

    static /* synthetic */ ActivityResultRegistry access$100(ComponentActivity r0) {
        return r0.mActivityResultRegistry;
    }

    private void initViewTreeOwners() {
        j0.a(getWindow().getDecorView(), this);
        k0.a(getWindow().getDecorView(), this);
        androidx.savedstate.c.a(getWindow().getDecorView(), this);
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View r1, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams r2) {
        initViewTreeOwners();
        super.addContentView(r1, r2);
    }

    public final void addOnContextAvailableListener(@NonNull androidx.activity.contextaware.b r2) {
        this.mContextAwareHelper.a(r2);
    }

    void ensureViewModelStore() {
        if (this.mViewModelStore != null) goto L11;
        e r0 = (e) getLastNonConfigurationInstance();
        if (r0 == null) goto L8;
        this.mViewModelStore = r0.b;
    L8:
        if (this.mViewModelStore != null) goto L12;
        this.mViewModelStore = new h0();
        return;
    L12:
        return;
    }

    @Override // androidx.activity.result.c
    @NonNull
    public final ActivityResultRegistry getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.lifecycle.i
    @NonNull
    public f0.b getDefaultViewModelProviderFactory() {
        if (getApplication() == null) goto L14;
        if (this.mDefaultFactory != null) goto L12;
        Application r1 = getApplication();
        if (getIntent() == null) goto L9;
        Bundle r2 = getIntent().getExtras();
    L10:
        this.mDefaultFactory = new a0(r1, this, r2);
        goto L12
    L9:
        r2 = null;
    L12:
        return this.mDefaultFactory;
    L14:
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Nullable
    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        e r0 = (e) getLastNonConfigurationInstance();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.activity.c
    @NonNull
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // androidx.savedstate.b
    @NonNull
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b();
    }

    @Override // androidx.lifecycle.i0
    @NonNull
    public h0 getViewModelStore() {
        if (getApplication() == null) goto L7;
        ensureViewModelStore();
        return this.mViewModelStore;
    L7:
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    @CallSuper
    @Deprecated
    protected void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        if (this.mActivityResultRegistry.b(r2, r3, r4) == true) goto L6;
        super.onActivityResult(r2, r3, r4);
        return;
    }

    @Override // android.app.Activity
    @MainThread
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.c();
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r2) {
        this.mSavedStateRegistryController.c(r2);
        this.mContextAwareHelper.c(this);
        super.onCreate(r2);
        y.g(this);
        int r3 = this.mContentLayoutId;
        if (r3 == 0) goto L6;
        setContentView(r3);
        return;
    }

    @Override // android.app.Activity
    @CallSuper
    @Deprecated
    public void onRequestPermissionsResult(int r4, @NonNull String[] r5, @NonNull int[] r6) {
        if (this.mActivityResultRegistry.b(r4, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", r5).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", r6)) == false) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 23) goto L9;
        super.onRequestPermissionsResult(r4, r5, r6);
        return;
    }

    @Nullable
    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    @Nullable
    public final Object onRetainNonConfigurationInstance() {
        Object r0 = onRetainCustomNonConfigurationInstance();
        h0 r1 = this.mViewModelStore;
        if (r1 != null) goto L7;
        e r2 = (e) getLastNonConfigurationInstance();
        if (r2 == null) goto L7;
        r1 = r2.b;
    L7:
        if (r1 != null) goto L11;
        if (r0 != null) goto L11;
        return null;
    L11:
        e r3 = new e();
        r3.a = r0;
        r3.b = r1;
        return r3;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onSaveInstanceState(@NonNull Bundle r3) {
        Lifecycle r0 = getLifecycle();
        if ((r0 instanceof o) == false) goto L5;
        ((o) r0).o(Lifecycle.State.CREATED);
    L5:
        super.onSaveInstanceState(r3);
        this.mSavedStateRegistryController.d(r3);
    }

    @Nullable
    public Context peekAvailableContext() {
        return this.mContextAwareHelper.d();
    }

    @NonNull
    public final <I, O> androidx.activity.result.b<I> registerForActivityResult(@NonNull androidx.activity.result.contract.a<I, O> r3, @NonNull ActivityResultRegistry r4, @NonNull androidx.activity.result.a<O> r5) {
        return r4.j("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, r3, r5);
    }

    @NonNull
    public final <I, O> androidx.activity.result.b<I> registerForActivityResult(@NonNull androidx.activity.result.contract.a<I, O> r2, @NonNull androidx.activity.result.a<O> r3) {
        return registerForActivityResult(r2, this.mActivityResultRegistry, r3);
    }

    public final void removeOnContextAvailableListener(@NonNull androidx.activity.contextaware.b r2) {
        this.mContextAwareHelper.e(r2);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
    L8:
        th = move-exception;
        androidx.tracing.b.b();
        throw th;
    L3:
        if (androidx.tracing.b.d() == false) goto L5;
        androidx.tracing.b.a("reportFullyDrawn() for " + getComponentName());     // Catch: Throwable -> L8
    L5:
        super.reportFullyDrawn();     // Catch: Throwable -> L8
        androidx.tracing.b.b();
    }

    @Override // android.app.Activity
    public void setContentView(@LayoutRes int r1) {
        initViewTreeOwners();
        super.setContentView(r1);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View r1) {
        initViewTreeOwners();
        super.setContentView(r1);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View r1, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams r2) {
        initViewTreeOwners();
        super.setContentView(r1, r2);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent r1, int r2) {
        super.startActivityForResult(r1, r2);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent r1, int r2, @Nullable Bundle r3) {
        super.startActivityForResult(r1, r2, r3);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender r1, int r2, @Nullable Intent r3, int r4, int r5, int r6) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(r1, r2, r3, r4, r5, r6);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender r1, int r2, @Nullable Intent r3, int r4, int r5, int r6, @Nullable Bundle r7) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(r1, r2, r3, r4, r5, r6, r7);
    }
}
