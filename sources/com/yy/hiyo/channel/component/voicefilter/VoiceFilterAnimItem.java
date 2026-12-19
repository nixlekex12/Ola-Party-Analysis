package com.yy.hiyo.channel.component.voicefilter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceFilterAnimItem extends YYRelativeLayout {
    private CircleImageView a;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ VoiceFilterAnimItem c;

        a(VoiceFilterAnimItem r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            VoiceFilterAnimItem.S(this.c, this.a, this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ VoiceFilterAnimItem a;

        b(VoiceFilterAnimItem r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            ViewGroup r3 = (ViewGroup) this.a.getParent();
            if (r3 == null) goto L6;
            r3.removeView(this.a);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public VoiceFilterAnimItem(Context r1) {
        super(r1);
        init();
    }

    public VoiceFilterAnimItem(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public VoiceFilterAnimItem(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    static /* synthetic */ void S(VoiceFilterAnimItem r0, int r1, int r2) {
        r0.T(r1, r2);
    }

    private void T(int r9, int r10) {
        ObjectAnimator r11 = com.yy.base.ani.g.b(this, "translationY", new float[]{0.0f, -100.0f, r10});
        ObjectAnimator r12 = com.yy.base.ani.g.b(this, "translationX", new float[]{0.0f, 0.0f, r9});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this, "scaleX", new float[]{1.0f, 1.0f, 0.3f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this, "scaleY", new float[]{1.0f, 1.0f, 0.3f});
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.playTogether(new Animator[]{r12, r11, r1, r3});
        r6.setDuration(500);
        r6.setInterpolator(new DecelerateInterpolator());
        r6.addListener(new b(this));
        r6.start();
    }

    private void init() {
        View.inflate(getContext(), R.layout.layout_voice_filter_anim_item, this);
        this.a = (CircleImageView) findViewById(R.id.lvfai_logo);
    }

    public void U(VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem r3, int r4, int r5) {
        com.yy.base.imageloader.g.V(this.a, r3.url, null, null, new a(this, r4, r5));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
