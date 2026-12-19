package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.PacketMsg;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class n4 extends d<PacketMsg> {
    private CircleImageView r;
    private YYTextView s;

    public n4(@NonNull View r4) {
        super(r4, false);
        this.r = (CircleImageView) r4.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) r4.findViewById(R.id.tv_c_text);
        RecycleImageView r0 = (RecycleImageView) r4.findViewById(R.id.iv_packet);
        if ("ae".equalsIgnoreCase(com.yy.appbase.account.b.w()) == false) goto L5;
    L8:
        int r1 = R.drawable.green_packet_public_chat;
    L9:
        r0.setImageResource(r1);
        ViewGroup.LayoutParams r2 = this.r.getLayoutParams();
        r2.width = com.yy.base.utils.w0.d(25.0f);
        r2.height = com.yy.base.utils.w0.d(25.0f);
        this.r.requestLayout();
        this.r.setOnClickListener(new l4(this));
        r4.setOnClickListener(new m4(this));
        return;
    L5:
        if ("id".equalsIgnoreCase(com.yy.appbase.account.b.w()) == true) goto L8;
        r1 = R.drawable.packet_public_chat;
        goto L9
    }

    public static /* synthetic */ void e0(n4 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void f0(n4 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private /* synthetic */ void lambda$new$0(View r3) {
        if (this.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.k;
        r4.obj = Long.valueOf(E().getFrom());
        this.d.b(r4);
        return;
    }

    private /* synthetic */ void lambda$new$1(View r2) {
        if (E().getPacketMsg() == null) goto L5;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c r3 = E().getPacketMsg().c();
    L6:
        if (r3 == null) goto L9;
        r3.g(E().getPacketMsg());
        return;
    L9:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((PacketMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void b0(com.yy.hiyo.component.publicscreen.theme.c r1, boolean r2) {
        super.b0(r1, r2);
        CircleImageView r3 = this.r;
        if (r2 == false) goto L5;
        int r4 = 0;
    L6:
        r3.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public void g0(PacketMsg r4, int r5) {
        super.A(r4, r5);
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c r6 = r4.getPacketMsg();
        if (r6 == null) goto L6;
        com.yy.base.imageloader.g.R(this.r, r6.b(), r6.a());
        int r7 = this.s.getContext().getResources().getDimensionPixelSize(R.dimen.dp_30);
        SpannableString r0 = new SpannableString(r6.d());
        r0.setSpan(new LeadingMarginSpan.Standard(r7, 0), 0, r0.length(), 18);
        this.s.setText(r0);
        return;
    }
}
