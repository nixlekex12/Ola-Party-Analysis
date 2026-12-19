package com.yy.hiyo.channel.creator.lock.gridpasswordview.imebugfixer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes7.dex */
public class ImeDelBugFixedEditText extends YYEditText {
    private a f;

    public interface a {
        void a();
    }

    private class b extends InputConnectionWrapper {
        final /* synthetic */ ImeDelBugFixedEditText a;

        public b(ImeDelBugFixedEditText r1, InputConnection r2, boolean r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int r3, int r4) {
            if (r3 != 1) goto L13;
            if (r4 != 0) goto L13;
            if (sendKeyEvent(new KeyEvent(0, 67)) == true) goto L8;
        L10:
            return false;
        L8:
            if (sendKeyEvent(new KeyEvent(1, 67)) == false) goto L10;
            return true;
        L13:
            return super.deleteSurroundingText(r3, r4);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent r3) {
            if (r3.getAction() != 0) goto L11;
            if (r3.getKeyCode() != 67) goto L11;
            if (ImeDelBugFixedEditText.g(this.a) == null) goto L11;
            ImeDelBugFixedEditText.g(this.a).a();
            return true;
        L11:
            return super.sendKeyEvent(r3);
        }
    }

    public ImeDelBugFixedEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public ImeDelBugFixedEditText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ a g(ImeDelBugFixedEditText r0) {
        return r0.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r3) {
        return new b(this, super.onCreateInputConnection(r3), true);
    }

    public void setDelKeyEventListener(a r1) {
        this.f = r1;
    }
}
