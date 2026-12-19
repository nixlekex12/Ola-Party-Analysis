package com.yy.hiyo.tools.revenue.point;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PkPointSpoilViewModel extends PkPointVM implements com.yy.hiyo.tools.revenue.point.ui.a {
    public PkLuckBagSpoil a;
    public c b;

    public PkPointSpoilViewModel() {
    }

    @Override // com.yy.hiyo.tools.revenue.point.ui.a
    @NotNull
    public c L7() {
        c r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("collector");
        return null;
    }

    public void Xe(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public void Ye(@NotNull PkLuckBagSpoil r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.hiyo.tools.revenue.point.ui.a
    @NotNull
    public PkLuckBagSpoil getData() {
        PkLuckBagSpoil r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x(RemoteMessageConst.DATA);
        return null;
    }

    @Override // com.yy.hiyo.tools.revenue.point.ui.a
    @NotNull
    public View getGiftIcon() {
        return getMvpContext().g().invoke();
    }
}
