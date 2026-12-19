package com.yy.hiyo.videoeffect.orangefilter.view;

import android.animation.ObjectAnimator;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.a<com.yy.hiyo.videoeffect.orangefilter.data.b> {

    @Nullable
    private ObjectAnimator b;

    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    private final String v(long r12) {
        long r0 = 86400;
        long r2 = r12 / r0;
        long r13 = r12 - (r0 * r2);
        long r1 = BuildConfig.VERSION_CODE;
        long r4 = r13 / r1;
        long r14 = (r13 - (r1 * r4)) / ((long) 60);
        StringBuilder r3 = new StringBuilder();
        String r5 = "";
        r3.append("");
        if (r2 <= 999) goto L6;
        String r8 = "999d";
    L9:
        r3.append(r8);
        String r6 = r3.toString();
        StringBuilder r9 = new StringBuilder();
        r9.append(r6);
        if (r2 < 99) goto L13;
    L11:
        String r7 = "";
    L15:
        r9.append(r7);
        String r10 = r9.toString();
        StringBuilder r11 = new StringBuilder();
        r11.append(r10);
        if (r2 <= 0) goto L19;
    L17:
        String r15 = "";
    L21:
        r11.append(r15);
        String r16 = r11.toString();
        StringBuilder r17 = new StringBuilder();
        r17.append(r16);
        if (r2 <= 0) goto L24;
    L29:
        r17.append(r5);
        return r17.toString();
    L24:
        if (r4 > 0) goto L29;
        if (r14 != 0) goto L29;
        r5 = "1m";
        goto L29
    L19:
        if (r14 <= 0) goto L17;
        StringBuilder r18 = new StringBuilder();
        r18.append(r14);
        r18.append('m');
        r15 = r18.toString();
        goto L21
    L13:
        if (r4 <= 0) goto L11;
        StringBuilder r19 = new StringBuilder();
        r19.append(r4);
        r19.append('h');
        r7 = r19.toString();
        goto L15
    L6:
        if (r2 <= 0) goto L8;
        StringBuilder r20 = new StringBuilder();
        r20.append(r2);
        r20.append('d');
        r8 = r20.toString();
        goto L9
    L8:
        r8 = "";
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.videoeffect.orangefilter.data.b) r1);
    }

    public void w(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RecycleImageView r0 = (RecycleImageView) this.itemView.findViewById(R.id.mMaskIcon);
        Intrinsics.checkNotNullExpressionValue(r0, "image");
        r8.h(r0);
        YYTextView r1 = (YYTextView) this.itemView.findViewById(R.id.mMaskName);
        r1.setText(r8.d());
        Intrinsics.checkNotNullExpressionValue(r1, "text");
        k.E(r1);
        YYImageView r2 = (YYImageView) this.itemView.findViewById(R.id.mMaskStateIcon);
        boolean r3 = true;
        if (r8.a() != 2) goto L5;
        boolean r4 = true;
    L6:
        Intrinsics.checkNotNullExpressionValue(r2, "stateIcon");
        if (r4 == false) goto L21;
        if (r2.getVisibility() == 8) goto L11;
        r2.setVisibility(8);
    L11:
        ObjectAnimator r5 = this.b;
        if (r5 == null) goto L14;
        Boolean r6 = Boolean.valueOf(r5.isRunning());
    L16:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L35;
        ObjectAnimator r7 = this.b;
        if (r7 == null) goto L35;
        r7.cancel();
    L35:
        YYFrameLayout r9 = (YYFrameLayout) this.itemView.findViewById(R.id.mMaskLayout);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r8.e())) == false) goto L38;
        r9.setBackgroundResource(R.drawable.shape_mask_selected);
    L39:
        RecycleImageView r10 = (RecycleImageView) this.itemView.findViewById(R.id.mMaskRedDot);
        boolean r11 = r8.g();
        Intrinsics.checkNotNullExpressionValue(r10, "redDot");
        if (r11 == false) goto L42;
        k.Y(r10);
    L43:
        YYTextView r12 = (YYTextView) this.itemView.findViewById(R.id.mTimeLeft);
        if (r8.b() <= s1.k()) goto L46;
        String r13 = v((r8.b() - s1.k()) / ((long) 1000));
        m.l("MaskItem", "timeStr=" + r13 + ", expireTime=" + r8.b() + ',' + s1.k(), new Object[0]);
        r12.setText(r13);
        return;
    L46:
        r12.setText("");
        return;
    L42:
        k.E(r10);
        goto L43
    L38:
        r9.setBackground(null);
        goto L39
    L14:
        r6 = null;
        goto L16
    L21:
        if (r2.getVisibility() == 0) goto L24;
        r2.setVisibility(0);
    L24:
        if (r8.a() == 1) goto L27;
        r3 = false;
    L27:
        if (r3 == false) goto L34;
        r2.setImageResource(R.drawable.item_mask_down_loading);
        ObjectAnimator r14 = g.b(r2, "rotation", new float[]{0.0f, 359.0f});
        this.b = r14;
        if (r14 == null) goto L31;
        r14.setRepeatCount(-1);
        r14.setDuration(2000);
    L31:
        ObjectAnimator r15 = this.b;
        if (r15 == null) goto L35;
        r15.start();
        goto L35
    L34:
        r2.setImageResource(R.drawable.item_mask_download);
        goto L35
    L5:
        r4 = false;
        goto L6
    }
}
