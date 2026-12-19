package com.yy.hiyo.channel.plugins.pickme.ui.dialog.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.pickme.databinding.f;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class UserItemHolder extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.plugins.pickme.bean.a> {

    @NotNull
    private final f b;

    public UserItemHolder(@NotNull ViewGroup r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        YYTextView r4 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.cpUserTotalValue");
        k.H(r4);
    }

    public /* synthetic */ UserItemHolder(ViewGroup r1, f r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = f.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ f s(UserItemHolder r0) {
        return r0.b;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.plugins.pickme.bean.a r1) {
        t(r1);
    }

    public void t(@NotNull final com.yy.hiyo.channel.plugins.pickme.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.appbase.user.c r0 = com.yy.appbase.user.c.a;
        r0.a(r5.d(), new AnonymousClass1(this, r5));
        r0.a(r5.a(), new AnonymousClass2(this, r5));
        this.b.j.setText(String.valueOf(r5.c()));
    }
}
