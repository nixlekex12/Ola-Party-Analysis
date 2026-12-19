package com.yy.hiyo.game.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.utils.b;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class MatchSuccessAvatarView extends YYRelativeLayout implements IMatchSuccessView {
    private static int[] ids;
    private int avatarBorderSize;
    private int avatarSpace;
    private int avatartSize;

    static {
        ids = new int[]{R.id.match_success_avatar_1, R.id.match_success_avatar_2, R.id.match_success_avatar_3, R.id.match_success_avatar_4, R.id.match_success_avatar_5};
    }

    public MatchSuccessAvatarView(Context r1) {
        super(r1);
        this.avatartSize = w0.d(51.0f);
        this.avatarSpace = -w0.d(10.0f);
        this.avatarBorderSize = w0.d(3.0f);
        initView();
    }

    public MatchSuccessAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.avatartSize = w0.d(51.0f);
        this.avatarSpace = -w0.d(10.0f);
        this.avatarBorderSize = w0.d(3.0f);
        initView();
    }

    public MatchSuccessAvatarView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.avatartSize = w0.d(51.0f);
        this.avatarSpace = -w0.d(10.0f);
        this.avatarBorderSize = w0.d(3.0f);
        initView();
    }

    private void addAvatarViews(List<CircleImageView> r8) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= r8.size()) goto L12;
        if (r1 >= 5) goto L12;
        View r2 = (CircleImageView) r8.get(r1);
        r2.setId(ids[r1]);
        int r4 = this.avatartSize;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r4, r4);
        if (r1 != 0) goto L10;
        r3.addRule(11);
        r3.addRule(21);
    L11:
        addView(r2, r3);
        r1 = r1 + 1;
        goto L4
    L10:
        int r5 = ids[r1 - 1];
        r3.addRule(0, r5);
        int r6 = this.avatarSpace;
        r3.rightMargin = r6;
        r3.addRule(16, r5);
        r3.setMarginEnd(r6);
    L12:
        ViewGroup.LayoutParams r7 = getLayoutParams();
        if (r7 == null) goto L24;
        int r9 = r8.size();
        if (r9 == 0) goto L18;
        r0 = (this.avatartSize * r9) + (this.avatarSpace * (r9 - 1));
    L18:
        r7.width = r0;
        return;
    }

    private List<CircleImageView> createAvatarViews(List<Pair<String, Integer>> r7) {
        ArrayList r0 = new ArrayList(5);
        if (r7.size() <= 5) goto L5;
        CircleImageView r2 = new CircleImageView(getContext());
        r2.setBackgroundResource(R.drawable.shape_match_success_avatar_more_bg);
        r2.setImageResource(R.drawable.ic_match_success_more);
        r0.add(r2);
    L5:
        int r1 = Math.min((5 - r0.size()) - 1, r7.size() - 1);
    L6:
        if (r1 < 0) goto L8;
        Pair<String, Integer> r3 = r7.get(r1);
        CircleImageView r4 = new CircleImageView(getContext());
        r4.setBorderColor(-1);
        r4.setBorderWidth(this.avatarBorderSize);
        r0.add(r4);
        g.S(r4, ((String) r3.first) + x1.s(75), 0, b.a(((Integer) r3.second).intValue()));
        r1 = r1 + (-1);
        goto L6
    L8:
        return r0;
    }

    private void initView() {
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setAvatarBorderSize(int r1) {
        this.avatarBorderSize = w0.d(r1);
    }

    public void setAvatarSpace(int r1) {
        this.avatarSpace = r1;
    }

    public void setAvatartSize(int r1) {
        this.avatartSize = r1;
    }

    @Override // com.yy.hiyo.game.base.widget.IMatchSuccessView
    public void setData(List<UserInfoKS> r6) {
        removeAllViews();
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L7:
        if (r1 >= r6.size()) goto L9;
        r0.add(new Pair(r6.get(r1).avatar, Integer.valueOf(r6.get(r1).sex)));
        r1 = r1 + 1;
        goto L7
    L9:
        addAvatarViews(createAvatarViews(r0));
    }

    @Override // com.yy.hiyo.game.base.widget.IMatchSuccessView
    public void setStringData(List<String> r7) {
        ArrayList r0 = new ArrayList();
        if (r7 == null) goto L8;
        int r2 = 0;
    L6:
        if (r2 >= r7.size()) goto L8;
        r0.add(new Pair(r7.get(r2), 0));
        r2 = r2 + 1;
    L8:
        addAvatarViews(createAvatarViews(r0));
    }
}
