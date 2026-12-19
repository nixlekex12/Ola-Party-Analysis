package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.weight.WaveView;

/* JADX INFO: loaded from: classes5.dex */
public class TopRightUserInfoView extends BaseInfoView {
    protected View h;
    protected h i;

    public TopRightUserInfoView(Context r1, AttributeSet r2) {
        super(r1, r2);
        c0(r1);
    }

    public TopRightUserInfoView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c0(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.BaseInfoView
    public void b0(UserInfoKS r1) {
        super.b0(r1);
    }

    protected void c0(Context r3) {
        View r4 = View.inflate(r3, R.layout.top_right_user_layout, null);
        this.h = r4;
        this.b = (HeadFrameImageView) r4.findViewById(R.id.img_head);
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
        HeadFrameImageView r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.R(r0.getCircleImageView(), r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
    }

    public void setUICallBack(h r1) {
        this.i = r1;
    }
}
