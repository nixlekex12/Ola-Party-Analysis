package com.yy.hiyo.wallet.prop.common.pannel.ui.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends c {

    @NotNull
    private final RecycleImageView d;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.bean.a f;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a g;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.b h;

    public b(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        if ((r2 instanceof RoundImageView) == false) goto L5;
        RecycleImageView r4 = (RecycleImageView) r2;
    L6:
        this.d = r4;
        r2.setOnClickListener(new a(this));
        return;
    L5:
        View r5 = r2.findViewById(R.id.banner);
        Intrinsics.checkNotNullExpressionValue(r5, "{\n        view.findViewB…eView>(R.id.banner)\n    }");
        r4 = (RecycleImageView) r5;
        goto L6
    }

    public static /* synthetic */ void u(b r0, View r1) {
        v(r0, r1);
    }

    private static final void v(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.wallet.prop.common.pannel.bean.a r3 = r1.f;
        com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r0 = r1.g;
        if (r0 == null) goto L5;
        boolean r4 = r0.i();
    L6:
        r1.w(r3, r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private final void w(com.yy.hiyo.wallet.prop.common.pannel.bean.a r5, boolean r6) {
        if (r5 == null) goto L25;
        i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
        if (r0 == null) goto L26;
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.h;
        if (r1 == null) goto L10;
        GiftPanelData r2 = r1.getData();
        if (r2 == null) goto L10;
        boolean r3 = r2.isVideo();
    L11:
        r0.nO(r5.B());
        String r7 = String.valueOf(r5.A());
        String r4 = "0";
        if (r6 == false) goto L14;
        String r8 = "0";
    L15:
        if (r3 == false) goto L17;
        r4 = "1";
    L17:
        com.yy.hiyo.wallet.prop.common.pannel.b r9 = this.h;
        if (r9 == null) goto L22;
        GiftPanelData r10 = r9.getData();
        if (r10 == null) goto L22;
        Integer r11 = Integer.valueOf(r10.getRoomMode());
    L23:
        com.yy.hiyo.wallet.prop.gift.statis.a.u(r7, r8, r4, String.valueOf(r11));
        return;
    L22:
        r11 = null;
        goto L23
    L14:
        r8 = "1";
    L10:
        r3 = false;
        goto L11
    L26:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c
    public void s(@Nullable com.yy.hiyo.wallet.prop.common.pannel.bean.c r1, @Nullable String r2, @Nullable com.yy.hiyo.wallet.prop.common.pannel.c r3, @Nullable String r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r5, int r6, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r7) {
        this.h = r7;
        this.g = r5;
        if ((r1 instanceof com.yy.hiyo.wallet.prop.common.pannel.bean.a) == false) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.bean.a r8 = (com.yy.hiyo.wallet.prop.common.pannel.bean.a) r1;
        this.f = r8;
        com.yy.base.imageloader.g.Q(this.d, r8.z() + x1.s(500));
        return;
    }
}
