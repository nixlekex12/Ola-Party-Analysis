package org.cocos2dx.lib.lua.sep;

import android.os.RemoteException;
import org.cocos2dx.lib.LuaEditBoxEventListener;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;

/* JADX INFO: loaded from: classes12.dex */
public class MainLuaEditBoxEventListener extends LuaEditBoxEventListener.Stub {
    private final ILuaEditBoxHelperDelegate mDelegate;

    public MainLuaEditBoxEventListener(ILuaEditBoxHelperDelegate r1) {
        this.mDelegate = r1;
    }

    public static /* synthetic */ void Z(MainLuaEditBoxEventListener r0, int r1, int r2) {
        r0.lambda$setInputMode$13(r1, r2);
    }

    public static /* synthetic */ void a0(MainLuaEditBoxEventListener r0, int r1, String r2) {
        r0.lambda$setPlaceHolderText$5(r1, r2);
    }

    public static /* synthetic */ void b0(MainLuaEditBoxEventListener r0, int r1, int r2) {
        r0.lambda$setTextHorizontalAlignment$12(r1, r2);
    }

    public static /* synthetic */ void c0(MainLuaEditBoxEventListener r0, int r1) {
        r0.lambda$setInputFlag$14(r1);
    }

    public static /* synthetic */ void d0(MainLuaEditBoxEventListener r0, int r1, String r2, float r3) {
        r0.lambda$setFont$3(r1, r2, r3);
    }

