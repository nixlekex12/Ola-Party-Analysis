package com.yy.hiyo.channel.component.play.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.redpoint.ChannelRedPointManager;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class j extends YYConstraintLayout implements h {
    private g d;
    private RecyclerView f;
    private YYTextView g;
    private View h;
    private f i;
    private boolean j;
    private int k;
    private PrivilegeActData l;
    private PrivilegeActData m;
    private final boolean n;

    class a extends GridLayoutManager.b {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            if (j.s3(this.a) == null) goto L12;
            List<ActivityAction> r0 = j.s3(this.a).r();
            if (r0 != null) goto L7;
            return 1;
        L7:
            if (r0.isEmpty() == false) goto L9;
            return 1;
        L9:
            if ((r0.get(r3) instanceof PrivilegeActData) == false) goto L16;
            return 4;
        L16:
            return 1;
        L12:
            return 1;
        }
    }

    public j(Context r1, boolean r2) {
        super(r1);
        this.n = r2;
        t3(r1);
    }

    private PrivilegeActData getPrivilege() {
        if (this.l != null) goto L10;
        if (this.n == false) goto L7;
        PrivilegeActData r0 = new PrivilegeActData(x0.k(R.string.title_more_panel_activity_person), true);
    L8:
        this.l = r0;
        goto L10
    L7:
        r0 = new PrivilegeActData(x0.k(R.string.tips_privilege_tittle), false);
    L10:
        return this.l;
    }

    private PrivilegeActData getRoomActData() {
        if (this.m != null) goto L10;
        if (this.n == false) goto L7;
        PrivilegeActData r0 = new PrivilegeActData(x0.k(R.string.title_more_panel_activity_play), true);
    L8:
        this.m = r0;
        goto L10
    L7:
        r0 = new PrivilegeActData(x0.k(R.string.tips_act_tittle), false);
    L10:
        return this.m;
    }

    public static /* synthetic */ void r3(j r0, View r1) {
        r0.u3(r1);
    }

    static /* synthetic */ f s3(j r0) {
        return r0.i;
    }

    private void t3(Context r3) {
        View.inflate(getContext(), R.layout.voice_room_activity_list_panel_channel, this);
        this.g = (YYTextView) findViewById(R.id.tv_title);
        this.f = (RecyclerView) findViewById(R.id.rv_activity);
        this.h = findViewById(R.id.panel_shade);
        GridLayoutManager r0 = new GridLayoutManager(r3, 4);
        this.f.setLayoutManager(r0);
        f r4 = new f();
        this.i = r4;
        this.f.setAdapter(r4);
        r0.t(new a(this));
        setOnClickListener(new i(this));
        if (this.n == false) goto L6;
        ViewGroup.LayoutParams r5 = this.f.getLayoutParams();
        r5.height = w0.d(430.0f);
        this.f.setLayoutParams(r5);
        return;
    }

    private /* synthetic */ void u3(View r1) {
        g r2 = this.d;
        if (r2 == null) goto L6;
        r2.j();
        return;
    }

    public void destroy() {
        this.j = true;
        RecyclerView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setAdapter(null);
        if ((this.f.getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) this.f.getParent()).removeView(this.f);
    L7:
        setOnClickListener(null);
        this.d = null;
    }

    public View getPanel() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.play.activity.h
    public void qa(List<ActivityAction> r3, List<ActivityAction> r4) {
        if (this.i == null) goto L15;
        ArrayList r0 = new ArrayList();
        if (r3 != null) goto L7;
    L9:
        if (r4 != null) goto L11;
    L13:
        this.i.setData(r0);
        return;
    L11:
        if (r4.isEmpty() == true) goto L13;
        r0.add(getPrivilege());
        r0.addAll(r4);
        goto L13
    L7:
        if (r3.isEmpty() == true) goto L9;
        r0.add(getRoomActData());
        r0.addAll(r3);
        goto L9
    }

    public void setModel(int r3) {
        this.k = r3;
        if (r3 != 1) goto L6;
        setBackgroundColor(-1);
        this.h.setVisibility(8);
        int r4 = com.yy.base.utils.i.e("#999999");
        this.g.setTextColor(r4);
        this.i.u(r4);
        return;
    L6:
        if (this.n == false) goto L8;
        String r5 = "#fc1e1e26";
    L9:
        setBackgroundColor(com.yy.base.utils.i.e(r5));
        this.h.setVisibility(0);
        this.g.setTextColor(-1);
        this.i.u(x0.b(R.color.color_80ffffff));
        return;
    L8:
        r5 = "#e6272735";
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.play.activity.h
    public void setOnItemClick(b r2) {
        this.i.v(r2);
    }

    public void setPresenter(g r1) {
        this.d = r1;
        if (r1 == null) goto L6;
        r1.fd(this);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((g) r1);
    }

    public void setTitleVisibility(int r2) {
        this.g.setVisibility(r2);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public void v3() {
        ChannelRedPointManager.INSTANCE.onPanelShow();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.G5();
    }
}
