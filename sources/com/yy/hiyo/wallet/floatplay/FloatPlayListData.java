package com.yy.hiyo.wallet.floatplay;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.StartPlayResultCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FloatPlayListData implements u {

    @NotNull
    public static final a f = null;

    @Nullable
    private List<ActivityAction> a;

    @Nullable
    private List<GameInfo> b;

    @NotNull
    private final j c;

    @NotNull
    private final t d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FloatPlayType.values().length];
            r0[FloatPlayType.Web.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FloatPlayType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FloatPlayType.GAME_WINDOW.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.wallet.floatplay.a.InterfaceC2475a {
        final /* synthetic */ FloatPlayListData a;

        c(FloatPlayListData r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.floatplay.a.InterfaceC2475a
        public void a(@NotNull com.yy.hiyo.wallet.floatplay.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            FloatPlayListData.e(this.a, r2);
        }
    }

    public static final class d implements IRoomGameListCallback {
        final /* synthetic */ FloatPlayListData a;
        final /* synthetic */ i b;

        d(FloatPlayListData r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r2) {
            FloatPlayListData.d(this.a, this.b.getFloatGameInfoList());
        }
    }

    static {
        f = new a(null);
    }

    public FloatPlayListData() {
        this.c = k.b(FloatPlayListData$taskMap$2.INSTANCE);
        t r0 = new com.yy.hiyo.wallet.floatplay.d(this);
        this.d = r0;
        ((i) ServiceManagerProxy.getService(i.class)).addGameInfoListener(this, true);
        z.i().p(com.yy.framework.core.e.q, r0);
    }

    public static /* synthetic */ void a(FloatPlayListData r0, com.yy.base.callback.a r1, ActivityActionList r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void b(FloatPlayListData r0, ActivityActionList r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void c(FloatPlayListData r0, y r1) {
        v(r0, r1);
    }

    public static final /* synthetic */ void d(FloatPlayListData r0, List r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void e(FloatPlayListData r0, com.yy.hiyo.wallet.floatplay.a r1) {
        r0.x(r1);
    }

    private final void f(com.yy.hiyo.wallet.base.floatplay.e r5, g r6) {
        if (u().get(r5.j()) == null) goto L5;
        m.d("FloatPlayPlayList", "addTask 已经有一个在等待", new Object[0]);
        r6.a(StartPlayResultCode.DUPLICATION, null);
        return;
    L5:
        com.yy.hiyo.wallet.floatplay.a r0 = new com.yy.hiyo.wallet.floatplay.a(r5, r6, new c(this));
        m.l("FloatPlayPlayList", "addTask param: " + r5, new Object[0]);
        u().put(r5.j(), r0);
        com.yy.base.taskexecutor.u.X(r0, 10000);
    }

    private final void g(List<? extends ActivityAction> r4) {
        m.l("FloatPlayPlayList", "addToActList size: %d", new Object[]{Integer.valueOf(r.t(r4))});
        if (this.a != null) goto L5;
        this.a = new ArrayList();
    L5:
        List<ActivityAction> r0 = this.a;
        Intrinsics.e(r0);
        r0.clear();
        if (r.f(r4) == true) goto L8;
        List<ActivityAction> r1 = this.a;
        Intrinsics.e(r1);
        Intrinsics.e(r4);
        r1.addAll(r4);
    L8:
        i(FloatPlayType.Web);
    }

    private final void h(List<? extends GameInfo> r4) {
        m.l("FloatPlayPlayList", "addToGameList size: %d", new Object[]{Integer.valueOf(r.t(r4))});
        if (this.b != null) goto L5;
        this.b = new ArrayList();
    L5:
        List<GameInfo> r0 = this.b;
        Intrinsics.e(r0);
        r0.clear();
        if (r.f(r4) == true) goto L8;
        List<GameInfo> r1 = this.b;
        Intrinsics.e(r1);
        Intrinsics.e(r4);
        r1.addAll(r4);
    L8:
        i(FloatPlayType.GAME);
        i(FloatPlayType.GAME_WINDOW);
    }

    private final void i(FloatPlayType r6) {
        if (r.g(u()) == false) goto L5;
        return;
    L5:
        Collection<com.yy.hiyo.wallet.floatplay.a> r0 = u().values();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L6:
        boolean r3 = false;
        if (r2.hasNext() == false) goto L13;
        Object r4 = r2.next();
        if (r6 != ((com.yy.hiyo.wallet.floatplay.a) r4).b().o()) goto L11;
        r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1.add(r4);
        goto L6
    L13:
        u().values().removeAll(kotlin.collections.r.Z0(r1));
        Iterator r7 = r1.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        com.yy.hiyo.wallet.floatplay.a r5 = (com.yy.hiyo.wallet.floatplay.a) r7.next();
        com.yy.base.taskexecutor.u.Y(r5);
        s(r5.b(), r5.a(), false);
        goto L15
    }

    private final com.yy.hiyo.wallet.base.floatplay.a j(com.yy.hiyo.wallet.base.floatplay.e r11, ActivityAction r12) {
        float r0 = r12.windowScale;
        if (r0 != 0.0f) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
        String r2 = String.valueOf(r0);
    L9:
        FloatPlayType r3 = FloatPlayType.Web;
        String r4 = r11.j();
        String r5 = r12.iconUrl;
        Intrinsics.checkNotNullExpressionValue(r5, "actInfo.iconUrl");
        String r6 = r12.title;
        Intrinsics.checkNotNullExpressionValue(r6, "actInfo.title");
        String r7 = r11.k();
        String r8 = r12.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r8, "actInfo.linkUrl");
        com.yy.hiyo.wallet.base.floatplay.a r9 = new com.yy.hiyo.wallet.base.floatplay.a(r3, r4, r5, r6, r7, r8, r2, r11.m());
        r9.r(r11.h());
        r9.t(r11.p());
        r9.o(r11.a());
        r9.s(r11.i());
        return r9;
    L8:
        r2 = "";
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    private final com.yy.hiyo.wallet.base.floatplay.a k(com.yy.hiyo.wallet.base.floatplay.e r11, GameInfo r12) {
        FloatPlayType r1 = r11.o();
        String r2 = r11.j();
        String r3 = r12.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r3, "gameInfo.iconUrl");
        String r4 = r12.getGname();
        Intrinsics.checkNotNullExpressionValue(r4, "gameInfo.gname");
        String r5 = r11.k();
        String r6 = r12.gid;
        Intrinsics.checkNotNullExpressionValue(r6, "gameInfo.gid");
        com.yy.hiyo.wallet.base.floatplay.a r9 = new com.yy.hiyo.wallet.base.floatplay.a(r1, r2, r3, r4, r5, r6, r12.popupsProportion(), r11.m());
        r9.r(r11.h());
        r9.s(r11.i());
        r9.t(r11.p());
        r9.o(r11.a());
        r9.u(r11.n());
        r9.q(r11.b());
        if (r9.b() != null) goto L5;
        r9.p(new LinkedHashMap());
    L5:
        r9.b().put("first_ent_type", Integer.valueOf(r11.e()));
        r9.b().put("second_ent_type", Integer.valueOf(r11.f()));
        r9.b().put("third_ent_type", Integer.valueOf(r11.g()));
        r9.b().put("comment_field", r11.c());
        r9.b().put("game_ent_deep_uri", r11.d());
        return r9;
    }

    private final void l(com.yy.hiyo.wallet.base.floatplay.e r5, g r6, boolean r7) {
        List<ActivityAction> r0 = this.a;
        if (r0 != null) goto L7;
        if (r7 == false) goto L6;
        f(r5, r6);
    L6:
        p(r5.l());
        return;
    L7:
        Intrinsics.e(r0);
        Iterator<T> r8 = r0.iterator();
    L9:
        if (r8.hasNext() == false) goto L13;
        Object r1 = r8.next();
        if (Intrinsics.c(r5.j(), String.valueOf(((ActivityAction) r1).originType)) == false) goto L9;
    L14:
        ActivityAction r2 = (ActivityAction) r1;
        if (r2 == null) goto L17;
        r6.a(StartPlayResultCode.SUCCESS, j(r5, r2));
        return;
    L17:
        r6.a(StartPlayResultCode.NO_PLAY_DATA, null);
        return;
    L13:
        r1 = null;
        goto L14
    }

    private final void m(com.yy.hiyo.wallet.base.floatplay.e r5, g r6, boolean r7) {
        if (r.f(this.b) == false) goto L7;
        if (r7 == false) goto L6;
        f(r5, r6);
    L6:
        r();
        return;
    L7:
        List<GameInfo> r8 = this.b;
        Intrinsics.e(r8);
        Iterator<T> r9 = r8.iterator();
    L9:
        if (r9.hasNext() == false) goto L13;
        Object r0 = r9.next();
        if (Intrinsics.c(r5.j(), ((GameInfo) r0).gid) == false) goto L9;
    L14:
        GameInfo r1 = (GameInfo) r0;
        if (r1 == null) goto L17;
        r6.a(StartPlayResultCode.SUCCESS, k(r5, r1));
        return;
    L17:
        r6.a(StartPlayResultCode.NO_PLAY_DATA, null);
        return;
    L13:
        r0 = null;
        goto L14
    }

    private static final void o(FloatPlayListData r1, com.yy.base.callback.a r2, ActivityActionList r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3 == null) goto L5;
        List<ActivityAction> r4 = r3.list;
    L6:
        r1.g(r4);
        if (r2 == null) goto L10;
        r2.onResponse(r1.a);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final void p(int r3) {
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).jF(r3, new com.yy.hiyo.wallet.floatplay.c(this));
    }

    private static final void q(FloatPlayListData r1, ActivityActionList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L5;
        List<ActivityAction> r3 = r2.list;
    L6:
        r1.g(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void r() {
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        if (r0.hasLoadInRoomGameList() == false) goto L5;
        h(r0.getFloatGameInfoList());
        return;
    L5:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new d(this, r0));
    }

    public static /* synthetic */ void t(FloatPlayListData r0, com.yy.hiyo.wallet.base.floatplay.e r1, g r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = true;
    L5:
        r0.s(r1, r2, r3);
    }

    private final Map<String, com.yy.hiyo.wallet.floatplay.a> u() {
        return (Map) this.c.getValue();
    }

    private static final void v(FloatPlayListData r1, y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.a);
    L6:
        int r0 = com.yy.framework.core.e.q;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.intValue() != r0) goto L13;
        r1.w();
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void w() {
        m.l("FloatPlayPlayList", "onLogin", new Object[0]);
        this.a = null;
        this.b = null;
    }

    private final void x(com.yy.hiyo.wallet.floatplay.a r3) {
        u().values().remove(r3);
        r3.a().a(StartPlayResultCode.TIMEOUT, null);
    }

    @Override // com.yy.hiyo.game.service.callback.u
    public void j2(@Nullable GameInfoSource r3, @Nullable List<GameInfo> r4) {
        if (r3 != GameInfoSource.FLOAT_PLAY) goto L21;
        boolean r5 = true;
        if (r4 == null) goto L7;
        boolean r0 = r4.isEmpty();
    L9:
        if (r0 == true) goto L17;
        List<GameInfo> r1 = this.b;
        if (r1 == null) goto L13;
        boolean r2 = !r1.isEmpty();
    L14:
        if (r2 == true) goto L17;
        r5 = false;
        goto L17
    L13:
        r2 = false;
    L17:
        h(r4);
        if (r5 == false) goto L22;
        this.b = null;
        return;
    L22:
        return;
    L7:
        r0 = true;
        goto L9
    }

    public final void n(int r2, boolean r3, @Nullable final com.yy.base.callback.a<List<ActivityAction>> r4) {
        if (r3 == false) goto L4;
    L7:
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).jF(r2, new com.yy.hiyo.wallet.floatplay.b(this, r4));
        return;
    L4:
        if (r.f(this.a) == true) goto L7;
        if (r4 == null) goto L9;
        r4.onResponse(this.a);
        return;
    }

    public final void s(@NotNull com.yy.hiyo.wallet.base.floatplay.e r6, @NotNull g r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("FloatPlayPlayList", "getCreateParam addTask: " + r8 + ", param: " + r6, new Object[0]);
        int r0 = b.a[r6.o().ordinal()];
        if (r0 != 1) goto L5;
        l(r6, r7, r8);
        return;
    L5:
        if (r0 != 2) goto L7;
    L9:
        m(r6, r7, r8);
        return;
    L7:
        if (r0 == 3) goto L9;
        m.d("FloatPlayPlayList", "getCreateParam unknown type: %s", new Object[]{r6.o()});
        r7.a(StartPlayResultCode.UNKNOWN_TYPE, null);
    }
}
