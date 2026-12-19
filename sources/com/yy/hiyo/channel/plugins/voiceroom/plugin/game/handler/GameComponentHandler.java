package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler;

import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameComponentLocationBean;
import com.yy.hiyo.game.service.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class GameComponentHandler {
    Map<String, GameComponentLocationBean> a;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ComponentName {
    }

    public GameComponentHandler() {
        this.a = new HashMap();
    }

    public void a() {
        this.a.clear();
    }

    @Nullable
    public CocoViewBean b(String r4) {
        GameComponentLocationBean r5 = this.a.get(r4);
        if (r5 != null) goto L6;
        m.l("GameComponentHandler", "don't have this component", new Object[0]);
        return null;
    L6:
        int[] r1 = {r5.getPointx(), r5.getPointy()};
        if (m.o() == true) goto L9;
        m.o();
    L9:
        CocoViewBean r6 = ((f) ServiceManagerProxy.d().U(f.class)).UC(r1, r5.getWidth(), r5.getHeight());
        if (g.f == true) goto L12;
    L14:
        return r6;
    L12:
        if (m.o() == true) goto L14;
        m.o();
        goto L14
    }

    public void c(String r2, GameComponentLocationBean r3) {
        this.a.put(r2, r3);
    }
}
