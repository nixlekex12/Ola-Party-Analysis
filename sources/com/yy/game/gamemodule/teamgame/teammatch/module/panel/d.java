package com.yy.game.gamemodule.teamgame.teammatch.module.panel;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.weight.viewpager.YYViewPager;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class d extends l implements com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g {
    private Context a;
    private View b;
    private SlidingTabLayout c;
    private YYViewPager d;
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.a f;
    private g g;
    private boolean h;

    class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            if (r3 != 1) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_share_room_click").p("game_id", d.V(this.a).t()));
            return;
        }
    }

    public d(Context r1, boolean r2, String r3) {
        super(r1);
        this.a = r1;
        this.h = r2;
        this.g = new g(this, r1, r3);
        X();
    }

    public static /* synthetic */ void U(d r0) {
        r0.Y();
    }

    static /* synthetic */ g V(d r0) {
        return r0.g;
    }

    private void W() {
        int r1 = -1;
        if (this.h == false) goto L5;
        int r0 = w0.d(230.0f);
    L7:
        if (this.h == true) goto L10;
        r1 = w0.d(495.0f);
    L10:
        int r2 = 12;
        if (this.h == true) goto L13;
    L16:
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        r3.width = r0;
        r3.height = r1;
        r3.addRule(r2);
        this.b.setLayoutParams(r3);
        if (this.h == true) goto L19;
        Animation r4 = createBottomShowAnimation();
        Animation r5 = createBottomHideAnimation();
    L23:
        setShowAnim(r4);
        setHideAnim(r5);
        return;
    L19:
        if (e0.f() == false) goto L21;
        r4 = createRightShowAnimation();
        r5 = createRightHideAnimation();
        goto L23
    L21:
        r4 = createLeftShowAnimation();
        r5 = createLeftHideAnimation();
        goto L23
    L13:
        if (e0.f() == false) goto L15;
        r2 = 11;
        goto L16
    L15:
        r2 = 9;
        goto L16
    L5:
        r0 = -1;
        goto L7
    }

    private void X() {
        View r0 = View.inflate(this.a, R.layout.layout_game_share, null);
        this.b = r0;
        setContent(r0);
        W();
        this.d = (YYViewPager) this.b.findViewById(R.id.share_view_pager);
        this.c = (SlidingTabLayout) this.b.findViewById(R.id.share_tabs);
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.a r1 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.a(this.g.u());
        this.f = r1;
        this.d.setAdapter(r1);
        this.c.setViewPager(this.d);
        this.d.addOnPageChangeListener(new a(this));
        u.r(new c(this), 300);
    }

    private /* synthetic */ void Y() {
        this.g.C();
        this.g.D();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g
    public void C(List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b> r3) {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.a r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b(1) != null) goto L7;
        return;
    L7:
        if (this.f.b(1).a == null) goto L12;
        ((com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.c) this.f.b(1).a).setItems(r3);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g
    public void H() {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.a r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b(1) != null) goto L7;
        return;
    L7:
        if (this.f.b(1).a == null) goto L12;
        ((com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.c) this.f.b(1).a).jc();
        return;
    }

    public void Z(Set<Long> r2) {
        this.g.y(r2);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g
    public void n(int r2, int r3) {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.a r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b(r2) != null) goto L7;
        return;
    L7:
        if (this.f.b(r2).a == null) goto L12;
        ((com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a) this.f.b(r2).a).hc(r3);
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        this.g.E();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        this.g.F();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g
    public void r(List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> r3) {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.a r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b(0) != null) goto L7;
        return;
    L7:
        if (this.f.b(0).a == null) goto L12;
        ((com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.e) this.f.b(0).a).setItems(r3);
        return;
    }

    public void setInviteFriendContainer(TeamInviteServicesController.InviteFriendContainer r2) {
        this.g.r(r2);
    }

    public void setItemClick(com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f r2) {
        this.g.G(r2);
    }
}
