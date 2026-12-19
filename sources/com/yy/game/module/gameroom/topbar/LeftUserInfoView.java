package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.weight.WaveView;

/* JADX INFO: loaded from: classes5.dex */
public class LeftUserInfoView extends BaseInfoView {
    protected View h;
    protected h i;

    public LeftUserInfoView(Context r1, AttributeSet r2) {
        super(r1, r2);
        c0(r1);
    }

    public LeftUserInfoView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c0(r1);
    }

    public LeftUserInfoView(Context r1, h r2) {
        super(r1);
        this.i = r2;
        c0(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.BaseInfoView
    public void b0(UserInfoKS r1) {
        super.b0(r1);
    }

    protected void c0(Context r3) {
        View r4 = View.inflate(r3, R.layout.left_user_layout, null);
        this.h = r4;
        this.a = (TextView) r4.findViewById(R.id.tv_user_name);
        this.c = (RecycleImageView) this.h.findViewById(R.id.img_sex);
        this.b = (HeadFrameImageView) this.h.findViewById(R.id.img_head);
        this.d = (RecycleImageView) this.h.findViewById(R.id.im_mic_status);
        this.f = (WaveView) this.h.findViewById(R.id.wv_left_header);
        addView(this.h);
        S();
    }

    @Override // com.yy.game.module.gameroom.topbar.BaseInfoView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "finishAll", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserInfoUpdate(com.yy.base.event.kvo.b r4) {
        UserInfoKS r5 = (UserInfoKS) r4.t();
        TextView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setText(r5.nick);
        HeadFrameImageView r1 = this.b;
        if (r1 != null) goto L8;
        return;
    L8:
        com.yy.base.imageloader.g.R(r1.getCircleImageView(), r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
        RecycleImageView r2 = this.c;
        if (r2 != null) goto L12;
        return;
    L12:
        if (r5.sex != 1) goto L14;
        int r6 = R.drawable.icon_boy;
    L15:
        com.yy.base.imageloader.g.P(r2, r6);
        return;
    L14:
        r6 = R.drawable.icon_girl;
        goto L15
    }

    public void setUICallBack(h r1) {
        this.i = r1;
    }
}
