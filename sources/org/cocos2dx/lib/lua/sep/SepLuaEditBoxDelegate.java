package org.cocos2dx.lib.lua.sep;

import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventListener;
import org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;

/* JADX INFO: loaded from: classes12.dex */
public class SepLuaEditBoxDelegate implements ILuaEditBoxHelperDelegate {
    private final LuaEditBoxEventListener mEventListener;

    public SepLuaEditBoxDelegate(LuaEditBoxEventListener r1) {
        this.mEventListener = r1;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeIMEKeyboard() {
        this.mEventListener.closeIMEKeyboard();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setEditBoxViewRect", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeKeyboard(boolean r3) {
        this.mEventListener.closeKeyboard(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "closeKeyboard", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeKeyboard(boolean r2, int r3) {
        this.mEventListener.closeKeyboardWithAction(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "closeKeyboard", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void openIMEKeyboard() {
        this.mEventListener.openIMEKeyboard();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setEditBoxViewRect", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void openKeyBoard(int r16, int r17, int r18, int r19, int r20, float r21, int r22, int r23, int r24, int r25, String r26, int r27) {
        this.mEventListener.openKeyBoard(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "openKeyBoard", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setEditBoxViewRect(int r2, int r3, int r4, int r5) {
        this.mEventListener.setEditBoxViewRect(r2, r3, r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setEditBoxViewRect", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setEventCallback(ILuaEditBoxEventCallback r1) {
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setFont(int r2, String r3, float r4) {
        this.mEventListener.setFont(r2, r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setFont", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setFontColor(int r7, int r8, int r9, int r10, int r11) {
        this.mEventListener.setFontColor(r7, r8, r9, r10, r11);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setFontColor", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setInputFlag(int r3) {
        this.mEventListener.setInputFlag(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setInputFlag", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setInputMode(int r2, int r3) {
        this.mEventListener.setInputMode(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setInputMode", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setMaxLength(int r3) {
        this.mEventListener.setMaxLength(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setMaxLength", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setMaxLines(int r3) {
        this.mEventListener.setMaxLines(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setMaxLines", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setPlaceHolderText(int r2, String r3) {
        this.mEventListener.setPlaceHolderText(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setPlaceHolderText", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setPlaceHolderTextColor(int r7, int r8, int r9, int r10, int r11) {
        this.mEventListener.setPlaceHolderTextColor(r7, r8, r9, r10, r11);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setPlaceHolderTextColor", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setReturnType(int r2, int r3) {
        this.mEventListener.setReturnType(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setReturnType", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setText(String r3) {
        this.mEventListener.setText(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setText", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setTextHorizontalAlignment(int r2, int r3) {
        this.mEventListener.setTextHorizontalAlignment(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setTextHorizontalAlignment", th);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setVisible(boolean r3) {
        this.mEventListener.setVisible(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLuaEditBoxDelegate", "setVisible", th);
    }
}
