package com.yy.hiyo.channel.module.main;

import android.content.Context;
import android.text.TextUtils;
import biz.PluginInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.AbsChannelDrawerWindow;
import net.ihago.channel.srv.mgr.ShowInfo;

/* JADX INFO: loaded from: classes7.dex */
public class ChannelWindow extends AbsChannelDrawerWindow {
    public com.yy.hiyo.channel.cbase.c l;
    private boolean m;
    private boolean n;
    private String o;
    private int p;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.c a;
        final /* synthetic */ ChannelWindow b;

        a(ChannelWindow r1, com.yy.hiyo.channel.cbase.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.cbase.c r0 = this.a;
            if (r0 != this.b.l) goto L7;
            if (r0 == null) goto L8;
            r0.z();
            return;
        L8:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.c a;
        final /* synthetic */ ChannelWindow b;

        b(ChannelWindow r1, com.yy.hiyo.channel.cbase.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.cbase.c r0 = this.a;
            if (r0 != this.b.l) goto L7;
            if (r0 == null) goto L8;
            r0.x();
            return;
        L8:
            return;
        }
    }

    public ChannelWindow(Context r2, EnterParam r3, x r4, boolean r5) {
        super(r2, r4, "ChannelWindow", r5);
        this.p = -1;
        setWindowType(114);
        this.m = false;
        this.o = r3.roomId;
        Kc(r3);
        setCoverSlidingMode(true);
    }

    private void Kc(EnterParam r5) {
        ShowInfo r6 = r5.showInfo;
        if (r6 == null) goto L7;
        PluginInfo r7 = r6.plugin_info;
        if (r7 == null) goto L7;
        this.p = r7.type.intValue();
    L7:
        int r8 = this.p;
        if (r8 != 14) goto L10;
    L13:
        boolean r9 = true;
    L14:
        boolean r3 = d1.g("first_crate_voice", true);
        if (r9 == false) goto L17;
    L20:
        this.mWindowInfo.Z(false);
    L22:
        if (this.p != 1) goto L24;
    L25:
        this.mWindowInfo.Z(false);
        return;
    L24:
        if (Nc() == true) goto L25;
        return;
    L17:
        if (TextUtils.isEmpty(this.o) == false) goto L20;
        if (r3 == false) goto L20;
        this.mWindowInfo.Z(false);
        d1.u("first_crate_voice", false);
        goto L22
    L10:
        if (r8 == 15) goto L13;
        r9 = false;
        goto L14
    }

    private boolean Nc() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).tm(this.o);
        if (r0 == null) goto L5;
        int r1 = r0.R2().yf().getMode();
    L7:
        if (r1 == 1) goto L11;
        return false;
    L11:
        return true;
    L5:
        r1 = -1;
        goto L7
    }

    public void Mc(boolean r4) {
        com.yy.base.logger.m.l("ChannelWindow", "handleForeground %b", new Object[]{Boolean.valueOf(r4)});
        if (this.l != null) goto L5;
        return;
    L5:
        if (this.n == false) goto L11;
        if (r4 == false) goto L8;
        onShown();
        return;
    L8:
        onHidden();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeHide() {
        super.beforeHide();
        com.yy.hiyo.channel.cbase.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    public String getCoexistenceVoiceChannel() {
        g0 r0 = this.mCallBacks;
        if (r0 != null) goto L5;
        return "";
    L5:
        if ((r0 instanceof x) == true) goto L7;
        return "";
    L7:
        return ((x) r0).Vx();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public String getName() {
        return "ChannelWindow";
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return Nc();
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.n = true;
        com.yy.base.logger.m.l("ChannelWindow__" + this.o, "onAttach " + this.n, new Object[0]);
        com.yy.hiyo.channel.cbase.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.base.logger.m.l("ChannelWindow__" + this.o, "onDetached " + this.n, new Object[0]);
        this.n = false;
        com.yy.hiyo.channel.cbase.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.x();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.base.logger.m.l("ChannelWindow__" + this.o, "onHidden " + this.m, new Object[0]);
        this.m = false;
        com.yy.hiyo.channel.cbase.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.y();
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelWindow", e);
        if (com.yy.base.utils.g.e() == true) goto L8;
        return;
    L8:
        throw e;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.m = true;
        com.yy.base.logger.m.l("ChannelWindow__" + this.o, "onShown " + this.m, new Object[0]);
        com.yy.hiyo.channel.cbase.c r0 = this.l;
        if (r0 == null) goto L5;
        r0.z();
    L5:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.c0));
    }

    @Override // com.yy.hiyo.channel.cbase.AbsChannelDrawerWindow, com.yy.hiyo.channel.cbase.AbsChannelWindow
    public void setMainPage(com.yy.hiyo.channel.cbase.c r6) {
        boolean r1 = false;
        com.yy.base.logger.m.l("ChannelWindow", "setMainPage %s, attached %b, shown %b", new Object[]{r6, Boolean.valueOf(this.n), Boolean.valueOf(this.m)});
        if (this.l != null) goto L5;
        r1 = true;
    L5:
        this.l = r6;
        r6.h();
        super.setMainPage(r6);
        this.l.w();
        if (this.m == false) goto L9;
        com.yy.base.taskexecutor.u.W(new a(this, this.l));
    L9:
        if (this.n == true) goto L13;
        if (r1 == true) goto L14;
        com.yy.base.taskexecutor.u.W(new b(this, this.l));
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsChannelWindow
    public void uc() {
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelWindow", e);
        return;
    L3:
        if (this.l == null) goto L11;
        getDrawerLayout().removeViewInLayout(this.l.o());     // Catch: Exception -> L6
        this.l = null;     // Catch: Exception -> L6
        return;
    }
}
