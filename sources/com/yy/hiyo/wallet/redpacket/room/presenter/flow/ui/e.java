package com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import java.util.Random;
import net.ihago.money.api.redpacket.GearId;
import net.ihago.money.api.redpacket.PacketInfo;

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYFrameLayout implements View.OnClickListener {
    private Random a;
    private com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a b;
    private ObjectAnimator c;
    private ViewGroup.LayoutParams d;
    private RecycleImageView f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private volatile boolean m;
    private volatile boolean n;
    b o;

    class a implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ e b;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.e$a$a, reason: collision with other inner class name */
        class C2549a extends AnimatorListenerAdapter {
            final /* synthetic */ a a;

            C2549a(a r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator r1) {
                super.onAnimationCancel(r1);
                if (e.pc(this.a.b) == true) goto L6;
                e.qc(this.a.b);
                return;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r1) {
                super.onAnimationEnd(r1);
                if (e.pc(this.a.b) == true) goto L6;
                e.qc(this.a.b);
                return;
            }
        }

        a(e r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.gc(this.b) == true) goto L6;
            return;
        L6:
            if (this.b.getParent() == null) goto L8;
            ((ViewGroup) this.b.getParent()).removeView(this.b);
        L8:
            float r0 = e.hc(this.b);
            this.b.setScaleX(r0);
            this.b.setScaleY(r0);
            ViewGroup r1 = this.a;
            e r2 = this.b;
            r1.addView(r2, e.uc(r2));
            e r3 = this.b;
            e.xc(r3, e.Cc(r3).nextInt(e.Ac(this.b) - e.Bc(this.b)));
            if (e0.i() == false) goto L11;
            e r4 = this.b;
            e.xc(r4, -e.wc(r4));
        L11:
            e r5 = this.b;
            e.Fc(r5, e.Ic(r5));
            float r6 = (-r0) * e.Jc(this.b);
            m.l("enterAnim", "mRangeY = %s", new Object[]{Integer.valueOf(e.Ec(this.b))});
            e r7 = this.b;
            r7.setTranslationX(e.wc(r7));
            if (e.jc(this.b) != null) goto L14;
            e r8 = this.b;
            e.lc(r8, g.b(r8, "translationY", new float[]{r6, e.Ec(r8)}));
        L14:
            e.jc(this.b).setDuration(e.mc(this.b));
            e.jc(this.b).addListener(new C2549a(this));
            e.jc(this.b).start();
            b r9 = this.b.o;
            if (r9 == null) goto L18;
            r9.b1();
            return;
        }
    }

    public e(Context r3, b r4) {
        super(r3);
        this.f = (RecycleImageView) LayoutInflater.from(r3).inflate(R.layout.layout_redpacket_float, this).findViewById(R.id.iv_redpacket);
        this.a = new Random();
        this.g = w0.d(55.0f);
        this.h = w0.d(55.0f);
        this.k = w0.j(r3);
        this.l = w0.g(r3);
        this.d = new ViewGroup.LayoutParams(this.g, this.h);
        this.o = r4;
    }

    static /* synthetic */ int Ac(e r0) {
        return r0.k;
    }

    static /* synthetic */ int Bc(e r0) {
        return r0.g;
    }

    static /* synthetic */ Random Cc(e r0) {
        return r0.a;
    }

    static /* synthetic */ int Ec(e r0) {
        return r0.j;
    }

    static /* synthetic */ int Fc(e r0, int r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ int Ic(e r0) {
        return r0.l;
    }

    static /* synthetic */ int Jc(e r0) {
        return r0.h;
    }

    private long Mc(int r2, int r3) {
        int r0 = 1000 / r3;
        return this.a.nextInt((1000 / r2) - r0) + r0;
    }

    static /* synthetic */ boolean gc(e r0) {
        return r0.n;
    }

    private long getDuration() {
        return this.a.nextInt(2500) + 2500;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GearId getGearId() {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r0 = this.b;
        if (r0 == null) goto L10;
        T r1 = r0.b;
        if ((r1 instanceof PacketInfo) == false) goto L10;
        return ((PacketInfo) r1).gear_id;
    L10:
        return GearId.Low;
    }

    private long getInterval() {
        GearId r0 = getGearId();
        if (r0 != GearId.Middle) goto L7;
        return Mc(3, 6);
    L7:
        if (r0 != GearId.High) goto L11;
        return Mc(5, 10);
    L11:
        return Mc(2, 6);
    }

    private float getPackageIntervalGain() {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r1 = this.b;
        if (r1 != null) goto L5;
    L12:
        return 1.0f;
    L5:
        if ((r1.b instanceof PacketInfo) == false) goto L12;
        SceneOptConfigItem r2 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).PA("red_packet");
        boolean r0 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).j5();
        if (r2 == null) goto L12;
        if (r0 == false) goto L12;
        return r2.redPacketIntervalGain;
    }

    private float getScale() {
        GearId r0 = getGearId();
        if (r0 != GearId.Middle) goto L7;
        return (this.a.nextFloat() * 0.4f) + 0.8f;
    L7:
        if (r0 != GearId.High) goto L11;
        return (this.a.nextFloat() * 0.4f) + 1.0f;
    L11:
        return (this.a.nextFloat() * 0.4f) + 0.8f;
    }

    static /* synthetic */ float hc(e r0) {
        return r0.getScale();
    }

    static /* synthetic */ ObjectAnimator jc(e r0) {
        return r0.c;
    }

    static /* synthetic */ ObjectAnimator lc(e r0, ObjectAnimator r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ long mc(e r2) {
        return r2.getDuration();
    }

    private void onStop() {
        ObjectAnimator r0 = this.c;
        if (r0 == null) goto L9;
        r0.cancel();
        b r1 = this.o;
        if (r1 == null) goto L7;
        r1.o8(this);
    L7:
        this.m = false;
        return;
    }

    static /* synthetic */ boolean pc(e r0) {
        return r0.m;
    }

    static /* synthetic */ void qc(e r0) {
        r0.onStop();
    }

    static /* synthetic */ ViewGroup.LayoutParams uc(e r0) {
        return r0.d;
    }

    static /* synthetic */ int wc(e r0) {
        return r0.i;
    }

    static /* synthetic */ int xc(e r0, int r1) {
        r0.i = r1;
        return r1;
    }

    public void Kc() {
        this.n = false;
        this.m = true;
        onStop();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        this.m = true;
        b r0 = this.o;
        if (r0 == null) goto L5;
        r0.l((e) r3, this.b);
    L5:
        setOnClickListener(null);
    }

    public void setRedPacketInfo(com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r2) {
        this.b = r2;
        if (r2 == null) goto L6;
        com.yy.base.imageloader.g.Q(this.f, r2.a);
        return;
    }

    public void t6(ViewGroup r4) {
        this.n = true;
        setOnClickListener(new d(this));
        u.X(new a(this, r4), (long) (getInterval() * getPackageIntervalGain()));
    }
}
