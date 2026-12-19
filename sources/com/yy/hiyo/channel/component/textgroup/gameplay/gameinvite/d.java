package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.architecture.Status;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.l;
import com.yy.hiyo.channel.component.textgroup.gameplay.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class d extends BaseGamePresenter {

    @SuppressLint({"StaticFieldLeak"})
    private PkGameListPanel c;
    private PkGamePanelContext d;
    private ChannelPageContext<com.yy.hiyo.channel.cbase.c> e;
    private l f;
    private m g;

    class a implements GameInfoModuleData.b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.b
        public boolean a(GamePlayInfoDBBean r1) {
            return true;
        }
    }

    class b implements GameInfoModuleData.a {
        final /* synthetic */ com.yy.architecture.b a;
        final /* synthetic */ d b;

        b(d r1, com.yy.architecture.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.a
        public void a(List<GamePlayInfo> r13) {
            if (r13 != null) goto L5;
        L32:
            d.h(this.b).z3((List) this.a.b);
            if (d.i(this.b).getChannel() != null) goto L35;
            return;
        L35:
            if (d.i(this.b).getChannel().v() != null) goto L37;
            return;
        L37:
            if (TextUtils.isEmpty((CharSequence) d.i(this.b).getChannel().v().getExtra("key_guide_game_id", "")) == false) goto L39;
            return;
        L39:
            if (d1.g("key_channel_game_high_light", false) == true) goto L60;
            d r14 = this.b;
            d.j(r14, (String) d.i(r14).getChannel().v().getExtra("key_guide_game_id", ""), (List) this.a.b);
            return;
        L60:
            return;
        L5:
            if (r13.size() <= 0) goto L32;
            ArrayList r4 = new ArrayList();
            Iterator r5 = ((List) this.a.b).iterator();
        L8:
            if (r5.hasNext() == false) goto L16;
            GameInfo r6 = (GameInfo) r5.next();
            com.yy.hiyo.channel.component.textgroup.data.a r7 = new com.yy.hiyo.channel.component.textgroup.data.a();
            r7.d(r6);
            Iterator<GamePlayInfo> r8 = r13.iterator();
        L11:
            if (r8.hasNext() == false) goto L15;
            GamePlayInfo r9 = r8.next();
            if (r6.getGid().equals(r9.getGameId()) == false) goto L11;
            r7.c(Long.valueOf(r9.getLatestPlayTs()));
        L15:
            r4.add(r7);
            goto L8
        L16:
            Collections.sort(r4);
            ArrayList r15 = new ArrayList();
            Iterator r10 = r4.iterator();
        L18:
            if (r10.hasNext() == false) goto L23;
            com.yy.hiyo.channel.component.textgroup.data.a r11 = (com.yy.hiyo.channel.component.textgroup.data.a) r10.next();
            if (r11.b() == null) goto L18;
            r15.add(r11.b());
            goto L18
        L23:
            d.h(this.b).z3(r15);
            if (d.i(this.b).getChannel() != null) goto L26;
            return;
        L26:
            if (d.i(this.b).getChannel().v() != null) goto L28;
            return;
        L28:
            if (TextUtils.isEmpty((CharSequence) d.i(this.b).getChannel().v().getExtra("key_guide_game_id", "")) == false) goto L30;
            return;
        L30:
            if (d1.g("key_channel_game_high_light", false) == true) goto L55;
            d r0 = this.b;
            d.j(r0, (String) d.i(r0).getChannel().v().getExtra("key_guide_game_id", ""), r15);
            return;
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Status.values().length];
            a = r0;
            r0[Status.LOADING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[Status.ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Status.SUCCESS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public d(ChannelPageContext<com.yy.hiyo.channel.cbase.c> r1, l r2) {
        this.e = r1;
        this.f = r2;
    }

    public static /* synthetic */ void g(d r0, com.yy.architecture.b r1) {
        r0.n(r1);
    }

    static /* synthetic */ PkGameListPanel h(d r0) {
        return r0.c;
    }

    static /* synthetic */ ChannelPageContext i(d r0) {
        return r0.e;
    }

    static /* synthetic */ void j(d r0, String r1, List r2) {
        r0.k(r1, r2);
    }

    private void k(String r3, List<GameInfo> r4) {
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L19;
        if (r4.get(r0).gid.equals(r3) == false) goto L13;
        m r1 = this.g;
        if (r1 == null) goto L13;
        r1.m2(1, r3, r0);
        return;
    L13:
        r0 = r0 + 1;
        goto L7
    }

    private void m(PkGamePanelContext r3) {
        PkGameListViewModel r0 = new PkGameListViewModel();
        r0.kf(r3);
        r0.ef().j(r0.mo770getLifeCycleOwner(), new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.c(this));
    }

    private /* synthetic */ void n(com.yy.architecture.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = c.a[r3.a.ordinal()];
        if (r0 != 1) goto L7;
        this.c.showLoading();
        return;
    L7:
        if (r0 != 2) goto L9;
        this.c.showError();
        this.c.t3();
        return;
    L9:
        if (r0 != 3) goto L24;
        this.c.t3();
        T r1 = r3.b;
        if (r1 != 0) goto L14;
    L17:
        this.c.y3();
        return;
    L14:
        if (((List) r1).isEmpty() == true) goto L17;
        t(r3);
        return;
    }

    private void t(com.yy.architecture.b<List<GameInfo>> r4) {
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).l0(new a(this), new b(this, r4));
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void d(@NotNull String r3) {
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.e;
        if (r0 == null) goto L8;
        ((GamePlayTabPresenter) r0.getPresenter(GamePlayTabPresenter.class)).Gf();
        l r1 = this.f;
        if (r1 == null) goto L9;
        r1.a(r3, null);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void e(@NotNull GameInfo r2) {
        super.e(r2);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S1(r2.gid);
    }

    @Nullable
    public View l() {
        PkGameListPanel r0 = new PkGameListPanel(this.e.getContext());
        this.c = r0;
        r0.setPanelCallback(c());
        return this.c;
    }

    public void o() {
        PkGamePanelContext r0 = this.d;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.c = null;
        this.d = null;
        b().a();
    }

    public void p() {
        if (this.c == null) goto L6;
        PkGamePanelContext r0 = new PkGamePanelContext(this.c);
        this.d = r0;
        m(r0);
        return;
    }

    public void q(int r2) {
        PkGameListPanel r0 = this.c;
        if (r0 == null) goto L6;
        r0.v3(r2);
        return;
    }

    public void r(int r2) {
        PkGameListPanel r0 = this.c;
        if (r0 == null) goto L6;
        r0.setGameHighLight(r2);
        return;
    }

    public void s(m r1) {
        this.g = r1;
    }
}
