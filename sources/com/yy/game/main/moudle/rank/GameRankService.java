package com.yy.game.main.moudle.rank;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.game.service.q;
import com.yy.hiyo.proto.callback.k;
import com.yy.webservice.WebEnvSettings;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.chatroom.srv.gameplugin.GetHomeGameResultConfigReq;
import net.ihago.chatroom.srv.gameplugin.GetHomeGameResultConfigRes;
import net.ihago.chatroom.srv.gameplugin.GetUserGameResultReq;
import net.ihago.chatroom.srv.gameplugin.GetUserGameResultRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.relationchainrrec.RecGroup4GameFinishedReq;
import net.ihago.room.api.relationchainrrec.RecGroup4GameFinishedRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameRankService implements q {

    @NotNull
    public static final a b = null;

    @Nullable
    private com.yy.game.main.moudle.rank.b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetHomeGameResultConfigRes> {
        final /* synthetic */ GameRankService g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        b(GameRankService r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHomeGameResultConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.l("GameRankService", "fetchRankConfig fail code = " + r6, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHomeGameResultConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetHomeGameResultConfigRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L7;
            GameRankService r6 = this.g;
            String r8 = r4.rank_page_url;
            Intrinsics.checkNotNullExpressionValue(r8, "res.rank_page_url");
            List<String> r9 = r4.game_ids;
            Intrinsics.checkNotNullExpressionValue(r9, "res.game_ids");
            GameRankService.d(r6, new com.yy.game.main.moudle.rank.b(r8, r9));
            m.l("GameRankService", "fetchRankConfig success = " + GameRankService.b(this.g), new Object[0]);
            com.yy.appbase.callback.b<Boolean> r10 = this.h;
            if (r10 == null) goto L11;
            r10.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            m.l("GameRankService", "fetchRankConfig fail code = " + r5, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r11 = this.h;
            if (r11 == null) goto L13;
            r11.W8((int) r5, r7, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<List<GroupChatClassificationData>> {
        final /* synthetic */ Function1<Integer, Unit> a;
        final /* synthetic */ String b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Integer, Unit> r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<GroupChatClassificationData> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(0);
        }

        public void a(@NotNull List<GroupChatClassificationData> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "ext");
            Iterator<T> r7 = r5.iterator();
        L3:
            int r0 = 0;
            Integer r1 = null;
            if (r7.hasNext() == false) goto L11;
            Object r8 = r7.next();
            if (((GroupChatClassificationData) r8).getId() != 3) goto L8;
            boolean r2 = true;
        L9:
            if (r2 == false) goto L3;
        L12:
            GroupChatClassificationData r9 = (GroupChatClassificationData) r8;
            if (r9 == null) goto L26;
            List<GroupChatClassificationData> r10 = r9.getSubClassification();
            if (r10 == null) goto L26;
            String r11 = this.b;
            Iterator<T> r12 = r10.iterator();
        L18:
            if (r12.hasNext() == false) goto L22;
            Object r3 = r12.next();
            if (Intrinsics.c(r11, ((GroupChatClassificationData) r3).getGameId()) == false) goto L18;
        L23:
            GroupChatClassificationData r4 = (GroupChatClassificationData) r3;
            if (r4 == null) goto L26;
            r1 = Integer.valueOf(r4.getId());
            goto L26
        L22:
            r3 = null;
        L26:
            Function1<Integer, Unit> r13 = this.a;
            if (r1 == null) goto L29;
            r0 = r1.intValue();
        L29:
            r13.invoke(Integer.valueOf(r0));
            return;
        L8:
            r2 = false;
            goto L9
        L11:
            r8 = null;
            goto L12
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;
        final /* synthetic */ GameRankService b;

        d(com.yy.appbase.callback.b<String> r1, GameRankService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<String> r5 = this.a;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.appbase.callback.b<String> r4 = this.a;
            if (r4 == null) goto L6;
            com.yy.game.main.moudle.rank.b r5 = GameRankService.b(this.b);
            Intrinsics.e(r5);
            r4.O1(r5.b(), new Object[0]);
            return;
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ GameRankService a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.appbase.callback.b<Integer> d;

        e(GameRankService r1, long r2, String r4, com.yy.appbase.callback.b<Integer> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<Integer> r5 = this.d;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            this.a.ob(this.b, this.c, this.d);
        }
    }

    public static final class f extends k<GetUserGameResultRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Integer> g;

        f(com.yy.appbase.callback.b<Integer> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserGameResultRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.l("GameRankService", "getWinCount fail code = " + r6, new Object[0]);
            com.yy.appbase.callback.b<Integer> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserGameResultRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserGameResultRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L7;
            com.yy.appbase.callback.b<Integer> r6 = this.g;
            if (r6 == null) goto L11;
            r6.O1(Integer.valueOf((int) r4.win_count.longValue()), new Object[0]);
            return;
        L11:
            return;
        L7:
            m.l("GameRankService", "getWinCount fail code = " + r5, new Object[0]);
            com.yy.appbase.callback.b<Integer> r8 = this.g;
            if (r8 == null) goto L13;
            r8.W8((int) r5, r7, new Object[0]);
            return;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;
        final /* synthetic */ GameRankService b;
        final /* synthetic */ String c;

        g(com.yy.appbase.callback.b<Boolean> r1, GameRankService r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<Boolean> r5 = this.a;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.appbase.callback.b<Boolean> r4 = this.a;
            if (r4 == null) goto L6;
            com.yy.game.main.moudle.rank.b r5 = GameRankService.b(this.b);
            Intrinsics.e(r5);
            r4.O1(Boolean.valueOf(r.Y(r5.a(), this.c)), new Object[0]);
            return;
        }
    }

    public static final class h implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> c;

        h(String r1, String r2, com.yy.appbase.callback.b<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@NotNull String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, "baseUrl");
            Intrinsics.checkNotNullParameter(r5, "ext");
            StringBuilder r6 = new StringBuilder(r4);
            r6.append("?");
            r6.append(p1.p("cid=%s", new Object[]{this.a}));
            if (CommonExtensionsKt.k(this.b) == false) goto L5;
            r6.append(p1.p("&gid=%s", new Object[]{this.b}));
        L5:
            WebEnvSettings r0 = new WebEnvSettings();
            r0.url = r6.toString();
            r0.isFullScreen = true;
            r0.usePageTitle = false;
            r0.isShowBackBtn = false;
            r0.disablePullRefresh = true;
            c0 r7 = ServiceManagerProxy.d();
            if (r7 == null) goto L10;
            h0 r8 = (h0) r7.U(h0.class);
            if (r8 == null) goto L10;
            r8.loadUrl(r0);
        L10:
            com.yy.appbase.callback.b<Boolean> r9 = this.c;
            if (r9 == null) goto L14;
            r9.O1(Boolean.TRUE, new Object[0]);
            return;
        }
    }

    public static final class i extends k<RecGroup4GameFinishedRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<GroupInfo>> g;

        i(com.yy.appbase.callback.b<List<GroupInfo>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RecGroup4GameFinishedRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.l("GameRankService", "getRecGroup fail code = " + r6, new Object[0]);
            com.yy.appbase.callback.b<List<GroupInfo>> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RecGroup4GameFinishedRes) r1, r2, r4);
        }

        public void x(@NotNull RecGroup4GameFinishedRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L7;
            com.yy.appbase.callback.b<List<GroupInfo>> r6 = this.g;
            if (r6 == null) goto L11;
            r6.O1(r4.groups, new Object[0]);
            return;
        L11:
            return;
        L7:
            m.l("GameRankService", "getRecGroup fail code = " + r5, new Object[0]);
            com.yy.appbase.callback.b<List<GroupInfo>> r8 = this.g;
            if (r8 == null) goto L13;
            r8.W8((int) r5, r7, new Object[0]);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public GameRankService() {
    }

    public static final /* synthetic */ com.yy.game.main.moudle.rank.b b(GameRankService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(GameRankService r0, String r1, int r2, com.yy.appbase.callback.b r3) {
        r0.h(r1, r2, r3);
    }

    public static final /* synthetic */ void d(GameRankService r0, com.yy.game.main.moudle.rank.b r1) {
        r0.a = r1;
    }

    private final void e(com.yy.appbase.callback.b<Boolean> r4) {
        GetHomeGameResultConfigReq.Builder r0 = new GetHomeGameResultConfigReq.Builder();
        Boolean r1 = Boolean.TRUE;
        GetHomeGameResultConfigReq r2 = r0.get_config_game_ids(r1).get_rank_page_url(r1).build();
        com.yy.hiyo.proto.r.o().M(r2, new b(this, r4));
    }

    private final void h(String r4, int r5, com.yy.appbase.callback.b<List<GroupInfo>> r6) {
        Page r0 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        RecGroup4GameFinishedReq r7 = new RecGroup4GameFinishedReq.Builder().first_type(3).second_type(Integer.valueOf(r5)).game_id(r4).return_has_joined_group(Boolean.TRUE).page(r0).build();
        com.yy.hiyo.proto.r.o().M(r7, new i(r6));
    }

    @Override // com.yy.hiyo.game.service.q
    public void R7(@Nullable String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        if (r4 == null) goto L13;
        r4.W8(-1, "gid is empty", new Object[0]);
        return;
    L13:
        return;
    L7:
        com.yy.game.main.moudle.rank.b r0 = this.a;
        if (r0 == null) goto L11;
        if (r4 == null) goto L14;
        Intrinsics.e(r0);
        r4.O1(Boolean.valueOf(r.Y(r0.a(), r3)), new Object[0]);
        return;
    L14:
        return;
    L11:
        e(new g(r4, this, r3));
    }

    @Override // com.yy.hiyo.game.service.q
    public void Sa(@NotNull String r3, @NotNull Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        ((l) ServiceManagerProxy.getService(l.class)).U8(new c(r4, r3));
    }

    @Override // com.yy.hiyo.game.service.q
    public void ej(@NotNull String r2, @Nullable String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        f(new h(r2, r3, r4));
    }

    public void f(@Nullable com.yy.appbase.callback.b<String> r3) {
        com.yy.game.main.moudle.rank.b r0 = this.a;
        if (r0 == null) goto L6;
        if (r3 == null) goto L8;
        Intrinsics.e(r0);
        r3.O1(r0.b(), new Object[0]);
        return;
    L8:
        return;
    L6:
        e(new d(r3, this));
    }

    @Override // com.yy.hiyo.game.service.q
    public void ob(long r4, @NotNull String r6, @Nullable com.yy.appbase.callback.b<Integer> r7) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        GetUserGameResultReq r0 = new GetUserGameResultReq.Builder().uid(Long.valueOf(r4)).game_id(r6).build();
        m.l("GameRankService", "reqWinCount uid = " + r4 + ", gid = " + r6, new Object[0]);
        com.yy.hiyo.proto.r.o().M(r0, new f(r7));
    }

    @Override // com.yy.hiyo.game.service.q
    public void wG(@NotNull final String r2, @Nullable final com.yy.appbase.callback.b<List<GroupInfo>> r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Sa(r2, new GameRankService$getRecGroup$1(this, r2, r3));
    }

    @Override // com.yy.hiyo.game.service.q
    public void zi(long r8, @NotNull String r10, @Nullable com.yy.appbase.callback.b<Integer> r11) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        R7(r10, new e(this, r8, r10, r11));
    }
}
