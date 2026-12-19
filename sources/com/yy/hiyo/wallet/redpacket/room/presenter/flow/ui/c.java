package com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import net.ihago.money.api.redpacket.PacketInfo;

/* JADX INFO: loaded from: classes9.dex */
public class c extends YYFrameLayout implements com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.b, RedPacketFloatingBannerView.d {
    private com.yy.hiyo.wallet.redpacket.room.presenter.flow.c a;
    private PacketInfo b;
    private Set<e> c;
    private CopyOnWriteArraySet<e> d;
    RedPacketFloatingBannerView f;
    private boolean g;
    private String h;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;
        final /* synthetic */ c f;

        a(c r1, SVGAImageView r2, int r3, int r4, float r5, float r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            this.a.setVisibility(8);
            this.f.removeView(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            if (this.a.getParent() == null) goto L6;
            m.d("RedPacketFlatingContiner", "view had parent????", new Object[0]);
            return;
        L6:
            FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(this.b, this.c);
            this.f.addView(this.a, r5);
            this.a.setTranslationX(this.d);
            this.a.setTranslationY(this.e);
            this.a.setVisibility(0);
            this.a.A();
        }
    }

    class b implements com.opensource.svgaplayer.e {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                r0.b.removeView(r0.a);
            }
        }

        b(c r1, SVGAImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.setVisibility(8);
            u.U(new a(this));
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c$c, reason: collision with other inner class name */
    class RunnableC2548c implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ c b;

        RunnableC2548c(c r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.removeView(this.a);
        }
    }

    public c(Context r1, AttributeSet r2, com.yy.hiyo.wallet.redpacket.room.presenter.flow.c r3, String r4) {
        super(r1, r2);
        this.c = new HashSet();
        this.d = new CopyOnWriteArraySet();
        this.g = true;
        initView();
        this.h = r4;
        this.a = r3;
    }

    public c(Context r2, com.yy.hiyo.wallet.redpacket.room.presenter.flow.c r3, String r4) {
        this(r2, null, r3, r4);
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gc(PacketInfo r4) {
        if (r4 == 0) goto L14;
        Set<e> r0 = this.c;
        if (r0 == null) goto L15;
        e r1 = null;
        if (r0.isEmpty() == false) goto L9;
        r1 = new e(getContext(), this);
    L12:
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r2 = new com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a();
        r2.a = r4.pic_url;
        r2.b = r4;
        r1.setRedPacketInfo(r2);
        r1.t6(this);
        this.d.add(r1);
        com.yy.hiyo.wallet.prop.gift.statis.a.j0(r4.diamonds.intValue(), this.h);
        return;
    L9:
        Iterator<e> r3 = this.c.iterator();
        if (r3.hasNext() == false) goto L12;
        r1 = r3.next();
        r3.remove();
        goto L12
    L15:
        return;
    }

    private void jc(float r12, float r13, int r14, int r15) {
        YYSvgaImageView r7 = new YYSvgaImageView(getContext());
        DyResLoader.a.k(r7, com.yy.hiyo.wallet.a.g, new a(this, r7, r14, r15, r12, r13));
        r7.setLoops(1);
        r7.setCallback(new b(this, r7));
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.RedPacketFloatingBannerView.d
    public void K2() {
        this.g = true;
        gc(this.b);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.RedPacketFloatingBannerView.d
    public void U() {
        this.g = false;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.b
    public void b1() {
        if (this.g == false) goto L6;
        gc(this.b);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(e r6) {
        if (r6 == null) goto L5;
        jc(r6.getTranslationX(), r6.getTranslationY(), (int) (r6.getWidth() * r6.getScaleX()), (int) (r6.getHeight() * r6.getScaleX()));
        r6.Kc();
        return;
    }

    public void hideView() {
        this.g = false;
        setVisibility(8);
    }

    void initView() {
        if (this.f != null) goto L6;
        this.f = new RedPacketFloatingBannerView(getContext());
    L6:
        if (this.f.getParent() == null) goto L8;
        ((ViewGroup) this.f.getParent()).removeView(this.f);
    L8:
        this.f.setFloatingBannerViewCallback(this);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
        addView(this.f, r0);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.b
    public void l(e r2, com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r3) {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.l(r2, r3);
        com.yy.hiyo.wallet.prop.gift.statis.a.i0(this.h);
        return;
    }

    public void lc(int r2) {
        this.f.setCountDownNum(r2);
        this.f.uc();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.b
    public void o8(e r3) {
        new Handler().post(new RunnableC2548c(this, r3));
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.c == null) goto L11;
        CopyOnWriteArraySet<e> r0 = this.d;
        if (r0 == null) goto L12;
        r0.remove(r3);
        this.c.add(r3);
        return;
    L12:
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r.f(this.d) == false) goto L5;
        return;
    L5:
        if (r2 != 8) goto L12;
        Iterator<e> r3 = this.d.iterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        r3.next().Kc();
        goto L8
    L13:
        return;
    }

    public void setPacketInfo(PacketInfo r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.RedPacketFloatingBannerView.d
    public void u9() {
        hideView();
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(this.b);
        return;
    }
}
