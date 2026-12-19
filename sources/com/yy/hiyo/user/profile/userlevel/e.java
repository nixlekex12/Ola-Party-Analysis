package com.yy.hiyo.user.profile.userlevel;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.growth.srv.influence.CAchieveInfo;
import net.ihago.growth.srv.influence.GetMePageAchieveReq;
import net.ihago.growth.srv.influence.GetMePageAchieveRes;
import net.ihago.growth.srv.influence.InfluenceNotify;
import net.ihago.growth.srv.influence.NotifyUri;
import net.ihago.growth.srv.influence.UpLevelInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e implements com.yy.hiyo.user.base.service.c, com.yy.hiyo.game.service.protocol.f {

    @NotNull
    public static final c c = null;

    @Nullable
    private UpLevelInfo a;

    @NotNull
    private final List<com.yy.hiyo.user.base.service.b> b;

    public static final class a implements com.yy.hiyo.proto.callback.f<InfluenceNotify> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull InfluenceNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            if (r3.uri != NotifyUri.URI_LEVEL_UP) goto L6;
            e.b(this.a, r3.level_up);
            this.a.fn();
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.growth.srv.influence";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((InfluenceNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class b implements com.yy.hiyo.user.base.service.b {
        b() {
        }

        @Override // com.yy.hiyo.user.base.service.b
        public boolean a() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L7;
            com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) r0.U(com.yy.hiyo.game.service.f.class);
            if (r1 == null) goto L7;
            return r1.isPlaying();
        L7:
            return false;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<GetMePageAchieveRes> {
        final /* synthetic */ com.yy.base.callback.a<List<CAchieveInfo>> d;

        d(com.yy.base.callback.a<List<CAchieveInfo>> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMePageAchieveRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetMePageAchieveRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            m.l("UserLevelDataService", "getMePageAchieve code: " + r3, new Object[0]);
            com.yy.base.callback.a<List<CAchieveInfo>> r4 = this.d;
            if (r4 == null) goto L6;
            r4.onResponse(r2.achieve_infos);
            return;
        }
    }

    static {
        c = new c(null);
    }

    public e(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.b = new ArrayList();
        r.o().B(new a(this));
        K7(new b());
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L7;
        com.yy.hiyo.game.service.f r5 = (com.yy.hiyo.game.service.f) r4.U(com.yy.hiyo.game.service.f.class);
        if (r5 == null) goto L7;
        r5.registerGameLifecycle(this);
    L7:
        m.l("UserLevelDataService", "creat  UserLevelDataService", new Object[0]);
    }

    public static final /* synthetic */ void b(e r0, UpLevelInfo r1) {
        r0.a = r1;
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void GG(@NotNull com.yy.hiyo.user.base.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "itercept");
        if (this.b.contains(r2) == false) goto L6;
        this.b.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void K7(@NotNull com.yy.hiyo.user.base.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "itercept");
        if (this.b.contains(r2) == true) goto L6;
        this.b.add(r2);
        return;
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void MD(@NotNull String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        f.a.i(r3, null, r4);
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void TN(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        f.a.i(r2, Long.valueOf(r3), null);
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void fn() {
        if (this.a != null) goto L5;
        return;
    L5:
        Iterator<T> r0 = this.b.iterator();
    L6:
        Integer r2 = null;
        if (r0.hasNext() == false) goto L15;
        if (((com.yy.hiyo.user.base.service.b) r0.next()).a() == false) goto L6;
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60131008").p("function_id", "talent_upgrade_popups_show");
        UpLevelInfo r3 = this.a;
        if (r3 == null) goto L13;
        r2 = r3.new_level;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("rank", String.valueOf(r2)));
        return;
    L15:
        v.r().e(com.yy.hiyo.user.base.e.D, this.a);
        this.a = null;
        m.l("UserLevelDataService", "showUserUpgradeGuide", new Object[0]);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onEngineInitFinish(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.a(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
        com.yy.hiyo.game.service.protocol.f.a.a(this, r1, r2);
        fn();
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameReady(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.b(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewAttach(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.c(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewDetach(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.d(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewHide(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.b(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewInit(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.e(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewShow(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.c(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onJoinGame(com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.b.d(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onLoadGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2, @Nullable DefaultWindow r3) {
        com.yy.hiyo.game.service.protocol.f.a.f(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
        com.yy.hiyo.game.service.protocol.f.a.g(this, r1, r2);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameStart(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.h(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreGameExit(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.i(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreloadGame(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        com.yy.hiyo.game.service.protocol.f.a.j(this, r1);
    }

    @Override // com.yy.hiyo.user.base.service.c
    public void ur(long r2, @Nullable com.yy.base.callback.a<List<CAchieveInfo>> r4) {
        GetMePageAchieveReq r3 = new GetMePageAchieveReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new d(r4));
    }
}
