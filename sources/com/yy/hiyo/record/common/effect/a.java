package com.yy.hiyo.record.common.effect;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.a<com.yy.hiyo.record.data.b> {
    private final View b;

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r2.findViewById(R.id.mMaskIcon);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        v((com.yy.hiyo.record.data.b) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.record.data.b) r1);
    }

    public void v(@NotNull com.yy.hiyo.record.data.b r2, @Nullable List<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super.onPartialUpdate(r2, r3);
        this.b.setSelected(r2.a());
    }

    public void w(@NotNull com.yy.hiyo.record.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.setSelected(r2.a());
    }
}
