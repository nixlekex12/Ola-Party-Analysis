package com.yy.hiyo.channel.plugins.micup.result;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.architecture.ViewModelWindow;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class MicUpResultWindow extends ViewModelWindow {
    private BaseMicUpResultPage d;
    private final n f;
    private com.yy.hiyo.channel.plugins.micup.share.d g;
    private g h;
    private String i;
    private int j;

    class a implements o {
        final /* synthetic */ MicUpResultWindow a;

        a(MicUpResultWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.o
        public void O0() {
            if (MicUpResultWindow.Kc(this.a) != null) goto L5;
            return;
        L5:
            MicUpResultWindow.Kc(this.a).u();
            com.yy.hiyo.channel.plugins.micup.j.t(MicUpResultWindow.Jc(this.a));
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.o
        public void P0(int r2) {
            if (MicUpResultWindow.Kc(this.a) != null) goto L5;
            return;
        L5:
            MicUpResultWindow.Kc(this.a).s(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.o
        public void Q0() {
            if (MicUpResultWindow.Ic(this.a) == null) goto L5;
            MicUpResultWindow.Ic(this.a).J7(true);
        L5:
            com.yy.hiyo.channel.plugins.micup.j.o(MicUpResultWindow.Jc(this.a));
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.o
        public void R0() {
            if (MicUpResultWindow.Ic(this.a) == null) goto L6;
            MicUpResultWindow.Ic(this.a).J7(true);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.o
        public void c() {
            if (MicUpResultWindow.Ic(this.a) == null) goto L6;
            MicUpResultWindow.Ic(this.a).J7(false);
            return;
        }
    }

    public MicUpResultWindow(Context r3, g r4, String r5, boolean r6) {
        super(PageMvpContext.k.a((FragmentActivity) r3), r4, AbstractWindow.WindowLayerType.USE_ALL_LAYER, r5);
        this.h = r4;
        n r7 = (n) xc().a(n.class);
        this.f = r7;
        Mc(r3, r6, r7.kf());
        cd();
    }

    public static /* synthetic */ void Ac(MicUpResultWindow r0, List r1) {
        r0.Yc(r1);
    }

    public static /* synthetic */ void Bc(MicUpResultWindow r0, List r1) {
        r0.Vc(r1);
    }

    public static /* synthetic */ void Cc(MicUpResultWindow r0, com.yy.hiyo.channel.plugins.micup.bean.d r1) {
        r0.ad(r1);
    }

    public static /* synthetic */ void Ec(MicUpResultWindow r0, List r1) {
        r0.bd(r1);
    }

    public static /* synthetic */ void Fc(MicUpResultWindow r0, List r1) {
        r0.Uc(r1);
    }

    static /* synthetic */ g Ic(MicUpResultWindow r0) {
        return r0.h;
    }

    static /* synthetic */ String Jc(MicUpResultWindow r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.share.d Kc(MicUpResultWindow r0) {
        return r0.g;
    }

    private void Mc(Context r4, boolean r5, boolean r6) {
        if (r5 == false) goto L4;
        BaseMicUpResultPage r0 = new e(r4, r6);
    L5:
        this.d = r0;
        Oc(this.d);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2, 17);
        if (r6 == false) goto L8;
        int r7 = w0.d(40.0f);
    L9:
        r1.bottomMargin = r7;
        YYFrameLayout r8 = new YYFrameLayout(r4);
        r8.setBackgroundResource(R.drawable.bg_mic_up_blur);
        r8.addView(this.d, r1);
        getBaseLayer().addView(r8, new ViewGroup.LayoutParams(-1, -1));
        this.f.jf(r5);
        return;
    L8:
        r7 = 0;
        goto L9
    L4:
        r0 = new MicUpResultPage(r4, r6);
        goto L5
    }

    private void Oc(@NotNull BaseMicUpResultPage r2) {
        r2.setViewCallback(new a(this));
    }

    private void Tc() {
        boolean r1 = true;
        if (this.f.m769if().f().booleanValue() == true) goto L8;
        com.yy.hiyo.channel.plugins.micup.bean.d r0 = this.f.ff().f();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.plugins.micup.share.e r2 = new com.yy.hiyo.channel.plugins.micup.share.e(getContext());
        r2.A(((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()));
        r2.B(r0);
        this.g.r(r2);
    L9:
        com.yy.hiyo.channel.plugins.micup.share.d r3 = this.g;
    L10:
        r3.m(r1);
        return;
    L7:
        r3 = this.g;
        r1 = false;
        goto L10
    L8:
        com.yy.hiyo.channel.plugins.micup.share.f r4 = new com.yy.hiyo.channel.plugins.micup.share.f(getContext());
        this.g.r(r4);
        goto L9
    }

    private /* synthetic */ void Uc(List r2) {
        BaseMicUpResultPage r0 = this.d;
        if (r0 == null) goto L6;
        r0.r3(r2);
        return;
    }

    private /* synthetic */ void Vc(List r2) {
        BaseMicUpResultPage r0 = this.d;
        if (r0 == null) goto L6;
        r0.t3(r2);
        return;
    }

    private /* synthetic */ void Yc(List r2) {
        BaseMicUpResultPage r0 = this.d;
        if (r0 == null) goto L6;
        r0.u3(r2);
        return;
    }

    private /* synthetic */ void ad(com.yy.hiyo.channel.plugins.micup.bean.d r2) {
        BaseMicUpResultPage r0 = this.d;
        if (r0 == null) goto L5;
        r0.s3(r2);
    L5:
        Tc();
    }

    private /* synthetic */ void bd(List r2) {
        BaseMicUpResultPage r0 = this.d;
        if (r0 == null) goto L6;
        r0.t3(r2);
        return;
    }

    private void cd() {
        Boolean r0 = this.f.m769if().f();
        com.yy.base.featurelog.d.b("FTMicUpResult", "subscribeUI isAudience: %s", new Object[]{r0});
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.booleanValue() == false) goto L8;
        this.f.df().j(this, new h(this));
        this.f.ef().j(this, new i(this));
        LiveData r1 = this.f.hf();
        u r2 = new j(this);
    L9:
        r1.j(this, r2);
        return;
    L8:
        this.f.ff().j(this, new k(this));
        r1 = this.f.gf();
        r2 = new l(this);
        goto L9
    }

    public void Nc(String r4, int r5, int r6) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "init data roomId: %s,term: %s", new Object[]{r4, Integer.valueOf(r5)});
        this.i = r4;
        this.j = r6;
        this.f.cf(r4, r5);
    }

    public void Sc(c0 r3, com.yy.framework.core.ui.dialog.frame.h r4) {
        com.yy.hiyo.channel.plugins.micup.share.d r0 = new com.yy.hiyo.channel.plugins.micup.share.d(r3);
        this.g = r0;
        r0.n(r4);
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        this.g.q(r5);
        this.g.p(this.i);
        this.g.o(this.j);
        Tc();
    }

    public String getRoomId() {
        return this.i;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.hiyo.channel.plugins.micup.j.q(this.i, this.j);
    }

    @Override // com.yy.architecture.ViewModelWindow, com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.hiyo.channel.plugins.micup.j.p(this.i, this.j);
    }
}
