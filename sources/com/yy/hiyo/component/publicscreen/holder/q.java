package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class q extends d<AvatarContentMsg> {
    private CircleImageView r;
    private YYTextView s;

    public q(@NonNull View r2) {
        super(r2, false);
        this.r = (CircleImageView) r2.findViewById(R.id.iv_c_head);
        YYTextView r3 = (YYTextView) r2.findViewById(R.id.tv_c_text);
        this.s = r3;
        r3.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        this.r.setOnClickListener(new p(this));
    }

    public static /* synthetic */ void e0(q r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private void g0() {
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.f;
        if (r0 == null) goto L15;
        com.yy.hiyo.component.publicscreen.theme.h r1 = r0.d("msg_text");
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.f() == 0) goto L10;
        this.s.setLinkTextColor(r1.f());
    L10:
        if (r1.b() != null) goto L12;
        return;
    L12:
        if (r1.b().intValue() == 0) goto L18;
        this.s.setTextColor(com.yy.base.utils.x0.b(r1.b().intValue()));
        return;
    L18:
        return;
    }

    private /* synthetic */ void lambda$new$0(View r5) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (E().getUid() <= 0) goto L9;
        Message r6 = Message.obtain();
        r6.what = com.yy.hiyo.channel.base.bean.a.k;
        r6.obj = Long.valueOf(E().getUid());
        this.d.b(r6);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        f0((AvatarContentMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        if (E() != null) goto L5;
        return;
    L5:
        if (E().getFromType() != 1) goto L8;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.N1();
    L8:
        if (E().getFromType() != 2) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.q3();
        return;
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

    public void f0(AvatarContentMsg r3, int r4) {
        super.A(r3, r4);
        com.yy.base.imageloader.g.R(this.r, r3.getIconUrl(), r3.getDefaultIconRes());
        this.s.setText(r3.getCharSequence());
        if ((this.f instanceof com.yy.hiyo.component.publicscreen.theme.d) == false) goto L5;
        return;
    L5:
        if (r3.getFromType() != 1) goto L7;
    L18:
        this.s.setTextColor(com.yy.base.utils.x0.b(R.color.color_black_19));
        this.itemView.setBackgroundResource(R.drawable.bg_b3ffffff_8dp);
        return;
    L7:
        if (r3.getFromType() == 2) goto L18;
        if (r3.getDefaultBg() == 0) goto L13;
        this.itemView.setBackground(com.yy.base.utils.x0.e(r3.getDefaultBg()));
    L12:
        g0();
        return;
    L13:
        com.yy.hiyo.component.publicscreen.theme.c r5 = this.f;
        if (r5 == null) goto L12;
        if (r5.d("msg_background") == null) goto L12;
        this.itemView.setBackground(this.f.d("msg_background").a());
        goto L12
    }
}
