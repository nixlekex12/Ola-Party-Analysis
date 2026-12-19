package com.yy.game.main.filter;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.toast.h;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GetGameNotifyInfoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameCommonNoticeController extends k {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;

    @NotNull
    private final Map<String, com.yy.game.main.bean.a> b;

    @NotNull
    private final b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements IGameFliterInterface {
        final /* synthetic */ GameCommonNoticeController a;

        b(GameCommonNoticeController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public boolean filter(@Nullable FilterRunnable r2) {
            if (r2 == null) goto L6;
            GameInfo r3 = r2.gameInfo;
            if (r3 == null) goto L6;
            String r4 = r3.gid;
        L7:
            if (r4 != null) goto L9;
            r4 = "";
        L9:
            com.yy.game.main.bean.a r5 = (com.yy.game.main.bean.a) GameCommonNoticeController.uO(this.a).get(r4);
            if (r5 == null) goto L14;
            GameCommonNoticeController.vO(this.a, r5);
            return false;
        L14:
            return false;
        L6:
            r4 = null;
            goto L7
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public int getFilterPriority() {
            return 1;
        }
    }

    static {
        d = new a(null);
    }

    public GameCommonNoticeController(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.a = r3;
        this.b = new LinkedHashMap();
        b r4 = new b(this);
        this.c = r4;
        ((f) getServiceManager().U(f.class)).Ki(4, r4);
        wO();
    }

    private static final void AO() {
    }

    private final void BO(com.yy.game.main.bean.a r8) {
        long r0 = com.yy.appbase.account.a.a().getLong("last_notice_time" + r8.c(), -1);
        long r2 = System.currentTimeMillis();
        com.yy.base.logger.m.l("GameCommonNoticeController", "showNotice,lastTime=" + r0 + ",data=" + r8, new Object[0]);
        if (r8.g() == false) goto L9;
        if (r0 <= 0) goto L9;
        if (com.yy.base.utils.m.q(r0) == true) goto L9;
        return;
    L9:
        if (r2 >= r8.d()) goto L11;
        return;
    L11:
        if (r2 <= r8.b()) goto L13;
        return;
    L13:
        if (TextUtils.isEmpty(r8.a()) == true) goto L25;
        int r1 = r8.f();
        if (r1 != 1) goto L17;
        CO(r8);
        return;
    L17:
        if (r1 != 2) goto L27;
        zO(r8);
        return;
    L27:
        return;
    }

    private final void CO(com.yy.game.main.bean.a r5) {
        h.c(xO(r5.a(), r5.c()), 1);
        com.yy.appbase.account.a.a().putLong("last_notice_time" + r5.c(), System.currentTimeMillis());
        yO(r5.c());
    }

    public static /* synthetic */ void tO() {
        AO();
    }

    public static final /* synthetic */ Map uO(GameCommonNoticeController r0) {
        return r0.b;
    }

    public static final /* synthetic */ void vO(GameCommonNoticeController r0, com.yy.game.main.bean.a r1) {
        r0.BO(r1);
    }

    private final void wO() {
        GetGameNotifyInfoReq r0 = new GetGameNotifyInfoReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.rec.srv.home.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.rec.srv.home.a) ((l) r2)).b(r0).a().a(new GameCommonNoticeController$fetchGameNoticeConfig$1(this)).a(GameCommonNoticeController$fetchGameNoticeConfig$2.INSTANCE);
    }

    private final String xO(String r7, String r8) {
        GameInfo r9 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r8);
        if (r9 == null) goto L6;
        String r2 = r9.getGname();
        Intrinsics.checkNotNullExpressionValue(r2, "it.gname");
        return kotlin.text.h.J(r7, "{0}", r2, false, 4, null);
    L6:
        return r7;
    }

    private final void yO(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "game_tips_show").p("gid", r4));
    }

    private final void zO(com.yy.game.main.bean.a r6) {
        k0 r0 = new k0(xO(r6.a(), r6.c()), false, true, new com.yy.game.main.filter.a());
        r0.g(xO(r6.e(), r6.c()));
        r0.f(false);
        this.mDialogLinkManager.x(r0);
        com.yy.appbase.account.a.a().putLong("last_notice_time" + r6.c(), System.currentTimeMillis());
        yO(r6.c());
    }
}
