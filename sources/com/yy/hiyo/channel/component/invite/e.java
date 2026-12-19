package com.yy.hiyo.channel.component.invite;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import com.yy.hiyo.channel.component.invite.friend.viewholder.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class e extends com.yy.appbase.ui.panel.a implements h.b {
    private View a;
    private RecyclerView b;
    private me.drakeet.multitype.f c;
    private List<Object> d;
    private g f;
    private com.yy.hiyo.channel.component.invite.friend.b g;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (e.V(this.a) == null) goto L6;
            e.V(this.a).c();
            return;
        }
    }

    public e(Context r1) {
        super(r1);
        this.d = new ArrayList();
        W();
        Z();
    }

    public static /* synthetic */ void U(e r0, Boolean r1) {
        r0.X(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b V(e r0) {
        return r0.g;
    }

    private void W() {
        View r0 = View.inflate(this.mContext, R.layout.dialog_platfom_invite_panel, null);
        this.a = r0;
        setContent(r0);
        this.b = (RecyclerView) this.a.findViewById(R.id.rv_platform_list);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(this.d);
        this.c = r1;
        this.b.setAdapter(r1);
        this.b.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        if ((this.b.getItemAnimator() instanceof y) == false) goto L5;
        ((y) this.b.getItemAnimator()).setSupportsChangeAnimations(false);
    L5:
        findViewById(R.id.iv_platform_close).setOnClickListener(new a(this));
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        r2.width = -1;
        r2.height = w0.d(170.0f);
        r2.addRule(12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    private /* synthetic */ void X(Boolean r2) {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.f.c();
        if (r2 == null) goto L5;
        boolean r3 = r2.booleanValue();
    L6:
        r0.d(r3);
        this.d.add(r0);
        this.c.notifyDataSetChanged();
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void Y() {
        this.d.clear();
        this.f.e(new d(this));
    }

    private void Z() {
        this.c.w(com.yy.hiyo.channel.base.bean.invite.c.class, h.u(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.h.b
    public void a(int r2) {
        com.yy.hiyo.channel.component.invite.friend.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.W(r2);
        return;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        Y();
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.h.b
    public void p() {
        com.yy.hiyo.channel.component.invite.friend.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    public void setFriendInviteBehavior(g r1) {
        this.f = r1;
    }

    public void setListCallback(com.yy.hiyo.channel.component.invite.friend.b r1) {
        this.g = r1;
    }
}
