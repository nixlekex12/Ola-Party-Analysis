package com.yy.hiyo.record.common.filter;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends BaseItemBinder.a<com.yy.hiyo.record.data.b> {

    @NotNull
    private final RecycleImageView b;
    private final TextView c;

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.beautyImage);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(co…orecord.R.id.beautyImage)");
        this.b = (RecycleImageView) r0;
        this.c = (TextView) r3.findViewById(R.id.beautyName);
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
        if (getData().a() == false) goto L5;
        RecycleImageView r4 = this.b;
        a1 r5 = a1.f();
        int r0 = 4;
    L6:
        int r6 = r5.b(r0);
        r4.setPadding(r6, r6, r6, r6);
        return;
    L5:
        r4 = this.b;
        r5 = a1.f();
        r0 = 0;
        goto L6
    }

    public void w(@NotNull com.yy.hiyo.record.data.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.b.setSelected(r3.a());
        this.c.setText(R.string.title_none);
        if (r3.a() == false) goto L5;
        RecycleImageView r4 = this.b;
        a1 r0 = a1.f();
        int r1 = 4;
    L6:
        int r2 = r0.b(r1);
        r4.setPadding(r2, r2, r2, r2);
        com.yy.base.imageloader.g.s0(this.b, "android.resource://com.live.party/" + R.drawable.icon_filter_none).s(true).m();
        return;
    L5:
        r4 = this.b;
        r0 = a1.f();
        r1 = 0;
        goto L6
    }
}
