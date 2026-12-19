package com.yy.hiyo.component.publicscreen;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.unifyconfig.config.sa;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.hiyo.component.publicscreen.msg.ShareChannelMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    public static final a s = null;

    @NotNull
    private final CopyOnWriteArrayList<BaseImMsg> a;

    @NotNull
    private final CopyOnWriteArrayList<BaseImMsg> b;

    @NotNull
    private final List<GameInviteCancelMsg> c;

    @NotNull
    private final List<GameLobbyMatchStateMsg> d;

    @NotNull
    private final List<ChallengeStateMsg> e;

    @Nullable
    private RecyclerView f;

    @Nullable
    private LinearLayoutManager g;
    private long h;

    @Nullable
    private b i;

    @NotNull
    private String j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private int o;

    @NotNull
    private final Runnable p;

    @NotNull
    private final f q;
    private long r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        @NotNull
        String a();

        @Nullable
        FansBadgeBean b();

        boolean c(@NotNull String r1);

        void d(@NotNull BaseImMsg r1, int r2);

        void e(@NotNull List<BaseImMsg> r1);

        void f(int r1);

        void g(@NotNull BaseImMsg r1, boolean r2);

        void h(int r1);

        boolean p();
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ List<GameLobbyMatchStateMsg> a;
        final /* synthetic */ i b;

        public static final class a implements com.yy.appbase.service.callback.a0 {
            final /* synthetic */ BaseImMsg a;

            a(BaseImMsg r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r1, @Nullable String r2, @Nullable String r3) {
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r9, @Nullable List<UserInfoKS> r10) {
                ArrayList<com.yy.hiyo.channel.cbase.publicscreen.a> r11 = new ArrayList();
                Intrinsics.e(r10);
                int r0 = r10.size();
                int r2 = 0;
            L4:
                if (r2 >= r0) goto L10;
                UserInfoKS r4 = r10.get(r2);
                if (r4 == null) goto L9;
                com.yy.hiyo.channel.cbase.publicscreen.a r5 = new com.yy.hiyo.channel.cbase.publicscreen.a();
                r5.d(Long.valueOf(r4.uid));
                r5.c(r4.avatar);
                r11.add(r5);
                com.yy.base.logger.m.l("MsgInterceptor", "获取到头像信息:%s", new Object[]{r11});
            L9:
                r2 = r2 + 1;
                goto L4
            L10:
                Integer r12 = ((GameLobbyMatchMsg) this.a).getGameMode();
                if (r12 != null) goto L14;
                return;
            L14:
                if (r12.intValue() != 1) goto L20;
                ((GameLobbyMatchMsg) this.a).setMatchUserList(r11);
                return;
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return com.yy.appbase.service.callback.z.a(this);
            }
        }

        c(List<GameLobbyMatchStateMsg> r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(@Nullable BaseImMsg r10, int r11) {
            if ((r10 instanceof GameLobbyMatchMsg) == false) goto L23;
            GameLobbyMatchMsg r12 = (GameLobbyMatchMsg) r10;
            String r1 = r12.getTeamId();
            ArrayList r2 = new ArrayList();
            List<GameLobbyMatchStateMsg> r3 = this.a;
            if (r3 == null) goto L12;
            Iterator<T> r4 = r3.iterator();
        L8:
            if (r4.hasNext() == false) goto L12;
            GameLobbyMatchStateMsg r5 = (GameLobbyMatchStateMsg) r4.next();
            if (Intrinsics.c(r5.getTeamId(), r1) == false) goto L8;
            r12.setMatchState(r5.getMatchState());
            com.yy.base.logger.m.l("MsgInterceptor", "cancelGameLobbyMatchMsg msgState:%s, matchUidList:%s", new Object[]{Integer.valueOf(r5.getMatchState()), r5.getMatchUidList()});
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r5.getMatchUidList(), new a(r10));
            r2.add(r5);
        L12:
            List<GameLobbyMatchStateMsg> r13 = this.a;
            if (r13 == null) goto L15;
            r13.removeAll(r2);
        L15:
            List<GameLobbyMatchStateMsg> r14 = this.a;
            if (r14 != null) goto L18;
        L20:
            boolean r15 = false;
        L21:
            if (r15 == false) goto L23;
            return true;
        L18:
            if (r14.isEmpty() != true) goto L20;
            r15 = true;
        L23:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public void b(@Nullable BaseImMsg r1, int r2, int r3) {
            List<GameLobbyMatchStateMsg> r4 = this.a;
            boolean r5 = false;
            if (r4 != null) goto L5;
        L7:
            if (r5 == false) goto L10;
            i.g(this.b).addAll(this.a);
            return;
        L10:
            return;
        L5:
            if ((!r4.isEmpty()) != true) goto L7;
            r5 = true;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ List<GameInviteCancelMsg> a;
        final /* synthetic */ i b;

        d(List<GameInviteCancelMsg> r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(@Nullable BaseImMsg r7, int r8) {
            if ((r7 instanceof GameInviteMsg) == false) goto L23;
            GameInviteMsg r9 = (GameInviteMsg) r7;
            String r10 = r9.getPkId();
            ArrayList r1 = new ArrayList();
            List<GameInviteCancelMsg> r2 = this.a;
            if (r2 == null) goto L12;
            Iterator<T> r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L12;
            GameInviteCancelMsg r4 = (GameInviteCancelMsg) r3.next();
            if (Intrinsics.c(r4.getPkId(), r10) == false) goto L8;
            r9.getGameInviteState().setState(4);
            r9.getGameInviteState().setCancelType(r4.getCancelType());
            r1.add(r4);
        L12:
            List<GameInviteCancelMsg> r11 = this.a;
            if (r11 == null) goto L15;
            r11.removeAll(r1);
        L15:
            List<GameInviteCancelMsg> r12 = this.a;
            if (r12 != null) goto L18;
        L20:
            boolean r13 = false;
        L21:
            if (r13 == false) goto L23;
            return true;
        L18:
            if (r12.isEmpty() != true) goto L20;
            r13 = true;
        L23:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public void b(@Nullable BaseImMsg r1, int r2, int r3) {
            List<GameInviteCancelMsg> r4 = this.a;
            boolean r5 = false;
            if (r4 != null) goto L5;
        L7:
            if (r5 == false) goto L10;
            i.i(this.b).addAll(this.a);
            return;
        L10:
            return;
        L5:
            if ((!r4.isEmpty()) != true) goto L7;
            r5 = true;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ List<ChallengeStateMsg> a;
        final /* synthetic */ i b;

        e(List<ChallengeStateMsg> r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(@Nullable BaseImMsg r7, int r8) {
            if ((r7 instanceof GameChallengeMsg) == false) goto L23;
            GameChallengeMsg r9 = (GameChallengeMsg) r7;
            String r10 = r9.getCardId();
            ArrayList r1 = new ArrayList();
            List<ChallengeStateMsg> r2 = this.a;
            if (r2 == null) goto L12;
            Iterator<T> r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L12;
            ChallengeStateMsg r4 = (ChallengeStateMsg) r3.next();
            if (Intrinsics.c(r4.getCardId(), r10) == false) goto L8;
            r9.setChallengeState(r4.getChallengeState());
            r9.setChallengerUid(r4.getCUid());
            r1.add(r4);
        L12:
            List<ChallengeStateMsg> r11 = this.a;
            if (r11 == null) goto L15;
            r11.removeAll(r1);
        L15:
            List<ChallengeStateMsg> r12 = this.a;
            if (r12 != null) goto L18;
        L20:
            boolean r13 = false;
        L21:
            if (r13 == false) goto L23;
            return true;
        L18:
            if (r12.isEmpty() != true) goto L20;
            r13 = true;
        L23:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public void b(@Nullable BaseImMsg r1, int r2, int r3) {
            List<ChallengeStateMsg> r4 = this.a;
            boolean r5 = false;
            if (r4 != null) goto L5;
        L7:
            if (r5 == false) goto L10;
            i.h(this.b).addAll(this.a);
            return;
        L10:
            return;
        L5:
            if ((!r4.isEmpty()) != true) goto L7;
            r5 = true;
            goto L7
        }
    }

    public static final class f extends RecyclerView.q {
        final /* synthetic */ i a;

        f(i r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L6;
            i.j(this.a, System.currentTimeMillis());
            i.f(this.a);
            return;
        }
    }

    static {
        s = new a(null);
    }

    public i() {
        this.a = new CopyOnWriteArrayList();
        this.b = new CopyOnWriteArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.j = "";
        this.k = 1;
        this.l = -1;
        this.p = new com.yy.hiyo.component.publicscreen.e(this);
        this.q = new f(this);
    }

    private final int A(int r2) {
        if (r2 > this.a.size()) goto L5;
        return r2;
    L5:
        return this.a.size() - 100;
    }

    private final int B() {
        if (sa.e() == false) goto L11;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 != null) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r0.discardSwitch == false) goto L14;
        int r1 = r0.discardThreshold;
        if (r1 <= 5) goto L15;
        return r1;
    L15:
        return Integer.MAX_VALUE;
    L14:
        return Integer.MAX_VALUE;
    L11:
        return Integer.MAX_VALUE;
    }

    private final int C() {
        if (sa.e() == false) goto L11;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 != null) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r0.discardSwitch == false) goto L14;
        int r1 = r0.forceClearThreshold;
        if (r1 <= 20) goto L15;
        return r1;
    L15:
        return Integer.MAX_VALUE;
    L14:
        return Integer.MAX_VALUE;
    L11:
        return Integer.MAX_VALUE;
    }

    private final int D() {
        if (sa.e() == false) goto L11;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 != null) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r0.discardSwitch == false) goto L14;
        int r1 = r0.thresholdControlTimes;
        if (r1 < 1) goto L15;
        return r1;
    L15:
        return Integer.MAX_VALUE;
    L14:
        return Integer.MAX_VALUE;
    L11:
        return Integer.MAX_VALUE;
    }

    private final int E() {
        if (sa.e() == false) goto L11;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 != null) goto L7;
        return 600;
    L7:
        if (r0.discardSwitch == false) goto L14;
        int r1 = r0.frequencyTime;
        if (r1 <= 50) goto L15;
        return r1;
    L15:
        return 600;
    L14:
        return 600;
    L11:
        return 600;
    }

    private final void I(final BaseImMsg r2, final BaseImMsg r3) {
        com.yy.base.taskexecutor.u.W(new h(this, r2, r3));
    }

    private static final void J(i r3, BaseImMsg r4, BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        CopyOnWriteArrayList<BaseImMsg> r0 = r3.a;
        monitor-enter(r0);
        int r1 = r3.a.indexOf(r4);     // Catch: Throwable -> L19
        if (r1 >= 0) goto L7;
        int r2 = r3.b.indexOf(r4);     // Catch: Throwable -> L19
        if (r2 >= 0) goto L14;
    L16:
        Unit r6 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(r0);
        return;
    L14:
        if (r3.b.remove(r4) == false) goto L16;
        r3.b.add(r2, r5);     // Catch: Throwable -> L19
        goto L16
    L7:
        if (r3.a.remove(r4) == false) goto L16;
        r3.a.add(r1, r5);     // Catch: Throwable -> L19
        b r7 = r3.i;     // Catch: Throwable -> L19
        if (r7 == null) goto L16;
        r7.h(r1);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    private static final boolean L(BaseImMsg r0, i r1, BaseImMsg r2, BaseImMsg r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r0.getMsgId(), r3.getMsgId()) == false) goto L6;
        r1.I(r3, r2);
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean a(String r0, i r1, BaseImMsg r2, int r3) {
        return x(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(i r0, BaseImMsg r1) {
        y(r0, r1);
    }

    public static /* synthetic */ boolean c(BaseImMsg r0, i r1, BaseImMsg r2, BaseImMsg r3, int r4) {
        return L(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(i r0) {
        u(r0);
    }

    public static /* synthetic */ void e(i r0, BaseImMsg r1, BaseImMsg r2) {
        J(r0, r1, r2);
    }

    public static final /* synthetic */ void f(i r0) {
        r0.s();
    }

    public static final /* synthetic */ List g(i r0) {
        return r0.d;
    }

    public static final /* synthetic */ List h(i r0) {
        return r0.e;
    }

    public static final /* synthetic */ List i(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ void j(i r0, long r1) {
        r0.r = r1;
    }

    private final void l(BaseImMsg r7) {
        if (r7.getFrom() == com.yy.appbase.account.b.n()) goto L6;
        return;
    L6:
        if (sa.e() == false) goto L14;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 == null) goto L14;
        if (r0.unconventionalSwitchOn == false) goto L14;
        if (r7.isLocalMsg() == false) goto L14;
        return;
    L14:
        List<MsgSection> r1 = r7.getSections();
        if (r.f(r1) == true) goto L47;
        com.yy.hiyo.channel.base.service.l r2 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        Boolean r3 = null;
        if (r2 == null) goto L19;
        List<Integer> r4 = r2.fp();
    L20:
        b r5 = this.i;
        if (r5 == null) goto L23;
        FansBadgeBean r6 = r5.b();
    L24:
        r7.setHonerIds(r4);
        r7.setFansBadge(r6);
        JSONObject r8 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L42
        if (r4 != null) goto L28;
    L34:
        String r9 = PrivilegeHelper.a.e(r7.getFrom());     // Catch: Exception -> L42
        if (p1.G(r9) == false) goto L37;
        r8.put("privilege", r9);     // Catch: Exception -> L42
    L37:
        b r10 = this.i;     // Catch: Exception -> L42
        if (r10 == null) goto L40;
        r3 = Boolean.valueOf(r10.p());     // Catch: Exception -> L42
    L40:
        r8.put("new_comer", r3);     // Catch: Exception -> L42
        String r11 = r8.toString();     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r11, "obtainJSONObject().also …             }.toString()");     // Catch: Exception -> L42
    L43:
        Iterator<MsgSection> r12 = r1.iterator();
    L45:
        if (r12.hasNext() == false) goto L52;
        r12.next().setTrans(r11);
        goto L45
    L52:
        return;
    L28:
        if (r.f(r4) == true) goto L34;
        JSONArray r13 = new JSONArray();     // Catch: Exception -> L42
        Iterator<Integer> r14 = r4.iterator();     // Catch: Exception -> L42
    L31:
        if (r14.hasNext() == false) goto L33;
        r13.put(r14.next().intValue());     // Catch: Exception -> L42
        goto L31
    L33:
        r8.put("honerIds", r13);     // Catch: Exception -> L42
    L42:
        r11 = "";
        goto L43
    L23:
        r6 = null;
        goto L24
    L19:
        r4 = null;
        goto L20
    }

    private final void m(List<GameLobbyMatchStateMsg> r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        G(new c(r4, this));
        return;
    L5:
        if (r4.isEmpty() != true) goto L7;
        goto L7
    }

    private final void n(List<GameInviteCancelMsg> r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        G(new d(r4, this));
        return;
    L5:
        if (r4.isEmpty() != true) goto L7;
        goto L7
    }

    private final void o(List<ChallengeStateMsg> r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        G(new e(r4, this));
        return;
    L5:
        if (r4.isEmpty() != true) goto L7;
        goto L7
    }

    private final void s() {
        CopyOnWriteArrayList<BaseImMsg> r0 = this.a;
        monitor-enter(r0);
    L42:
        th = move-exception;
        throw th;
    L5:
        if (this.a.size() > 500) goto L7;
    L39:
        Unit r1 = Unit.a;     // Catch: Throwable -> L42
        monitor-exit(r0);
        return;
    L7:
        if (this.k != 1) goto L26;
        LinearLayoutManager r2 = this.g;     // Catch: Throwable -> L42
        if (r2 == null) goto L11;
        int r3 = r2.findFirstVisibleItemPosition();     // Catch: Throwable -> L42
    L12:
        int r4 = r3 - 100;     // Catch: Throwable -> L42
        com.yy.base.logger.m.l("MsgInterceptor", "first:" + r3 + ", distance:" + r4, new Object[0]);     // Catch: Throwable -> L42
        if (r4 <= 0) goto L21;
        if ((this.a.size() - r4) >= 500) goto L21;
        int r5 = A(r4);     // Catch: Throwable -> L42
        com.yy.base.logger.m.l("MsgInterceptor", "delete msgs first situation sum:" + r5, new Object[0]);     // Catch: Throwable -> L42
        List<BaseImMsg> r6 = this.a.subList(0, r5);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r6, "mShowingMsgs.subList(0, distance)");     // Catch: Throwable -> L42
        this.a.removeAll(r6);     // Catch: Throwable -> L42
        b r7 = this.i;     // Catch: Throwable -> L42
        if (r7 == null) goto L39;
        Object r8 = kotlin.collections.r.h0(this.a);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r8, "mShowingMsgs.first()");     // Catch: Throwable -> L42
        BaseImMsg r9 = (BaseImMsg) r8;     // Catch: Throwable -> L42
    L19:
        r7.d(r9, r5);     // Catch: Throwable -> L42
    L21:
        if ((System.currentTimeMillis() - this.r) <= 60000) goto L39;
        r5 = A((this.a.size() - 500) + 50);     // Catch: Throwable -> L42
        com.yy.base.logger.m.l("MsgInterceptor", "delete msgs second situation sum:" + r5, new Object[0]);     // Catch: Throwable -> L42
        List<BaseImMsg> r10 = this.a.subList(0, r5);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r10, "mShowingMsgs.subList(0, distance)");     // Catch: Throwable -> L42
        this.a.removeAll(r10);     // Catch: Throwable -> L42
        r7 = this.i;     // Catch: Throwable -> L42
        if (r7 == null) goto L39;
        Object r11 = kotlin.collections.r.h0(this.a);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r11, "mShowingMsgs.first()");     // Catch: Throwable -> L42
        r9 = (BaseImMsg) r11;     // Catch: Throwable -> L42
        goto L19
    L11:
        r3 = 0;
        goto L12
    L26:
        if (this.a.size() <= 1000) goto L30;
        r5 = A((this.a.size() - 1000) + 50);     // Catch: Throwable -> L42
        com.yy.base.logger.m.l("MsgInterceptor", "msg up to max, delete:" + r5, new Object[0]);     // Catch: Throwable -> L42
        List<BaseImMsg> r12 = this.a.subList(0, r5);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r12, "mShowingMsgs.subList(0, delete)");     // Catch: Throwable -> L42
        this.a.removeAll(r12);     // Catch: Throwable -> L42
        r7 = this.i;     // Catch: Throwable -> L42
        if (r7 == null) goto L39;
        Object r13 = kotlin.collections.r.h0(this.a);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r13, "mShowingMsgs.first()");     // Catch: Throwable -> L42
        r9 = (BaseImMsg) r13;     // Catch: Throwable -> L42
        goto L19
    L30:
        LinearLayoutManager r14 = this.g;     // Catch: Throwable -> L42
        if (r14 == null) goto L33;
        int r15 = r14.findFirstVisibleItemPosition();     // Catch: Throwable -> L42
    L35:
        if (r15 <= 100) goto L39;
        r5 = A((r15 - 100) + 50);     // Catch: Throwable -> L42
        com.yy.base.logger.m.l("MsgInterceptor", "msg up to need delete, delete:" + r5, new Object[0]);     // Catch: Throwable -> L42
        List<BaseImMsg> r16 = this.a.subList(0, r5);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r16, "mShowingMsgs.subList(0, delete)");     // Catch: Throwable -> L42
        this.a.removeAll(r16);     // Catch: Throwable -> L42
        r7 = this.i;     // Catch: Throwable -> L42
        if (r7 == null) goto L39;
        Object r17 = kotlin.collections.r.h0(this.a);     // Catch: Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r17, "mShowingMsgs.first()");     // Catch: Throwable -> L42
        r9 = (BaseImMsg) r17;     // Catch: Throwable -> L42
        goto L19
    L33:
        r15 = 0;
        goto L35
    }

    private static final void u(i r14) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        CopyOnWriteArrayList<BaseImMsg> r0 = r14.a;
        monitor-enter(r0);
    L108:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.env.l.E() == false) goto L7;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "consumePendingMsgs :" + r14.b.size(), new Object[0]);     // Catch: Throwable -> L108
    L7:
        List<BaseImMsg> r1 = kotlin.collections.r.X0(r14.b);     // Catch: Throwable -> L108
        int r3 = r14.B();     // Catch: Throwable -> L108
        if (r1 == null) goto L21;
        if (r1.size() <= r3) goto L21;
        if (r14.n == true) goto L16;
        int r7 = r14.m + 1;     // Catch: Throwable -> L108
        r14.m = r7;     // Catch: Throwable -> L108
        if (r7 < r14.D()) goto L19;
        r14.n = true;     // Catch: Throwable -> L108
        r14.m = 0;     // Catch: Throwable -> L108
        r14.o = 0;     // Catch: Throwable -> L108
        com.yy.base.logger.m.l("MsgInterceptor_consume", "start DiscarMsg!", new Object[0]);     // Catch: Throwable -> L108
    L19:
        com.yy.base.logger.m.l("MsgInterceptor_consume", "msgNum exceed discardThreshold:%d, %d, %d", new Object[]{Integer.valueOf(r1.size()), Integer.valueOf(r3), Integer.valueOf(r14.m)});     // Catch: Throwable -> L108
    L28:
        if (r1 != null) goto L30;
    L102:
        b r2 = r14.i;     // Catch: Throwable -> L108
        if (r2 == null) goto L105;
        r2.e(r1);     // Catch: Throwable -> L108
    L105:
        r14.b.clear();     // Catch: Throwable -> L108
        Unit r15 = Unit.a;     // Catch: Throwable -> L108
        monitor-exit(r0);
        return;
    L30:
        if (r1.size() <= r3) goto L102;
        if (r14.n == false) goto L34;
    L35:
        List<BaseImMsg> r8 = new ArrayList(r3);     // Catch: Throwable -> L108
        Iterator<T> r9 = r1.iterator();     // Catch: Throwable -> L108
    L37:
        if (r9.hasNext() == false) goto L48;
        BaseImMsg r10 = (BaseImMsg) r9.next();     // Catch: Throwable -> L108
        if (r10 == null) goto L43;
        if (r10.isDisposable(false) == true) goto L43;
        r8.add(r10);     // Catch: Throwable -> L108
    L43:
        if (r10 == null) goto L37;
        if (com.yy.base.utils.g.e() == false) goto L37;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg:%s", new Object[]{r10});     // Catch: Throwable -> L108
        goto L37
    L48:
        if (r8.size() <= r3) goto L60;
        Iterator<T> r11 = r1.iterator();     // Catch: Throwable -> L108
        boolean r12 = false;
    L51:
        if (r11.hasNext() == false) goto L62;
        BaseImMsg r13 = (BaseImMsg) r11.next();     // Catch: Throwable -> L108
        if (r13 == null) goto L51;
        if (r13.isDisposable(true) == false) goto L51;
        r8.remove(r13);     // Catch: Throwable -> L108
        if (com.yy.base.utils.g.e() == false) goto L59;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg type 2:%s", new Object[]{r13});     // Catch: Throwable -> L108
    L59:
        r12 = true;
    L62:
        if (r8.size() <= r3) goto L79;
        if (com.yy.base.utils.g.e() == false) goto L66;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg, 通过通用策略的丢弃，仍然超出限制了，%d, %d\n, msgs:%s", new Object[]{Integer.valueOf(r1.size() - r8.size()), Integer.valueOf(r8.size() - r3), r8});     // Catch: Throwable -> L108
    L67:
        Iterator<T> r4 = r8.iterator();     // Catch: Throwable -> L108
    L69:
        if (r4.hasNext() == false) goto L75;
        BaseImMsg r16 = (BaseImMsg) r4.next();     // Catch: Throwable -> L108
        if (r16 == null) goto L69;
        if ((r16 instanceof GiftMsg) == true) goto L69;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg, msg not discard:%s!", new Object[]{r16});     // Catch: Throwable -> L108
        goto L69
    L75:
        int r5 = r14.C();     // Catch: Throwable -> L108
        if (r8.size() <= r5) goto L79;
        r8 = r8.subList(r8.size() - r5, r8.size());     // Catch: Throwable -> L108
        goto L79
    L66:
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg, 通过通用策略的丢弃，仍然超出限制了，%d, %d\n!", new Object[]{Integer.valueOf(r1.size() - r8.size()), Integer.valueOf(r8.size() - r3)});     // Catch: Throwable -> L108
    L79:
        if (com.yy.base.utils.g.e() == false) goto L81;
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg, discard size:%d\n, %s\n, %s\n", new Object[]{Integer.valueOf(r1.size() - r8.size()), r1, r8});     // Catch: Throwable -> L108
    L82:
        b r6 = r14.i;     // Catch: Throwable -> L108
        if (r6 == null) goto L86;
        r6.e(r8);     // Catch: Throwable -> L108
    L86:
        if (sa.d() == true) goto L90;
        if (com.yy.base.utils.g.e() == false) goto L105;
    L90:
        if (com.yy.base.env.l.T == true) goto L105;
        if (com.yy.base.env.m.d == true) goto L105;
        if (com.yy.base.env.m.a == true) goto L105;
        if (com.yy.base.g.f == true) goto L105;
        StatisContent r17 = new StatisContent();     // Catch: Throwable -> L108
        r17.h("act", "hagoperf");     // Catch: Throwable -> L108
        r17.f("ifield", r1.size() - r8.size());     // Catch: Throwable -> L108
        if (r12 == false) goto L100;
        r17.f("ifieldtwo", 1);     // Catch: Throwable -> L108
    L101:
        r17.f("ifieldthree", r1.size());     // Catch: Throwable -> L108
        r17.h("sfield", com.yy.base.env.l.l());     // Catch: Throwable -> L108
        r17.h("perftype", "public_screen_opt");     // Catch: Throwable -> L108
        com.yy.yylite.commonbase.hiido.i.M(r17);     // Catch: Throwable -> L108
        goto L105
    L100:
        r17.f("ifieldtwo", 0);     // Catch: Throwable -> L108
        goto L101
    L81:
        com.yy.base.logger.m.l("MsgInterceptor_consume", "discard msg, discard size:%d!", new Object[]{Integer.valueOf(r1.size() - r8.size())});     // Catch: Throwable -> L108
        goto L82
    L60:
        r12 = false;
        goto L62
    L34:
        if (r1.size() <= r14.C()) goto L102;
    L16:
        int r18 = r14.o;     // Catch: Throwable -> L108
        if (r18 <= 0) goto L19;
        r14.o = r18 - 1;     // Catch: Throwable -> L108
    L21:
        if (r14.n == false) goto L25;
        int r19 = r14.o + 1;     // Catch: Throwable -> L108
        r14.o = r19;     // Catch: Throwable -> L108
        if (r19 < r14.D()) goto L28;
        r14.n = false;     // Catch: Throwable -> L108
        r14.m = 0;     // Catch: Throwable -> L108
        r14.o = 0;     // Catch: Throwable -> L108
        com.yy.base.logger.m.l("MsgInterceptor_consume", "end discarMsg", new Object[0]);     // Catch: Throwable -> L108
        goto L28
    L25:
        int r20 = r14.m;     // Catch: Throwable -> L108
        if (r20 <= 0) goto L28;
        r14.m = r20 - 1;     // Catch: Throwable -> L108
        goto L28
    }

    private static final boolean x(String r0, final i r1, final BaseImMsg r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "$msgId");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r0, r2.getMsgId()) == false) goto L6;
        com.yy.base.taskexecutor.u.W(new g(r1, r2));
        return true;
    L6:
        return false;
    }

    private static final void y(i r4, BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        CopyOnWriteArrayList<BaseImMsg> r0 = r4.a;
        monitor-enter(r0);
        int r1 = r4.a.indexOf(r5);     // Catch: Throwable -> L24
        if (r1 < 0) goto L15;
        if (r4.a.remove(r5) == true) goto L9;
    L21:
        Unit r6 = Unit.a;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return;
    L9:
        if (com.yy.base.env.l.E() == false) goto L11;
        com.yy.base.logger.m.l("MsgInterceptor", "delete msg in showing msgs", new Object[0]);     // Catch: Throwable -> L24
    L11:
        b r7 = r4.i;     // Catch: Throwable -> L24
        if (r7 == null) goto L21;
        r7.f(r1);     // Catch: Throwable -> L24
        goto L21
    L15:
        if (r4.b.indexOf(r5) < 0) goto L21;
        if (r4.b.remove(r5) == false) goto L21;
        if (com.yy.base.env.l.E() == false) goto L21;
        com.yy.base.logger.m.l("MsgInterceptor", "delete msg in pending msgs", new Object[0]);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final List<BaseImMsg> F() {
        return this.a;
    }

    public final void G(@Nullable com.yy.hiyo.channel.cbase.publicscreen.callback.e r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        CopyOnWriteArrayList<BaseImMsg> r0 = this.a;
        monitor-enter(r0);
        Iterator<BaseImMsg> r1 = this.a.iterator();     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r1, "mShowingMsgs.iterator()");     // Catch: Throwable -> L39
        BaseImMsg r2 = null;
        int r3 = 0;
        int r4 = 0;
    L8:
        if (r1.hasNext() == false) goto L16;
        BaseImMsg r5 = r1.next();     // Catch: Throwable -> L39
        if (r11.a(r5, r4) == true) goto L12;
        r4 = r4 + 1;     // Catch: Throwable -> L39
        goto L8
    L12:
        if (com.yy.base.env.l.E() == false) goto L14;
        com.yy.base.logger.m.l("MsgInterceptor", "msg match in showing cur:" + r4 + ", msg:" + r5, new Object[0]);     // Catch: Throwable -> L39
    L14:
        r2 = r5;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L19;
    L31:
        if (r6 == true) goto L34;
        r4 = -1;
    L34:
        if (r6 == false) goto L36;
        r3 = 1;
    L36:
        r11.b(r2, r4, r3);     // Catch: Throwable -> L39
        Unit r12 = Unit.a;     // Catch: Throwable -> L39
        monitor-exit(r0);
        return;
    L19:
        if (this.b.isEmpty() == true) goto L31;
        Iterator<BaseImMsg> r7 = this.b.iterator();     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r7, "mPendingMsgs.iterator()");     // Catch: Throwable -> L39
        int r8 = r4;
    L22:
        if (r7.hasNext() == false) goto L30;
        BaseImMsg r9 = r7.next();     // Catch: Throwable -> L39
        if (r11.a(r9, r8) == true) goto L26;
        r8 = r8 + 1;     // Catch: Throwable -> L39
        goto L22
    L26:
        if (com.yy.base.env.l.E() == false) goto L28;
        com.yy.base.logger.m.l("MsgInterceptor", "msg match in pendings lastShowing:" + r4 + ", cur:" + r8 + ", msg:" + r9, new Object[0]);     // Catch: Throwable -> L39
    L28:
        r4 = r8;
        r2 = r9;
        r6 = true;
        goto L31
    L30:
        r4 = r8;
        goto L31
    L16:
        r6 = false;
    L39:
        th = move-exception;
        throw th;
    }

    public final boolean H() {
        if (this.l != (-1)) goto L12;
        if (sa.e() == false) goto L12;
        SceneOptConfigItem r0 = sa.c("publicscreen");
        if (r0 == null) goto L12;
        if (r0.unconventionalSwitchOn == false) goto L12;
        this.l = 1;
    L12:
        if (this.l == 1) goto L16;
        return false;
    L16:
        return true;
    }

    public final void K(@Nullable final BaseImMsg r4, @Nullable final BaseImMsg r5) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == true) goto L10;
    L13:
        if (r4 == null) goto L22;
        if (r5 != null) goto L16;
        return;
    L16:
        if (p1.E(r4.getMsgId()) == false) goto L18;
        return;
    L18:
        if (p1.E(r5.getMsgId()) == true) goto L25;
        G(new com.yy.hiyo.component.publicscreen.d(r4, this, r5));
        return;
    L25:
        return;
    L22:
        return;
    L10:
        if (Intrinsics.c(r5, r4) == false) goto L13;
        I(r4, r5);
        return;
    L5:
        if (r4.isSensitiveRevoked() != true) goto L7;
        goto L7
    }

    public final void M(@NotNull b r2, @Nullable RecyclerView r3, @Nullable LinearLayoutManager r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "callBack");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        this.j = r6;
        this.i = r2;
        this.f = r3;
        this.g = r4;
        if (r3 == null) goto L5;
        r3.addOnScrollListener(this.q);
    L5:
        this.k = r5;
        if ((!this.b.isEmpty()) == false) goto L9;
        this.p.run();
        return;
    }

    public final void k(@NotNull BaseImMsg r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        CopyOnWriteArrayList<BaseImMsg> r0 = this.a;
        monitor-enter(r0);
    L116:
        th = move-exception;
        throw th;
    L5:
        if ((r11 instanceof GameInviteCancelMsg) == false) goto L12;
        if (p1.E(((GameInviteCancelMsg) r11).getPkId()) == false) goto L10;
        monitor-exit(r0);
        return;
    L10:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L116
        r1.add(r11);     // Catch: Throwable -> L116
        r1.addAll(this.c);     // Catch: Throwable -> L116
        this.c.clear();     // Catch: Throwable -> L116
        n(r1);     // Catch: Throwable -> L116
    L81:
        if (r11.isValid() == true) goto L84;
        monitor-exit(r0);
        return;
    L84:
        l(r11);     // Catch: Throwable -> L116
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L116
        long r6 = r4 - this.h;     // Catch: Throwable -> L116
        if (r6 >= E()) goto L106;
        if (r11.isValid() == true) goto L91;
        monitor-exit(r0);
        return;
    L91:
        if ((r11 instanceof EnterRoomMsg) == true) goto L93;
    L99:
        this.b.add(r11);     // Catch: Throwable -> L116
        if (com.yy.base.env.l.E() == false) goto L102;
        com.yy.base.logger.m.l("MsgInterceptor", "add pending msg:" + r11, new Object[0]);     // Catch: Throwable -> L116
    L102:
        com.yy.base.taskexecutor.u.Y(this.p);     // Catch: Throwable -> L116
        com.yy.base.taskexecutor.u.X(this.p, ((long) E()) - r6);     // Catch: Throwable -> L116
        monitor-exit(r0);
        return;
    L93:
        if (this.b.size() <= 0) goto L99;
        CopyOnWriteArrayList<BaseImMsg> r13 = this.b;     // Catch: Throwable -> L116
        if ((r13.get(r13.size() - 1) instanceof EnterRoomMsg) == false) goto L99;
        CopyOnWriteArrayList<BaseImMsg> r14 = this.b;     // Catch: Throwable -> L116
        BaseImMsg r15 = r14.get(r14.size() - 1);     // Catch: Throwable -> L116
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg");     // Catch: Throwable -> L116
        if (((EnterRoomMsg) r15).isCanMerge() == false) goto L99;
        CopyOnWriteArrayList<BaseImMsg> r16 = this.b;     // Catch: Throwable -> L116
        r16.remove(r16.size() - 1);     // Catch: Throwable -> L116
        goto L99
    L106:
        if (com.yy.base.env.l.E() == false) goto L108;
        com.yy.base.logger.m.l("MsgInterceptor", "add showing msg:" + r11, new Object[0]);     // Catch: Throwable -> L116
    L108:
        com.yy.base.taskexecutor.u.Y(this.p);     // Catch: Throwable -> L116
        this.p.run();     // Catch: Throwable -> L116
        this.h = r4;     // Catch: Throwable -> L116
        b r2 = this.i;     // Catch: Throwable -> L116
        if (r2 != null) goto L111;
        this.b.add(r11);     // Catch: Throwable -> L116
    L113:
        s();     // Catch: Throwable -> L116
        Unit r17 = Unit.a;     // Catch: Throwable -> L116
        monitor-exit(r0);
        return;
    L111:
        if (r2 == null) goto L113;
        r2.g(r11, r12);     // Catch: Throwable -> L116
        goto L113
    L12:
        if ((r11 instanceof GameLobbyMatchStateMsg) == false) goto L20;
        if (p1.E(((GameLobbyMatchStateMsg) r11).getTeamId()) == false) goto L17;
        monitor-exit(r0);
        return;
    L17:
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L116
        r3.add(r11);     // Catch: Throwable -> L116
        r3.addAll(this.d);     // Catch: Throwable -> L116
        this.d.clear();     // Catch: Throwable -> L116
        m(r3);     // Catch: Throwable -> L116
        BaseImMsg r5 = (GameLobbyMatchStateMsg) r11;     // Catch: Throwable -> L116
    L18:
        r5.setValid(false);     // Catch: Throwable -> L116
        goto L81
    L20:
        if ((r11 instanceof AvatarContentMsg) == false) goto L31;
        if (((AvatarContentMsg) r11).getFromType() != 1) goto L24;
    L29:
        r5 = (AvatarContentMsg) r11;     // Catch: Throwable -> L116
        goto L18
    L24:
        if (((AvatarContentMsg) r11).getFromType() == 2) goto L29;
        if (((AvatarContentMsg) r11).getFromType() != 1) goto L81;
        if (((AvatarContentMsg) r11).getUid() != com.yy.appbase.account.b.n()) goto L81;
    L31:
        if ((r11 instanceof ChallengeStateMsg) == false) goto L38;
        if (p1.E(((ChallengeStateMsg) r11).getCardId()) == false) goto L36;
        monitor-exit(r0);
        return;
    L36:
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L116
        r7.add(r11);     // Catch: Throwable -> L116
        r7.addAll(this.e);     // Catch: Throwable -> L116
        this.e.clear();     // Catch: Throwable -> L116
        o(r7);     // Catch: Throwable -> L116
        goto L81
    L38:
        if ((r11 instanceof GameChallengeMsg) == true) goto L78;
        if ((r11 instanceof ChallengeResultMsg) == true) goto L78;
        if ((r11 instanceof ShareChannelMsg) == false) goto L73;
        b r8 = this.i;     // Catch: Throwable -> L116
        if (r8 == null) goto L47;
        String r9 = r8.a();     // Catch: Throwable -> L116
    L48:
        UserInfoKS r10 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: Throwable -> L116
        Intrinsics.checkNotNullExpressionValue(r10, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");     // Catch: Throwable -> L116
        if (r10 != null) goto L51;
    L53:
        String r18 = ((ShareChannelMsg) r11).getChannelId();     // Catch: Throwable -> L116
        if (r18 != null) goto L56;
    L59:
        boolean r19 = true;
    L60:
        if (r19 == false) goto L62;
        r5 = (ShareChannelMsg) r11;     // Catch: Throwable -> L116
        goto L18
    L62:
        JoinChannelState r20 = ((ShareChannelMsg) r11).getJoinChannelState();     // Catch: Throwable -> L116
        b r21 = this.i;     // Catch: Throwable -> L116
        if (r21 != null) goto L65;
    L67:
        boolean r22 = false;
    L68:
        if (r22 == false) goto L70;
        int r23 = 3;
    L71:
        r20.setState(r23);     // Catch: Throwable -> L116
        goto L81
    L70:
        r23 = 0;
        goto L71
    L65:
        if (r21.c(r18) != true) goto L67;
        r22 = true;
        goto L68
    L56:
        if (r18.length() == 0) goto L59;
        r19 = false;
        goto L60
    L51:
        if (com.yy.appbase.util.r.a(r10.region, r9) == false) goto L53;
        ((ShareChannelMsg) r11).setValid(false);     // Catch: Throwable -> L116
        goto L53
    L47:
        r9 = null;
        goto L48
    L73:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r11.getFlags(), 2) == false) goto L81;
        com.yy.base.logger.m.l("PublicScreenPresenter", "hide msg return!!!", new Object[0]);     // Catch: Throwable -> L116
        monitor-exit(r0);
        return;
    L78:
        if (this.k == 1) goto L81;
        r11.setValid(false);     // Catch: Throwable -> L116
        goto L81
    }

    public final void p(@Nullable List<BaseImMsg> r4) {
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L12;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        BaseImMsg r1 = (BaseImMsg) r5.next();
        if ((r1 instanceof GameLobbyMatchStateMsg) == false) goto L6;
        if (p1.G(((GameLobbyMatchStateMsg) r1).getTeamId()) == false) goto L6;
        r0.add(r1);
    L12:
        r0.addAll(this.d);
        this.d.clear();
        m(r0);
    }

    public final void q(@Nullable List<BaseImMsg> r4) {
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L12;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        BaseImMsg r1 = (BaseImMsg) r5.next();
        if ((r1 instanceof GameInviteCancelMsg) == false) goto L6;
        if (p1.G(((GameInviteCancelMsg) r1).getPkId()) == false) goto L6;
        r0.add(r1);
    L12:
        r0.addAll(this.c);
        this.c.clear();
        n(r0);
    }

    public final void r(@Nullable List<BaseImMsg> r4) {
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L12;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        BaseImMsg r1 = (BaseImMsg) r5.next();
        if ((r1 instanceof ChallengeStateMsg) == false) goto L6;
        if (p1.G(((ChallengeStateMsg) r1).getCardId()) == false) goto L6;
        r0.add(r1);
    L12:
        r0.addAll(this.e);
        this.e.clear();
        o(r0);
    }

    public final void t() {
        CopyOnWriteArrayList<BaseImMsg> r0 = this.a;
        monitor-enter(r0);
        this.b.clear();     // Catch: Throwable -> L7
        this.a.clear();     // Catch: Throwable -> L7
        com.yy.base.taskexecutor.u.Y(this.p);     // Catch: Throwable -> L7
        Unit r1 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void v(@Nullable BaseImMsg r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        CopyOnWriteArrayList<BaseImMsg> r0 = this.a;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L7:
        if (this.b.remove(r6) == true) goto L17;
        int r1 = this.a.indexOf(r6);     // Catch: Throwable -> L22
        if (r1 < 0) goto L19;
        this.a.remove(r6);     // Catch: Throwable -> L22
        if (com.yy.base.env.l.E() == false) goto L13;
        com.yy.base.logger.m.l("MsgInterceptor", "delete msg in showings " + r1, new Object[0]);     // Catch: Throwable -> L22
    L13:
        b r7 = this.i;     // Catch: Throwable -> L22
        if (r7 == null) goto L19;
        r7.f(r1);     // Catch: Throwable -> L22
    L19:
        Unit r8 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(r0);
        return;
    L17:
        if (com.yy.base.env.l.E() == false) goto L19;
        com.yy.base.logger.m.l("MsgInterceptor", "delete msg in pending", new Object[0]);     // Catch: Throwable -> L22
        goto L19
    }

    public final void w(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MSGID);
        if (p1.G(r2) == false) goto L6;
        G(new com.yy.hiyo.component.publicscreen.f(r2, this));
        return;
    }

    public final void z() {
        RecyclerView r0 = this.f;
        if (r0 == null) goto L5;
        r0.removeOnScrollListener(this.q);
    L5:
        this.f = null;
    }
}
