package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.BounceInterpolator;
import android.view.animation.TranslateAnimation;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameFloatingView extends YYFrameLayout {
    private Context a;
    private View b;
    private YYImageView c;
    private YYTextView d;
    private CircleImageView f;
    private CircleImageView g;
    private CircleImageView h;
    private CircleImageView i;
    private YYRelativeLayout j;
    private boolean k;
    private TranslateAnimation l;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SingleGameFloatingType {
    }

    class a implements Animation.AnimationListener {
        final /* synthetic */ SingleGameFloatingView a;

        a(SingleGameFloatingView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            SingleGameFloatingView.gc(this.a, false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            SingleGameFloatingView.gc(this.a, true);
        }
    }

    public SingleGameFloatingView(Context r2) {
        this(r2, null);
    }

    public SingleGameFloatingView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameFloatingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = r1;
        this.b = LayoutInflater.from(r1).inflate(R.layout.single_game_floating_layer, this, true);
        initView();
    }

    static /* synthetic */ boolean gc(SingleGameFloatingView r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    private void initView() {
        this.c = (YYImageView) this.b.findViewById(R.id.iv_single_game_floating_decoration);
        this.d = (YYTextView) this.b.findViewById(R.id.tv_single_game_tip);
        this.f = (CircleImageView) this.b.findViewById(R.id.iv_single_game_avatar_1);
        this.g = (CircleImageView) this.b.findViewById(R.id.iv_single_game_avatar_2);
        this.h = (CircleImageView) this.b.findViewById(R.id.iv_single_game_avatar_3);
        this.i = (CircleImageView) this.b.findViewById(R.id.iv_single_game_avatar_4);
        this.j = (YYRelativeLayout) this.b.findViewById(R.id.ll_single_game_bg);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hc() {
        if (this.k == false) goto L5;
        return;
    L5:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, 0.0f, -w0.d(60.0f), 0.0f);
        this.l = r0;
        r0.setInterpolator(new BounceInterpolator());
        this.l.setDuration(800);
        this.l.setAnimationListener(new a(this));
        this.b.setAnimation(this.l);
    }

    public void jc() {
        TranslateAnimation r0 = this.l;
        if (r0 == null) goto L6;
        r0.cancel();
        this.l = null;
        return;
    }

    public void lc(int r4, int r5) {
        if (r4 != 0) goto L5;
        this.c.setBackgroundResource(R.drawable.single_game_surpassed_icon);
        this.j.setBackgroundResource(R.drawable.shape_single_game_surpassed);
        int r6 = R.plurals.single_game_surpassed_friend;
    L12:
        String r7 = p1.z(r5, r6);
    L13:
        this.d.setText(Html.fromHtml(r7));
        return;
    L5:
        if (r4 != 1) goto L7;
        this.c.setBackgroundResource(R.drawable.single_game_ranked_icon);
        this.j.setBackgroundResource(R.drawable.shape_single_game_ranked);
        r7 = p1.o(x0.k(R.string.single_game_floating_ranked), new Object[]{Integer.valueOf(r5)});
        goto L13
    L7:
        if (r4 != 2) goto L15;
        this.c.setBackgroundResource(R.drawable.single_game_surpassed_icon);
        this.j.setBackgroundResource(R.drawable.shape_single_game_surpassed);
        r6 = R.plurals.single_game_surpassed_player;
        goto L12
    }

    public void setSurpassedFriendAvatar(List<String> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = r6.size();
        if (r0 > 0) goto L8;
        return;
    L8:
        if (r0 < 4) goto L11;
        this.f.setVisibility(0);
        g.Q(this.f, r6.get(0));
        this.g.setVisibility(0);
        g.Q(this.g, r6.get(1));
        this.h.setVisibility(0);
        g.Q(this.h, r6.get(2));
        this.i.setVisibility(0);
        this.i.setBackgroundResource(R.drawable.single_game_more_friends_avatar_icon);
        return;
    L11:
        if (r0 != 3) goto L14;
        this.g.setVisibility(0);
        g.Q(this.g, r6.get(0));
        this.h.setVisibility(0);
        g.Q(this.h, r6.get(1));
        this.i.setVisibility(0);
        CircleImageView r1 = this.i;
        String r7 = r6.get(2);
    L13:
        g.Q(r1, r7);
        return;
    L14:
        if (r0 != 2) goto L16;
        this.h.setVisibility(0);
        g.Q(this.h, r6.get(0));
        this.i.setVisibility(0);
        r1 = this.i;
        r7 = r6.get(1);
        goto L13
    L16:
        this.i.setVisibility(0);
        r1 = this.i;
        r7 = r6.get(0);
        goto L13
    }
}
