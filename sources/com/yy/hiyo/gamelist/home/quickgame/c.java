package com.yy.hiyo.gamelist.home.quickgame;

import android.os.Message;
import android.view.KeyEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.HomeGameStartController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends l implements b.a, QuickGameWindow.a {

    @NotNull
    private final String a;

    @NotNull
    private final HomeGameStartController b;

    @Nullable
    private QuickGameWindow c;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "QuickGame";
        this.b = new HomeGameStartController(r2);
        registerMessage(com.yy.framework.core.d.OPEN_QUICK_GAME);
    }

    private final void d() {
        QuickGameWindow r0 = this.c;
        this.mWindowMgr.p(true, r0);
        this.c = null;
    }

    private final void showWindow() {
        QuickGameWindow r0 = new QuickGameWindow(this.mContext, this, "QuickGame");
        this.c = r0;
        r0.setOnItemClick(this);
        this.mWindowMgr.r(this.c, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void tO(String r7) {
        if (r7.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        d1.y("key_quick_game_search", r7);
    L8:
        ArrayList r1 = new ArrayList();
        List<GameInfo> r2 = ((i) ServiceManagerProxy.getService(i.class)).getAllGameInfoList();
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IGameInfoServ…ass.java).allGameInfoList");
        Iterator<T> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L19;
        GameInfo r4 = (GameInfo) r3.next();
        String r5 = r4.getGname();
        Intrinsics.checkNotNullExpressionValue(r5, "it.gname");
        if (h.S(r5, r7, true) == true) goto L16;
        String r6 = r4.gid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.gid");
        if (h.S(r6, r7, true) == false) goto L10;
    L16:
        if (r1.contains(r4) == true) goto L10;
        r1.add(r4);
        goto L10
    L19:
        if (r1.isEmpty() == false) goto L23;
        QuickGameWindow r8 = this.c;
        if (r8 == null) goto L26;
        r8.showNoData();
    L26:
        QuickGameWindow r9 = this.c;
        if (r9 == null) goto L38;
        r9.Cc(r1);
        return;
    L38:
        return;
    L23:
        QuickGameWindow r10 = this.c;
        if (r10 == null) goto L26;
        r10.hideNoData();
        goto L26
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.quickgame.QuickGameWindow.a
    public void bO(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "game");
        tO(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.quickgame.b.a
    public void f7(@NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l(this.a, "onItemClick", new Object[0]);
        GameExtraInfo r0 = new GameExtraInfo();
        r0.setAutoStart(true);
        r0.setAutoMatch(false);
        r0.setFrom(1);
        this.b.YO(r5, r0, null);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        super.handleMessage(r8);
        int r0 = 1;
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        showWindow();
        return;
    L10:
        if (r8 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L17;
        return;
    L17:
        if ((r8.obj instanceof GameInfo) == false) goto L32;
        GameExtraInfo r4 = new GameExtraInfo();
        r4.setAutoStart(true);
        r4.setAutoMatch(false);
        r4.setFrom(4);
        r4.setFirstEntType(FirstEntType.SEARCH.getValue());
        r4.setSecEntType("6");
        r4.setGameFirstEntType(8);
        int r5 = ((com.yy.hiyo.search.base.a) ServiceManagerProxy.getService(com.yy.hiyo.search.base.a.class)).a().getSearchClickFrom();
        if (r5 == 2) goto L27;
        if (r5 == 4) goto L28;
        if (r5 != 8) goto L23;
        r0 = 4;
        goto L28
    L23:
        if (r5 == 9) goto L25;
        r0 = 0;
        goto L28
    L25:
        r0 = 3;
    L28:
        r4.setGameSecondEntType(r0);
        HomeGameStartController r1 = this.b;
        Object r9 = r8.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        r1.YO((GameInfo) r9, r4, null);
        return;
    L27:
        r0 = 2;
        goto L28
    L32:
        return;
    L12:
        if (r8.what != com.yy.framework.core.d.PLAY_SEARCH_RESULT_GAME) goto L14;
        r3 = true;
        goto L15
    L5:
        if (r8.what != com.yy.framework.core.d.OPEN_QUICK_GAME) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.quickgame.QuickGameWindow.a
    public void onBack() {
        d();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r2, @NotNull KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r2 == 4) goto L5;
        return false;
    L5:
        if (r3.getAction() != 1) goto L10;
        d();
        return true;
    L10:
        return false;
    }
}
