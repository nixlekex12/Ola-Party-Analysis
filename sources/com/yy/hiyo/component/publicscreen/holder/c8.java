package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c8 extends d<UpdateProfileMsg> {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.a r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final YYTextView u;

    public c8(@NotNull com.yy.hiyo.component.publicscreen.databinding.a r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        super(r4.b(), true, 1005);
        this.r = r4;
        YYTextView r0 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.title");
        this.s = r0;
        YYTextView r1 = r4.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.contentTextView");
        this.t = r1;
        YYTextView r5 = r4.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.btn");
        this.u = r5;
    }

    public static /* synthetic */ void e0(c8 r0, UpdateProfileMsg r1, View r2) {
        g0(r0, r1, r2);
    }

    private static final void g0(c8 r0, UpdateProfileMsg r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.hiyo.component.publicscreen.callback.e r3 = r0.d;
        if (r3 == null) goto L6;
        r3.b(com.yy.hiyo.channel.base.bean.a.a(r1));
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        f0((UpdateProfileMsg) r1);
    }

    public void f0(@NotNull final UpdateProfileMsg r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.P(r3);
        this.r.b.setOnClickListener(new b8(this, r3));
        this.s.setText(r3.getTitle());
        this.t.setText(r3.getContent());
        this.u.setText(r3.getBtnText());
    }
}
