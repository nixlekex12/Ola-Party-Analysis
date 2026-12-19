package com.yy.game.module.gameroom.topbar;

import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class k extends b<f> {
    public k(i r1, com.yy.framework.core.m r2) {
        super(r1, r2);
        this.d = r1;
    }

    public void AO(long r2, boolean r4) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).f(r2, r4);
        return;
    }

    public void BO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).d(r2);
        return;
    }

    public void CO(String r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).g(r2);
        return;
    }

    public void DO(String r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).i(r2);
        return;
    }

    public void EO(UserInfoKS r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).j(r2);
        return;
    }

    public void FO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).k(r2);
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
        d r0 = new d(this);
        this.c = r0;
        return r0.a(this.mContext);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.yy.game.module.gameroom.topbar.b
    public View vO(GameInfo r6) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.w("TopBarController", "create top bar with template is null", new Object[0]);
        return new d(this).a(this.mContext);
    L6:
        this.b = r6;
        com.yy.base.logger.m.l("TopBarController", "create top bar with mCurrentType type: %s, mCurrentTemplate: %s", new Object[]{r6.toString(), this.b.toString()});
        if (r6.getRoomTemplate() != 1) goto L17;
        f r0 = (f) this.f.get(Integer.valueOf(r6.getScreenDire()));
        if (r0 == null) goto L11;
    L18:
        View r7 = r0.a(this.mContext);
        this.c = r0;
        return r7;
    L11:
        if (r6.getScreenDire() != 1) goto L14;
        r0 = new l(this);
    L16:
        this.f.put(Integer.valueOf(r6.getScreenDire()), r0);
        goto L18
    L14:
        if (r6.getScreenDire() != 2) goto L16;
        r0 = new g(this);
        goto L16
    L17:
        r0 = new d(this);
        goto L18
    }

    public void wO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).b(r2);
        return;
    }

    public void xO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).c(r2);
        return;
    }

    public void yO(UserInfoKS r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).h(r2);
        return;
    }

    public void zO(boolean r2) {
        TopBar r0 = this.c;
        if (r0 == 0) goto L6;
        ((f) r0).e(r2);
        return;
    }
}
