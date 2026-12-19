package com.yy.game.module.gameroom.topbar;

import android.view.View;
import com.yy.game.module.gameroom.topbar.a;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<TopBar extends a> extends com.yy.game.gamemodule.base.ui.a implements h {
    GameInfo b;
    TopBar c;
    i d;
    final HashMap<Integer, TopBar> f;

    public b(i r1, com.yy.framework.core.m r2) {
        super(r1, r2);
        this.f = new HashMap();
        this.d = r1;
    }

    public a tO() {
        return this.c;
    }

    public abstract View uO();

    public abstract View vO(GameInfo r1);
}
