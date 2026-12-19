package com.yy.hiyo.wallet.redpacket.room.presenter.result.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class RedPacketFailedHeadView extends YYFrameLayout {
    YYTextView a;
    RecycleImageView b;

    public RedPacketFailedHeadView(Context r1) {
        super(r1);
        initView();
    }

    public RedPacketFailedHeadView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_red_packet_result_fail_head, this);
        this.a = (YYTextView) findViewById(R.id.tv_content);
        this.b = (RecycleImageView) findViewById(R.id.img_redpackage);
        if ("ae".equalsIgnoreCase(com.yy.appbase.account.b.w()) == false) goto L5;
    L8:
        RecycleImageView r0 = this.b;
        int r1 = R.drawable.green_packet_hold;
    L9:
        r0.setImageResource(r1);
        return;
    L5:
        if ("id".equalsIgnoreCase(com.yy.appbase.account.b.w()) == true) goto L8;
        r0 = this.b;
        r1 = R.drawable.redpacket_hold;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setContent(String r2) {
        this.a.setText(r2);
    }
}
