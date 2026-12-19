package com.yy.hiyo.channel.module.myjoined.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.o0;
import com.yy.hiyo.channel.base.service.u1;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class JoinedChannelsWindow extends DefaultWindow {
    private a a;
    private SimpleTitleBar b;
    private RecyclerView c;
    private CommonStatusLayout d;
    private com.yy.hiyo.channel.module.myjoined.ui.adapter.b f;
    private u1 g;

    public JoinedChannelsWindow(Context r2, a r3) {
        super(r2, r3, "SelfChatRoomWindow");
        this.f = new com.yy.hiyo.channel.module.myjoined.ui.adapter.b();
        this.g = new u1();
        this.a = r3;
        xc();
    }

    private /* synthetic */ void Ac(View r1) {
        a r2 = this.a;
        if (r2 == null) goto L6;
        r2.i0(this);
        return;
    }

    private /* synthetic */ void Bc(o0 r2) {
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.q0(r2);
        return;
    }

    public static /* synthetic */ void uc(JoinedChannelsWindow r0, o0 r1) {
        r0.Bc(r1);
    }

    public static /* synthetic */ void wc(JoinedChannelsWindow r0, View r1) {
        r0.Ac(r1);
    }

    private void xc() {
        View r0 = View.inflate(getContext(), R.layout.layout_joined_group_list_page_channel, getBaseLayer());
        this.b = (SimpleTitleBar) r0.findViewById(R.id.titlebar);
        this.c = (RecyclerView) r0.findViewById(R.id.rv_list);
        this.d = (CommonStatusLayout) r0.findViewById(R.id.common_status);
        this.b.C3(R.drawable.icon_nav_back, new b(this));
        this.b.setLeftTitle(x0.k(R.string.title_my_groups));
        this.c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.c.setAdapter(this.f);
        this.d.showLoading();
        this.f.v(new c(this));
    }

    public void Cc(List<o0> r3) {
        if (this.d.isShowLoading() == false) goto L5;
        this.d.hideLoading();
    L5:
        this.f.setData(r3);
        this.f.notifyDataSetChanged();
        this.g.d(r3, this.f);
    }
}
