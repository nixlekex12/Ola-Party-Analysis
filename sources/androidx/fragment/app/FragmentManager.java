package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import com.live.party.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager {
    private static boolean DEBUG = false;
    static boolean USE_STATE_MANAGER = true;
    ArrayList<androidx.fragment.app.a> mBackStack;
    private ArrayList<o> mBackStackChangeListeners;
    private final AtomicInteger mBackStackIndex;
    private androidx.fragment.app.e mContainer;
    private ArrayList<Fragment> mCreatedMenus;
    int mCurState;
    private y mDefaultSpecialEffectsControllerFactory;
    private boolean mDestroyed;
    private Runnable mExecCommit;
    private boolean mExecutingActions;
    private Map<Fragment, HashSet<androidx.core.os.a>> mExitAnimationCancellationSignals;
    private androidx.fragment.app.g mFragmentFactory;
    private final androidx.fragment.app.r mFragmentStore;
    private final t.g mFragmentTransitionCallback;
    private boolean mHavePendingDeferredStart;
    private androidx.fragment.app.h<?> mHost;
    private androidx.fragment.app.g mHostFragmentFactory;
    ArrayDeque<LaunchedFragmentInfo> mLaunchedFragments;
    private final androidx.fragment.app.i mLayoutInflaterFactory;
    private final androidx.fragment.app.j mLifecycleCallbacksDispatcher;
    private boolean mNeedMenuInvalidate;
    private androidx.fragment.app.m mNonConfig;
    private final CopyOnWriteArrayList<androidx.fragment.app.n> mOnAttachListeners;
    private final androidx.activity.b mOnBackPressedCallback;
    private OnBackPressedDispatcher mOnBackPressedDispatcher;
    private Fragment mParent;
    private final ArrayList<p> mPendingActions;
    private ArrayList<r> mPostponedTransactions;

    @Nullable
    Fragment mPrimaryNav;
    private androidx.activity.result.b<String[]> mRequestPermissions;
    private final Map<String, n> mResultListeners;
    private final Map<String, Bundle> mResults;
    private y mSpecialEffectsControllerFactory;
    private androidx.activity.result.b<Intent> mStartActivityForResult;
    private androidx.activity.result.b<IntentSenderRequest> mStartIntentSenderForResult;
    private boolean mStateSaved;
    private boolean mStopped;
    private ArrayList<Fragment> mTmpAddedFragments;
    private ArrayList<Boolean> mTmpIsPop;
    private ArrayList<androidx.fragment.app.a> mTmpRecords;

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = null;
        int mRequestCode;
        String mWho;

        class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            a() {
            }

            public LaunchedFragmentInfo a(Parcel r2) {
                return new LaunchedFragmentInfo(r2);
            }

            public LaunchedFragmentInfo[] b(int r1) {
                return new LaunchedFragmentInfo[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ LaunchedFragmentInfo createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ LaunchedFragmentInfo[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        LaunchedFragmentInfo(@NonNull Parcel r2) {
            this.mWho = r2.readString();
            this.mRequestCode = r2.readInt();
        }

        LaunchedFragmentInfo(@NonNull String r1, int r2) {
            this.mWho = r1;
            this.mRequestCode = r2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeString(this.mWho);
            r1.writeInt(this.mRequestCode);
        }
    }

    class a implements androidx.activity.result.a<ActivityResult> {
        final /* synthetic */ FragmentManager a;

        a(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.activity.result.a
        public /* bridge */ /* synthetic */ void a(ActivityResult r1) {
            b(r1);
        }

        public void b(ActivityResult r5) {
            LaunchedFragmentInfo r0 = this.a.mLaunchedFragments.pollFirst();
            if (r0 != null) goto L6;
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        L6:
            String r2 = r0.mWho;
            int r1 = r0.mRequestCode;
            Fragment r3 = FragmentManager.access$200(this.a).i(r2);
            if (r3 != null) goto L10;
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + r2);
            return;
        L10:
            r3.onActivityResult(r1, r5.getResultCode(), r5.getData());
        }
    }

    class b implements androidx.activity.result.a<Map<String, Boolean>> {
        final /* synthetic */ FragmentManager a;

        b(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.activity.result.a
        @SuppressLint({"SyntheticAccessor"})
        public /* bridge */ /* synthetic */ void a(Map<String, Boolean> r1) {
            b(r1);
        }

        @SuppressLint({"SyntheticAccessor"})
        public void b(Map<String, Boolean> r6) {
            String[] r0 = (String[]) r6.keySet().toArray(new String[0]);
            ArrayList r2 = new ArrayList(r6.values());
            int[] r7 = new int[r2.size()];
            int r3 = 0;
        L4:
            if (r3 >= r2.size()) goto L10;
            if (((Boolean) r2.get(r3)).booleanValue() == false) goto L8;
            int r4 = 0;
        L9:
            r7[r3] = r4;
            r3 = r3 + 1;
            goto L4
        L8:
            r4 = -1;
            goto L9
        L10:
            LaunchedFragmentInfo r1 = this.a.mLaunchedFragments.pollFirst();
            if (r1 != null) goto L15;
            StringBuilder r8 = new StringBuilder();
            r8.append("No permissions were requested for ");
            r8.append(this);
        L13:
            Log.w("FragmentManager", r8.toString());
            return;
        L15:
            String r5 = r1.mWho;
            int r9 = r1.mRequestCode;
            Fragment r10 = FragmentManager.access$200(this.a).i(r5);
            if (r10 != null) goto L18;
            r8 = new StringBuilder();
            r8.append("Permission request result delivered for unknown Fragment ");
            r8.append(r5);
            goto L13
        L18:
            r10.onRequestPermissionsResult(r9, r0, r7);
        }
    }

    class c extends androidx.activity.b {
        final /* synthetic */ FragmentManager a;

        c(FragmentManager r1, boolean r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.activity.b
        public void handleOnBackPressed() {
            this.a.handleOnBackPressed();
        }
    }

    class d implements t.g {
        final /* synthetic */ FragmentManager a;

        d(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.fragment.app.t.g
        public void a(@NonNull Fragment r2, @NonNull androidx.core.os.a r3) {
            if (r3.c() == true) goto L6;
            this.a.removeCancellationSignal(r2, r3);
            return;
        }

        @Override // androidx.fragment.app.t.g
        public void b(@NonNull Fragment r2, @NonNull androidx.core.os.a r3) {
            this.a.addCancellationSignal(r2, r3);
        }
    }

    class e extends androidx.fragment.app.g {
        final /* synthetic */ FragmentManager a;

        e(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.fragment.app.g
        @NonNull
        public Fragment instantiate(@NonNull ClassLoader r3, @NonNull String r4) {
            return this.a.getHost().b(this.a.getHost().getContext(), r4, null);
        }
    }

    class f implements y {
        final /* synthetic */ FragmentManager a;

        f(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.fragment.app.y
        @NonNull
        public SpecialEffectsController a(@NonNull ViewGroup r2) {
            return new androidx.fragment.app.b(r2);
        }
    }

    class g implements Runnable {
        final /* synthetic */ FragmentManager a;

        g(FragmentManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.execPendingActions(true);
        }
    }

    class h extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ Fragment c;
        final /* synthetic */ FragmentManager d;

        h(FragmentManager r1, ViewGroup r2, View r3, Fragment r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            this.a.endViewTransition(this.b);
            r3.removeListener(this);
            Fragment r4 = this.c;
            View r0 = r4.mView;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r4.mHidden == false) goto L9;
            r0.setVisibility(8);
            return;
        }
    }

    class i implements androidx.fragment.app.n {
        final /* synthetic */ Fragment a;
        final /* synthetic */ FragmentManager b;

        i(FragmentManager r1, Fragment r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.fragment.app.n
        public void a(@NonNull FragmentManager r1, @NonNull Fragment r2) {
            this.a.onAttachFragment(r2);
        }
    }

    class j implements androidx.activity.result.a<ActivityResult> {
        final /* synthetic */ FragmentManager a;

        j(FragmentManager r1) {
            this.a = r1;
        }

        @Override // androidx.activity.result.a
        public /* bridge */ /* synthetic */ void a(ActivityResult r1) {
            b(r1);
        }

        public void b(ActivityResult r5) {
            LaunchedFragmentInfo r0 = this.a.mLaunchedFragments.pollFirst();
            if (r0 != null) goto L6;
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        L6:
            String r2 = r0.mWho;
            int r1 = r0.mRequestCode;
            Fragment r3 = FragmentManager.access$200(this.a).i(r2);
            if (r3 != null) goto L10;
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + r2);
            return;
        L10:
            r3.onActivityResult(r1, r5.getResultCode(), r5.getData());
        }
    }

    public interface k {
    }

    static class l extends androidx.activity.result.contract.a<IntentSenderRequest, ActivityResult> {
        l() {
        }

        @Override // androidx.activity.result.contract.a
        @NonNull
        public /* bridge */ /* synthetic */ Intent a(@NonNull Context r1, IntentSenderRequest r2) {
            return d(r1, r2);
        }

        @Override // androidx.activity.result.contract.a
        @NonNull
        public /* bridge */ /* synthetic */ ActivityResult c(int r1, @Nullable Intent r2) {
            return e(r1, r2);
        }

        @NonNull
        public Intent d(@NonNull Context r4, IntentSenderRequest r5) {
            Intent r6 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent r0 = r5.getFillInIntent();
            if (r0 == null) goto L9;
            Bundle r2 = r0.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            if (r2 == null) goto L9;
            r6.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", r2);
            r0.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            if (r0.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false) == false) goto L9;
            r5 = new IntentSenderRequest.b(r5.getIntentSender()).b(null).c(r5.getFlagsValues(), r5.getFlagsMask()).a();
        L9:
            r6.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", r5);
            FragmentManager.isLoggingEnabled(2);
            return r6;
        }

        @NonNull
        public ActivityResult e(int r2, @Nullable Intent r3) {
            return new ActivityResult(r2, r3);
        }
    }

    public static abstract class m {
    }

    private static class n implements androidx.fragment.app.o {
        private final Lifecycle a;
        private final androidx.fragment.app.o b;
        private final androidx.lifecycle.l c;

        n(@NonNull Lifecycle r1, @NonNull androidx.fragment.app.o r2, @NonNull androidx.lifecycle.l r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // androidx.fragment.app.o
        public void a(@NonNull String r2, @NonNull Bundle r3) {
            this.b.a(r2, r3);
        }

        public boolean b(Lifecycle.State r2) {
            return this.a.b().isAtLeast(r2);
        }

        public void c() {
            this.a.c(this.c);
        }
    }

    public interface o {
        @MainThread
        void onBackStackChanged();
    }

    interface p {
        boolean a(@NonNull ArrayList<androidx.fragment.app.a> r1, @NonNull ArrayList<Boolean> r2);
    }

    private class q implements p {
        final String a;
        final int b;
        final int c;
        final /* synthetic */ FragmentManager d;

        q(@Nullable FragmentManager r1, String r2, int r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(@NonNull ArrayList<androidx.fragment.app.a> r7, @NonNull ArrayList<Boolean> r8) {
            Fragment r0 = this.d.mPrimaryNav;
            if (r0 == null) goto L13;
            if (this.b >= 0) goto L13;
            if (this.a != null) goto L13;
            if (r0.getChildFragmentManager().popBackStackImmediate() == false) goto L13;
            return false;
        L13:
            return this.d.popBackStackState(r7, r8, this.a, this.b, this.c);
        }
    }

    static class r implements Fragment.k {
        final boolean a;
        final androidx.fragment.app.a b;
        private int c;

        r(@NonNull androidx.fragment.app.a r1, boolean r2) {
            this.a = r2;
            this.b = r1;
        }

        @Override // androidx.fragment.app.Fragment.k
        public void a() {
            this.c++;
        }

        @Override // androidx.fragment.app.Fragment.k
        public void b() {
            int r0 = this.c - 1;
            this.c = r0;
            if (r0 == 0) goto L5;
            return;
        L5:
            this.b.t.scheduleCommit();
        }

        void c() {
            androidx.fragment.app.a r0 = this.b;
            r0.t.completeExecute(r0, this.a, false, false);
        }

        void d() {
            if (this.c <= 0) goto L5;
            boolean r0 = true;
        L6:
            Iterator<Fragment> r2 = this.b.t.getFragments().iterator();
        L8:
            if (r2.hasNext() == false) goto L14;
            Fragment r3 = r2.next();
            r3.setOnStartEnterTransitionListener(null);
            if (r0 == false) goto L8;
            if (r3.isPostponed() == false) goto L8;
            r3.startPostponedEnterTransition();
            goto L8
        L14:
            androidx.fragment.app.a r4 = this.b;
            r4.t.completeExecute(r4, this.a, !r0, true);
            return;
        L5:
            r0 = false;
            goto L6
        }

        public boolean e() {
            if (this.c != 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
    }

    public FragmentManager() {
        this.mPendingActions = new ArrayList();
        this.mFragmentStore = new androidx.fragment.app.r();
        this.mLayoutInflaterFactory = new androidx.fragment.app.i(this);
        this.mOnBackPressedCallback = new c(this, false);
        this.mBackStackIndex = new AtomicInteger();
        this.mResults = Collections.synchronizedMap(new HashMap());
        this.mResultListeners = Collections.synchronizedMap(new HashMap());
        this.mExitAnimationCancellationSignals = Collections.synchronizedMap(new HashMap());
        this.mFragmentTransitionCallback = new d(this);
        this.mLifecycleCallbacksDispatcher = new androidx.fragment.app.j(this);
        this.mOnAttachListeners = new CopyOnWriteArrayList();
        this.mCurState = -1;
        this.mFragmentFactory = null;
        this.mHostFragmentFactory = new e(this);
        this.mSpecialEffectsControllerFactory = null;
        this.mDefaultSpecialEffectsControllerFactory = new f(this);
        this.mLaunchedFragments = new ArrayDeque();
        this.mExecCommit = new g(this);
    }

    static /* synthetic */ Map access$000(FragmentManager r0) {
        return r0.mResults;
    }

    static /* synthetic */ Map access$100(FragmentManager r0) {
        return r0.mResultListeners;
    }

    static /* synthetic */ androidx.fragment.app.r access$200(FragmentManager r0) {
        return r0.mFragmentStore;
    }

    private void addAddedFragments(@NonNull androidx.collection.b<Fragment> r5) {
        int r0 = this.mCurState;
        if (r0 >= 1) goto L5;
        return;
    L5:
        int r1 = Math.min(r0, 5);
        Iterator<Fragment> r2 = this.mFragmentStore.o().iterator();
    L7:
        if (r2.hasNext() == false) goto L17;
        Fragment r3 = r2.next();
        if (r3.mState >= r1) goto L7;
        moveToState(r3, r1);
        if (r3.mView == null) goto L7;
        if (r3.mHidden == true) goto L7;
        if (r3.mIsNewlyAdded == false) goto L7;
        r5.add(r3);
        goto L7
    }

    private void cancelExitAnimation(@NonNull Fragment r4) {
        HashSet<androidx.core.os.a> r0 = this.mExitAnimationCancellationSignals.get(r4);
        if (r0 == null) goto L11;
        Iterator<androidx.core.os.a> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().a();
        goto L6
    L8:
        r0.clear();
        destroyFragmentView(r4);
        this.mExitAnimationCancellationSignals.remove(r4);
        return;
    }

    private void checkStateLoss() {
        if (isStateSaved() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    private void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    private Set<SpecialEffectsController> collectAllSpecialEffectsController() {
        HashSet r0 = new HashSet();
        Iterator<androidx.fragment.app.p> r1 = this.mFragmentStore.l().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        ViewGroup r2 = r1.next().k().mContainer;
        if (r2 == null) goto L4;
        r0.add(SpecialEffectsController.o(r2, getSpecialEffectsControllerFactory()));
        goto L4
    L8:
        return r0;
    }

    private Set<SpecialEffectsController> collectChangedControllers(@NonNull ArrayList<androidx.fragment.app.a> r4, int r5, int r6) {
        HashSet r0 = new HashSet();
    L3:
        if (r5 >= r6) goto L13;
        Iterator<s.a> r1 = r4.get(r5).c.iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        Fragment r2 = r1.next().b;
        if (r2 == null) goto L6;
        ViewGroup r3 = r2.mContainer;
        if (r3 == null) goto L6;
        r0.add(SpecialEffectsController.n(r3, this));
        goto L6
    L12:
        r5 = r5 + 1;
        goto L3
    L13:
        return r0;
    }

    private void completeShowHideFragment(@NonNull Fragment r7) {
        if (r7.mView == null) goto L27;
        androidx.fragment.app.d.C0065d r0 = androidx.fragment.app.d.c(this.mHost.getContext(), r7, !r7.mHidden, r7.getPopDirection());
        if (r0 == null) goto L16;
        Animator r2 = r0.b;
        if (r2 == null) goto L16;
        r2.setTarget(r7.mView);
        if (r7.mHidden == true) goto L11;
        r7.mView.setVisibility(0);
    L15:
        r0.b.start();
        goto L27
    L11:
        if (r7.isHideReplaced() == false) goto L13;
        r7.setHideReplaced(false);
        goto L15
    L13:
        ViewGroup r3 = r7.mContainer;
        View r4 = r7.mView;
        r3.startViewTransition(r4);
        r0.b.addListener(new h(this, r3, r4, r7));
    L16:
        if (r0 == null) goto L19;
        r7.mView.startAnimation(r0.a);
        r0.a.start();
    L19:
        if (r7.mHidden == true) goto L21;
    L23:
        int r1 = 0;
    L24:
        r7.mView.setVisibility(r1);
        if (r7.isHideReplaced() == false) goto L27;
        r7.setHideReplaced(false);
        goto L27
    L21:
        if (r7.isHideReplaced() == true) goto L23;
        r1 = 8;
    L27:
        invalidateMenuForFragment(r7);
        r7.mHiddenChanged = false;
        r7.onHiddenChanged(r7.mHidden);
    }

    private void destroyFragmentView(@NonNull Fragment r4) {
        r4.performDestroyView();
        this.mLifecycleCallbacksDispatcher.n(r4, false);
        r4.mContainer = null;
        r4.mView = null;
        r4.mViewLifecycleOwner = null;
        r4.mViewLifecycleOwnerLiveData.q(null);
        r4.mInLayout = false;
    }

    private void dispatchParentPrimaryNavigationFragmentChanged(@Nullable Fragment r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.equals(findActiveFragment(r2.mWho)) == false) goto L8;
        r2.performPrimaryNavigationFragmentChanged();
        return;
    }

    private void dispatchStateChange(int r4) {
        this.mExecutingActions = true;     // Catch: Throwable -> L12
        this.mFragmentStore.d(r4);     // Catch: Throwable -> L12
        moveToState(r4, false);     // Catch: Throwable -> L12
        if (USE_STATE_MANAGER == false) goto L10;
        Iterator<SpecialEffectsController> r5 = collectAllSpecialEffectsController().iterator();     // Catch: Throwable -> L12
    L7:
        if (r5.hasNext() == false) goto L10;
        r5.next().j();     // Catch: Throwable -> L12
    L10:
        this.mExecutingActions = false;
        execPendingActions(true);
        return;
    L12:
        th = move-exception;
        this.mExecutingActions = false;
        throw th;
    }

    private void doPendingDeferredStart() {
        if (this.mHavePendingDeferredStart == false) goto L6;
        this.mHavePendingDeferredStart = false;
        startPendingDeferredFragments();
        return;
    }

    @Deprecated
    public static void enableDebugLogging(boolean r0) {
        DEBUG = r0;
    }

    @FragmentStateManagerControl
    public static void enableNewStateManager(boolean r0) {
        USE_STATE_MANAGER = r0;
    }

    private void endAnimatingAwayFragments() {
        if (USE_STATE_MANAGER == false) goto L9;
        Iterator<SpecialEffectsController> r0 = collectAllSpecialEffectsController().iterator();
    L6:
        if (r0.hasNext() == false) goto L17;
        r0.next().j();
        goto L6
    L17:
        return;
    L9:
        if (this.mExitAnimationCancellationSignals.isEmpty() == true) goto L14;
        Iterator<Fragment> r1 = this.mExitAnimationCancellationSignals.keySet().iterator();
    L12:
        if (r1.hasNext() == false) goto L18;
        Fragment r2 = r1.next();
        cancelExitAnimation(r2);
        moveToState(r2);
        goto L12
    L18:
        return;
    }

    private void ensureExecReady(boolean r3) {
        if (this.mExecutingActions == true) goto L29;
        if (this.mHost != null) goto L13;
        if (this.mDestroyed == false) goto L11;
        throw new IllegalStateException("FragmentManager has been destroyed");
    L11:
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    L13:
        if (Looper.myLooper() != this.mHost.f().getLooper()) goto L27;
        if (r3 == true) goto L17;
        checkStateLoss();
    L17:
        if (this.mTmpRecords != null) goto L19;
        this.mTmpRecords = new ArrayList();
        this.mTmpIsPop = new ArrayList();
    L19:
        this.mExecutingActions = true;
        executePostponedTransaction(null, null);     // Catch: Throwable -> L23
        this.mExecutingActions = false;
        return;
    L23:
        th = move-exception;
        this.mExecutingActions = false;
        throw th;
    L27:
        throw new IllegalStateException("Must be called from main thread of fragment host");
    L29:
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    private static void executeOps(@NonNull ArrayList<androidx.fragment.app.a> r3, @NonNull ArrayList<Boolean> r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L12;
        androidx.fragment.app.a r0 = r3.get(r5);
        boolean r2 = true;
        if (r4.get(r5).booleanValue() == false) goto L10;
        r0.t(-1);
        if (r5 == (r6 - 1)) goto L9;
        r2 = false;
    L9:
        r0.y(r2);
    L11:
        r5 = r5 + 1;
        goto L2
    L10:
        r0.t(1);
        r0.x();
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    private void executeOpsTogether(@NonNull ArrayList<androidx.fragment.app.a> r18, @NonNull ArrayList<Boolean> r19, int r20, int r21) {
        ArrayList<Boolean> r5 = r19;
        boolean r2 = r18.get(r20).r;
        ArrayList<Fragment> r0 = this.mTmpAddedFragments;
        if (r0 != null) goto L5;
        this.mTmpAddedFragments = new ArrayList();
    L6:
        this.mTmpAddedFragments.addAll(this.mFragmentStore.o());
        Fragment r1 = getPrimaryNavigationFragment();
        int r7 = r20;
        boolean r16 = false;
    L8:
        if (r7 >= r21) goto L20;
        androidx.fragment.app.a r8 = r18.get(r7);
        if (r5.get(r7).booleanValue() == true) goto L12;
        r1 = r8.z(this.mTmpAddedFragments, r1);
    L13:
        if (r16 == false) goto L15;
    L18:
        r16 = true;
    L19:
        r7 = r7 + 1;
        goto L8
    L15:
        if (r8.i == true) goto L18;
        r16 = false;
        goto L19
    L12:
        r1 = r8.H(this.mTmpAddedFragments, r1);
        goto L13
    L20:
        this.mTmpAddedFragments.clear();
        if (r2 == false) goto L23;
    L38:
        ?? r3 = 1;
    L39:
        executeOps(r18, r19, r20, r21);
        if (USE_STATE_MANAGER == false) goto L63;
        boolean r4 = r5.get(r21 - 1).booleanValue();
        int r6 = r20;
    L42:
        if (r6 >= r21) goto L58;
        androidx.fragment.app.a r9 = r18.get(r6);
        if (r4 == false) goto L51;
        int r10 = r9.c.size() - r3;
    L46:
        if (r10 < 0) goto L57;
        Fragment r11 = r9.c.get(r10).b;
        if (r11 == null) goto L50;
        createOrGetFragmentStateManager(r11).m();
    L50:
        r10 = r10 - 1;
    L57:
        r6 = r6 + 1;
        goto L42
    L51:
        Iterator<s.a> r12 = r9.c.iterator();
    L53:
        if (r12.hasNext() == false) goto L57;
        Fragment r13 = r12.next().b;
        if (r13 == null) goto L53;
        createOrGetFragmentStateManager(r13).m();
        goto L53
    L58:
        moveToState(this.mCurState, r3);
        Iterator<SpecialEffectsController> r14 = collectChangedControllers(r18, r20, r21).iterator();
    L60:
        if (r14.hasNext() == false) goto L62;
        SpecialEffectsController r15 = r14.next();
        r15.r(r4);
        r15.p();
        r15.g();
        goto L60
    L62:
        int r17 = r21;
        r5 = r5;
    L74:
        int r22 = r20;
    L75:
        if (r22 >= r17) goto L82;
        androidx.fragment.app.a r23 = r18.get(r22);
        if (r5.get(r22).booleanValue() == false) goto L81;
        if (r23.v < 0) goto L81;
        r23.v = -1;
    L81:
        r23.F();
        r22 = r22 + 1;
        goto L75
    L82:
        if (r16 == false) goto L110;
        reportBackStackChanged();
        return;
    L110:
        return;
    L63:
        if (r2 == false) goto L65;
        androidx.collection.b r24 = new androidx.collection.b();
        addAddedFragments(r24);
        int r110 = 1;
        r17 = r21;
        int r25 = postponePostponableTransactions(r18, r19, r20, r21, r24);
        makeRemovedFragmentsInvisible(r24);
    L66:
        if (r25 == r20) goto L73;
        if (r2 == false) goto L73;
        if (this.mCurState < r110) goto L71;
        boolean r26 = true;
        t.B(this.mHost.getContext(), this.mContainer, r18, r19, r20, r25, true, this.mFragmentTransitionCallback);
    L72:
        moveToState(this.mCurState, r26);
        goto L74
    L71:
        r26 = true;
    L73:
        r5 = r5;
        r17 = r17;
        goto L74
    L65:
        r17 = r21;
        r110 = 1;
        r25 = r17;
        goto L66
    L23:
        if (this.mCurState < 1) goto L38;
        if (USE_STATE_MANAGER == false) goto L37;
        int r27 = r20;
    L27:
        if (r27 >= r21) goto L38;
        Iterator<s.a> r28 = r18.get(r27).c.iterator();
    L30:
        if (r28.hasNext() == false) goto L36;
        Fragment r29 = r28.next().b;
        if (r29 == null) goto L30;
        if (r29.mFragmentManager == null) goto L30;
        this.mFragmentStore.q(createOrGetFragmentStateManager(r29));
        goto L30
    L36:
        r27 = r27 + 1;
        goto L27
    L37:
        r3 = 1;
        t.B(this.mHost.getContext(), this.mContainer, r18, r19, r20, r21, false, this.mFragmentTransitionCallback);
        goto L39
    L5:
        r0.clear();
        goto L6
    }

    private void executePostponedTransaction(@Nullable ArrayList<androidx.fragment.app.a> r8, @Nullable ArrayList<Boolean> r9) {
        ArrayList<r> r0 = this.mPostponedTransactions;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L36;
        r r3 = this.mPostponedTransactions.get(r2);
        if (r8 == null) goto L20;
        if (r3.a == true) goto L20;
        int r5 = r8.indexOf(r3.b);
        if (r5 == (-1)) goto L20;
        if (r9 == null) goto L20;
        if (r9.get(r5).booleanValue() == false) goto L20;
        this.mPostponedTransactions.remove(r2);
        r2 = r2 - 1;
        r1 = r1 - 1;
    L18:
        r3.c();
    L35:
        r2 = r2 + 1;
    L20:
        if (r3.e() == true) goto L24;
        if (r8 == null) goto L35;
        if (r3.b.C(r8, 0, r8.size()) == false) goto L35;
    L24:
        this.mPostponedTransactions.remove(r2);
        r2 = r2 - 1;
        r1 = r1 - 1;
        if (r8 != null) goto L27;
    L34:
        r3.d();
        goto L35
    L27:
        if (r3.a == true) goto L34;
        int r6 = r8.indexOf(r3.b);
        if (r6 == (-1)) goto L34;
        if (r9 == null) goto L34;
        if (r9.get(r6).booleanValue() == false) goto L34;
    L36:
        return;
    L5:
        r1 = r0.size();
        goto L6
    }

    @NonNull
    public static <F extends Fragment> F findFragment(@NonNull View r3) {
        F r0 = (F) findViewFragment(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("View " + r3 + " does not have a Fragment set");
    }

    @NonNull
    static FragmentManager findFragmentManager(@NonNull View r4) {
        Fragment r0 = findViewFragment(r4);
        if (r0 != null) goto L5;
        Context r1 = r4.getContext();
        FragmentActivity r2 = null;
    L11:
        if ((r1 instanceof ContextWrapper) == false) goto L16;
        if ((r1 instanceof FragmentActivity) == true) goto L14;
        r1 = ((ContextWrapper) r1).getBaseContext();
        goto L11
    L14:
        r2 = (FragmentActivity) r1;
    L16:
        if (r2 == null) goto L20;
        return r2.getSupportFragmentManager();
    L20:
        throw new IllegalStateException("View " + r4 + " is not within a subclass of FragmentActivity.");
    L5:
        if (r0.isAdded() == false) goto L8;
        return r0.getChildFragmentManager();
    L8:
        throw new IllegalStateException("The Fragment " + r0 + " that owns View " + r4 + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
    }

    @Nullable
    private static Fragment findViewFragment(@NonNull View r2) {
    L3:
        if (r2 == null) goto L11;
        Fragment r1 = getViewFragment(r2);
        if (r1 != null) goto L6;
        Object r3 = r2.getParent();
        if ((r3 instanceof View) == true) goto L9;
        r2 = null;
        goto L3
    L9:
        r2 = (View) r3;
        goto L3
    L6:
        return r1;
    L11:
        return null;
    }

    private void forcePostponedTransactions() {
        if (USE_STATE_MANAGER == false) goto L9;
        Iterator<SpecialEffectsController> r0 = collectAllSpecialEffectsController().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        r0.next().k();
        goto L6
    L16:
        return;
    L9:
        if (this.mPostponedTransactions != null) goto L11;
        return;
    L11:
        if (this.mPostponedTransactions.isEmpty() == true) goto L17;
        this.mPostponedTransactions.remove(0).d();
        goto L11
    }

    private boolean generateOpsForPendingActions(@NonNull ArrayList<androidx.fragment.app.a> r6, @NonNull ArrayList<Boolean> r7) {
        ArrayList<p> r0 = this.mPendingActions;
        monitor-enter(r0);
        int r2 = 0;
        if (this.mPendingActions.isEmpty() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    L8:
        int r1 = this.mPendingActions.size();     // Catch: Throwable -> L14
        boolean r3 = false;
    L9:
        if (r2 >= r1) goto L11;
        r3 = r3 | this.mPendingActions.get(r2).a(r6, r7);     // Catch: Throwable -> L14
        r2 = r2 + 1;     // Catch: Throwable -> L14
        goto L9
    L11:
        this.mPendingActions.clear();     // Catch: Throwable -> L14
        this.mHost.f().removeCallbacks(this.mExecCommit);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r3;
    L14:
        th = move-exception;
        throw th;
    }

    @NonNull
    private androidx.fragment.app.m getChildNonConfig(@NonNull Fragment r2) {
        return this.mNonConfig.af(r2);
    }

    private ViewGroup getFragmentContainer(@NonNull Fragment r3) {
        ViewGroup r0 = r3.mContainer;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (r3.mContainerId > 0) goto L9;
        return null;
    L9:
        if (this.mContainer.d() == false) goto L14;
        View r4 = this.mContainer.c(r3.mContainerId);
        if ((r4 instanceof ViewGroup) == false) goto L14;
        return (ViewGroup) r4;
    L14:
        return null;
    }

    @Nullable
    static Fragment getViewFragment(@NonNull View r1) {
        Object r2 = r1.getTag(R.id.fragment_container_view_tag);
        if ((r2 instanceof Fragment) == true) goto L5;
        return null;
    L5:
        return (Fragment) r2;
    }

    static boolean isLoggingEnabled(int r1) {
        if (DEBUG == false) goto L5;
    L8:
        return true;
    L5:
        if (Log.isLoggable("FragmentManager", r1) == true) goto L8;
        return false;
    }

    private boolean isMenuAvailable(@NonNull Fragment r2) {
        if (r2.mHasMenu == false) goto L7;
        if (r2.mMenuVisible == false) goto L7;
    L8:
        return true;
    L7:
        if (r2.mChildFragmentManager.checkForMenus() == true) goto L8;
        return false;
    }

    private void makeRemovedFragmentsInvisible(@NonNull androidx.collection.b<Fragment> r6) {
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        Fragment r2 = r6.h(r1);
        if (r2.mAdded == true) goto L7;
        View r3 = r2.requireView();
        r2.mPostponedAlpha = r3.getAlpha();
        r3.setAlpha(0.0f);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private boolean popBackStackImmediate(@Nullable String r9, int r10, int r11) {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment r1 = this.mPrimaryNav;
        if (r1 == null) goto L9;
        if (r10 >= 0) goto L9;
        if (r9 != null) goto L9;
        if (r1.getChildFragmentManager().popBackStackImmediate() == false) goto L9;
        return true;
    L9:
        boolean r12 = popBackStackState(this.mTmpRecords, this.mTmpIsPop, r9, r10, r11);
        if (r12 == false) goto L17;
        this.mExecutingActions = true;
        removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);     // Catch: Throwable -> L14
        cleanupExec();
    L14:
        th = move-exception;
        cleanupExec();
        throw th;
    L17:
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b();
        return r12;
    }

    private int postponePostponableTransactions(@NonNull ArrayList<androidx.fragment.app.a> r8, @NonNull ArrayList<Boolean> r9, int r10, int r11, @NonNull androidx.collection.b<Fragment> r12) {
        int r0 = r11 - 1;
        int r1 = r11;
    L3:
        if (r0 < r10) goto L23;
        androidx.fragment.app.a r2 = r8.get(r0);
        boolean r3 = r9.get(r0).booleanValue();
        if (r2.E() == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        if (r4 == false) goto L22;
        if (this.mPostponedTransactions != null) goto L14;
        this.mPostponedTransactions = new ArrayList();
    L14:
        r r5 = new r(r2, r3);
        this.mPostponedTransactions.add(r5);
        r2.G(r5);
        if (r3 == false) goto L17;
        r2.x();
    L18:
        r1 = r1 - 1;
        if (r0 == r1) goto L21;
        r8.remove(r0);
        r8.add(r1, r2);
    L21:
        addAddedFragments(r12);
        goto L22
    L17:
        r2.y(false);
    L22:
        r0 = r0 - 1;
        goto L3
    L7:
        if (r2.C(r8, r0 + 1, r11) == true) goto L9;
        r4 = true;
        goto L10
    L23:
        return r1;
    }

    private void removeRedundantOperationsAndExecute(@NonNull ArrayList<androidx.fragment.app.a> r5, @NonNull ArrayList<Boolean> r6) {
        if (r5.isEmpty() == false) goto L6;
        return;
    L6:
        if (r5.size() != r6.size()) goto L27;
        executePostponedTransaction(r5, r6);
        int r0 = r5.size();
        int r1 = 0;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L23;
        if (r5.get(r1).r == true) goto L22;
        if (r2 == r1) goto L13;
        executeOpsTogether(r5, r6, r2, r1);
    L13:
        r2 = r1 + 1;
        if (r6.get(r1).booleanValue() == false) goto L21;
    L15:
        if (r2 >= r0) goto L21;
        if (r6.get(r2).booleanValue() == false) goto L21;
        if (r5.get(r2).r == true) goto L21;
        r2 = r2 + 1;
    L21:
        executeOpsTogether(r5, r6, r1, r2);
        r1 = r2 - 1;
    L22:
        r1 = r1 + 1;
        goto L8
    L23:
        if (r2 == r0) goto L34;
        executeOpsTogether(r5, r6, r2, r0);
        return;
    L34:
        return;
    L27:
        throw new IllegalStateException("Internal error with the back stack records");
    }

    private void reportBackStackChanged() {
        if (this.mBackStackChangeListeners == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= this.mBackStackChangeListeners.size()) goto L10;
        this.mBackStackChangeListeners.get(r0).onBackStackChanged();
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    static int reverseTransit(int r3) {
        if (r3 == 4097) goto L10;
        if (r3 == 4099) goto L8;
        if (r3 == 8194) goto L7;
        return 0;
    L7:
        return 4097;
    L8:
        return 4099;
    L10:
        return 8194;
    }

    private void setVisibleRemovingFragment(@NonNull Fragment r4) {
        ViewGroup r0 = getFragmentContainer(r4);
        if (r0 != null) goto L5;
        return;
    L5:
        if ((((r4.getEnterAnim() + r4.getExitAnim()) + r4.getPopEnterAnim()) + r4.getPopExitAnim()) > 0) goto L7;
        return;
    L7:
        if (r0.getTag(R.id.visible_removing_fragment_view_tag) != null) goto L9;
        r0.setTag(R.id.visible_removing_fragment_view_tag, r4);
    L9:
        ((Fragment) r0.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(r4.getPopDirection());
    }

    private void startPendingDeferredFragments() {
        Iterator<androidx.fragment.app.p> r0 = this.mFragmentStore.l().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        performPendingDeferredStart(r0.next());
        goto L4
    }

    private void throwException(RuntimeException r8) {
        Log.e("FragmentManager", r8.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter r2 = new PrintWriter(new x("FragmentManager"));
        androidx.fragment.app.h<?> r0 = this.mHost;
        if (r0 == null) goto L5;
        r0.g("  ", null, r2, new String[0]);     // Catch: Exception -> L7
    L10:
        throw r8;
    L5:
        dump("  ", null, r2, new String[0]);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        Log.e("FragmentManager", "Failed dumping state", e);
        throw r8;
    }

    private void updateOnBackPressedCallbackEnabled() {
        ArrayList<p> r0 = this.mPendingActions;
        monitor-enter(r0);
        boolean r2 = true;
        if (this.mPendingActions.isEmpty() == true) goto L9;
        this.mOnBackPressedCallback.setEnabled(true);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L18
        androidx.activity.b r1 = this.mOnBackPressedCallback;
        if (getBackStackEntryCount() > 0) goto L13;
    L15:
        r2 = false;
    L16:
        r1.setEnabled(r2);
        return;
    L13:
        if (isPrimaryNavigation(this.mParent) == false) goto L15;
    L18:
        th = move-exception;
        throw th;
    }

    void addBackStackState(androidx.fragment.app.a r2) {
        if (this.mBackStack != null) goto L5;
        this.mBackStack = new ArrayList();
    L5:
        this.mBackStack.add(r2);
    }

    void addCancellationSignal(@NonNull Fragment r3, @NonNull androidx.core.os.a r4) {
        if (this.mExitAnimationCancellationSignals.get(r3) != null) goto L5;
        this.mExitAnimationCancellationSignals.put(r3, new HashSet());
    L5:
        this.mExitAnimationCancellationSignals.get(r3).add(r4);
    }

    androidx.fragment.app.p addFragment(@NonNull Fragment r4) {
        isLoggingEnabled(2);
        androidx.fragment.app.p r0 = createOrGetFragmentStateManager(r4);
        r4.mFragmentManager = this;
        this.mFragmentStore.q(r0);
        if (r4.mDetached == true) goto L10;
        this.mFragmentStore.a(r4);
        r4.mRemoving = false;
        if (r4.mView != null) goto L8;
        r4.mHiddenChanged = false;
    L8:
        if (isMenuAvailable(r4) == false) goto L10;
        this.mNeedMenuInvalidate = true;
    L10:
        return r0;
    }

    public void addFragmentOnAttachListener(@NonNull androidx.fragment.app.n r2) {
        this.mOnAttachListeners.add(r2);
    }

    public void addOnBackStackChangedListener(@NonNull o r2) {
        if (this.mBackStackChangeListeners != null) goto L5;
        this.mBackStackChangeListeners = new ArrayList();
    L5:
        this.mBackStackChangeListeners.add(r2);
    }

    void addRetainedFragment(@NonNull Fragment r2) {
        this.mNonConfig.Xe(r2);
    }

    int allocBackStackIndex() {
        return this.mBackStackIndex.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    void attachController(@NonNull androidx.fragment.app.h<?> r3, @NonNull androidx.fragment.app.e r4, @Nullable Fragment r5) {
        if (this.mHost != null) goto L36;
        this.mHost = r3;
        this.mContainer = r4;
        this.mParent = r5;
        if (r5 == null) goto L9;
        androidx.fragment.app.n r6 = new i(this, r5);
    L7:
        addFragmentOnAttachListener(r6);
    L12:
        if (this.mParent == null) goto L15;
        updateOnBackPressedCallbackEnabled();
    L15:
        if ((r3 instanceof androidx.activity.c) == false) goto L20;
        androidx.activity.c r7 = (androidx.activity.c) r3;
        OnBackPressedDispatcher r0 = r7.getOnBackPressedDispatcher();
        this.mOnBackPressedDispatcher = r0;
        androidx.lifecycle.n r8 = r7;
        if (r5 == null) goto L19;
        r8 = r5;
    L19:
        r0.a(r8, this.mOnBackPressedCallback);
    L20:
        if (r5 == null) goto L24;
        androidx.fragment.app.m r9 = r5.mFragmentManager.getChildNonConfig(r5);
    L22:
        this.mNonConfig = r9;
        this.mNonConfig.m0if(isStateSaved());
        this.mFragmentStore.y(this.mNonConfig);
        Object r10 = this.mHost;
        if ((r10 instanceof androidx.activity.result.c) == false) goto L37;
        ActivityResultRegistry r11 = ((androidx.activity.result.c) r10).getActivityResultRegistry();
        if (r5 == null) goto L32;
        String r12 = r5.mWho + ":";
    L33:
        String r13 = "FragmentManager:" + r12;
        this.mStartActivityForResult = r11.i(r13 + "StartActivityForResult", new androidx.activity.result.contract.c(), new j(this));
        this.mStartIntentSenderForResult = r11.i(r13 + "StartIntentSenderForResult", new l(), new a(this));
        this.mRequestPermissions = r11.i(r13 + "RequestPermissions", new androidx.activity.result.contract.b(), new b(this));
        return;
    L32:
        r12 = "";
        goto L33
    L37:
        return;
    L24:
        if ((r3 instanceof i0) == false) goto L26;
        r9 = androidx.fragment.app.m.bf(((i0) r3).getViewModelStore());
        goto L22
    L26:
        r9 = new androidx.fragment.app.m(false);
        goto L22
    L9:
        if ((r3 instanceof androidx.fragment.app.n) == false) goto L12;
        r6 = (androidx.fragment.app.n) r3;
        goto L7
    L36:
        throw new IllegalStateException("Already attached");
    }

    void attachFragment(@NonNull Fragment r3) {
        isLoggingEnabled(2);
        if (r3.mDetached == false) goto L10;
        r3.mDetached = false;
        if (r3.mAdded == true) goto L11;
        this.mFragmentStore.a(r3);
        isLoggingEnabled(2);
        if (isMenuAvailable(r3) == false) goto L12;
        this.mNeedMenuInvalidate = true;
        return;
    L12:
        return;
    L11:
        return;
    }

    @NonNull
    public s beginTransaction() {
        return new androidx.fragment.app.a(this);
    }

    boolean checkForMenus() {
        Iterator<Fragment> r0 = this.mFragmentStore.m().iterator();
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L11;
        Fragment r3 = r0.next();
        if (r3 == null) goto L8;
        r2 = isMenuAvailable(r3);
    L8:
        if (r2 == false) goto L4;
        return true;
    L11:
        return false;
    }

    public final void clearFragmentResult(@NonNull String r2) {
        this.mResults.remove(r2);
    }

    public final void clearFragmentResultListener(@NonNull String r2) {
        n r3 = this.mResultListeners.remove(r2);
        if (r3 == null) goto L6;
        r3.c();
        return;
    }

    void completeExecute(@NonNull androidx.fragment.app.a r10, boolean r11, boolean r12, boolean r13) {
        if (r11 == false) goto L4;
        r10.y(r13);
    L5:
        ArrayList r2 = new ArrayList(1);
        ArrayList r3 = new ArrayList(1);
        r2.add(r10);
        r3.add(Boolean.valueOf(r11));
        if (r12 == true) goto L8;
    L10:
        if (r13 == false) goto L12;
        moveToState(this.mCurState, true);
    L12:
        Iterator<Fragment> r14 = this.mFragmentStore.m().iterator();
    L14:
        if (r14.hasNext() == false) goto L29;
        Fragment r15 = r14.next();
        if (r15 == null) goto L14;
        if (r15.mView == null) goto L14;
        if (r15.mIsNewlyAdded == false) goto L14;
        if (r10.B(r15.mContainerId) == false) goto L14;
        float r0 = r15.mPostponedAlpha;
        if (r0 <= 0.0f) goto L26;
        r15.mView.setAlpha(r0);
    L26:
        if (r13 == true) goto L27;
        r15.mPostponedAlpha = -1.0f;
        r15.mIsNewlyAdded = false;
        goto L14
    L27:
        r15.mPostponedAlpha = 0.0f;
        goto L14
    L29:
        return;
    L8:
        if (this.mCurState < 1) goto L10;
        t.B(this.mHost.getContext(), this.mContainer, r2, r3, 0, 1, true, this.mFragmentTransitionCallback);
        goto L10
    L4:
        r10.x();
        goto L5
    }

    @NonNull
    androidx.fragment.app.p createOrGetFragmentStateManager(@NonNull Fragment r4) {
        androidx.fragment.app.p r0 = this.mFragmentStore.n(r4.mWho);
        if (r0 == null) goto L5;
        return r0;
    L5:
        androidx.fragment.app.p r1 = new androidx.fragment.app.p(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, r4);
        r1.o(this.mHost.getContext().getClassLoader());
        r1.u(this.mCurState);
        return r1;
    }

    void detachFragment(@NonNull Fragment r4) {
        isLoggingEnabled(2);
        if (r4.mDetached == true) goto L11;
        r4.mDetached = true;
        if (r4.mAdded == false) goto L12;
        isLoggingEnabled(2);
        this.mFragmentStore.t(r4);
        if (isMenuAvailable(r4) == false) goto L9;
        this.mNeedMenuInvalidate = true;
    L9:
        setVisibleRemovingFragment(r4);
        return;
    L12:
        return;
    }

    void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        dispatchStateChange(4);
    }

    void dispatchAttach() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        dispatchStateChange(0);
    }

    void dispatchConfigurationChanged(@NonNull Configuration r3) {
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Fragment r1 = r0.next();
        if (r1 == null) goto L4;
        r1.performConfigurationChanged(r3);
        goto L4
    }

    boolean dispatchContextItemSelected(@NonNull MenuItem r5) {
        if (this.mCurState >= 1) goto L5;
        return false;
    L5:
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L7:
        if (r0.hasNext() == false) goto L13;
        Fragment r3 = r0.next();
        if (r3 == null) goto L7;
        if (r3.performContextItemSelected(r5) == false) goto L7;
        return true;
    L13:
        return false;
    }

    void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        dispatchStateChange(1);
    }

    boolean dispatchCreateOptionsMenu(@NonNull Menu r8, @NonNull MenuInflater r9) {
        int r1 = 0;
        if (this.mCurState >= 1) goto L5;
        return false;
    L5:
        ArrayList<Fragment> r0 = null;
        Iterator<Fragment> r3 = this.mFragmentStore.o().iterator();
        boolean r4 = false;
    L7:
        if (r3.hasNext() == false) goto L18;
        Fragment r5 = r3.next();
        if (r5 == null) goto L7;
        if (isParentMenuVisible(r5) == false) goto L7;
        if (r5.performCreateOptionsMenu(r8, r9) == false) goto L7;
        if (r0 != null) goto L16;
        r0 = new ArrayList();
    L16:
        r0.add(r5);
        r4 = true;
        goto L7
    L18:
        if (this.mCreatedMenus != null) goto L20;
    L27:
        this.mCreatedMenus = r0;
        return r4;
    L20:
        if (r1 >= this.mCreatedMenus.size()) goto L27;
        Fragment r10 = this.mCreatedMenus.get(r1);
        if (r0 != null) goto L24;
    L25:
        r10.onDestroyOptionsMenu();
    L26:
        r1 = r1 + 1;
        goto L20
    L24:
        if (r0.contains(r10) == true) goto L26;
        goto L25
    }

    void dispatchDestroy() {
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        dispatchStateChange(-1);
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher == null) goto L5;
        this.mOnBackPressedCallback.remove();
        this.mOnBackPressedDispatcher = null;
    L5:
        androidx.activity.result.b<Intent> r0 = this.mStartActivityForResult;
        if (r0 == null) goto L9;
        r0.d();
        this.mStartIntentSenderForResult.d();
        this.mRequestPermissions.d();
        return;
    }

    void dispatchDestroyView() {
        dispatchStateChange(1);
    }

    void dispatchLowMemory() {
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Fragment r1 = r0.next();
        if (r1 == null) goto L4;
        r1.performLowMemory();
        goto L4
    }

    void dispatchMultiWindowModeChanged(boolean r3) {
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Fragment r1 = r0.next();
        if (r1 == null) goto L4;
        r1.performMultiWindowModeChanged(r3);
        goto L4
    }

    void dispatchOnAttachFragment(@NonNull Fragment r3) {
        Iterator<androidx.fragment.app.n> r0 = this.mOnAttachListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(this, r3);
        goto L4
    }

    boolean dispatchOptionsItemSelected(@NonNull MenuItem r5) {
        if (this.mCurState >= 1) goto L5;
        return false;
    L5:
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L7:
        if (r0.hasNext() == false) goto L13;
        Fragment r3 = r0.next();
        if (r3 == null) goto L7;
        if (r3.performOptionsItemSelected(r5) == false) goto L7;
        return true;
    L13:
        return false;
    }

    void dispatchOptionsMenuClosed(@NonNull Menu r3) {
        if (this.mCurState >= 1) goto L5;
        return;
    L5:
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Fragment r1 = r0.next();
        if (r1 == null) goto L7;
        r1.performOptionsMenuClosed(r3);
        goto L7
    }

    void dispatchPause() {
        dispatchStateChange(5);
    }

    void dispatchPictureInPictureModeChanged(boolean r3) {
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Fragment r1 = r0.next();
        if (r1 == null) goto L4;
        r1.performPictureInPictureModeChanged(r3);
        goto L4
    }

    boolean dispatchPrepareOptionsMenu(@NonNull Menu r6) {
        boolean r1 = false;
        if (this.mCurState >= 1) goto L5;
        return false;
    L5:
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L7:
        if (r0.hasNext() == false) goto L15;
        Fragment r3 = r0.next();
        if (r3 == null) goto L7;
        if (isParentMenuVisible(r3) == false) goto L7;
        if (r3.performPrepareOptionsMenu(r6) == false) goto L7;
        r1 = true;
        goto L7
    L15:
        return r1;
    }

    void dispatchPrimaryNavigationFragmentChanged() {
        updateOnBackPressedCallbackEnabled();
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        dispatchStateChange(7);
    }

    void dispatchStart() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        dispatchStateChange(5);
    }

    void dispatchStop() {
        this.mStopped = true;
        this.mNonConfig.m0if(true);
        dispatchStateChange(4);
    }

    void dispatchViewCreated() {
        dispatchStateChange(2);
    }

    public void dump(@NonNull String r5, @Nullable FileDescriptor r6, @NonNull PrintWriter r7, @Nullable String[] r8) {
        String r0 = r5 + "    ";
        this.mFragmentStore.e(r5, r6, r7, r8);
        ArrayList<Fragment> r9 = this.mCreatedMenus;
        int r10 = 0;
        if (r9 == null) goto L9;
        int r11 = r9.size();
        if (r11 <= 0) goto L9;
        r7.print(r5);
        r7.println("Fragments Created Menus:");
        int r1 = 0;
    L7:
        if (r1 >= r11) goto L9;
        Fragment r2 = this.mCreatedMenus.get(r1);
        r7.print(r5);
        r7.print("  #");
        r7.print(r1);
        r7.print(": ");
        r7.println(r2.toString());
        r1 = r1 + 1;
    L9:
        ArrayList<androidx.fragment.app.a> r12 = this.mBackStack;
        if (r12 == null) goto L16;
        int r13 = r12.size();
        if (r13 <= 0) goto L16;
        r7.print(r5);
        r7.println("Back Stack:");
        int r3 = 0;
    L14:
        if (r3 >= r13) goto L16;
        androidx.fragment.app.a r4 = this.mBackStack.get(r3);
        r7.print(r5);
        r7.print("  #");
        r7.print(r3);
        r7.print(": ");
        r7.println(r4.toString());
        r4.v(r0, r7);
        r3 = r3 + 1;
    L16:
        r7.print(r5);
        r7.println("Back Stack Index: " + this.mBackStackIndex.get());
        ArrayList<p> r14 = this.mPendingActions;
        monitor-enter(r14);
        int r15 = this.mPendingActions.size();     // Catch: Throwable -> L31
        if (r15 <= 0) goto L23;
        r7.print(r5);     // Catch: Throwable -> L31
        r7.println("Pending Actions:");     // Catch: Throwable -> L31
    L21:
        if (r10 >= r15) goto L23;
        p r16 = this.mPendingActions.get(r10);     // Catch: Throwable -> L31
        r7.print(r5);     // Catch: Throwable -> L31
        r7.print("  #");     // Catch: Throwable -> L31
        r7.print(r10);     // Catch: Throwable -> L31
        r7.print(": ");     // Catch: Throwable -> L31
        r7.println(r16);     // Catch: Throwable -> L31
        r10 = r10 + 1;     // Catch: Throwable -> L31
    L23:
        monitor-exit(r14);     // Catch: Throwable -> L31
        r7.print(r5);
        r7.println("FragmentManager misc state:");
        r7.print(r5);
        r7.print("  mHost=");
        r7.println(this.mHost);
        r7.print(r5);
        r7.print("  mContainer=");
        r7.println(this.mContainer);
        if (this.mParent == null) goto L27;
        r7.print(r5);
        r7.print("  mParent=");
        r7.println(this.mParent);
    L27:
        r7.print(r5);
        r7.print("  mCurState=");
        r7.print(this.mCurState);
        r7.print(" mStateSaved=");
        r7.print(this.mStateSaved);
        r7.print(" mStopped=");
        r7.print(this.mStopped);
        r7.print(" mDestroyed=");
        r7.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate == false) goto L39;
        r7.print(r5);
        r7.print("  mNeedMenuInvalidate=");
        r7.println(this.mNeedMenuInvalidate);
        return;
    L39:
        return;
    L31:
        th = move-exception;
        throw th;
    }

    void enqueueAction(@NonNull p r3, boolean r4) {
        if (r4 == false) goto L4;
    L12:
        ArrayList<p> r0 = this.mPendingActions;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L15:
        if (this.mHost != null) goto L21;
        if (r4 == false) goto L20;
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L20:
        throw new IllegalStateException("Activity has been destroyed");     // Catch: Throwable -> L24
    L21:
        this.mPendingActions.add(r3);     // Catch: Throwable -> L24
        scheduleCommit();     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L4:
        if (this.mHost == null) goto L6;
        checkStateLoss();
        goto L12
    L6:
        if (this.mDestroyed == false) goto L10;
        throw new IllegalStateException("FragmentManager has been destroyed");
    L10:
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    boolean execPendingActions(boolean r4) {
        ensureExecReady(r4);
        boolean r0 = false;
    L4:
        if (generateOpsForPendingActions(this.mTmpRecords, this.mTmpIsPop) == false) goto L11;
        this.mExecutingActions = true;
        removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);     // Catch: Throwable -> L8
        cleanupExec();
        r0 = true;
    L8:
        th = move-exception;
        cleanupExec();
        throw th;
    L11:
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b();
        return r0;
    }

    void execSingleAction(@NonNull p r2, boolean r3) {
        if (r3 == true) goto L4;
    L8:
        ensureExecReady(r3);
        if (r2.a(this.mTmpRecords, this.mTmpIsPop) == false) goto L16;
        this.mExecutingActions = true;
        removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);     // Catch: Throwable -> L13
        cleanupExec();
    L13:
        th = move-exception;
        cleanupExec();
        throw th;
    L16:
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b();
        return;
    L4:
        if (this.mHost != null) goto L6;
        return;
    L6:
        if (this.mDestroyed == false) goto L8;
    }

    public boolean executePendingTransactions() {
        boolean r0 = execPendingActions(true);
        forcePostponedTransactions();
        return r0;
    }

    @Nullable
    Fragment findActiveFragment(@NonNull String r2) {
        return this.mFragmentStore.f(r2);
    }

    @Nullable
    public Fragment findFragmentById(@IdRes int r2) {
        return this.mFragmentStore.g(r2);
    }

    @Nullable
    public Fragment findFragmentByTag(@Nullable String r2) {
        return this.mFragmentStore.h(r2);
    }

    Fragment findFragmentByWho(@NonNull String r2) {
        return this.mFragmentStore.i(r2);
    }

    int getActiveFragmentCount() {
        return this.mFragmentStore.k();
    }

    @NonNull
    List<Fragment> getActiveFragments() {
        return this.mFragmentStore.m();
    }

    @NonNull
    public k getBackStackEntryAt(int r2) {
        return this.mBackStack.get(r2);
    }

    public int getBackStackEntryCount() {
        ArrayList<androidx.fragment.app.a> r0 = this.mBackStack;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @NonNull
    androidx.fragment.app.e getContainer() {
        return this.mContainer;
    }

    @Nullable
    public Fragment getFragment(@NonNull Bundle r5, @NonNull String r6) {
        String r7 = r5.getString(r6);
        if (r7 != null) goto L6;
        return null;
    L6:
        Fragment r0 = findActiveFragment(r7);
        if (r0 != null) goto L9;
        throwException(new IllegalStateException("Fragment no longer exists for key " + r6 + ": unique id " + r7));
    L9:
        return r0;
    }

    @NonNull
    public androidx.fragment.app.g getFragmentFactory() {
        androidx.fragment.app.g r0 = this.mFragmentFactory;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Fragment r1 = this.mParent;
        if (r1 == null) goto L10;
        return r1.mFragmentManager.getFragmentFactory();
    L10:
        return this.mHostFragmentFactory;
    }

    @NonNull
    androidx.fragment.app.r getFragmentStore() {
        return this.mFragmentStore;
    }

    @NonNull
    public List<Fragment> getFragments() {
        return this.mFragmentStore.o();
    }

    @NonNull
    androidx.fragment.app.h<?> getHost() {
        return this.mHost;
    }

    @NonNull
    LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    @NonNull
    androidx.fragment.app.j getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    @Nullable
    Fragment getParent() {
        return this.mParent;
    }

    @Nullable
    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    @NonNull
    y getSpecialEffectsControllerFactory() {
        y r0 = this.mSpecialEffectsControllerFactory;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Fragment r1 = this.mParent;
        if (r1 == null) goto L10;
        return r1.mFragmentManager.getSpecialEffectsControllerFactory();
    L10:
        return this.mDefaultSpecialEffectsControllerFactory;
    }

    @NonNull
    h0 getViewModelStore(@NonNull Fragment r2) {
        return this.mNonConfig.ef(r2);
    }

    void handleOnBackPressed() {
        execPendingActions(true);
        if (this.mOnBackPressedCallback.isEnabled() == false) goto L5;
        popBackStackImmediate();
        return;
    L5:
        this.mOnBackPressedDispatcher.c();
    }

    void hideFragment(@NonNull Fragment r3) {
        isLoggingEnabled(2);
        if (r3.mHidden == true) goto L6;
        r3.mHidden = true;
        r3.mHiddenChanged = true ^ r3.mHiddenChanged;
        setVisibleRemovingFragment(r3);
        return;
    }

    void invalidateMenuForFragment(@NonNull Fragment r2) {
        if (r2.mAdded == true) goto L5;
        return;
    L5:
        if (isMenuAvailable(r2) == false) goto L9;
        this.mNeedMenuInvalidate = true;
        return;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    boolean isParentMenuVisible(@Nullable Fragment r1) {
        if (r1 != null) goto L6;
        return true;
    L6:
        return r1.isMenuVisible();
    }

    boolean isPrimaryNavigation(@Nullable Fragment r4) {
        if (r4 != null) goto L5;
        return true;
    L5:
        FragmentManager r1 = r4.mFragmentManager;
        if (r4.equals(r1.getPrimaryNavigationFragment()) == true) goto L8;
    L10:
        return false;
    L8:
        if (isPrimaryNavigation(r1.mParent) == false) goto L10;
        return true;
    }

    boolean isStateAtLeast(int r2) {
        if (this.mCurState < r2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isStateSaved() {
        if (this.mStateSaved == false) goto L5;
    L8:
        return true;
    L5:
        if (this.mStopped == true) goto L8;
        return false;
    }

    void launchRequestPermissions(@NonNull Fragment r2, @NonNull String[] r3, int r4) {
        if (this.mRequestPermissions == null) goto L5;
        LaunchedFragmentInfo r0 = new LaunchedFragmentInfo(r2.mWho, r4);
        this.mLaunchedFragments.addLast(r0);
        this.mRequestPermissions.b(r3);
        return;
    L5:
        this.mHost.j(r2, r3, r4);
    }

    void launchStartActivityForResult(@NonNull Fragment r2, @SuppressLint({"UnknownNullness"}) Intent r3, int r4, @Nullable Bundle r5) {
        if (this.mStartActivityForResult == null) goto L9;
        LaunchedFragmentInfo r0 = new LaunchedFragmentInfo(r2.mWho, r4);
        this.mLaunchedFragments.addLast(r0);
        if (r3 == null) goto L8;
        if (r5 == null) goto L8;
        r3.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", r5);
    L8:
        this.mStartActivityForResult.b(r3);
        return;
    L9:
        this.mHost.m(r2, r3, r4, r5);
    }

    void launchStartIntentSenderForResult(@NonNull Fragment r11, @SuppressLint({"UnknownNullness"}) IntentSender r12, int r13, @Nullable Intent r14, int r15, int r16, int r17, @Nullable Bundle r18) throws IntentSender.SendIntentException {
        if (this.mStartIntentSenderForResult != null) goto L5;
        this.mHost.n(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    L5:
        if (r18 == null) goto L10;
        if (r14 != null) goto L8;
        Intent r2 = new Intent();
        r2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
    L9:
        isLoggingEnabled(2);
        r2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", r18);
    L11:
        IntentSenderRequest r3 = new IntentSenderRequest.b(r12).b(r2).c(r16, r15).a();
        LaunchedFragmentInfo r4 = new LaunchedFragmentInfo(r11.mWho, r13);
        this.mLaunchedFragments.addLast(r4);
        isLoggingEnabled(2);
        this.mStartIntentSenderForResult.b(r3);
        return;
    L8:
        r2 = r14;
        goto L9
    L10:
        r2 = r14;
        goto L11
    }

    void moveFragmentToExpectedState(@NonNull Fragment r5) {
        if (this.mFragmentStore.c(r5.mWho) == true) goto L6;
        isLoggingEnabled(3);
        return;
    L6:
        moveToState(r5);
        View r0 = r5.mView;
        if (r0 == null) goto L22;
        if (r5.mIsNewlyAdded == false) goto L22;
        if (r5.mContainer == null) goto L22;
        float r1 = r5.mPostponedAlpha;
        if (r1 <= 0.0f) goto L15;
        r0.setAlpha(r1);
    L15:
        r5.mPostponedAlpha = 0.0f;
        r5.mIsNewlyAdded = false;
        androidx.fragment.app.d.C0065d r2 = androidx.fragment.app.d.c(this.mHost.getContext(), r5, true, r5.getPopDirection());
        if (r2 == null) goto L22;
        Animation r3 = r2.a;
        if (r3 == null) goto L20;
        r5.mView.startAnimation(r3);
        goto L22
    L20:
        r2.b.setTarget(r5.mView);
        r2.b.start();
    L22:
        if (r5.mHiddenChanged == false) goto L25;
        completeShowHideFragment(r5);
        return;
    }

    void moveToState(int r4, boolean r5) {
        if (this.mHost == null) goto L5;
    L9:
        if (r5 == false) goto L11;
    L13:
        this.mCurState = r4;
        if (USE_STATE_MANAGER == false) goto L16;
        this.mFragmentStore.s();
    L34:
        startPendingDeferredFragments();
        if (this.mNeedMenuInvalidate == false) goto L48;
        androidx.fragment.app.h<?> r6 = this.mHost;
        if (r6 != null) goto L39;
        return;
    L39:
        if (this.mCurState != 7) goto L50;
        r6.o();
        this.mNeedMenuInvalidate = false;
        return;
    L50:
        return;
    L48:
        return;
    L16:
        Iterator<Fragment> r7 = this.mFragmentStore.o().iterator();
    L18:
        if (r7.hasNext() == false) goto L20;
        moveFragmentToExpectedState(r7.next());
        goto L18
    L20:
        Iterator<androidx.fragment.app.p> r8 = this.mFragmentStore.l().iterator();
    L22:
        if (r8.hasNext() == false) goto L34;
        androidx.fragment.app.p r0 = r8.next();
        Fragment r1 = r0.k();
        if (r1.mIsNewlyAdded == true) goto L27;
        moveFragmentToExpectedState(r1);
    L27:
        if (r1.mRemoving == true) goto L29;
    L31:
        boolean r2 = false;
    L32:
        if (r2 == false) goto L22;
        this.mFragmentStore.r(r0);
        goto L22
    L29:
        if (r1.isInBackStack() == true) goto L31;
        r2 = true;
        goto L32
    L11:
        if (r4 != this.mCurState) goto L13;
        return;
    L5:
        if (r4 == (-1)) goto L9;
        throw new IllegalStateException("No activity");
    }

    void moveToState(@NonNull Fragment r2) {
        moveToState(r2, this.mCurState);
    }

    void moveToState(@NonNull Fragment r10, int r11) {
        androidx.fragment.app.p r0 = this.mFragmentStore.n(r10.mWho);
        int r1 = 1;
        if (r0 != null) goto L6;
        r0 = new androidx.fragment.app.p(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, r10);
        r0.u(1);
    L6:
        if (r10.mFromLayout == true) goto L8;
    L12:
        int r12 = Math.min(r11, r0.d());
        int r2 = r10.mState;
        if (r2 > r12) goto L40;
        if (r2 < r12) goto L16;
    L18:
        int r3 = r10.mState;
        if (r3 == (-1)) goto L26;
        if (r3 == 0) goto L28;
        if (r3 == 1) goto L30;
        if (r3 == 2) goto L34;
        if (r3 == 4) goto L36;
        if (r3 != 5) goto L96;
    L38:
        if (r12 <= 5) goto L96;
        r0.p();
    L96:
        if (r10.mState == r12) goto L99;
        isLoggingEnabled(3);
        r10.mState = r12;
        return;
    L99:
        return;
    L36:
        if (r12 <= 4) goto L38;
        r0.v();
    L34:
        if (r12 <= 2) goto L36;
        r0.a();
    L30:
        if (r12 <= (-1)) goto L32;
        r0.j();
    L32:
        if (r12 <= 1) goto L34;
        r0.f();
    L28:
        if (r12 <= 0) goto L30;
        r0.e();
        goto L30
    L26:
        if (r12 <= (-1)) goto L28;
        r0.c();
        goto L28
    L16:
        if (this.mExitAnimationCancellationSignals.isEmpty() == true) goto L18;
        cancelExitAnimation(r10);
        goto L18
    L40:
        if (r2 <= r12) goto L96;
        if (r2 == 0) goto L91;
        if (r2 == 1) goto L86;
        if (r2 == 2) goto L61;
        if (r2 == 4) goto L53;
        if (r2 != 5) goto L47;
    L51:
        if (r12 >= 5) goto L53;
        r0.w();
        goto L53
    L47:
        if (r2 != 7) goto L96;
        if (r12 >= 7) goto L51;
        r0.n();
    L53:
        if (r12 >= 4) goto L61;
        isLoggingEnabled(3);
        if (r10.mView == null) goto L61;
        if (this.mHost.k(r10) == false) goto L61;
        if (r10.mSavedViewState != null) goto L61;
        r0.t();
    L61:
        if (r12 >= 2) goto L86;
        androidx.fragment.app.d.C0065d r4 = null;
        View r6 = r10.mView;
        if (r6 == null) goto L84;
        ViewGroup r7 = r10.mContainer;
        if (r7 == null) goto L84;
        r7.endViewTransition(r6);
        r10.mView.clearAnimation();
        if (r10.isRemovingParent() == true) goto L84;
        if (this.mCurState > (-1)) goto L71;
    L77:
        r10.mPostponedAlpha = 0.0f;
        ViewGroup r5 = r10.mContainer;
        View r8 = r10.mView;
        if (r4 == null) goto L80;
        androidx.fragment.app.d.a(r10, r4, this.mFragmentTransitionCallback);
    L80:
        r5.removeView(r8);
        isLoggingEnabled(2);
        if (r5 == r10.mContainer) goto L84;
        return;
    L71:
        if (this.mDestroyed == true) goto L77;
        if (r10.mView.getVisibility() != 0) goto L77;
        if (r10.mPostponedAlpha < 0.0f) goto L77;
        r4 = androidx.fragment.app.d.c(this.mHost.getContext(), r10, false, r10.getPopDirection());
    L84:
        if (this.mExitAnimationCancellationSignals.get(r10) != null) goto L86;
        r0.h();
    L86:
        if (r12 >= 1) goto L91;
        if (this.mExitAnimationCancellationSignals.get(r10) != null) goto L92;
        r0.g();
    L92:
        if (r1 >= 0) goto L94;
        r0.i();
    L94:
        r12 = r1;
    L91:
        r1 = r12;
        goto L92
    L8:
        if (r10.mInLayout == false) goto L12;
        if (r10.mState != 2) goto L12;
        r11 = Math.max(r11, 2);
        goto L12
    }

    void noteStateNotSaved() {
        if (this.mHost != null) goto L5;
        return;
    L5:
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.m0if(false);
        Iterator<Fragment> r0 = this.mFragmentStore.o().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Fragment r1 = r0.next();
        if (r1 == null) goto L7;
        r1.noteStateNotSaved();
        goto L7
    }

    void onContainerAvailable(@NonNull FragmentContainerView r6) {
        Iterator<androidx.fragment.app.p> r0 = this.mFragmentStore.l().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        androidx.fragment.app.p r1 = r0.next();
        Fragment r2 = r1.k();
        if (r2.mContainerId != r6.getId()) goto L4;
        View r3 = r2.mView;
        if (r3 == null) goto L4;
        if (r3.getParent() != null) goto L4;
        r2.mContainer = r6;
        r1.b();
        goto L4
    }

    @NonNull
    @RestrictTo
    @Deprecated
    public s openTransaction() {
        return beginTransaction();
    }

    void performPendingDeferredStart(@NonNull androidx.fragment.app.p r3) {
        Fragment r0 = r3.k();
        if (r0.mDeferStart == true) goto L5;
        return;
    L5:
        if (this.mExecutingActions == false) goto L8;
        this.mHavePendingDeferredStart = true;
        return;
    L8:
        r0.mDeferStart = false;
        if (USE_STATE_MANAGER == false) goto L11;
        r3.m();
        return;
    L11:
        moveToState(r0);
    }

    public void popBackStack() {
        enqueueAction(new q(this, null, -1, 0), false);
    }

    public void popBackStack(int r3, int r4) {
        if (r3 < 0) goto L6;
        enqueueAction(new q(this, null, r3, r4), false);
        return;
    L6:
        throw new IllegalArgumentException("Bad id: " + r3);
    }

    public void popBackStack(@Nullable String r3, int r4) {
        enqueueAction(new q(this, r3, -1, r4), false);
    }

    public boolean popBackStackImmediate() {
        return popBackStackImmediate(null, -1, 0);
    }

    public boolean popBackStackImmediate(int r3, int r4) {
        if (r3 < 0) goto L6;
        return popBackStackImmediate(null, r3, r4);
    L6:
        throw new IllegalArgumentException("Bad id: " + r3);
    }

    public boolean popBackStackImmediate(@Nullable String r2, int r3) {
        return popBackStackImmediate(r2, -1, r3);
    }

    boolean popBackStackState(@NonNull ArrayList<androidx.fragment.app.a> r6, @NonNull ArrayList<Boolean> r7, @Nullable String r8, int r9, int r10) {
        ArrayList<androidx.fragment.app.a> r0 = this.mBackStack;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r8 != null) goto L14;
        if (r9 >= 0) goto L14;
        if ((r10 & 1) != 0) goto L14;
        int r11 = r0.size() - 1;
        if (r11 >= 0) goto L13;
        return false;
    L13:
        r6.add(this.mBackStack.remove(r11));
        r7.add(Boolean.TRUE);
    L51:
        return true;
    L14:
        if (r8 != null) goto L18;
        if (r9 >= 0) goto L18;
        int r12 = -1;
    L46:
        if (r12 != (this.mBackStack.size() - 1)) goto L48;
        return false;
    L48:
        int r13 = this.mBackStack.size() - 1;
    L49:
        if (r13 <= r12) goto L51;
        r6.add(this.mBackStack.remove(r13));
        r7.add(Boolean.TRUE);
        r13 = r13 - 1;
    L18:
        int r1 = r0.size() - 1;
    L19:
        if (r1 < 0) goto L30;
        androidx.fragment.app.a r3 = this.mBackStack.get(r1);
        if (r8 != null) goto L23;
    L25:
        if (r9 < 0) goto L29;
        if (r9 == r3.v) goto L30;
    L29:
        r1 = r1 - 1;
        goto L19
    L23:
        if (r8.equals(r3.A()) == false) goto L25;
    L30:
        if (r1 >= 0) goto L33;
        return false;
    L33:
        if ((r10 & 1) == 0) goto L44;
    L34:
        r1 = r1 - 1;
        if (r1 < 0) goto L44;
        androidx.fragment.app.a r14 = this.mBackStack.get(r1);
        if (r8 == null) goto L40;
        if (r8.equals(r14.A()) == true) goto L34;
    L40:
        if (r9 < 0) goto L44;
        if (r9 == r14.v) goto L34;
    L44:
        r12 = r1;
        goto L46
    }

    public void putFragment(@NonNull Bundle r4, @NonNull String r5, @NonNull Fragment r6) {
        if (r6.mFragmentManager == this) goto L5;
        throwException(new IllegalStateException("Fragment " + r6 + " is not currently in the FragmentManager"));
    L5:
        r4.putString(r5, r6.mWho);
    }

    public void registerFragmentLifecycleCallbacks(@NonNull m r2, boolean r3) {
        this.mLifecycleCallbacksDispatcher.o(r2, r3);
    }

    void removeCancellationSignal(@NonNull Fragment r2, @NonNull androidx.core.os.a r3) {
        HashSet<androidx.core.os.a> r0 = this.mExitAnimationCancellationSignals.get(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.remove(r3) == true) goto L7;
        return;
    L7:
        if (r0.isEmpty() == false) goto L14;
        this.mExitAnimationCancellationSignals.remove(r2);
        if (r2.mState >= 5) goto L15;
        destroyFragmentView(r2);
        moveToState(r2);
        return;
    L15:
        return;
    }

    void removeFragment(@NonNull Fragment r4) {
        isLoggingEnabled(2);
        boolean r0 = !r4.isInBackStack();
        if (r4.mDetached == false) goto L5;
        if (r0 == true) goto L5;
        return;
    L5:
        this.mFragmentStore.t(r4);
        if (isMenuAvailable(r4) == false) goto L8;
        this.mNeedMenuInvalidate = true;
    L8:
        r4.mRemoving = true;
        setVisibleRemovingFragment(r4);
    }

    public void removeFragmentOnAttachListener(@NonNull androidx.fragment.app.n r2) {
        this.mOnAttachListeners.remove(r2);
    }

    public void removeOnBackStackChangedListener(@NonNull o r2) {
        ArrayList<o> r0 = this.mBackStackChangeListeners;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    void removeRetainedFragment(@NonNull Fragment r2) {
        this.mNonConfig.gf(r2);
    }

    void restoreAllState(@Nullable Parcelable r3, @Nullable androidx.fragment.app.l r4) {
        if ((this.mHost instanceof i0) == false) goto L5;
        throwException(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
    L5:
        this.mNonConfig.hf(r4);
        restoreSaveState(r3);
    }

    void restoreSaveState(@Nullable Parcelable r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        FragmentManagerState r11 = (FragmentManagerState) r10;
        if (r11.mActive != null) goto L7;
        return;
    L7:
        this.mFragmentStore.u();
        Iterator<FragmentState> r0 = r11.mActive.iterator();
    L9:
        if (r0.hasNext() == false) goto L17;
        FragmentState r8 = r0.next();
        if (r8 == null) goto L9;
        Fragment r1 = this.mNonConfig.Ze(r8.mWho);
        if (r1 == null) goto L15;
        isLoggingEnabled(2);
        androidx.fragment.app.p r3 = new androidx.fragment.app.p(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, r1, r8);
    L16:
        r3.k().mFragmentManager = this;
        isLoggingEnabled(2);
        r3.o(this.mHost.getContext().getClassLoader());
        this.mFragmentStore.q(r3);
        r3.u(this.mCurState);
        goto L9
    L15:
        r3 = new androidx.fragment.app.p(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.getContext().getClassLoader(), getFragmentFactory(), r8);
        goto L16
    L17:
        Iterator<Fragment> r2 = this.mNonConfig.cf().iterator();
    L19:
        if (r2.hasNext() == false) goto L23;
        Fragment r4 = r2.next();
        if (this.mFragmentStore.c(r4.mWho) == true) goto L19;
        isLoggingEnabled(2);
        this.mNonConfig.gf(r4);
        r4.mFragmentManager = this;
        androidx.fragment.app.p r5 = new androidx.fragment.app.p(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, r4);
        r5.u(1);
        r5.m();
        r4.mRemoving = true;
        r5.m();
        goto L19
    L23:
        this.mFragmentStore.v(r11.mAdded);
        int r6 = 0;
        if (r11.mBackStack == null) goto L32;
        this.mBackStack = new ArrayList(r11.mBackStack.length);
        int r7 = 0;
    L26:
        BackStackState[] r9 = r11.mBackStack;
        if (r7 >= r9.length) goto L33;
        androidx.fragment.app.a r12 = r9[r7].instantiate(this);
        if (isLoggingEnabled(2) == false) goto L31;
        PrintWriter r13 = new PrintWriter(new x("FragmentManager"));
        r12.w("  ", r13, false);
        r13.close();
    L31:
        this.mBackStack.add(r12);
        r7 = r7 + 1;
    L33:
        this.mBackStackIndex.set(r11.mBackStackIndex);
        String r14 = r11.mPrimaryNavActiveWho;
        if (r14 == null) goto L36;
        Fragment r15 = findActiveFragment(r14);
        this.mPrimaryNav = r15;
        dispatchParentPrimaryNavigationFragmentChanged(r15);
    L36:
        ArrayList<String> r16 = r11.mResultKeys;
        if (r16 != null) goto L39;
    L41:
        this.mLaunchedFragments = new ArrayDeque(r11.mLaunchedFragments);
        return;
    L39:
        if (r6 >= r16.size()) goto L41;
        Bundle r17 = r11.mResults.get(r6);
        r17.setClassLoader(this.mHost.getContext().getClassLoader());
        this.mResults.put(r16.get(r6), r17);
        r6 = r6 + 1;
        goto L39
    L32:
        this.mBackStack = null;
        goto L33
    }

    @Deprecated
    androidx.fragment.app.l retainNonConfig() {
        if ((this.mHost instanceof i0) == false) goto L6;
        throwException(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
    L6:
        return this.mNonConfig.df();
    }

    Parcelable saveAllState() {
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.m0if(true);
        ArrayList<FragmentState> r0 = this.mFragmentStore.w();
        BackStackState[] r3 = null;
        if (r0.isEmpty() == false) goto L6;
        isLoggingEnabled(2);
        return null;
    L6:
        ArrayList<String> r1 = this.mFragmentStore.x();
        ArrayList<androidx.fragment.app.a> r4 = this.mBackStack;
        if (r4 == null) goto L13;
        int r5 = r4.size();
        if (r5 <= 0) goto L13;
        r3 = new BackStackState[r5];
        int r6 = 0;
    L11:
        if (r6 >= r5) goto L13;
        r3[r6] = new BackStackState(this.mBackStack.get(r6));
        isLoggingEnabled(2);
        r6 = r6 + 1;
    L13:
        FragmentManagerState r2 = new FragmentManagerState();
        r2.mActive = r0;
        r2.mAdded = r1;
        r2.mBackStack = r3;
        r2.mBackStackIndex = this.mBackStackIndex.get();
        Fragment r7 = this.mPrimaryNav;
        if (r7 == null) goto L16;
        r2.mPrimaryNavActiveWho = r7.mWho;
    L16:
        r2.mResultKeys.addAll(this.mResults.keySet());
        r2.mResults.addAll(this.mResults.values());
        r2.mLaunchedFragments = new ArrayList(this.mLaunchedFragments);
        return r2;
    }

    @Nullable
    public Fragment.SavedState saveFragmentInstanceState(@NonNull Fragment r5) {
        androidx.fragment.app.p r0 = this.mFragmentStore.n(r5.mWho);
        if (r0 != null) goto L5;
    L6:
        throwException(new IllegalStateException("Fragment " + r5 + " is not currently in the FragmentManager"));
    L8:
        return r0.r();
    L5:
        if (r0.k().equals(r5) == true) goto L8;
        goto L6
    }

    void scheduleCommit() {
        ArrayList<p> r0 = this.mPendingActions;
        monitor-enter(r0);
        ArrayList<r> r1 = this.mPostponedTransactions;     // Catch: Throwable -> L18
        boolean r2 = false;
        if (r1 != null) goto L7;
    L9:
        boolean r3 = false;
    L11:
        if (this.mPendingActions.size() != 1) goto L13;
        r2 = true;
    L13:
        if (r3 == true) goto L15;
        if (r2 == true) goto L15;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L15:
        this.mHost.f().removeCallbacks(this.mExecCommit);     // Catch: Throwable -> L18
        this.mHost.f().post(this.mExecCommit);     // Catch: Throwable -> L18
        updateOnBackPressedCallbackEnabled();     // Catch: Throwable -> L18
        goto L16
    L7:
        if (r1.isEmpty() == true) goto L9;
        r3 = true;
    L18:
        th = move-exception;
        throw th;
    }

    void setExitAnimationOrder(@NonNull Fragment r2, boolean r3) {
        ViewGroup r4 = getFragmentContainer(r2);
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r4 instanceof FragmentContainerView) == false) goto L9;
        ((FragmentContainerView) r4).setDrawDisappearingViewsLast(!r3);
        return;
    }

    public void setFragmentFactory(@NonNull androidx.fragment.app.g r1) {
        this.mFragmentFactory = r1;
    }

    public final void setFragmentResult(@NonNull String r3, @NonNull Bundle r4) {
        n r0 = this.mResultListeners.get(r3);
        if (r0 != null) goto L5;
    L7:
        this.mResults.put(r3, r4);
        return;
    L5:
        if (r0.b(Lifecycle.State.STARTED) == false) goto L7;
        r0.a(r3, r4);
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void setFragmentResultListener(@NonNull final String r4, @NonNull androidx.lifecycle.n r5, @NonNull final androidx.fragment.app.o r6) {
        final Lifecycle r7 = r5.getLifecycle();
        if (r7.b() != Lifecycle.State.DESTROYED) goto L5;
        return;
    L5:
        androidx.lifecycle.l r0 = new AnonymousClass6(this, r4, r6, r7);
        r7.a(r0);
        n r8 = this.mResultListeners.put(r4, new n(r7, r6, r0));
        if (r8 == null) goto L9;
        r8.c();
        return;
    }

    void setMaxLifecycle(@NonNull Fragment r3, @NonNull Lifecycle.State r4) {
        if (r3.equals(findActiveFragment(r3.mWho)) == false) goto L11;
        if (r3.mHost != null) goto L7;
    L8:
        r3.mMaxState = r4;
        return;
    L7:
        if (r3.mFragmentManager == this) goto L8;
    L11:
        throw new IllegalArgumentException("Fragment " + r3 + " is not an active fragment of FragmentManager " + this);
    }

    void setPrimaryNavigationFragment(@Nullable Fragment r4) {
        if (r4 != null) goto L4;
    L12:
        Fragment r0 = this.mPrimaryNav;
        this.mPrimaryNav = r4;
        dispatchParentPrimaryNavigationFragmentChanged(r0);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
        return;
    L4:
        if (r4.equals(findActiveFragment(r4.mWho)) == false) goto L11;
        if (r4.mHost == null) goto L12;
        if (r4.mFragmentManager == this) goto L12;
    L11:
        throw new IllegalArgumentException("Fragment " + r4 + " is not an active fragment of FragmentManager " + this);
    }

    void setSpecialEffectsControllerFactory(@NonNull y r1) {
        this.mSpecialEffectsControllerFactory = r1;
    }

    void showFragment(@NonNull Fragment r2) {
        isLoggingEnabled(2);
        if (r2.mHidden == false) goto L6;
        r2.mHidden = false;
        r2.mHiddenChanged = !r2.mHiddenChanged;
        return;
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append("FragmentManager{");
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append(" in ");
        Fragment r1 = this.mParent;
        if (r1 == null) goto L6;
        r0.append(r1.getClass().getSimpleName());
        r0.append("{");
        Object r2 = this.mParent;
    L5:
        r0.append(Integer.toHexString(System.identityHashCode(r2)));
        r0.append("}");
    L10:
        r0.append("}}");
        return r0.toString();
    L6:
        androidx.fragment.app.h<?> r3 = this.mHost;
        if (r3 == null) goto L9;
        r0.append(r3.getClass().getSimpleName());
        r0.append("{");
        r2 = this.mHost;
        goto L5
    L9:
        r0.append("null");
        goto L10
    }

    public void unregisterFragmentLifecycleCallbacks(@NonNull m r2) {
        this.mLifecycleCallbacksDispatcher.p(r2);
    }
}
