package com.yy.hiyo.channel.component.entertrigger;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.appbase.unifyconfig.config.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.module.main.enter.agreement.l;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class EnterTriggerPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a k = null;

    @Nullable
    private l h;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c i;

    @NotNull
    private final EnterTriggerPresenter$mAgreementDialogLifecycleObserver$1 j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ EnterTriggerPresenter a;

        b(EnterTriggerPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 0;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r3) {
            Intrinsics.checkNotNullParameter(r3, "task");
            x r4 = this.a.getChannel().i3();
            boolean r1 = false;
            if (r4 != null) goto L5;
        L7:
            EnterTriggerPresenter r5 = this.a;
            if (r1 == false) goto L14;
            x r6 = r5.getChannel().i3();
            if (r6 == null) goto L13;
            r6.k = true;
        L13:
            EnterTriggerPresenter.kf(this.a);
            return;
        L14:
            com.yy.hiyo.channel.guide.callback.c r7 = EnterTriggerPresenter.mf(r5);
            if (r7 == null) goto L17;
            r7.b();
        L17:
            EnterTriggerPresenter.nf(this.a, null);
            return;
        L5:
            if (r4.k == true) goto L7;
            r1 = true;
            goto L7
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.a();
        }
    }

    public static final class c implements l.a {
        final /* synthetic */ EnterTriggerPresenter a;

        c(EnterTriggerPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.agreement.l.a
        public void a() {
            m.l("EnterTriggerPresenter", "协议弹窗点击agree", new Object[0]);
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).G2().getLifecycle().c(EnterTriggerPresenter.lf(this.a));
            d1.u("key_voice_room_agreement_showed", true);
            com.yy.hiyo.channel.guide.callback.c r0 = EnterTriggerPresenter.mf(this.a);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            EnterTriggerPresenter.nf(this.a, null);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.agreement.l.a
        public void b() {
            com.yy.hiyo.channel.guide.callback.c r0 = EnterTriggerPresenter.mf(this.a);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            EnterTriggerPresenter.nf(this.a, null);
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).G2().getLifecycle().c(EnterTriggerPresenter.lf(this.a));
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).G2().getLifecycle().a(EnterTriggerPresenter.lf(this.a));
        }

        @Override // com.yy.hiyo.channel.module.main.enter.agreement.l.a
        public void onCancel() {
            m.l("EnterTriggerPresenter", "协议弹窗点击退出", new Object[0]);
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).G2().getLifecycle().c(EnterTriggerPresenter.lf(this.a));
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.e());
            com.yy.hiyo.channel.guide.callback.c r0 = EnterTriggerPresenter.mf(this.a);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            EnterTriggerPresenter.nf(this.a, null);
        }
    }

    static {
        k = new a(null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.channel.component.entertrigger.EnterTriggerPresenter$mAgreementDialogLifecycleObserver$1] */
    public EnterTriggerPresenter() {
        this.j = new EnterTriggerPresenter$mAgreementDialogLifecycleObserver$1(this);
    }

    public static /* synthetic */ void jf(EnterTriggerPresenter r0) {
        tf(r0);
    }

    public static final /* synthetic */ void kf(EnterTriggerPresenter r0) {
        r0.rf();
    }

    public static final /* synthetic */ EnterTriggerPresenter$mAgreementDialogLifecycleObserver$1 lf(EnterTriggerPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c mf(EnterTriggerPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void nf(EnterTriggerPresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void pf(EnterTriggerPresenter r0) {
        r0.uf();
    }

    private final void qf() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        boolean r2 = false;
        if (r0 == null) goto L9;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L9;
        if (r1.isParty3D() != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == true) goto L23;
        x r4 = getChannel().i3();
        if (r4 != null) goto L14;
    L16:
        if (r2 == false) goto L25;
        x r5 = getChannel().i3();
        if (r5 == null) goto L21;
        r5.k = true;
    L21:
        rf();
        return;
    L25:
        return;
    L14:
        if (r4.k == true) goto L16;
        r2 = true;
        goto L16
    L23:
        this.i = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new b(this));
        return;
    L9:
        r3 = false;
        goto L10
    }

    private final void rf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        boolean r2 = true;
        if (r1 == null) goto L13;
        h5.m r3 = r1.a();
        if (r3 == null) goto L13;
        if (r3.h() != true) goto L13;
    L14:
        if (r2 == false) goto L16;
        uf();
        return;
    L16:
        com.yy.hiyo.channel.guide.callback.c r4 = this.i;
        if (r4 == null) goto L19;
        r4.b();
    L19:
        this.i = null;
        return;
    L13:
        r2 = false;
        goto L14
    L5:
        r1 = null;
        goto L6
    }

    private final boolean sf() {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).z1() == false) goto L6;
        return true;
    L6:
        if (k.b.a() == true) goto L9;
        m.l("EnterTriggerPresenter", "Hago用户协议开关关闭", new Object[0]);
        return false;
    L9:
        m.l("EnterTriggerPresenter", "Hago用户协议开关开启", new Object[0]);
        if (d1.g("key_voice_room_agreement_showed", false) == false) goto L13;
        return false;
    L13:
        if (com.yy.appbase.account.b.r() == false) goto L15;
        return false;
    L15:
        return true;
    }

    private static final void tf(EnterTriggerPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qf();
    }

    private final void uf() {
        h0 r1 = null;
        if (sf() == false) goto L22;
        boolean r0 = false;
        m.l("EnterTriggerPresenter", "弹协议弹窗", new Object[0]);
        l r2 = this.h;
        if (r2 != null) goto L13;
        l r3 = new l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), ef().getName());
        this.h = r3;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L9;
        r1 = (h0) r4.U(h0.class);
    L9:
        r3.I(r1);
        l r5 = this.h;
        if (r5 == null) goto L19;
        r5.H(new c(this));
    L19:
        l r6 = this.h;
        if (r6 == null) goto L27;
        r6.show();
        return;
    L27:
        return;
    L13:
        if (r2 != null) goto L15;
    L17:
        if (r0 == false) goto L19;
        return;
    L15:
        if (r2.isShowing() != true) goto L17;
        r0 = true;
        goto L17
    L22:
        com.yy.hiyo.channel.guide.callback.c r7 = this.i;
        if (r7 == null) goto L25;
        r7.b();
    L25:
        this.i = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        u.X(new com.yy.hiyo.channel.component.entertrigger.a(this), 1000);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2().getLifecycle().c(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
