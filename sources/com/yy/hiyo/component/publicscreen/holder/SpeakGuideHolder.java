package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.yy.hiyo.component.publicscreen.msg.SpeakGuideMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SpeakGuideHolder extends d<SpeakGuideMsg> {

    @NotNull
    private final kotlin.j r;

    public SpeakGuideHolder(@NotNull final View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.r = kotlin.k.b(new SpeakGuideHolder$arrowImg$2(r2));
        r2.setOnClickListener(new y6(this));
    }

    public static /* synthetic */ void e0(SpeakGuideHolder r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(SpeakGuideHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.f926J;
        r3.obj = r1.E();
        r3.arg1 = r1.getAdapterPosition();
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        Intrinsics.e(r4);
        r4.b(r3);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.r3();
        return;
    }
}
