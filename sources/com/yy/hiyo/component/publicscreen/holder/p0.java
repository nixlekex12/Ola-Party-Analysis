package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.CpMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends d<CpMsg> {

    @NotNull
    private CircleImageView r;

    @NotNull
    private CircleImageView s;

    @NotNull
    private YYTextView t;

    @NotNull
    private YYTextView u;

    public p0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, false);
        View r0 = r3.findViewById(R.id.send_head);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.send_head)");
        this.r = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.recv_head);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.recv_head)");
        this.s = (CircleImageView) r1;
        View r2 = r3.findViewById(R.id.tv_c_text);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_c_text)");
        this.t = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.tv_c_join);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_c_join)");
        YYTextView r5 = (YYTextView) r4;
        this.u = r5;
        r5.setOnClickListener(new o0(this));
    }

    public static /* synthetic */ void e0(p0 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(p0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z1();
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r0.E().getJumpUrl());
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((CpMsg) r1, r2);
    }

    public void g0(@Nullable CpMsg r4, int r5) {
        super.A(r4, r5);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.A1();
        if (r4 == null) goto L6;
        this.t.setText(r4.getContent());
        com.yy.base.imageloader.g.R(this.r, r4.getLeftAvatar() + com.yy.base.utils.x1.s(40), R.drawable.icon_avatar_default_male);
        com.yy.base.imageloader.g.R(this.s, r4.getRightAvatar() + com.yy.base.utils.x1.s(40), R.drawable.icon_avatar_default_female);
        return;
    }
}
