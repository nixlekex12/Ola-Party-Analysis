package com.yy.hiyo.emotion.base.emoji;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends BaseItemBinder.ViewHolder<a> {
    private final RecycleImageView b;

    @Nullable
    private k c;

    public c(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.emotion);
        r2.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void s(c r0, View r1) {
        t(r0, r1);
    }

    private static final void t(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        k r3 = r1.c;
        if (r3 == null) goto L6;
        a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        u(r1);
    }

    public void u(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        ViewGroup.LayoutParams r0 = this.b.getLayoutParams();
        r0.height = w0.d(30.0f);
        r0.width = w0.d(30.0f);
        this.b.setLayoutParams(r0);
        this.b.setImageResource(r4.b());
    }

    public final void v(@Nullable k r1) {
        this.c = r1;
    }
}
