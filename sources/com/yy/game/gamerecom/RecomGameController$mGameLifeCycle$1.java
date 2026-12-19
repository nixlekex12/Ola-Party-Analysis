package com.yy.game.gamerecom;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.gamerecom.ui.exitad.GameAdRecommendManager;
import com.yy.game.gamerecom.ui.v2.h;
import com.yy.game.gamerecom.ui.v2.i;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class RecomGameController$mGameLifeCycle$1 extends com.yy.hiyo.game.service.protocol.a {

    @Nullable
    private AbsGameWindow a;
    final /* synthetic */ RecomGameController b;

    RecomGameController$mGameLifeCycle$1(RecomGameController r1) {
        this.b = r1;
    }

    public static final /* synthetic */ void h(RecomGameController$mGameLifeCycle$1 r0, com.yy.game.gamerecom.bean.d.a r1) {
        r0.i(r1);
    }

    private final void i(com.yy.game.gamerecom.bean.d.a r4) {
        boolean r1 = false;
        if (this.a != null) goto L5;
    L15:
        List r5 = RecomGameController.CO(this.b);
        if (r5 != null) goto L18;
    L19:
        r1 = true;
    L20:
        if (r1 == true) goto L25;
        AbsGameWindow r6 = this.a;
        if (r6 == null) goto L30;
    L23:
        r6.setExitDialogFactory(RecomGameController.DO(this.b));
        return;
    L30:
        return;
    L25:
        if ((!RecomGameController.xO(this.b).f().isEmpty()) == false) goto L32;
        r6 = this.a;
        if (r6 != null) goto L23;
        return;
    L32:
        return;
    L18:
        if (r5.isEmpty() == false) goto L20;
    L5:
        if ((!RecomGameController.FO(this.b).isEmpty()) == false) goto L15;
        if (r4 != null) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r7 == false) goto L15;
        r6 = this.a;
        if (r6 != null) goto L23;
        return;
    L8:
        if (r4.b() != true) goto L10;
        r7 = true;
        goto L11
    }

    private final void l() {
        boolean r1 = true;
        if (RecomGameController.tO(this.b) != null) goto L5;
    L15:
        r1 = false;
    L16:
        m.l("RecomGameController", "checkJumpToNotDownloadClickGame cacheClickGameInfo:" + RecomGameController.tO(this.b) + ",cacheClickGameValid:" + RecomGameController.uO(this.b) + ", isJumpGame:" + r1, new Object[0]);
        RecomGameController.JO(this.b, null);
        RecomGameController.KO(this.b, false);
        return;
    L5:
        if (RecomGameController.uO(this.b) == true) goto L15;
        IGameService r0 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r4 = RecomGameController.tO(this.b);
        Intrinsics.e(r4);
        if (r0.ry(r4) == true) goto L15;
        Bundle r2 = new Bundle();
        r2.putBoolean("scrollTo", true);
        Message r5 = Message.obtain();
        GameInfo r6 = RecomGameController.tO(this.b);
        if (r6 == null) goto L11;
        String r7 = r6.gid;
    L12:
        r5.obj = r7;
        r5.setData(r2);
        com.yy.hiyo.gamelist.base.service.a r3 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r3 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.MessageBody.MSG);
        r3.vL(r5);
        goto L16
    L11:
        r7 = null;
        goto L12
    }

    private final void n() {
        ArrayList r0 = new ArrayList();
        List r1 = RecomGameController.FO(this.b);
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L12;
        r0.addAll(RecomGameController.FO(this.b));
    L12:
        if (this.a != null) goto L14;
        return;
    L14:
        if (RecomGameController.AO(this.b) == true) goto L16;
        return;
    L16:
        if (RecomGameController.EO(this.b) == null) goto L18;
        return;
    L18:
        if ((!r0.isEmpty()) == true) goto L20;
        return;
    L20:
        if (q(r0) == false) goto L34;
        RecomGameController.QO(this.b, new h());
        i r3 = RecomGameController.EO(this.b);
        if (r3 == null) goto L28;
        AbsGameWindow r4 = this.a;
        if (r4 == null) goto L26;
        RelativeLayout r5 = r4.getExtLayer();
    L27:
        r3.a(r5, RecomGameController.FO(this.b), RecomGameController.yO(this.b));
        goto L28
    L26:
        r5 = null;
    L28:
        e.a.j("1", RecomGameController.vO(this.b));
        return;
    L34:
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final boolean p(GameInfo r2, String r3) {
        if (p1.G(r3) == false) goto L11;
        if (r2 == null) goto L6;
        String r4 = r2.gid;
    L8:
        if (Intrinsics.c(r3, r4) == true) goto L13;
        return true;
    L13:
        return false;
    L6:
        r4 = null;
        goto L8
    L11:
        return false;
    }

    private final boolean q(List<com.yy.game.gamerecom.bean.a> r3) {
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Object r0 = r4.next();
        if ((((com.yy.game.gamerecom.bean.a) r0) instanceof com.yy.game.gamerecom.bean.c) == false) goto L4;
    L9:
        if (r0 == null) goto L11;
        return true;
    L11:
        return false;
    L8:
        r0 = null;
        goto L9
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onGameExited(@Nullable j r2, int r3) {
        super.onGameExited(r2, r3);
        if (r2 == null) goto L5;
        GameInfo r4 = r2.getGameInfo();
    L7:
        if (p(r4, RecomGameController.BO(this.b)) == false) goto L9;
        return;
    L9:
        AbsGameWindow r5 = this.a;
        if (r5 == null) goto L12;
        r5.setExitDialogFactory(null);
    L12:
        this.a = null;
        i r6 = RecomGameController.EO(this.b);
        if (r6 == null) goto L15;
        r6.onDestroy();
    L15:
        RecomGameController.QO(this.b, null);
        RecomGameController.OO(this.b, "");
        l();
        return;
    L5:
        r4 = null;
        goto L7
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onLoadGameFinish(@Nullable j r4, int r5, @Nullable DefaultWindow r6) {
        if (r5 != 0) goto L25;
        Context r7 = null;
        if (r4 == null) goto L6;
        GameInfo r0 = r4.getGameInfo();
    L8:
        if (p(r0, RecomGameController.BO(this.b)) == true) goto L26;
        StringBuilder r1 = new StringBuilder();
        r1.append("onGameLoadSuccessInstallFuncView isMatchGame:");
        r1.append(RecomGameController.AO(this.b));
        r1.append(", gid:");
        if (r4 == null) goto L15;
        GameInfo r2 = r4.getGameInfo();
        if (r2 == null) goto L15;
        String r3 = r2.gid;
    L16:
        r1.append(r3);
        m.l("RecomGameController", r1.toString(), new Object[0]);
        if ((r6 instanceof AbsGameWindow) == false) goto L19;
        AbsGameWindow r8 = (AbsGameWindow) r6;
    L20:
        this.a = r8;
        GameAdRecommendManager r9 = RecomGameController.xO(this.b);
        AbsGameWindow r10 = this.a;
        if (r10 == null) goto L23;
        r7 = r10.getContext();
    L23:
        final RecomGameController r11 = this.b;
        r9.j(r4, r7, new RecomGameController$mGameLifeCycle$1$onLoadGameFinish$1(this, r11));
        i(RecomGameController.zO(this.b));
        n();
        return;
    L19:
        r8 = null;
    L15:
        r3 = null;
        goto L16
    L26:
        return;
    L6:
        r0 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onPreloadGame(@Nullable j r7) {
        super.onPreloadGame(r7);
        if (r7 == null) goto L5;
        GameInfo r1 = r7.getGameInfo();
    L7:
        if (p(r1, RecomGameController.BO(this.b)) == false) goto L9;
        return;
    L9:
        if (r7 == null) goto L13;
        GameInfo r2 = r7.getGameInfo();
        if (r2 == null) goto L13;
        Integer r3 = Integer.valueOf(r2.getGameMode());
    L14:
        if (r7 == null) goto L18;
        GameInfo r4 = r7.getGameInfo();
        if (r4 == null) goto L18;
        String r5 = r4.gid;
    L19:
        e.a r6 = e.a;
        String r8 = "";
        if (r5 != null) goto L22;
        String r9 = "";
    L23:
        r6.m(r9);
        RecomGameController r10 = this.b;
        if (r7 == null) goto L26;
        GameInfo r11 = r7.getGameInfo();
    L28:
        if (RecomGameController.IO(r10, r11) == true) goto L44;
        com.yy.game.gamerecom.bean.d r12 = RecomGameController.HO(this.b);
        if (r12 == null) goto L32;
        com.yy.game.gamerecom.bean.d.a r13 = r12.b(r5);
    L33:
        m.l("RecomGameController", "onPreloadGame, gid:" + r5 + ", mode:" + r3 + ", config:" + r13, new Object[0]);
        RecomGameController.NO(this.b, false);
        this.a = null;
        RecomGameController r0 = this.b;
        if (r13 == null) goto L39;
        String r14 = r13.a();
        if (r14 == null) goto L39;
        r8 = r14;
    L39:
        RecomGameController.OO(r0, r8);
        RecomGameController.FO(this.b).clear();
        RecomGameController.b r15 = RecomGameController.wO(this.b);
        if (r15 == null) goto L42;
        r15.a(RecomGameController.FO(this.b));
    L42:
        RecomGameController.MO(this.b, r13);
        return;
    L32:
        r13 = null;
        goto L33
    L44:
        return;
    L26:
        r11 = null;
        goto L28
    L22:
        r9 = r5;
    L18:
        r5 = null;
    L13:
        r3 = null;
        goto L14
    L5:
        r1 = null;
        goto L7
    }
}
