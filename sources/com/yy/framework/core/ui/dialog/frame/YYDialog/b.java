package com.yy.framework.core.ui.dialog.frame.YYDialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.yy.base.logger.m;
import com.yy.base.utils.a0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Dialog {
    private static DialogInterface.OnCancelListener sCancelListener;
    private static ArrayList<WeakReference<Dialog>> sDialogs;
    private static DialogInterface.OnDismissListener sDismissListener;
    private static e sOnDialogShowCallback;
    private static boolean sOtherPopShowing;
    private int dialogId;
    private DialogInterface.OnCancelListener mCancelListener;
    private DialogInterface.OnDismissListener mDismissListener;

    class a implements DialogInterface.OnCancelListener {
        final /* synthetic */ DialogInterface.OnCancelListener a;
        final /* synthetic */ b b;

        a(b r1, DialogInterface.OnCancelListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            if (b.m() == null) goto L5;
            b.m().onCancel(r2);
        L5:
            DialogInterface.OnCancelListener r0 = this.a;
            if (r0 == null) goto L8;
            r0.onCancel(r2);
        L8:
            b.i(this.b, null);
        }
    }

    /* JADX INFO: renamed from: com.yy.framework.core.ui.dialog.frame.YYDialog.b$b, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC0857b implements DialogInterface.OnDismissListener {
        final /* synthetic */ DialogInterface.OnDismissListener a;
        final /* synthetic */ b b;

        DialogInterfaceOnDismissListenerC0857b(b r1, DialogInterface.OnDismissListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            b.deleteShowDialog(this.b);
            if (b.n() == null) goto L5;
            b.n().onDismiss(r2);
        L5:
            DialogInterface.OnDismissListener r0 = this.a;
            if (r0 == null) goto L8;
            r0.onDismiss(r2);
        L8:
            b.l(this.b, null);
        }
    }

    class c implements DialogInterface.OnDismissListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
        }
    }

    class d implements DialogInterface.OnCancelListener {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
        }
    }

    public interface e {
        void a(Dialog r1);

        void b(Dialog r1);
    }

    static {
        sDialogs = new ArrayList();
        sOtherPopShowing = false;
    }

    public b(@NonNull Context r1) {
        super(r1);
        this.dialogId = -1;
        removeWindowBackground();
    }

    public b(@NonNull Context r1, @StyleRes int r2) {
        super(r1, r2);
        this.dialogId = -1;
        removeWindowBackground();
    }

    protected b(@NonNull Context r1, boolean r2, @Nullable DialogInterface.OnCancelListener r3) {
        super(r1, r2, r3);
        this.dialogId = -1;
        removeWindowBackground();
    }

    public static synchronized void addShowDialog(Dialog r4) {
        monitor-enter(b.class);
        boolean r1 = false;
        Iterator<WeakReference<Dialog>> r2 = sDialogs.iterator();     // Catch: Throwable -> L19
    L7:
        if (r2.hasNext() == false) goto L12;
        Dialog r3 = r2.next().get();     // Catch: Throwable -> L19
        if (r3 == null) goto L7;
        if (r3 != r4) goto L7;
        r1 = true;
    L12:
        if (r1 == true) goto L14;
        sDialogs.add(new WeakReference(r4));     // Catch: Throwable -> L19
    L14:
        e r5 = sOnDialogShowCallback;     // Catch: Throwable -> L19
        if (r5 == null) goto L17;
        r5.b(r4);     // Catch: Throwable -> L19
    L17:
        monitor-exit(b.class);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public static synchronized void deleteShowDialog(Dialog r4) {
        monitor-enter(b.class);
        Iterator<WeakReference<Dialog>> r1 = sDialogs.iterator();     // Catch: Throwable -> L16
    L6:
        if (r1.hasNext() == false) goto L11;
        WeakReference<Dialog> r2 = r1.next();     // Catch: Throwable -> L16
        Dialog r3 = r2.get();     // Catch: Throwable -> L16
        if (r3 == null) goto L6;
        if (r3 != r4) goto L6;
        sDialogs.remove(r2);     // Catch: Throwable -> L16
    L11:
        e r5 = sOnDialogShowCallback;     // Catch: Throwable -> L16
        if (r5 == null) goto L14;
        r5.a(r4);     // Catch: Throwable -> L16
    L14:
        monitor-exit(b.class);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public static DialogInterface.OnDismissListener getGlobalDismissListener() {
        return sDismissListener;
    }

    public static DialogInterface.OnCancelListener getGlobalListener() {
        return sCancelListener;
    }

    public static synchronized boolean hasDialogShowing() {
        monitor-enter(b.class);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (sOtherPopShowing == false) goto L9;
        m.l("YYDialog", "has other popWindow showing", new Object[0]);     // Catch: Throwable -> L20
        monitor-exit(b.class);
        return true;
    L9:
        Iterator<WeakReference<Dialog>> r1 = sDialogs.iterator();     // Catch: Throwable -> L20
    L11:
        if (r1.hasNext() == false) goto L18;
        Dialog r4 = r1.next().get();     // Catch: Throwable -> L20
        if (r4 == null) goto L11;
        if (r4.isShowing() == false) goto L11;
        monitor-exit(b.class);
        return true;
    L18:
        monitor-exit(b.class);
        return false;
    }

    public static synchronized void hideAllDialog() {
        monitor-enter(b.class);
        Iterator<WeakReference<Dialog>> r1 = sDialogs.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L13;
        Dialog r2 = r1.next().get();     // Catch: Throwable -> L15
        if (r2 == null) goto L6;
        if (r2.isShowing() == false) goto L6;
        r2.dismiss();     // Catch: Throwable -> L15
        goto L6
    L13:
        monitor-exit(b.class);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void i(b r0, DialogInterface.OnCancelListener r1) {
        r0.mCancelListener = r1;
    }

    static /* bridge */ /* synthetic */ void l(b r0, DialogInterface.OnDismissListener r1) {
        r0.mDismissListener = r1;
    }

    static /* bridge */ /* synthetic */ DialogInterface.OnCancelListener m() {
        return sCancelListener;
    }

    static /* bridge */ /* synthetic */ DialogInterface.OnDismissListener n() {
        return sDismissListener;
    }

    private void removeWindowBackground() {
        if (getWindow() == null) goto L6;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setGravity(17);
        return;
    }

    public static void setGlobalDialogCancelListener(DialogInterface.OnCancelListener r0) {
        sCancelListener = r0;
    }

    public static void setGlobalDialogDismissListener(DialogInterface.OnDismissListener r0) {
        sDismissListener = r0;
    }

    public static void setOnDialogShowCallback(e r0) {
        sOnDialogShowCallback = r0;
    }

    public static void setOtherPopShowing(boolean r0) {
        sOtherPopShowing = r0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View r0 = getCurrentFocus();
        if ((r0 instanceof EditText) == false) goto L5;
        a0.b(getContext(), r0);
    L5:
        super.dismiss();
    }

    public DialogInterface.OnCancelListener getCancellistener() {
        return this.mCancelListener;
    }

    public int getDialogId() {
        return this.dialogId;
    }

    public DialogInterface.OnDismissListener getDismisslistener() {
        return this.mDismissListener;
    }

    public void setDialogID(int r1) {
        this.dialogId = r1;
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(@Nullable DialogInterface.OnCancelListener r2) {
        this.mCancelListener = r2;
        super.setOnCancelListener(new a(this, r2));
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(@Nullable DialogInterface.OnDismissListener r2) {
        this.mDismissListener = r2;
        super.setOnDismissListener(new DialogInterfaceOnDismissListenerC0857b(this, r2));
    }

    @Override // android.app.Dialog
    public void show() {
        addShowDialog(this);
        if (this.mDismissListener != null) goto L6;
        setOnDismissListener(new c(this));
    L6:
        if (this.mCancelListener != null) goto L13;
        setOnCancelListener(new d(this));
    L13:
        super.show();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("YYDialog", e);
    }
}
