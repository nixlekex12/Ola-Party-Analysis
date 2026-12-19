package org.cocos2dx.lib.lua;

import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;
import org.cocos2dx.lib.lua.gl.LuaCocos2dxRender;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxEditBoxHelper {
    private static volatile ILuaEditBoxHelperDelegate sDelegate;

    static {
    }

    public Cocos2dxEditBoxHelper() {
    }

    public static /* synthetic */ void a(int r0) {
        lambda$setMaxLines$7(r0);
    }

    public static /* synthetic */ void b(int r0, int r1) {
        lambda$setReturnType$10(r0, r1);
    }

    public static /* synthetic */ void c(boolean r0, int r1) {
        lambda$closeKeyboard$1(r0, r1);
    }

    public static void clear() {
        Log.i("Cocos2dxEditBoxHelper", "clear-begin");
        sDelegate = null;
        Log.i("Cocos2dxEditBoxHelper", "clear-end");
    }

    public static void closeIMEKeyboard() {
        YYRtExecutor.postToMain(new o());
    }

    public static void closeKeyboard(boolean r1) {
        closeKeyboard(true, -1);
    }

    public static void closeKeyboard(final boolean r1, final int r2) {
        YYRtExecutor.postToMain(new l(r1, r2));
    }

    public static /* synthetic */ void d(String r0) {
        lambda$setText$9(r0);
    }

    public static void deleteBackward() {
        Cocos2dxHelper.runOnGLThread(new j());
    }

    public static /* synthetic */ void e(int r0, int r1) {
        lambda$setInputMode$12(r0, r1);
    }

    public static native void editBoxEditingChanged(int r0, String r1, int r2);

    public static native void editBoxEditingDidBegin(int r0);

    public static native void editBoxEditingDidEnd(int r0, String r1, int r2);

    public static /* synthetic */ void f(int r0) {
        lambda$setInputFlag$13(r0);
    }

    public static /* synthetic */ void g(int r0, String r1) {
        lambda$setPlaceHolderText$4(r0, r1);
    }

    public static String getContentText() {
        return LuaCocos2dxRender.getContentText();
    }

    public static /* synthetic */ void h(int r0, int r1, int r2, int r3, int r4) {
        lambda$setFontColor$3(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void i() {
        lambda$closeIMEKeyboard$17();
    }

    public static void insertText(final String r1) {
        Cocos2dxHelper.runOnGLThread(new i(r1));
    }

    public static /* synthetic */ void j(String r0) {
        lambda$insertText$14(r0);
    }

    public static /* synthetic */ void k(int r0) {
        lambda$setMaxLength$6(r0);
    }

    public static native void keyboardAdjustPan(int r0);

    public static native void keyboardHeightChanged(int r0, int r1);

    public static /* synthetic */ void l(boolean r0) {
        lambda$setVisible$8(r0);
    }

    private static /* synthetic */ void lambda$closeIMEKeyboard$17() {
        Log.d("Cocos2dxEditBoxHelper", "closeIMEKeyboard");
        if (sDelegate == null) goto L6;
        sDelegate.closeIMEKeyboard();
        return;
    }

    private static /* synthetic */ void lambda$closeKeyboard$1(boolean r1, int r2) {
        if (sDelegate == null) goto L6;
        sDelegate.closeKeyboard(r1, r2);
        return;
    }

    private static /* synthetic */ void lambda$deleteBackward$15() {
        if (Cocos2dxHelper.isEngineActive() == false) goto L6;
        LuaCocos2dxRender.handleDeleteBackward();
        return;
    }

    private static /* synthetic */ void lambda$insertText$14(String r1) {
        if (Cocos2dxHelper.isEngineActive() == false) goto L6;
        LuaCocos2dxRender.handleInsertText(r1);
        return;
    }

    private static /* synthetic */ void lambda$openIMEKeyboard$16() {
        Log.d("Cocos2dxEditBoxHelper", "openIMEKeyboard");
        if (sDelegate == null) goto L6;
        sDelegate.openIMEKeyboard();
        return;
    }

    private static /* synthetic */ void lambda$openKeyboard$0(int r14, int r15, int r16, int r17, int r18, float r19, int r20, int r21, int r22, int r23, String r24, int r25) {
        if (sDelegate == null) goto L6;
        sDelegate.openKeyBoard(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
        return;
    }

    private static /* synthetic */ void lambda$setFont$2(int r1, String r2, float r3) {
        if (sDelegate == null) goto L6;
        sDelegate.setFont(r1, r2, r3);
        return;
    }

    private static /* synthetic */ void lambda$setFontColor$3(int r7, int r8, int r9, int r10, int r11) {
        if (sDelegate == null) goto L6;
        sDelegate.setFontColor(r7, r8, r9, r10, r11);
        return;
    }

    private static /* synthetic */ void lambda$setInputFlag$13(int r2) {
        Log.d("Cocos2dxEditBoxHelper", "setInputFlag request");
        if (sDelegate == null) goto L6;
        sDelegate.setInputFlag(r2);
        return;
    }

    private static /* synthetic */ void lambda$setInputMode$12(int r1, int r2) {
        if (sDelegate == null) goto L6;
        sDelegate.setInputMode(r1, r2);
        return;
    }

    private static /* synthetic */ void lambda$setMaxLength$6(int r1) {
        if (sDelegate == null) goto L6;
        sDelegate.setMaxLength(r1);
        return;
    }

    private static /* synthetic */ void lambda$setMaxLines$7(int r1) {
        if (sDelegate == null) goto L6;
        sDelegate.setMaxLines(r1);
        return;
    }

    private static /* synthetic */ void lambda$setPlaceHolderText$4(int r1, String r2) {
        if (sDelegate == null) goto L6;
        sDelegate.setPlaceHolderText(r1, r2);
        return;
    }

    private static /* synthetic */ void lambda$setPlaceHolderTextColor$5(int r7, int r8, int r9, int r10, int r11) {
        if (sDelegate == null) goto L6;
        sDelegate.setPlaceHolderTextColor(r7, r8, r9, r10, r11);
        return;
    }

    private static /* synthetic */ void lambda$setReturnType$10(int r1, int r2) {
        if (sDelegate == null) goto L6;
        sDelegate.setReturnType(r1, r2);
        return;
    }

    private static /* synthetic */ void lambda$setText$9(String r1) {
        if (sDelegate == null) goto L6;
        sDelegate.setText(r1);
        return;
    }

    private static /* synthetic */ void lambda$setTextHorizontalAlignment$11(int r1, int r2) {
        if (sDelegate == null) goto L6;
        sDelegate.setTextHorizontalAlignment(r1, r2);
        return;
    }

    private static /* synthetic */ void lambda$setVisible$8(boolean r1) {
        if (sDelegate == null) goto L6;
        sDelegate.setVisible(r1);
        return;
    }

    public static /* synthetic */ void m(int r0, int r1, int r2, int r3, int r4) {
        lambda$setPlaceHolderTextColor$5(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void n() {
        lambda$deleteBackward$15();
    }

    public static /* synthetic */ void o(int r0, int r1, int r2, int r3, int r4, float r5, int r6, int r7, int r8, int r9, String r10, int r11) {
        lambda$openKeyboard$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static void openIMEKeyboard() {
        YYRtExecutor.postToMain(new s());
    }

    public static void openKeyboard(final int r14, final int r15, final int r16, final int r17, final int r18, final float r19, final int r20, final int r21, final int r22, final int r23, final String r24, final int r25) {
        YYRtExecutor.postToMain(new p(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25));
    }

    public static /* synthetic */ void p() {
        lambda$openIMEKeyboard$16();
    }

    public static /* synthetic */ void q(int r0, String r1, float r2) {
        lambda$setFont$2(r0, r1, r2);
    }

    public static /* synthetic */ void r(int r0, int r1) {
        lambda$setTextHorizontalAlignment$11(r0, r1);
    }

    public static void setEditBoxHelperDelegate(ILuaEditBoxHelperDelegate r0) {
        sDelegate = r0;
    }

    public static void setEditBoxViewRect(int r0, int r1, int r2, int r3) {
    }

    public static void setFont(final int r1, final String r2, final float r3) {
        YYRtExecutor.postToMain(new h(r1, r2, r3));
    }

    public static void setFontColor(final int r7, final int r8, final int r9, final int r10, final int r11) {
        YYRtExecutor.postToMain(new r(r7, r8, r9, r10, r11));
    }

    public static void setInputFlag(final int r1) {
        YYRtExecutor.postToMain(new f(r1));
    }

    public static void setInputMode(final int r1, final int r2) {
        YYRtExecutor.postToMain(new n(r1, r2));
    }

    public static void setMaxLength(final int r1) {
        YYRtExecutor.postToMain(new m(r1));
    }

    public static void setMaxLines(final int r1) {
        YYRtExecutor.postToMain(new c(r1));
    }

    public static void setPlaceHolderText(final int r1, final String r2) {
        YYRtExecutor.postToMain(new k(r1, r2));
    }

    public static void setPlaceHolderTextColor(final int r7, final int r8, final int r9, final int r10, final int r11) {
        YYRtExecutor.postToMain(new b(r7, r8, r9, r10, r11));
    }

    public static void setReturnType(final int r1, final int r2) {
        YYRtExecutor.postToMain(new q(r1, r2));
    }

    public static void setText(final String r1) {
        YYRtExecutor.postToMain(new g(r1));
    }

    public static void setTextHorizontalAlignment(final int r1, final int r2) {
        YYRtExecutor.postToMain(new d(r1, r2));
    }

    public static void setVisible(final boolean r1) {
        YYRtExecutor.postToMain(new e(r1));
    }
}
