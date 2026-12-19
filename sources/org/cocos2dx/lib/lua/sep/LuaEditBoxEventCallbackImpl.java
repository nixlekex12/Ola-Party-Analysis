package org.cocos2dx.lib.lua.sep;

import android.os.DeadObjectException;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventCallback;
import org.cocos2dx.lib.common.sep.service.YYRtServiceHelper;
import org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback;

/* JADX INFO: loaded from: classes12.dex */
public class LuaEditBoxEventCallbackImpl implements ILuaEditBoxEventCallback {
    private final LuaEditBoxEventCallback mCallback;

    public LuaEditBoxEventCallbackImpl(LuaEditBoxEventCallback r1) {
        this.mCallback = r1;
    }

    private void handleDeadObjExc() {
        YYRtServiceHelper.checkMainProcessAliveAndKill();
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void editBoxEditingChanged(int r3, String r4, int r5) {
        this.mCallback.editBoxEditingChanged(r3, r4, r5);     // Catch: Throwable -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl_DEADOBJ", "editBoxEditingChanged", e);
        handleDeadObjExc();
        return;
    L5:
        th = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl", "editBoxEditingChanged", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void editBoxEditingDidBegin(int r3) {
        this.mCallback.editBoxEditingDidBegin(r3);     // Catch: Throwable -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl_DEADOBJ", "EditBoxEditingDidBegin", e);
        handleDeadObjExc();
        return;
    L5:
        th = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl", "EditBoxEditingDidBegin", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void editBoxEditingDidEnd(int r3, String r4, int r5) {
        this.mCallback.editBoxEditingDidEnd(r3, r4, r5);     // Catch: Throwable -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl_DEADOBJ", "editBoxEditingDidEnd", e);
        handleDeadObjExc();
        return;
    L5:
        th = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl", "editBoxEditingDidEnd", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void keyboardAdjustPan(int r3) {
        this.mCallback.keyboardAdjustPan(r3);     // Catch: Throwable -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl_DEADOBJ", "keyboardAdjustPan", e);
        handleDeadObjExc();
        return;
    L5:
        th = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl", "keyboardAdjustPan", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void keyboardHeightChanged(int r3, int r4) {
        this.mCallback.keyboardHeightChanged(r3, r4);     // Catch: Throwable -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl_DEADOBJ", "keyboardHeightChanged", e);
        handleDeadObjExc();
        return;
    L5:
        th = move-exception;
        Log.e("LuaEditBoxEventCallbackImpl", "keyboardHeightChanged", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void setBottomMargin(int r1) {
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
    public void setSoftKeyboardShown(boolean r1) {
    }
}
