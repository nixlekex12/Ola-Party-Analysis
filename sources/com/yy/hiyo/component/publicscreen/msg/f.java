package com.yy.hiyo.component.publicscreen.msg;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.hiyo.component.publicscreen.holder.d<PaidLiveInviteMsg> {
    public f(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        super(com.yy.hiyo.component.publicscreen.databinding.c.c(LayoutInflater.from(r3.getContext()), r3, false).b(), false);
        this.itemView.setOnClickListener(new e(this));
    }

    public static /* synthetic */ void e0(f r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(f r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.X;
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }
}
