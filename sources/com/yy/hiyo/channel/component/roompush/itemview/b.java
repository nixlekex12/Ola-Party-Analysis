package com.yy.hiyo.channel.component.roompush.itemview;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import net.ihago.money.api.broadcast.BroadCastPayloadType;

/* JADX INFO: loaded from: classes6.dex */
public class b extends a implements View.OnClickListener {
    private Context d;
    private YYTextView f;
    private YYImageView g;
    private com.yy.hiyo.channel.component.roompush.bean.b h;
    private com.yy.hiyo.channel.component.roompush.callback.a i;

    public b(Context r1, com.yy.hiyo.channel.component.roompush.bean.b r2, com.yy.hiyo.channel.component.roompush.callback.a r3) {
        super(r1, r2);
        this.d = r1;
        this.h = r2;
        this.i = r3;
        View.inflate(r1, R.layout.layout_roompush_type_1_channel, this);
        z();
    }

    private void z() {
        this.f = (YYTextView) findViewById(R.id.tv_content);
        this.g = (YYImageView) findViewById(R.id.iv_arrow);
        findViewById(R.id.root).setOnClickListener(this);
        u();
    }

    @Override // com.yy.hiyo.channel.component.roompush.itemview.a, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.root) goto L8;
        com.yy.hiyo.channel.component.roompush.callback.a r3 = this.i;
        if (r3 == null) goto L9;
        r3.j2(this.h);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.roompush.itemview.a
    public void u() {
        super.u();
        this.f.setText(this.h.p());
        if (this.h.x() != BroadCastPayloadType.kBroadCastPayloadWebJump.getValue()) goto L5;
    L8:
        YYImageView r0 = this.g;
        int r1 = 0;
    L9:
        r0.setVisibility(r1);
        if (p1.E(this.h.o()) == false) goto L12;
        YYTextView r2 = this.f;
        String r3 = "#ffffff";
    L13:
        r2.setTextColor(Color.parseColor(r3));
        this.f.setSelected(true);
        return;
    L12:
        r2 = this.f;
        r3 = this.h.o();
        goto L13
    L5:
        if (this.h.x() == BroadCastPayloadType.kBroadCastPayloadVoiceChatInvite.getValue()) goto L8;
        r0 = this.g;
        r1 = 8;
        goto L9
    }
}
