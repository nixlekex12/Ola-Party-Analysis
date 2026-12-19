package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GrabPacketMsg;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class y2 extends d<GrabPacketMsg> {
    private CircleImageView r;
    private YYTextView s;
    private int t;

    class a implements View.OnClickListener {
        final /* synthetic */ y2 a;

        a(y2 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (this.a.E().getPacketMsg() == null) goto L5;
            com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c r3 = this.a.E().getPacketMsg().c();
        L6:
            if (r3 == null) goto L9;
            r3.g(this.a.E().getPacketMsg());
            return;
        L9:
            return;
        L5:
            r3 = null;
            goto L6
        }
    }

    public y2(@NonNull View r4) {
        super(r4, false);
        this.r = (CircleImageView) r4.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) r4.findViewById(R.id.tv_c_text);
        RecycleImageView r0 = (RecycleImageView) r4.findViewById(R.id.iv_packet);
        if ("ae".equalsIgnoreCase(com.yy.appbase.account.b.w()) == false) goto L5;
    L8:
        int r1 = R.drawable.green_packet_public_chat;
    L9:
        r0.setImageResource(r1);
        r4.setOnClickListener(new a(this));
        return;
    L5:
        if ("id".equalsIgnoreCase(com.yy.appbase.account.b.w()) == true) goto L8;
        r1 = R.drawable.packet_public_chat;
        goto L9
    }

    public static /* synthetic */ void e0(y2 r0) {
        r0.i0();
    }

    public static /* synthetic */ void f0(y2 r0, View r1) {
        r0.h0(r1);
    }

    private /* synthetic */ void h0(View r3) {
        if (this.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.k;
        r4.obj = Long.valueOf(E().getFrom());
        this.d.b(r4);
        return;
    }

    private /* synthetic */ void i0() {
        Object r0 = this.itemView.getParent();
        if (r0 == null) goto L6;
        int r1 = ((View) r0).getWidth();
        this.t = r1;
        this.s.setMaxWidth(r1 - com.yy.base.utils.x0.d(R.dimen.dp_5));
        return;
    }

    private void j0(CharSequence r5) {
        int r0 = this.s.getContext().getResources().getDimensionPixelSize(R.dimen.dp_35);
        SpannableString r1 = new SpannableString(r5);
        r1.setSpan(new LeadingMarginSpan.Standard(r0, 0), 0, r1.length(), 18);
        this.s.setText(r1);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((GrabPacketMsg) r1, r2);
    }

    public void g0(GrabPacketMsg r4, int r5) {
        super.A(r4, r5);
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c r6 = r4.getPacketMsg();
        if (r6 == null) goto L5;
        com.yy.base.imageloader.g.R(this.r, r6.b(), r6.a());
        j0(r6.d());
    L5:
        long r7 = E().getFrom();
        CircleImageView r8 = this.r;
        if (r7 <= 0) goto L8;
        r8.setOnClickListener(new w2(this));
    L9:
        this.r.requestLayout();
        int r9 = this.t;
        if (r9 != 0) goto L12;
        this.itemView.post(new x2(this));
        return;
    L12:
        this.s.setMaxWidth(r9 - com.yy.base.utils.x0.d(R.dimen.dp_5));
        return;
    L8:
        r8.setOnClickListener(null);
        this.r.setClickable(false);
        goto L9
    }
}
