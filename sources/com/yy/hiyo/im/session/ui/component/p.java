package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.lifecycle.LiveData;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.hiyo.im.session.databinding.h0;
import com.yy.hiyo.im.session.viewmodel.FriendListViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class p implements com.yy.hiyo.im.session.interfaces.c {
    private View a;
    private PullToRefreshListView b;
    private com.yy.hiyo.im.session.ui.adapter.b c;

    /* JADX WARN: Multi-variable type inference failed */
    public p(Context r3, ViewGroup r4, FriendListViewModel r5) {
        h0 r6 = (h0) androidx.databinding.g.e(LayoutInflater.from(r3), R.layout.im_friend_list_component, r4, false);
        this.a = r6.getRoot();
        PullToRefreshListView r7 = r6.A;
        this.b = r7;
        r7.setMode(PullToRefreshBase.Mode.DISABLED);
        com.yy.hiyo.im.session.ui.adapter.b r8 = new com.yy.hiyo.im.session.ui.adapter.b(r5.sf());
        this.c = r8;
        r6.M(r8);
        ((ListView) this.b.getRefreshableView()).setSelector(android.R.color.transparent);
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public View getRoot() {
        return this.a;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
        com.yy.hiyo.im.session.ui.adapter.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if (r0 != null) goto L5;
    L23:
        com.yy.base.logger.m.o();
        return;
    L5:
        if ((r0 instanceof q2) == false) goto L23;
        r2 r1 = ((q2) r0).a();
        if (r1 == null) goto L23;
        if (r1.e != 1) goto L23;
        com.yy.hiyo.im.session.ui.adapter.b r2 = this.c;
        if (r2 != null) goto L13;
        return;
    L13:
        if (r2.c() == null) goto L26;
        int r3 = this.c.c().size();
        if (r3 != 1) goto L19;
        androidx.databinding.k<com.yy.hiyo.im.session.ui.adapter.d> r4 = this.c.c();
        com.yy.hiyo.im.session.model.m r7 = new com.yy.hiyo.im.session.model.m();
    L17:
        r4.add(1, r7);
        this.c.notifyDataSetChanged();
    L18:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028337").p("function_id", "ent_show").p("ent_id", "2"));
        return;
    L19:
        if (r3 > 1) goto L21;
        return;
    L21:
        if ((this.c.c().get(1) instanceof com.yy.hiyo.im.session.model.m) == true) goto L18;
        r4 = this.c.c();
        r7 = new com.yy.hiyo.im.session.model.m();
        goto L17
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* synthetic */ void setPageCallback(LiveData r1) {
        com.yy.hiyo.im.session.interfaces.b.a(this, r1);
    }
}
