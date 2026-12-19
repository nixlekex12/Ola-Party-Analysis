package com.yy.hiyo.channel.component.act.scrollact;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.appbase.ui.widget.banner.b<View> {

    @NotNull
    private final b b;

    @Nullable
    private List<? extends ActivityAction> c;

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    @Nullable
    public View b(@Nullable Context r3, int r4) {
        List<? extends ActivityAction> r0 = this.c;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r4 >= r0.size()) goto L10;
        b r1 = this.b;
        List<? extends ActivityAction> r2 = this.c;
        Intrinsics.e(r2);
        return r1.Wa(r3, r2.get(r4));
    L10:
        return null;
    L8:
        return null;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        List<? extends ActivityAction> r0 = this.c;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.size());
    L7:
        return com.yy.base.extensions.b.b(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void g(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemContainer");
        this.b.y9(r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void i(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super.i(r2, r3);
    }

    public final void j(@NotNull List<? extends ActivityAction> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.c = r2;
        f();
    }
}
