package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.i0;
import com.live.party.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class p {
    private final j a;
    private final r b;

    @NonNull
    private final Fragment c;
    private boolean d;
    private int e;

    class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ p b;

        a(p r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
            this.a.removeOnAttachStateChangeListener(this);
            ViewCompat.u0(this.a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r1) {
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Lifecycle.State.values().length];
            a = r0;
            r0[Lifecycle.State.RESUMED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Lifecycle.State.STARTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[Lifecycle.State.CREATED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[Lifecycle.State.INITIALIZED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    p(@NonNull j r2, @NonNull r r3, @NonNull Fragment r4) {
        this.e = -1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    p(@NonNull j r2, @NonNull r r3, @NonNull Fragment r4, @NonNull FragmentState r5) {
        this.e = -1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
        r4.mSavedViewState = null;
        r4.mSavedViewRegistryState = null;
        r4.mBackStackNesting = 0;
        r4.mInLayout = false;
        r4.mAdded = false;
        Fragment r6 = r4.mTarget;
        if (r6 == null) goto L5;
        String r7 = r6.mWho;
    L6:
        r4.mTargetWho = r7;
        r4.mTarget = null;
        Bundle r8 = r5.mSavedFragmentState;
        if (r8 != null) goto L10;
        r8 = new Bundle();
    L10:
        r4.mSavedFragmentState = r8;
        return;
    L5:
        r7 = null;
        goto L6
    }

    p(@NonNull j r2, @NonNull r r3, @NonNull ClassLoader r4, @NonNull g r5, @NonNull FragmentState r6) {
        this.e = -1;
        this.a = r2;
        this.b = r3;
        Fragment r7 = r5.instantiate(r4, r6.mClassName);
        this.c = r7;
        Bundle r8 = r6.mArguments;
        if (r8 == null) goto L5;
        r8.setClassLoader(r4);
    L5:
        r7.setArguments(r6.mArguments);
        r7.mWho = r6.mWho;
        r7.mFromLayout = r6.mFromLayout;
        r7.mRestored = true;
        r7.mFragmentId = r6.mFragmentId;
        r7.mContainerId = r6.mContainerId;
        r7.mTag = r6.mTag;
        r7.mRetainInstance = r6.mRetainInstance;
        r7.mRemoving = r6.mRemoving;
        r7.mDetached = r6.mDetached;
        r7.mHidden = r6.mHidden;
        r7.mMaxState = Lifecycle.State.values()[r6.mMaxLifecycleState];
        Bundle r9 = r6.mSavedFragmentState;
        if (r9 != null) goto L9;
        r9 = new Bundle();
    L9:
        r7.mSavedFragmentState = r9;
        FragmentManager.isLoggingEnabled(2);
    }

    private boolean l(@NonNull View r3) {
        if (r3 != this.c.mView) goto L5;
        return true;
    L5:
        ViewParent r4 = r3.getParent();
    L6:
        if (r4 == null) goto L11;
        if (r4 == this.c.mView) goto L9;
        r4 = r4.getParent();
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    private Bundle q() {
        Bundle r0 = new Bundle();
        this.c.performSaveInstanceState(r0);
        this.a.j(this.c, r0, false);
        if (r0.isEmpty() == false) goto L6;
        r0 = null;
    L6:
        if (this.c.mView == null) goto L9;
        t();
    L9:
        if (this.c.mSavedViewState == null) goto L14;
        if (r0 != null) goto L12;
        r0 = new Bundle();
    L12:
        r0.putSparseParcelableArray("android:view_state", this.c.mSavedViewState);
    L14:
        if (this.c.mSavedViewRegistryState == null) goto L19;
        if (r0 != null) goto L17;
        r0 = new Bundle();
    L17:
        r0.putBundle("android:view_registry_state", this.c.mSavedViewRegistryState);
    L19:
        if (this.c.mUserVisibleHint == true) goto L23;
        if (r0 != null) goto L22;
        r0 = new Bundle();
    L22:
        r0.putBoolean("android:user_visible_hint", this.c.mUserVisibleHint);
    L23:
        return r0;
    }

    void a() {
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        r0.performActivityCreated(r0.mSavedFragmentState);
        j r1 = this.a;
        Fragment r2 = this.c;
        r1.a(r2, r2.mSavedFragmentState, false);
    }

    void b() {
        int r0 = this.b.j(this.c);
        Fragment r1 = this.c;
        r1.mContainer.addView(r1.mView, r0);
    }

    void c() {
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        Fragment r1 = r0.mTarget;
        p r5 = null;
        if (r1 == null) goto L9;
        p r2 = this.b.n(r1.mWho);
        if (r2 == null) goto L8;
        Fragment r3 = this.c;
        r3.mTargetWho = r3.mTarget.mWho;
        r3.mTarget = null;
        r5 = r2;
    L16:
        if (r5 != null) goto L18;
    L22:
        Fragment r4 = this.c;
        r4.mHost = r4.mFragmentManager.getHost();
        Fragment r6 = this.c;
        r6.mParentFragment = r6.mFragmentManager.getParent();
        this.a.g(this.c, false);
        this.c.performAttach();
        this.a.b(this.c, false);
        return;
    L18:
        if (FragmentManager.USE_STATE_MANAGER == false) goto L20;
    L21:
        r5.m();
        goto L22
    L20:
        if (r5.k().mState >= 1) goto L22;
    L8:
        throw new IllegalStateException("Fragment " + this.c + " declared target fragment " + this.c.mTarget + " that does not belong to this FragmentManager!");
    L9:
        String r7 = r0.mTargetWho;
        if (r7 == null) goto L16;
        r5 = this.b.n(r7);
        if (r5 != null) goto L16;
        throw new IllegalStateException("Fragment " + this.c + " declared target fragment " + this.c.mTargetWho + " that does not belong to this FragmentManager!");
    }

    int d() {
        Fragment r0 = this.c;
        if (r0.mFragmentManager == null) goto L5;
        int r1 = this.e;
        int r2 = b.a[r0.mMaxState.ordinal()];
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L14;
        if (r2 == 3) goto L13;
        if (r2 == 4) goto L12;
        r1 = Math.min(r1, -1);
        goto L15
    L12:
        r1 = Math.min(r1, 0);
        goto L15
    L13:
        r1 = Math.min(r1, 1);
        goto L15
    L14:
        r1 = Math.min(r1, 5);
    L15:
        Fragment r3 = this.c;
        if (r3.mFromLayout == false) goto L29;
        if (r3.mInLayout == false) goto L25;
        r1 = Math.max(this.e, 2);
        View r4 = this.c.mView;
        if (r4 == null) goto L29;
        if (r4.getParent() != null) goto L29;
        r1 = Math.min(r1, 2);
        goto L29
    L25:
        if (this.e >= 4) goto L27;
        r1 = Math.min(r1, r3.mState);
        goto L29
    L27:
        r1 = Math.min(r1, 1);
    L29:
        if (this.c.mAdded == true) goto L31;
        r1 = Math.min(r1, 1);
    L31:
        SpecialEffectsController.Operation.LifecycleImpact r5 = null;
        if (FragmentManager.USE_STATE_MANAGER == false) goto L37;
        Fragment r8 = this.c;
        ViewGroup r9 = r8.mContainer;
        if (r9 == null) goto L37;
        r5 = SpecialEffectsController.n(r9, r8.getParentFragmentManager()).l(this);
    L37:
        if (r5 != SpecialEffectsController.Operation.LifecycleImpact.ADDING) goto L40;
        r1 = Math.min(r1, 6);
    L48:
        Fragment r6 = this.c;
        if (r6.mDeferStart == true) goto L51;
    L53:
        FragmentManager.isLoggingEnabled(2);
        return r1;
    L51:
        if (r6.mState >= 5) goto L53;
        r1 = Math.min(r1, 4);
        goto L53
    L40:
        if (r5 != SpecialEffectsController.Operation.LifecycleImpact.REMOVING) goto L42;
        r1 = Math.max(r1, 3);
        goto L48
    L42:
        Fragment r7 = this.c;
        if (r7.mRemoving == false) goto L48;
        if (r7.isInBackStack() == false) goto L47;
        r1 = Math.min(r1, 1);
        goto L48
    L47:
        r1 = Math.min(r1, -1);
        goto L48
    L5:
        return r0.mState;
    }

    void e() {
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        if (r0.mIsCreated == true) goto L5;
        this.a.h(r0, r0.mSavedFragmentState, false);
        Fragment r1 = this.c;
        r1.performCreate(r1.mSavedFragmentState);
        j r2 = this.a;
        Fragment r3 = this.c;
        r2.c(r3, r3.mSavedFragmentState, false);
        return;
    L5:
        r0.restoreChildFragmentState(r0.mSavedFragmentState);
        this.c.mState = 1;
    }

    void f() {
        if (this.c.mFromLayout == false) goto L5;
        return;
    L5:
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        LayoutInflater r1 = r0.performGetLayoutInflater(r0.mSavedFragmentState);
        ViewGroup r2 = null;
        Fragment r3 = this.c;
        ViewGroup r4 = r3.mContainer;
        if (r4 == null) goto L8;
        r2 = r4;
    L24:
        Fragment r5 = this.c;
        r5.mContainer = r2;
        r5.performCreateView(r1, r2, r5.mSavedFragmentState);
        View r6 = this.c.mView;
        if (r6 == null) goto L51;
        boolean r7 = false;
        r6.setSaveFromParentEnabled(false);
        Fragment r8 = this.c;
        r8.mView.setTag(R.id.fragment_container_view_tag, r8);
        if (r2 == null) goto L29;
        b();
    L29:
        Fragment r9 = this.c;
        if (r9.mHidden == false) goto L33;
        r9.mView.setVisibility(8);
    L33:
        if (ViewCompat.a0(this.c.mView) == false) goto L35;
        ViewCompat.u0(this.c.mView);
    L36:
        this.c.performViewCreated();
        j r10 = this.a;
        Fragment r11 = this.c;
        r10.m(r11, r11.mView, r11.mSavedFragmentState, false);
        int r12 = this.c.mView.getVisibility();
        float r13 = this.c.mView.getAlpha();
        if (FragmentManager.USE_STATE_MANAGER == false) goto L45;
        this.c.setPostOnViewCreatedAlpha(r13);
        Fragment r14 = this.c;
        if (r14.mContainer == null) goto L51;
        if (r12 != 0) goto L51;
        View r15 = r14.mView.findFocus();
        if (r15 == null) goto L44;
        this.c.setFocusedView(r15);
        FragmentManager.isLoggingEnabled(2);
    L44:
        this.c.mView.setAlpha(0.0f);
        goto L51
    L45:
        Fragment r16 = this.c;
        if (r12 == 0) goto L48;
    L50:
        r16.mIsNewlyAdded = r7;
        goto L51
    L48:
        if (r16.mContainer == null) goto L50;
        r7 = true;
        goto L50
    L35:
        View r17 = this.c.mView;
        r17.addOnAttachStateChangeListener(new a(this, r17));
    L51:
        this.c.mState = 2;
        return;
    L8:
        int r18 = r3.mContainerId;
        if (r18 == 0) goto L24;
        if (r18 == (-1)) goto L23;
        r2 = (ViewGroup) r3.mFragmentManager.getContainer().c(this.c.mContainerId);
        if (r2 != null) goto L24;
        Fragment r19 = this.c;
        if (r19.mRestored == true) goto L24;
        String r20 = r19.getResources().getResourceName(this.c.mContainerId);     // Catch: Resources.NotFoundException -> L19
    L21:
        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.c.mContainerId) + " (" + r20 + ") for fragment " + this.c);
    L19:
        r20 = "unknown";
        goto L21
    L23:
        throw new IllegalArgumentException("Cannot create fragment " + this.c + " for a container view with no id");
    }

    void g() {
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        boolean r2 = true;
        if (r0.mRemoving == true) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == false) goto L36;
        h<?> r4 = this.c.mHost;
        if ((r4 instanceof i0) == false) goto L19;
        r2 = this.b.p().ff();
    L21:
        if (r1 == true) goto L23;
        if (r2 == true) goto L23;
    L24:
        this.c.performDestroy();
        this.a.d(this.c, false);
        Iterator<p> r5 = this.b.l().iterator();
    L26:
        if (r5.hasNext() == false) goto L32;
        p r6 = r5.next();
        if (r6 == null) goto L26;
        Fragment r7 = r6.k();
        if (this.c.mWho.equals(r7.mTargetWho) == false) goto L26;
        r7.mTarget = this.c;
        r7.mTargetWho = null;
        goto L26
    L32:
        Fragment r8 = this.c;
        String r9 = r8.mTargetWho;
        if (r9 == null) goto L35;
        r8.mTarget = this.b.f(r9);
    L35:
        this.b.r(this);
        return;
    L23:
        this.b.p().Ye(this.c);
        goto L24
    L19:
        if ((r4.getContext() instanceof Activity) == false) goto L21;
        r2 = true ^ ((Activity) r4.getContext()).isChangingConfigurations();
        goto L21
    L36:
        String r10 = this.c.mTargetWho;
        if (r10 == null) goto L43;
        Fragment r11 = this.b.f(r10);
        if (r11 == null) goto L43;
        if (r11.mRetainInstance == false) goto L43;
        this.c.mTarget = r11;
    L43:
        this.c.mState = 0;
        return;
    L10:
        if (this.b.p().jf(this.c) == true) goto L13;
        r3 = false;
        goto L14
    L5:
        if (r0.isInBackStack() == true) goto L7;
        r1 = true;
        goto L8
    }

    void h() {
        FragmentManager.isLoggingEnabled(3);
        Fragment r0 = this.c;
        ViewGroup r1 = r0.mContainer;
        if (r1 == null) goto L7;
        View r2 = r0.mView;
        if (r2 == null) goto L7;
        r1.removeView(r2);
    L7:
        this.c.performDestroyView();
        this.a.n(this.c, false);
        Fragment r3 = this.c;
        r3.mContainer = null;
        r3.mView = null;
        r3.mViewLifecycleOwner = null;
        r3.mViewLifecycleOwnerLiveData.q(null);
        this.c.mInLayout = false;
    }

    void i() {
        FragmentManager.isLoggingEnabled(3);
        this.c.performDetach();
        boolean r3 = false;
        this.a.e(this.c, false);
        Fragment r1 = this.c;
        r1.mState = -1;
        r1.mHost = null;
        r1.mParentFragment = null;
        r1.mFragmentManager = null;
        if (r1.mRemoving == true) goto L5;
    L7:
        if (r3 == false) goto L9;
    L10:
        FragmentManager.isLoggingEnabled(3);
        this.c.initState();
        return;
    L9:
        if (this.b.p().jf(this.c) == true) goto L10;
        return;
    L5:
        if (r1.isInBackStack() == true) goto L7;
        r3 = true;
        goto L7
    }

    void j() {
        Fragment r0 = this.c;
        if (r0.mFromLayout == true) goto L5;
        return;
    L5:
        if (r0.mInLayout == true) goto L7;
        return;
    L7:
        if (r0.mPerformedCreateView == true) goto L17;
        FragmentManager.isLoggingEnabled(3);
        Fragment r1 = this.c;
        r1.performCreateView(r1.performGetLayoutInflater(r1.mSavedFragmentState), null, this.c.mSavedFragmentState);
        View r2 = this.c.mView;
        if (r2 == null) goto L18;
        r2.setSaveFromParentEnabled(false);
        Fragment r3 = this.c;
        r3.mView.setTag(R.id.fragment_container_view_tag, r3);
        Fragment r4 = this.c;
        if (r4.mHidden == false) goto L13;
        r4.mView.setVisibility(8);
    L13:
        this.c.performViewCreated();
        j r5 = this.a;
        Fragment r6 = this.c;
        r5.m(r6, r6.mView, r6.mSavedFragmentState, false);
        this.c.mState = 2;
        return;
    L18:
        return;
    }

    @NonNull
    Fragment k() {
        return this.c;
    }

    void m() {
        if (this.d == false) goto L69;
        FragmentManager.isLoggingEnabled(2);
        return;
    L69:
        this.d = true;     // Catch: Throwable -> L66
    L8:
        int r3 = d();     // Catch: Throwable -> L66
        Fragment r4 = this.c;     // Catch: Throwable -> L66
        int r5 = r4.mState;     // Catch: Throwable -> L66
        if (r3 == r5) goto L49;
        if (r3 > r5) goto L12;
        switch((r5 - 1)) {
            case -1: goto L47;
            case 0: goto L46;
            case 1: goto L45;
            case 2: goto L44;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L30;
            default: goto L8;
        };     // Catch: Throwable -> L66
    L30:
        n();     // Catch: Throwable -> L66
        goto L8
    L31:
        r4.mState = 5;     // Catch: Throwable -> L66
        goto L8
    L32:
        w();     // Catch: Throwable -> L66
        goto L8
    L33:
        FragmentManager.isLoggingEnabled(3);     // Catch: Throwable -> L66
        Fragment r6 = this.c;     // Catch: Throwable -> L66
        if (r6.mView != null) goto L36;
    L38:
        Fragment r7 = this.c;     // Catch: Throwable -> L66
        if (r7.mView == null) goto L43;
        ViewGroup r8 = r7.mContainer;     // Catch: Throwable -> L66
        if (r8 == null) goto L43;
        SpecialEffectsController.n(r8, r7.getParentFragmentManager()).d(this);     // Catch: Throwable -> L66
    L43:
        this.c.mState = 3;     // Catch: Throwable -> L66
        goto L8
    L36:
        if (r6.mSavedViewState != null) goto L38;
        t();     // Catch: Throwable -> L66
        goto L38
    L44:
        r4.mInLayout = false;     // Catch: Throwable -> L66
        r4.mState = 2;     // Catch: Throwable -> L66
        goto L8
    L45:
        h();     // Catch: Throwable -> L66
        this.c.mState = 1;     // Catch: Throwable -> L66
        goto L8
    L46:
        g();     // Catch: Throwable -> L66
        goto L8
    L47:
        i();     // Catch: Throwable -> L66
        goto L8
    L12:
        switch((r5 + 1)) {
            case 0: goto L26;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            default: goto L8;
        };     // Catch: Throwable -> L66
    L14:
        p();     // Catch: Throwable -> L66
        goto L8
    L15:
        r4.mState = 6;     // Catch: Throwable -> L66
        goto L8
    L16:
        v();     // Catch: Throwable -> L66
        goto L8
    L18:
        if (r4.mView == null) goto L22;
        ViewGroup r9 = r4.mContainer;     // Catch: Throwable -> L66
        if (r9 == null) goto L22;
        SpecialEffectsController.n(r9, r4.getParentFragmentManager()).b(SpecialEffectsController.Operation.State.from(this.c.mView.getVisibility()), this);     // Catch: Throwable -> L66
    L22:
        this.c.mState = 4;     // Catch: Throwable -> L66
        goto L8
    L23:
        a();     // Catch: Throwable -> L66
        goto L8
    L24:
        j();     // Catch: Throwable -> L66
        f();     // Catch: Throwable -> L66
        goto L8
    L25:
        e();     // Catch: Throwable -> L66
        goto L8
    L26:
        c();     // Catch: Throwable -> L66
        goto L8
    L49:
        if (FragmentManager.USE_STATE_MANAGER == true) goto L51;
    L64:
        this.d = false;
        return;
    L51:
        if (r4.mHiddenChanged == false) goto L64;
        if (r4.mView == null) goto L60;
        ViewGroup r1 = r4.mContainer;     // Catch: Throwable -> L66
        if (r1 == null) goto L60;
        SpecialEffectsController r2 = SpecialEffectsController.n(r1, r4.getParentFragmentManager());     // Catch: Throwable -> L66
        if (this.c.mHidden == false) goto L59;
        r2.c(this);     // Catch: Throwable -> L66
        goto L60
    L59:
        r2.e(this);     // Catch: Throwable -> L66
    L60:
        Fragment r10 = this.c;     // Catch: Throwable -> L66
        FragmentManager r11 = r10.mFragmentManager;     // Catch: Throwable -> L66
        if (r11 == null) goto L63;
        r11.invalidateMenuForFragment(r10);     // Catch: Throwable -> L66
    L63:
        Fragment r12 = this.c;     // Catch: Throwable -> L66
        r12.mHiddenChanged = false;     // Catch: Throwable -> L66
        r12.onHiddenChanged(r12.mHidden);     // Catch: Throwable -> L66
    L66:
        th = move-exception;
        this.d = false;
        throw th;
    }

    void n() {
        FragmentManager.isLoggingEnabled(3);
        this.c.performPause();
        this.a.f(this.c, false);
    }

    void o(@NonNull ClassLoader r4) {
        Bundle r0 = this.c.mSavedFragmentState;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setClassLoader(r4);
        Fragment r5 = this.c;
        r5.mSavedViewState = r5.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment r6 = this.c;
        r6.mSavedViewRegistryState = r6.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment r7 = this.c;
        r7.mTargetWho = r7.mSavedFragmentState.getString("android:target_state");
        Fragment r8 = this.c;
        if (r8.mTargetWho == null) goto L8;
        r8.mTargetRequestCode = r8.mSavedFragmentState.getInt("android:target_req_state", 0);
    L8:
        Fragment r9 = this.c;
        Boolean r1 = r9.mSavedUserVisibleHint;
        if (r1 == null) goto L11;
        r9.mUserVisibleHint = r1.booleanValue();
        this.c.mSavedUserVisibleHint = null;
    L12:
        Fragment r10 = this.c;
        if (r10.mUserVisibleHint == true) goto L16;
        r10.mDeferStart = true;
        return;
    L16:
        return;
    L11:
        r9.mUserVisibleHint = r9.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        goto L12
    }

    void p() {
        FragmentManager.isLoggingEnabled(3);
        View r0 = this.c.getFocusedView();
        if (r0 != null) goto L5;
    L13:
        this.c.setFocusedView(null);
        this.c.performResume();
        this.a.i(this.c, false);
        Fragment r1 = this.c;
        r1.mSavedFragmentState = null;
        r1.mSavedViewState = null;
        r1.mSavedViewRegistryState = null;
        return;
    L5:
        if (l(r0) == false) goto L13;
        boolean r2 = r0.requestFocus();
        if (FragmentManager.isLoggingEnabled(2) == false) goto L13;
        StringBuilder r3 = new StringBuilder();
        r3.append("requestFocus: Restoring focused view ");
        r3.append(r0);
        r3.append(" ");
        if (r2 == false) goto L11;
        String r4 = "succeeded";
    L12:
        r3.append(r4);
        r3.append(" on Fragment ");
        r3.append(this.c);
        r3.append(" resulting in focused view ");
        r3.append(this.c.mView.findFocus());
        Log.v("FragmentManager", r3.toString());
        goto L13
    L11:
        r4 = "failed";
        goto L12
    }

    @Nullable
    Fragment.SavedState r() {
        if (this.c.mState <= (-1)) goto L8;
        Bundle r0 = q();
        if (r0 != null) goto L7;
        return null;
    L7:
        return new Fragment.SavedState(r0);
    L8:
        return null;
    }

    @NonNull
    FragmentState s() {
        FragmentState r0 = new FragmentState(this.c);
        Fragment r1 = this.c;
        if (r1.mState > (-1)) goto L5;
    L13:
        r0.mSavedFragmentState = r1.mSavedFragmentState;
    L14:
        return r0;
    L5:
        if (r0.mSavedFragmentState != null) goto L13;
        Bundle r2 = q();
        r0.mSavedFragmentState = r2;
        if (this.c.mTargetWho == null) goto L14;
        if (r2 != null) goto L10;
        r0.mSavedFragmentState = new Bundle();
    L10:
        r0.mSavedFragmentState.putString("android:target_state", this.c.mTargetWho);
        int r3 = this.c.mTargetRequestCode;
        if (r3 == 0) goto L14;
        r0.mSavedFragmentState.putInt("android:target_req_state", r3);
        goto L14
    }

    void t() {
        if (this.c.mView != null) goto L5;
        return;
    L5:
        SparseArray<Parcelable> r0 = new SparseArray();
        this.c.mView.saveHierarchyState(r0);
        if (r0.size() <= 0) goto L8;
        this.c.mSavedViewState = r0;
    L8:
        Bundle r1 = new Bundle();
        this.c.mViewLifecycleOwner.e(r1);
        if (r1.isEmpty() == true) goto L12;
        this.c.mSavedViewRegistryState = r1;
        return;
    }

    void u(int r1) {
        this.e = r1;
    }

    void v() {
        FragmentManager.isLoggingEnabled(3);
        this.c.performStart();
        this.a.k(this.c, false);
    }

    void w() {
        FragmentManager.isLoggingEnabled(3);
        this.c.performStop();
        this.a.l(this.c, false);
    }
}
