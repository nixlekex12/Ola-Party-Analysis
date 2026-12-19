package com.yy.hiyo.bbs.bussiness.publish.photo;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.a<c> {

    @Nullable
    private View.OnClickListener b;

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public static /* synthetic */ void v(e r0, View r1) {
        y(r0, r1);
    }

    private static final void y(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((c) r1);
    }

    public final void w(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b = r2;
    }

    public void x(@NotNull c r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        View r0 = this.itemView.findViewById(R.id.mPublishPhotoClose);
        RoundImageView r1 = (RoundImageView) this.itemView.findViewById(R.id.mPublishPhoto);
        r0.setOnClickListener(new d(this));
        if (r4.a() == false) goto L5;
        int r2 = 0;
    L6:
        r0.setVisibility(r2);
        g.R(r1, r4.b(), R.drawable.icon_default_photo);
        return;
    L5:
        r2 = 8;
        goto L6
    }
}
