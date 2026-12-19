package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.widget.barrage.BarrageShowView;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.simplegame.d;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;
import com.yy.hiyo.game.base.SingleGameExtInfo;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameListView extends YYFrameLayout implements ViewPager.OnPageChangeListener, com.yy.game.gamemodule.simplegame.single.list.c.a, View.OnClickListener {
    private CustomViewPager a;
    private BarrageShowView b;
    private com.yy.game.gamemodule.simplegame.single.list.c c;
    private c d;
    private boolean f;
    private com.yy.game.gamemodule.simplegame.single.list.callback.b g;
    private LinearLayout h;
    private CircleImageView[] i;
    private boolean j;
    private String k;
    private int l;
    private int m;
    private SingleGameItemAnimView n;
    private YYTextView o;
    private Runnable p;

    class a implements View.OnTouchListener {
        final /* synthetic */ SingleGameListView a;

        a(SingleGameListView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r1, MotionEvent r2) {
            return SingleGameListView.gc(this.a).onTouchEvent(r2);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SingleGameListView a;

        b(SingleGameListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.lc();
        }
    }

    public interface c {
        void L3(SingleGameMiddleInfo r1);
    }

    public SingleGameListView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameListView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.p = new b(this);
        init();
    }

    static /* synthetic */ CustomViewPager gc(SingleGameListView r0) {
        return r0.a;
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_single_game_list_new, this);
        setClipChildren(false);
        mc();
        com.yy.game.gamemodule.simplegame.single.list.c r0 = new com.yy.game.gamemodule.simplegame.single.list.c(getContext(), this);
        this.c = r0;
        this.a.setAdapter(r0);
        this.a.setOffscreenPageLimit(2);
        this.a.addOnPageChangeListener(this);
        setOnTouchListener(new a(this));
        this.f = true;
    }

    private void mc() {
        this.a = (CustomViewPager) findViewById(R.id.vp_single_game);
        this.n = (SingleGameItemAnimView) findViewById(R.id.single_game_item_anim);
        this.b = (BarrageShowView) findViewById(R.id.single_game_barrage_view);
        this.h = (LinearLayout) findViewById(R.id.indicator_container);
    }

    private void setGameItemAnimViewPos(int r3) {
        if (this.n.getCurPosition() == r3) goto L12;
        SingleGameMiddleInfo r0 = this.c.f(r3);
        if (r0 != null) goto L7;
        SingleGameExtInfo r1 = null;
    L8:
        if (r1 != null) goto L10;
        r1 = new SingleGameExtInfo();
    L10:
        this.n.Z(r3, r1);
        return;
    L7:
        r1 = r0.extInfo;
        goto L8
    }

    private void setUpViewPagerIndicator(List<SingleGameMiddleInfo> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == true) goto L35;
        CircleImageView[] r0 = this.i;
        int r1 = 0;
        if (r0 != null) goto L9;
    L18:
        int r2 = r8.size();
        m.l("SingleGameListView", "game list size %s", new Object[]{Integer.valueOf(r2)});
        this.i = new CircleImageView[r2];
        int r3 = x0.b(R.color.single_game_list_indicator_unselected_color);
    L19:
        if (r1 >= r2) goto L36;
        this.i[r1] = new CircleImageView(getContext());
        this.i[r1].setRotationY(getResources().getInteger(R.integer.locale_rotate_icon));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(w0.d(13.0f), w0.d(13.0f));
        if (r1 == 0) goto L23;
        int r5 = w0.d(10.0f);
        r4.leftMargin = r5;
        r4.setMarginStart(r5);
    L23:
        this.h.addView(this.i[r1], r4);
        String r6 = r8.get(r1).circleIconUrl;
        if (TextUtils.isEmpty(r6) == false) goto L26;
        g.P(this.i[r1], R.drawable.icon_avatar_default_male);
    L27:
        this.i[r1].setBorderColor(r3);
        this.i[r1].setBorderWidth(4);
        this.i[r1].setTag(r8.get(r1).gameId);
        this.i[r1].setOnClickListener(this);
        this.j = true;
        r1 = r1 + 1;
        goto L19
    L26:
        g.Q(this.i[r1], r6);
        goto L27
    L36:
        return;
    L9:
        if (r0.length <= 0) goto L18;
        if (this.h == null) goto L18;
        int r7 = r0.length;
        int r9 = 0;
    L13:
        if (r9 >= r7) goto L18;
        CircleImageView r10 = r0[r9];
        if (r10 == null) goto L17;
        this.h.removeView(r10);
    L17:
        r9 = r9 + 1;
        goto L13
    }

    private void wc(int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        CircleImageView[] r0 = this.i;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.length <= r4) goto L15;
        CircleImageView r1 = r0[r4];
        if (r1 == null) goto L14;
        ViewCompat.e(r1).g(1.5f).h(1.5f).j(new AccelerateInterpolator()).i(300).o();
        this.i[r4].setBorderColor(x0.b(R.color.single_game_list_indicator_selected_color));
        return;
    L14:
        return;
    }

    private void xc(int r5, int r6) {
        m.l("SingleGameListView", "scaleIndicator currentPosition: %s , previousPosition: %s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
        if (r5 != r6) goto L6;
        if (r5 == 0) goto L6;
        return;
    L6:
        CircleImageView[] r0 = this.i;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.length > 0) goto L11;
        return;
    L11:
        if (r0.length > r5) goto L13;
        return;
    L13:
        if (r0.length <= r6) goto L26;
        CircleImageView r1 = r0[r6];
        if (r1 == null) goto L18;
        ViewCompat.e(r1).g(1.0f).h(1.0f).j(new AccelerateInterpolator()).i(300).o();
        this.i[r6].setBorderColor(x0.b(R.color.single_game_list_indicator_unselected_color));
    L18:
        CircleImageView r7 = this.i[r5];
        if (r7 == null) goto L25;
        ViewCompat.e(r7).g(1.5f).h(1.5f).j(new AccelerateInterpolator()).i(300).o();
        this.i[r5].setBorderColor(x0.b(R.color.single_game_list_indicator_selected_color));
        return;
    L25:
        return;
    }

    public void Ac(List<SingleGameMiddleInfo> r3, String r4) {
        if (r.f(r3) == true) goto L17;
        setUpViewPagerIndicator(r3);
        int r0 = this.a.getCurrentItem();
        SingleGameMiddleInfo r1 = this.c.f(r0);
        this.c.i(r3);
        int r5 = this.c.d(r4);
        if (r5 <= 0) goto L7;
        wc(this.c.e(r5));
    L7:
        if (r1 == null) goto L12;
        if (r4 == null) goto L12;
        if (r4.equals(r1.gameId) == false) goto L12;
        return;
    L12:
        if (r5 < 0) goto L18;
        this.a.setCurrentItem(r5);
        c r6 = this.d;
        if (r6 == null) goto L19;
        r6.L3(this.c.c());
        return;
    L19:
        return;
    L18:
        return;
    }

    public void Bc() {
        BarrageShowView r0 = this.b;
        if (r0 == null) goto L6;
        r0.Fc();
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.c.a
    public void S0() {
        com.yy.game.gamemodule.simplegame.single.list.callback.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.S0();
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.c.a
    public void X0(String r2) {
        com.yy.game.gamemodule.simplegame.single.list.callback.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.X0(r2);
    L5:
        lc();
    }

    public SingleGameMiddleInfo getCurGameInfo() {
        return this.c.c();
    }

    public ViewPager getGameListVP() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hc(String r3, String r4, int r5) {
        BarrageShowView r0 = this.b;
        if (r0 == null) goto L6;
        r0.jc(com.yy.appbase.widget.barrage.a.d().a(r3).d(r4).b(r5).c());
        return;
    }

    public void jc() {
        BarrageShowView r0 = this.b;
        if (r0 == null) goto L6;
        r0.clear();
        this.j = false;
        return;
    }

    public void lc() {
        YYTextView r0 = this.o;
        if (r0 == null) goto L6;
        removeView(r0);
        this.o = null;
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        String r3 = (String) r2.getTag();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (r3.equals(this.k) == true) goto L9;
        pc(r3);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r2) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        SingleGameItemAnimView r0 = this.n;
        if (r2 != 0) goto L8;
        r0.W();
    L9:
        this.c.g(r2);
        return;
    L8:
        r0.X();
        goto L9
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r9, float r10, int r11) {
        boolean r12 = false;
        if (r10 >= 0.0f) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r10 >= 0.9d) goto L11;
    L13:
        if (r1 == true) goto L17;
        if (r12 == true) goto L17;
    L16:
        this.n.Y(r10);
        return;
    L17:
        if (r1 == true) goto L20;
        r9 = r9 + 1;
    L20:
        setGameItemAnimViewPos(r9);
        if (r1 == true) goto L16;
        r10 = 1.0f - r10;
        goto L16
    L11:
        if (r10 > 1.0f) goto L13;
        r12 = true;
        goto L13
    L5:
        if (r10 > 0.1d) goto L7;
        r1 = true;
        goto L9
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r6) {
        if (this.l == this.c.e(r6)) goto L5;
        lc();
        u.Y(this.p);
    L5:
        c r0 = this.d;
        if (r0 == null) goto L8;
        r0.L3(this.c.f(r6));
    L8:
        this.c.onPageSelected(r6);
        this.m = this.l;
        int r1 = this.c.e(r6);
        this.l = r1;
        m.l("SingleGameListView", "onPageSelected current real position: %s,selected position: %s", new Object[]{Integer.valueOf(r1), Integer.valueOf(r6)});
        SingleGameMiddleInfo r2 = this.c.c();
        if (r2 == null) goto L11;
        this.k = r2.gameId;
    L11:
        m.l("SingleGameListView", "onPageSelected current gameId: %s", new Object[]{this.k});
        xc(this.l, this.m);
        if (this.f == false) goto L14;
        this.f = false;
        setGameItemAnimViewPos(r6);
        this.n.W();
    L14:
        com.yy.game.gamemodule.simplegame.single.list.c r7 = this.c;
        if (r7 != null) goto L17;
        return;
    L17:
        if (r7.c() == null) goto L21;
        d.l(this.c.c().gameId);
        return;
    }

    public void pc(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        int r3 = this.c.d(r2);
        if (r3 < 0) goto L9;
        this.a.setCurrentItem(r3);
        return;
    L9:
        return;
    }

    public void qc(int r2) {
        BarrageShowView r0 = this.b;
        if (r0 == null) goto L6;
        r0.xc(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.c.a
    public void r0(String r2) {
        com.yy.game.gamemodule.simplegame.single.list.callback.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.r0(r2);
        return;
    }

    public void setCallback(com.yy.game.gamemodule.simplegame.single.list.callback.b r1) {
        this.g = r1;
    }

    public void setCanScroll(boolean r2) {
        this.a.setCanScroll(r2);
    }

    public void setSingleGameSwitchCallback(c r1) {
        this.d = r1;
    }

    public void uc() {
        BarrageShowView r0 = this.b;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }
}
