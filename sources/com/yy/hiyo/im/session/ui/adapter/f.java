package com.yy.hiyo.im.session.ui.adapter;

import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.g0;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class f extends c<SearchFriend> {
    private SearchFriendViewModel g;

    public f(SearchFriendViewModel r1, t<List<SearchFriend>> r2) {
        super(r2);
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public Map<Integer, Integer> e() {
        HashMap r0 = new HashMap();
        r0.put(0, Integer.valueOf(R.layout.im_friend_item));
        r0.put(1, Integer.valueOf(R.layout.im_search_friend_title_item));
        return r0;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public /* bridge */ /* synthetic */ void f(ViewDataBinding r1, e r2, int r3) {
        m(r1, (SearchFriend) r2, r3);
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    protected void i(ViewDataBinding r1) {
        super.i(r1);
    }

    public void m(ViewDataBinding r2, SearchFriend r3, int r4) {
        if (this.g != null) goto L5;
        this.g = (SearchFriendViewModel) g0.a((FragmentActivity) r2.getRoot().getContext()).a(SearchFriendViewModel.class);
    L5:
        r2.I(com.yy.hiyo.im.session.a.a, r3);
        r2.I(65, this.g);
    }
}
