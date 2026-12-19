package com.yy.hiyo.channel.component.act;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.base.ui.banner.ExtendedBanner;
import com.yy.hiyo.mvp.base.g;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityContainer extends YYConstraintLayout implements g, View.OnTouchListener {
    private static final int w = 0;
    private static final int x = 0;
    private YYConstraintLayout d;
    private ExtendedBanner f;
    private com.yy.hiyo.channel.component.act.rightbanner.b g;
    private int h;
    private int i;
    private float j;
    private float k;
    private float l;
    private float m;
    private boolean n;
    private int o;
    private c p;
    private x q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private com.yy.hiyo.channel.component.act.c v;

    class a implements u<Boolean> {
        final /* synthetic */ ActivityContainer a;

        a(ActivityContainer r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r5) {
            if (r5 == null) goto L11;
            int r1 = 0;
            m.l("ActivityContainer", "onChanged %b", new Object[]{r5});
            if (ActivityContainer.r3(this.a) == false) goto L12;
            ActivityContainer r0 = this.a;
            if (Boolean.TRUE.equals(r5) == true) goto L9;
            r1 = 8;
        L9:
            r0.setVisibility(r1);
            return;
        L12:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
            a(r1);
        }
    }

    class b implements u<RoomActivityActionList> {
        final /* synthetic */ ActivityContainer a;

        b(ActivityContainer r1) {
            this.a = r1;
        }

        public void a(@Nullable RoomActivityActionList r10) {
            if (r10 != null) goto L5;
        L25:
            ActivityContainer.v3(this.a, false);
            ActivityContainer.s3(this.a, false);
        L27:
            if (ActivityContainer.w3(this.a) == null) goto L34;
            ActivityContainer.w3(this.a).o(r10);
            return;
        L34:
            return;
        L5:
            if (r.f(r10.list) == true) goto L25;
            ArrayList r1 = new ArrayList(r10.list);
            m.l("ActivityContainer", "onChanged size=%s", new Object[]{Integer.valueOf(r1.size())});
            int r3 = 0;
            int r4 = 0;
        L8:
            if (r3 >= r1.size()) goto L20;
            RoomActivityAction r5 = (RoomActivityAction) r1.get(r3);
            if (r5 == null) goto L19;
            ActivityContainer.t3(this.a, r5.width, r5.height);
            int r6 = r5.height;
            if (r6 <= 0) goto L16;
            int r7 = r5.width;
            if (r7 <= 0) goto L16;
            int r8 = (r6 * 100) / r7;
        L17:
            if (r4 >= r8) goto L19;
            r4 = r8;
        L16:
            r8 = 0;
        L19:
            r3 = r3 + 1;
            goto L8
        L20:
            ActivityContainer.u3(this.a, r4);
            ActivityContainer.v3(this.a, true);
            ActivityContainer.s3(this.a, true);
            if (this.a.getMeasuredHeight() <= 0) goto L27;
            if (this.a.getMeasuredHeight() <= 0) goto L27;
            ActivityContainer r2 = this.a;
            r2.onSizeChanged(r2.getMeasuredHeight(), this.a.getMeasuredHeight(), 0, 0);
            goto L27
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable RoomActivityActionList r1) {
            a(r1);
        }
    }

    public interface c {
        void a(float r1, float r2);

        void b(float r1);

        void c(float r1);
    }

    static {
        w = x0.d(R.dimen.room_act_max_width);
        x = x0.d(R.dimen.room_act_container_max_height);
    }

    public ActivityContainer(Context r2) {
        super(r2);
        this.q = new x("ActivityContainer");
        this.t = true;
        this.u = false;
        z3(null);
    }

    public ActivityContainer(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.q = new x("ActivityContainer");
        this.t = true;
        this.u = false;
        z3(r3);
    }

    public ActivityContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.q = new x("ActivityContainer");
        this.t = true;
        this.u = false;
        z3(r2);
    }

    private int B3(int r3) {
        int r0 = Math.min(w0.d((this.i / 2) + 10), x);
        if (r3 >= r0) goto L6;
        return r3;
    L6:
        return r0;
    }

    private int C3(int r3) {
        int r0 = Math.min(w0.d((this.h / 2) + 10), w);
        if (r3 >= r0) goto L6;
        return r3;
    L6:
        return r0;
    }

    private void D3(int r8, int r9) {
        if (this.f != null) goto L5;
        return;
    L5:
        m.l("ActivityContainer", "setBannerSize before width=%d, height=%d, mBannerWidth=%d, mBannerHeight=%d", new Object[]{Integer.valueOf(r8), Integer.valueOf(r9), Integer.valueOf(this.h), Integer.valueOf(this.i)});
        int r10 = B3(r9);
        int r11 = C3(r8);
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        if (r0.width == r11) goto L8;
        r0.width = r11;
        boolean r5 = true;
    L10:
        if (r0.height == r10) goto L12;
        r0.height = r10;
        r5 = true;
    L12:
        if (r5 == false) goto L17;
        m.l("ActivityContainer", "setBannerSize width=%d, height=%d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r10)});
        this.f.setLayoutParams(r0);
        com.yy.hiyo.channel.component.act.c r12 = this.v;
        if (r12 == null) goto L18;
        r12.p();
        return;
    L18:
        return;
    L17:
        return;
    L8:
        r5 = false;
        goto L10
    }

    private void H3(int r4) {
        m.l("ActivityContainer", "updateContainerHeight maxHeight %s", new Object[]{Integer.valueOf(r4)});
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        if (this.o == r4) goto L8;
        if (r0 == null) goto L9;
        r0.height = (f.i * r4) / 100;
        this.o = r4;
        setLayoutParams(r0);
        return;
    L9:
        return;
    }

    private void J3() {
        int r1 = 0;
        if (this.t == true) goto L5;
    L7:
        int r0 = 8;
    L8:
        setVisibility(r0);
        ExtendedBanner r2 = this.f;
        if (this.t == true) goto L11;
    L13:
        r1 = 8;
    L14:
        r2.setVisibility(r1);
        return;
    L11:
        if (this.u == false) goto L13;
    L5:
        if (this.u == false) goto L7;
        r0 = 0;
        goto L8
    }

    private float getBannerRatio() {
        return (w * 1.0f) / x;
    }

    static /* synthetic */ boolean r3(ActivityContainer r0) {
        return r0.n;
    }

    static /* synthetic */ boolean s3(ActivityContainer r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    private void setBannerVisible(boolean r1) {
        this.u = r1;
        J3();
    }

    static /* synthetic */ void t3(ActivityContainer r0, int r1, int r2) {
        r0.y3(r1, r2);
    }

    static /* synthetic */ void u3(ActivityContainer r0, int r1) {
        r0.H3(r1);
    }

    static /* synthetic */ void v3(ActivityContainer r0, boolean r1) {
        r0.setBannerVisible(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.act.c w3(ActivityContainer r0) {
        return r0.v;
    }

    private void y3(int r2, int r3) {
        if (r2 <= this.h) goto L6;
        this.h = r2;
    L6:
        if (r3 <= this.i) goto L9;
        this.i = r3;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        super.dispatchTouchEvent(r1);
        return true;
    }

    public int[] getContainerLocation() {
        int[] r0 = new int[2];
        getLocationInWindow(r0);
        com.yy.weight.f.a.b(r0);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q.E0(Lifecycle.Event.ON_START);
    }

    public void onDestroy() {
        this.g = null;
        this.v = null;
        ExtendedBanner r1 = this.f;
        if (r1 == null) goto L6;
        r1.Vc(null);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.channel.component.act.c r0 = this.v;
        if (r0 == null) goto L5;
        r0.k();
    L5:
        this.q.E0(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r6) {
        if (r6.getAction() != 0) goto L6;
        this.j = r6.getY();
        this.k = r6.getX();
        this.r = (int) r6.getRawY();
    L30:
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(r6);
    L6:
        if (r6.getAction() != 2) goto L26;
        this.l = r6.getY();
        this.m = r6.getX();
        float r0 = this.j;
        float r2 = this.l;
        if ((r0 - r2) <= 50.0f) goto L13;
        c r3 = this.p;
        if (r3 == null) goto L18;
        r3.b(r0 - r2);
    L18:
        if (Math.abs(this.l - this.j) < 5.0f) goto L24;
        if ((Math.abs(this.m - this.k) - Math.abs(this.l - this.j)) > 0.0f) goto L24;
        return true;
    L24:
        return super.onInterceptTouchEvent(r6);
    L13:
        if ((r2 - r0) <= 50.0f) goto L18;
        c r4 = this.p;
        if (r4 == null) goto L18;
        r4.c(r0 - r2);
        goto L18
    L26:
        if (r6.getAction() != 1) goto L30;
        float r1 = r6.getY();
        this.l = r1;
        c r5 = this.p;
        if (r5 == null) goto L30;
        r5.a(this.j, r1);
        goto L30
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        com.yy.hiyo.channel.component.act.rightbanner.b r6 = this.g;
        if (r6 == null) goto L6;
        r6.U7(getContainerLocation());
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        ViewGroup r3 = (ViewGroup) getParent();
        if (r3 == null) goto L6;
        this.s = r3.getHeight();
        return;
    }

    public void onPause() {
        this.q.E0(Lifecycle.Event.ON_PAUSE);
        this.f.pd();
        com.yy.hiyo.channel.component.act.c r0 = this.v;
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.component.act.rightbanner.ui.d r1 = r0.l();
        if ((r1 instanceof com.yy.hiyo.channel.component.act.rightbanner.ui.a) == false) goto L9;
        ((com.yy.hiyo.channel.component.act.rightbanner.ui.a) r1).onPause();
        return;
    L9:
        return;
    }

    public void onResume() {
        this.q.E0(Lifecycle.Event.ON_RESUME);
        this.f.od();
        com.yy.hiyo.channel.component.act.c r0 = this.v;
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.component.act.rightbanner.ui.d r1 = r0.l();
        if ((r1 instanceof com.yy.hiyo.channel.component.act.rightbanner.ui.a) == false) goto L9;
        ((com.yy.hiyo.channel.component.act.rightbanner.ui.a) r1).onResume();
        return;
    L9:
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r1 <= 0) goto L11;
        if (r2 > 0) goto L6;
        return;
    L6:
        if (this.h > 0) goto L8;
        return;
    L8:
        if (this.i <= 0) goto L14;
        D3(r1, r2);
        return;
    L14:
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        int r0 = r7.getAction() & 255;
        int r2 = 0;
        if (r0 == 1) goto L18;
        if (r0 != 2) goto L20;
        int r1 = ((int) r7.getRawY()) - this.r;
        int r8 = r6.getTop() + r1;
        if (com.yy.base.g.f == false) goto L10;
        m.l("ActivityContainer", "ACTION_MOVE dy=%d", new Object[]{Integer.valueOf(r1)});
    L10:
        int r3 = this.s - getHeight();
        if (r8 <= r3) goto L13;
        r8 = r3;
    L13:
        if (r8 < 0) goto L16;
        r2 = r8;
    L16:
        setLocation(r2);
        this.r = (int) r7.getRawY();
    L20:
        return true;
    L18:
        if (com.yy.base.g.f == false) goto L20;
        m.l("ActivityContainer", "ACTION_UP", new Object[0]);
        goto L20
    }

    public void setLocation(int r2) {
        if ((this.d.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        r0.topMargin = r2;
        this.d.setLayoutParams(r0);
        return;
    }

    public void setPresenter(com.yy.hiyo.channel.component.act.rightbanner.b r4) {
        this.g = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.act.c r0 = new com.yy.hiyo.channel.component.act.c(r4);
        this.v = r0;
        ExtendedBanner r1 = this.f;
        if (r1 == null) goto L8;
        r1.Vc(r0);
    L8:
        r4.Lc().j(this.q, new a(this));
        r4.Id().j(this.q, new b(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.act.rightbanner.b) r1);
    }

    public void setTouchEventListener(c r1) {
        this.p = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public void setVisible(boolean r1) {
        this.t = r1;
        J3();
    }

    public void z3(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.room_activity_container_channel, this);
        this.d = this;
        setOnTouchListener(this);
        ExtendedBanner r3 = (ExtendedBanner) findViewById(R.id.voice_banner);
        this.f = r3;
        r3.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.f.dd(6);
        this.f.Nc(true);
        setBannerVisible(false);
    }
}
