package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui;

import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.databinding.k0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> {

    @NotNull
    private final k0 b;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> c;

    public b(@NotNull k0 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        this.itemView.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> r3 = r1.c;
        if (r3 == null) goto L6;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.invoke(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (TextUtils.isEmpty(r4.a()) == true) goto L5;
        g.Q(this.b.b, r4.a() + x1.s(75));
    L8:
        this.b.c.setText(r4.d());
        return;
    L5:
        int r0 = r4.b();
        if (r0 <= 0) goto L8;
        this.b.b.setImageResource(r0);
        goto L8
    }

    public final void v(@Nullable Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> r1) {
        this.c = r1;
    }
}
