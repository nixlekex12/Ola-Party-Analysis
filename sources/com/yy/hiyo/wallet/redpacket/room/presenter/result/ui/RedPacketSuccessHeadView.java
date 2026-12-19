package com.yy.hiyo.wallet.redpacket.room.presenter.result.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;

/* JADX INFO: loaded from: classes9.dex */
public class RedPacketSuccessHeadView extends YYFrameLayout {
    YYTextView a;
    HeadFrameImageView b;
    YYTextView c;

    public RedPacketSuccessHeadView(Context r1) {
        super(r1);
        initView();
    }

    public RedPacketSuccessHeadView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_red_packet_result_success_head, this);
        this.a = (YYTextView) findViewById(R.id.tv_title);
        this.b = (HeadFrameImageView) findViewById(R.id.img_avtor);
        this.c = (YYTextView) findViewById(R.id.tv_diamond_count);
    }

    public void gc(int r5) {
        this.c.setText(String.format(x0.k(R.string.multiplication), new Object[]{Integer.valueOf(r5)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(String r3) {
        g.R(this.b.getCircleImageView(), r3 + x1.s(75), com.yy.appbase.ui.utils.b.a(1));
    }

    public void setTitle(String r2) {
        this.a.setText(r2);
    }
}
