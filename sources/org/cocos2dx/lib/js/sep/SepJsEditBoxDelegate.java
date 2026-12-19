package org.cocos2dx.lib.js.sep;

import org.cocos2dx.lib.JsEditBoxEventListener;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.common.IJsEditBoxNativeEventDelegate;

/* JADX INFO: loaded from: classes12.dex */
public class SepJsEditBoxDelegate implements IJsEditBoxNativeEventDelegate {
    private final JsEditBoxEventListener listener;

    public SepJsEditBoxDelegate(JsEditBoxEventListener r1) {
        this.listener = r1;
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxNativeEventDelegate
    public void hideEditBox(int r3) {
        this.listener.hideEditBox(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepJsEditBoxDelegate", "hideEditBox", th);
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxNativeEventDelegate
    public void showEditBox(int r9, String r10, int r11, boolean r12, boolean r13, String r14, String r15) {
        this.listener.showEditBox(r9, r10, r11, r12, r13, r14, r15);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepJsEditBoxDelegate", "showEdit", th);
    }
}
