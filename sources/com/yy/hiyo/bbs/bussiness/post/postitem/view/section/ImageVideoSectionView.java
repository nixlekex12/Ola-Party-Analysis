package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.databinding.f3;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ImageVideoSectionView extends BaseSectionView {

    @NotNull
    private final f3 b;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.a c;

    public ImageVideoSectionView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f3 r6 = f3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…ageVideoBinding::inflate)");
        this.b = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = f3.b(r7, this);
        goto L7
    }

    public ImageVideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        f3 r8 = f3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ageVideoBinding::inflate)");
        this.b = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = f3.b(r9, this);
        goto L7
    }

    public ImageVideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        f3 r9 = f3.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…ageVideoBinding::inflate)");
        this.b = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = f3.b(r10, this);
        goto L7
    }

    public static /* synthetic */ void s(ImageVideoSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.b r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(ImageVideoSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = r0.getMViewEventListener();
        if (r3 == null) goto L6;
        r3.h6((VideoSectionInfo) r1);
        return;
    }

    public final void A() {
        this.b.b.r(true, true, false, false);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull final com.yy.hiyo.bbs.base.bean.sectioninfo.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        if ((r7 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.a) == false) goto L7;
        this.c = (com.yy.hiyo.bbs.base.bean.sectioninfo.a) r7;
        return;
    L7:
        if ((r7 instanceof VideoSectionInfo) == true) goto L9;
        return;
    L9:
        ViewGroup.LayoutParams r0 = this.b.b.getLayoutParams();
        VideoSectionInfo r1 = (VideoSectionInfo) r7;
        com.yy.weight.span.d r2 = r1.getMVideoSize();
        if (r2 == null) goto L12;
        r0.width = r2.a;
        r0.height = r2.b;
        this.b.b.setLayoutParams(r0);
    L12:
        int r3 = 0;
        if (r1.getMBlurSnap() == null) goto L29;
        byte[] r4 = r1.getMBlurSnap();
        if (r4 != null) goto L17;
    L19:
        boolean r5 = false;
    L20:
        if (r5 == true) goto L29;
        RoundImageView r6 = this.b.b;
        String r8 = r1.getMSnapThumbnail();
        byte[] r9 = r1.getMBlurSnap();
        if (r2 == null) goto L25;
        int r10 = r2.a;
    L26:
        if (r2 == null) goto L28;
        r3 = r2.b;
    L28:
        com.yy.base.imageloader.g.Y(r6, r8, r9, r10, r3);
    L36:
        this.b.b.setOnClickListener(new j(this, r7));
        return;
    L25:
        r10 = 0;
        goto L26
    L17:
        if (r4.length != 0) goto L19;
        r5 = true;
    L29:
        RoundImageView r11 = this.b.b;
        String r12 = r1.getMSnapThumbnail();
        String r13 = r1.getMBlurSnapUrl();
        if (r2 == null) goto L32;
        int r14 = r2.a;
    L33:
        if (r2 == null) goto L35;
        r3 = r2.b;
    L35:
        com.yy.base.imageloader.g.W(r11, r12, r13, r14, r3);
        goto L36
    L32:
        r14 = 0;
        goto L33
    }

    public final void z() {
        this.b.b.r(true, true, true, true);
    }
}
