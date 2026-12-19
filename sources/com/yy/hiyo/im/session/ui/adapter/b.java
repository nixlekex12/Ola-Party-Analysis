package com.yy.hiyo.im.session.ui.adapter;

import androidx.databinding.ViewDataBinding;
import androidx.databinding.k;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.hiyo.im.session.model.i0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b extends c<d> {
    private Map<String, Integer> g;

    public b(t<List<d>> r1) {
        super(r1);
        this.g = new HashMap();
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public Map<Integer, Integer> e() {
        HashMap r0 = new HashMap(8);
        r0.put(0, Integer.valueOf(R.layout.im_contact_user_item));
        r0.put(1, Integer.valueOf(R.layout.im_contact_title_item));
        r0.put(2, Integer.valueOf(R.layout.im_add_friends_entrance));
        r0.put(3, Integer.valueOf(R.layout.im_contact_footer));
        r0.put(4, Integer.valueOf(R.layout.im_connect_contact_quiz_enter));
        r0.put(5, Integer.valueOf(R.layout.im_create_channel_entrance));
        r0.put(6, Integer.valueOf(R.layout.im_contact_time_division));
        r0.put(7, Integer.valueOf(R.layout.im_contact_divider));
        return r0;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public /* bridge */ /* synthetic */ void f(ViewDataBinding r1, e r2, int r3) {
        m(r1, (d) r2, r3);
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public void g() {
        super.g();
        this.g.clear();
        k<d> r0 = c();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L17;
        int r1 = 0;
    L8:
        if (r1 >= r0.size()) goto L18;
        d r2 = r0.get(r1);
        if ((r2 instanceof i0) == false) goto L12;
        this.g.put(((i0) r2).h(), Integer.valueOf(r1));
    L12:
        r1 = r1 + 1;
        goto L8
    L18:
        return;
    }

    public void m(ViewDataBinding r1, d r2, int r3) {
        r1.I(com.yy.hiyo.im.session.a.a, r2);
    }
}
