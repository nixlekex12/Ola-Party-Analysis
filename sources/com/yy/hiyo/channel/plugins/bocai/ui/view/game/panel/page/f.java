package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import androidx.lifecycle.Lifecycle;
import com.yy.hiyo.mvp.base.x;

/* JADX INFO: loaded from: classes7.dex */
public class f implements h {
    protected com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f a;
    protected x b;
    private boolean c;

    public f() {
        this.b = new x();
        this.c = false;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void a(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r2) {
        this.a = null;
        this.b.E0(Lifecycle.Event.ON_PAUSE);
        this.b.E0(Lifecycle.Event.ON_STOP);
        this.b.E0(Lifecycle.Event.ON_DESTROY);
        this.c = false;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void b(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r2) {
        this.c = true;
        this.a = r2;
        this.b.E0(Lifecycle.Event.ON_START);
        this.b.E0(Lifecycle.Event.ON_RESUME);
    }

    public boolean c() {
        return this.c;
    }
}
