package com.yy.game.main.moudle.source;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.unifyconfig.config.w;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameSourceController extends com.yy.framework.core.k implements q {

    @NotNull
    private final String a;
    private final double b;

    @NotNull
    private SourceFilterType c;
    private boolean d;

    @Nullable
    private GameSourceWindow f;

    @Nullable
    private List<GameSourceInfo> g;

    @NotNull
    private String h;

    @NotNull
    private String i;
    private boolean j;

    @NotNull
    private final kotlin.j k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SourceFilterType.values().length];
            r0[SourceFilterType.SIZE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SourceFilterType.PLAY_COUNT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SourceFilterType.LAST_PLAY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements com.yy.appbase.service.callback.n {
        final /* synthetic */ GameSourceController a;

        b(GameSourceController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.n
        public void b(@Nullable List<GameHistoryBean> r1, int r2) {
            if (r1 == null) goto L5;
            GameSourceController.CO(this.a, r1);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.logger.m.c(GameSourceController.AO(this.a), "fetchGameHistory ", r3, new Object[0]);
        }
    }

    public static final class c implements x {
        final /* synthetic */ GameSourceInfo a;
        final /* synthetic */ GameSourceController b;

        c(GameSourceInfo r1, GameSourceController r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "delete_confirm").p("gid", this.a.getGid()).p("sort_size", "" + (GameVersion.a.G() / GameSourceController.zO(this.b))));
            GameSourceController.yO(this.b, this.a.getGid());
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    @SourceDebugExtension
    public static final class d implements h0 {
        final /* synthetic */ GameSourceInfo a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ GameSourceController c;

        d(GameSourceInfo r1, GameInfo r2, GameSourceController r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(GameSourceInfo r0) {
            b(r0);
        }

        private static final void b(GameSourceInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "$info");
            Message r0 = Message.obtain();
            r0.obj = r3.getGid();
            Bundle r4 = new Bundle();
            r4.putString("firstEntType", "" + FirstEntType.GAME_DOWNLOAD_STORAGE.getValue());
            r0.setData(r4);
            com.yy.hiyo.gamelist.base.service.a r5 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
            if (r5 == null) goto L6;
            Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.MessageBody.MSG);
            r5.vL(r0);
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "enter_confirm").p("gid", this.a.getGid()));
            if (Intrinsics.c(this.b.gid, ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) == false) goto L6;
            GameSourceController.BO(this.c);
            return;
        L6:
            if (this.b.is3DParty() == false) goto L8;
            GameSourceController r0 = this.c;
            String r1 = this.b.gid;
            Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
            GameSourceController.xO(r0, r1);
            return;
        L8:
            final GameSourceInfo r2 = this.a;
            u.X(new g(r2), 500);
        }
    }

    public static final class e implements Comparator<GameSourceInfo> {
        final /* synthetic */ boolean a;
        final /* synthetic */ SourceFilterType b;
        final /* synthetic */ GameSourceController c;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[SourceFilterType.values().length];
                r0[SourceFilterType.SIZE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[SourceFilterType.LAST_PLAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[SourceFilterType.PLAY_COUNT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        e(boolean r1, SourceFilterType r2, GameSourceController r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public int a(@Nullable GameSourceInfo r4, @Nullable GameSourceInfo r5) {
            if (Intrinsics.c(r4, r5) == false) goto L7;
            return 0;
        L7:
            if (r4 == null) goto L9;
            if (r5 == null) goto L15;
            int r0 = a.a[this.b.ordinal()];
            if (r0 == 1) goto L31;
            if (r0 == 2) goto L29;
            if (r0 != 3) goto L27;
            return GameSourceController.wO(this.c, r4.getPlayCount() - r5.getPlayCount(), this.a);
        L27:
            throw new NoWhenBranchMatchedException();
        L29:
            return GameSourceController.wO(this.c, r4.getPlayStamp() - r5.getPlayStamp(), this.a);
        L31:
            return GameSourceController.vO(this.c, r4.getFileSize() - r5.getFileSize(), this.a);
        L15:
            if (this.a == false) goto L33;
            return 1;
        L33:
            return -1;
        L9:
            if (this.a == true) goto L32;
            return 1;
        L32:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(GameSourceInfo r1, GameSourceInfo r2) {
            return a(r1, r2);
        }
    }

    public GameSourceController(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.a = "GameSourceController";
        this.b = 1048576.0d;
        this.c = SourceFilterType.SIZE;
        this.d = true;
        this.h = "";
        this.i = "";
        this.k = kotlin.k.b(GameSourceController$soloShowService$2.INSTANCE);
    }

    public static final /* synthetic */ String AO(GameSourceController r0) {
        return r0.a;
    }

    public static final /* synthetic */ void BO(GameSourceController r0) {
        r0.NO();
    }

    public static final /* synthetic */ void CO(GameSourceController r0, List r1) {
        r0.SO(r1);
    }

    private final int DO(double r6, boolean r8) {
        if (r6 <= 0.0d) goto L8;
        if (r8 == true) goto L15;
    L6:
        return 1;
    L15:
        return -1;
    L8:
        if (r6 >= 0.0d) goto L11;
        if (r8 == true) goto L6;
        return -1;
    L11:
        return 0;
    }

    private final int EO(long r6, boolean r8) {
        if (r6 <= 0) goto L7;
        if (r8 == true) goto L14;
    L6:
        return 1;
    L14:
        return -1;
    L7:
        if (r6 >= 0) goto L10;
        if (r8 == true) goto L6;
        return -1;
    L10:
        return 0;
    }

    private final void FO(String r4) {
        String r5 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).dq(r4);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.M0;
        Bundle r1 = new Bundle();
        r1.putString("gid", r5);
        r0.setData(r1);
        v.r().v(r0);
    }

    private final void GO(final String r4) {
        ToastUtils.m(com.yy.base.g.b, R.string.tips_source_delete_game, 0);
        u.q(new com.yy.game.main.moudle.source.e(r4, this));
        MO(r4);
    }

    private static final void HO(String r7, final GameSourceController r8) {
        Intrinsics.checkNotNullParameter(r7, "$gid");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        GameVersion.y(GameVersion.a, r7, false, false, 6, null);
        u.W(new f(r8));
    }

    private static final void IO(GameSourceController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ToastUtils.m(com.yy.base.g.b, R.string.tips_source_delete_game_finish, 0);
        r3.JO();
        GameSourceWindow r4 = r3.f;
        if (r4 == null) goto L6;
        GameSourceWindow.hd(r4, null, 1, null);
        return;
    }

    private final void JO() {
        List<com.yy.hiyo.game.framework.download.version.g> r0 = GameVersion.a.B();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        com.yy.hiyo.game.framework.download.version.g r3 = (com.yy.hiyo.game.framework.download.version.g) r2.next();
        GameInfo r4 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3.e());
        if (r4 != null) goto L8;
        com.yy.base.logger.m.d(this.a, "game info is null gid: %s", new Object[]{r3.e()});
    L8:
        if (r4 == null) goto L4;
        if (r3.h() <= 0) goto L12;
        String r5 = com.yy.base.utils.m.b(r3.h(), "yyyy.MM.dd");
    L13:
        String r11 = r5;
        double r12 = ((double) r3.l()) / this.b;
        String r6 = r3.e();
        String r7 = r4.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r7, "info.iconUrl");
        String r8 = r4.getGname();
        Intrinsics.checkNotNullExpressionValue(r8, "info.gname");
        long r9 = r3.h();
        Intrinsics.checkNotNullExpressionValue(r11, "date");
        r1.add(new GameSourceInfo(r6, r7, r8, r9, r11, r12, r3.b()));
        goto L4
    L12:
        r5 = "";
        goto L13
    L14:
        this.g = RO(r1, this.c, this.d);
        if (this.c != SourceFilterType.PLAY_COUNT) goto L17;
        KO();
    L17:
        List<GameSourceInfo> r10 = this.g;
        if (r10 == null) goto L28;
        GameSourceWindow r13 = this.f;
        if (r13 == null) goto L29;
        r13.dd(this.c, r10);
        return;
    L29:
        return;
    }

    private final void KO() {
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).yx(com.yy.appbase.account.b.n(), new b(this));
    }

    private final com.duowan.hiyo.soloshow.base.e LO() {
        return (com.duowan.hiyo.soloshow.base.e) this.k.getValue();
    }

    private final void MO(String r3) {
        Iterator<T> r0 = w.b.a().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        if (Intrinsics.c((String) r0.next(), r3) == false) goto L4;
        d1.u("key_assist_game_manual_delete" + r3, true);
        return;
    }

    private final void NO() {
        com.yy.base.logger.m.l(this.a, "openSoloShow", new Object[0]);
        com.duowan.hiyo.soloshow.base.g r0 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenFashionShow, com.yy.appbase.account.b.n(), this.a + "_FashionShow");
        r0.s(SoloShowEntrance.Unspecified);
        LO().Rm(r0);
    }

    private final void OO(GameSourceInfo r5) {
        e0 r0 = new e0();
        String r1 = x0.l(R.string.title_delete, new Object[]{r5.getName()});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_delete, info.name)");
        r0.w(r1);
        String r2 = x0.k(R.string.tips_delete);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_delete)");
        r0.q(r2);
        String r3 = x0.k(R.string.btn_ok);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.btn_ok)");
        r0.s(r3);
        String r4 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.cancel)");
        r0.o(r4);
        r0.n(new c(r5, this));
        this.mDialogLinkManager.x(r0);
    }

    private final void PO(GameSourceInfo r8, GameInfo r9) {
        if (r9.isRoomBocaiGame() == false) goto L6;
        com.yy.base.logger.m.l(this.a, "isRoomBocaiGame return!", new Object[0]);
        return;
    L6:
        this.mDialogLinkManager.x(new f0(new f0.e().e(x0.l(R.string.title_enter, new Object[]{r8.getName()})).f(x0.k(R.string.btn_ok)).h(x0.k(R.string.cancel)).c(true).g(false).i(false).d(new d(r8, r9, this))));
    }

    private final void QO() {
        if (this.f != null) goto L9;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        GameSourceWindow r0 = new GameSourceWindow(r1, this, "GameSource");
        this.f = r0;
        this.mWindowMgr.r(r0, true);
        GameSourceWindow r2 = this.f;
        if (r2 == null) goto L7;
        r2.cd(this.c, this.d);
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "show"));
        return;
    L9:
        if (TextUtils.isEmpty(this.h) == true) goto L15;
        GameSourceWindow r3 = this.f;
        if (r3 == null) goto L16;
        r3.gd(this.h);
        return;
    L16:
        return;
    }

    private final List<GameSourceInfo> RO(List<GameSourceInfo> r2, SourceFilterType r3, boolean r4) {
        kotlin.collections.r.z(r2, new e(r4, r3, this));
        return r2;
    }

    private final void SO(List<GameHistoryBean> r8) {
        if (com.yy.base.utils.r.f(this.g) == false) goto L5;
        return;
    L5:
        Iterator<T> r9 = r8.iterator();
    L7:
        if (r9.hasNext() == false) goto L22;
        GameHistoryBean r0 = (GameHistoryBean) r9.next();
        boolean r1 = false;
        List<GameSourceInfo> r2 = this.g;
        if (r2 == null) goto L7;
        Iterator<T> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L18;
        GameSourceInfo r4 = (GameSourceInfo) r3.next();
        if (Intrinsics.c(r0.gameId, r4.getGid()) == false) goto L12;
        int r5 = r4.getPlayCount();
        int r6 = r0.totalCount;
        if (r5 == r6) goto L12;
        r4.setValue("playCount", Integer.valueOf(r6));
        r1 = true;
        goto L12
    L18:
        if (r1 == false) goto L7;
        ArrayList r7 = new ArrayList();
        r7.addAll(r2);
        List<GameSourceInfo> r10 = RO(r7, this.c, this.d);
        this.g = r10;
        GameSourceWindow r11 = this.f;
        if (r11 == null) goto L7;
        SourceFilterType r12 = this.c;
        Intrinsics.e(r10);
        r11.dd(r12, r10);
        goto L7
    }

    public static /* synthetic */ void tO(GameSourceController r0) {
        IO(r0);
    }

    public static /* synthetic */ void uO(String r0, GameSourceController r1) {
        HO(r0, r1);
    }

    public static final /* synthetic */ int vO(GameSourceController r0, double r1, boolean r3) {
        return r0.DO(r1, r3);
    }

    public static final /* synthetic */ int wO(GameSourceController r0, long r1, boolean r3) {
        return r0.EO(r1, r3);
    }

    public static final /* synthetic */ void xO(GameSourceController r0, String r1) {
        r0.FO(r1);
    }

    public static final /* synthetic */ void yO(GameSourceController r0, String r1) {
        r0.GO(r1);
    }

    public static final /* synthetic */ double zO(GameSourceController r2) {
        return r2.b;
    }

    @Override // com.yy.game.main.moudle.source.q
    @NotNull
    public String B6() {
        return this.h;
    }

    @Override // com.yy.game.main.moudle.source.q
    public void Hn() {
        JO();
    }

    @Override // com.yy.game.main.moudle.source.r
    public void eA(@NotNull GameSourceInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "enter_game").p("gid", r4.getGid()));
        c0 r0 = getServiceManager();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        GameInfo r2 = r1.getGameInfoByGid(r4.getGid());
    L8:
        if (r2 != null) goto L10;
    L13:
        ToastUtils.m(com.yy.base.g.b, R.string.tips_need_update, 0);
        return;
    L10:
        if (GameVersion.a.N(r2, true) == false) goto L13;
        PO(r4, r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.game.main.moudle.source.filter.b
    public void ez(@NotNull SourceFilterType r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        if (this.c != r4) goto L7;
        if (r5 == true) goto L6;
        boolean r0 = true;
    L8:
        this.d = r0;
        this.c = r4;
        GameSourceWindow r2 = this.f;
        if (r2 == null) goto L11;
        r2.cd(r4, r0);
        JO();
    L11:
        int r6 = a.a[r4.ordinal()];
        if (r6 != 1) goto L14;
        if (r5 == false) goto L27;
        String r7 = "1";
    L28:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "sort").p("sort_type", r7));
        return;
    L27:
        r7 = "2";
        goto L28
    L14:
        if (r6 != 2) goto L16;
        if (r5 == false) goto L24;
        r7 = "3";
        goto L28
    L24:
        r7 = "4";
        goto L28
    L16:
        if (r6 != 3) goto L21;
        if (r5 == false) goto L19;
        r7 = "5";
        goto L28
    L19:
        r7 = "6";
        goto L28
    L21:
        throw new NoWhenBranchMatchedException();
    L6:
        r0 = false;
        goto L8
    L7:
        r0 = r5;
        goto L8
    }

    @Override // com.yy.game.main.moudle.source.q
    @NotNull
    public String getSource() {
        return this.i;
    }

    @Override // com.yy.game.main.moudle.source.q
    public void goBack() {
        GameSourceWindow r0 = this.f;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.what != com.yy.appbase.a.t) goto L18;
        this.j = true;
        Object r0 = r3.getData().get("auto_download");
        if ((r0 instanceof String) == false) goto L9;
        this.h = (String) r0;
    L9:
        Object r4 = r3.getData().get("source");
        String r1 = "0";
        if ((r4 instanceof String) == true) goto L12;
    L15:
        this.i = r1;
        QO();
        return;
    L12:
        if (TextUtils.isEmpty((CharSequence) r4) == true) goto L15;
        r1 = (String) r4;
        goto L15
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.h = "";
        this.i = "";
        if (Intrinsics.c(this.f, r2) == false) goto L6;
        this.f = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r4) {
        super.onWindowShown(r4);
        if (this.f != null) goto L5;
        return;
    L5:
        JO();
        com.yy.base.logger.m.l(this.a, "onWindowShown firstShow:" + this.j, new Object[0]);
        if (this.j == false) goto L9;
        this.j = false;
        return;
    L9:
        GameSourceWindow r5 = this.f;
        if (r5 == null) goto L13;
        GameSourceWindow.hd(r5, null, 1, null);
        return;
    }

    @Override // com.yy.game.main.moudle.source.r
    public void uq(@NotNull GameSourceInfo r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035113").p("function_id", "delete_game").p("gid", r7.getGid()).p("sort_size", "" + (GameVersion.a.G() / this.b)));
        OO(r7);
    }
}
