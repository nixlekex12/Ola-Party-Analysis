package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes5.dex */
public class GroupMsgStatusView extends YYFrameLayout implements com.yy.hiyo.channel.component.textgroup.protocol.a {
    private YYImageView a;
    private LoadingView b;

    public GroupMsgStatusView(Context r1, AttributeSet r2) {
        super(r1, r2);
        gc();
    }

    public GroupMsgStatusView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        gc();
    }

    private void gc() {
        View.inflate(getContext(), R.layout.layout_group_msg_loading_channel, this);
        this.a = (YYImageView) findViewById(R.id.iv_error);
        this.b = (LoadingView) findViewById(R.id.loading_view);
    }

    @Override // com.yy.hiyo.channel.component.textgroup.protocol.a
    public void I6(BaseImMsg r2) {
        this.b.setVisibility(8);
        this.a.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.textgroup.protocol.a
    public void f6(BaseImMsg r2) {
        this.b.setVisibility(8);
        this.a.setVisibility(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.textgroup.protocol.a
    public void n6(BaseImMsg r2) {
        this.b.setVisibility(0);
        this.a.setVisibility(8);
    }
}
