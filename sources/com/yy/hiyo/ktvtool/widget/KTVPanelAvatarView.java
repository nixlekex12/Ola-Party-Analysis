package com.yy.hiyo.ktvtool.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.live.party.R;
import com.yy.base.ani.a;
import com.yy.base.ani.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public class KTVPanelAvatarView extends YYFrameLayout {
    private KTVCircleProgressBar a;
    private CircleImageView b;
    private RecycleImageView c;
    private String d;
    private int f;
    private AnimatorSet g;

    public KTVPanelAvatarView(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.d = "";
        LayoutInflater.from(r5).inflate(R.layout.view_ktv_panel_avatar_channel, this);
        this.a = (KTVCircleProgressBar) findViewById(R.id.circle_pb);
        this.b = (CircleImageView) findViewById(R.id.iv_avatar);
        this.c = (RecycleImageView) findViewById(R.id.iv_cd_bg);
        TypedArray r7 = getContext().obtainStyledAttributes(r6, new int[]{R.attr.avatar_width_height});
        this.f = (int) r7.getDimension(0, w0.d(90.0f));
        r7.recycle();
        this.a.c((this.f * 74.0f) / 90.0f, true);
        ViewGroup.LayoutParams r8 = this.b.getLayoutParams();
        int r9 = this.f;
        r8.width = (r9 * 56) / 90;
        r8.height = (r9 * 56) / 90;
        this.b.setLayoutParams(r8);
        ViewGroup.LayoutParams r10 = this.c.getLayoutParams();
        int r11 = this.f;
        r10.width = r11;
        r10.height = r11;
        this.c.setLayoutParams(r10);
    }

    public void destroy() {
        lc();
    }

    public void gc(String r3) {
        g.R(this.b, r3 + x1.s(75), R.drawable.icon_default_photo);
    }

    public CircleImageView getAvatarView() {
        return this.b;
    }

    public RecycleImageView getCdImage() {
        return this.c;
    }

    public KTVCircleProgressBar getCircleProgressBar() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hc() {
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    public void jc() {
        if (this.g != null) goto L5;
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.c, "rotation", new float[]{0.0f, 360.0f});
        r0.setDuration(8000);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatCount(-1);
        r0.setRepeatMode(1);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.b, "rotation", new float[]{0.0f, 360.0f});
        r3.setDuration(8000);
        r3.setInterpolator(new LinearInterpolator());
        r3.setRepeatCount(-1);
        r3.setRepeatMode(1);
        AnimatorSet r2 = f.a();
        this.g = r2;
        a.c(r2, this, "");
        this.g.playTogether(new Animator[]{r0, r3});
        this.g.setDuration(8000);
    L5:
        this.g.start();
    }

    public void lc() {
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L6;
        r0.end();
        this.g = null;
        return;
    }

    public void mc() {
        AnimatorSet r0 = this.g;
        if (r0 != null) goto L5;
        jc();
        return;
    L5:
        r0.resume();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = this.f;
        setMeasuredDimension(r3, r3);
    }

    public void pc(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (p1.k(this.d, r2) == true) goto L8;
        this.d = r2;
        g.Q(this.c, r2);
        return;
    L8:
        if (TextUtils.isEmpty(r2) == true) goto L10;
        return;
    L10:
        if (this.d.isEmpty() == true) goto L15;
        this.d = "";
        g.P(this.c, R.drawable.ico_ktv_cd_bg);
        return;
    }
}
