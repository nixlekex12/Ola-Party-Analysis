package com.yy.webservice.webwindow.webview.js;

import android.webkit.JavascriptInterface;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.event.parqam.JsReturn;

/* JADX INFO: loaded from: classes10.dex */
@DontProguardClass
public class NativeAppJavaScriptInterface {
    private INativeCallBack callBack;

    public interface INativeCallBack extends IJsInterfaceCallback {
        String allSupportMethod();

        String appInfo();

        String getCurrentWebviewStyle();

        String myselfUserInfo();

        boolean nativeGetGameIsInstall(String r1);

        String userToken();
    }

    public NativeAppJavaScriptInterface(INativeCallBack r1) {
        this.callBack = r1;
    }

    static /* synthetic */ INativeCallBack access$000(NativeAppJavaScriptInterface r0) {
        return r0.callBack;
    }

    @JavascriptInterface
    public String allSupportMethod() {
        String r0 = JsReturn.DEFAULT_ERROR_JSON;
        INativeCallBack r1 = this.callBack;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.allSupportMethod();
    }

    @JavascriptInterface
    public String appInfo() {
        String r0 = JsReturn.DEFAULT_ERROR_JSON;
        INativeCallBack r1 = this.callBack;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.appInfo();
    }

    @JavascriptInterface
    public String callAppMethod(String r9, String r10, final String r11, final String r12, String r13) {
        if (this.callBack == null) goto L27;
        if ("share".equals(r9) == false) goto L11;
        if ("activityShare".equals(r10) == false) goto L11;
        u.q(new AnonymousClass5(this, r12, r11));
        return JsReturn.DEFAULT_ERROR_JSON;
    L11:
        if ("game".equals(r9) == false) goto L17;
        if ("getGameIsInstalled".equals(r10) == false) goto L15;
        r10 = "isGameInstalled";
    L15:
        String r4 = r10;
        String r3 = "base";
    L22:
        IJsParam r14 = this.callBack.callAppMethod(r3, r4, r11, r12, r13);
        if (r14 == null) goto L27;
        return r14.toJson();
    L17:
        if ("userinfo".equals(r9) == true) goto L19;
    L21:
        r3 = r9;
        r4 = r10;
        goto L22
    L19:
        if ("openProfile".equals(r10) == false) goto L21;
    L27:
        return JsReturn.DEFAULT_ERROR_JSON;
    }

    @JavascriptInterface
    public String getCurrentWebviewStyle() {
        String r0 = JsReturn.DEFAULT_ERROR_JSON;
        INativeCallBack r1 = this.callBack;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.getCurrentWebviewStyle();
    }

    @JavascriptInterface
    public boolean getGameIsInstall(String r2) {
        INativeCallBack r0 = this.callBack;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.nativeGetGameIsInstall(r2);
    }

    @JavascriptInterface
    public void invokeClientMethod(String r7, String r8, String r9, String r10) {
        INativeCallBack r0 = this.callBack;
        if (r0 == null) goto L6;
        r0.callAppMethod(r7, r8, "", r9, r10);
        return;
    }

    @JavascriptInterface
    public void loadPrivateUserData(final String r2, final String r3) {
        u.q(new AnonymousClass3(this, r2, r3));
    }

    @JavascriptInterface
    public String myselfUserInfo() {
        String r0 = JsReturn.DEFAULT_ERROR_JSON;
        INativeCallBack r1 = this.callBack;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.myselfUserInfo();
    }

    @JavascriptInterface
    public void nativeShare(int r8, String r9, String r10, String r11, String r12) {
        callAppMethod("base", "share", "oldMethodContext", p1.p("{\"oldMethod\":\"nativeShare\", \"shareType\": %d, \"title\": \"%s\", \"content\": \"%s\", \"image\": \"%s\", \"webUrl\": \"%s\"}", new Object[]{Integer.valueOf(r8), r9, r10, r11, r12}), "");
    }

    @JavascriptInterface
    public void nativeShareSingleGame(int r8, String r9, int r10, int r11) {
        callAppMethod("base", "share", "oldMethodContext", p1.p("{\"oldMethod\":\"nativeShareSingleGame\", \"shareType\": %d, \"gameId\": \"%s\", \"score\": %d, \"bestScore\": %d}", new Object[]{Integer.valueOf(r8), r9, Integer.valueOf(r10), Integer.valueOf(r11)}), "");
    }

    @JavascriptInterface
    public void nativeStartGame(final int r2, final String r3, final String r4) {
        u.q(new AnonymousClass4(this, r2, r3, r4));
    }

    @JavascriptInterface
    public void savePrivateUserData(final String r2, final String r3) {
        u.q(new AnonymousClass2(this, r2, r3));
    }

    @JavascriptInterface
    public void sendIMLikeMessage(final long r8, final String r10, final String r11) {
        u.q(new AnonymousClass1(this, r8, r10, r11));
    }

    public void setCallBack(INativeCallBack r1) {
        this.callBack = r1;
    }

    @JavascriptInterface
    public void showToast(String r8) {
        callAppMethod("ui", "showToast", "oldMethodContext", p1.p("{\"oldMethod\":\"showToast\", \"msg\": \"%s\"}", new Object[]{r8}), "");
    }

    @JavascriptInterface
    public boolean supportAccessControl() {
        return true;
    }

    @JavascriptInterface
    public void toPersonalInfo(long r8, int r10) {
        callAppMethod("base", "openProfile", "oldMethodContext", p1.p("{\"oldMethod\":\"toPersonalInfo\", \"uid\": %d, \"fromType\": %d}", new Object[]{Long.valueOf(r8), Integer.valueOf(r10)}), "");
    }

    @JavascriptInterface
    public String userToken() {
        String r0 = JsReturn.DEFAULT_ERROR_JSON;
        INativeCallBack r1 = this.callBack;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.userToken();
    }
}
