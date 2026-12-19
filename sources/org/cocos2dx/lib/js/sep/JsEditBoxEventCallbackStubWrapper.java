package org.cocos2dx.lib.js.sep;

import org.cocos2dx.lib.JsEditBoxEventCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;

/* JADX INFO: loaded from: classes12.dex */
public class JsEditBoxEventCallbackStubWrapper extends JsEditBoxEventCallback.Stub {
    public JsEditBoxEventCallbackStubWrapper() {
    }

    public static /* synthetic */ void Z(int r0, String r1) {
        lambda$onKeyboardConfirm$2(r0, r1);
    }

    public static /* synthetic */ void a0(int r0, String r1) {
        lambda$onKeyboardInput$0(r0, r1);
    }

    public static /* synthetic */ void b0(int r0, String r1) {
        lambda$onKeyboardComplete$1(r0, r1);
    }

    private static /* synthetic */ void lambda$onKeyboardComplete$1(int r1, String r2) {
        Cocos2dxEditBox.nativeOnKeyboardComplete(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardComplete", th);
    }

    private static /* synthetic */ void lambda$onKeyboardConfirm$2(int r1, String r2) {
        Cocos2dxEditBox.nativeOnKeyboardConfirm(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardConfirm", th);
    }

    private static /* synthetic */ void lambda$onKeyboardInput$0(int r1, String r2) {
        Cocos2dxEditBox.nativeOnKeyboardInput(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("JsEditBoxEvent", "onKeyboardInput", th);
    }

    @Override // org.cocos2dx.lib.JsEditBoxEventCallback
    public void onKeyboardComplete(final int r2, final String r3) {
        Cocos2dxHelper.runOnEngineLogic(r2, new a(r2, r3));
    }

    @Override // org.cocos2dx.lib.JsEditBoxEventCallback
    public void onKeyboardConfirm(final int r2, final String r3) {
        Cocos2dxHelper.runOnEngineLogic(r2, new b(r2, r3));
    }

    @Override // org.cocos2dx.lib.JsEditBoxEventCallback
    public void onKeyboardInput(final int r2, final String r3) {
        Cocos2dxHelper.runOnEngineLogic(r2, new c(r2, r3));
    }
}
