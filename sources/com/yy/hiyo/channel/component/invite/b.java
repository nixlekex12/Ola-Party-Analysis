package com.yy.hiyo.channel.component.invite;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.invite.friend.g;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class b extends com.yy.appbase.ui.panel.a {
    private Context a;
    private h b;
    private View c;
    private SlidingTabLayout d;
    private YYViewPager f;
    private com.yy.hiyo.channel.component.invite.a g;
    private List<com.yy.hiyo.channel.component.invite.base.a> h;
    private InvitePanelFrom i;

    public static class a {
        public String a;
        public com.yy.hiyo.channel.component.invite.base.a b;

        public a(String r1, com.yy.hiyo.channel.component.invite.base.a r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public b(@NotNull h r2, @NotNull com.yy.hiyo.channel.component.invite.a r3) {
        super(r2.getContext());
        this.h = new ArrayList();
        this.i = InvitePanelFrom.NONE;
        this.a = r2.getContext();
        this.b = r2;
        this.g = r3;
        U();
    }

    private void U() {
        View r0 = View.inflate(this.a, R.layout.dialog_invite_friend_channel, null);
        this.c = r0;
        setContent(r0);
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        r1.width = -1;
        r1.height = w0.d(495.0f);
        r1.addRule(12);
        this.f = (YYViewPager) this.c.findViewById(R.id.invite_view_pager);
        this.d = (SlidingTabLayout) this.c.findViewById(R.id.invite_tabs);
        if ((this.b instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L5;
        this.c.setBackground(x0.e(R.drawable.bg_ffffffff_20top));
    L5:
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    private void V() {
        this.d.setTextSelectColor(Color.parseColor("#999999"));
        this.d.setUnderlineHeight(0.0f);
        this.d.setIndicatorHeight(0.0f);
    }

    private void setTabSelectStyle(int r10) {
        if (com.yy.appbase.abtest.newab.d.f0.matchB() == false) goto L7;
        if (r10 != 1) goto L6;
        this.d.setTextSelectColor(-6710887);
        this.d.setTextSize(w0.d(15.0f));
        this.d.setUnderlineHeight(0.5f);
        this.d.setIndicatorHeight(0.0f);
        return;
    L6:
        this.d.setTextSelectColor(x0.b(R.color.color_ffc102));
        this.d.setUnderlineHeight(0.5f);
        this.d.setIndicatorHeight(w0.d(3.0f));
        this.d.setTabCenterHorizontal(false);
        return;
    L7:
        h r0 = this.b;
        if ((r0 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L10;
        boolean r1 = ((InvitePresenter) r0.getPresenter(InvitePresenter.class)).Jf();
    L11:
        if (r1 == false) goto L13;
    L14:
        if (r10 != 1) goto L6;
        this.d.setTextSelectColor(Color.parseColor("#333333"));
        this.d.setTextSize(w0.d(15.0f));
        this.d.setUnderlineHeight(0.0f);
        this.d.setIndicatorHeight(0.0f);
        this.d.setTabCenterHorizontal(true);
        return;
    L13:
        if (this.i != InvitePanelFrom.CHANNEL_ACTIVITY) goto L6;
    L10:
        r1 = false;
        goto L11
    }

    public void W() {
        this.h.clear();
        List<a> r0 = this.g.a(this.b);
        if (r0 == null) goto L5;
        setTabSelectStyle(r0.size());
    L6:
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        if (r0 == null) goto L12;
        Iterator<a> r3 = r0.iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        a r4 = r3.next();
        r1.add(r4.a);
        r2.add(r4.b.getPage());
        this.h.add(r4.b);
    L12:
        this.d.setOnTabSelectListener(this.g.b());
        g r5 = new g(r2, r1);
        this.f.setAdapter(r5);
        this.d.setViewPager(this.f);
        this.d.setCurrentTab(0);
        return;
    L5:
        V();
        goto L6
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        Iterator<com.yy.hiyo.channel.component.invite.base.a> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onHide();
        goto L4
    L6:
        this.h.clear();
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        W();
        Iterator<com.yy.hiyo.channel.component.invite.base.a> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onShow();
        goto L4
    }

    public void setPanelFrom(InvitePanelFrom r1) {
        this.i = r1;
    }
}
