package com.yy.hiyo.app.web;

import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.h0;
import com.yy.framework.core.v;
import com.yy.hiyo.module.webbussiness.base.j1;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.NotifyJs;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;

/* JADX INFO: loaded from: classes5.dex */
public class f implements h0 {

    private static final class a {
        private static final f a = null;

        static {
            a = new f();
        }

        static /* synthetic */ f a() {
            return a;
        }
    }

    public f() {
    }

    public static f b() {
        return a.a();
    }

    @Override // com.yy.appbase.service.h0
    public void Ai(@NonNull JsEvent r3) {
        v.r().m(com.yy.hiyo.main.msg.a.F, r3);
    }

    @Override // com.yy.appbase.service.h0
    public void Ih(String r5, NotifyJs r6, String r7) {
        v.r().m(com.yy.hiyo.main.msg.a.H, new Object[]{r5, r6, r7});
    }

    @Override // com.yy.appbase.service.h0
    public void Ze(IWebBusinessCallBack r3) {
        v.r().m(com.yy.hiyo.main.msg.a.I, r3);
    }

    @Override // com.yy.appbase.service.h0
    public String je(String r1) {
        return j1.a(r1);
    }

    @Override // com.yy.appbase.service.h0
    public com.yy.appbase.service.web.a ku(com.yy.appbase.service.web.b r5, WebView r6) {
        return (com.yy.appbase.service.web.a) v.r().m(com.yy.hiyo.main.msg.a.L, new Object[]{r5, r6});
    }

    @Override // com.yy.appbase.service.h0
    public void loadPureJs(String r3) {
        v.r().m(com.yy.hiyo.main.msg.a.f989J, r3);
    }

    @Override // com.yy.appbase.service.h0
    public void loadUrl(WebEnvSettings r3) {
        v.r().m(com.yy.hiyo.main.msg.a.E, r3);
    }

    @Override // com.yy.appbase.service.h0
    public IWebPanelManager ny(ViewGroup r5, @Nullable IWebPanelCallback r6) {
        return (IWebPanelManager) v.r().m(com.yy.hiyo.main.msg.a.M, new Object[]{r5, r6});
    }

    @Override // com.yy.appbase.service.h0
    public void sw(String r5, String r6) {
        v.r().m(com.yy.hiyo.main.msg.a.E, new String[]{r5, r6});
    }
}