    public static /* synthetic */ void e0(MainLuaEditBoxEventListener r0, int r1, int r2, int r3, int r4, int r5, float r6, int r7, int r8, int r9, int r10, String r11, int r12) {
        r0.lambda$openKeyBoard$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ void f0(MainLuaEditBoxEventListener r0, int r1) {
        r0.lambda$setMaxLength$7(r1);
    }

    public static /* synthetic */ void g0(MainLuaEditBoxEventListener r0, int r1, int r2) {
        r0.lambda$setReturnType$11(r1, r2);
    }

    public static /* synthetic */ void h0(MainLuaEditBoxEventListener r0, boolean r1) {
        r0.lambda$setVisible$9(r1);
    }

    public static /* synthetic */ void i0(MainLuaEditBoxEventListener r0, int r1, int r2, int r3, int r4, int r5) {
        r0.lambda$setFontColor$4(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void j0(MainLuaEditBoxEventListener r0, int r1, int r2, int r3, int r4, int r5) {
        r0.lambda$setPlaceHolderTextColor$6(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void k0(MainLuaEditBoxEventListener r0, int r1) {
        r0.lambda$setMaxLines$8(r1);
    }

    public static /* synthetic */ void l0(MainLuaEditBoxEventListener r0, int r1, int r2, int r3, int r4) {
        r0.lambda$setEditBoxViewRect$15(r1, r2, r3, r4);
    }

    private /* synthetic */ void lambda$closeKeyboard$2(boolean r2) {
        this.mDelegate.closeKeyboard(r2);
    }

    private /* synthetic */ void lambda$closeKeyboardWithAction$1(boolean r2, int r3) {
        this.mDelegate.closeKeyboard(r2, r3);
    }

    private /* synthetic */ void lambda$openKeyBoard$0(int r15, int r16, int r17, int r18, int r19, float r20, int r21, int r22, int r23, int r24, String r25, int r26) {
        this.mDelegate.openKeyBoard(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    }

    private /* synthetic */ void lambda$setEditBoxViewRect$15(int r2, int r3, int r4, int r5) {
        this.mDelegate.setEditBoxViewRect(r2, r3, r4, r5);
    }

    private /* synthetic */ void lambda$setFont$3(int r2, String r3, float r4) {
        this.mDelegate.setFont(r2, r3, r4);
    }

    private /* synthetic */ void lambda$setFontColor$4(int r7, int r8, int r9, int r10, int r11) {
        this.mDelegate.setFontColor(r7, r8, r9, r10, r11);
    }

    private /* synthetic */ void lambda$setInputFlag$14(int r2) {
        this.mDelegate.setInputFlag(r2);
    }

    private /* synthetic */ void lambda$setInputMode$13(int r2, int r3) {
        this.mDelegate.setInputMode(r2, r3);
    }

    private /* synthetic */ void lambda$setMaxLength$7(int r2) {
        this.mDelegate.setMaxLength(r2);
    }

    private /* synthetic */ void lambda$setMaxLines$8(int r2) {
        this.mDelegate.setMaxLines(r2);
    }

    private /* synthetic */ void lambda$setPlaceHolderText$5(int r2, String r3) {
        this.mDelegate.setPlaceHolderText(r2, r3);
    }

    private /* synthetic */ void lambda$setPlaceHolderTextColor$6(int r7, int r8, int r9, int r10, int r11) {
        this.mDelegate.setPlaceHolderTextColor(r7, r8, r9, r10, r11);
    }

    private /* synthetic */ void lambda$setReturnType$11(int r2, int r3) {
        this.mDelegate.setReturnType(r2, r3);
    }

    private /* synthetic */ void lambda$setText$10(String r2) {
        this.mDelegate.setText(r2);
    }

    private /* synthetic */ void lambda$setTextHorizontalAlignment$12(int r2, int r3) {
        this.mDelegate.setTextHorizontalAlignment(r2, r3);
    }

    private /* synthetic */ void lambda$setVisible$9(boolean r2) {
        this.mDelegate.setVisible(r2);
    }

    public static /* synthetic */ void m0(MainLuaEditBoxEventListener r0, boolean r1) {
        r0.lambda$closeKeyboard$2(r1);
    }

    public static /* synthetic */ void n0(MainLuaEditBoxEventListener r0, String r1) {
        r0.lambda$setText$10(r1);
    }

    public static /* synthetic */ void o0(MainLuaEditBoxEventListener r0, boolean r1, int r2) {
        r0.lambda$closeKeyboardWithAction$1(r1, r2);
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void closeIMEKeyboard() {
        final ILuaEditBoxHelperDelegate r0 = this.mDelegate;
        r0.getClass();
        YYRtExecutor.postToMain(new s(r0));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void closeKeyboard(final boolean r2) {
        YYRtExecutor.postToMain(new q(this, r2));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void closeKeyboardWithAction(final boolean r2, final int r3) {
        YYRtExecutor.postToMain(new l(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void openIMEKeyboard() {
        final ILuaEditBoxHelperDelegate r0 = this.mDelegate;
        r0.getClass();
        YYRtExecutor.postToMain(new g(r0));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void openKeyBoard(final int r16, final int r17, final int r18, final int r19, final int r20, final float r21, final int r22, final int r23, final int r24, final int r25, final String r26, final int r27) {
        YYRtExecutor.postToMain(new o(this, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setEditBoxViewRect(final int r8, final int r9, final int r10, final int r11) {
        YYRtExecutor.postToMain(new n(this, r8, r9, r10, r11));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setFont(final int r2, final String r3, final float r4) {
        YYRtExecutor.postToMain(new f(this, r2, r3, r4));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setFontColor(final int r9, final int r10, final int r11, final int r12, final int r13) {
        YYRtExecutor.postToMain(new i(this, r9, r10, r11, r12, r13));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setInputFlag(final int r2) {
        YYRtExecutor.postToMain(new r(this, r2));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setInputMode(final int r2, final int r3) {
        YYRtExecutor.postToMain(new u(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setMaxLength(final int r2) {
        YYRtExecutor.postToMain(new v(this, r2));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setMaxLines(final int r2) throws RemoteException {
        YYRtExecutor.postToMain(new w(this, r2));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setPlaceHolderText(final int r2, final String r3) {
        YYRtExecutor.postToMain(new h(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setPlaceHolderTextColor(final int r9, final int r10, final int r11, final int r12, final int r13) {
        YYRtExecutor.postToMain(new t(this, r9, r10, r11, r12, r13));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setReturnType(final int r2, final int r3) {
        YYRtExecutor.postToMain(new p(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setText(final String r2) {
        YYRtExecutor.postToMain(new m(this, r2));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setTextHorizontalAlignment(final int r2, final int r3) {
        YYRtExecutor.postToMain(new k(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.LuaEditBoxEventListener
    public void setVisible(final boolean r2) {
        YYRtExecutor.postToMain(new j(this, r2));
    }
}
