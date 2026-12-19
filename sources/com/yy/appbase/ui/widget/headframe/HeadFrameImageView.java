package com.yy.appbase.ui.widget.headframe;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.weight.StepSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class HeadFrameImageView extends YYFrameLayout {
    private Context a;
    private CircleImageView b;
    private YYSvgaImageView c;
    private StepSvgaImageView d;
    private FrameLayout f;
    private View g;
    private boolean h;
    private float i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    private long o;
    private int p;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ float b;
        final /* synthetic */ HeadFrameImageView c;

        /* JADX INFO: renamed from: com.yy.appbase.ui.widget.headframe.HeadFrameImageView$a$a, reason: collision with other inner class name */
        class C0779a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ a a;

            C0779a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                m.d("HeadFrameImageView load svga failed:%s", r3.toString(), new Object[0]);
                HeadFrameImageView.jc(this.a.c).setVisibility(HeadFrameImageView.lc(this.a.c));
                HeadFrameImageView.hc(this.a.c).setBorderWidth(this.a.c.k);
                a r4 = this.a;
                r4.c.Cc(r4.b);
                HeadFrameImageView.jc(this.a.c).I();
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r3) {
                HeadFrameImageView.hc(this.a.c).setBorderWidth(0);
                HeadFrameImageView.jc(this.a.c).setTag(this.a.a);
                this.a.c.Ac();
                if (r3 == null) goto L6;
                h r0 = new h(r3);
                HeadFrameImageView.jc(this.a.c).setImageDrawable(r0);
            L6:
                if (HeadFrameImageView.jc(this.a.c).getVisibility() != 0) goto L9;
                HeadFrameImageView.jc(this.a.c).A();
                return;
            }
        }

        a(HeadFrameImageView r1, String r2, float r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.a) == false) goto L5;
            HeadFrameImageView.hc(this.c).setBorderWidth(this.c.k);
            HeadFrameImageView.jc(this.c).setImageDrawable(null);
            this.c.Cc(this.b);
            return;
        L5:
            HeadFrameImageView.jc(this.c).setVisibility(0);
            HeadFrameImageView r0 = this.c;
            if (r0.l <= 0) goto L8;
            r0.Ac();
        L8:
            i.l(HeadFrameImageView.jc(this.c), this.a, new C0779a(this));
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g.f a;
        final /* synthetic */ String b;
        final /* synthetic */ HeadFrameImageView c;

        b(HeadFrameImageView r1, g.f r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r5) {
            m.d("HeadFrameImageView load svga failed:%s, url:%s", r5.toString(), new Object[]{this.b});
            HeadFrameImageView.jc(this.c).setVisibility(HeadFrameImageView.lc(this.c));
            HeadFrameImageView.hc(this.c).setBorderWidth(this.c.k);
            this.c.Ac();
            g.f r0 = this.a;
            if (r0 == null) goto L5;
            r0.onLoadFailed(r5);
        L5:
            HeadFrameImageView.jc(this.c).I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            HeadFrameImageView.hc(this.c).setBorderWidth(0);
            this.c.Ac();
            g.f r0 = this.a;
            if (r0 == null) goto L5;
            r0.onResourceReady(null, false, null);
        L5:
            if (r4 == null) goto L8;
            h r1 = new h(r4);
            HeadFrameImageView.jc(this.c).setImageDrawable(r1);
        L8:
            if (HeadFrameImageView.jc(this.c).getVisibility() != 0) goto L11;
            HeadFrameImageView.jc(this.c).A();
            return;
        }
    }

    public HeadFrameImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public HeadFrameImageView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.j = -1;
        this.p = 8;
        this.a = r2;
        uc(r3, r4);
        wc();
        float r5 = this.i;
        if (r5 != 0.0f) goto L5;
        Ac();
        return;
    L5:
        Cc(r5);
    }

    public static /* synthetic */ void gc(HeadFrameImageView r0, String r1, g.f r2) {
        r0.xc(r1, r2);
    }

    static /* synthetic */ CircleImageView hc(HeadFrameImageView r0) {
        return r0.b;
    }

    static /* synthetic */ StepSvgaImageView jc(HeadFrameImageView r0) {
        return r0.d;
    }

    static /* synthetic */ int lc(HeadFrameImageView r0) {
        return r0.p;
    }

    private void pc(Runnable r2) {
        if (u.O() == false) goto L5;
        r2.run();
        return;
    L5:
        u.W(r2);
    }

    private void qc() {
        if (this.n == true) goto L5;
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        int r1 = this.l;
        r0.width = r1;
        r0.height = r1;
        this.f.setLayoutParams(r0);
        ViewGroup.LayoutParams r2 = this.d.getLayoutParams();
        int r3 = this.l;
        r2.width = (r3 * 220) / 170;
        r2.height = (r3 * 220) / 170;
        View r4 = this.d;
    L6:
        r4.setLayoutParams(r2);
        return;
    L5:
        ViewGroup.LayoutParams r5 = this.d.getLayoutParams();
        int r6 = this.l;
        r5.width = r6;
        r5.height = r6;
        this.d.setLayoutParams(r5);
        r2 = this.f.getLayoutParams();
        int r7 = this.l;
        r2.width = (r7 * 170) / 220;
        r2.height = (r7 * 170) / 220;
        r4 = this.f;
        goto L6
    }

    private /* synthetic */ void xc(String r3, g.f r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        this.d.setVisibility(this.p);
        this.b.setBorderWidth(this.k);
        Ac();
        if (r4 == null) goto L15;
        r4.onResourceReady(null, false, null);
        return;
    L15:
        return;
    L7:
        this.d.setVisibility(0);
        if (this.l <= 0) goto L11;
        Ac();
    L11:
        if (r3.endsWith(".svga") == false) goto L13;
        i.l(this.d, r3, new b(this, r4, r3));
        return;
    L13:
        this.b.setBorderWidth(0);
        g.Q(this.d, r3);
    }

    public void Ac() {
        if (this.d.getVisibility() != 8) goto L9;
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        int r1 = this.m;
        if (r1 > 0) goto L8;
        r1 = this.l;
    L8:
        r0.width = r1;
        r0.height = r1;
        this.f.setLayoutParams(r0);
        return;
    L9:
        qc();
    }

    public void Bc(float r4) {
        ViewGroup.LayoutParams r0 = this.d.getLayoutParams();
        int r1 = this.l;
        r0.width = r1;
        r0.height = r1;
        this.d.setLayoutParams(r0);
        ViewGroup.LayoutParams r2 = this.f.getLayoutParams();
        int r3 = this.l;
        r2.width = (int) (r3 * r4);
        r2.height = (int) (r3 * r4);
        this.f.setLayoutParams(r2);
    }

    public void Cc(float r4) {
        ViewGroup.LayoutParams r0 = this.d.getLayoutParams();
        int r1 = this.l;
        r0.width = r1;
        r0.height = r1;
        this.d.setLayoutParams(r0);
        this.d.setVisibility(4);
        ViewGroup.LayoutParams r2 = this.f.getLayoutParams();
        int r3 = this.l;
        r2.width = (int) (r3 * r4);
        r2.height = (int) (r3 * r4);
        this.f.setLayoutParams(r2);
    }

    public void Ec(int r2, int r3) {
        this.k = r3;
        this.b.setBorderWidth(r3);
        this.l = r2;
        Ac();
        invalidate();
    }

    public void Fc(String r4, float r5) {
        if (com.yy.base.g.f == false) goto L6;
        d.b("FTHeadFrame", "setHeadFrame:%s", new Object[]{r4});
    L6:
        if (r.e(r4) == false) goto L8;
    L10:
        a r0 = new a(this, r4, r5);
        if (u.O() == false) goto L13;
        r0.run();
        return;
    L13:
        u.W(r0);
        return;
    L8:
        if (x1.a(r4) == false) goto L10;
        r4 = r4 + x1.r();
        goto L10
    }

    public void Ic(final String r2, final g.f r3) {
        if (r.e(r2) == false) goto L5;
    L7:
        pc(new com.yy.appbase.ui.widget.headframe.a(this, r2, r3));
        return;
    L5:
        if (x1.a(r2) == false) goto L7;
        r2 = r2 + x1.r();
        goto L7
    }

    public CircleImageView getCircleImageView() {
        return this.b;
    }

    public StepSvgaImageView getFrameSvga() {
        return this.d;
    }

    public YYSvgaImageView getMaskSvgaImg() {
        if (this.c != null) goto L6;
        this.c = new YYSvgaImageView(getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        addView(this.c, indexOfChild(this.d), r0);
    L6:
        return this.c;
    }

    public YYSvgaImageView getSvgaImageView() {
        if (this.c != null) goto L6;
        YYSvgaImageView r0 = new YYSvgaImageView(getContext());
        this.c = r0;
        mc(r0);
    L6:
        return this.c;
    }

    public long getUid() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void mc(View r3) {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        this.f.addView(r3, r0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (this.h == false) goto L9;
        this.l = View.MeasureSpec.getSize(r1);
        float r3 = this.i;
        if (r3 != 0.0f) goto L7;
        Ac();
        return;
    L7:
        Bc(r3);
        return;
    }

    public void setBorderColor(int r2) {
        if (r2 > 0) goto L4;
        return;
    L4:
        this.j = r2;
        CircleImageView r0 = this.b;
        if (r0 == null) goto L8;
        r0.setBorderColor(r2);
        return;
    }

    public void setFrameGoneOrInvisible(int r1) {
        this.p = r1;
    }

    public void setFrameWidthAndHeight(int r1) {
        this.l = r1;
        Ac();
        invalidate();
    }

    public void setHeadFrame(String r2) {
        Ic(r2, null);
    }

    public void setLeaveViewVisibility(boolean r4) {
        if (r4 == true) goto L7;
        if (this.g != null) goto L7;
        return;
    L7:
        if (this.g != null) goto L9;
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_leave_view, null);
        this.g = r0;
        mc(r0);
    L9:
        View r1 = this.g;
        if (r4 == false) goto L12;
        int r5 = 0;
    L13:
        r1.setVisibility(r5);
        return;
    L12:
        r5 = 8;
        goto L13
    }

    public void setMaxSize(boolean r1) {
        this.n = r1;
    }

    public void setSvgaImageViewVisible(boolean r2) {
        YYSvgaImageView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public void setUid(long r1) {
        this.o = r1;
    }

    public void setUseParentSize(boolean r1) {
        this.h = r1;
    }

    public void uc(AttributeSet r4, int r5) {
        TypedArray r6 = this.a.obtainStyledAttributes(r4, new int[]{R.attr.circleimageview_border_color, R.attr.circleimageview_border_width, R.attr.circleimageview_fix_width_height, R.attr.circleimageview_layout_width_height, R.attr.is_max_size, R.attr.scale, R.attr.use_parent_size}, r5, 0);
        this.k = r6.getDimensionPixelSize(1, 0);
        this.l = r6.getDimensionPixelSize(3, 170);
        this.m = r6.getDimensionPixelSize(2, -1);
        this.j = r6.getColor(0, -1);
        this.n = r6.getBoolean(4, false);
        this.h = r6.getBoolean(6, false);
        this.i = r6.getFloat(5, 0.0f);
        r6.recycle();
    }

    public void wc() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_head_frame_imageview, this, true);
        StepSvgaImageView r0 = (StepSvgaImageView) findViewById(R.id.riv_frame);
        this.d = r0;
        if (r0 == null) goto L5;
        r0.setVisibility(this.p);
    L5:
        this.f = (FrameLayout) findViewById(R.id.fl_container);
        CircleImageView r1 = new CircleImageView(getContext());
        this.b = r1;
        r1.setBorderColor(this.j);
        this.b.setBorderWidth(this.k);
        mc(this.b);
    }
}
