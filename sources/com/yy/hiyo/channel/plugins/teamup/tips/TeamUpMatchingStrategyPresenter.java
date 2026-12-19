package com.yy.hiyo.channel.plugins.teamup.tips;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GuidingUserToOtherTeamRoomConfigData;
import com.yy.appbase.unifyconfig.config.j5;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.h;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpMatchingStrategyPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final Handler h;

    public TeamUpMatchingStrategyPresenter() {
        this.h = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void jf(TeamUpMatchingStrategyPresenter r0, GuidingUserToOtherTeamRoomConfigData r1) {
        lf(r0, r1);
    }

    private final void kf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (getChannel().t3().N() == true) goto L9;
        m.l("TeamUpMatchingStrategyP", "is not anchor", new Object[0]);
        return;
    L9:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GUIDING_USER_TO_OTHER_TEAM_ROOM_CONFIG);
        if ((r0 instanceof j5) == false) goto L12;
        j5 r1 = (j5) r0;
    L13:
        if (r1 == null) goto L22;
        final GuidingUserToOtherTeamRoomConfigData r2 = r1.a();
        if (r2 != null) goto L17;
        return;
    L17:
        if (r2.getEnable() == true) goto L20;
        m.l("TeamUpMatchingStrategyP", "config enable false", new Object[0]);
        return;
    L20:
        this.h.postDelayed(new a(this, r2), l.c(r2.getDialogPopupTimeInSeconds(), 0) * ((long) 1000));
        return;
    L22:
        return;
    L12:
        r1 = null;
        goto L13
    }

    private static final void lf(TeamUpMatchingStrategyPresenter r5, GuidingUserToOtherTeamRoomConfigData r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$config");
        if (((com.yy.hiyo.channel.cbase.context.c) r5.getMvpContext()).G2().getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == true) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        i r1 = (i) r0.U(i.class);
        if (r1 == null) goto L19;
        GameInfo r2 = r1.getGameInfoByIdWithType(r5.getChannel().R2().yf().getPluginId(), GameInfoSource.IN_VOICE_ROOM);
        if (r2 != null) goto L12;
        return;
    L12:
        if (r2.getIsOutterGame() == true) goto L15;
        return;
    L15:
        if (r5.getChannel().t().dynamicInfo.onlines >= r6.getIfOnlineUserLessThan()) goto L21;
        m.l("TeamUpMatchingStrategyP", "Show TeamUpMatchOptimizationStrategyDialog", new Object[0]);
        v r7 = v.r();
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.r.f;
        r3.obj = new com.yy.hiyo.teamup.list.config.a.b(r5.e(), r2);
        r7.v(r3);
        return;
    L21:
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        if (getChannel().t3().N() == true) goto L7;
        m1 r4 = (m1) ServiceManagerProxy.c().U(m1.class);
        if (r4 == null) goto L7;
        r4.tA(j0.e(o.a("key_have_enter_gangup_room", Boolean.TRUE)));
    L7:
        kf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.removeCallbacksAndMessages(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
