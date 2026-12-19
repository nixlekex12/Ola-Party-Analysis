package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelUpdateTipMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends d<ChannelUpdateTipMsg> {
    private final YYTextView r;

    public i0(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, true);
        this.r = (YYTextView) r2.findViewById(R.id.tv_learn_more_tip);
        r2.setOnClickListener(new h0(this));
    }

    public static /* synthetic */ void e0(i0 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(i0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g0();
    }

    private final void g0() {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.i0;
        com.yy.hiyo.component.publicscreen.callback.e r1 = this.d;
        Intrinsics.e(r1);
        r1.b(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        h0((ChannelUpdateTipMsg) r1);
    }

    public void h0(@NotNull ChannelUpdateTipMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.P(r4);
        this.r.setText(com.yy.base.utils.k1.a(new com.yy.base.utils.k1.b[]{new com.yy.base.utils.k1.c(com.yy.base.utils.x0.k(R.string.hago_app_name), Color.parseColor("#80ffffff")), new com.yy.base.utils.k1.c(com.yy.base.utils.x0.k(R.string.tip_learn_more_about_channel), Color.parseColor("#ffffff"))}));
    }
}
