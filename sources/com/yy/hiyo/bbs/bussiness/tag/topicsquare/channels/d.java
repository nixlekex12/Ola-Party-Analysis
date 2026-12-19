package com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.databinding.l2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class d extends BaseItemBinder.ViewHolder<a> {

    @NotNull
    private final l2 b;

    public d(@NotNull l2 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemBinding");
        super(r2.b());
        this.b = r2;
    }

    public static /* synthetic */ void s(Function1 r0, d r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void v(Function1 r1, d r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        a r4 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r1.invoke(r4);
        b1.a.j(r2.getData().a(), !r2.getData().e());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        w(r1);
    }

    @NotNull
    public final l2 t() {
        return this.b;
    }

    public final void u(@NotNull final Function1<? super a, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.b.d.setOnClickListener(new c(r3, this));
    }

    public void w(@NotNull a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.b.b.setText(r6.b());
        YYTextView r0 = this.b.c;
        int r2 = 0;
        if (r6.c().length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        r0.setText((CharSequence) CommonExtensionsKt.y(r1, '#' + r6.c(), ""));
        this.b.d.setSelected(r6.e());
        YYTextView r3 = this.b.d;
        if (r6.e() == false) goto L9;
        int r4 = R.string.btn_tag_connected;
    L10:
        r3.setText(r4);
        RecycleImageView r5 = this.b.f;
        if (r6.e() == true) goto L14;
        r2 = 4;
    L14:
        r5.setVisibility(r2);
        return;
    L9:
        r4 = R.string.btn_tag_connect;
        goto L10
    L5:
        r1 = false;
        goto L6
    }
}
