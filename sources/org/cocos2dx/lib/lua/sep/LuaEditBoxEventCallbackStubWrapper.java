package org.cocos2dx.lib.lua.sep;

import android.os.RemoteException;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventCallback;
import org.cocos2dx.lib.lua.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.common.LuaLauncherManager;

/* JADX INFO: loaded from: classes12.dex */
public class LuaEditBoxEventCallbackStubWrapper extends LuaEditBoxEventCallback.Stub {
    public LuaEditBoxEventCallbackStubWrapper() {
    }

    public static /* synthetic */ void Z(int r0, String r1, int r2) {
        lambda$editBoxEditingChanged$1(r0, r1, r2);
    }

    public static /* synthetic */ void a0(int r0) {
        lambda$editBoxEditingDidBegin$0(r0);
    }

    public static /* synthetic */ void b0(int r0) {
        lambda$keyboardAdjustPan$4(r0);
    }

    public static /* synthetic */ void c0(int r0, int r1) {
        lambda$keyboardHeightChanged$3(r0, r1);
    }

    public static /* synthetic */ void d0(int r0, String r1, int r2) {
        lambda$editBoxEditingDidEnd$2(r0, r1, r2);
    }

    private static /* synthetic */ void lambda$editBoxEditingChanged$1(int r0, String r1, int r2) {
        Cocos2dxEditBoxHelper.editBoxEditingChanged(r0, r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("LuaEditBoxEvent", "editBoxEditingChanged", th);
    }

    private static /* synthetic */ void lambda$editBoxEditingDidBegin$0(int r2) {
        Cocos2dxEditBoxHelper.editBoxEditingDidBegin(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("LuaEditBoxEvent", "editBoxEditingDidBegin", th);
    }

    private static /* synthetic */ void lambda$editBoxEditingDidEnd$2(int r0, String r1, int r2) {
        Cocos2dxEditBoxHelper.editBoxEditingDidEnd(r0, r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("LuaEditBoxEvent", "editBoxEditingDidEnd", th);
    }

    private static /* synthetic */ void lambda$keyboardAdjustPan$4(int r2) {
        Cocos2dxEditBoxHelper.keyboardAdjustPan(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("LuaEditBoxEvent", "keyboardAdjustPan", th);
    }

    private static /* synthetic */ void lambda$keyboardHeightChanged$3(int r1, int r2) {
        Cocos2dxEditBoxHelper.keyboardHeightChanged(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("LuaEditBoxEvent", "keyboardHeightChanged", th);
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
    public void editBoxEditingChanged(final int r3, final String r4, final int r5) {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new c(r3, r4, r5));
        return;
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
    public void editBoxEditingDidBegin(final int r3) {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new b(r3));
        return;
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
    public void editBoxEditingDidEnd(final int r3, final String r4, final int r5) {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new e(r3, r4, r5));
        return;
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
    public void keyboardAdjustPan(final int r3) throws RemoteException {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new d(r3));
        return;
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
    public void keyboardHeightChanged(final int r3, final int r4) {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new a(r3, r4));
        return;
    }
}
