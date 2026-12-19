package com.yy.hiyo.mixmodule.aboutus;

import android.content.Context;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.env.l;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes8.dex */
public class f extends YYFrameLayout {
    private Context a;
    private g b;
    private View c;
    private SimpleTitleBar d;
    private RecycleImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    long j;
    int k;

    class a implements View.OnClickListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (f.mc(this.a) == null) goto L6;
            f.mc(this.a).v();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r9) {
            if (l.H == true) goto L18;
            f r10 = this.a;
            int r1 = r10.k;
            if (r1 != 0) goto L8;
        L6:
            r10.j = System.currentTimeMillis();
            this.a.k++;
            return;
        L8:
            if (r1 < 8) goto L11;
            l.H = true;
        L19:
            ToastUtils.n(f.pc(r10), "you are in release debug mode");
            return;
        L11:
            if (r1 > 0) goto L13;
        L17:
            f r11 = this.a;
            r11.k = 0;
            r11.j = 0;
            return;
        L13:
            if (r10.j <= 0) goto L17;
            long r0 = System.currentTimeMillis();
            r10 = this.a;
            if ((r0 - r10.j) >= 500) goto L17;
        L18:
            r10 = this.a;
            goto L19
        }
    }

    public f(Context r1, g r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        qc();
    }

    private /* synthetic */ void Ac() {
        g r0 = this.b;
        if (r0 == null) goto L6;
        r0.i3();
        return;
    }

    private /* synthetic */ void Bc() {
        g r0 = this.b;
        if (r0 == null) goto L6;
        r0.n2();
        return;
    }

    private /* synthetic */ void Cc(Spannable r2) {
        YYTextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    private void Ec() {
        TextView r0 = (TextView) findViewById(R.id.branch);
        r0.setVisibility(0);
        CrashSdk r1 = CrashSdk.INSTANCE;
        r0.setText(String.format("%s\nbuild: %s\ngit hash: %s\n", new Object[]{((com.yy.appbase.service.app.a) ServiceManagerProxy.getService(com.yy.appbase.service.app.a.class)).xm(), r1.getExtend("build", ""), r1.getExtend("gitHash", "")}));
    }

    public static /* synthetic */ void gc(f r0) {
        r0.xc();
    }

    public static /* synthetic */ void hc(f r0, Spannable r1) {
        r0.Cc(r1);
    }

    public static /* synthetic */ void jc(f r0) {
        r0.Ac();
    }

    public static /* synthetic */ void lc(f r0) {
        r0.Bc();
    }

    static /* synthetic */ g mc(f r0) {
        return r0.b;
    }

    static /* synthetic */ Context pc(f r0) {
        return r0.a;
    }

    private void qc() {
        this.c = LayoutInflater.from(this.a).inflate(R.layout.layout_about_pager, this);
        wc();
        uc();
    }

    private void uc() {
        this.f = (RecycleImageView) findViewById(R.id.about_logo);
        this.i = (YYTextView) findViewById(R.id.about_agree);
        this.h = (YYTextView) findViewById(R.id.about_version);
        this.g = (YYTextView) findViewById(R.id.about_version_name);
        if (com.yy.base.g.f == false) goto L5;
        Ec();
    L5:
        this.i.setMovementMethod(LinkMovementMethod.getInstance());
        ChainSpan.L().e().append(x0.k(R.string.short_tips_terms_of_service)).f(true, x0.b(R.color.about_color_agreement), new com.yy.hiyo.mixmodule.aboutus.b(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_privacy_policy)).f(true, x0.b(R.color.about_color_agreement), new c(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_platform_rule)).f(true, x0.b(R.color.color_333333), new d(this)).g().y(new e(this)).build();
        setImageLogo(R.drawable.icon_logo_about);
        this.h.setOnClickListener(new b(this));
    }

    private void wc() {
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.stb_title_bar);
        this.d = r0;
        r0.setLeftTitle(x0.k(R.string.about_us));
        this.d.C3(R.drawable.icon_nav_back, new a(this));
    }

    private /* synthetic */ void xc() {
        g r0 = this.b;
        if (r0 == null) goto L6;
        r0.d3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setImageLogo(int r2) {
        com.yy.base.imageloader.g.P(this.f, r2);
    }

    public void setVersion(String r2) {
        this.h.setText(r2);
    }

    public void setVersionName(String r2) {
        this.g.setText(r2);
    }
}
