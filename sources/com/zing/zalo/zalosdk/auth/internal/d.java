package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.core.type.PlatformType;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import com.zing.zalo.zalosdk.oauth.model.LoginResponse;
import com.zing.zalo.zalosdk.payment.direct.Utils;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class d extends c {
    WebView b;
    ProgressBar c;
    CookieManager d;
    String e;
    String f;
    String g;

    private static class a extends WebViewClient {
        private Context a;
        private String b;
        private WeakReference<d> c;

        public a(Context r1, WeakReference<d> r2, String r3) {
            this.c = r2;
            this.b = r3;
            this.a = r1;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 3261. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        private boolean a(java.lang.String r17) {
            /*  JADX ERROR: Simple mode code generation failed
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: CONST_STR (r2v0 ?? I:java.lang.String) = "" A[DECLARE_VAR] in method: com.zing.zalo.zalosdk.auth.internal.d.a.a(java.lang.String):boolean, file: classes10.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
                	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
                	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
                	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
                	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
                	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
                	... 48 more
                */
            /*
                Method dump skipped, instruction units count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zing.zalo.zalosdk.auth.internal.d.a.a(java.lang.String):boolean");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            if (this.c.get() == null) goto L6;
            this.c.get().c.setVisibility(8);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            if (this.c.get() == null) goto L5;
            this.c.get().c.setVisibility(0);
        L5:
            super.onPageStarted(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
            super.onReceivedError(r1, r2, r3, r4);
            if (this.c.get() == null) goto L6;
            this.c.get().c.setVisibility(8);
        L6:
            if (this.c.get() == null) goto L9;
            LoginResponse r5 = new LoginResponse();
            r5.setError(-1).setUid(0).setOauth("").setViewer("").setZprotect(0).setName("").setRegister(false);
            this.c.get().a(r5);
            return;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            Log.d("Dungnn " + r4);
            if (a(r4) == false) goto L7;
            return true;
        L7:
            return super.shouldOverrideUrlLoading(r3, r4);
        }
    }

    static {
        Pattern.compile("(wzuin=[\\d\\w]*)");
    }

    public d() {
    }

    public static d a(String r1, String r2, String r3) {
        d r0 = new d();
        r0.e = r1;
        r0.f = r2;
        r0.g = r3;
        r0.setArguments(new Bundle());
        return r0;
    }

    private String a(Context r6) {
        StringBuilder r1 = new StringBuilder();
        r1.append(ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v4/permission?app_id="));
        r1.append(ZaloSDK.Instance.getAppID());     // Catch: UnsupportedEncodingException -> L5
        r1.append("&sign_key=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(URLEncoder.encode(AppInfo.getApplicationHashKey(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L5
        r1.append("&pkg_name=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(URLEncoder.encode(AppInfo.getPackageName(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L5
        r1.append("&os=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(PlatformType.ANDROID.getCode());     // Catch: UnsupportedEncodingException -> L5
        r1.append("&state=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(this.f);     // Catch: UnsupportedEncodingException -> L5
        r1.append("&lang=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(Utils.getLanguage(r6));     // Catch: UnsupportedEncodingException -> L5
        r1.append("&ext_info=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(this.g);     // Catch: UnsupportedEncodingException -> L5
        r1.append("&code_challenge=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(this.e);     // Catch: UnsupportedEncodingException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        Log.e(e);
        goto L8
    }

    private void a(View r6) {
        Context r0 = getContext();
        this.b = (WebView) r6.findViewById(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(r0, "zalosdk_login_webview", "id"));
        String r7 = "http://" + AppInfo.getPackageName(r0);
        this.b.getSettings().setJavaScriptEnabled(true);
        this.b.getSettings().setDomStorageEnabled(true);
        this.b.getSettings().setCacheMode(2);
        this.b.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        this.b.getSettings().setAllowContentAccess(true);
        this.b.setWebViewClient(new a(getContext(), new WeakReference(this), r7));
        String r8 = this.b.getSettings().getUserAgentString();     // Catch: Exception -> L11
        String r1 = "ZaloSDK";
        if (r8 != null) goto L7;
    L9:
        this.b.getSettings().setUserAgentString(r1 + " 4.1.0815");     // Catch: Exception -> L11
    L13:
        this.b.setLayerType(2, null);
        this.b.loadUrl(a(r0));
        return;
    L7:
        if (TextUtils.isEmpty(r8) == true) goto L9;
        r1 = r8 + "ZaloSDK";     // Catch: Exception -> L11
    L11:
        e = move-exception;
        Log.w(e.getMessage());
        goto L13
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c
    protected void a(LoginResponse r2) {
        super.a(r2);
        this.d.removeSessionCookies(null);
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c
    protected void b(LoginResponse r2) {
        super.b(r2);
        this.d.removeSessionCookies(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        CookieSyncManager.createInstance(getActivity());
        this.d = CookieManager.getInstance();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater r3, ViewGroup r4, Bundle r5) {
        View r6 = r3.inflate(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getContext(), "zalosdk_fragment_zalo_web_login", "layout"), r4, false);
        a(r6);
        ProgressBar r7 = (ProgressBar) r6.findViewById(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getContext(), "zalosdk_progress", "id"));
        this.c = r7;
        r7.setVisibility(0);
        if (getActivity() == null) goto L5;
        getActivity().getWindow().setSoftInputMode(18);
    L5:
        return r6;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        a(getString(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getActivity(), "txt_title_login_zalo", "string")));
        a();
    }
}
