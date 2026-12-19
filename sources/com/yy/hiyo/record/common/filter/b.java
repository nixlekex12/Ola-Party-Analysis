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
public final class b extends BaseItemBinder.a<com.yy.hiyo.record.data.f> {

    @NotNull
    private final RecycleImageView b;
    private final TextView c;

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.beautyImage);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.beautyImage)");
        this.b = (RecycleImageView) r0;
        this.c = (TextView) r3.findViewById(R.id.beautyName);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        v((com.yy.hiyo.record.data.f) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.record.data.f) r1);
    }

    public void v(@NotNull com.yy.hiyo.record.data.f r2, @Nullable List<Object> r3) {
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

    public void w(@NotNull com.yy.hiyo.record.data.f r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.b.setSelected(r4.a());
        this.c.setText(r4.d());
        if (r4.a() == false) goto L5;
        RecycleImageView r0 = this.b;
        a1 r1 = a1.f();
        int r2 = 4;
    L6:
        int r3 = r1.b(r2);
        r0.setPadding(r3, r3, r3, r3);
        com.yy.base.imageloader.g.s0(this.b, r4.e().getThumb()).s(true).m();
        return;
    L5:
        r0 = this.b;
        r1 = a1.f();
        r2 = 0;
        goto L6
    }
}
