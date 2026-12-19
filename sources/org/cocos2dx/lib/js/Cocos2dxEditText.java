package org.cocos2dx.lib.js;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxEditText extends EditText {
    private boolean mIsMultiLine;
    private OnCocos2dxEditTextListener mListener;
    private TextWatcher mTextWatcher;

    public interface OnCocos2dxEditTextListener {
        void afterTextChanged(String r1);

        void onHideKeyboard();
    }

    public Cocos2dxEditText(Context r1) {
        super(r1);
        this.mIsMultiLine = false;
        this.mTextWatcher = null;
    }

    public Cocos2dxEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mIsMultiLine = false;
        this.mTextWatcher = null;
    }

    public static /* synthetic */ OnCocos2dxEditTextListener access$000(Cocos2dxEditText r0) {
        return r0.mListener;
    }

    public static /* synthetic */ boolean access$100(Cocos2dxEditText r0) {
        return r0.mIsMultiLine;
    }

    private void addListeners() {
        setOnEditorActionListener(new AnonymousClass2(this));
        addTextChangedListener(this.mTextWatcher);
    }

    private void removeListeners() {
        setOnEditorActionListener(null);
        removeTextChangedListener(this.mTextWatcher);
    }

    private void setInputType(String r2, boolean r3) {
        if (r2.contentEquals("text") == false) goto L8;
        if (r3 == false) goto L6;
        int r4 = 131073;
    L10:
        setInputType(r4);
        return;
    L6:
        r4 = 1;
        goto L10
    L8:
        if (r2.contentEquals("email") == false) goto L12;
        r4 = 32;
        goto L10
    L12:
        if (r2.contentEquals("number") == false) goto L15;
        r4 = 2;
        goto L10
    L15:
        if (r2.contentEquals("phone") == false) goto L18;
        r4 = 3;
        goto L10
    L18:
        if (r2.contentEquals("password") == false) goto L20;
        r4 = 129;
        goto L10
    L20:
        Log.e("Cocos2dxEditText", "unknown input type " + r2);
    }

    public void hide() {
        removeListeners();
    }

    public void init(OnCocos2dxEditTextListener r1) {
        this.mListener = r1;
        this.mTextWatcher = new AnonymousClass1(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int r2, KeyEvent r3) {
        if (r2 != 4) goto L5;
        OnCocos2dxEditTextListener r4 = this.mListener;
        if (r4 == null) goto L11;
        r4.onHideKeyboard();
        return true;
    L11:
        return true;
    L5:
        return super.onKeyPreIme(r2, r3);
    }

    public void show(String r2, int r3, boolean r4, boolean r5, String r6) {
        Log.i("Cocos2dxEditText", "show: maxLength: " + r3 + ", defaultValue: " + r2);
        this.mIsMultiLine = r4;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(r3)});
        setInputType(r6, this.mIsMultiLine);
        setText(r2);
        setSelection(r2.length());     // Catch: IndexOutOfBoundsException -> L5
    L7:
        requestFocus();
        addListeners();
        return;
    L5:
        e = move-exception;
        Log.e("Cocos2dxEditText", "Cocos2dxEditBox.show: setSelection failed!", e);
        goto L7
    }
}
