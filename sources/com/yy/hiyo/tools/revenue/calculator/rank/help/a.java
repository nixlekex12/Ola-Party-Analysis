package com.yy.hiyo.tools.revenue.calculator.rank.help;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Constraints;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.web.c;
import com.yy.appbase.service.web.d;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.hiyo.channel.component.base.ui.widget.a {
    private Context g;
    private WebViewPage h;
    private boolean i;
    private b j;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.rank.help.a$a, reason: collision with other inner class name */
    class C2370a implements d {
        final /* synthetic */ a a;

        C2370a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            if (a.v3(this.a) == null) goto L5;
            a.v3(this.a).a();
            return;
        L5:
            a.w3(this.a);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            c.c(this, r1, r2, r3, r4);
        }
    }

    public interface b {
        void a();
    }

    public a(Context r1, boolean r2, int r3) {
        super(r1);
        this.g = r1;
        this.i = r2;
        y3(r3);
    }

    static /* synthetic */ b v3(a r0) {
        return r0.j;
    }

    static /* synthetic */ void w3(a r0) {
        r0.t3();
    }

    private void y3(int r4) {
        View.inflate(this.g, R.layout.layout_calculator_rank_help_panel_channel, this);
        setLayoutParams(new Constraints.LayoutParams(w0.j(this.g), -2));
        this.h = (WebViewPage) findViewById(R.id.wv_calculator_help);
        String r0 = UriProvider.y(r4);
        if (this.i == false) goto L5;
        r0 = UriProvider.x(r4);
    L5:
        this.h.lc("", r0);
        this.h.setWebPageCallback(new C2370a(this));
    }

    public void destroy() {
        WebViewPage r0 = this.h;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setListener(b r1) {
        this.j = r1;
    }
}
