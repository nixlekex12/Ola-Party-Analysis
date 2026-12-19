package com.yy.hiyo.im.session.ui.window;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView;
import android.widget.EditText;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.im.session.databinding.o0;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class SearchFriendWindow extends DefaultWindow {
    private o0 a;
    private com.yy.hiyo.im.session.interfaces.e b;
    private SearchFriendViewModel c;
    private PullToRefreshListView d;
    private com.yy.appbase.ui.widget.b f;
    private CommonStatusLayout g;
    private com.yy.hiyo.im.session.ui.adapter.f h;
    private EditText i;
    private YYRelativeLayout j;
    private YYTextView k;

    class a extends com.yy.appbase.ui.widget.b {
        final /* synthetic */ SearchFriendWindow m;

        a(SearchFriendWindow r1, CommonStatusLayout r2) {
            this.m = r1;
            super(r2);
        }

        @Override // com.yy.appbase.ui.widget.b, android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            if (r2 != 1) goto L6;
            a0.a((Activity) this.m.getContext());
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ SearchFriendWindow a;

        b(SearchFriendWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (SearchFriendWindow.uc(this.a) == null) goto L6;
            SearchFriendWindow.uc(this.a).ZD(r2);
            return;
        }
    }

    public SearchFriendWindow(Context r2, SearchFriendViewModel r3, g0 r4, com.yy.hiyo.im.session.interfaces.e r5) {
        super(r2, r4, "SearchFriend");
        this.b = r5;
        this.c = r3;
        wc();
        setEnableSwipeGesture(true);
    }

    static /* synthetic */ com.yy.hiyo.im.session.interfaces.e uc(SearchFriendWindow r0) {
        return r0.b;
    }

    private void wc() {
        o0 r0 = (o0) androidx.databinding.g.e(LayoutInflater.from(getContext()), R.layout.im_search_friend_page, getBaseLayer(), true);
        this.a = r0;
        this.d = r0.E;
        CommonStatusLayout r1 = r0.H;
        this.g = r1;
        a r2 = new a(this, r1);
        this.f = r2;
        r2.b(this.c.zf());
        this.d.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.d.setOnScrollListener(this.f);
        this.d.setOnRefreshListener(this.c.Af());
        this.a.N(new b(this));
        this.a.O(this.c);
        this.c.Mf(this.d);
        this.c.Nf(this.g);
        o0 r3 = this.a;
        SearchFriendViewModel r4 = this.c;
        com.yy.hiyo.im.session.ui.adapter.f r5 = new com.yy.hiyo.im.session.ui.adapter.f(r4, r4.Bf());
        this.h = r5;
        r3.M(r5);
        o0 r6 = this.a;
        this.i = r6.A;
        this.j = r6.G;
        this.k = r6.M;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.hiyo.im.session.ui.adapter.f r0 = this.h;
        if (r0 == null) goto L5;
        r0.h();
    L5:
        EditText r1 = this.i;
        if (r1 == null) goto L9;
        r1.setOnEditorActionListener(null);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        a0.a((Activity) getContext());
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(48);
        if (this.h.getCount() != 0) goto L6;
        this.a.A.requestFocus();
        a0.e((Activity) getContext(), this.a.A);
        return;
    }
}
