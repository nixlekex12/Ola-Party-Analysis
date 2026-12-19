package com.yy.hiyo.gamelist.home;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public class o implements r, r.a {
    private final CopyOnWriteArraySet<r.a> a;

    public o() {
        this.a = new CopyOnWriteArraySet();
    }

    private static boolean i(String r3) {
        com.yy.appbase.service.s r0 = (com.yy.appbase.service.s) ServiceManagerProxy.d().U(com.yy.appbase.service.s.class);
        if (r0.Wx() == true) goto L5;
    L8:
        return false;
    L5:
        if (r0.YJ(r3) == false) goto L8;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_forbid_game_to_minor, 0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_per_bubble_show").p("gid", r3));
        return true;
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void a(List<? extends com.yy.hiyo.gamelist.base.bean.d> r3) {
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3);
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.r
    public void addHomeListObserver(r.a r2) {
        this.a.add(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void d() {
        com.yy.base.logger.m.l("FTHomePage.List HomeMainLifeCycleManager", "onHomeInit", new Object[0]);
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void f(boolean r4) {
        com.yy.base.logger.m.l("FTHomePage.List HomeMainLifeCycleManager", "onHomeShown isFirstShow %b", new Object[]{Boolean.valueOf(r4)});
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().f(r4);
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void g(com.yy.hiyo.gamelist.base.bean.d r4) {
        com.yy.base.logger.m.l("FTHomePage.List HomeMainLifeCycleManager", "onHomeCardClicked %s", new Object[]{r4});
        if (i(r4.getId()) == false) goto L5;
        return;
    L5:
        Iterator<r.a> r0 = this.a.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().g(r4);
        goto L7
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void h() {
        com.yy.base.logger.m.l("FTHomePage.List HomeMainLifeCycleManager", "onHomeHidden", new Object[0]);
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().h();
        goto L4
    }

    public void j(r.a r2) {
        this.a.remove(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void onBindViewHolder(@NonNull com.yy.hiyo.gamelist.home.adapter.c r3, int r4) {
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onBindViewHolder(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void onCreateViewHolder(@Nonnull com.yy.hiyo.gamelist.home.adapter.c r3) {
        Iterator<r.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onCreateViewHolder(r3);
        goto L4
    }
}
