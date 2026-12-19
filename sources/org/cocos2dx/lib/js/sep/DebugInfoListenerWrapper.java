package org.cocos2dx.lib.js.sep;

import org.cocos2dx.lib.JsDebugInfoListener;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class DebugInfoListenerWrapper extends JsDebugInfoListener.Stub {
    private final JsDebugInfoListener listener;

    public DebugInfoListenerWrapper(JsDebugInfoListener r1) {
        this.listener = r1;
    }

    @Override // org.cocos2dx.lib.JsDebugInfoListener
    public void onDisableBatchGLCommandsToNative() {
        this.listener.onDisableBatchGLCommandsToNative();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("DebugInfoListenerWrapper", "onDisableBatchGLCommandsToNative", th);
    }

    @Override // org.cocos2dx.lib.JsDebugInfoListener
    public void onFPSUpdated(float r3) {
        this.listener.onFPSUpdated(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("DebugInfoListenerWrapper", "onFPSUpdated", th);
    }

    @Override // org.cocos2dx.lib.JsDebugInfoListener
    public void onGameInfoUpdated(int r2, String r3) {
        this.listener.onGameInfoUpdated(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("DebugInfoListenerWrapper", "onGameInfoUpdated", th);
    }

    @Override // org.cocos2dx.lib.JsDebugInfoListener
    public void onJSBInvocationCountUpdated(int r3) {
        this.listener.onJSBInvocationCountUpdated(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("DebugInfoListenerWrapper", "onJSBInvocationCountUpdated", th);
    }

    @Override // org.cocos2dx.lib.JsDebugInfoListener
    public void onOpenDebugView() {
        this.listener.onOpenDebugView();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("DebugInfoListenerWrapper", "onOpenDebugView", th);
    }
}
