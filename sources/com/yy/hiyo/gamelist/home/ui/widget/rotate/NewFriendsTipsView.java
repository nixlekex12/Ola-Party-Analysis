package com.yy.hiyo.gamelist.home.ui.widget.rotate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class NewFriendsTipsView extends YYFrameLayout {
    private boolean a;
    private RecycleImageView b;
    private YYTextView c;
    private List<String> d;
    private int f;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ String a;
        final /* synthetic */ NewFriendsTipsView b;

        a(NewFriendsTipsView r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            this.b.lc(this.a);
            NewFriendsTipsView r3 = this.b;
            NewFriendsTipsView.hc(r3, NewFriendsTipsView.gc(r3));
        }
    }

    public NewFriendsTipsView(Context r1) {
        super(r1);
        jc(r1);
    }

    public NewFriendsTipsView(Context r1, AttributeSet r2) {
        super(r1, r2);
        jc(r1);
    }

    public NewFriendsTipsView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        jc(r1);
    }

    static /* synthetic */ RecycleImageView gc(NewFriendsTipsView r0) {
        return r0.b;
    }

    static /* synthetic */ void hc(NewFriendsTipsView r0, RecycleImageView r1) {
        r0.mc(r1);
    }

    private void jc(Context r2) {
        X2CUtils.mergeInflate(r2, R.layout.layout_new_frinends_tips_view, this);
        this.b = (RecycleImageView) findViewById(R.id.img_new_portrait);
        this.c = (YYTextView) findViewById(R.id.new_friends_num);
    }

    private void mc(RecycleImageView r5) {
        ObjectAnimator r1 = g.b(r5, "scaleX", new float[]{0.3f, 1.0f});
        ObjectAnimator r6 = g.b(r5, "scaleY", new float[]{0.3f, 1.0f});
        r1.setDuration(150);
        r6.setDuration(150);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        r1.start();
        r6.start();
    }

    private void pc(String r5) {
        ObjectAnimator r0 = g.b(this.b, "scaleX", new float[]{1.0f, 0.3f});
        ObjectAnimator r1 = g.b(this.b, "scaleY", new float[]{1.0f, 0.3f});
        r0.setDuration(150);
        r1.setDuration(150);
        r0.addListener(new a(this, r5));
        r0.start();
        r1.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void lc(String r3) {
        com.yy.base.imageloader.g.R(this.b, r3 + x1.s(75), R.drawable.icon_avatar_default_female);
    }

    public void qc() {
        List<String> r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return;
    L8:
        if (com.yy.appbase.ui.utils.a.b() == true) goto L10;
        return;
    L10:
        if (this.a == false) goto L15;
        int r1 = (this.f + 1) % this.d.size();
        this.f = r1;
        pc(this.d.get(r1));
        return;
    }

    public void setAvatarUrlList(List<String> r2) {
        this.f = 0;
        this.d = r2;
    }

    public void setCanAnim(boolean r1) {
        this.a = r1;
    }

    public void setTips(String r2) {
        this.c.setText(r2);
    }

    public void stopAllAnimation() {
        ViewCompat.e(this.b).c();
        this.b.setScaleX(1.0f);
        this.b.setScaleY(1.0f);
    }
}
