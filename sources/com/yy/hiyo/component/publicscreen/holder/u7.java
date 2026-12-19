package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.component.publicscreen.msg.TeamUpRoomMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u7 extends e<TeamUpRoomMsg> {
    public u7(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, true);
        r2.findViewById(R.id.btn_to_team_up).setOnClickListener(new t7(this));
    }

    public static /* synthetic */ void i0(u7 r0, View r1) {
        j0(r0, r1);
    }

    private static final void j0(u7 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.c0;
        r3.obj = r1.E();
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }
}
