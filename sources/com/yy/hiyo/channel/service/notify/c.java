package com.yy.hiyo.channel.service.notify;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hagorpc.a0;
import com.joyy.hagorpc.v;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ChannelNotifyInterceptorConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.service.notify.interceptor.DelayChannelNotifyInterceptor;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import com.yy.hiyo.proto.t;
import comextend.ValBlackPlugins;

/* JADX INFO: loaded from: classes7.dex */
public class c extends com.yy.hiyo.channel.service.a implements INotifyInterceptor {
    private com.yy.hiyo.channel.base.service.j d;
    private final DelayChannelNotifyInterceptor f;

    public c(com.yy.hiyo.channel.base.service.j r4) {
        super(r4);
        m.l("ChannelNotifyInterceptor", "create channel: %d", new Object[]{Integer.valueOf(r4.hashCode())});
        this.d = r4;
        this.f = new DelayChannelNotifyInterceptor(r4);
    }

    private INotifyInterceptor.Opt Nh(v r7, int r8) {
        byte[] r0 = r7.l.get("BlackPlugins");
        if (com.yy.base.utils.g.e() == false) goto L5;
        m.l("ChannelNotifyInterceptor", "blackPluginInterceptor extend bytes: %s, header: %s", new Object[]{r0, t.g(r7)});
    L5:
        if (r0 == null) goto L15;
        ValBlackPlugins r9 = (ValBlackPlugins) t.k(ValBlackPlugins.ADAPTER, r0);
        if (r9 == null) goto L15;
        if (r.f(r9.black_plugins) == true) goto L15;
        m.l("ChannelNotifyInterceptor", "onIntercept curPlugin: %d, blackPlugins: %s", new Object[]{Integer.valueOf(r8), r9.black_plugins});
        if (r9.black_plugins.contains(Integer.valueOf(r8)) == false) goto L15;
        return INotifyInterceptor.Opt.INTERCEPT;
    L15:
        return INotifyInterceptor.Opt.NONE;
    }

    private INotifyInterceptor.Opt Th(int r6, a0 r7) {
        ChannelNotifyInterceptorConfig r0 = Wh();
        if (r0 == null) goto L5;
        ChannelNotifyInterceptorConfig.Config r1 = r0.a(r7.a().a);
        if (r1 != null) goto L11;
        return INotifyInterceptor.Opt.NONE;
    L11:
        if (r1.getBlackPluginType().contains(Integer.valueOf(r6)) == true) goto L15;
        return INotifyInterceptor.Opt.NON_INTERCEPT;
    L15:
        if (r1.getUris().contains(Long.valueOf(r7.d())) == false) goto L27;
        if (r1.getOnlyChannelWindow() == true) goto L19;
        m.l("ChannelNotifyInterceptor", "checkConfigInterceptor INTERCEPT curPluginType: %d, extra: %s", new Object[]{Integer.valueOf(r6), r7});
    L22:
        return INotifyInterceptor.Opt.INTERCEPT;
    L19:
        if (ci() == false) goto L24;
        m.l("ChannelNotifyInterceptor", "checkConfigInterceptor INTERCEPT only channel window curPluginType: %d, extra: %s", new Object[]{Integer.valueOf(r6), r7});
        goto L22
    L24:
        return INotifyInterceptor.Opt.NON_INTERCEPT;
    L27:
        return INotifyInterceptor.Opt.NON_INTERCEPT;
    L5:
        return INotifyInterceptor.Opt.NONE;
    }

    @Nullable
    private ChannelNotifyInterceptorConfig Wh() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_NOTIFY_INTERCEPTOR);
        if ((r0 instanceof ChannelNotifyInterceptorConfig) == true) goto L5;
        return null;
    L5:
        return (ChannelNotifyInterceptorConfig) r0;
    }

    private AbstractWindow Zh() {
        if (ServiceManagerProxy.getService(com.yy.appbase.service.h.class) != null) goto L5;
        return null;
    L5:
        return ((com.yy.appbase.service.h) ServiceManagerProxy.d().U(com.yy.appbase.service.h.class)).mN().k2().f();
    }

    private int bi() {
        com.yy.hiyo.channel.base.service.j r0 = this.d;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.R2() != null) goto L7;
        return 0;
    L7:
        if (this.d.R2().yf() != null) goto L9;
        return 0;
    L9:
        return this.d.R2().yf().mode;
    }

    private boolean ci() {
        return p1.k(Zh().getName(), "ChannelWindow");
    }

    @Override // com.yy.hiyo.proto.notify.INotifyInterceptor
    public INotifyInterceptor.Opt H7(@Nullable a0 r5, @NonNull AndroidMessage r6, @NonNull INotifyInterceptor.a r7) {
        if (this.d == null) goto L20;
        if (r5 == null) goto L20;
        INotifyInterceptor.Opt r0 = INotifyInterceptor.Opt.NONE;
        v r1 = r5.a();
        if (p1.E(r1.f) == false) goto L9;
    L12:
        int r2 = bi();
        INotifyInterceptor.Opt r3 = Nh(r1, r2);
        INotifyInterceptor.Opt r4 = INotifyInterceptor.Opt.INTERCEPT;
        if (r3 == r4) goto L15;
        r3 = Th(r2, r5);
    L15:
        if (r3 == r4) goto L18;
        return this.f.f(r6, r2, r5, r7);
    L18:
        return r3;
    L9:
        if (p1.k(r1.f, this.d.e()) == true) goto L11;
        return r0;
    L11:
        if (p1.k(r1.f, l.z()) == true) goto L12;
        return r0;
    L20:
        return INotifyInterceptor.Opt.NONE;
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        com.yy.hiyo.proto.r.o().E(this);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r1, ChannelDetailInfo r2, x r3) {
        super.sh(r1, r2, r3);
        if (r1 == true) goto L9;
        ChannelPluginData r4 = r3.b;
        if (r4 == null) goto L9;
        if (r4.isParty3D() == false) goto L9;
        this.f.u();
    L9:
        com.yy.hiyo.proto.r.o().d(this);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        com.yy.hiyo.proto.r.o().E(this);
        this.f.s();
    }
}
