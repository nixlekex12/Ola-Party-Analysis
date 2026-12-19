package org.cocos2dx.lib.lua;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.lua.widget.LuaEditBox;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxTextInputWrapper implements TextWatcher, TextView.OnEditorActionListener {
    private static final String TAG = null;
    private EventCallback mEventCallback;
    private String mOriginText;
    private String mText;
    private Handler sHandler;

    public interface EventCallback {
        Context getAndroidContext();

        LuaEditBox getCocos2dxEditText();

        void requestViewFocus();

        void restoreSystemUiVisibility();
    }

    static {
        TAG = Cocos2dxTextInputWrapper.class.getSimpleName();
    }

    public Cocos2dxTextInputWrapper(EventCallback r1) {
        initHandler();
        setEventCallback(r1);
    }

    public static /* synthetic */ EventCallback access$000(Cocos2dxTextInputWrapper r0) {
        return r0.mEventCallback;
    }

    public static /* synthetic */ String access$100() {
        return TAG;
    }

    private boolean isFullScreenEdit() {
        return ((InputMethodManager) this.mEventCallback.getAndroidContext().getSystemService("input_method")).isFullscreenMode();
    }

    private void sendMessage(Message r2) {
        Handler r0 = this.sHandler;
        if (r0 != null) goto L6;
        Log.e(TAG, "Cocos2dxTextInputWrapper sendMessage, null sHandler");
        return;
    L6:
        r0.sendMessage(r2);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable r5) {
        if (isFullScreenEdit() == false) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r0 >= this.mText.length()) goto L15;
        if (r1 >= r5.length()) goto L15;
        if (this.mText.charAt(r0) != r5.charAt(r1)) goto L15;
        r0 = r0 + 1;
        r1 = r1 + 1;
    L15:
        if (r0 >= this.mText.length()) goto L18;
        Cocos2dxEditBoxHelper.deleteBackward();
        r0 = r0 + 1;
        goto L15
    L18:
        if ((r5.length() - r1) <= 0) goto L20;
        Cocos2dxEditBoxHelper.insertText(r5.subSequence(r1, r5.length()).toString());
    L20:
        this.mText = r5.toString();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        this.mText = r1.toString();
    }

    public void close() {
        Message r0 = new Message();
        r0.what = 3;
        r0.obj = Cocos2dxEditBoxHelper.getContentText();
        sendMessage(r0);
    }

    public void initHandler() {
        if (this.sHandler == null) goto L5;
        return;
    L5:
        this.sHandler = new AnonymousClass1(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView r2, int r3, KeyEvent r4) {
        EventCallback r5 = this.mEventCallback;
        if (r5 == null) goto L5;
        LuaEditBox r6 = r5.getCocos2dxEditText();
    L6:
        if (r6 != r2) goto L22;
        if (isFullScreenEdit() == false) goto L22;
        String r7 = this.mOriginText;
        if (r7 == null) goto L14;
        int r8 = r7.length();
    L12:
        if (r8 <= 0) goto L14;
        Cocos2dxEditBoxHelper.deleteBackward();
        r8 = r8 - 1;
    L14:
        String r9 = r2.getText().toString();
        if (r9.compareTo("") != 0) goto L18;
        r9 = "\n";
    L18:
        if ('\n' == r9.charAt(r9.length() - 1)) goto L20;
        r9 = r9 + '\n';
    L20:
        Cocos2dxEditBoxHelper.insertText(r9);
    L22:
        if (r3 != 6) goto L29;
        EventCallback r10 = this.mEventCallback;
        if (r10 == null) goto L30;
        r10.requestViewFocus();
        return false;
    L30:
        return false;
    L29:
        return false;
    L5:
        r6 = null;
        goto L6
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
    }

    public void open() {
        Message r0 = new Message();
        r0.what = 2;
        r0.obj = Cocos2dxEditBoxHelper.getContentText();
        sendMessage(r0);
    }

    public void setEventCallback(EventCallback r1) {
        this.mEventCallback = r1;
    }

    public void setOriginText(String r1) {
        this.mOriginText = r1;
    }
}
