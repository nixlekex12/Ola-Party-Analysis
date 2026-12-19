package com.yy.hiyo.bbs.bussiness.publish.mention;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.bussiness.publish.mention.data.TabId;
import com.yy.hiyo.bbs.bussiness.publish.mention.friend.FansPresenter;
import com.yy.hiyo.bbs.bussiness.publish.mention.friend.FollowPresenter;
import com.yy.hiyo.im.base.f;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PublishMentionWindow extends DefaultWindow {
    private f a;
    private List<com.yy.hiyo.bbs.bussiness.publish.mention.data.c> b;
    private com.yy.hiyo.bbs.bussiness.publish.mention.ui.c c;
    private SlidingTabLayout d;
    private YYViewPager f;
    private com.yy.hiyo.bbs.bussiness.publish.mention.friend.a g;
    private FollowPresenter h;
    private FansPresenter i;
    private com.yy.hiyo.bbs.bussiness.publish.mention.a j;

    class a implements View.OnClickListener {
        final /* synthetic */ PublishMentionWindow a;

        a(PublishMentionWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (PublishMentionWindow.uc(this.a) == null) goto L6;
            PublishMentionWindow.uc(this.a).Cu(r2);
            return;
        }
    }

    public PublishMentionWindow(Context r2, g0 r3, f r4, com.yy.hiyo.bbs.bussiness.publish.mention.a r5) {
        super(r2, r3, "FriendsListPage");
        this.b = new ArrayList();
        this.a = r4;
        this.j = r5;
        this.g = new com.yy.hiyo.bbs.bussiness.publish.mention.friend.a();
        this.h = new FollowPresenter();
        this.i = new FansPresenter();
        wc();
    }

    static /* synthetic */ f uc(PublishMentionWindow r0) {
        return r0.a;
    }

    private void wc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_publish_mention, getBarLayer(), true);
        this.d = (SlidingTabLayout) r0.findViewById(R.id.tab_layout);
        this.b.add(new com.yy.hiyo.bbs.bussiness.publish.mention.data.c(this.g.a(getContext(), this.j), x0.k(R.string.friends), TabId.FRIEND));
        this.b.add(new com.yy.hiyo.bbs.bussiness.publish.mention.data.c(this.h.e(getContext(), this.j), x0.k(R.string.title_bbs_publish_follow), TabId.FOLLOW));
        this.b.add(new com.yy.hiyo.bbs.bussiness.publish.mention.data.c(this.i.e(getContext(), this.j), x0.k(R.string.title_bbs_publish_fans), TabId.FANS));
        this.f = (YYViewPager) r0.findViewById(R.id.viewpager);
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.c r1 = new com.yy.hiyo.bbs.bussiness.publish.mention.ui.c();
        this.c = r1;
        r1.b(this.b);
        this.f.setAdapter(this.c);
        this.d.setViewPager(this.f);
        r0.findViewById(R.id.iv_back).setOnClickListener(new a(this));
        xc();
    }

    private void xc() {
        com.yy.hiyo.bbs.bussiness.publish.mention.friend.a r0 = this.g;
        if (r0 == null) goto L5;
        r0.request();
    L5:
        FansPresenter r1 = this.i;
        if (r1 == null) goto L8;
        r1.request();
    L8:
        FollowPresenter r2 = this.h;
        if (r2 == null) goto L12;
        r2.request();
        return;
    }

    public void Ac() {
        FansPresenter r0 = this.i;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
    }
}
