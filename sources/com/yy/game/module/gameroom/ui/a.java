package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private Activity a;
    private RelativeLayout b;
    private View c;
    protected g d;

    public a(Activity r1, RelativeLayout r2) {
        this.a = r1;
        this.b = r2;
    }

    private void i(GameInfo r2) {
        g r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.Hq() != null) goto L8;
        return;
    L8:
        if (this.c != null) goto L10;
        this.c = this.d.Hq().BO(r2);
    L10:
        View r3 = this.c;
        if (r3 != null) goto L13;
    L15:
        this.b.addView(this.c);
        return;
    L13:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L15;
        ((ViewGroup) this.c.getParent()).removeView(this.c);
        goto L15
    }

    public RelativeLayout e() {
        return this.b;
    }

    public Activity f() {
        return this.a;
    }

    public void g(boolean r1) {
    }

    public void h(g r1) {
        this.d = r1;
    }

    public void j(EmojiBean r1) {
    }

    public void k(EmojiBean r1) {
    }

    public void l(GameInfo r1) {
        i(r1);
    }
}
