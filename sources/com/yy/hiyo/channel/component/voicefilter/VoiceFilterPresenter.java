package com.yy.hiyo.channel.component.voicefilter;

import android.annotation.SuppressLint;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"StaticFieldLeak"})
public class VoiceFilterPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private l h;
    private g i;

    class a extends l.f {
        final /* synthetic */ VoiceFilterPresenter a;

        a(VoiceFilterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(l r1, boolean r2) {
        }
    }

    public VoiceFilterPresenter() {
    }

    public Animation jf() {
        AnimationSet r0 = new AnimationSet(true);
        ScaleAnimation r11 = new ScaleAnimation(0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 1, 0.0f);
        r11.setDuration(0);
        r0.addAnimation(r11);
        r0.setFillAfter(true);
        r0.setInterpolator(l.mPopUpAnimInterpolator);
        r0.setAnimationListener(this.h);
        return r0;
    }

    public Animation kf() {
        AnimationSet r0 = new AnimationSet(true);
        ScaleAnimation r11 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 0, ((BottomPresenter) getPresenter(BottomPresenter.class)).yg(), 1, 0.95f);
        r11.setDuration(300);
        r0.addAnimation(r11);
        r0.setFillAfter(true);
        r0.setInterpolator(l.mPopUpAnimInterpolator);
        r0.setAnimationListener(this.h);
        return r0;
    }

    public void lf() {
        ef().getPanelLayer().jc(this.h, true);
    }

    public void mf() {
        if (this.i != null) goto L6;
        this.i = new g(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
    L6:
        if (this.h != null) goto L8;
        l r0 = new l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        r0.setShowAnim(kf());
        this.h.setHideAnim(jf());
        this.h.setListener(new a(this));
    L8:
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(12);
        this.h.setContent(this.i, r1);
        ef().getPanelLayer().xc(this.h, true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "change_sound_panel_show").p("room_id", e()).p("gid", getChannel().R2().yf().getId()));
        d1.u("key_has_used_voice_filter" + com.yy.appbase.account.b.n(), true);
    }
}
