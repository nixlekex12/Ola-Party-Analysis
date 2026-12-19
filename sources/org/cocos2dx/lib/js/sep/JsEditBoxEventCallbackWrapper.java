package org.cocos2dx.lib.js.sep;

import org.cocos2dx.lib.JsEditBoxEventCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.common.IJsEditBoxEventCallback;

/* JADX INFO: loaded from: classes12.dex */
public class JsEditBoxEventCallbackWrapper implements IJsEditBoxEventCallback {
    private final JsEditBoxEventCallback mCallback;

    public JsEditBoxEventCallbackWrapper(JsEditBoxEventCallback r1) {
        this.mCallback = r1;
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardComplete(int r2, String r3) {
        this.mCallback.onKeyboardComplete(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardComplete", th);
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardConfirm(int r2, String r3) {
        this.mCallback.onKeyboardConfirm(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardConfirm", th);
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardInput(int r2, String r3) {
        this.mCallback.onKeyboardInput(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardInput", th);
    }
}
