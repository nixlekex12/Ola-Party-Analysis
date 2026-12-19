package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;

/* JADX INFO: loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private int mBackStackId;
    private boolean mCancelable;
    private boolean mCreatingDialog;

    @Nullable
    private Dialog mDialog;
    private boolean mDialogCreated;
    private Runnable mDismissRunnable;
    private boolean mDismissed;
    private Handler mHandler;
    private androidx.lifecycle.u<androidx.lifecycle.n> mObserver;
    private DialogInterface.OnCancelListener mOnCancelListener;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private boolean mShownByMe;
    private boolean mShowsDialog;
    private int mStyle;
    private int mTheme;
    private boolean mViewDestroyed;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            c.access$100(this.a).onDismiss(c.access$000(this.a));
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(@Nullable DialogInterface r2) {
            if (c.access$000(this.a) == null) goto L6;
            c r3 = this.a;
            r3.onCancel(c.access$000(r3));
            return;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC0064c implements DialogInterface.OnDismissListener {
        final /* synthetic */ c a;

        DialogInterfaceOnDismissListenerC0064c(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(@Nullable DialogInterface r2) {
            if (c.access$000(this.a) == null) goto L6;
            c r3 = this.a;
            r3.onDismiss(c.access$000(r3));
            return;
        }
    }

    class d implements androidx.lifecycle.u<androidx.lifecycle.n> {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void a(androidx.lifecycle.n r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (c.access$200(this.a) == false) goto L13;
            View r3 = this.a.requireView();
            if (r3.getParent() != null) goto L11;
            if (c.access$000(this.a) == null) goto L14;
            FragmentManager.isLoggingEnabled(3);
            c.access$000(this.a).setContentView(r3);
            return;
        L14:
            return;
        L11:
            throw new IllegalStateException("DialogFragment can not be attached to a container view");
        }

        @Override // androidx.lifecycle.u
        @SuppressLint({"SyntheticAccessor"})
        public /* bridge */ /* synthetic */ void onChanged(androidx.lifecycle.n r1) {
            a(r1);
        }
    }

    class e extends androidx.fragment.app.e {
        final /* synthetic */ androidx.fragment.app.e a;
        final /* synthetic */ c b;

        e(c r1, androidx.fragment.app.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.fragment.app.e
        @Nullable
        public View c(int r2) {
            if (this.a.d() == false) goto L7;
            return this.a.c(r2);
        L7:
            return this.b.onFindViewById(r2);
        }

        @Override // androidx.fragment.app.e
        public boolean d() {
            if (this.a.d() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.b.onHasView() == true) goto L8;
            return false;
        }
    }

    public c() {
        this.mDismissRunnable = new a(this);
        this.mOnCancelListener = new b(this);
        this.mOnDismissListener = new DialogInterfaceOnDismissListenerC0064c(this);
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new d(this);
        this.mDialogCreated = false;
    }

    public c(@LayoutRes int r2) {
        super(r2);
        this.mDismissRunnable = new a(this);
        this.mOnCancelListener = new b(this);
        this.mOnDismissListener = new DialogInterfaceOnDismissListenerC0064c(this);
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new d(this);
        this.mDialogCreated = false;
    }

    static /* synthetic */ Dialog access$000(c r0) {
        return r0.mDialog;
    }

    static /* synthetic */ DialogInterface.OnDismissListener access$100(c r0) {
        return r0.mOnDismissListener;
    }

    static /* synthetic */ boolean access$200(c r0) {
        return r0.mShowsDialog;
    }

    private void dismissInternal(boolean r4, boolean r5) {
        if (this.mDismissed == false) goto L5;
        return;
    L5:
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog r1 = this.mDialog;
        if (r1 == null) goto L13;
        r1.setOnDismissListener(null);
        this.mDialog.dismiss();
        if (r5 == true) goto L13;
        if (Looper.myLooper() != this.mHandler.getLooper()) goto L12;
        onDismiss(this.mDialog);
        goto L13
    L12:
        this.mHandler.post(this.mDismissRunnable);
    L13:
        this.mViewDestroyed = true;
        if (this.mBackStackId < 0) goto L16;
        getParentFragmentManager().popBackStack(this.mBackStackId, 1);
        this.mBackStackId = -1;
        return;
    L16:
        s r6 = getParentFragmentManager().beginTransaction();
        r6.o(this);
        if (r4 == false) goto L19;
        r6.i();
        return;
    L19:
        r6.h();
    }

    private void prepareDialog(@Nullable Bundle r4) {
        if (this.mShowsDialog == true) goto L6;
        return;
    L6:
        if (this.mDialogCreated == false) goto L20;
        return;
    L20:
        this.mCreatingDialog = true;     // Catch: Throwable -> L16
        Dialog r5 = onCreateDialog(r4);     // Catch: Throwable -> L16
        this.mDialog = r5;     // Catch: Throwable -> L16
        if (this.mShowsDialog == false) goto L14;
        setupDialog(r5, this.mStyle);     // Catch: Throwable -> L16
        Context r6 = getContext();     // Catch: Throwable -> L16
        if ((r6 instanceof Activity) == false) goto L13;
        this.mDialog.setOwnerActivity((Activity) r6);     // Catch: Throwable -> L16
    L13:
        this.mDialog.setCancelable(this.mCancelable);     // Catch: Throwable -> L16
        this.mDialog.setOnCancelListener(this.mOnCancelListener);     // Catch: Throwable -> L16
        this.mDialog.setOnDismissListener(this.mOnDismissListener);     // Catch: Throwable -> L16
        this.mDialogCreated = true;     // Catch: Throwable -> L16
    L15:
        this.mCreatingDialog = false;
        return;
    L14:
        this.mDialog = null;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        this.mCreatingDialog = false;
        throw th;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    androidx.fragment.app.e createFragmentContainer() {
        return new e(this, super.createFragmentContainer());
    }

    public void dismiss() {
        dismissInternal(false, false);
    }

    public void dismissAllowingStateLoss() {
        dismissInternal(true, false);
    }

    @Nullable
    public Dialog getDialog() {
        return this.mDialog;
    }

    public boolean getShowsDialog() {
        return this.mShowsDialog;
    }

    @StyleRes
    public int getTheme() {
        return this.mTheme;
    }

    public boolean isCancelable() {
        return this.mCancelable;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onAttach(@NonNull Context r2) {
        super.onAttach(r2);
        getViewLifecycleOwnerLiveData().k(this.mObserver);
        if (this.mShownByMe == true) goto L6;
        this.mDismissed = false;
        return;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface r1) {
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onCreate(@Nullable Bundle r4) {
        super.onCreate(r4);
        this.mHandler = new Handler();
        if (this.mContainerId != 0) goto L5;
        boolean r0 = true;
    L6:
        this.mShowsDialog = r0;
        if (r4 == null) goto L10;
        this.mStyle = r4.getInt("android:style", 0);
        this.mTheme = r4.getInt("android:theme", 0);
        this.mCancelable = r4.getBoolean("android:cancelable", true);
        this.mShowsDialog = r4.getBoolean("android:showsDialog", this.mShowsDialog);
        this.mBackStackId = r4.getInt("android:backStackId", -1);
        return;
    L10:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NonNull
    @MainThread
    public Dialog onCreateDialog(@Nullable Bundle r3) {
        FragmentManager.isLoggingEnabled(3);
        return new Dialog(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onDestroyView() {
        super.onDestroyView();
        Dialog r0 = this.mDialog;
        if (r0 == null) goto L9;
        this.mViewDestroyed = true;
        r0.setOnDismissListener(null);
        this.mDialog.dismiss();
        if (this.mDismissed == true) goto L7;
        onDismiss(this.mDialog);
    L7:
        this.mDialog = null;
        this.mDialogCreated = false;
        return;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onDetach() {
        super.onDetach();
        if (this.mShownByMe == false) goto L5;
    L7:
        getViewLifecycleOwnerLiveData().o(this.mObserver);
        return;
    L5:
        if (this.mDismissed == true) goto L7;
        this.mDismissed = true;
        goto L7
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface r1) {
        if (this.mViewDestroyed == true) goto L6;
        FragmentManager.isLoggingEnabled(3);
        dismissInternal(true, true);
        return;
    }

    @Nullable
    View onFindViewById(int r2) {
        Dialog r0 = this.mDialog;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.findViewById(r2);
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public LayoutInflater onGetLayoutInflater(@Nullable Bundle r4) {
        LayoutInflater r0 = super.onGetLayoutInflater(r4);
        if (this.mShowsDialog == false) goto L12;
        if (this.mCreatingDialog == true) goto L12;
        prepareDialog(r4);
        FragmentManager.isLoggingEnabled(2);
        Dialog r5 = this.mDialog;
        if (r5 != null) goto L10;
        return r0;
    L10:
        return r0.cloneInContext(r5.getContext());
    L12:
        if (FragmentManager.isLoggingEnabled(2) == false) goto L14;
        toString();
    L14:
        return r0;
    }

    boolean onHasView() {
        return this.mDialogCreated;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onSaveInstanceState(@NonNull Bundle r4) {
        super.onSaveInstanceState(r4);
        Dialog r0 = this.mDialog;
        if (r0 == null) goto L5;
        Bundle r1 = r0.onSaveInstanceState();
        r1.putBoolean("android:dialogShowing", false);
        r4.putBundle("android:savedDialogState", r1);
    L5:
        int r2 = this.mStyle;
        if (r2 == 0) goto L8;
        r4.putInt("android:style", r2);
    L8:
        int r3 = this.mTheme;
        if (r3 == 0) goto L11;
        r4.putInt("android:theme", r3);
    L11:
        boolean r5 = this.mCancelable;
        if (r5 == true) goto L14;
        r4.putBoolean("android:cancelable", r5);
    L14:
        boolean r6 = this.mShowsDialog;
        if (r6 == true) goto L17;
        r4.putBoolean("android:showsDialog", r6);
    L17:
        int r7 = this.mBackStackId;
        if (r7 == (-1)) goto L21;
        r4.putInt("android:backStackId", r7);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onStart() {
        super.onStart();
        Dialog r0 = this.mDialog;
        if (r0 == null) goto L6;
        this.mViewDestroyed = false;
        r0.show();
        View r1 = this.mDialog.getWindow().getDecorView();
        j0.a(r1, this);
        k0.a(r1, this);
        androidx.savedstate.c.a(r1, this);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onStop() {
        super.onStop();
        Dialog r0 = this.mDialog;
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    @Override // androidx.fragment.app.Fragment
    @MainThread
    public void onViewStateRestored(@Nullable Bundle r2) {
        super.onViewStateRestored(r2);
        if (this.mDialog == null) goto L9;
        if (r2 == null) goto L10;
        Bundle r3 = r2.getBundle("android:savedDialogState");
        if (r3 == null) goto L11;
        this.mDialog.onRestoreInstanceState(r3);
        return;
    L11:
        return;
    L10:
        return;
    }

    @Override // androidx.fragment.app.Fragment
    void performCreateView(@NonNull LayoutInflater r1, @Nullable ViewGroup r2, @Nullable Bundle r3) {
        super.performCreateView(r1, r2, r3);
        if (this.mView == null) goto L5;
        return;
    L5:
        if (this.mDialog == null) goto L12;
        if (r3 == null) goto L13;
        Bundle r4 = r3.getBundle("android:savedDialogState");
        if (r4 == null) goto L14;
        this.mDialog.onRestoreInstanceState(r4);
        return;
    L14:
        return;
    L13:
        return;
    }

    @NonNull
    public final Dialog requireDialog() {
        Dialog r0 = getDialog();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void setCancelable(boolean r2) {
        this.mCancelable = r2;
        Dialog r0 = this.mDialog;
        if (r0 == null) goto L6;
        r0.setCancelable(r2);
        return;
    }

    public void setShowsDialog(boolean r1) {
        this.mShowsDialog = r1;
    }

    public void setStyle(int r2, @StyleRes int r3) {
        FragmentManager.isLoggingEnabled(2);
        this.mStyle = r2;
        if (r2 != 2) goto L5;
    L6:
        this.mTheme = R.style.Theme.Panel;
    L7:
        if (r3 == 0) goto L10;
        this.mTheme = r3;
        return;
    L10:
        return;
    L5:
        if (r2 != 3) goto L7;
        goto L6
    }

    @RestrictTo
    public void setupDialog(@NonNull Dialog r3, int r4) {
        if (r4 != 1) goto L5;
    L12:
        r3.requestWindowFeature(1);
        return;
    L5:
        if (r4 == 2) goto L12;
        if (r4 != 3) goto L14;
        Window r5 = r3.getWindow();
        if (r5 == null) goto L12;
        r5.addFlags(24);
        goto L12
    }

    public int show(@NonNull s r3, @Nullable String r4) {
        this.mDismissed = false;
        this.mShownByMe = true;
        r3.e(this, r4);
        this.mViewDestroyed = false;
        int r5 = r3.h();
        this.mBackStackId = r5;
        return r5;
    }

    public void show(@NonNull FragmentManager r2, @Nullable String r3) {
        this.mDismissed = false;
        this.mShownByMe = true;
        s r4 = r2.beginTransaction();
        r4.e(this, r3);
        r4.h();
    }

    public void showNow(@NonNull FragmentManager r2, @Nullable String r3) {
        this.mDismissed = false;
        this.mShownByMe = true;
        s r4 = r2.beginTransaction();
        r4.e(this, r3);
        r4.j();
    }
}
