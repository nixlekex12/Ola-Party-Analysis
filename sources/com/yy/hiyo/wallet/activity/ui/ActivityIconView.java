package com.yy.hiyo.wallet.activity.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.web.d;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ActivityIconView extends YYFrameLayout {
    private static final int m = 0;
    private ActivityAction a;
    protected RoundImageView b;
    protected SVGAImageView c;

    @Nullable
    protected WebViewPage d;
    protected YYTextView f;
    private c g;
    private boolean h;
    private float i;
    private boolean j;
    private String k;
    private YYPlaceHolderView l;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ActivityIconView a;

        a(ActivityIconView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (this.a.isAttachToWindow() == false) goto L7;
            SVGAImageView r3 = this.a.c;
            if (r3 == null) goto L7;
            r3.A();
            return;
        L7:
            ActivityIconView.hc(this.a, true);
        }
    }

    class b implements d {
        final /* synthetic */ ActivityIconView a;

        b(ActivityIconView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            com.yy.appbase.service.web.c.a(this);
            this.a.d.setVisibility(8);
            ActivityIconView r0 = this.a;
            r0.removeView(r0.d);
            this.a.d.destroy();
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            com.yy.appbase.service.web.c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    public interface c {
        void a(ActivityIconView r1, ActivityAction r2);
    }

    static {
        m = w0.d(3.0f);
    }

    public ActivityIconView(Context r1) {
        super(r1);
        this.h = true;
        jc(null);
    }

    public ActivityIconView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = true;
        jc(r2);
    }

    public ActivityIconView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = true;
        jc(r2);
    }

    public static /* synthetic */ void gc(ActivityIconView r0, View r1) {
        r0.mc(r1);
    }

    static /* synthetic */ boolean hc(ActivityIconView r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    private void lc(ActivityAction r4) {
        m.l("ActivityImageView", "initWebView linkUrl %s", new Object[]{r4.linkUrl});
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        if (this.d != null) goto L5;
        this.d = new WebViewPage(getContext());
    L5:
        this.l.c(this.d);
        this.d.lc("", r4.linkUrl);
        this.d.setWebPageCallback(new b(this));
    }

    private /* synthetic */ void mc(View r2) {
        c r3 = this.g;
        if (r3 == null) goto L5;
        r3.a(this, this.a);
    L5:
        pc(this.a);
    }

    private void pc(ActivityAction r4) {
        m.l("ActivityImageView", "openRecharge %s", new Object[]{r4});
        com.yy.hiyo.wallet.base.action.a.a().b(r4);
    }

    private void qc() {
        i.l(this.c, this.k, new a(this));
    }

    public ActivityAction getData() {
        return this.a;
    }

    protected int getLayoutId() {
        return R.layout.wallet_activity_image_view;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void jc(@Nullable AttributeSet r6) {
        View.inflate(getContext(), getLayoutId(), this);
        TypedArray r7 = getContext().getTheme().obtainStyledAttributes(r6, new int[]{R.attr.iconRadius}, 0, 0);
        this.i = r7.getDimension(0, m);     // Catch: Throwable -> L6
        r7.recycle();
        this.b = (RoundImageView) findViewById(R.id.action_icon);
        this.c = (SVGAImageView) findViewById(R.id.action_svga);
        this.f = (YYTextView) findViewById(R.id.action_text);
        this.l = (YYPlaceHolderView) findViewById(R.id.action_h5_holder);
        setAutoOpenCharge(true);
        return;
    L6:
        th = move-exception;
        r7.recycle();
        throw th;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j == true) goto L5;
        return;
    L5:
        if (p1.G(this.k) == true) goto L7;
        return;
    L7:
        if (this.c.getVisibility() != 0) goto L12;
        this.j = false;
        qc();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setAutoOpenCharge(boolean r1) {
        this.h = r1;
        if (r1 == false) goto L5;
        setOnClickListener(new com.yy.hiyo.wallet.activity.ui.a(this));
        return;
    L5:
        setClickable(false);
    }

    public void setData(ActivityAction r7) {
        if (r7 == null) goto L28;
        this.a = r7;
        setVisibility(0);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.f.setVisibility(8);
        ActivityAction.PictureType r2 = r7.pictureType;
        if (r2 != ActivityAction.PictureType.SVGA) goto L11;
        this.c.setVisibility(0);
        if (isAttachToWindow() == false) goto L9;
        this.k = r7.iconUrl;
        qc();
    L20:
        Map<String, String> r3 = r7.actExtraInfos;
        if (r3 != null) goto L23;
        return;
    L23:
        if (r3.containsKey("isShowIcon") == false) goto L31;
        String r8 = r7.actExtraInfos.get("isShowIcon");
        m.l("ActivityImageView", "isShowIcon=%s", new Object[]{r8});
        if ("false".equals(r8) == false) goto L27;
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.f.setVisibility(0);
        return;
    L27:
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.f.setVisibility(8);
        return;
    L31:
        return;
    L9:
        this.k = r7.iconUrl;
        this.j = true;
        goto L20
    L11:
        if (r2 != ActivityAction.PictureType.IMAGE) goto L15;
        this.b.setVisibility(0);
        this.b.setBorderRadius(w0.d(this.i));
    L13:
        g.S(this.b, r7.iconUrl, 0, R.drawable.yylite_launcher);
        goto L20
    L15:
        if (r2 != ActivityAction.PictureType.IMAGE_TITLE) goto L18;
        this.b.setVisibility(0);
        this.f.setVisibility(0);
        this.f.setTextColor(-1);
        this.f.setTextSize(11.0f);
        this.f.setGravity(8388629);
        goto L13
    L18:
        if (r2 != ActivityAction.PictureType.H5) goto L20;
        lc(r7);
        goto L20
    L28:
        setVisibility(8);
    }

    public void setOnActionClickListener(c r1) {
        this.g = r1;
    }
}
