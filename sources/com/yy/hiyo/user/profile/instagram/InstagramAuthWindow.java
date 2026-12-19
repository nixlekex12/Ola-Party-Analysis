package com.yy.hiyo.user.profile.instagram;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes9.dex */
public class InstagramAuthWindow extends DefaultWindow {
    private WebView a;
    private LoadingStatusLayout b;
    private com.yy.hiyo.user.profile.instagram.a c;
    private SimpleTitleBar d;

    class a extends WebViewClient {
        final /* synthetic */ InstagramAuthWindow a;

        a(InstagramAuthWindow r1) {
            this.a = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            super.onPageFinished(r2, r3);
            if (r3.contains(InstagramAuthWindow.uc(this.a).w5() + "?code=") == false) goto L6;
            InstagramAuthWindow.uc(this.a).Po();
            return;
        L6:
            this.a.wc();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            super.onPageStarted(r1, r2, r3);
            this.a.Ac();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
            if (r2.startsWith(InstagramAuthWindow.uc(this.a).w5()) == false) goto L6;
            InstagramAuthWindow.uc(this.a).pw(Uri.parse(r2));
            return true;
        L6:
            return false;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ InstagramAuthWindow a;

        b(InstagramAuthWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            InstagramAuthWindow.uc(this.a).onBack();
        }
    }

    public InstagramAuthWindow(Context r3, com.yy.hiyo.user.profile.instagram.a r4) {
        super(r3, r4, "InstagramAuth");
        this.c = r4;
        View r5 = LayoutInflater.from(r3).inflate(R.layout.window_ins_auth, this, false);
        this.d = (SimpleTitleBar) r5.findViewById(R.id.stb_title);
        this.a = (WebView) r5.findViewById(R.id.web_view_ins);
        this.b = (LoadingStatusLayout) r5.findViewById(R.id.layout_loading_ins);
        this.d.setLeftTitle(x0.k(R.string.connect_to_instagram));
        this.a.getSettings().setJavaScriptEnabled(true);
        this.a.setWebViewClient(new a(this));
        this.d.C3(R.drawable.icon_nav_back, new b(this));
        getBarLayer().addView(r5, -1, -1);
    }

    static /* synthetic */ com.yy.hiyo.user.profile.instagram.a uc(InstagramAuthWindow r0) {
        return r0.c;
    }

    public void Ac() {
        this.b.setVisibility(0);
        this.a.setVisibility(8);
    }

    public void wc() {
        this.b.setVisibility(8);
        this.a.setVisibility(0);
    }

    public void xc(String r2) {
        this.a.loadUrl(r2);
    }
}
