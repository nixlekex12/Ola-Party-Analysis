package com.yy.hiyo.channel.component.play;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.component.play.activity.j;
import com.yy.hiyo.channel.component.redpoint.ChannelRedPointManager;
import com.yy.hiyo.channel.component.redpoint.PluginMoreRedDotMgr;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends YYConstraintLayout implements com.yy.hiyo.mvp.base.g {
    private SlidingTabLayout d;
    private YYViewPager f;
    private YYTextView g;
    private final boolean h;
    private com.yy.hiyo.channel.component.play.a i;
    g j;
    private List<com.yy.hiyo.channel.component.play.common.b> k;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ b a;

        a(b r1) {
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
            b.r3(this.a, r2);
        }
    }

    public b(Context r2, boolean r3) {
        super(r2);
        this.k = new ArrayList(3);
        this.h = r3;
        t3();
    }

    private void B3() {
        if (this.d != null) goto L5;
        return;
    L5:
        int r1 = 0;
        boolean r2 = false;
    L7:
        if (r1 >= this.k.size()) goto L30;
        com.yy.hiyo.channel.component.play.common.b r3 = this.k.get(r1);
        if (p1.m(r3.a(), x0.k(R.string.title_more_panel_tool)) == false) goto L14;
        if (r3.b() != ((ChannelToolsPresenter) this.i.getPresenter(ChannelToolsPresenter.class)).Jf()) goto L14;
        r2 = ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).jh();
    L25:
        SlidingTabLayout r4 = this.d;
        if (r2 == false) goto L28;
        r4.A(r1);
    L29:
        r1 = r1 + 1;
        goto L7
    L28:
        r4.o(r1);
    L14:
        if ((r3.b() instanceof j) == false) goto L20;
        if (u3() == true) goto L18;
    L17:
        r2 = false;
        goto L25
    L18:
        r2 = ChannelRedPointManager.INSTANCE.hasNewUnRead();
        goto L25
    L20:
        if ((r3.b() instanceof com.yy.hiyo.channel.component.play.game.e) == false) goto L25;
        if (u3() == false) goto L17;
        r2 = com.yy.hiyo.channel.component.redpoint.a.a.b();
        goto L25
    }

    static /* synthetic */ void r3(b r0, int r1) {
        r0.v3(r1);
    }

    private void t3() {
        View.inflate(getContext(), R.layout.voice_room_game_and_activity_list_panel_channel, this);
        this.f = (YYViewPager) findViewById(R.id.view_pager);
        this.d = (SlidingTabLayout) findViewById(R.id.tabs);
        this.g = (YYTextView) findViewById(R.id.tv_title);
        g r0 = new g(this.k);
        this.j = r0;
        this.f.setAdapter(r0);
        this.d.setViewPager(this.f);
        this.f.addOnPageChangeListener(new a(this));
        if (this.h == false) goto L6;
        this.d.setTextUnselectColor(i.e("#99ffffff"));
        this.d.setTextSelectColor(i.e("#ffffffff"));
        this.d.setIndicatorColor(i.e("#ffef16"));
        this.d.setIndicatorCornerRadius(w0.d(2.0f));
        this.d.setIndicatorHeight(w0.d(3.0f));
        this.d.setIndicatorWidth(w0.d(18.0f));
        return;
    }

    private boolean u3() {
        String r0 = com.yy.appbase.account.b.w();
        if ("AE".equalsIgnoreCase(r0) == false) goto L5;
    L20:
        return true;
    L5:
        if ("VN".equalsIgnoreCase(r0) == true) goto L20;
        if ("TH".equalsIgnoreCase(r0) == true) goto L20;
        if ("SA".equalsIgnoreCase(r0) == true) goto L20;
        if ("EG".equalsIgnoreCase(r0) == true) goto L20;
        if ("BR".equalsIgnoreCase(r0) == true) goto L20;
        if ("IN".equalsIgnoreCase(r0) == true) goto L20;
        if ("ID".equalsIgnoreCase(r0) == true) goto L20;
        return false;
    }

    private void v3(int r3) {
        if (r3 >= 0) goto L4;
    L14:
        B3();
        return;
    L4:
        if (r3 >= this.k.size()) goto L14;
        View r4 = this.k.get(r3).b();
        if ((r4 instanceof j) == false) goto L9;
        ((j) r4).v3();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I0();
    L9:
        if ((r4 instanceof com.yy.hiyo.channel.component.play.game.e) == false) goto L12;
        ((com.yy.hiyo.channel.component.play.game.e) r4).v3();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.T1();
    L12:
        if (r4 != ((ChannelToolsPresenter) this.i.getPresenter(ChannelToolsPresenter.class)).Jf()) goto L14;
        ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).cg();
        goto L14
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void s3() {
        B3();
    }

    public void setModel(int r3) {
        if (r3 != 1) goto L5;
        this.d.setBackgroundColor(-1);
        this.g.setBackgroundColor(-1);
        int r4 = i.e("#999999");
        this.g.setTextColor(r4);
    L7:
        if (this.h == false) goto L10;
        ViewGroup.LayoutParams r5 = this.f.getLayoutParams();
        r5.height = w0.d(430.0f);
        this.f.setLayoutParams(r5);
        this.d.setBackground(x0.e(R.drawable.bg_fc_1e1e26_10));
        this.g.setBackground(x0.e(R.drawable.bg_fc_1e1e26_10));
        this.f.setBackgroundColor(i.e("#fc1e1e26"));
        this.d.setUnderlineColor(i.e("#fc1e1e26"));
        return;
    L10:
        return;
    L5:
        this.f.setBackgroundColor(x0.b(R.color.color_f105272735));
        this.d.setBackgroundColor(x0.b(R.color.color_f105272735));
        this.g.setBackgroundColor(x0.b(R.color.color_f105272735));
        goto L7
    }

    public void setPresenter(com.yy.hiyo.channel.component.play.a r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.play.a) r1);
    }

    public void setToTypeTab(int r5) {
        if (r5 != (-1)) goto L5;
        return;
    L5:
        int r1 = 0;
        int r2 = -1;
    L7:
        if (r1 >= this.k.size()) goto L12;
        if (this.k.get(r1).d != r5) goto L11;
        r2 = r1;
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        if (r2 != (-1)) goto L14;
        return;
    L14:
        if (this.d.getTabCount() <= r2) goto L21;
        this.d.setCurrentTab(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    void w3() {
        int r0 = 0;
    L4:
        if (r0 >= this.k.size()) goto L15;
        View r1 = this.k.get(r0).b();
        if ((r1 instanceof j) == false) goto L9;
        PluginMoreRedDotMgr.a.b(PluginMoreRedDotMgr.RedType.ACT, ChannelRedPointManager.INSTANCE.hasNewUnRead());
    L9:
        if ((r1 instanceof com.yy.hiyo.channel.component.play.game.e) == false) goto L12;
        PluginMoreRedDotMgr.a.b(PluginMoreRedDotMgr.RedType.PLUGIN, com.yy.hiyo.channel.component.redpoint.a.a.b());
    L12:
        if (r1 != ((ChannelToolsPresenter) this.i.getPresenter(ChannelToolsPresenter.class)).Jf()) goto L14;
        PluginMoreRedDotMgr.a.b(PluginMoreRedDotMgr.RedType.TOOLS, ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).jh());
    L14:
        r0 = r0 + 1;
        goto L4
    }

    public void y3() {
        v3(this.d.getCurrentTab());
    }

    public void z3(List<com.yy.hiyo.channel.component.play.common.b> r5, int r6) {
        this.k = r5;
        if (r5.size() != 1) goto L5;
        this.d.setVisibility(8);
        this.g.setVisibility(0);
        this.g.setText(r5.get(0).a());
    L6:
        this.j.b(this.k);
        this.d.r();
        B3();
        setToTypeTab(r6);
        return;
    L5:
        this.d.setVisibility(0);
        this.g.setVisibility(8);
        goto L6
    }
}
