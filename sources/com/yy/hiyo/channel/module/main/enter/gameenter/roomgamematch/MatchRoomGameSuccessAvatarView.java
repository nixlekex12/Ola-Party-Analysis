package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MatchRoomGameSuccessAvatarView extends YYRelativeLayout {
    private static int[] a;

    static {
        a = new int[]{R.id.match_success_avatar_1, R.id.match_success_avatar_2, R.id.match_success_avatar_3, R.id.match_success_avatar_4, R.id.match_success_avatar_5};
    }

    public MatchRoomGameSuccessAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    public MatchRoomGameSuccessAvatarView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initView();
    }

    private void S(List<CircleImageView> r5) {
        int r0 = 0;
    L4:
        if (r0 >= r5.size()) goto L6;
        ObjectAnimator r1 = g.b(r5.get(r0), "alpha", new float[]{0.0f, 1.0f});
        r1.setDuration(1000);
        r1.start();
        r0 = r0 + 1;
        goto L4
    }

    private void addAvatarViews(List<CircleImageView> r9) {
        int r0 = w0.d(51.0f);
        int r1 = -w0.d(10.0f);
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r9.size()) goto L12;
        if (r3 >= 5) goto L12;
        View r4 = (CircleImageView) r9.get(r3);
        r4.setId(a[r3]);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r0, r0);
        if (r3 != 0) goto L10;
        r5.addRule(11);
        r5.addRule(21);
    L11:
        addView(r4, r5);
        r3 = r3 + 1;
        goto L4
    L10:
        int r6 = a[r3 - 1];
        r5.addRule(0, r6);
        r5.rightMargin = r1;
        r5.addRule(16, r6);
        r5.setMarginEnd(r1);
    L12:
        ViewGroup.LayoutParams r7 = getLayoutParams();
        if (r7 == null) goto L24;
        int r10 = r9.size();
        if (r10 == 0) goto L18;
        r2 = (r0 * r10) + (r1 * (r10 - 1));
    L18:
        r7.width = r2;
        return;
    }

    private List<CircleImageView> createAvatarViews(List<UserInfoKS> r8) {
        ArrayList r0 = new ArrayList(5);
        if (r8.size() <= 5) goto L5;
        CircleImageView r2 = new CircleImageView(getContext());
        r2.setBackgroundResource(R.drawable.shape_match_success_avatar_more_bg);
        r2.setImageResource(R.drawable.ic_match_success_more);
        r0.add(r2);
    L5:
        int r1 = Math.min((5 - r0.size()) - 1, r8.size() - 1);
    L6:
        if (r1 < 0) goto L8;
        UserInfoKS r3 = r8.get(r1);
        CircleImageView r4 = new CircleImageView(getContext());
        r4.setBorderColor(-1);
        r4.setBorderWidth(w0.d(3.0f));
        r4.setAlpha(0);
        r0.add(r4);
        com.yy.base.imageloader.g.S(r4, r3.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r3.sex));
        r1 = r1 + (-1);
        goto L6
    L8:
        return r0;
    }

    private void initView() {
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setData(List<UserInfoKS> r2) {
        removeAllViews();
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        List<CircleImageView> r3 = createAvatarViews(r2);
        addAvatarViews(r3);
        S(r3);
    }
}
