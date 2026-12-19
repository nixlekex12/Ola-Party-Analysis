package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.l1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements androidx.core.app.b.e, androidx.core.app.b.g {
    boolean mCreated;
    final androidx.lifecycle.o mFragmentLifecycleRegistry;
    final f mFragments;
    boolean mResumed;
    boolean mStopped;

    class a implements SavedStateRegistry.b {
        final /* synthetic */ FragmentActivity a;

        a(FragmentActivity r1) {
            this.a = r1;
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @NonNull
        public Bundle a() {
            Bundle r0 = new Bundle();
            this.a.markFragmentsCreated();
            this.a.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_STOP);
            Parcelable r1 = this.a.mFragments.x();
            if (r1 == null) goto L5;
            r0.putParcelable("android:support:fragments", r1);
        L5:
            return r0;
        }
    }

    class b implements androidx.activity.contextaware.b {
        final /* synthetic */ FragmentActivity a;

        b(FragmentActivity r1) {
            this.a = r1;
        }

        @Override // androidx.activity.contextaware.b
        public void a(@NonNull Context r2) {
            this.a.mFragments.a(null);
            Bundle r3 = this.a.getSavedStateRegistry().a("android:support:fragments");
            if (r3 == null) goto L6;
            Parcelable r4 = r3.getParcelable("android:support:fragments");
            this.a.mFragments.w(r4);
            return;
        }
    }

    class c extends h<FragmentActivity> implements i0, androidx.activity.c, androidx.activity.result.c, n {
        final /* synthetic */ FragmentActivity g;

        public c(FragmentActivity r1) {
            this.g = r1;
            super(r1);
        }

        @Override // androidx.fragment.app.n
        public void a(@NonNull FragmentManager r1, @NonNull Fragment r2) {
            this.g.onAttachFragment(r2);
        }

        @Override // androidx.fragment.app.h, androidx.fragment.app.e
        @Nullable
        public View c(int r2) {
            return this.g.findViewById(r2);
        }

        @Override // androidx.fragment.app.h, androidx.fragment.app.e
        public boolean d() {
            Window r0 = this.g.getWindow();
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.peekDecorView() == null) goto L7;
            return true;
        }

        @Override // androidx.fragment.app.h
        public void g(@NonNull String r2, @Nullable FileDescriptor r3, @NonNull PrintWriter r4, @Nullable String[] r5) {
            this.g.dump(r2, r3, r4, r5);
        }

        @Override // androidx.activity.result.c
        @NonNull
        public ActivityResultRegistry getActivityResultRegistry() {
            return this.g.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.n
        @NonNull
        public Lifecycle getLifecycle() {
            return this.g.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.c
        @NonNull
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return this.g.getOnBackPressedDispatcher();
        }

        @Override // androidx.lifecycle.i0
        @NonNull
        public h0 getViewModelStore() {
            return this.g.getViewModelStore();
        }

        @Override // androidx.fragment.app.h
        public /* bridge */ /* synthetic */ FragmentActivity h() {
            return p();
        }

        @Override // androidx.fragment.app.h
        @NonNull
        public LayoutInflater i() {
            return this.g.getLayoutInflater().cloneInContext(this.g);
        }

        @Override // androidx.fragment.app.h
        public boolean k(@NonNull Fragment r1) {
            return !this.g.isFinishing();
        }

        @Override // androidx.fragment.app.h
        public boolean l(@NonNull String r2) {
            return androidx.core.app.b.j(this.g, r2);
        }

        @Override // androidx.fragment.app.h
        public void o() {
            this.g.supportInvalidateOptionsMenu();
        }

        public FragmentActivity p() {
            return this.g;
        }
    }

    public FragmentActivity() {
        this.mFragments = f.b(new c(this));
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.o(this);
        this.mStopped = true;
        init();
    }

    @ContentView
    public FragmentActivity(@LayoutRes int r1) {
        super(r1);
        this.mFragments = f.b(new c(this));
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.o(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().d("android:support:fragments", new a(this));
        addOnContextAvailableListener(new b(this));
    }

    private static boolean markState(FragmentManager r5, Lifecycle.State r6) {
        Iterator<Fragment> r7 = r5.getFragments().iterator();
        boolean r0 = false;
    L4:
        if (r7.hasNext() == false) goto L19;
        Fragment r1 = r7.next();
        if (r1 == null) goto L4;
        if (r1.getHost() == null) goto L11;
        r0 = r0 | markState(r1.getChildFragmentManager(), r6);
    L11:
        w r2 = r1.mViewLifecycleOwner;
        if (r2 == null) goto L17;
        if (r2.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L17;
        r1.mViewLifecycleOwner.f(r6);
        r0 = true;
    L17:
        if (r1.mLifecycleRegistry.b().isAtLeast(Lifecycle.State.STARTED) == false) goto L4;
        r1.mLifecycleRegistry.o(r6);
        r0 = true;
        goto L4
    L19:
        return r0;
    }

    @Nullable
    final View dispatchFragmentsOnCreateView(@Nullable View r2, @NonNull String r3, @NonNull Context r4, @NonNull AttributeSet r5) {
        return this.mFragments.v(r2, r3, r4, r5);
    }

    @Override // android.app.Activity
    public void dump(@NonNull String r3, @Nullable FileDescriptor r4, @NonNull PrintWriter r5, @Nullable String[] r6) {
        super.dump(r3, r4, r5, r6);
        r5.print(r3);
        r5.print("Local FragmentActivity ");
        r5.print(Integer.toHexString(System.identityHashCode(this)));
        r5.println(" State:");
        String r0 = r3 + "  ";
        r5.print(r0);
        r5.print("mCreated=");
        r5.print(this.mCreated);
        r5.print(" mResumed=");
        r5.print(this.mResumed);
        r5.print(" mStopped=");
        r5.print(this.mStopped);
        if (getApplication() == null) goto L5;
        androidx.loader.app.a.c(this).b(r0, r4, r5, r6);
    L5:
        this.mFragments.t().dump(r3, r4, r5, r6);
    }

    @NonNull
    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.t();
    }

    @NonNull
    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.c(this);
    }

    void markFragmentsCreated() {
    L3:
        if (markState(getSupportFragmentManager(), Lifecycle.State.CREATED) == true) goto L3;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        this.mFragments.u();
        super.onActivityResult(r2, r3, r4);
    }

    @MainThread
    @Deprecated
    public void onAttachFragment(@NonNull Fragment r1) {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r2) {
        this.mFragments.u();
        super.onConfigurationChanged(r2);
        this.mFragments.d(r2);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_CREATE);
        this.mFragments.f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int r3, @NonNull Menu r4) {
        if (r3 != 0) goto L6;
        return super.onCreatePanelMenu(r3, r4) | this.mFragments.g(r4, getMenuInflater());
    L6:
        return super.onCreatePanelMenu(r3, r4);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View r2, @NonNull String r3, @NonNull Context r4, @NonNull AttributeSet r5) {
        View r0 = dispatchFragmentsOnCreateView(r2, r3, r4, r5);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return super.onCreateView(r2, r3, r4, r5);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    @Nullable
    public View onCreateView(@NonNull String r2, @NonNull Context r3, @NonNull AttributeSet r4) {
        View r0 = dispatchFragmentsOnCreateView(null, r2, r3, r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return super.onCreateView(r2, r3, r4);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.h();
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int r2, @NonNull MenuItem r3) {
        if (super.onMenuItemSelected(r2, r3) == false) goto L6;
        return true;
    L6:
        if (r2 == 0) goto L14;
        if (r2 == 6) goto L12;
        return false;
    L12:
        return this.mFragments.e(r3);
    L14:
        return this.mFragments.k(r3);
    }

    @Override // android.app.Activity
    @CallSuper
    public void onMultiWindowModeChanged(boolean r2) {
        this.mFragments.j(r2);
    }

    @Override // android.app.Activity
    @CallSuper
    protected void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent r2) {
        this.mFragments.u();
        super.onNewIntent(r2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r2, @NonNull Menu r3) {
        if (r2 != 0) goto L4;
        this.mFragments.l(r3);
    L4:
        super.onPanelClosed(r2, r3);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.m();
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    @CallSuper
    public void onPictureInPictureModeChanged(boolean r2) {
        this.mFragments.n(r2);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @RestrictTo
    @Deprecated
    protected boolean onPrepareOptionsPanel(@Nullable View r2, @NonNull Menu r3) {
        return super.onPreparePanel(0, r2, r3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int r1, @Nullable View r2, @NonNull Menu r3) {
        if (r1 != 0) goto L6;
        return onPrepareOptionsPanel(r2, r3) | this.mFragments.o(r3);
    L6:
        return super.onPreparePanel(r1, r2, r3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @CallSuper
    public void onRequestPermissionsResult(int r2, @NonNull String[] r3, @NonNull int[] r4) {
        this.mFragments.u();
        super.onRequestPermissionsResult(r2, r3, r4);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.u();
        super.onResume();
        this.mResumed = true;
        this.mFragments.s();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_RESUME);
        this.mFragments.p();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.u();
        super.onStart();
        this.mStopped = false;
        if (this.mCreated == true) goto L5;
        this.mCreated = true;
        this.mFragments.c();
    L5:
        this.mFragments.s();
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_START);
        this.mFragments.q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.u();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.r();
        this.mFragmentLifecycleRegistry.h(Lifecycle.Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(@Nullable l1 r1) {
        androidx.core.app.b.h(this, r1);
    }

    public void setExitSharedElementCallback(@Nullable l1 r1) {
        androidx.core.app.b.i(this, r1);
    }

    public void startActivityFromFragment(@NonNull Fragment r2, @SuppressLint({"UnknownNullness"}) Intent r3, int r4) {
        startActivityFromFragment(r2, r3, r4, null);
    }

    public void startActivityFromFragment(@NonNull Fragment r2, @SuppressLint({"UnknownNullness"}) Intent r3, int r4, @Nullable Bundle r5) {
        if (r4 != (-1)) goto L6;
        androidx.core.app.b.k(this, r3, -1, r5);
        return;
    L6:
        r2.startActivityForResult(r3, r4, r5);
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment r10, @SuppressLint({"UnknownNullness"}) IntentSender r11, int r12, @Nullable Intent r13, int r14, int r15, int r16, @Nullable Bundle r17) throws IntentSender.SendIntentException {
        if (r12 != (-1)) goto L6;
        androidx.core.app.b.l(this, r11, r12, r13, r14, r15, r16, r17);
        return;
    L6:
        r10.startIntentSenderForResult(r11, r12, r13, r14, r15, r16, r17);
    }

    public void supportFinishAfterTransition() {
        androidx.core.app.b.c(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        androidx.core.app.b.e(this);
    }

    public void supportStartPostponedEnterTransition() {
        androidx.core.app.b.m(this);
    }

    @Override // androidx.core.app.b.g
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int r1) {
    }
}
