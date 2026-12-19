package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.tools.actweb.b;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;

/* JADX INFO: loaded from: classes7.dex */
public class AssistGameRightBannerPresenter extends RightBannerActivityPresenter {
    private YYImageView k;

    public AssistGameRightBannerPresenter() {
    }

    private void nf() {
        if (this.k != null) goto L6;
        this.k = new YYImageView(((c) getMvpContext()).getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r0.gravity = 8388693;
        r0.bottomMargin = w0.d(8.0f);
        this.k.setLayoutParams(r0);
        this.k.setScaleType(ImageView.ScaleType.CENTER_CROP);
    L6:
        if (this.k.getParent() == null) goto L9;
        ((ViewGroup) this.k.getParent()).removeView(this.k);
    L9:
        if (this.h.Ta() == null) goto L11;
        this.h.Ta().addView(this.k);
    L11:
        this.k.setBackgroundResource(R.drawable.btn_assist_game_expland);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        se();
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        this.k = null;
    }

    public void mf(View.OnClickListener r2) {
        if (r2 == null) goto L7;
        YYImageView r0 = this.k;
        if (r0 == null) goto L8;
        r0.setOnClickListener(r2);
        return;
    L8:
        return;
    }

    public void pf(boolean r5) {
        m.l("AssistGameRightBannerPresenter", "updateAssistGameView show: %s", new Object[]{Boolean.valueOf(r5)});
        b r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.Ta() == null) goto L13;
        if (r5 == false) goto L9;
        this.h.Ta().setVisibility(0);
        nf();
        return;
    L9:
        se();
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r1) {
        super.ta(r1);
        se();
    }
}
