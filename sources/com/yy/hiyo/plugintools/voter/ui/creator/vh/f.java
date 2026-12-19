package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.annotation.SuppressLint;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.plugintools.databinding.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends BaseItemBinder.ViewHolder<t> {

    @NotNull
    private final e0 b;

    @NotNull
    private final View.OnClickListener c;

    public f(@NotNull e0 r2, @NotNull View.OnClickListener r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.c.setOnClickListener(new e(this));
    }

    public static /* synthetic */ void s(f r0, View r1) {
        t(r0, r1);
    }

    private static final void t(f r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.onClick(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(t r1) {
        u(r1);
    }

    @SuppressLint({"SetTextI18n"})
    public void u(@NotNull t r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.b.c.setText(r4.b());
        YYTextView r0 = this.b.d;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4.b().length());
        r1.append('/');
        r1.append(r4.a());
        r0.setText(r1.toString());
    }
}
