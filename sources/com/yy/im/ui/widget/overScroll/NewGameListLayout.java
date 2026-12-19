package com.yy.im.ui.widget.overScroll;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.overscroll.b;
import com.yy.appbase.ui.widget.overscroll.i;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NewGameListLayout extends YYLinearLayout {
    private RecyclerView a;
    private DrawerLayout b;
    private View c;
    private View d;
    private LinearLayout f;
    private TextView g;
    private RecyclerView h;
    private View i;
    private b j;
    private com.yy.im.ui.adapter.b k;
    private boolean l;
    private List<GameInfo> m;
    private List<GameInfo> n;
    private long o;

    class a implements Animation.AnimationListener {
        final /* synthetic */ NewGameListLayout a;

        a(NewGameListLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r3) {
            View r4 = NewGameListLayout.r(this.a);
            if (NewGameListLayout.s(this.a) == false) goto L5;
            int r0 = 8;
        L6:
            r4.setVisibility(r0);
            NewGameListLayout.z(this.a).setVisibility(0);
            NewGameListLayout.u(this.a).setDrawerLockMode(0);
            return;
        L5:
            r0 = 0;
            goto L6
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            NewGameListLayout.r(this.a).setVisibility(8);
        }
    }

    public NewGameListLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewGameListLayout(@NonNull Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        LayoutInflater.from(r2).inflate(R.layout.im_new_game_list_layout, this, true);
        setBackgroundResource(R.drawable.ico_im_game_focus_card_shadow);
        this.f = this;
        setOrientation(1);
        this.g = (TextView) findViewById(R.id.game_list_tip);
        RecyclerView r5 = (RecyclerView) findViewById(R.id.game_list_recyclerview);
        this.a = r5;
        r5.setLayoutManager(new LinearLayoutManager(r2, 0, false));
        this.j = new com.yy.appbase.ui.widget.overscroll.a(new i(this.a));
    }

    private void A(List<GameInfo> r3) {
        this.m = r3;
        com.yy.im.ui.adapter.b r0 = this.k;
        if (r0 != null) goto L5;
        this.k = new com.yy.im.ui.adapter.b(r3);
        GridLayoutManager r4 = new GridLayoutManager(getContext(), 2);
        this.h.setLayoutManager(r4);
        this.h.setAdapter(this.k);
        return;
    L5:
        r0.N(r3);
    }

    private void B() {
        if (d1.g("key_im_guide_animate_show", false) == false) goto L5;
        return;
    L5:
        d1.u("key_im_guide_animate_show", true);
    }

    private String getTargetUid() {
        return String.valueOf(this.o);
    L4:
        e = move-exception;
        m.l("NewGameListLayout", "getTargetUid exception=%s", new Object[]{e});
        return "";
    }

    static /* synthetic */ View r(NewGameListLayout r0) {
        return r0.i;
    }

    static /* synthetic */ boolean s(NewGameListLayout r0) {
        return r0.l;
    }

    private void setSeeMoreBg(int r2) {
        View r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBackgroundResource(r2);
    }

    private void setShadowAlpha(float r2) {
        this.d.setAlpha(r2);
    }

    static /* synthetic */ DrawerLayout u(NewGameListLayout r0) {
        return r0.b;
    }

    static /* synthetic */ View z(NewGameListLayout r0) {
        return r0.c;
    }

    public boolean C(GameInfo r4) {
        List<GameInfo> r0 = this.n;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.size() <= 0) goto L28;
        if (r4 == null) goto L29;
        Iterator<GameInfo> r1 = this.n.iterator();
    L9:
        if (r1.hasNext() == false) goto L30;
        GameInfo r2 = r1.next();
        if (r2 == null) goto L9;
        String r3 = r2.gid;
        if (r3 == null) goto L9;
        if (r3.equals(r4.gid) == false) goto L9;
        return true;
    L30:
        return false;
    L29:
        return false;
    L28:
        return false;
    }

    public void D(boolean r2) {
        setVisibility(0);
        if (r2 == false) goto L6;
        Animation r3 = AnimationUtils.loadAnimation(getContext(), R.anim.game_list_layout_enter_anim);
        r3.setInterpolator(new DecelerateInterpolator());
        startAnimation(r3);
        r3.setAnimationListener(new a(this));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setDrawerGameList(List<GameInfo> r1) {
        A(r1);
        B();
    }
}
