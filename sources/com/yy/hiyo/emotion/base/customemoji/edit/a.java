package com.yy.hiyo.emotion.base.customemoji.edit;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends BaseItemBinder.a<com.yy.hiyo.emotion.base.customemoji.a> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.emotion.base.customemoji.a) r1);
    }

    public void v(@NotNull com.yy.hiyo.emotion.base.customemoji.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        ViewGroup.LayoutParams r3 = this.itemView.getLayoutParams();
        if (r3 == null) goto L6;
        r3.height = w0.j(this.itemView.getContext()) / 4;
        r3.width = w0.j(this.itemView.getContext()) / 4;
        this.itemView.setLayoutParams(r3);
        return;
    }
}
