package com.yy.hiyo.wallet.prop.common.pannel.ui.receiver;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.a0;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NewGiftReceiverHeaderView extends GiftReceiverHeaderView {
    @JvmOverloads
    public NewGiftReceiverHeaderView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        setBackgroundResource(R.drawable.bg_color_191c28_0dp);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView
    public void C3() {
        setMReceiverAdapter(new com.yy.hiyo.wallet.prop.common.pannel.adapter.d(R.drawable.shape_gift_receiver_avatar));
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView
    public void D3() {
        View.inflate(getContext(), R.layout.layout_new_gift_receiver_header, this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView
    public void M3() {
        a0 r0 = getMPresenter();
        if (r0 == null) goto L8;
        GiftItemInfo r1 = r0.d();
        if (r1 == null) goto L9;
        com.yy.hiyo.wallet.prop.gift.statis.a.s(Integer.valueOf(r1.getPropsId()).intValue());
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView
    public void N3() {
        YYImageView r0 = getImgSelect();
        a0 r1 = getMPresenter();
        Intrinsics.e(r1);
        if (r1.b() == false) goto L5;
        int r2 = R.drawable.icon_gift_select_all;
    L6:
        r0.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_new_gift_unsel_all;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView
    public boolean S3(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L12;
        setVisibility(8);
        return false;
    L12:
        setVisibility(0);
        return true;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r4 = false;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.GiftReceiverHeaderView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
