package com.yy.hiyo.gamelist.home.presenter.suggestfriends;

import android.os.Message;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.im.session.base.data.h;
import com.yy.hiyo.im.session.base.interfaces.f;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends k {
    private boolean a;
    private boolean b;
    private int c;
    private boolean d;
    private int f;
    private int g;
    private boolean h;
    private f i;
    private u<List<h>> j;
    private t<List<h>> k;
    private com.yy.hiyo.gamelist.home.presenter.suggestfriends.a l;
    private com.yy.hiyo.gamelist.base.listener.b m;
    private final com.yy.base.event.kvo.helper.a n;
    private e.a o;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.IO();
        }
    }

    class b implements e.a {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public void a() {
            c.uO(this.a).d(e.k(com.yy.hiyo.game.kvomodule.b.class));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.suggestfriends.c$c, reason: collision with other inner class name */
    class C1916c implements u<List<h>> {
        final /* synthetic */ c a;

        C1916c(c r1) {
            this.a = r1;
        }

        public void a(@Nullable List<h> r6) {
            if (r6 == null) goto L15;
            m.l("SuggestFriendsPresenter", "getSuggestFriendsViewModel suggestFriendsList size is %d", new Object[]{Integer.valueOf(r6.size())});
            c.vO(this.a).q(r6);
            if (c.wO(this.a) == null) goto L6;
            return;
        L6:
            if (r6.size() <= 0) goto L17;
            c.xO(this.a, new com.yy.hiyo.gamelist.home.presenter.suggestfriends.a());
            c.yO(this.a, 2);
            if (c.zO(this.a) == false) goto L10;
            c.AO(this.a).a(4);
            c.wO(this.a).q = true;
        L11:
            c.wO(this.a).p = c.vO(this.a);
            if (c.AO(this.a) == null) goto L18;
            c.AO(this.a).c(4, c.wO(this.a));
            m.l("SuggestFriendsPresenter", "insertItemData", new Object[0]);
            return;
        L18:
            return;
        L10:
            c.wO(this.a).q = false;
            goto L11
        L17:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<h> r1) {
            a(r1);
        }
    }

    class d implements Runnable {
        final /* synthetic */ c a;

        class a implements GameInfoModuleData.a {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.a
            public void a(List<GamePlayInfo> r2) {
                c.BO(this.a.a, r2);
            }
        }

        d(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.game.kvomodule.b) e.i(com.yy.hiyo.game.kvomodule.b.class)).j(604800000, new a(this));
        }
    }

    public c(com.yy.framework.core.m r2) {
        super(r2);
        this.a = true;
        this.b = true;
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.o = new com.yy.hiyo.gamelist.home.presenter.suggestfriends.b(this);
        DO();
        CO();
        z.i().p(com.yy.framework.core.e.r, this);
    }

    static /* synthetic */ com.yy.hiyo.gamelist.base.listener.b AO(c r0) {
        return r0.m;
    }

    static /* synthetic */ void BO(c r0, List r1) {
        r0.JO(r1);
    }

    private void CO() {
        if (e.o() == false) goto L5;
        this.n.d(e.k(com.yy.hiyo.game.kvomodule.b.class));
        return;
    L5:
        e.a(new b(this));
    }

    private void DO() {
        this.f = d1.l("suggest", 0);
        this.b = d1.g("fist_scroll", true);
        this.d = d1.g("fist_show", true);
        this.h = d1.g("first_home_Show_sfi_state", true);
        if (this.f != 2) goto L8;
        int r4 = d1.l("show_times", 0);
        this.g = r4;
        m.l("SuggestFriendsPresenter", "initStartTimes times = %d", new Object[]{Integer.valueOf(r4)});
        int r1 = this.g;
        if (r1 >= 2) goto L9;
        int r2 = r1 + 1;
        this.g = r2;
        d1.w("show_times", r2);
        return;
    L9:
        return;
    }

    private void EO() {
        if (this.a == false) goto L18;
        this.a = false;
        com.yy.hiyo.im.session.base.service.d r0 = (com.yy.hiyo.im.session.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.d.class);
        if (this.i != null) goto L9;
        if (r0 == null) goto L9;
        this.i = r0.dy();
    L9:
        if (this.k != null) goto L12;
        this.k = new t();
    L12:
        if (this.j != null) goto L16;
        this.j = new C1916c(this);
        if (this.i.z6() == null) goto L16;
        this.i.z6().k(this.j);
    L16:
        this.i.t0();
        return;
    }

    private boolean FO() {
        m.l("SuggestFriendsPresenter", "isHomeSuggestFriendsEnable  gameCount = %d,  showTimes = %d, firstHomeShowSuggestFriendItemState = %s, isShowSuggest = %s", new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.g), Boolean.valueOf(this.h), Integer.valueOf(this.f)});
        if (com.yy.appbase.account.b.n() <= 0) goto L26;
        int r0 = this.f;
        if (r0 == 1) goto L26;
        if (r0 != 2) goto L12;
        if (this.g >= 2) goto L12;
        return true;
    L12:
        if (this.d == false) goto L16;
        this.d = false;
        d1.u("fist_show", false);
        d1.u("first_home_Show_sfi_state", false);
        return false;
    L16:
        if (this.h == false) goto L19;
        d1.u("first_home_Show_sfi_state", true);
    L19:
        if (this.h == true) goto L21;
    L25:
        KO(1);
        goto L26
    L21:
        if (this.c >= 2) goto L25;
        if (this.g >= 2) goto L25;
        return true;
    L26:
        return false;
    }

    private boolean GO() {
        if (this.f == 2) goto L5;
    L8:
        return false;
    L5:
        if (this.b == false) goto L8;
        this.b = false;
        d1.u("fist_scroll", false);
        return true;
    }

    private /* synthetic */ void HO() {
        EO();
    }

    private void JO(List<GamePlayInfo> r4) {
        if (this.f != 1) goto L5;
        return;
    L5:
        this.c = 0;
        Iterator<GamePlayInfo> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        GamePlayInfo r0 = r5.next();
        if (r0 == null) goto L7;
        if (r0.getGameInfo() == null) goto L7;
        if (r0.getGameInfo().getGameMode() == 2) goto L7;
        this.c += r0.getPlayCount();
        goto L7
    }

    private void KO(int r2) {
        this.f = r2;
        d1.w("suggest", r2);
    }

    private void onLoginOut() {
        this.a = true;
        com.yy.hiyo.gamelist.home.presenter.suggestfriends.a r0 = this.l;
        if (r0 == null) goto L6;
        this.m.b(r0);
        this.l = null;
        return;
    }

    public static /* synthetic */ void tO(c r0) {
        r0.HO();
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a uO(c r0) {
        return r0.n;
    }

    static /* synthetic */ t vO(c r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.presenter.suggestfriends.a wO(c r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.presenter.suggestfriends.a xO(c r0, com.yy.hiyo.gamelist.home.presenter.suggestfriends.a r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void yO(c r0, int r1) {
        r0.KO(r1);
    }

    static /* synthetic */ boolean zO(c r0) {
        return r0.GO();
    }

    public void IO() {
        m.l("SuggestFriendsPresenter", "onHomeShow", new Object[0]);
        if (FO() == true) goto L5;
        return;
    L5:
        if (e.o() == false) goto L7;
        EO();
        return;
    L7:
        e.a(this.o);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.framework.core.d.SHOW_HOME_SUGGEST) goto L11;
        Object r4 = r3.obj;
        if (r4 != null) goto L7;
        return;
    L7:
        if (this.m != null) goto L9;
        this.m = (com.yy.hiyo.gamelist.base.listener.b) r4;
    L9:
        com.yy.base.taskexecutor.u.X(new a(this), 100);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a != com.yy.framework.core.e.r) goto L6;
        onLoginOut();
        return;
    }

    @KvoMethodAnnotation(name = "playInfoChange", sourceClass = GameInfoModuleData.class)
    public void onPlayInfoChange(com.yy.base.event.kvo.b r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.t() == null) goto L8;
        com.yy.base.taskexecutor.u.q(new d(this));
        return;
    }
}
