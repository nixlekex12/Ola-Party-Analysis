package com.yy.hiyo.channel.component.textgroup.gameplay.tabteam;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.PkGameListPanel;
import com.yy.hiyo.channel.component.textgroup.gameplay.l;
import com.yy.hiyo.channel.component.textgroup.gameplay.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d extends BaseGamePresenter {

    @NotNull
    public static final a i = null;

    @NotNull
    private static final String j = null;

    @Nullable
    private final ChannelPageContext<com.yy.hiyo.channel.cbase.c> c;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private PkGameListPanel d;

    @NotNull
    private l e;

    @Nullable
    private m f;

    @NotNull
    private ArrayList<GameInfo> g;

    @NotNull
    private u h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
        j = "PkGameListPresenter";
    }

    public d(@Nullable ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2, @NotNull l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.c = r2;
        this.e = r3;
        this.g = new ArrayList();
        this.h = new com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.a(this);
    }

    public static /* synthetic */ boolean g(GamePlayInfoDBBean r0) {
        return u(r0);
    }

    public static /* synthetic */ void h(d r0, GameInfoSource r1, List r2) {
        m(r0, r1, r2);
    }

    public static /* synthetic */ void i(d r0, List r1) {
        v(r0, r1);
    }

    private final void j(String r4, List<? extends GameInfo> r5) {
        int r1 = 0;
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        Iterator<? extends GameInfo> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L15;
        if (Intrinsics.c(r6.next().gid, r4) == true) goto L16;
        r1 = r1 + 1;
    L16:
        if (r1 == (-1)) goto L23;
        m r7 = this.f;
        if (r7 == null) goto L24;
        r7.m2(2, r4, r1);
        return;
    L24:
        return;
    L23:
        return;
    L15:
        r1 = -1;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    private final void l() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        i r1 = (i) r0.U(i.class);
        if (r1 == null) goto L9;
        r1.addGameInfoListener(this.h, true);
        return;
    L9:
        return;
    }

    private static final void m(d r2, GameInfoSource r3, List r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != GameInfoSource.HOME) goto L19;
        r2.g.clear();
        if (r4 == null) goto L12;
        Iterator r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        GameInfo r6 = (GameInfo) r5.next();
        if (r6.getGameMode() != 4) goto L8;
        r2.g.add(r6);
    L12:
        r2.t();
        return;
    }

    private final void t() {
        com.yy.hiyo.game.kvomodule.b r0 = (com.yy.hiyo.game.kvomodule.b) e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r0 == null) goto L6;
        r0.l0(new b(), new c(this));
        return;
    }

    private static final boolean u(GamePlayInfoDBBean r0) {
        return true;
    }

    private static final void v(d r12, List r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        String r3 = null;
        if (r13 != null) goto L5;
    L46:
        PkGameListPanel r14 = r12.d;
        if (r14 == null) goto L49;
        r14.z3(r12.g);
    L49:
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r15 = r12.c;
        if (r15 == null) goto L58;
        e0 r16 = r15.getChannel();
        if (r16 == null) goto L58;
        EnterParam r17 = r16.v();
        if (r17 == null) goto L58;
        HashMap<String, Object> r18 = r17.extra;
        if (r18 == null) goto L58;
        Object r19 = r18.get("key_guide_game_id");
    L60:
        if ((r19 instanceof String) == false) goto L62;
        r3 = (String) r19;
    L62:
        if (r3 != null) goto L64;
    L66:
        PkGameListPanel r110 = r12.d;
        if (r110 == null) goto L81;
    L68:
        r110.t3();
        return;
    L81:
        return;
    L64:
        if (d1.g("key_channel_game_high_light", false) == true) goto L66;
        r12.j(r3, r12.g);
    L58:
        r19 = null;
        goto L60
    L5:
        if (r13.size() <= 0) goto L46;
        ArrayList r4 = new ArrayList();
        Iterator<GameInfo> r5 = r12.g.iterator();
    L8:
        if (r5.hasNext() == false) goto L16;
        GameInfo r6 = r5.next();
        com.yy.hiyo.channel.component.textgroup.data.a r7 = new com.yy.hiyo.channel.component.textgroup.data.a();
        r7.d(r6);
        Iterator r8 = r13.iterator();
    L11:
        if (r8.hasNext() == false) goto L15;
        GamePlayInfo r9 = (GamePlayInfo) r8.next();
        if (Intrinsics.c(r9.getGameId(), r6.gid) == false) goto L11;
        r7.c(Long.valueOf(r9.getLatestPlayTs()));
    L15:
        r4.add(r7);
        goto L8
    L16:
        Collections.sort(r4);
        ArrayList r111 = new ArrayList();
        Iterator r10 = r4.iterator();
    L18:
        if (r10.hasNext() == false) goto L23;
        com.yy.hiyo.channel.component.textgroup.data.a r11 = (com.yy.hiyo.channel.component.textgroup.data.a) r10.next();
        if (r11.b() == null) goto L18;
        GameInfo r20 = r11.b();
        Intrinsics.e(r20);
        r111.add(r20);
        goto L18
    L23:
        PkGameListPanel r21 = r12.d;
        if (r21 == null) goto L26;
        r21.z3(r111);
    L26:
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r22 = r12.c;
        if (r22 == null) goto L35;
        e0 r23 = r22.getChannel();
        if (r23 == null) goto L35;
        EnterParam r24 = r23.v();
        if (r24 == null) goto L35;
        HashMap<String, Object> r25 = r24.extra;
        if (r25 == null) goto L35;
        Object r2 = r25.get("key_guide_game_id");
    L37:
        if ((r2 instanceof String) == false) goto L39;
        r3 = (String) r2;
    L39:
        if (r3 != null) goto L41;
    L43:
        r110 = r12.d;
        if (r110 != null) goto L68;
        return;
    L41:
        if (d1.g("key_channel_game_high_light", false) == true) goto L43;
        r12.j(r3, r111);
    L35:
        r2 = null;
        goto L37
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r3 = this.c;
        if (r3 == null) goto L6;
        ((GamePlayTabPresenter) r3.getPresenter(GamePlayTabPresenter.class)).Gf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void e(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        super.e(r4);
        this.e.a(r4.gid, null);
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r5 = r4.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "gameInfo.gid");
        r0.S1(r5);
    }

    @Nullable
    public View k() {
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.c;
        if (r0 == null) goto L8;
        if (r0.getContext() == null) goto L8;
        FragmentActivity r1 = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mMvpContext.context");
        PkGameListPanel r2 = new PkGameListPanel(r1);
        this.d = r2;
        Intrinsics.e(r2);
        r2.setPanelCallback(c());
    L8:
        return this.d;
    }

    public final void n() {
        this.d = null;
        b().a();
    }

    public final void o() {
        l();
    }

    public final void p() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        i r1 = (i) r0.U(i.class);
        if (r1 == null) goto L9;
        r1.removeGameInfoListener(this.h);
        return;
    L9:
        return;
    }

    public final void q(int r2) {
        PkGameListPanel r0 = this.d;
        if (r0 == null) goto L6;
        r0.v3(r2);
        return;
    }

    public final void r(int r2) {
        PkGameListPanel r0 = this.d;
        if (r0 == null) goto L6;
        r0.setGameHighLight(r2);
        return;
    }

    public final void s(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }
}
