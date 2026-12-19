package com.yy.hiyo.record.common.effect;

import android.animation.ObjectAnimator;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.a<com.yy.hiyo.record.data.d> {

    @NotNull
    private final YYImageView b;
    private final RecycleImageView c;
    private final YYFrameLayout d;
    private final RecycleImageView f;
    private final YYTextView g;
    private final YYTextView h;

    @Nullable
    private ObjectAnimator i;

    public b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        View r0 = r4.findViewById(R.id.mMaskStateIcon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mMaskStateIcon)");
        this.b = (YYImageView) r0;
        this.c = (RecycleImageView) r4.findViewById(R.id.mMaskIcon);
        this.d = (YYFrameLayout) r4.findViewById(R.id.mMaskLayout);
        RecycleImageView r1 = (RecycleImageView) r4.findViewById(R.id.mMaskRedDot);
        this.f = r1;
        YYTextView r2 = (YYTextView) r4.findViewById(R.id.mTimeLeft);
        this.g = r2;
        YYTextView r5 = (YYTextView) r4.findViewById(R.id.mMaskName);
        this.h = r5;
        Intrinsics.checkNotNullExpressionValue(r1, "redDot");
        com.yy.weight.extensions.k.E(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "timeLeftTv");
        com.yy.weight.extensions.k.E(r2);
        Intrinsics.checkNotNullExpressionValue(r5, "mMaskName");
        com.yy.weight.extensions.k.E(r5);
    }

    private final void x(com.yy.hiyo.record.data.d r4) {
        if (r4.h() != 3) goto L5;
    L25:
        YYImageView r5 = this.b;
        if (r5.getVisibility() == 8) goto L28;
        r5.setVisibility(8);
    L28:
        ObjectAnimator r6 = this.i;
        if (r6 == null) goto L31;
        Boolean r7 = Boolean.valueOf(r6.isRunning());
    L33:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L42;
        ObjectAnimator r8 = this.i;
        if (r8 == null) goto L43;
        r8.cancel();
        return;
    L43:
        return;
    L42:
        return;
    L31:
        r7 = null;
        goto L33
    L5:
        if (r4.h() == 4) goto L25;
        YYImageView r0 = this.b;
        boolean r2 = false;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
    L11:
        if (r4.h() != 2) goto L24;
        ObjectAnimator r9 = this.i;
        if (r9 != null) goto L15;
    L17:
        if (r2 == true) goto L38;
        this.b.setImageResource(R.drawable.item_mask_down_loading);
        ObjectAnimator r10 = com.yy.base.ani.g.b(this.b, "rotation", new float[]{0.0f, 359.0f});
        this.i = r10;
        if (r10 == null) goto L21;
        r10.setRepeatCount(-1);
        r10.setDuration(1000);
    L21:
        ObjectAnimator r11 = this.i;
        if (r11 == null) goto L39;
        r11.start();
        return;
    L39:
        return;
    L38:
        return;
    L15:
        if (r9.isRunning() != true) goto L17;
        r2 = true;
        goto L17
    L24:
        this.b.setImageResource(R.drawable.item_mask_download);
    }

    private final void y(com.yy.hiyo.record.data.d r2) {
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r2.a())) == false) goto L5;
        this.d.setBackgroundResource(R.drawable.shape_mask_selected);
        return;
    L5:
        this.d.setBackground(null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        v((com.yy.hiyo.record.data.d) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        ObjectAnimator r0 = this.i;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L12;
        ObjectAnimator r2 = this.i;
        if (r2 == null) goto L13;
        r2.cancel();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.record.data.d) r1);
    }

    public void v(@NotNull com.yy.hiyo.record.data.d r2, @Nullable List<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super.onPartialUpdate(r2, r3);
        x(r2);
        y(r2);
    }

    public void w(@NotNull com.yy.hiyo.record.data.d r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.K(this.c, r4.f().thumb, R.drawable.icon_default_photo);
        x(r4);
        y(r4);
    }
}
