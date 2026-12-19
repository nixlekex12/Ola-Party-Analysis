package com.yy.hiyo.channel.component.invite.online;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.z0;
import com.yy.hiyo.channel.component.invite.online.search.ui.OnlineUserSearchDialog;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class l extends com.yy.appbase.ui.panel.a {
    private PageMvpContext a;
    private View b;
    private SlidingTabLayout c;
    private RecycleImageView d;
    private YYViewPager f;
    private YYLinearLayout g;
    private OnlineUserSearchDialog h;
    private com.yy.hiyo.channel.component.invite.online.handler.d i;
    private List<com.yy.hiyo.channel.component.invite.base.a> j;
    private com.yy.hiyo.channel.component.invite.online.search.d k;
    private boolean l;
    private d m;

    class a implements View.OnClickListener {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            l.W(this.a, true);
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 >= 0) goto L4;
            return;
        L4:
            if (r2 < l.X(this.a).size()) goto L6;
            return;
        L6:
            if ((l.X(this.a).get(r2) instanceof i) == true) goto L8;
            return;
        L8:
            if (((i) l.X(this.a).get(r2)).r == true) goto L10;
            return;
        L10:
            if (l.Y(this.a) == null) goto L17;
            l.Y(this.a).a();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ l a;

        class a implements com.yy.hiyo.channel.component.invite.online.search.d {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.invite.online.search.d
            public void a() {
                l.b0(this.a.a, null);
            }

            @Override // com.yy.hiyo.channel.component.invite.online.search.d
            public void b(long r2) {
                if (l.c0(this.a.a) == null) goto L6;
                l.c0(this.a.a).b(r2);
                return;
            }

            @Override // com.yy.hiyo.channel.component.invite.online.search.d
            public /* synthetic */ void c(z0 r1) {
                com.yy.hiyo.channel.component.invite.online.search.c.b(this, r1);
            }
        }

        c(l r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if ((this.a.getContext() instanceof FragmentActivity) == false) goto L6;
            ((FragmentActivity) this.a.getContext()).getWindow().setSoftInputMode(48);
            l.b0(this.a, new OnlineUserSearchDialog((FragmentActivity) this.a.getContext(), new a(this)));
            l.Z(this.a).T();
            com.yy.hiyo.channel.component.invite.online.search.a.a.h();
            return;
        }
    }

    public interface d {
        void a();
    }

    public static class e {

        @StringRes
        public int a;
        public com.yy.hiyo.channel.component.invite.base.a b;
        public LiveData<Long> c;

        public e(int r1, com.yy.hiyo.channel.component.invite.base.a r2, LiveData<Long> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public l(Context r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1);
        this.j = new ArrayList();
        this.l = false;
        this.a = PageMvpContext.k.c(this);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        f0(null);
    }

    public static /* synthetic */ void U(l r0, View r1) {
        r0.i0(r1);
    }

    public static /* synthetic */ void V(l r0, int r1, e r2, Long r3) {
        r0.h0(r1, r2, r3);
    }

    static /* synthetic */ void W(l r0, boolean r1) {
        r0.hide(r1);
    }

    static /* synthetic */ List X(l r0) {
        return r0.j;
    }

    static /* synthetic */ d Y(l r0) {
        return r0.m;
    }

    static /* synthetic */ OnlineUserSearchDialog Z(l r0) {
        return r0.h;
    }

    static /* synthetic */ OnlineUserSearchDialog b0(l r0, OnlineUserSearchDialog r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.online.search.d c0(l r0) {
        return r0.k;
    }

    private void d0(final e r4, final int r5) {
        r4.c.j(this.a.G2(), new j(this, r5, r4));
    }

    private void g0() {
        this.b.setOnClickListener(new a(this));
        this.f.addOnPageChangeListener(new b(this));
        this.d.setOnClickListener(new c(this));
    }

    private /* synthetic */ void h0(int r6, e r7, Long r8) {
        if (r8 == null) goto L4;
        long r0 = r8.longValue();
    L5:
        TextView r9 = this.c.m(r6);
        if (r9 == null) goto L9;
        r9.setText(p1.o(x0.k(r7.a), new Object[]{String.valueOf(r0)}));
    L9:
        if ((r7.b instanceof OnlineListWithInvite) == false) goto L12;
        k0(r0);
        return;
    L12:
        return;
    L4:
        r0 = 0;
        goto L5
    }

    private /* synthetic */ void i0(View r1) {
        this.i.e();
    }

    private void k0(long r7) {
        com.yy.base.logger.m.l("OnlineListPanel", "onlineCount: %s , have permission: %s", new Object[]{Long.valueOf(r7), Boolean.valueOf(this.l)});
        if (this.l == true) goto L6;
        this.d.setVisibility(8);
        return;
    L6:
        int r0 = 100;
        com.yy.hiyo.channel.component.invite.online.handler.d r5 = this.i;
        if (r5 == null) goto L9;
        r0 = r5.f();
    L9:
        com.yy.base.logger.m.l("OnlineListPanel", "min online count: %s", new Object[]{Integer.valueOf(r0)});
        long r1 = r0;
        RecycleImageView r8 = this.d;
        if (r7 < r1) goto L12;
        r8.setVisibility(0);
        com.yy.hiyo.channel.component.invite.online.search.a.a.i();
        return;
    L12:
        r8.setVisibility(8);
    }

    public void f0(@Nullable AttributeSet r4) {
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.room_online_list_channel, this, false);
        this.b = r5.findViewById(R.id.top_bg);
        this.c = (SlidingTabLayout) r5.findViewById(R.id.st_tab);
        this.d = (RecycleImageView) r5.findViewById(R.id.search_iv);
        this.f = (YYViewPager) r5.findViewById(R.id.vp_view_pager);
        this.g = (YYLinearLayout) r5.findViewById(R.id.ll_content);
        this.b.getLayoutParams().height = (int) ((w0.g(getContext()) * 2.0f) / 5.0f);
        setContent(r5);
        g0();
    }

    public OnlineListWithInvite getInviteView() {
        Iterator<com.yy.hiyo.channel.component.invite.base.a> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.yy.hiyo.channel.component.invite.base.a r1 = r0.next();
        if ((r1 instanceof OnlineListWithInvite) == false) goto L4;
        return (OnlineListWithInvite) r1;
    L9:
        return null;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void j0(boolean r5) {
        OnlineListWithInvite r0 = getInviteView();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r5 == false) goto L8;
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, w0.d(500.0f));
    L9:
        this.g.setLayoutParams(r2);
        r0.setInviteClickListener(new k(this));
        r0.s(r5);
        return;
    L8:
        r2 = new LinearLayout.LayoutParams(-1, w0.d(355.0f));
        goto L9
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        Iterator<com.yy.hiyo.channel.component.invite.base.a> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onHide();
        goto L4
    L6:
        this.j.clear();
        this.h = null;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        Iterator<com.yy.hiyo.channel.component.invite.base.a> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onShow();
        goto L4
    }

    public void setHasShowSearchIconPermission(boolean r1) {
        this.l = r1;
    }

    public void setInviteHandler(com.yy.hiyo.channel.component.invite.online.handler.d r1) {
        this.i = r1;
    }

    public void setOnPotentialTabSelectListener(d r1) {
        this.m = r1;
    }

    public void setPages(@NonNull List<e> r10) {
        this.j.clear();
        ArrayList r0 = new ArrayList();
        String[] r1 = new String[r10.size()];
        int r3 = 0;
    L4:
        if (r3 >= r10.size()) goto L10;
        e r4 = r10.get(r3);
        r0.add(r4.b.getPage());
        Long r5 = r4.c.f();
        if (r5 == null) goto L8;
        long r6 = r5.longValue();
    L9:
        r1[r3] = p1.o(x0.k(r4.a), new Object[]{String.valueOf(r6)});
        d0(r4, r3);
        this.j.add(r4.b);
        r3 = r3 + 1;
        goto L4
    L8:
        r6 = 0;
        goto L9
    L10:
        this.f.setAdapter(new n(r0));
        this.c.w(this.f, r1);
        this.c.setCurrentTab(0);
    }

    public void setSearchUiCallback(com.yy.hiyo.channel.component.invite.online.search.d r1) {
        this.k = r1;
    }

    public void setTabIndex(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.j.size()) goto L8;
        this.c.setCurrentTab(r2);
        return;
    }
}
