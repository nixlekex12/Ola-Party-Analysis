package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameMatchMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends d<GameMatchMsg> {
    public l2(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        r2.setOnClickListener(new k2(this));
    }

    public static /* synthetic */ void e0(l2 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(l2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.h0;
        r3.obj = r1.E();
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((GameMatchMsg) r1, r2);
    }

    public void g0(@Nullable GameMatchMsg r2, int r3) {
        super.A(r2, r3);
        TextView r4 = (TextView) this.itemView.findViewById(R.id.tv_match_game);
        if (r2 == null) goto L5;
        String r5 = r2.getMsgContent();
    L6:
        r4.setText(r5);
        return;
    L5:
        r5 = null;
        goto L6
    }
}
