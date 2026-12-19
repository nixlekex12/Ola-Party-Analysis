package com.yy.hiyo.newchannellist.v5.tag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bumptech.glide.load.DataSource;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.weight.extensions.m;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelListLabelView extends YYRelativeLayout {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.a a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;
    private long c;

    @SourceDebugExtension
    public static final class a implements g.d {
        final /* synthetic */ ChannelListLabelView a;

        a(ChannelListLabelView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            ChannelListLabelView.T(this.a);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 != null) goto L4;
        L17:
            ChannelListLabelView.T(this.a);
            return;
        L4:
            if (r4.getHeight() <= 0) goto L17;
            if (r4.getWidth() <= 0) goto L17;
            int r0 = (w0.d(20) * r4.getWidth()) / r4.getHeight();
            if (Math.abs(r0 - ChannelListLabelView.S(this.a).c.getWidth()) <= 5) goto L15;
            RecycleImageView r1 = ChannelListLabelView.S(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.imgIcon");
            ViewGroup.LayoutParams r2 = r1.getLayoutParams();
            if (r2 == null) goto L14;
            r2.width = r0;
            r1.setLayoutParams(r2);
            goto L15
        L14:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        L15:
            g.s0(ChannelListLabelView.S(this.a).c, "").q(new BitmapDrawable(this.a.getResources(), r4)).m();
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

    public ChannelListLabelView(@NotNull Context r9, @NotNull AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "attributeSet");
        super(r9, r10);
        com.yy.hiyo.newchannellist.databinding.a r11 = com.yy.hiyo.newchannellist.databinding.a.b(LayoutInflater.from(r9), this);
        Intrinsics.checkNotNullExpressionValue(r11, "inflate(\n        LayoutI…from(context), this\n    )");
        this.a = r11;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        FontUtils.d(r11.d, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r11.getRoot().setClipToOutline(true);
        r11.getRoot().setOutlineProvider(new m(0, 0, 0.0f, true, w0.d(5), 7, null));
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.databinding.a S(ChannelListLabelView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void T(ChannelListLabelView r0) {
        r0.U();
    }

    private final void U() {
        RecycleImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.imgIcon");
        com.yy.weight.extensions.k.E(r0);
        YYTextView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvContent");
        com.yy.weight.extensions.k.E(r1);
        RecycleImageView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.bgImg");
        com.yy.weight.extensions.k.E(r2);
    }

    private final void V() {
        RecycleImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.imgIcon");
        com.yy.weight.extensions.k.Y(r0);
        YYTextView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvContent");
        com.yy.weight.extensions.k.Y(r1);
        RecycleImageView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.bgImg");
        com.yy.weight.extensions.k.Y(r2);
    }

    private final void W(com.yy.hiyo.newchannellist.k r3) {
        if (r3 == null) goto L7;
        V();
        if (Intrinsics.c(r3.c(), this.a.d.getText()) == true) goto L6;
        this.a.d.setText(r3.c());
    L6:
        g.s0(this.a.b, r3.a()).m();
        g.t0(this.a.c.getContext(), r3.d(), new a(this)).m();
        return;
    L7:
        U();
    }

    @KvoMethodAnnotation(name = "kvo_label", sourceClass = NewChannelListData.class, thread = 1)
    private final void labelUpdate(b r8) {
        List r9 = (List) r8.o();
        com.yy.hiyo.newchannellist.k r0 = null;
        Object r1 = null;
        if (r9 == null) goto L14;
        Iterator r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L13;
        Object r2 = r10.next();
        if (((com.yy.hiyo.newchannellist.k) r2).b() != this.c) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1 = r2;
        goto L13
    L10:
        r3 = false;
    L13:
        r0 = (com.yy.hiyo.newchannellist.k) r1;
    L14:
        W(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(long r7) {
        if (com.yy.base.utils.g.e() == false) goto L9;
        if (d1.g("key_home_label_switch", true) == true) goto L9;
        U();
        return;
    L9:
        if (this.c != r7) goto L11;
        return;
    L11:
        this.c = r7;
        this.b.a();
        if (r7 <= 0) goto L24;
        NewChannelListData r0 = ((h) ServiceManagerProxy.getService(h.class)).M();
        this.b.d(r0);
        Iterator<T> r1 = r0.getLabelList().iterator();
    L15:
        if (r1.hasNext() == false) goto L22;
        Object r2 = r1.next();
        if (((com.yy.hiyo.newchannellist.k) r2).b() != r7) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L15;
    L23:
        W((com.yy.hiyo.newchannellist.k) r2);
        return;
    L19:
        r3 = false;
        goto L20
    L22:
        r2 = null;
        goto L23
    L24:
        U();
    }
}
