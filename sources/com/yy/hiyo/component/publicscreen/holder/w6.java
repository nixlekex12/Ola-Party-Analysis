package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareTipMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w6 extends d<ShareTipMsg> {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.e r;

    public w6(@NotNull com.yy.hiyo.component.publicscreen.databinding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
        r3.b.setOnClickListener(new u6(this));
        r3.c.setOnClickListener(new v6(this));
    }

    public static /* synthetic */ void e0(w6 r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void f0(w6 r0, View r1) {
        h0(r0, r1);
    }

    private static final void g0(w6 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        com.yy.hiyo.component.publicscreen.callback.e r3 = r1.d;
        if (r3 == null) goto L9;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.U;
        r3.b(r4);
        return;
    }

    private static final void h0(w6 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ShareTipMsg r5 = r3.E();
        if (r5 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.component.publicscreen.callback.e r6 = r3.d;
        if (r6 == null) goto L9;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(r5.getFrom());
        r6.b(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((ShareTipMsg) r1, r2);
    }

    public void i0(@Nullable ShareTipMsg r3, int r4) {
        super.A(r3, r4);
        int r5 = R.drawable.icon_avatar_default_female;
        if (r3 == null) goto L9;
        this.r.d.setText(r3.getMsgContent());
        CircleImageView r0 = this.r.c;
        String r1 = r3.getAvatarUrl();
        if (r3.getSex() == 0) goto L8;
        r5 = R.drawable.icon_avatar_default_male;
    L8:
        com.yy.base.imageloader.g.K(r0, r1, r5);
        return;
    L9:
        this.r.d.setText("");
        this.r.c.setImageResource(R.drawable.icon_avatar_default_female);
    }
}
