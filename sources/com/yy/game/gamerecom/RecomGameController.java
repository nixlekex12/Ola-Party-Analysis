package com.yy.game.gamerecom;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.k;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.game.gamerecom.ui.exitad.GameAdExitRecommendDialog;
import com.yy.game.gamerecom.ui.exitad.GameAdRecommendManager;
import com.yy.game.gamerecom.ui.v2.i;
import com.yy.game.gamerecom.ui.v2.n;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.wight.h;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class RecomGameController extends k {

    @NotNull
    public static final a r = null;

    @NotNull
    private final RecomGameApi a;

    @Nullable
    private com.yy.game.gamerecom.bean.d b;
    private long c;
    private boolean d;

    @NotNull
    private String f;

    @NotNull
    private final List<com.yy.game.gamerecom.bean.a> g;

    @Nullable
    private b h;

    @Nullable
    private com.yy.game.gamerecom.bean.d.a i;

    @Nullable
    private i j;

    @Nullable
    private GameInfo k;
    private boolean l;

    @Nullable
    private List<com.yy.game.gamerecom.bean.c> m;

    @NotNull
    private final j n;

    @NotNull
    private final e o;

    @NotNull
    private final f p;

    @NotNull
    private final com.yy.hiyo.game.service.protocol.a q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull List<? extends com.yy.game.gamerecom.bean.a> r1);
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.game.gamerecom.bean.d> {
        final /* synthetic */ RecomGameController a;

        c(RecomGameController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.game.gamerecom.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d("RecomGameController", "getRecomGameConfig fail, code:" + r3 + ", msg:" + r4 + ", ext:" + r5, new Object[0]);
            RecomGameController.SO(this.a, null);
        }

        public void a(@Nullable com.yy.game.gamerecom.bean.d r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            RecomGameController.SO(this.a, r3);
            RecomGameController.RO(this.a, SystemClock.elapsedRealtime());
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ RecomGameController a;
        final /* synthetic */ List b;

        public d(RecomGameController r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecomGameApi r0 = RecomGameController.GO(this.a);
            List<String> r1 = this.b;
            final RecomGameController r3 = this.a;
            r0.d(r1, new RecomGameController$isShowD1ChannelDialog$1$1(r3));
        }
    }

    public static final class e implements com.yy.game.gamerecom.a {
        final /* synthetic */ RecomGameController a;

        e(RecomGameController r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamerecom.a
        public void a(@NotNull com.yy.game.gamerecom.bean.b r10, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r10, "channelInfo");
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.FROM);
            m.l("RecomGameController", "onClickChannel channelInfo:" + r10, new Object[0]);
            com.yy.game.gamerecom.e.a.i(r11, "", "0", "", r10.a());
        }

        @Override // com.yy.game.gamerecom.a
        public void c(@NotNull GameInfo r8, boolean r9, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r8, "gInfo");
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.FROM);
            m.l("RecomGameController", "onClickGame gInfo:" + r8 + ", gameValid:" + r9, new Object[0]);
            RecomGameController.JO(this.a, r8);
            RecomGameController.KO(this.a, r9);
            com.yy.game.gamerecom.e.a r1 = com.yy.game.gamerecom.e.a;
            String r3 = r8.gid;
            Intrinsics.checkNotNullExpressionValue(r3, "gInfo.gid");
            String r4 = String.valueOf(r1.d(r8.gid, RecomGameController.FO(this.a)));
            if (r9 == false) goto L5;
            String r11 = "1";
        L6:
            r1.i(r10, r3, r4, r11, "");
            return;
        L5:
            r11 = "2";
            goto L6
        }
    }

    public static final class f implements h {
        final /* synthetic */ RecomGameController a;

        public static final class a implements com.yy.game.gamerecom.ui.exitad.j {
            final /* synthetic */ RecomGameController a;

            a(RecomGameController r1) {
                this.a = r1;
            }

            @Override // com.yy.game.gamerecom.a
            public void a(@NotNull com.yy.game.gamerecom.bean.b r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "channelInfo");
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
            }

            @Override // com.yy.game.gamerecom.ui.exitad.j
            public void b(@NotNull String r2, @Nullable Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r3) {
                Intrinsics.checkNotNullParameter(r2, "gid");
                RecomGameController.xO(this.a).h(r2, r3);
            }

            @Override // com.yy.game.gamerecom.a
            public void c(@NotNull GameInfo r2, boolean r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r2, "gInfo");
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
                RecomGameController.JO(this.a, r2);
                RecomGameController.KO(this.a, r3);
            }
        }

        public static final class b implements com.yy.game.gamerecom.a {
            final /* synthetic */ RecomGameController a;

            b(RecomGameController r1) {
                this.a = r1;
            }

            @Override // com.yy.game.gamerecom.a
            public void a(@NotNull com.yy.game.gamerecom.bean.b r10, @NotNull String r11) {
                Intrinsics.checkNotNullParameter(r10, "channelInfo");
                Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.FROM);
                m.l("RecomGameController", "onClickChannel channelInfo:" + r10, new Object[0]);
                com.yy.game.gamerecom.e.a.i(r11, "", "0", "", r10.a());
            }

            @Override // com.yy.game.gamerecom.a
            public void c(@NotNull GameInfo r8, boolean r9, @NotNull String r10) {
                Intrinsics.checkNotNullParameter(r8, "gInfo");
                Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.FROM);
                m.l("RecomGameController", "onClickGame gInfo:" + r8 + ", gameValid:" + r9, new Object[0]);
                RecomGameController.JO(this.a, r8);
                RecomGameController.KO(this.a, r9);
                com.yy.game.gamerecom.e.a r1 = com.yy.game.gamerecom.e.a;
                String r3 = r8.gid;
                Intrinsics.checkNotNullExpressionValue(r3, "gInfo.gid");
                String r4 = String.valueOf(r1.d(r8.gid, RecomGameController.FO(this.a)));
                if (r9 == false) goto L5;
                String r11 = "1";
            L6:
                r1.i(r10, r3, r4, r11, "");
                if (GameInfo.isSupportRoomGame(r8) == false) goto L10;
                Message r12 = new Message();
                r12.what = com.yy.appbase.a.g.n;
                r12.obj = r8;
                Bundle r13 = new Bundle();
                RecomGameController r14 = this.a;
                r13.putString("in_ddl_source", InnerDLSource.GAME.getValue());
                r13.putString("dl_param_1", RecomGameController.BO(r14));
                r12.setData(r13);
                v.r().v(r12);
                return;
            L10:
                return;
            L5:
                r11 = "2";
                goto L6
            }
        }

        f(RecomGameController r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.yy.game.gamerecom.RecomGameController$b] */
        /* JADX WARN: Type inference failed for: r2v2 */
        @Override // com.yy.hiyo.game.framework.wight.h
        @Nullable
        public com.yy.framework.core.ui.dialog.frame.f a(@NotNull com.yy.hiyo.game.service.bean.j r10, @Nullable IGameDialogCallback r11) {
            Intrinsics.checkNotNullParameter(r10, "context");
            ?? r2 = 0;
            if ((!RecomGameController.xO(this.a).f().isEmpty()) == false) goto L5;
            com.yy.framework.core.ui.dialog.frame.f r0 = new GameAdExitRecommendDialog(r10, r11, RecomGameController.xO(this.a).f(), new a(this.a), r10.getGameInfo().gid);
        L19:
            RecomGameController r12 = this.a;
            if ((r0 instanceof b) == false) goto L22;
            r2 = r0;
        L22:
            RecomGameController.LO(r12, r2);
            return r0;
        L5:
            List r13 = RecomGameController.CO(this.a);
            if (r13 != null) goto L8;
        L11:
            boolean r14 = true;
        L13:
            if (r14 == true) goto L16;
            com.yy.game.gamerecom.e.a r15 = com.yy.game.gamerecom.e.a;
            r15.k("2", r15.f(RecomGameController.CO(this.a)));
            com.yy.appbase.account.a.a().putInt("KEY_D1_DIALOG_SHOW_TIME", com.yy.appbase.account.a.a().getInt("KEY_D1_DIALOG_SHOW_TIME", 0) + 1);
            List r16 = RecomGameController.CO(this.a);
            Intrinsics.e(r16);
            r0 = new com.yy.game.gamerecom.ui.v2.e(r11, r16, new b(this.a), RecomGameController.BO(this.a));
            goto L19
        L16:
            if ((!RecomGameController.FO(this.a).isEmpty()) == false) goto L18;
            com.yy.game.gamerecom.e.a.j("2", RecomGameController.vO(this.a));
            r0 = new n(r11, RecomGameController.FO(this.a), RecomGameController.yO(this.a), RecomGameController.BO(this.a));
            goto L19
        L18:
            r0 = null;
            goto L19
        L8:
            if (r13.isEmpty() == true) goto L11;
            r14 = false;
            goto L13
        }
    }

    static {
        r = new a(null);
    }

    public RecomGameController(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.a = new RecomGameApi();
        this.f = "";
        this.g = new ArrayList();
        this.n = kotlin.k.b(RecomGameController$gameAdRecommendManager$2.INSTANCE);
        this.o = new e(this);
        this.p = new f(this);
        this.q = new RecomGameController$mGameLifeCycle$1(this);
    }

    public static final /* synthetic */ boolean AO(RecomGameController r0) {
        return r0.d;
    }

    public static final /* synthetic */ String BO(RecomGameController r0) {
        return r0.f;
    }

    public static final /* synthetic */ List CO(RecomGameController r0) {
        return r0.m;
    }

    public static final /* synthetic */ f DO(RecomGameController r0) {
        return r0.p;
    }

    public static final /* synthetic */ i EO(RecomGameController r0) {
        return r0.j;
    }

    public static final /* synthetic */ List FO(RecomGameController r0) {
        return r0.g;
    }

    public static final /* synthetic */ RecomGameApi GO(RecomGameController r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.game.gamerecom.bean.d HO(RecomGameController r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean IO(RecomGameController r0, GameInfo r1) {
        return r0.VO(r1);
    }

    public static final /* synthetic */ void JO(RecomGameController r0, GameInfo r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void KO(RecomGameController r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void LO(RecomGameController r0, b r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void MO(RecomGameController r0, com.yy.game.gamerecom.bean.d.a r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void NO(RecomGameController r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void OO(RecomGameController r0, String r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void PO(RecomGameController r0, List r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void QO(RecomGameController r0, i r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void RO(RecomGameController r0, long r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void SO(RecomGameController r0, com.yy.game.gamerecom.bean.d r1) {
        r0.b = r1;
    }

    private final GameAdRecommendManager TO() {
        return (GameAdRecommendManager) this.n.getValue();
    }

    private final void UO() {
        if (com.yy.base.env.a.e() == false) goto L7;
        m.w("RecomGameController", "getRecomGameConfig isOla", new Object[0]);
        return;
    L7:
        if (com.yy.appbase.account.b.n() <= 0) goto L17;
        boolean r0 = r.o().v();
        m.l("RecomGameController", "start getRecomGameConfig connected:" + r0, new Object[0]);
        if (r0 == true) goto L12;
        return;
    L12:
        if (this.c > 0) goto L14;
    L16:
        this.a.i(new c(this));
        return;
    L14:
        if ((SystemClock.elapsedRealtime() - this.c) >= 5000) goto L16;
        return;
    L17:
        this.b = null;
    }

    private final boolean VO(GameInfo r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (((r7.isPkGame() | r7.isWebIndineGame()) | r7.isIndineGame()) == true) goto L8;
    L28:
        return false;
    L8:
        if ((com.yy.hiyo.game.framework.utils.b.a() - com.yy.appbase.account.b.l()) >= 172800000) goto L10;
        return false;
    L10:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r1 instanceof h5) == false) goto L13;
        h5 r2 = (h5) r1;
    L14:
        if (r2 == null) goto L28;
        h5.m r3 = r2.a();
        if (r3 == null) goto L28;
        h5.g r4 = r3.f();
        if (r4 == null) goto L28;
        List r5 = kotlin.collections.r.X0(r4.a());
        r5.remove(r7.gid);
        if (r5.size() >= 2) goto L24;
        return false;
    L24:
        if (com.yy.appbase.account.a.a().getInt("KEY_D1_DIALOG_SHOW_TIME", 0) < r4.b()) goto L26;
        return false;
    L26:
        u.T(new d(this, r5), 0, com.yy.weight.extensions.a.C2724a.b.a());
        return true;
    L13:
        r2 = null;
        goto L14
    }

    public static final /* synthetic */ GameInfo tO(RecomGameController r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean uO(RecomGameController r0) {
        return r0.l;
    }

    public static final /* synthetic */ String vO(RecomGameController r0) {
        return r0.x();
    }

    public static final /* synthetic */ b wO(RecomGameController r0) {
        return r0.h;
    }

    private final String x() {
        Iterator<T> r0 = this.g.iterator();
    L3:
        com.yy.game.gamerecom.bean.b r2 = null;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if ((((com.yy.game.gamerecom.bean.a) r1) instanceof com.yy.game.gamerecom.bean.b) == false) goto L3;
    L10:
        if ((r1 instanceof com.yy.game.gamerecom.bean.b) == false) goto L12;
        r2 = (com.yy.game.gamerecom.bean.b) r1;
    L12:
        if (r2 == null) goto L15;
        String r3 = r2.a();
        if (r3 == null) goto L15;
        return r3;
    L15:
        return "";
    L8:
        r1 = null;
        goto L10
    }

    public static final /* synthetic */ GameAdRecommendManager xO(RecomGameController r0) {
        return r0.TO();
    }

    public static final /* synthetic */ e yO(RecomGameController r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.game.gamerecom.bean.d.a zO(RecomGameController r0) {
        return r0.i;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.a);
    L6:
        int r0 = com.yy.framework.core.e.h;
        if (r4 != null) goto L10;
    L13:
        int r1 = com.yy.framework.core.e.s;
        if (r4 != null) goto L17;
    L19:
        int r2 = a0.D;
        if (r4 != null) goto L23;
        return;
    L23:
        if (r4.intValue() != r2) goto L26;
    L12:
        UO();
        return;
    L26:
        return;
    L17:
        if (r4.intValue() != r1) goto L19;
    L10:
        if (r4.intValue() != r0) goto L13;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.q);
        goto L12
    L5:
        r4 = null;
        goto L6
    }
}
