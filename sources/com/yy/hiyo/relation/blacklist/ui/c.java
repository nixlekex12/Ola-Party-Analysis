package com.yy.hiyo.relation.blacklist.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends BaseAdapter {
    private final Context a;
    private final List<com.yy.hiyo.relation.base.blacklist.data.a> b;

    static /* synthetic */ class a {
    }

    private static class b {
        CircleImageView a;
        TextView b;
        TextView c;
        YYTextView d;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    public c(Context r1) {
        this.a = r1;
        this.b = new ArrayList();
    }

    public static /* synthetic */ void a(c r0, com.yy.hiyo.relation.base.blacklist.data.a r1, View r2) {
        r0.e(r1, r2);
    }

    public static /* synthetic */ void b(c r0, com.yy.hiyo.relation.base.blacklist.data.a r1, View r2) {
        r0.d(r1, r2);
    }

    private /* synthetic */ void d(com.yy.hiyo.relation.base.blacklist.data.a r1, View r2) {
        g(r1);
    }

    private /* synthetic */ void e(com.yy.hiyo.relation.base.blacklist.data.a r1, View r2) {
        f(r1);
    }

    private void f(com.yy.hiyo.relation.base.blacklist.data.a r4) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        j1.e(this.a, x0.k(R.string.check_network_and_retry));
        return;
    L6:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Gf(r4.b().uid, null, null);
    }

    private void g(com.yy.hiyo.relation.base.blacklist.data.a r4) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4.b().uid));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.t()));
        r0.setSource(9);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    public com.yy.hiyo.relation.base.blacklist.data.a c(int r2) {
        return this.b.get(r2);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int r1) {
        return c(r1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r7, View r8, ViewGroup r9) {
        if (r8 != null) goto L5;
        b r10 = new b(null);
        View r11 = LayoutInflater.from(this.a).inflate(R.layout.layout_user_blacklist_item, r9, false);
        r10.a = (CircleImageView) r11.findViewById(R.id.bl_portrait_headIcon);
        r10.c = (TextView) r11.findViewById(R.id.tv_name);
        r10.b = (TextView) r11.findViewById(R.id.black_time_txt);
        r10.d = (YYTextView) r11.findViewById(R.id.bl_delete);
        r11.setTag(r10);
        b r12 = r10;
        r8 = r11;
    L6:
        final com.yy.hiyo.relation.base.blacklist.data.a r13 = c(r7);
        r8.setOnClickListener(new com.yy.hiyo.relation.blacklist.ui.a(this, r13));
        r12.d.setOnClickListener(new com.yy.hiyo.relation.blacklist.ui.b(this, r13));
        if (r13 == null) goto L9;
        r12.c.setText(r13.b().nick);
        r12.b.setText(p1.p(x0.k(R.string.block_time), new Object[]{com.yy.base.utils.d.a.a(r13.a().getTimestamp(), "yyyyMMdd")}));
        com.yy.base.imageloader.g.Q(r12.a, r13.b().avatar + x1.s(75));
    L9:
        return r8;
    L5:
        r12 = (b) r8.getTag();
        goto L6
    }

    public void h(List<com.yy.hiyo.relation.base.blacklist.data.a> r2) {
        this.b.clear();
        this.b.addAll(r2);
        notifyDataSetChanged();
    }
}
