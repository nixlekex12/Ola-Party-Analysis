package com.hago.android.discover.modules.ranklist.v1;

import android.content.Context;
import android.view.View;
import com.hago.android.discover.data.h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.hago.android.discover.modules.ranklist.v1.banner.c<h> {
    private DiscoverRankListItemViewV1 a;

    public a() {
    }

    @Override // com.hago.android.discover.modules.ranklist.v1.banner.c
    public /* bridge */ /* synthetic */ void a(Context r1, int r2, h r3) {
        c(r1, r2, r3);
    }

    @Override // com.hago.android.discover.modules.ranklist.v1.banner.c
    @NotNull
    public View b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        DiscoverRankListItemViewV1 r0 = new DiscoverRankListItemViewV1(r2);
        this.a = r0;
        return r0;
    }

    public void c(@NotNull Context r1, int r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        DiscoverRankListItemViewV1 r4 = this.a;
        if (r4 != null) goto L5;
        Intrinsics.x("itemView");
        r4 = null;
    L5:
        r4.setData(r3);
    }
}
