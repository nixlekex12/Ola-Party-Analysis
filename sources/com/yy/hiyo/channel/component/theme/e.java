package com.yy.hiyo.channel.component.theme;

import android.content.Context;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.mvp.base.g;

/* JADX INFO: loaded from: classes7.dex */
public class e implements g {
    private VoiceRoomThemeHandler a;
    private final YYFrameLayout b;
    private a c;

    public e(Context r2) {
        this.b = new YYFrameLayout(r2);
    }

    public e(YYFrameLayout r1) {
        this.b = r1;
    }

    public static /* synthetic */ void a(e r0, com.yy.hiyo.channel.base.bean.theme.a r1) {
        r0.h(r1);
    }

    public static /* synthetic */ void b(e r0, ThemeItemBean r1) {
        r0.i(r1);
    }

    private void d() {
        if (this.c.B() != 22) goto L5;
        boolean r0 = true;
    L6:
        this.b.setTag(R.id.tag_use_festival_bg_view, Boolean.valueOf(r0));
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void e() {
        this.c.Q9().j(this.c.getMvpContext().G2(), new c(this));
    }

    private void f() {
        this.a = new VoiceRoomThemeHandler(this.b);
    }

    private void g() {
        this.c.f0().j(this.c.getMvpContext().G2(), new d(this));
    }

    private /* synthetic */ void h(com.yy.hiyo.channel.base.bean.theme.a r2) {
        VoiceRoomThemeHandler r0 = this.a;
        if (r0 == null) goto L8;
        if (r2 != null) goto L6;
        r0.k();
        return;
    L6:
        r0.l(r2);
        return;
    }

    private /* synthetic */ void i(ThemeItemBean r2) {
        VoiceRoomThemeHandler r0 = this.a;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.m(r2);
        return;
    L8:
        return;
    }

    FrameLayout c() {
        return this.b;
    }

    public void j() {
        this.c = null;
        VoiceRoomThemeHandler r1 = this.a;
        if (r1 == null) goto L10;
        r1.h();
        this.a = null;
    L10:
        this.b.removeAllViews();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.e("ThemeView", e);
    }

    public void k(boolean r2) {
        VoiceRoomThemeHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    public void l() {
        VoiceRoomThemeHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    public void m(a r2) {
        if (this.c != r2) goto L5;
        return;
    L5:
        this.c = r2;
        d();
        f();
        e();
        g();
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
