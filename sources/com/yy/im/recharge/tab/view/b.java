package com.yy.im.recharge.tab.view;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseItemBinder.ViewHolder<com.yy.im.recharge.tab.entity.a> {

    @Nullable
    private com.yy.im.recharge.tab.listener.a b;

    @NotNull
    private YYTextView c;

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.text);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.text)");
        this.c = (YYTextView) r0;
        r3.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.recharge.tab.listener.a r3 = r1.b;
        if (r3 == null) goto L6;
        r3.a(r1.getData(), r1.getAdapterPosition());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.im.recharge.tab.entity.a r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.im.recharge.tab.entity.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.c.setText(r5.b());
        List<com.yy.im.recharge.tab.entity.b> r6 = r5.a();
        if (r6 != null) goto L5;
    L8:
        boolean r7 = true;
    L10:
        if (r7 == false) goto L12;
        this.c.setCompoundDrawables(null, null, null, null);
        return;
    L12:
        Drawable r8 = x0.e(R.drawable.icon_tab_drawable_left);
        r8.setBounds(0, 0, w0.d(5.0f), w0.d(7.0f));
        this.c.setCompoundDrawables(r8, null, null, null);
        this.c.setCompoundDrawablePadding(w0.d(8.0f));
        return;
    L5:
        if (r6.isEmpty() == true) goto L8;
        r7 = false;
        goto L10
    }

    public final void v(@Nullable com.yy.im.recharge.tab.listener.a r1) {
        this.b = r1;
    }
}
