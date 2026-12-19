package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x0;
import com.yy.weight.WaveView;

/* JADX INFO: loaded from: classes5.dex */
public class BaseInfoView extends YYRelativeLayout {
    protected TextView a;
    protected HeadFrameImageView b;
    protected RecycleImageView c;
    protected RecycleImageView d;
    protected WaveView f;
    protected boolean g;

    public BaseInfoView(Context r1) {
        super(r1);
    }

    public BaseInfoView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public BaseInfoView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private void X() {
        WaveView r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        HeadFrameImageView r1 = this.b;
        if (r1 == null) goto L11;
        r1.getCircleImageView().setBorderColor(-16733688);
        return;
    L11:
        return;
    L5:
        if (this.g == false) goto L7;
        r0.o();
        goto L7
    }

    private void Y() {
        WaveView r0 = this.f;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    public void S() {
        WaveView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setDuration(5000);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setColor(x0.b(R.color.wave_color));
        this.f.setInterpolator(new androidx.interpolator.view.animation.c());
        this.f.setInitialRadius(x0.d(R.dimen.game_room_avatar_size) / 2);
        return;
    }

    public void T() {
        this.g = false;
        Y();
        RecycleImageView r0 = this.d;
        if (r0 == null) goto L5;
        r0.setImageResource(R.drawable.small_mic_close);
    L5:
        HeadFrameImageView r1 = this.b;
        if (r1 == null) goto L9;
        r1.getCircleImageView().setBorderColor(-1);
        return;
    }

    public void U() {
        Y();
    }

    public void V() {
        this.g = true;
        RecycleImageView r0 = this.d;
        if (r0 == null) goto L5;
        r0.setImageResource(R.drawable.small_mic_open);
    L5:
        HeadFrameImageView r1 = this.b;
        if (r1 == null) goto L9;
        r1.getCircleImageView().setBorderColor(-16733688);
        return;
    }

    public void W() {
        X();
    }

    public void Z(String r2) {
        HeadFrameImageView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setHeadFrame(r2);
        return;
    }

    public void b0(UserInfoKS r1) {
        if (r1 == null) goto L5;
        com.yy.base.event.kvo.a.c(r1, this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setNameTextMaxWidth(int r2) {
        TextView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setMaxWidth(r2);
    }
}
