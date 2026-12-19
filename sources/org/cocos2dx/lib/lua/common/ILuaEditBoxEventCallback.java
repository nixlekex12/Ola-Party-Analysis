package org.cocos2dx.lib.lua.common;

/* JADX INFO: loaded from: classes12.dex */
public interface ILuaEditBoxEventCallback {
    void editBoxEditingChanged(int r1, String r2, int r3);

    void editBoxEditingDidBegin(int r1);

    void editBoxEditingDidEnd(int r1, String r2, int r3);

    void keyboardAdjustPan(int r1);

    void keyboardHeightChanged(int r1, int r2);

    void setBottomMargin(int r1);

    void setSoftKeyboardShown(boolean r1);
}
