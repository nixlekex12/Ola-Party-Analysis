package com.yy.hiyo.channel.module.sharetipstrategy;

import android.os.Handler;
import android.os.SystemClock;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h2;
import com.yy.appbase.unifyconfig.config.rd;
import com.yy.appbase.util.p;
import com.yy.appbase.util.w;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ShareTipStrategyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    static final /* synthetic */ l<Object>[] k = null;

    @NotNull
    private final w h;
    private final Handler i;

    @NotNull
    private final Object j;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.sharetipstrategy.ShareTipStrategyPresenter$onInit$1, reason: invalid class name */
    public static final class AnonymousClass1 implements t {
        final /* synthetic */ ShareTipStrategyPresenter a;
        final /* synthetic */ rd b;
        final /* synthetic */ long c;

        AnonymousClass1(ShareTipStrategyPresenter r1, rd r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(UserInfoKS r0, ShareTipStrategyPresenter r1, long r2) {
            d(r0, r1, r2);
        }

        private static final void d(final UserInfoKS r1, final ShareTipStrategyPresenter r2, final long r3) {
            Intrinsics.checkNotNullParameter(r1, "$this_apply");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            k.w(r1, new ShareTipStrategyPresenter$onInit$1$onUISuccess$1$1$1(r2, r1, r3));
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            m.l("ShareTipStrategyPresent", "zombie info request error " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r9) {
            Intrinsics.checkNotNullParameter(r9, "userInfo");
            m.l("ShareTipStrategyPresent", "zombie info request success " + r9, new Object[0]);
            final UserInfoKS r10 = (UserInfoKS) r.j0(r9);
            if (r10 == null) goto L6;
            final ShareTipStrategyPresenter r0 = this.a;
            rd r2 = this.b;
            final long r4 = this.c;
            m.l("ShareTipStrategyPresent", "check 5", new Object[0]);
            ShareTipStrategyPresenter.jf(r0).postAtTime(new c(r10, r0, r4), ShareTipStrategyPresenter.kf(r0), SystemClock.uptimeMillis() + ((long) r2.d()));
            return;
        }
    }

    static {
        k = new l[]{z.i(new PropertyReference1Impl(ShareTipStrategyPresenter.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public ShareTipStrategyPresenter() {
        this.h = new w(g0.class);
        this.i = u.D();
        this.j = new Object();
    }

    public static final /* synthetic */ Handler jf(ShareTipStrategyPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ Object kf(ShareTipStrategyPresenter r0) {
        return r0.j;
    }

    private final g0 lf() {
        return (g0) this.h.a(this, k[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r12) {
        Intrinsics.checkNotNullParameter(r12, "mvpContext");
        super.mo751if(r12);
        boolean r13 = false;
        m.l("ShareTipStrategyPresent", "check 0", new Object[0]);
        int r0 = getChannel().R2().yf().mode;
        if (r0 != 10) goto L5;
    L15:
        m.l("ShareTipStrategyPresent", "check 1", new Object[0]);
        UnifyConfig r1 = UnifyConfig.INSTANCE;
        com.yy.appbase.unifyconfig.config.a r2 = r1.getConfigData(BssCode.VOICE_ROOM_SHARE_STRATEGY_TIP);
        Long r4 = null;
        if ((r2 instanceof rd) == false) goto L18;
        rd r3 = (rd) r2;
    L19:
        if (r3 != null) goto L21;
        return;
    L21:
        StringBuilder r5 = new StringBuilder();
        r5.append("info 2 ");
        r5.append(r3.b());
        r5.append(' ');
        r5.append(r3.c());
        r5.append(' ');
        r5.append(r3.a());
        r5.append(' ');
        b r6 = b.a;
        r5.append(r6.a());
        m.l("ShareTipStrategyPresent", r5.toString(), new Object[0]);
        if (r3.b() == true) goto L24;
        return;
    L24:
        p<Integer> r7 = r3.c();
        long r8 = getChannel().t().dynamicInfo.onlines;
        Integer r9 = (Integer) r7.c();
        if (r9 == null) goto L27;
        Long r10 = Long.valueOf(r9.intValue());
    L29:
        if (r8 < r10.longValue()) goto L102;
        Integer r11 = (Integer) r7.d();
        if (r11 == null) goto L33;
        Long r14 = Long.valueOf(r11.intValue());
    L35:
        if (r8 <= r14.longValue()) goto L38;
        return;
    L38:
        if (r6.a() <= r3.a()) goto L40;
        return;
    L40:
        m.l("ShareTipStrategyPresent", "check 2", new Object[0]);
        if (r6.c(e()) == false) goto L43;
        return;
    L43:
        m.l("ShareTipStrategyPresent", "check 2.1", new Object[0]);
        if (getChannel().t3().H1(com.yy.appbase.account.b.n()) < 5) goto L46;
        return;
    L46:
        m.l("ShareTipStrategyPresent", "check 3", new Object[0]);
        ChannelInfo r15 = Ze().baseInfo;
        if (r15 == null) goto L49;
        Integer r16 = Integer.valueOf(r15.enterMode);
    L51:
        if (r16 == null) goto L56;
        if (r16.intValue() != 2) goto L56;
        return;
    L56:
        if (r16 == null) goto L61;
        if (r16.intValue() != 3) goto L61;
        return;
    L61:
        if (r16 != null) goto L64;
    L66:
        m.l("ShareTipStrategyPresent", "check 4", new Object[0]);
        List<m1> r17 = getChannel().T2().Af();
        if (r17 != null) goto L69;
    L72:
        boolean r18 = true;
    L73:
        if (r18 == false) goto L75;
        return;
    L75:
        m.l("ShareTipStrategyPresent", "check 4.1", new Object[0]);
        g0 r19 = lf();
        if (r19 == null) goto L105;
        UserInfoKS r20 = r19.u3(com.yy.appbase.account.b.n());
        if (r20 == null) goto L106;
        String r21 = r20.region;
        if (r21 != null) goto L82;
        return;
    L82:
        if ((!h.C(r21)) == true) goto L85;
        r21 = null;
    L85:
        if (r21 == null) goto L108;
        com.yy.appbase.unifyconfig.config.a r22 = r1.getConfigData(BssCode.CHANNEL_ZOMBIE_ACCOUNT);
        if ((r22 instanceof h2) == false) goto L89;
        h2 r23 = (h2) r22;
    L90:
        if (r23 == null) goto L96;
        Long r24 = Long.valueOf(r23.c(r21));
        if (r24.longValue() <= 0) goto L94;
        r13 = true;
    L94:
        if (r13 == false) goto L96;
        r4 = r24;
    L96:
        if (r4 == null) goto L109;
        long r25 = r4.longValue();
        g0 r110 = lf();
        if (r110 == null) goto L110;
        r110.EB(r25, new AnonymousClass1(this, r3, r25));
        return;
    L110:
        return;
    L109:
        return;
    L89:
        r23 = null;
        goto L90
    L108:
        return;
    L106:
        return;
    L105:
        return;
    L69:
        if (r17.isEmpty() == true) goto L72;
        r18 = false;
        goto L73
    L64:
        if (r16.intValue() != 4) goto L66;
        return;
    L49:
        r16 = null;
        goto L51
    L33:
        r14 = null;
        goto L35
    L102:
        return;
    L27:
        r10 = null;
        goto L29
    L18:
        r3 = null;
        goto L19
    L5:
        if (r0 == 11) goto L15;
        if (r0 == 12) goto L15;
        if (r0 == 13) goto L15;
        if (r0 == 14) goto L13;
        return;
    L13:
        if (getChannel().R2().yf().isVideoMode() == false) goto L15;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.removeCallbacksAndMessages(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
