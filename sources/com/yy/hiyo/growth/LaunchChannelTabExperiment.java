package com.yy.hiyo.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.d;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.appbase.unifyconfig.config.LaunchPositionTabConfig;
import com.yy.base.logger.m;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LaunchChannelTabExperiment extends AbsExperiment {

    @NotNull
    public static final a m = null;

    @Nullable
    private PlayTabType l;

    @GrowthExperimentCreator
    public static final class LaunchChannelTabExperimentCreator extends d {
        public LaunchChannelTabExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new LaunchChannelTabExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean w() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        m = new a(null);
    }

    public LaunchChannelTabExperiment() {
    }

    private final PlayTabType S() {
        RecentChannelAccessModel r0 = RecentChannelAccessModel.a;
        int r1 = r0.d().getLaunchActiveDays();
        if (r1 == 0) goto L5;
        float r2 = r1;
        float r3 = r0.d().getTeamUpActiveDays() / r2;
        LaunchPositionTabConfig.a r4 = LaunchPositionTabConfig.b;
        String r5 = "team_up";
        if (r3 <= r4.a("team_up")) goto L14;
        if (r0.d().getAverageTeamUpMin() <= r4.b("team_up")) goto L14;
    L10:
        String r6 = r4.c(r5);
    L12:
        return T(r6);
    L14:
        if (com.yy.appbase.account.a.a().getBoolean("key_has_chat_has_join_group", false) == false) goto L20;
        r5 = "base";
        if ((r0.d().getBaseActiveDays() / r2) <= r4.a("base")) goto L20;
        if (r0.d().getAverageBaseMin() > r4.b("base")) goto L10;
    L20:
        r5 = "party";
        if ((r0.d().getPartyActiveDays() / r2) > r4.a("party")) goto L23;
    L25:
        int r7 = r0.d().getLiveActiveDays();
        r5 = "live";
        float r8 = r4.a("live");
        m.l("LaunchChannelTabExperiment", "liveConfigActive:" + r8, new Object[0]);
        if ((r7 / r2) <= r8) goto L30;
        int r9 = r0.d().getAverageLiveMin();
        int r10 = r4.b("live");
        m.l("LaunchChannelTabExperiment", "liveConfigMin:" + r10, new Object[0]);
        if (r9 > r10) goto L10;
    L30:
        r6 = r4.c("other");
        goto L12
    L23:
        if (r0.d().getAveragePartyMin() <= r4.b("party")) goto L25;
    L5:
        return PlayTabType.NONE;
    }

    private final PlayTabType T(String r3) {
        int r0 = r3.hashCode();
        if (r0 == 3364) goto L27;
        if (r0 == 3322092) goto L22;
        if (r0 == 106437350) goto L17;
        if (r0 != 110534465) goto L29;
        if (r3.equals("today") == false) goto L29;
        return PlayTabType.TODAY;
    L29:
        return PlayTabType.NONE;
    L17:
        if (r3.equals("party") == false) goto L29;
        return PlayTabType.PARTY;
    L22:
        if (r3.equals("live") == false) goto L29;
        return PlayTabType.LIVE;
    L27:
        if (r3.equals("im") == false) goto L29;
        U();
        return PlayTabType.NONE;
    }

    private final void U() {
        ServiceManagerProxy.b(new b(LaunchChannelTabExperiment$tabToChat$1.INSTANCE));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what == l.C) goto L7;
        int r3 = l.a;
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != l.G) goto L9;
        System.currentTimeMillis();
        RecentChannelAccessModel.a.g();
        if (this.l != null) goto L8;
        this.l = S();
    L8:
        return this.l;
    L9:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
