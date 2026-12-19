package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultRegistry;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import androidx.core.app.l1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.n, i0, androidx.lifecycle.i, androidx.savedstate.b {
    static final Object USE_DEFAULT_TRANSITION = null;
    boolean mAdded;
    i mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    private boolean mCalled;

    @NonNull
    FragmentManager mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;

    @LayoutRes
    private int mContentLayoutId;
    f0.b mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManager mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    androidx.fragment.app.h<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    androidx.lifecycle.o mLifecycleRegistry;
    Lifecycle.State mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<j> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    Runnable mPostponedDurationRunnable;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    androidx.savedstate.a mSavedStateRegistryController;

    @Nullable
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;

    @Nullable
    w mViewLifecycleOwner;
    androidx.lifecycle.t<androidx.lifecycle.n> mViewLifecycleOwnerLiveData;

    @NonNull
    String mWho;

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@NonNull String r1, @Nullable Exception r2) {
            super(r1, r2);
        }
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        final Bundle mState;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState b(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, r3);
            }

            public SavedState[] c(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return b(r1, r2);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
                return c(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState(Bundle r1) {
            this.mState = r1;
        }

        SavedState(@NonNull Parcel r1, @Nullable ClassLoader r2) {
            Bundle r3 = r1.readBundle();
            this.mState = r3;
            if (r2 == null) goto L7;
            if (r3 == null) goto L8;
            r3.setClassLoader(r2);
            return;
        L8:
            return;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r1, int r2) {
            r1.writeBundle(this.mState);
        }
    }

    class a implements Runnable {
        final /* synthetic */ Fragment a;

        a(Fragment r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.startPostponedEnterTransition();
        }
    }

    class b implements Runnable {
        final /* synthetic */ Fragment a;

        b(Fragment r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.callStartTransitionListener(false);
        }
    }

    class c implements Runnable {
        final /* synthetic */ SpecialEffectsController a;
        final /* synthetic */ Fragment b;

        c(Fragment r1, SpecialEffectsController r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g();
        }
    }

    class d extends androidx.fragment.app.e {
        final /* synthetic */ Fragment a;

        d(Fragment r1) {
            this.a = r1;
        }

        @Override // androidx.fragment.app.e
        @Nullable
        public View c(int r3) {
            View r0 = this.a.mView;
            if (r0 == null) goto L7;
            return r0.findViewById(r3);
        L7:
            throw new IllegalStateException("Fragment " + this.a + " does not have a view");
        }

        @Override // androidx.fragment.app.e
        public boolean d() {
            if (this.a.mView == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    class e implements androidx.arch.core.util.a<Void, ActivityResultRegistry> {
        final /* synthetic */ Fragment a;

        e(Fragment r1) {
            this.a = r1;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ ActivityResultRegistry apply(Void r1) {
            return b(r1);
        }

        public ActivityResultRegistry b(Void r3) {
            Fragment r4 = this.a;
            Object r0 = r4.mHost;
            if ((r0 instanceof androidx.activity.result.c) == false) goto L7;
            return ((androidx.activity.result.c) r0).getActivityResultRegistry();
        L7:
            return r4.requireActivity().getActivityResultRegistry();
        }
    }

    class f implements androidx.arch.core.util.a<Void, ActivityResultRegistry> {
        final /* synthetic */ ActivityResultRegistry a;
        final /* synthetic */ Fragment b;

        f(Fragment r1, ActivityResultRegistry r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ ActivityResultRegistry apply(Void r1) {
            return b(r1);
        }

        public ActivityResultRegistry b(Void r1) {
            return this.a;
        }
    }

    class g extends j {
        final /* synthetic */ androidx.arch.core.util.a a;
        final /* synthetic */ AtomicReference b;
        final /* synthetic */ androidx.activity.result.contract.a c;
        final /* synthetic */ androidx.activity.result.a d;
        final /* synthetic */ Fragment e;

        g(Fragment r1, androidx.arch.core.util.a r2, AtomicReference r3, androidx.activity.result.contract.a r4, androidx.activity.result.a r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.j
        void a() {
            String r0 = this.e.generateActivityResultKey();
            ActivityResultRegistry r1 = (ActivityResultRegistry) this.a.apply(null);
            this.b.set(r1.j(r0, this.e, this.c, this.d));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    class h<I> extends androidx.activity.result.b<I> {
        final /* synthetic */ AtomicReference a;
        final /* synthetic */ androidx.activity.result.contract.a b;
        final /* synthetic */ Fragment c;

        h(Fragment r1, AtomicReference r2, androidx.activity.result.contract.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.activity.result.b
        @NonNull
        public androidx.activity.result.contract.a<I, ?> a() {
            return this.b;
        }

        @Override // androidx.activity.result.b
        public void c(I r2, @Nullable androidx.core.app.f r3) {
            androidx.activity.result.b r0 = (androidx.activity.result.b) this.a.get();
            if (r0 == null) goto L7;
            r0.c(r2, r3);
            return;
        L7:
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }

        @Override // androidx.activity.result.b
        public void d() {
            androidx.activity.result.b r0 = (androidx.activity.result.b) this.a.getAndSet(null);
            if (r0 == null) goto L6;
            r0.d();
            return;
        }
    }

    static class i {
        View a;
        Animator b;
        boolean c;
        int d;
        int e;
        int f;
        int g;
        int h;
        ArrayList<String> i;
        ArrayList<String> j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Boolean q;
        Boolean r;
        float s;
        View t;
        boolean u;
        k v;
        boolean w;

        i() {
            Object r0 = Fragment.USE_DEFAULT_TRANSITION;
            this.l = r0;
            this.n = r0;
            this.p = r0;
            this.s = 1.0f;
        }
    }

    private static abstract class j {
        private j() {
        }

        /* synthetic */ j(a r1) {
            this();
        }

        abstract void a();
    }

    interface k {
        void a();

        void b();
    }

    static {
        USE_DEFAULT_TRANSITION = new Object();
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new androidx.fragment.app.k();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new a(this);
        this.mMaxState = Lifecycle.State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new androidx.lifecycle.t();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList();
        initLifecycle();
    }

    @ContentView
    public Fragment(@LayoutRes int r1) {
        this();
        this.mContentLayoutId = r1;
    }

    private i ensureAnimationInfo() {
        if (this.mAnimationInfo != null) goto L6;
        this.mAnimationInfo = new i();
    L6:
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        Lifecycle.State r0 = this.mMaxState;
        if (r0 == Lifecycle.State.INITIALIZED) goto L10;
        if (this.mParentFragment == null) goto L10;
        return Math.min(r0.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    L10:
        return r0.ordinal();
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new androidx.lifecycle.o(this);
        this.mSavedStateRegistryController = androidx.savedstate.a.a(this);
        this.mDefaultFactory = null;
    }

    @NonNull
    @Deprecated
    public static Fragment instantiate(@NonNull Context r1, @NonNull String r2) {
        return instantiate(r1, r2, null);
    }

    @NonNull
    @Deprecated
    public static Fragment instantiate(@NonNull Context r4, @NonNull String r5, @Nullable Bundle r6) {
        Fragment r7 = androidx.fragment.app.g.loadFragmentClass(r4.getClassLoader(), r5).getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: InvocationTargetException -> L7 NoSuchMethodException -> L10 IllegalAccessException -> L13 java.lang.InstantiationException -> L16
        if (r6 == null) goto L6;
        r6.setClassLoader(r7.getClass().getClassLoader());     // Catch: InvocationTargetException -> L7 NoSuchMethodException -> L10 IllegalAccessException -> L13 java.lang.InstantiationException -> L16
        r7.setArguments(r6);     // Catch: InvocationTargetException -> L7 NoSuchMethodException -> L10 IllegalAccessException -> L13 java.lang.InstantiationException -> L16
    L6:
        return r7;
    L13:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate fragment " + r5 + ": make sure class name exists, is public, and has an empty constructor that is public", e);
    L16:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate fragment " + r5 + ": make sure class name exists, is public, and has an empty constructor that is public", e);
    L10:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate fragment " + r5 + ": could not find Fragment constructor", e);
    L7:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate fragment " + r5 + ": calling Fragment constructor caused an exception", e);
    }

    @NonNull
    private <I, O> androidx.activity.result.b<I> prepareCallInternal(@NonNull androidx.activity.result.contract.a<I, O> r9, @NonNull androidx.arch.core.util.a<Void, ActivityResultRegistry> r10, @NonNull androidx.activity.result.a<O> r11) {
        if (this.mState > 1) goto L7;
        AtomicReference r0 = new AtomicReference();
        registerOnPreAttachListener(new g(this, r10, r0, r9, r11));
        return new h(this, r0, r9);
    L7:
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void registerOnPreAttachListener(@NonNull j r2) {
        if (this.mState < 0) goto L5;
        r2.a();
        return;
    L5:
        this.mOnPreAttachedListeners.add(r2);
    }

    private void restoreViewState() {
        FragmentManager.isLoggingEnabled(3);
        if (this.mView == null) goto L5;
        restoreViewState(this.mSavedFragmentState);
    L5:
        this.mSavedFragmentState = null;
    }

    void callStartTransitionListener(boolean r4) {
        i r0 = this.mAnimationInfo;
        k r1 = null;
        if (r0 == null) goto L6;
        r0.u = false;
        k r2 = r0.v;
        r0.v = null;
        r1 = r2;
    L6:
        if (r1 == null) goto L9;
        r1.b();
        return;
    L9:
        if (FragmentManager.USE_STATE_MANAGER == true) goto L11;
        return;
    L11:
        if (this.mView == null) goto L23;
        ViewGroup r3 = this.mContainer;
        if (r3 == null) goto L24;
        FragmentManager r5 = this.mFragmentManager;
        if (r5 == null) goto L25;
        SpecialEffectsController r6 = SpecialEffectsController.n(r3, r5);
        r6.p();
        if (r4 == false) goto L19;
        this.mHost.f().post(new c(this, r6));
        return;
    L19:
        r6.g();
        return;
    L25:
        return;
    L24:
        return;
    }

    @NonNull
    androidx.fragment.app.e createFragmentContainer() {
        return new d(this);
    }

    public void dump(@NonNull String r3, @Nullable FileDescriptor r4, @NonNull PrintWriter r5, @Nullable String[] r6) {
        r5.print(r3);
        r5.print("mFragmentId=#");
        r5.print(Integer.toHexString(this.mFragmentId));
        r5.print(" mContainerId=#");
        r5.print(Integer.toHexString(this.mContainerId));
        r5.print(" mTag=");
        r5.println(this.mTag);
        r5.print(r3);
        r5.print("mState=");
        r5.print(this.mState);
        r5.print(" mWho=");
        r5.print(this.mWho);
        r5.print(" mBackStackNesting=");
        r5.println(this.mBackStackNesting);
        r5.print(r3);
        r5.print("mAdded=");
        r5.print(this.mAdded);
        r5.print(" mRemoving=");
        r5.print(this.mRemoving);
        r5.print(" mFromLayout=");
        r5.print(this.mFromLayout);
        r5.print(" mInLayout=");
        r5.println(this.mInLayout);
        r5.print(r3);
        r5.print("mHidden=");
        r5.print(this.mHidden);
        r5.print(" mDetached=");
        r5.print(this.mDetached);
        r5.print(" mMenuVisible=");
        r5.print(this.mMenuVisible);
        r5.print(" mHasMenu=");
        r5.println(this.mHasMenu);
        r5.print(r3);
        r5.print("mRetainInstance=");
        r5.print(this.mRetainInstance);
        r5.print(" mUserVisibleHint=");
        r5.println(this.mUserVisibleHint);
        if (this.mFragmentManager == null) goto L6;
        r5.print(r3);
        r5.print("mFragmentManager=");
        r5.println(this.mFragmentManager);
    L6:
        if (this.mHost == null) goto L9;
        r5.print(r3);
        r5.print("mHost=");
        r5.println(this.mHost);
    L9:
        if (this.mParentFragment == null) goto L12;
        r5.print(r3);
        r5.print("mParentFragment=");
        r5.println(this.mParentFragment);
    L12:
        if (this.mArguments == null) goto L15;
        r5.print(r3);
        r5.print("mArguments=");
        r5.println(this.mArguments);
    L15:
        if (this.mSavedFragmentState == null) goto L18;
        r5.print(r3);
        r5.print("mSavedFragmentState=");
        r5.println(this.mSavedFragmentState);
    L18:
        if (this.mSavedViewState == null) goto L21;
        r5.print(r3);
        r5.print("mSavedViewState=");
        r5.println(this.mSavedViewState);
    L21:
        if (this.mSavedViewRegistryState == null) goto L23;
        r5.print(r3);
        r5.print("mSavedViewRegistryState=");
        r5.println(this.mSavedViewRegistryState);
    L23:
        Fragment r0 = getTargetFragment();
        if (r0 == null) goto L26;
        r5.print(r3);
        r5.print("mTarget=");
        r5.print(r0);
        r5.print(" mTargetRequestCode=");
        r5.println(this.mTargetRequestCode);
    L26:
        r5.print(r3);
        r5.print("mPopDirection=");
        r5.println(getPopDirection());
        if (getEnterAnim() == 0) goto L30;
        r5.print(r3);
        r5.print("getEnterAnim=");
        r5.println(getEnterAnim());
    L30:
        if (getExitAnim() == 0) goto L33;
        r5.print(r3);
        r5.print("getExitAnim=");
        r5.println(getExitAnim());
    L33:
        if (getPopEnterAnim() == 0) goto L36;
        r5.print(r3);
        r5.print("getPopEnterAnim=");
        r5.println(getPopEnterAnim());
    L36:
        if (getPopExitAnim() == 0) goto L39;
        r5.print(r3);
        r5.print("getPopExitAnim=");
        r5.println(getPopExitAnim());
    L39:
        if (this.mContainer == null) goto L42;
        r5.print(r3);
        r5.print("mContainer=");
        r5.println(this.mContainer);
    L42:
        if (this.mView == null) goto L45;
        r5.print(r3);
        r5.print("mView=");
        r5.println(this.mView);
    L45:
        if (getAnimatingAway() == null) goto L48;
        r5.print(r3);
        r5.print("mAnimatingAway=");
        r5.println(getAnimatingAway());
    L48:
        if (getContext() == null) goto L50;
        androidx.loader.app.a.c(this).b(r3, r4, r5, r6);
    L50:
        r5.print(r3);
        r5.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.dump(r3 + "  ", r4, r5, r6);
    }

    public final boolean equals(@Nullable Object r1) {
        return super.equals(r1);
    }

    @Nullable
    Fragment findFragmentByWho(@NonNull String r2) {
        if (r2.equals(this.mWho) == false) goto L6;
        return this;
    L6:
        return this.mChildFragmentManager.findFragmentByWho(r2);
    }

    @NonNull
    String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    @Nullable
    public final FragmentActivity getActivity() {
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 != null) goto L6;
        return null;
    L6:
        return (FragmentActivity) r0.e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        i r0 = this.mAnimationInfo;
        if (r0 == null) goto L8;
        Boolean r1 = r0.r;
        if (r1 == null) goto L8;
        return r1.booleanValue();
    L8:
        return true;
    }

    public boolean getAllowReturnTransitionOverlap() {
        i r0 = this.mAnimationInfo;
        if (r0 == null) goto L8;
        Boolean r1 = r0.q;
        if (r1 == null) goto L8;
        return r1.booleanValue();
    L8:
        return true;
    }

    View getAnimatingAway() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    Animator getAnimator() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b;
    }

    @Nullable
    public final Bundle getArguments() {
        return this.mArguments;
    }

    @NonNull
    public final FragmentManager getChildFragmentManager() {
        if (this.mHost == null) goto L7;
        return this.mChildFragmentManager;
    L7:
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @Nullable
    public Context getContext() {
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getContext();
    }

    @Override // androidx.lifecycle.i
    @NonNull
    public f0.b getDefaultViewModelProviderFactory() {
        if (this.mFragmentManager == null) goto L19;
        if (this.mDefaultFactory != null) goto L17;
        Application r0 = null;
        Context r1 = requireContext().getApplicationContext();
    L8:
        if ((r1 instanceof ContextWrapper) == false) goto L13;
        if ((r1 instanceof Application) == true) goto L11;
        r1 = ((ContextWrapper) r1).getBaseContext();
        goto L8
    L11:
        r0 = (Application) r1;
    L13:
        if (r0 != null) goto L15;
        FragmentManager.isLoggingEnabled(3);
    L15:
        this.mDefaultFactory = new a0(r0, this, getArguments());
    L17:
        return this.mDefaultFactory;
    L19:
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    int getEnterAnim() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    @Nullable
    public Object getEnterTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.k;
    }

    l1 getEnterTransitionCallback() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L5;
        return null;
    L5:
        r0.getClass();
        return null;
    }

    int getExitAnim() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.e;
    }

    @Nullable
    public Object getExitTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.m;
    }

    l1 getExitTransitionCallback() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L5;
        return null;
    L5:
        r0.getClass();
        return null;
    }

    View getFocusedView() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.t;
    }

    @Nullable
    @Deprecated
    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    @Nullable
    public final Object getHost() {
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.h();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @NonNull
    public final LayoutInflater getLayoutInflater() {
        LayoutInflater r0 = this.mLayoutInflater;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return performGetLayoutInflater(null);
    }

    @NonNull
    @RestrictTo
    @Deprecated
    public LayoutInflater getLayoutInflater(@Nullable Bundle r2) {
        androidx.fragment.app.h<?> r3 = this.mHost;
        if (r3 == null) goto L7;
        LayoutInflater r4 = r3.i();
        androidx.core.view.t.a(r4, this.mChildFragmentManager.getLayoutInflaterFactory());
        return r4;
    L7:
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @NonNull
    @Deprecated
    public androidx.loader.app.a getLoaderManager() {
        return androidx.loader.app.a.c(this);
    }

    int getNextTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.h;
    }

    @Nullable
    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    @NonNull
    public final FragmentManager getParentFragmentManager() {
        FragmentManager r0 = this.mFragmentManager;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    boolean getPopDirection() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.c;
    }

    int getPopEnterAnim() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.f;
    }

    int getPopExitAnim() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.g;
    }

    float getPostOnViewCreatedAlpha() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return 1.0f;
    L7:
        return r0.s;
    }

    @Nullable
    public Object getReenterTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L6;
        return null;
    L6:
        Object r1 = r0.n;
        if (r1 == USE_DEFAULT_TRANSITION) goto L9;
        return r1;
    L9:
        return getExitTransition();
    }

    @NonNull
    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    @Nullable
    public Object getReturnTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L6;
        return null;
    L6:
        Object r1 = r0.l;
        if (r1 == USE_DEFAULT_TRANSITION) goto L9;
        return r1;
    L9:
        return getEnterTransition();
    }

    @Override // androidx.savedstate.b
    @NonNull
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b();
    }

    @Nullable
    public Object getSharedElementEnterTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.o;
    }

    @Nullable
    public Object getSharedElementReturnTransition() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L6;
        return null;
    L6:
        Object r1 = r0.p;
        if (r1 == USE_DEFAULT_TRANSITION) goto L9;
        return r1;
    L9:
        return getSharedElementEnterTransition();
    }

    @NonNull
    ArrayList<String> getSharedElementSourceNames() {
        i r0 = this.mAnimationInfo;
        if (r0 == null) goto L9;
        ArrayList<String> r1 = r0.i;
        if (r1 == null) goto L9;
        return r1;
    L9:
        return new ArrayList();
    }

    @NonNull
    ArrayList<String> getSharedElementTargetNames() {
        i r0 = this.mAnimationInfo;
        if (r0 == null) goto L9;
        ArrayList<String> r1 = r0.j;
        if (r1 == null) goto L9;
        return r1;
    L9:
        return new ArrayList();
    }

    @NonNull
    public final String getString(@StringRes int r2) {
        return getResources().getString(r2);
    }

    @NonNull
    public final String getString(@StringRes int r2, @Nullable Object... r3) {
        return getResources().getString(r2, r3);
    }

    @Nullable
    public final String getTag() {
        return this.mTag;
    }

    @Nullable
    @Deprecated
    public final Fragment getTargetFragment() {
        Fragment r0 = this.mTarget;
        if (r0 == null) goto L5;
        return r0;
    L5:
        FragmentManager r1 = this.mFragmentManager;
        if (r1 == null) goto L11;
        String r2 = this.mTargetWho;
        if (r2 != null) goto L10;
        return null;
    L10:
        return r1.findActiveFragment(r2);
    L11:
        return null;
    }

    @Deprecated
    public final int getTargetRequestCode() {
        return this.mTargetRequestCode;
    }

    @NonNull
    public final CharSequence getText(@StringRes int r2) {
        return getResources().getText(r2);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    @Nullable
    public View getView() {
        return this.mView;
    }

    @NonNull
    @MainThread
    public androidx.lifecycle.n getViewLifecycleOwner() {
        w r0 = this.mViewLifecycleOwner;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    @NonNull
    public LiveData<androidx.lifecycle.n> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.i0
    @NonNull
    public h0 getViewModelStore() {
        if (this.mFragmentManager == null) goto L11;
        if (getMinimumMaxLifecycleState() == Lifecycle.State.INITIALIZED.ordinal()) goto L9;
        return this.mFragmentManager.getViewModelStore(this);
    L9:
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    L11:
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @RestrictTo
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    void initState() {
        initLifecycle();
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new androidx.fragment.app.k();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        if (this.mHost != null) goto L5;
    L7:
        return false;
    L5:
        if (this.mAdded == false) goto L7;
        return true;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        return this.mHidden;
    }

    boolean isHideReplaced() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.w;
    }

    final boolean isInBackStack() {
        if (this.mBackStackNesting <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    @RestrictTo
    public final boolean isMenuVisible() {
        if (this.mMenuVisible == false) goto L9;
        FragmentManager r0 = this.mFragmentManager;
        if (r0 != null) goto L7;
    L8:
        return true;
    L7:
        if (r0.isParentMenuVisible(this.mParentFragment) == true) goto L8;
    L9:
        return false;
    }

    boolean isPostponed() {
        i r0 = this.mAnimationInfo;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.u;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    final boolean isRemovingParent() {
        Fragment r0 = getParentFragment();
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.isRemoving() == false) goto L7;
    L8:
        return true;
    L7:
        if (r0.isRemovingParent() == false) goto L9;
        goto L8
    }

    public final boolean isResumed() {
        if (this.mState < 7) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isStateSaved() {
        FragmentManager r0 = this.mFragmentManager;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isStateSaved();
    }

    public final boolean isVisible() {
        if (isAdded() == true) goto L5;
    L13:
        return false;
    L5:
        if (isHidden() == true) goto L13;
        View r0 = this.mView;
        if (r0 == null) goto L13;
        if (r0.getWindowToken() == null) goto L13;
        if (this.mView.getVisibility() != 0) goto L13;
        return true;
    }

    void noteStateNotSaved() {
        this.mChildFragmentManager.noteStateNotSaved();
    }

    @CallSuper
    @MainThread
    @Deprecated
    public void onActivityCreated(@Nullable Bundle r1) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int r1, int r2, @Nullable Intent r3) {
        FragmentManager.isLoggingEnabled(2);
    }

    @CallSuper
    @MainThread
    @Deprecated
    public void onAttach(@NonNull Activity r1) {
        this.mCalled = true;
    }

    @CallSuper
    @MainThread
    public void onAttach(@NonNull Context r2) {
        this.mCalled = true;
        androidx.fragment.app.h<?> r3 = this.mHost;
        if (r3 != null) goto L5;
        Activity r4 = null;
    L6:
        if (r4 == null) goto L9;
        this.mCalled = false;
        onAttach(r4);
        return;
    L9:
        return;
    L5:
        r4 = r3.e();
        goto L6
    }

    @MainThread
    @Deprecated
    public void onAttachFragment(@NonNull Fragment r1) {
    }

    @Override // android.content.ComponentCallbacks
    @CallSuper
    public void onConfigurationChanged(@NonNull Configuration r1) {
        this.mCalled = true;
    }

    @MainThread
    public boolean onContextItemSelected(@NonNull MenuItem r1) {
        return false;
    }

    @CallSuper
    @MainThread
    public void onCreate(@Nullable Bundle r2) {
        this.mCalled = true;
        restoreChildFragmentState(r2);
        if (this.mChildFragmentManager.isStateAtLeast(1) == true) goto L6;
        this.mChildFragmentManager.dispatchCreate();
        return;
    }

    @Nullable
    @MainThread
    public Animation onCreateAnimation(int r1, boolean r2, int r3) {
        return null;
    }

    @Nullable
    @MainThread
    public Animator onCreateAnimator(int r1, boolean r2, int r3) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    @MainThread
    public void onCreateContextMenu(@NonNull ContextMenu r2, @NonNull View r3, @Nullable ContextMenu.ContextMenuInfo r4) {
        requireActivity().onCreateContextMenu(r2, r3, r4);
    }

    @MainThread
    public void onCreateOptionsMenu(@NonNull Menu r1, @NonNull MenuInflater r2) {
    }

    @Nullable
    @MainThread
    public View onCreateView(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
        int r5 = this.mContentLayoutId;
        if (r5 != 0) goto L5;
        return null;
    L5:
        return r2.inflate(r5, r3, false);
    }

    @CallSuper
    @MainThread
    public void onDestroy() {
        this.mCalled = true;
    }

    @MainThread
    public void onDestroyOptionsMenu() {
    }

    @CallSuper
    @MainThread
    public void onDestroyView() {
        this.mCalled = true;
    }

    @CallSuper
    @MainThread
    public void onDetach() {
        this.mCalled = true;
    }

    @NonNull
    public LayoutInflater onGetLayoutInflater(@Nullable Bundle r1) {
        return getLayoutInflater(r1);
    }

    @MainThread
    public void onHiddenChanged(boolean r1) {
    }

    @CallSuper
    @UiThread
    @Deprecated
    public void onInflate(@NonNull Activity r1, @NonNull AttributeSet r2, @Nullable Bundle r3) {
        this.mCalled = true;
    }

    @CallSuper
    @UiThread
    public void onInflate(@NonNull Context r2, @NonNull AttributeSet r3, @Nullable Bundle r4) {
        this.mCalled = true;
        androidx.fragment.app.h<?> r5 = this.mHost;
        if (r5 != null) goto L5;
        Activity r6 = null;
    L6:
        if (r6 == null) goto L9;
        this.mCalled = false;
        onInflate(r6, r3, r4);
        return;
    L9:
        return;
    L5:
        r6 = r5.e();
        goto L6
    }

    @Override // android.content.ComponentCallbacks
    @CallSuper
    @MainThread
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean r1) {
    }

    @MainThread
    public boolean onOptionsItemSelected(@NonNull MenuItem r1) {
        return false;
    }

    @MainThread
    public void onOptionsMenuClosed(@NonNull Menu r1) {
    }

    @CallSuper
    @MainThread
    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean r1) {
    }

    @MainThread
    public void onPrepareOptionsMenu(@NonNull Menu r1) {
    }

    @MainThread
    public void onPrimaryNavigationFragmentChanged(boolean r1) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int r1, @NonNull String[] r2, @NonNull int[] r3) {
    }

    @CallSuper
    @MainThread
    public void onResume() {
        this.mCalled = true;
    }

    @MainThread
    public void onSaveInstanceState(@NonNull Bundle r1) {
    }

    @CallSuper
    @MainThread
    public void onStart() {
        this.mCalled = true;
    }

    @CallSuper
    @MainThread
    public void onStop() {
        this.mCalled = true;
    }

    @MainThread
    public void onViewCreated(@NonNull View r1, @Nullable Bundle r2) {
    }

    @CallSuper
    @MainThread
    public void onViewStateRestored(@Nullable Bundle r1) {
        this.mCalled = true;
    }

    void performActivityCreated(Bundle r3) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(r3);
        if (this.mCalled == false) goto L7;
        restoreViewState();
        this.mChildFragmentManager.dispatchActivityCreated();
        return;
    L7:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    void performAttach() {
        Iterator<j> r0 = this.mOnPreAttachedListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a();
        goto L4
    L6:
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.attachController(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.getContext());
        if (this.mCalled == false) goto L11;
        this.mFragmentManager.dispatchOnAttachFragment(this);
        this.mChildFragmentManager.dispatchAttach();
        return;
    L11:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onAttach()");
    }

    void performConfigurationChanged(@NonNull Configuration r2) {
        onConfigurationChanged(r2);
        this.mChildFragmentManager.dispatchConfigurationChanged(r2);
    }

    boolean performContextItemSelected(@NonNull MenuItem r2) {
        if (this.mHidden == false) goto L5;
        return false;
    L5:
        if (onContextItemSelected(r2) == false) goto L9;
        return true;
    L9:
        return this.mChildFragmentManager.dispatchContextItemSelected(r2);
    }

    void performCreate(Bundle r4) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new AnonymousClass5(this));
        this.mSavedStateRegistryController.c(r4);
        onCreate(r4);
        this.mIsCreated = true;
        if (this.mCalled == false) goto L7;
        this.mLifecycleRegistry.h(Lifecycle.Event.ON_CREATE);
        return;
    L7:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    boolean performCreateOptionsMenu(@NonNull Menu r3, @NonNull MenuInflater r4) {
        boolean r1 = false;
        if (this.mHidden == false) goto L5;
        return false;
    L5:
        if (this.mHasMenu == false) goto L10;
        if (this.mMenuVisible == false) goto L10;
        r1 = true;
        onCreateOptionsMenu(r3, r4);
    L10:
        return r1 | this.mChildFragmentManager.dispatchCreateOptionsMenu(r3, r4);
    }

    void performCreateView(@NonNull LayoutInflater r3, @Nullable ViewGroup r4, @Nullable Bundle r5) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new w(this, getViewModelStore());
        View r6 = onCreateView(r3, r4, r5);
        this.mView = r6;
        if (r6 == null) goto L6;
        this.mViewLifecycleOwner.b();
        j0.a(this.mView, this.mViewLifecycleOwner);
        k0.a(this.mView, this.mViewLifecycleOwner);
        androidx.savedstate.c.a(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.q(this.mViewLifecycleOwner);
        return;
    L6:
        if (this.mViewLifecycleOwner.c() == true) goto L10;
        this.mViewLifecycleOwner = null;
        return;
    L10:
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    void performDestroy() {
        this.mChildFragmentManager.dispatchDestroy();
        this.mLifecycleRegistry.h(Lifecycle.Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled == false) goto L6;
        return;
    L6:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void performDestroyView() {
        this.mChildFragmentManager.dispatchDestroyView();
        if (this.mView != null) goto L5;
    L7:
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled == false) goto L12;
        androidx.loader.app.a.c(this).e();
        this.mPerformedCreateView = false;
        return;
    L12:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroyView()");
    L5:
        if (this.mViewLifecycleOwner.getLifecycle().b().isAtLeast(Lifecycle.State.CREATED) == false) goto L7;
        this.mViewLifecycleOwner.a(Lifecycle.Event.ON_DESTROY);
        goto L7
    }

    void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled == false) goto L9;
        if (this.mChildFragmentManager.isDestroyed() == true) goto L10;
        this.mChildFragmentManager.dispatchDestroy();
        this.mChildFragmentManager = new androidx.fragment.app.k();
        return;
    L10:
        return;
    L9:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
    }

    @NonNull
    LayoutInflater performGetLayoutInflater(@Nullable Bundle r1) {
        LayoutInflater r2 = onGetLayoutInflater(r1);
        this.mLayoutInflater = r2;
        return r2;
    }

    void performLowMemory() {
        onLowMemory();
        this.mChildFragmentManager.dispatchLowMemory();
    }

    void performMultiWindowModeChanged(boolean r2) {
        onMultiWindowModeChanged(r2);
        this.mChildFragmentManager.dispatchMultiWindowModeChanged(r2);
    }

    boolean performOptionsItemSelected(@NonNull MenuItem r2) {
        if (this.mHidden == false) goto L5;
        return false;
    L5:
        if (this.mHasMenu == false) goto L13;
        if (this.mMenuVisible == false) goto L13;
        if (onOptionsItemSelected(r2) == false) goto L13;
        return true;
    L13:
        return this.mChildFragmentManager.dispatchOptionsItemSelected(r2);
    }

    void performOptionsMenuClosed(@NonNull Menu r2) {
        if (this.mHidden == false) goto L5;
        return;
    L5:
        if (this.mHasMenu == true) goto L7;
    L9:
        this.mChildFragmentManager.dispatchOptionsMenuClosed(r2);
        return;
    L7:
        if (this.mMenuVisible == false) goto L9;
        onOptionsMenuClosed(r2);
        goto L9
    }

    void performPause() {
        this.mChildFragmentManager.dispatchPause();
        if (this.mView == null) goto L5;
        this.mViewLifecycleOwner.a(Lifecycle.Event.ON_PAUSE);
    L5:
        this.mLifecycleRegistry.h(Lifecycle.Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled == false) goto L9;
        return;
    L9:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
    }

    void performPictureInPictureModeChanged(boolean r2) {
        onPictureInPictureModeChanged(r2);
        this.mChildFragmentManager.dispatchPictureInPictureModeChanged(r2);
    }

    boolean performPrepareOptionsMenu(@NonNull Menu r3) {
        boolean r1 = false;
        if (this.mHidden == false) goto L5;
        return false;
    L5:
        if (this.mHasMenu == false) goto L10;
        if (this.mMenuVisible == false) goto L10;
        r1 = true;
        onPrepareOptionsMenu(r3);
    L10:
        return r1 | this.mChildFragmentManager.dispatchPrepareOptionsMenu(r3);
    }

    void performPrimaryNavigationFragmentChanged() {
        boolean r0 = this.mFragmentManager.isPrimaryNavigation(this);
        Boolean r1 = this.mIsPrimaryNavigationFragment;
        if (r1 != null) goto L5;
    L6:
        this.mIsPrimaryNavigationFragment = Boolean.valueOf(r0);
        onPrimaryNavigationFragmentChanged(r0);
        this.mChildFragmentManager.dispatchPrimaryNavigationFragmentChanged();
        return;
    L5:
        if (r1.booleanValue() != r0) goto L6;
    }

    void performResume() {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mChildFragmentManager.execPendingActions(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (this.mCalled == false) goto L10;
        androidx.lifecycle.o r0 = this.mLifecycleRegistry;
        Lifecycle.Event r1 = Lifecycle.Event.ON_RESUME;
        r0.h(r1);
        if (this.mView == null) goto L7;
        this.mViewLifecycleOwner.a(r1);
    L7:
        this.mChildFragmentManager.dispatchResume();
        return;
    L10:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
    }

    void performSaveInstanceState(Bundle r3) {
        onSaveInstanceState(r3);
        this.mSavedStateRegistryController.d(r3);
        Parcelable r0 = this.mChildFragmentManager.saveAllState();
        if (r0 == null) goto L6;
        r3.putParcelable("android:support:fragments", r0);
        return;
    }

    void performStart() {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mChildFragmentManager.execPendingActions(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (this.mCalled == false) goto L10;
        androidx.lifecycle.o r0 = this.mLifecycleRegistry;
        Lifecycle.Event r1 = Lifecycle.Event.ON_START;
        r0.h(r1);
        if (this.mView == null) goto L7;
        this.mViewLifecycleOwner.a(r1);
    L7:
        this.mChildFragmentManager.dispatchStart();
        return;
    L10:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
    }

    void performStop() {
        this.mChildFragmentManager.dispatchStop();
        if (this.mView == null) goto L5;
        this.mViewLifecycleOwner.a(Lifecycle.Event.ON_STOP);
    L5:
        this.mLifecycleRegistry.h(Lifecycle.Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled == false) goto L9;
        return;
    L9:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
    }

    void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.dispatchViewCreated();
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().u = true;
    }

    public final void postponeEnterTransition(long r3, @NonNull TimeUnit r5) {
        ensureAnimationInfo().u = true;
        FragmentManager r0 = this.mFragmentManager;
        if (r0 == null) goto L5;
        Handler r1 = r0.getHost().f();
    L6:
        r1.removeCallbacks(this.mPostponedDurationRunnable);
        r1.postDelayed(this.mPostponedDurationRunnable, r5.toMillis(r3));
        return;
    L5:
        r1 = new Handler(Looper.getMainLooper());
        goto L6
    }

    @NonNull
    @MainThread
    public final <I, O> androidx.activity.result.b<I> registerForActivityResult(@NonNull androidx.activity.result.contract.a<I, O> r2, @NonNull ActivityResultRegistry r3, @NonNull androidx.activity.result.a<O> r4) {
        return prepareCallInternal(r2, new f(this, r3), r4);
    }

    @NonNull
    @MainThread
    public final <I, O> androidx.activity.result.b<I> registerForActivityResult(@NonNull androidx.activity.result.contract.a<I, O> r2, @NonNull androidx.activity.result.a<O> r3) {
        return prepareCallInternal(r2, new e(this), r3);
    }

    public void registerForContextMenu(@NonNull View r1) {
        r1.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(@NonNull String[] r2, int r3) {
        if (this.mHost == null) goto L7;
        getParentFragmentManager().launchRequestPermissions(this, r2, r3);
        return;
    L7:
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @NonNull
    public final FragmentActivity requireActivity() {
        FragmentActivity r0 = getActivity();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @NonNull
    public final Bundle requireArguments() {
        Bundle r0 = getArguments();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    @NonNull
    public final Context requireContext() {
        Context r0 = getContext();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @NonNull
    @Deprecated
    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    @NonNull
    public final Object requireHost() {
        Object r0 = getHost();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    @NonNull
    public final Fragment requireParentFragment() {
        Fragment r0 = getParentFragment();
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (getContext() != null) goto L9;
        throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
    L9:
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    @NonNull
    public final View requireView() {
        View r0 = getView();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    void restoreChildFragmentState(@Nullable Bundle r2) {
        if (r2 == null) goto L7;
        Parcelable r3 = r2.getParcelable("android:support:fragments");
        if (r3 == null) goto L8;
        this.mChildFragmentManager.restoreSaveState(r3);
        this.mChildFragmentManager.dispatchCreate();
        return;
    L8:
        return;
    }

    final void restoreViewState(Bundle r4) {
        SparseArray<Parcelable> r0 = this.mSavedViewState;
        if (r0 == null) goto L6;
        this.mView.restoreHierarchyState(r0);
        this.mSavedViewState = null;
    L6:
        if (this.mView == null) goto L8;
        this.mViewLifecycleOwner.d(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    L8:
        this.mCalled = false;
        onViewStateRestored(r4);
        if (this.mCalled == false) goto L15;
        if (this.mView == null) goto L16;
        this.mViewLifecycleOwner.a(Lifecycle.Event.ON_CREATE);
        return;
    L16:
        return;
    L15:
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    public void setAllowEnterTransitionOverlap(boolean r2) {
        i r0 = ensureAnimationInfo();
        r0.r = Boolean.valueOf(r2);
    }

    public void setAllowReturnTransitionOverlap(boolean r2) {
        i r0 = ensureAnimationInfo();
        r0.q = Boolean.valueOf(r2);
    }

    void setAnimatingAway(View r2) {
        ensureAnimationInfo().a = r2;
    }

    void setAnimations(int r2, int r3, int r4, int r5) {
        if (this.mAnimationInfo != null) goto L9;
        if (r2 != 0) goto L9;
        if (r3 != 0) goto L9;
        if (r4 != 0) goto L9;
        if (r5 != 0) goto L9;
        return;
    L9:
        ensureAnimationInfo().d = r2;
        ensureAnimationInfo().e = r3;
        ensureAnimationInfo().f = r4;
        ensureAnimationInfo().g = r5;
    }

    void setAnimator(Animator r2) {
        ensureAnimationInfo().b = r2;
    }

    public void setArguments(@Nullable Bundle r2) {
        if (this.mFragmentManager != null) goto L5;
    L9:
        this.mArguments = r2;
        return;
    L5:
        if (isStateSaved() == false) goto L9;
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public void setEnterSharedElementCallback(@Nullable l1 r1) {
        ensureAnimationInfo().getClass();
    }

    public void setEnterTransition(@Nullable Object r2) {
        ensureAnimationInfo().k = r2;
    }

    public void setExitSharedElementCallback(@Nullable l1 r1) {
        ensureAnimationInfo().getClass();
    }

    public void setExitTransition(@Nullable Object r2) {
        ensureAnimationInfo().m = r2;
    }

    void setFocusedView(View r2) {
        ensureAnimationInfo().t = r2;
    }

    public void setHasOptionsMenu(boolean r2) {
        if (this.mHasMenu == r2) goto L10;
        this.mHasMenu = r2;
        if (isAdded() == true) goto L7;
        return;
    L7:
        if (isHidden() == true) goto L12;
        this.mHost.o();
        return;
    L12:
        return;
    }

    void setHideReplaced(boolean r2) {
        ensureAnimationInfo().w = r2;
    }

    public void setInitialSavedState(@Nullable SavedState r2) {
        if (this.mFragmentManager != null) goto L12;
        if (r2 == null) goto L8;
        Bundle r3 = r2.mState;
        if (r3 == null) goto L8;
    L9:
        this.mSavedFragmentState = r3;
        return;
    L8:
        r3 = null;
        goto L9
    L12:
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean r2) {
        if (this.mMenuVisible == r2) goto L12;
        this.mMenuVisible = r2;
        if (this.mHasMenu == true) goto L7;
        return;
    L7:
        if (isAdded() == true) goto L9;
        return;
    L9:
        if (isHidden() == true) goto L15;
        this.mHost.o();
        return;
    L15:
        return;
    }

    void setNextTransition(int r2) {
        if (this.mAnimationInfo != null) goto L6;
        if (r2 != 0) goto L6;
        return;
    L6:
        ensureAnimationInfo();
        this.mAnimationInfo.h = r2;
    }

    void setOnStartEnterTransitionListener(k r3) {
        ensureAnimationInfo();
        i r0 = this.mAnimationInfo;
        k r1 = r0.v;
        if (r3 != r1) goto L5;
        return;
    L5:
        if (r3 == null) goto L11;
        if (r1 == null) goto L11;
        throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
    L11:
        if (r0.u == false) goto L13;
        r0.v = r3;
    L13:
        if (r3 == null) goto L16;
        r3.a();
        return;
    }

    void setPopDirection(boolean r2) {
        if (this.mAnimationInfo != null) goto L5;
        return;
    L5:
        ensureAnimationInfo().c = r2;
    }

    void setPostOnViewCreatedAlpha(float r2) {
        ensureAnimationInfo().s = r2;
    }

    public void setReenterTransition(@Nullable Object r2) {
        ensureAnimationInfo().n = r2;
    }

    @Deprecated
    public void setRetainInstance(boolean r2) {
        this.mRetainInstance = r2;
        FragmentManager r0 = this.mFragmentManager;
        if (r0 == null) goto L7;
        if (r2 == false) goto L6;
        r0.addRetainedFragment(this);
        return;
    L6:
        r0.removeRetainedFragment(this);
        return;
    L7:
        this.mRetainInstanceChangedWhileDetached = true;
    }

    public void setReturnTransition(@Nullable Object r2) {
        ensureAnimationInfo().l = r2;
    }

    public void setSharedElementEnterTransition(@Nullable Object r2) {
        ensureAnimationInfo().o = r2;
    }

    void setSharedElementNames(@Nullable ArrayList<String> r2, @Nullable ArrayList<String> r3) {
        ensureAnimationInfo();
        i r0 = this.mAnimationInfo;
        r0.i = r2;
        r0.j = r3;
    }

    public void setSharedElementReturnTransition(@Nullable Object r2) {
        ensureAnimationInfo().p = r2;
    }

    @Deprecated
    public void setTargetFragment(@Nullable Fragment r4, int r5) {
        FragmentManager r0 = this.mFragmentManager;
        if (r4 == null) goto L5;
        FragmentManager r2 = r4.mFragmentManager;
    L6:
        if (r0 == null) goto L12;
        if (r2 == null) goto L12;
        if (r0 == r2) goto L12;
        throw new IllegalArgumentException("Fragment " + r4 + " must share the same FragmentManager to be set as a target fragment");
    L12:
        Fragment r1 = r4;
    L13:
        if (r1 == null) goto L19;
        if (r1.equals(this) == true) goto L18;
        r1 = r1.getTargetFragment();
        goto L13
    L18:
        throw new IllegalArgumentException("Setting " + r4 + " as the target of " + this + " would create a target cycle");
    L19:
        if (r4 != null) goto L23;
        this.mTargetWho = null;
    L21:
        this.mTarget = null;
    L28:
        this.mTargetRequestCode = r5;
        return;
    L23:
        if (this.mFragmentManager != null) goto L25;
    L27:
        this.mTargetWho = null;
        this.mTarget = r4;
        goto L28
    L25:
        if (r4.mFragmentManager == null) goto L27;
        this.mTargetWho = r4.mWho;
        goto L21
    L5:
        r2 = null;
        goto L6
    }

    @Deprecated
    public void setUserVisibleHint(boolean r4) {
        if (this.mUserVisibleHint == true) goto L14;
        if (r4 == false) goto L14;
        if (this.mState >= 5) goto L14;
        if (this.mFragmentManager == null) goto L14;
        if (isAdded() == false) goto L14;
        if (this.mIsCreated == false) goto L14;
        FragmentManager r0 = this.mFragmentManager;
        r0.performPendingDeferredStart(r0.createOrGetFragmentStateManager(this));
    L14:
        this.mUserVisibleHint = r4;
        if (this.mState >= 5) goto L18;
        if (r4 == true) goto L18;
        boolean r1 = true;
    L19:
        this.mDeferStart = r1;
        if (this.mSavedFragmentState == null) goto L23;
        this.mSavedUserVisibleHint = Boolean.valueOf(r4);
        return;
    L23:
        return;
    L18:
        r1 = false;
        goto L19
    }

    public boolean shouldShowRequestPermissionRationale(@NonNull String r2) {
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.l(r2);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent r2) {
        startActivity(r2, null);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent r3, @Nullable Bundle r4) {
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 == null) goto L7;
        r0.m(this, r3, -1, r4);
        return;
    L7:
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent r2, int r3) {
        startActivityForResult(r2, r3, null);
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent r2, int r3, @Nullable Bundle r4) {
        if (this.mHost == null) goto L7;
        getParentFragmentManager().launchStartActivityForResult(this, r2, r3, r4);
        return;
    L7:
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender r11, int r12, @Nullable Intent r13, int r14, int r15, int r16, @Nullable Bundle r17) throws IntentSender.SendIntentException {
        if (this.mHost == null) goto L7;
        FragmentManager.isLoggingEnabled(2);
        getParentFragmentManager().launchStartIntentSenderForResult(this, r11, r12, r13, r14, r15, r16, r17);
        return;
    L7:
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null) goto L5;
        return;
    L5:
        if (ensureAnimationInfo().u == true) goto L8;
        return;
    L8:
        if (this.mHost != null) goto L11;
        ensureAnimationInfo().u = false;
        return;
    L11:
        if (Looper.myLooper() == this.mHost.f().getLooper()) goto L13;
        this.mHost.f().postAtFrontOfQueue(new b(this));
        return;
    L13:
        callStartTransitionListener(true);
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append(getClass().getSimpleName());
        r0.append("{");
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append("}");
        r0.append(" (");
        r0.append(this.mWho);
        if (this.mFragmentId == 0) goto L6;
        r0.append(" id=0x");
        r0.append(Integer.toHexString(this.mFragmentId));
    L6:
        if (this.mTag == null) goto L8;
        r0.append(" tag=");
        r0.append(this.mTag);
    L8:
        r0.append(")");
        return r0.toString();
    }

    public void unregisterForContextMenu(@NonNull View r2) {
        r2.setOnCreateContextMenuListener(null);
    }
}
