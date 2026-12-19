package com.yy.game.module.gameroom.topbar;

import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class j extends b<e> {
    public j(i r1, com.yy.framework.core.m r2) {
        super(r1, r2);
    }

    public void AO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((e) r0).h(r2);
        return;
    }

    public void BO(UserInfoKS r2) {
        ((e) this.c).i(r2);
    }

    public void CO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((e) r0).j(r2);
        return;
    }

    public void DO(UserInfoKS r2) {
        ((e) this.c).k(r2);
    }

    public void EO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((e) r0).l(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.h
    public void X1(long r2) {
        i r0 = this.d;
        if (r0 == null) goto L6;
        r0.X1(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.h
    public void d() {
        i r0 = this.d;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.h
    public void t2() {
        i r0 = this.d;
        if (r0 == null) goto L6;
        r0.t2();
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.b
    public View uO() {
        c r0 = new c(this);
        this.c = r0;
        return r0.a(this.mContext);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.yy.game.module.gameroom.topbar.b
    public View vO(GameInfo r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.w("TopBar2v2Controller", "create top bar with template is null", new Object[0]);
        return new d(this).a(this.mContext);
    L6:
        this.b = r5;
        com.yy.base.logger.m.l("TopBar2v2Controller", "create top bar with mCurrentType type: %s, mCurrentTemplate: %s", new Object[]{r5.toString(), this.b.toString()});
        if (r5.getRoomTemplate() != 1) goto L15;
        e r0 = (e) this.f.get(Integer.valueOf(r5.getScreenDire()));
        if (r0 == null) goto L11;
    L16:
        View r6 = r0.a(this.mContext);
        this.c = r0;
        return r6;
    L11:
        if (r5.getScreenDire() != 1) goto L13;
        r0 = new m(this);
    L14:
        this.f.put(Integer.valueOf(r5.getScreenDire()), r0);
        goto L16
    L13:
        r0 = new m(this);
        goto L14
    L15:
        r0 = new m(this);
        goto L16
    }

    public void wO(UserInfoKS r2) {
        ((e) this.c).e(r2);
    }

    public void xO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((e) r0).d(r2);
        return;
    }

    public void yO(UserInfoKS r2) {
        ((e) this.c).f(r2);
    }

    public void zO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((e) r0).g(r2);
        return;
    }
}
