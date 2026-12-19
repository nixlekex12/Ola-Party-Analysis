package com.yy.weight.edit;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.ToastUtils;

/* JADX INFO: loaded from: classes10.dex */
public class FixEditTextView extends YYEditText {
    private b f;
    private c g;

    private class a extends InputConnectionWrapper {
        final /* synthetic */ FixEditTextView a;

        public a(FixEditTextView r1, InputConnection r2, boolean r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int r3, int r4) {
            if (r3 != 1) goto L9;
            if (r4 != 0) goto L9;
            if (FixEditTextView.g(this.a) == null) goto L9;
            FixEditTextView.g(this.a).f(false);
        L9:
            return super.deleteSurroundingText(r3, r4);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent r3) {
            if (r3.getAction() != 0) goto L10;
            if (r3.getKeyCode() != 67) goto L10;
            if (FixEditTextView.g(this.a) == null) goto L10;
            FixEditTextView.g(this.a).f(true);
        L10:
            return super.sendKeyEvent(r3);
        }
    }

    public interface b {
        void f(boolean r1);
    }

    public interface c {
        void a();
    }

    public FixEditTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public FixEditTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ b g(FixEditTextView r0) {
        return r0.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void h() {
        this.f = null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r3) {
        return new a(this, super.onCreateInputConnection(r3), true);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r4) {
        if (Build.VERSION.SDK_INT >= 26) goto L13;
        super.onDraw(r4);
        return;
    L13:
        super.onDraw(r4);     // Catch: IndexOutOfBoundsException -> L6
        return;
    L6:
        e = move-exception;
        if (g.f == false) goto L10;
        ToastUtils.q(getContext(), "FixEditTextView ondraw IndexOutOfBoundsException", 1);
    L10:
        m.d("FixEditTextView", "FixEditTextView ondraw, exception:", new Object[]{e.toString()});
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int r5) {
        if (r5 != 16908322) goto L11;
        c r0 = this.g;     // Catch: IllegalArgumentException -> L12
        if (r0 == null) goto L9;
        r0.a();     // Catch: IllegalArgumentException -> L12
        return true;
    L9:
        return super.onTextContextMenuItem(r5);
    L11:
        return super.onTextContextMenuItem(r5);
    L12:
        e = move-exception;
        if (g.f == true) goto L17;
        m.c("FixEditTextView", "onTextContextMenuItem", e, new Object[0]);
        return false;
    L17:
        throw e;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        return super.onTouchEvent(r5);
    L4:
        e = move-exception;
        if (g.f == true) goto L13;
        String r0 = e.getMessage();
        if (r0 != null) goto L10;
    L12:
        return false;
    L10:
        if (r0.contains("SelectionStartHandleView.showAtLocation") == false) goto L12;
        m.c("FixEditTextView", "onTouchEvent", e, new Object[0]);
        goto L12
    L13:
        throw e;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        return super.performLongClick();
    L4:
        e = move-exception;
        m.d("FixEdit", "Exception on long click, exception:", new Object[]{e.toString()});
        return false;
    }

    public void setDelKeyEventListener(b r1) {
        this.f = r1;
    }

    public void setTextPasteCallback(c r1) {
        this.g = r1;
    }
}
