package org.cocos2dx.lib.lua.common;

/* JADX INFO: loaded from: classes12.dex */
public interface ILuaEditBoxHelperDelegate {
    void closeIMEKeyboard();

    void closeKeyboard(boolean r1);

    void closeKeyboard(boolean r1, int r2);

    void openIMEKeyboard();

    void openKeyBoard(int r1, int r2, int r3, int r4, int r5, float r6, int r7, int r8, int r9, int r10, String r11, int r12);

    void setEditBoxViewRect(int r1, int r2, int r3, int r4);

    void setEventCallback(ILuaEditBoxEventCallback r1);

    void setFont(int r1, String r2, float r3);

    void setFontColor(int r1, int r2, int r3, int r4, int r5);

    void setInputFlag(int r1);

    void setInputMode(int r1, int r2);

    void setMaxLength(int r1);

    void setMaxLines(int r1);

    void setPlaceHolderText(int r1, String r2);

    void setPlaceHolderTextColor(int r1, int r2, int r3, int r4, int r5);

    void setReturnType(int r1, int r2);

    void setText(String r1);

    void setTextHorizontalAlignment(int r1, int r2);

    void setVisible(boolean r1);
}
