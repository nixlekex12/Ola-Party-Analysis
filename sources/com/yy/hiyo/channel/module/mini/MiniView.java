package com.yy.hiyo.channel.module.mini;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MiniView extends YYRelativeLayout implements View.OnTouchListener {
    private View A;
    private View B;
    protected m a;
    private YYRelativeLayout b;
    private YYRelativeLayout c;
    private RecycleImageView d;
    private RecycleImageView f;
    private YYConstraintLayout g;
    private RecycleImageView h;
    private RecycleImageView i;
    private YYSvgaImageView j;
    private YYLinearLayout k;
    private YYLinearLayout l;
    private YYConstraintLayout m;
    private YYFrameLayout n;
    private YYFrameLayout o;
    private RecycleImageView p;
    private YYRelativeLayout q;
    private YYFrameLayout r;
    private RecycleImageView s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private com.yy.appbase.util.n.a x;
    private int y;
    private String z;

    class a implements a0 {
        final /* synthetic */ long a;
        final /* synthetic */ MiniView b;

        a(MiniView r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, String r4, String r5) {
            com.yy.base.logger.m.l("FTVoice RoomMiniView", "setAvatar onFail userInfo.uid=%d, msg=%s, response=%s", new Object[]{Long.valueOf(this.a), r4, r5});
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, List<UserInfoKS> r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.size() <= 0) goto L12;
            UserInfoKS r6 = r5.get(0);
            if (r6 != null) goto L8;
            return;
        L8:
            if (p1.E(r6.avatar) == true) goto L14;
            com.yy.base.logger.m.l("FTVoice RoomMiniView", "setAvatar userInfo.uid=%d", new Object[]{Long.valueOf(r6.uid)});
            com.yy.base.imageloader.g.Q(MiniView.X(this.b), r6.avatar + x1.s(75));
            return;
        L14:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class b extends com.yy.appbase.util.n.a {
        final /* synthetic */ MiniView k;

        b(MiniView r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r4, int r5) {
            if (r4 == false) goto L14;
            MiniView.Y(this.k, r5);
            if ((MiniView.Z(this.k).getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L16;
            ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) MiniView.Z(this.k).getLayoutParams();
            if (MiniView.Z(this.k).getParent() == null) goto L17;
            int r7 = ((View) MiniView.Z(this.k).getParent()).getHeight() - MiniView.Z(this.k).getBottom();
            if (r7 < w0.d(90.0f)) goto L10;
            return;
        L10:
            if (e0.i() == false) goto L12;
            MiniView r1 = this.k;
            int r2 = r6.getMarginStart();
        L13:
            r1.t0(r2, r6.topMargin - (w0.d(90.0f) - r7));
            return;
        L12:
            r1 = this.k;
            r2 = r6.leftMargin;
            goto L13
        L17:
            return;
        L16:
            return;
        L14:
            MiniView.Y(this.k, 0);
        }
    }

    public MiniView(Context r1) {
        super(r1);
        this.t = -1;
        this.z = "";
        f0(null);
    }

    public MiniView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.t = -1;
        this.z = "";
        f0(r2);
    }

    public MiniView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.t = -1;
        this.z = "";
        f0(r2);
    }

    public static /* synthetic */ void S(MiniView r0) {
        r0.h0();
    }

    public static /* synthetic */ void T(MiniView r0, int r1) {
        r0.i0(r1);
    }

    public static /* synthetic */ void U(MiniView r0) {
        r0.j0();
    }

    public static /* synthetic */ void V(MiniView r0) {
        r0.m0();
    }

    public static /* synthetic */ void W(MiniView r0) {
        r0.k0();
    }

    static /* synthetic */ RecycleImageView X(MiniView r0) {
        return r0.h;
    }

    static /* synthetic */ int Y(MiniView r0, int r1) {
        r0.y = r1;
        return r1;
    }

    static /* synthetic */ YYRelativeLayout Z(MiniView r0) {
        return r0.b;
    }

    private int g0(int r3) {
        int r0 = getCanScrollHeight() - this.y;
        if (r3 != 0) goto L7;
        r3 = getHeight();
    L7:
        return (r0 - r3) - w0.d(50.0f);
    }

    private int getCanScrollHeight() {
        if (getParent() == null) goto L5;
        int r0 = ((View) getParent()).getHeight();
    L6:
        if (r0 == 0) goto L8;
        return r0;
    L8:
        return w0.g(getContext());
    L5:
        r0 = 0;
        goto L6
    }

    private int getMaxTop() {
        return g0(0);
    }

    private /* synthetic */ void h0() {
        this.B.setVisibility(0);
    }

    private /* synthetic */ void i0(int r2) {
        if (r2 != 3) goto L5;
        boolean r3 = true;
    L6:
        x0(r3);
        post(new r(this));
        return;
    L5:
        r3 = false;
        goto L6
    }

    private /* synthetic */ void j0() {
        this.B.setVisibility(0);
    }

    private /* synthetic */ void k0() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        b0();
        post(new q(this));
    }

    private /* synthetic */ void m0() {
        this.B.setVisibility(0);
    }

    private void p0() {
        b r0 = new b(this, this);
        this.x = r0;
        com.yy.appbase.util.n.d(this, r0);
    }

    private void x0(boolean r6) {
        this.g.setVisibility(8);
        this.c.setVisibility(8);
        int r1 = 0;
        this.q.setVisibility(0);
        this.A = this.q;
        u r0 = this.a.getLocation();
        int r2 = r0.a;
        int r3 = r0.b;
        int r4 = r2 + r0.c;
        ViewGroup.LayoutParams r5 = this.q.getLayoutParams();
        if (r6 == false) goto L5;
        r5.width = x0.d(R.dimen.channel_mini_video_double_width) * 2;
        int r7 = R.dimen.channel_mini_video_double_height;
    L6:
        r5.height = x0.d(r7);
        int r8 = r5.width;
        int r9 = r4 - r8;
        if (r9 < 0) goto L11;
        r1 = r9;
    L11:
        if ((r8 + r1) <= w0.i()) goto L13;
        r1 = w0.i() - r5.width;
    L13:
        r0(r1, r3, r5.width, r5.height);
        this.q.setLayoutParams(r5);
        YYFrameLayout r10 = this.r;
        if ((r10 instanceof AspectRatioFrameLayout) == false) goto L20;
        AspectRatioFrameLayout r11 = (AspectRatioFrameLayout) r10;
        if (r6 == false) goto L18;
        int r12 = 3;
    L19:
        r11.setResizeMode(r12);
        goto L20
    L18:
        r12 = 1;
    L20:
        requestLayout();
        return;
    L5:
        r5.width = x0.d(R.dimen.channel_mini_video_width);
        r7 = R.dimen.channel_mini_video_height;
        goto L6
    }

    public void b0() {
        u r0 = this.a.getLocation();
        int r1 = r0.a;
        int r2 = r0.b;
        int r3 = r1 + r0.c;
        ViewGroup.LayoutParams r4 = this.A.getLayoutParams();
        int r5 = r4.width;
        if (r5 > 0) goto L6;
        r5 = this.A.getMeasuredWidth();
    L6:
        int r6 = r4.height;
        if (r6 > 0) goto L10;
        r6 = this.A.getMeasuredHeight();
    L10:
        int r7 = r3 - r5;
        if (r7 >= 0) goto L14;
        r7 = 0;
    L14:
        if ((r7 + r5) <= w0.i()) goto L16;
        r7 = w0.i() - r5;
    L16:
        r0(r7, r2, r5, r6);
        r4.width = r5;
        r4.height = r6;
        this.A.setLayoutParams(r4);
    }

    public void c0() {
        com.yy.base.logger.m.l("FTVoice RoomMiniView", "clickAvatar", new Object[0]);
        if (Build.VERSION.SDK_INT < 30) goto L5;
        this.r.removeAllViews();
    L5:
        setVisibility(8);
        m r0 = this.a;
        if (r0 == null) goto L8;
        r0.pB();
    L8:
        RoomTrack r1 = RoomTrack.INSTANCE;
        r1.smallIconClick(this.z);
        if (com.yy.base.utils.g.e() == false) goto L20;
        if (p1.G(this.z) == false) goto L20;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.z);
        if (r2 == null) goto L18;
        if (r2.v() != null) goto L20;
    L18:
        throw new RuntimeException(this.z + " is valid!");
    L20:
        if (this.a.d9(this.z) == false) goto L23;
        r1.miniClick(this.z);
        return;
    }

    protected void d0() {
        com.yy.base.logger.m.l("FTVoice RoomMiniView", "close click", new Object[0]);
        m r0 = this.a;
        if (r0 == null) goto L5;
        r0.P();
    L5:
        RoomTrack.INSTANCE.smallIconCloseClick(this.z);
    }

    public void f0(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.layout_min_room_channel, this);
        setTag("FTVoice RoomMiniView");
        this.b = this;
        this.B = findViewById(R.id.containerLayout);
        this.q = (YYRelativeLayout) findViewById(R.id.layout_video);
        this.c = (YYRelativeLayout) findViewById(R.id.layout_channel);
        this.g = (YYConstraintLayout) findViewById(R.id.layout_room);
        this.m = (YYConstraintLayout) findViewById(R.id.layout_multi_video);
        this.h = (RecycleImageView) findViewById(R.id.iv_avatar_room);
        this.d = (RecycleImageView) findViewById(R.id.iv_avatar_channel);
        this.r = (YYFrameLayout) findViewById(R.id.videoContainer);
        this.b.setOnTouchListener(this);
        this.i = (RecycleImageView) findViewById(R.id.roomCloseIv);
        this.j = (YYSvgaImageView) findViewById(R.id.avatar_svga);
        this.f = (RecycleImageView) findViewById(R.id.channelCloseIv);
        this.s = (RecycleImageView) findViewById(R.id.videoCloseIv);
        this.n = (YYFrameLayout) findViewById(R.id.multiVideoContainer);
        this.o = (YYFrameLayout) findViewById(R.id.multi_video_audio_seat_container);
        this.p = (RecycleImageView) findViewById(R.id.multiVideoCloseIv);
        this.k = (YYLinearLayout) findViewById(R.id.multiVideoCover1);
        this.l = (YYLinearLayout) findViewById(R.id.multiVideoCover2);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        p0();
    }

    public int getMiniViewType() {
        return this.t;
    }

    public ViewGroup getMultiVideoAudioSeatContainer() {
        return this.o;
    }

    public YYFrameLayout getMultiVideoContainer() {
        return this.n;
    }

    public YYFrameLayout getVideoContainer() {
        return this.r;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void n0(String r2, long r3) {
        if (p1.E(r2) == true) goto L5;
        com.yy.base.imageloader.g.Q(this.h, r2 + x1.s(75));
        return;
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new a(this, r3));
    }

    public void o0(String r7, int r8, long r9) {
        com.yy.hiyo.channel.base.utils.a.a.b(r8, r7, r9, this.d);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.util.n.a r0 = this.x;
        if (r0 == null) goto L6;
        com.yy.appbase.util.n.c(this, r0);
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r9, MotionEvent r10) {
        int r0 = r10.getAction() & 255;
        int r3 = 0;
        if (r0 == 0) goto L103;
        if (r0 == 1) goto L44;
        if (r0 != 2) goto L106;
        int r1 = ((int) r10.getRawX()) - this.u;
        int r5 = ((int) r10.getRawY()) - this.v;
        int r6 = r9.getLeft() + r1;
        int r11 = r9.getTop() + r5;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("FTVoice RoomMiniView", "ACTION_MOVE dx=%d, dy=%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r5)});
    L12:
        if (Math.abs(r1) <= ViewConfiguration.getTouchSlop()) goto L14;
    L15:
        this.w = true;
    L16:
        int r2 = (w0.j(getContext()) - getWidth()) - 0;
        int r4 = getMaxTop();
        if (e0.i() == false) goto L27;
        int r7 = (w0.j(getContext()) - getWidth()) - r6;
        if (r7 < 0) goto L42;
        if (r7 > r2) goto L42;
        if (r11 < 0) goto L42;
        if (r11 > r4) goto L42;
        View r8 = this.A;
        if (r8 == null) goto L26;
        r0(r7, r11, r8.getMeasuredWidth(), this.A.getMeasuredHeight());
        goto L42
    L26:
        q0(r7, r11);
    L42:
        this.u = (int) r10.getRawX();
        this.v = (int) r10.getRawY();
        goto L106
    L27:
        if (r6 >= 0) goto L29;
        if (r11 < 0) goto L42;
    L29:
        if (r6 <= r2) goto L31;
        r6 = r2;
    L31:
        if (r11 <= r4) goto L33;
        r11 = r4;
    L33:
        if (r6 >= 0) goto L35;
        r6 = 0;
    L35:
        if (r11 < 0) goto L38;
        r3 = r11;
    L38:
        View r12 = this.A;
        if (r12 == null) goto L41;
        r0(r6, r3, r12.getMeasuredWidth(), this.A.getMeasuredHeight());
        goto L42
    L41:
        q0(r6, r3);
        goto L42
    L14:
        if (Math.abs(r5) <= ViewConfiguration.getTouchSlop()) goto L16;
    L106:
        return true;
    L44:
        if (com.yy.base.g.f == false) goto L47;
        com.yy.base.logger.m.l("FTVoice RoomMiniView", "ACTION_UP", new Object[0]);
    L47:
        if (this.w == true) goto L106;
        int r13 = this.t;
        if (r13 == 2) goto L90;
        if (r13 == 3) goto L90;
        if (r13 == 0) goto L55;
        if (r13 != 1) goto L72;
        if (e0.i() == false) goto L69;
        if (r10.getX() <= this.f.getWidth()) goto L100;
    L101:
        c0();
    L100:
        d0();
        goto L106
    L69:
        if (r10.getX() > this.d.getWidth()) goto L100;
    L72:
        if (r13 != 4) goto L106;
        if (e0.i() == false) goto L82;
        float r14 = r10.getX();
        int r15 = this.p.getWidth();
        int r16 = com.yy.appbase.f.a;
        if (r14 >= (r15 + r16)) goto L101;
        if (r10.getX() <= r16) goto L101;
        if (r10.getY() >= (this.p.getHeight() + com.yy.appbase.f.r)) goto L101;
    L82:
        float r17 = r10.getX();
        int r18 = getWidth() - this.p.getWidth();
        int r19 = com.yy.appbase.f.a;
        if (r17 <= (r18 - r19)) goto L101;
        if (r10.getX() >= (getWidth() - r19)) goto L101;
        if (r10.getY() >= (this.p.getHeight() + com.yy.appbase.f.r)) goto L101;
    L55:
        if (e0.i() == false) goto L60;
        if (r10.getX() > this.i.getWidth()) goto L101;
    L60:
        if (r10.getX() > this.h.getWidth()) goto L100;
    L90:
        if (e0.i() == false) goto L97;
        if (r10.getX() >= this.s.getWidth()) goto L101;
        if (r10.getY() >= this.s.getHeight()) goto L101;
    L97:
        if (r10.getX() <= (getWidth() - this.s.getWidth())) goto L101;
        if (r10.getY() >= this.s.getHeight()) goto L101;
    L103:
        if (com.yy.base.g.f == false) goto L105;
        com.yy.base.logger.m.l("FTVoice RoomMiniView", "ACTION_DOWN", new Object[0]);
    L105:
        this.u = (int) r10.getRawX();
        this.v = (int) r10.getRawY();
        this.w = false;
        goto L106
    }

    public void q0(int r2, int r3) {
        r0(r2, r3, -1, -1);
    }

    public void r0(int r2, int r3, int r4, int r5) {
        int r0 = g0(r5);
        if (r3 <= r0) goto L5;
        r3 = r0;
    L5:
        if (r4 > 0) goto L7;
        this.a.b1(r2, r3);
    L8:
        t0(r2, r3);
        return;
    L7:
        this.a.rt(r2, r3, r4, r5);
        goto L8
    }

    public void setAvatarLocal(int r2) {
        com.yy.base.imageloader.g.P(this.h, r2);
    }

    public void setCover(String r3) {
        com.yy.base.imageloader.g.C(this.h, r3, 52, 52);
    }

    public void setMiniViewType(final int r7) {
        if (this.t != r7) goto L5;
        return;
    L5:
        this.t = r7;
        this.B.setVisibility(4);
        if (r7 == 1) goto L15;
        if (r7 == 2) goto L14;
        if (r7 == 3) goto L14;
        YYConstraintLayout r0 = this.g;
        if (r7 == 4) goto L13;
        r0.setVisibility(0);
        this.c.setVisibility(8);
        this.q.setVisibility(8);
        View r1 = this.g;
    L12:
        this.A = r1;
    L16:
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L19;
        t0(w0.i() / 2, getCanScrollHeight() / 2);
        Runnable r8 = new o(this);
    L20:
        post(r8);
        return;
    L19:
        r8 = new p(this);
        goto L20
    L13:
        r0.setVisibility(8);
        this.c.setVisibility(8);
        this.q.setVisibility(8);
        this.m.setVisibility(0);
        r1 = this.m;
    L14:
        post(new n(this, r7));
        goto L16
    L15:
        this.g.setVisibility(8);
        this.c.setVisibility(0);
        this.q.setVisibility(8);
        r1 = this.c;
        goto L12
    }

    public void setPresenter(m r1) {
        this.a = r1;
    }

    public void setRoomId(String r1) {
        this.z = r1;
    }

    public void setVideoRatio(float r3) {
        YYFrameLayout r0 = this.r;
        if ((r0 instanceof AspectRatioFrameLayout) == false) goto L6;
        ((AspectRatioFrameLayout) r0).setAspectRatio(r3);
        return;
    }

    public void t0(int r2, int r3) {
        if ((this.b.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        r0.leftMargin = r2;
        r0.setMarginStart(r2);
        r0.topMargin = r3;
        this.b.setLayoutParams(r0);
        return;
    }

    public void u0() {
        if (this.j.m() == true) goto L6;
        DyResLoader.a.m(this.j, x2.C, true);
        return;
    }

    public void v0() {
        if (this.j.m() == false) goto L6;
        this.j.I();
        return;
    }

    public void w0(int r4) {
        if (this.m.getVisibility() == 0) goto L6;
        return;
    L6:
        if (r4 != 0) goto L10;
        this.k.setVisibility(0);
    L8:
        this.l.setVisibility(0);
        return;
    L10:
        if (r4 != 1) goto L12;
        this.k.setVisibility(8);
        goto L8
    L12:
        this.k.setVisibility(8);
        this.l.setVisibility(8);
    }
}
