package com.yy.hiyo.videorecord.video;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.hiyo.videorecord.VideoConstant;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.hiyo.videorecord.video.view.e.d, com.yy.hiyo.videorecord.d {
    private com.yy.hiyo.videorecord.video.view.e a;
    private ViewGroup b;
    private Context c;
    private com.yy.hiyo.videorecord.base.a d;
    private int e;
    private boolean f;
    private com.yy.weight.span.d g;
    private e h;
    private ViewGroup i;
    private int j;

    /* JADX INFO: renamed from: com.yy.hiyo.videorecord.video.a$a, reason: collision with other inner class name */
    class C2433a implements com.yy.hiyo.videorecord.video.view.b.c {
        final /* synthetic */ a a;

        C2433a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.video.view.b.c
        public void a(com.yy.hiyo.videorecord.video.view.e r3) {
            r3.setChangeState(true);
            r3.setDetachedNotRecycled(true);
            a.z(this.a).removeView(r3);
            m.l("BBSVideoViewSlot", "onBeforeShow mBBSVideoVIewFullDialog %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.videorecord.video.view.b.c
        public void b(com.yy.hiyo.videorecord.video.view.e r3) {
            com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
            m.l("BBSVideoViewSlot", "onDismiss mBBSVideoVIewFullDialog", new Object[0]);
        }

        @Override // com.yy.hiyo.videorecord.video.view.b.c
        public void c(com.yy.hiyo.videorecord.video.view.e r4) {
            if (a.A(this.a) == null) goto L6;
            a.A(this.a).O0(null, false);
        L6:
            if (a.B(this.a).getParent() != null) goto L8;
        L10:
            r4.setChangeState(true);
            r4.setVideoScaleType(1);
            r4.K();
            r4.G(a.C(this.a), a.D(this.a));
            a.z(this.a).addView(r4);
            if (a.E(this.a) == true) goto L13;
            r4.setDetachedNotRecycled(false);
        L13:
            m.l("BBSVideoViewSlot", "onBeforeDismiss mBBSVideoVIewFullDialog", new Object[0]);
            return;
        L8:
            if ((a.B(this.a).getParent() instanceof ViewGroup) == false) goto L10;
            ((ViewGroup) a.B(this.a).getParent()).removeView(a.B(this.a));
            goto L10
        }
    }

    class b implements h0 {
        final /* synthetic */ CheckBox a;
        final /* synthetic */ a b;

        b(a r1, CheckBox r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            a.F(this.b, this.a);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "no_wifi_pop_yes_click"));
            a.G(this.b, this.a);
            a.B(this.b).t(a.I(this.b));
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ CheckBox a;
        final /* synthetic */ a b;

        c(a r1, CheckBox r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            a.F(this.b, this.a);
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton r2, boolean r3) {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "no_wifi_pop_click"));
        }
    }

    public interface e {
        void O0(@Nullable Bitmap r1, boolean r2);

        void Z();

        boolean a();

        void e();

        void g();

        ViewGroup getBBSParent();

        void v();
    }

    public a(e r7, com.yy.hiyo.videorecord.base.a r8, boolean r9, com.yy.weight.span.d r10) {
        this(r7, r8, r9, r10, null);
        m.l("BBSVideoViewSlot", "init %s isRecycled %s", new Object[]{r8.e, Boolean.valueOf(r9)});
    }

    public a(e r9, com.yy.hiyo.videorecord.base.a r10, boolean r11, com.yy.weight.span.d r12, ViewGroup r13) {
        this(r9, r10, r11, r12, r13, VideoConstant.VideoType.LIST.getType());
    }

    public a(e r2, com.yy.hiyo.videorecord.base.a r3, boolean r4, com.yy.weight.span.d r5, ViewGroup r6, int r7) {
        this.j = VideoConstant.VideoType.LIST.getType();
        ViewGroup r0 = r2.getBBSParent();
        this.b = r0;
        this.c = r0.getContext();
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r2;
        this.i = r6;
        this.j = r7;
        M(r5);
    }

    static /* synthetic */ e A(a r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.videorecord.video.view.e B(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.videorecord.base.a C(a r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.weight.span.d D(a r0) {
        return r0.g;
    }

    static /* synthetic */ boolean E(a r0) {
        return r0.f;
    }

    static /* synthetic */ void F(a r0, CheckBox r1) {
        r0.J(r1);
    }

    static /* synthetic */ void G(a r0, CheckBox r1) {
        r0.O(r1);
    }

    static /* synthetic */ String I(a r0) {
        return r0.L();
    }

    private void J(CheckBox r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "no_wifi_pop_no_click"));
        O(r4);
        if (r4.isChecked() == true) goto L6;
        d1.y("key_video_every_day", "");
        return;
    }

    private String L() {
        return this.d.e;
    }

    private void M(com.yy.weight.span.d r6) {
        if (this.a != null) goto L5;
    L9:
        this.b.removeAllViews();
    L11:
        if (this.a != null) goto L14;
        com.yy.hiyo.videorecord.video.view.e r0 = com.yy.hiyo.videorecord.video.view.e.m(this.c);
        this.a = r0;
        m.l("BBSVideoViewSlot", "initVideoView create BBSVideoView %s", new Object[]{Integer.valueOf(r0.hashCode())});
    L14:
        if (this.a.getParent() == null) goto L16;
        ((ViewGroup) this.a.getParent()).removeAllViews();
    L16:
        this.a.setBBSVideoViewListener(this);
        this.a.setVideoWindowType(this.j);
        if (this.a.getParent() != null) goto L19;
        this.b.addView(this.a);
    L19:
        this.a.z();
        this.a.setChangeState(false);
        this.a.setUrl(L());
        if (this.h.a() == false) goto L22;
        this.a.setVideoScaleType(2);
        this.a.H();
        this.a.F(this.d, r6);
        return;
    L22:
        this.a.setVideoScaleType(1);
        this.a.K();
        this.a.G(this.d, r6);
        return;
    L5:
        if (this.b.getChildCount() <= 0) goto L9;
        if ((this.b.getChildAt(0) instanceof com.yy.hiyo.videorecord.video.view.e) == false) goto L9;
        this.a = (com.yy.hiyo.videorecord.video.view.e) this.b.getChildAt(0);
        m.l("BBSVideoViewSlot", "initVideoView reused pre BBSVideoView %s", new Object[]{Integer.valueOf(this.b.getChildAt(0).hashCode())});
        goto L11
    }

    private void N(String r3) {
        if (this.h.a() == false) goto L6;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", r3));
        return;
    }

    private void O(CheckBox r3) {
        if (r3.isChecked() == false) goto L5;
        d1.u("key_video_month_tips", true);
        d1.y("key_video_every_month", com.yy.base.utils.m.c(new Date(), "yyyy-MM"));
    L6:
        r3.setOnCheckedChangeListener(new d(this));
        return;
    L5:
        d1.u("key_video_month_tips", false);
        goto L6
    }

    private void P(boolean r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_no_wifi_pop_show"));
        View r0 = LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_video_play_select, null);
        CheckBox r1 = (CheckBox) r0.findViewById(R.id.checkbox);
        r1.setChecked(r4);
        i0 r5 = new i0.d().f(x0.k(R.string.dialog_btn_yes)).g(x0.k(R.string.dialog_btn_no)).h(r0).b(new c(this, r1)).d(new b(this, r1)).a();
        new com.yy.framework.core.ui.dialog.frame.h(this.b.getContext()).x(r5);
    }

    static /* synthetic */ ViewGroup z(a r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void H() {
        N("video_page_play_click");
    }

    public void K() {
        this.a.setDetachedNotRecycled(true);
        m.l("BBSVideoViewSlot", "detachedParent", new Object[0]);
    }

    public void Q() {
        if (this.h == null) goto L6;
        Bitmap r0 = this.a.getCurrentFrame();
        com.yy.hiyo.camera.base.b.a.d(new BitmapDrawable(this.a.getResources(), r0));
        this.h.O0(r0, true);
    L6:
        if (this.i != null) goto L8;
        com.yy.hiyo.videorecord.video.view.b r1 = new com.yy.hiyo.videorecord.video.view.b(this.c, this.a, this.d, this.h);
    L9:
        r1.k(new C2433a(this));
        r1.show();
        m.l("BBSVideoViewSlot", "show mBBSVideoVIewFullDialog", new Object[0]);
        return;
    L8:
        r1 = new com.yy.hiyo.videorecord.video.view.b(this.c, this.a, this.d, this.h, this.i);
        goto L9
    }

    @Override // com.yy.hiyo.videorecord.d
    public void a() {
        if (this.a.getParent() == null) goto L6;
        ((ViewGroup) this.a.getParent()).removeAllViews();
        this.a.x();
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public int b() {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getVideoDuring();
    }

    @Override // com.yy.hiyo.videorecord.d
    public int c() {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getCurPosition();
    L7:
        return this.e;
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void d() {
        ((com.yy.appbase.service.audioplay.g) ServiceManagerProxy.getService(com.yy.appbase.service.audioplay.g.class)).release();
        if (this.f == true) goto L5;
        this.a.setPosition(this.e);
    L5:
        boolean r0 = d1.g("key_video_month_tips", false);
        if (com.yy.base.utils.network.g.Q(this.b.getContext()) == true) goto L14;
        if (r0 == false) goto L12;
        if (com.yy.base.utils.m.p() == true) goto L14;
    L13:
        P(r0);
    L15:
        m.l("BBSVideoViewSlot", "Start Play", new Object[0]);
        return;
    L12:
        if (com.yy.base.utils.m.t() == false) goto L13;
    L14:
        this.h.Z();
        this.a.t(L());
        goto L15
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void e() {
        e r0 = this.h;
        if (r0 == null) goto L6;
        r0.e();
    L6:
        if (this.a.getChildCount() != 0) goto L11;
        TextureView r1 = com.yy.hiyo.videorecord.video.common.impl.c.x().j();
        if (r1 == null) goto L12;
        this.a.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void f(IPlayerStateUpdateListener r2) {
        this.a.setPlayerStateUpdateListener(r2);
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void g() {
        e r0 = this.h;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void h(com.yy.hiyo.videorecord.d.b r2) {
        this.a.setVideoLengthUpdateListener(r2);
    }

    @Override // com.yy.hiyo.videorecord.d
    public void i(int r2) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.setContainerClickStrategy(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void j(int r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void k(boolean r2) {
        this.a.setChangeState(r2);
    }

    @Override // com.yy.hiyo.videorecord.d
    public void l(int r3, boolean r4) {
        if (this.h.a() == false) goto L5;
    L7:
        boolean r0 = false;
    L8:
        this.a.setMute(r0);
        this.a.v(L(), r3, r4);
        return;
    L5:
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().C() == false) goto L7;
        r0 = true;
        goto L8
    }

    @Override // com.yy.hiyo.videorecord.d
    public void m(int r3, int r4) {
        if (this.h.a() == false) goto L5;
    L7:
        boolean r0 = false;
    L8:
        this.a.setMute(r0);
        this.a.u(L(), r3, r4);
        return;
    L5:
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().C() == false) goto L7;
        r0 = true;
        goto L8
    }

    @Override // com.yy.hiyo.videorecord.d
    public void n(int r2) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBorderWidth(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void o(long r2) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.A(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void p(int r2) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBorderColor(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void pause() {
        com.yy.hiyo.video.base.player.e r0 = com.yy.hiyo.videorecord.video.common.impl.c.x().g();
        if (r0 != this.a) goto L6;
        if (r0 == null) goto L6;
        com.yy.hiyo.videorecord.video.common.impl.c.x().pause();
        m.l("BBSVideoViewSlot", "Pause VideoView %s", new Object[]{Integer.valueOf(r0.hashCode())});
        return;
    L6:
        m.l("BBSVideoViewSlot", "Pause VideoView Failed, %s Player is Not Cur Playing", new Object[]{String.valueOf(r0)});
    }

    @Override // com.yy.hiyo.videorecord.d
    public boolean q() {
        return this.a.q();
    }

    @Override // com.yy.hiyo.videorecord.d
    public void r(float r2, float r3, float r4, float r5) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.B(r2, r3, r4, r5);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void resume() {
        com.yy.hiyo.video.base.player.e r0 = com.yy.hiyo.videorecord.video.common.impl.c.x().g();
        if (r0 != this.a) goto L6;
        if (r0 == null) goto L6;
        com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
        m.l("BBSVideoViewSlot", "Resume VideoView %s", new Object[]{Integer.valueOf(r0.hashCode())});
        return;
    L6:
        m.l("BBSVideoViewSlot", "Resume VideoView Failed, %s Player is Not Cur Playing", new Object[]{String.valueOf(r0)});
    }

    @Override // com.yy.hiyo.videorecord.d
    public void s() {
        if ((com.yy.hiyo.videorecord.video.common.impl.c.x().g() instanceof com.yy.hiyo.videorecord.video.view.e) == false) goto L6;
        com.yy.hiyo.videorecord.video.view.e r0 = (com.yy.hiyo.videorecord.video.view.e) com.yy.hiyo.videorecord.video.common.impl.c.x().g();
        r0.setDetailBack(true);
        r0.setMuteImage(0);
        r0.setMute(com.yy.hiyo.videorecord.video.common.impl.c.x().C());
        r0.setDetachedNotRecycled(false);
        r0.setVideoWindowType(VideoConstant.VideoType.LIST.getType());
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void t(com.yy.hiyo.videorecord.d.c r2) {
        this.a.setVideoProgressChangeListener(r2);
    }

    @Override // com.yy.hiyo.videorecord.d
    public void u(com.yy.hiyo.videorecord.d.InterfaceC2432d r2) {
        this.a.setVideoProgressLayoutListener(r2);
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void v() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_full_click"));
        e r0 = this.h;
        if (r0 != null) goto L5;
        Q();
    L6:
        m.l("BBSVideoViewSlot", "onClickFullScreen", new Object[0]);
        return;
    L5:
        r0.v();
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.d
    public void w(boolean r2) {
        com.yy.hiyo.videorecord.video.view.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.M(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d
    public void x() {
        K();
        m.l("BBSVideoViewSlot", "onDetached", new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.video.view.e.d
    public void y() {
        N("video_page_pause_click");
    }
}
