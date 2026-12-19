package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.component.publicscreen.msg.ShareGuideMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class p6 extends d<ShareGuideMsg> {
    private int r;
    private TextView s;

    public p6(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, false);
        this.s = (TextView) r3.findViewById(R.id.tv_share_guide);
        r3.setOnClickListener(new n6(this));
        int r0 = this.r;
        if (r0 != 0) goto L5;
        r3.post(new o6(r3, this));
        return;
    L5:
        this.s.setMaxWidth(r0 - CommonExtensionsKt.d(73).intValue());
    }

    public static /* synthetic */ void e0(View r0, p6 r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void f0(p6 r0, View r1) {
        g0(r0, r1);
    }

    private static final void g0(p6 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.X;
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    private static final void h0(View r1, p6 r2) {
        Intrinsics.checkNotNullParameter(r1, "$itemView");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Object r3 = r1.getParent();
        if (r3 == null) goto L6;
        int r4 = ((View) r3).getWidth();
        r2.r = r4;
        r2.s.setMaxWidth(r4 - CommonExtensionsKt.d(73).intValue());
        return;
    }
}
