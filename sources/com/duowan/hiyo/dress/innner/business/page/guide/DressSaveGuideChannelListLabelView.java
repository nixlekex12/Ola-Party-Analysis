package com.duowan.hiyo.dress.innner.business.page.guide;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bumptech.glide.load.DataSource;
import com.duowan.hiyo.dress.databinding.s;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.m;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.V5Label;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressSaveGuideChannelListLabelView extends YYRelativeLayout {

    @NotNull
    private final s a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private DressSaveGuideView.DressGuideLabelData c;
    private long d;

    @SourceDebugExtension
    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ DressSaveGuideChannelListLabelView a;

        a(DressSaveGuideChannelListLabelView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            DressSaveGuideChannelListLabelView.T(this.a);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 != null) goto L4;
        L17:
            DressSaveGuideChannelListLabelView.T(this.a);
            return;
        L4:
            if (r4.getHeight() <= 0) goto L17;
            if (r4.getWidth() <= 0) goto L17;
            int r0 = (w0.d(20) * r4.getWidth()) / r4.getHeight();
            if (Math.abs(r0 - DressSaveGuideChannelListLabelView.S(this.a).c.getWidth()) <= 5) goto L15;
            RecycleImageView r1 = DressSaveGuideChannelListLabelView.S(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r1, "mBinding.imgIcon");
            ViewGroup.LayoutParams r2 = r1.getLayoutParams();
            if (r2 == null) goto L14;
            r2.width = r0;
            r1.setLayoutParams(r2);
            goto L15
        L14:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        L15:
            DressSaveGuideChannelListLabelView.S(this.a).c.setImageBitmap(r4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public DressSaveGuideChannelListLabelView(@NotNull Context r9, @NotNull AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "attributeSet");
        super(r9, r10);
        s r11 = s.b(LayoutInflater.from(r9), this);
        Intrinsics.checkNotNullExpressionValue(r11, "inflate(\n        LayoutI…ater.from(context), this)");
        this.a = r11;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        FontUtils.d(r11.d, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r11.getRoot().setClipToOutline(true);
        r11.getRoot().setOutlineProvider(new m(0, 0, 0.0f, true, w0.d(5), 7, null));
    }

    public static final /* synthetic */ s S(DressSaveGuideChannelListLabelView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void T(DressSaveGuideChannelListLabelView r0) {
        r0.U();
    }

    private final void U() {
        RecycleImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "mBinding.imgIcon");
        com.yy.weight.extensions.k.E(r0);
        YYTextView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "mBinding.tvContent");
        com.yy.weight.extensions.k.E(r1);
        RecycleImageView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mBinding.bgImg");
        com.yy.weight.extensions.k.E(r2);
    }

    private final void V() {
        RecycleImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "mBinding.imgIcon");
        com.yy.weight.extensions.k.Y(r0);
        YYTextView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "mBinding.tvContent");
        com.yy.weight.extensions.k.Y(r1);
        RecycleImageView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mBinding.bgImg");
        com.yy.weight.extensions.k.Y(r2);
    }

    private final void W() {
        if (this.d > 0) goto L6;
        U();
        return;
    L6:
        DressSaveGuideView.DressGuideLabelData r0 = this.c;
        V5Label r1 = null;
        Object r2 = null;
        r1 = null;
        if (r0 == null) goto L23;
        List<V5Label> r3 = r0.getLabelList();
        if (r3 == null) goto L23;
        Iterator<T> r4 = r3.iterator();
    L12:
        if (r4.hasNext() == false) goto L22;
        Object r5 = r4.next();
        Long r6 = ((V5Label) r5).id;
        long r7 = this.d;
        if (r6 != null) goto L17;
    L19:
        boolean r8 = false;
    L20:
        if (r8 == false) goto L12;
        r2 = r5;
        goto L22
    L17:
        if (r6.longValue() != r7) goto L19;
        r8 = true;
    L22:
        r1 = (V5Label) r2;
    L23:
        if (r1 != null) goto L26;
        U();
        return;
    L26:
        V();
        if (Intrinsics.c(r1.msg, this.a.d.getText()) == true) goto L29;
        this.a.d.setText(r1.msg);
        com.yy.base.imageloader.g.s0(this.a.b, r1.background).m();
    L29:
        com.yy.base.imageloader.g.t0(this.a.c.getContext(), r1.url, new a(this)).m();
    }

    public final void X(long r4) {
        if (this.d != r4) goto L5;
        return;
    L5:
        this.d = r4;
        W();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "labelList", sourceClass = DressSaveGuideView.DressGuideLabelData.class, thread = 1)
    public final void labelUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        W();
    }

    public final void setLabelData(@NotNull DressSaveGuideView.DressGuideLabelData r2) {
        Intrinsics.checkNotNullParameter(r2, "labelData");
        this.c = r2;
        this.b.d(r2);
    }
}
