package com.yy.game.main.model.gamesource;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class f implements g, com.yy.hiyo.game.source.b {
    private e a;
    private h b;
    private int c;
    private boolean d;
    private boolean e;

    public f(h r1) {
        this.b = r1;
    }

    private boolean d() {
        if (this.e == false) goto L6;
        return false;
    L6:
        if (com.yy.hiyo.game.source.a.a(this.b) == true) goto L9;
        return false;
    L9:
        if ((GameVersion.a.G() / 1048576) > d1.l("game_source_limit_size", CrashConfig.DEFAULT_MAX_NO_OF_LINES)) goto L12;
        m.l("GameSourceDialogPresenter", "canShow total size", new Object[0]);
        return false;
    L12:
        return true;
    }

    private void e() {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.e();
        this.a = null;
        return;
    }

    private void f() {
        if (this.a != null) goto L6;
        e r0 = new e(this);
        this.a = r0;
        this.b.x(r0);
        this.e = true;
        d1.x("key_game_source_tips_last_time", System.currentTimeMillis());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "storage_pop_show"));
        return;
    }

    @Override // com.yy.hiyo.game.source.b
    public void a() {
        int r0 = this.c + 1;
        this.c = r0;
        if (r0 > 2) goto L5;
        return;
    L5:
        if (d() == false) goto L9;
        f();
        return;
    }

    @Override // com.yy.hiyo.game.source.b
    public void b() {
        e();
        this.d = false;
    }

    @Override // com.yy.game.main.model.gamesource.g
    public void c(boolean r11) {
        e();
        m.l("GameSourceDialogPresenter", "onDismiss selectNotNotify: %b", new Object[]{Boolean.valueOf(r11)});
        d1.u("key_game_source_not_tips", r11);
        if (r11 == false) goto L6;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "storage_pop_never").p("sort_size", "" + (GameVersion.a.G() / 1048576)));
    L6:
        if (this.d == false) goto L8;
        v.r().a(com.yy.appbase.a.t);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "storage_pop_enter").p("sort_size", "" + (GameVersion.a.G() / 1048576)));
    L8:
        this.d = false;
    }

    @Override // com.yy.game.main.model.gamesource.g
    public void onClick() {
        e();
        this.d = true;
    }
}
