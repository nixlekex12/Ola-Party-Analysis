package com.yy.hiyo.channel.component.extbiz;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GuestLimitPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a l = null;
    private int h;

    @Nullable
    private MyChannelControlConfig i;

    @NotNull
    private final c j;

    @NotNull
    private final b k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.e {
        final /* synthetic */ GuestLimitPresenter a;

        b(GuestLimitPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r3, @Nullable String r4, @Nullable Exception r5) {
            m.l("GuestLimitPresenter", "mConfigCallback onError code:" + r3 + ", tips:" + r4 + ", e:" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r4) {
            m.l("GuestLimitPresenter", "mConfigCallback onSuccess:" + r4, new Object[0]);
            GuestLimitPresenter.jf(this.a, r4);
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ GuestLimitPresenter a;

        c(GuestLimitPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            m.d("GuestLimitPresenter", "onError channelId:" + r3 + ", code:" + r4 + ", errTips:" + r5 + ", e:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            m.l("GuestLimitPresenter", "onSuccess channelId:" + r3 + ", role:" + r4, new Object[0]);
            GuestLimitPresenter.kf(this.a, r4);
        }
    }

    static {
        l = new a(null);
    }

    public GuestLimitPresenter() {
        this.h = -1;
        this.j = new c(this);
        this.k = new b(this);
    }

    public static final /* synthetic */ void jf(GuestLimitPresenter r0, MyChannelControlConfig r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void kf(GuestLimitPresenter r0, int r1) {
        r0.h = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        this.h = getChannel().t3().d4();
        getChannel().t3().wd(this.j);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        l r4 = (l) r3.U(l.class);
        if (r4 == null) goto L9;
        r4.SJ(this.k);
        return;
    L9:
        return;
    }

    public final boolean lf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("isCurGuestAndLimitGif role:");
        r0.append(this.h);
        r0.append(", canGuestSendGif:");
        MyChannelControlConfig r1 = this.i;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.canGuestSendGif);
    L6:
        r0.append(r2);
        m.l("GuestLimitPresenter", r0.toString(), new Object[0]);
        return mf();
    L5:
        r2 = null;
        goto L6
    }

    public final boolean mf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("isCurGuestAndLimitInput role:");
        r0.append(this.h);
        r0.append(", canGuestInput:");
        MyChannelControlConfig r1 = this.i;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.canGuestBasicInput);
    L6:
        r0.append(r2);
        m.l("GuestLimitPresenter", r0.toString(), new Object[0]);
        if (this.h == 1) goto L9;
        return false;
    L9:
        if (getChannel().t().baseInfo.speakMode == 1) goto L13;
        return true;
    L13:
        return false;
    L5:
        r2 = null;
        goto L6
    }

    public final boolean nf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("isCurGuestAndLimitSendBigFace role:");
        r0.append(this.h);
        r0.append(", canGuestSendBigFace:");
        MyChannelControlConfig r1 = this.i;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.canGuestSendBigFace);
    L6:
        r0.append(r2);
        m.l("GuestLimitPresenter", r0.toString(), new Object[0]);
        return mf();
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        super.onMyRoleChanged(r3, r4);
        m.l("GuestLimitPresenter", "onMyRoleChanged channelId" + r3 + ", newRoleType:" + r4, new Object[0]);
        this.h = r4;
    }

    public final boolean pf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("isCurGuestAndLimitShowBigFace role:");
        r0.append(this.h);
        r0.append(", canGuestJoinVoiceChat:");
        MyChannelControlConfig r1 = this.i;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.canUnseatGuestShowBigFace);
    L6:
        r0.append(r2);
        m.l("GuestLimitPresenter", r0.toString(), new Object[0]);
        if (this.h != 1) goto L17;
        MyChannelControlConfig r3 = this.i;
        if (r3 != null) goto L11;
    L13:
        boolean r4 = false;
    L14:
        if (r4 == false) goto L18;
        return true;
    L18:
        return false;
    L11:
        if (r3.canUnseatGuestShowBigFace == true) goto L13;
        r4 = true;
        goto L14
    L17:
        return false;
    L5:
        r2 = null;
        goto L6
    }

    public final boolean qf() {
        if (this.h == 1) goto L7;
        return false;
    L7:
        return true;
    }
}
