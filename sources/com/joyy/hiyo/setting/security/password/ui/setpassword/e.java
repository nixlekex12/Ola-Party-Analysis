package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class e implements InputConnection {

    @NotNull
    private final InputConnection a;

    @NotNull
    private final AppCompatEditText b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ e a;

        public a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "mockDeleteEvent", new Object[0]);
            KeyEvent r1 = new KeyEvent(0, 67);
            e.a(this.a).dispatchKeyEvent(r1);
            com.yy.base.taskexecutor.u.X(new b(this.a), 50);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ e a;

        public b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            KeyEvent r0 = new KeyEvent(1, 67);
            e.a(this.a).dispatchKeyEvent(r0);
        }
    }

    public e(@NotNull InputConnection r2, @NotNull AppCompatEditText r3) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        Intrinsics.checkNotNullParameter(r3, "editText");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ AppCompatEditText a(e r0) {
        return r0.b;
    }

    private final void b() {
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        return this.a.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int r2) {
        return this.a.clearMetaKeyStates(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        d.a(this.a);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo r2) {
        return this.a.commitCompletion(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@NonNull @NotNull InputContentInfo r2, int r3, @Nullable @org.jetbrains.annotations.Nullable Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        return com.joyy.hiyo.setting.security.password.ui.setpassword.a.a(this.a, r2, r3, r4);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo r2) {
        return this.a.commitCorrection(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence r2, int r3) {
        return this.a.commitText(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int r4, int r5) {
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "deleteSurroundingText: " + r4 + ", " + r5, new Object[0]);
        if (r5 != 0) goto L6;
        b();
    L6:
        return this.a.deleteSurroundingText(r4, r5);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
        return c.a(this.a, r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "endBatchEdit", new Object[0]);
        return this.a.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        return this.a.finishComposingText();
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int r2) {
        return this.a.getCursorCapsMode(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest r2, int r3) {
        return this.a.getExtractedText(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    @Nullable
    @org.jetbrains.annotations.Nullable
    public Handler getHandler() {
        return com.joyy.hiyo.setting.security.password.ui.setpassword.b.a(this.a);
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int r2) {
        return this.a.getSelectedText(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    @Nullable
    @org.jetbrains.annotations.Nullable
    public CharSequence getTextAfterCursor(int r2, int r3) {
        return this.a.getTextAfterCursor(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    @Nullable
    @org.jetbrains.annotations.Nullable
    public CharSequence getTextBeforeCursor(int r2, int r3) {
        return this.a.getTextBeforeCursor(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int r2) {
        return this.a.performContextMenuAction(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int r2) {
        return this.a.performEditorAction(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String r2, Bundle r3) {
        return this.a.performPrivateCommand(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean r2) {
        return this.a.reportFullscreenMode(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int r2) {
        return this.a.requestCursorUpdates(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent r2) {
        return this.a.sendKeyEvent(r2);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int r2, int r3) {
        return this.a.setComposingRegion(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence r2, int r3) {
        return this.a.setComposingText(r2, r3);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int r2, int r3) {
        return this.a.setSelection(r2, r3);
    }
}
