package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameRule;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.yy.hiyo.channel.cbase.widget.e {
    private d a;
    private e b;
    private l c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide.a$a, reason: collision with other inner class name */
    class C1666a extends l.f {
        final /* synthetic */ a a;

        C1666a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(l r1, boolean r2) {
        }
    }

    public a(e r1) {
        this.b = r1;
    }

    public l a(Context r6, GameInfo r7, String r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        d r0 = new d(r6);
        this.a = r0;
        r0.setCallback(this);
        if (r.f(r7.getGameRuleList()) == true) goto L13;
        ArrayList r1 = new ArrayList();
        Iterator<GameRule> r2 = r7.getGameRuleList().iterator();
    L9:
        if (r2.hasNext() == false) goto L11;
        GameRule r3 = r2.next();
        com.yy.hiyo.channel.cbase.model.bean.b r4 = new com.yy.hiyo.channel.cbase.model.bean.b();
        r4.e(r3.getBgUrl());
        r4.f(r3.getContent());
        r4.g(r3.getTitle());
        r1.add(r4);
        goto L9
    L11:
        c(r7.getRuleBgUrl(), r7.getGameBColor());
        d(r1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033117").p("function_id", "rule_pg_show").p("room_id", r8));
    L13:
        if (this.c != null) goto L15;
        l r9 = new l(r6);
        this.c = r9;
        r9.setShowAnim(r9.createLeftShowAnimation());
        l r10 = this.c;
        r10.setHideAnim(r10.createRightHideAnimation());
        this.c.setListener(new C1666a(this));
    L15:
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -1);
        this.c.setContent(this.a, r11);
        return this.c;
    }

    public l b() {
        return this.c;
    }

    public void c(String r2, String r3) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.qc(r2, r3);
        return;
    }

    public void d(List<com.yy.hiyo.channel.cbase.model.bean.b> r2) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.wc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.e
    public void onClose() {
        e r0 = this.b;
        if (r0 == null) goto L6;
        r0.A1();
        return;
    }
}
