package com.yy.hiyo.channel.component.match_game;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class MatchGamePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a j = null;
    static final /* synthetic */ l<Object>[] k = null;

    @NotNull
    private final com.yy.base.ref.a h;

    @NotNull
    private final j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new l[]{z.i(new PropertyReference1Impl(MatchGamePresenter.class, "delayTask", "getDelayTask()Ljava/lang/Runnable;", 0))};
        j = new a(null);
    }

    public MatchGamePresenter() {
        this.h = new com.yy.base.ref.a(new MatchGamePresenter$delayTask$2(this));
        this.i = k.a(LazyThreadSafetyMode.NONE, new MatchGamePresenter$matchPanelCallback$2(this));
    }

    private final boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public static /* synthetic */ void jf(MatchGamePresenter r0) {
        rf(r0);
    }

    public static final /* synthetic */ void kf(MatchGamePresenter r0, String r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ void lf(MatchGamePresenter r0) {
        r0.qf();
    }

    public static final /* synthetic */ void mf(MatchGamePresenter r0) {
        r0.sf();
    }

    private final Runnable nf() {
        return (Runnable) this.h.a(this, k[0]);
    }

    private final void pf(String r5) {
        List<MatchGameItemBean> r0 = ((com.yy.hiyo.match_game.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.match_game.base.service.a.class)).V();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.n.a;
        Bundle r3 = new Bundle();
        r3.putParcelableArrayList("match_game_ids", new ArrayList(r0));
        r3.putString("match_gid", r5);
        r3.putInt(RemoteMessageConst.FROM, 2);
        r2.setData(r3);
        v.r().v(r2);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void qf() {
        getChannel().v().setExtra("key_has_checked_match_game_tips", Boolean.TRUE);
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 == null) goto L7;
        ChannelDynamicInfo r1 = r0.dynamicInfo;
        if (r1 == null) goto L7;
        long r2 = r1.onlines;
    L9:
        if (r2 <= 1) goto L11;
        return;
    L11:
        u.W(new com.yy.hiyo.channel.component.match_game.a(this));
        return;
    L7:
        r2 = 0;
        goto L9
    }

    private static final void rf(MatchGamePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.C8() == false) goto L20;
        com.yy.hiyo.match_game.base.service.a r0 = (com.yy.hiyo.match_game.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.match_game.base.service.a.class);
        boolean r1 = false;
        if (r0 == null) goto L11;
        List<MatchGameItemBean> r2 = r0.V();
        if (r2 == null) goto L11;
        if ((!r2.isEmpty()) != true) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L21;
        g r4 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r5 = x0.k(R.string.tips_match_game_entry_on_public_screen);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_…e_entry_on_public_screen)");
        BaseImMsg r6 = r4.F(r5);
        if (r3.isDestroyed() == false) goto L15;
        return;
    L15:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r7 = ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r7 == null) goto L18;
        r7.b8(r6);
    L18:
        com.yy.hiyo.channel.base.hiido.a.a.s(r3.e(), r3.cf());
        return;
    L21:
        return;
    }

    private final void sf() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.p.a;
        v.r().v(r0);
        y r1 = y.a(a0.f0);
        r1.b = "secretcall";
        com.yy.framework.core.z.i().l(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (C8() == true) goto L7;
        return;
    L7:
        if (((Boolean) getChannel().v().getExtra("key_has_checked_match_game_tips", Boolean.FALSE)).booleanValue() == false) goto L9;
        return;
    L9:
        if (getChannel().R2().yf().mode == 19) goto L22;
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r4 instanceof com.yy.hiyo.channel.base.bean.l) == false) goto L13;
        com.yy.hiyo.channel.base.bean.l r5 = (com.yy.hiyo.channel.base.bean.l) r4;
    L14:
        if (r5 == null) goto L23;
        ChannelCommonConfig r6 = r5.c();
        if (r6 == null) goto L24;
        r6.getShowMatchGameTipsDelay();
        return;
    L24:
        return;
    L23:
        return;
    L13:
        r5 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r1) {
        super.la(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Y(nf());
    }
}
