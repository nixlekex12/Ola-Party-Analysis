package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.RadiusCardView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class HagoTvVideoSectionView extends BaseSectionView implements com.yy.hiyo.videorecord.d.a {

    @Nullable
    private VideoSectionInfo b;
    private int c;

    @Nullable
    private com.yy.hiyo.videorecord.d d;

    @Nullable
    private BasePostInfo f;

    @Nullable
    private IPlayerStateUpdateListener g;

    @Nullable
    private com.yy.appbase.common.event.b h;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.q i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    public HagoTvVideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.q r8 = com.yy.hiyo.bbs.databinding.q.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Hat…ostVideoBinding::inflate)");
        this.i = r8;
        this.j = kotlin.k.b(new HagoTvVideoSectionView$videoCacheIV$2(this));
        this.k = kotlin.k.b(new HagoTvVideoSectionView$videoPlaceholder$2(this));
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.bbs.databinding.q.b(r9, this);
        goto L7
    }

    public HagoTvVideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.q r9 = com.yy.hiyo.bbs.databinding.q.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Hat…ostVideoBinding::inflate)");
        this.i = r9;
        this.j = kotlin.k.b(new HagoTvVideoSectionView$videoCacheIV$2(this));
        this.k = kotlin.k.b(new HagoTvVideoSectionView$videoPlaceholder$2(this));
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.bbs.databinding.q.b(r10, this);
        goto L7
    }

    private final void A() {
        this.c = 0;
        com.yy.weight.span.d r7 = com.yy.weight.span.d.a(w0.d(120.0f), w0.d(160.0f));
        ViewGroup.LayoutParams r1 = this.i.b.getLayoutParams();
        r1.width = r7.a;
        r1.height = r7.b;
        this.i.b.setLayoutParams(r1);
        com.yy.hiyo.videorecord.s r3 = getVideoPlayer();
        com.yy.hiyo.videorecord.base.a r5 = com.yy.hiyo.bbs.base.b.b(this.b);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = getMViewEventListener();
        if (r2 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        this.d = r3.fF(this, r5, r6, r7, null);
        return;
    L5:
        if (r2.Md() != 1) goto L7;
        r6 = true;
        goto L8
    }

    private final RecycleImageView getVideoCacheIV() {
        return (RecycleImageView) this.j.getValue();
    }

    private final RadiusCardView getVideoPlaceholder() {
        return (RadiusCardView) this.k.getValue();
    }

    private final com.yy.hiyo.videorecord.s getVideoPlayer() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlayService::class.java)");
        return (com.yy.hiyo.videorecord.s) r0;
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.q s(HagoTvVideoSectionView r0) {
        return r0.i;
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void O0(@Nullable Bitmap r2, boolean r3) {
        if (r3 == false) goto L8;
        if (r2 == null) goto L8;
        if (r2.isRecycled() == true) goto L8;
        getVideoCacheIV().setImageBitmap(r2);
        RadiusCardView r4 = getVideoPlaceholder();
        Intrinsics.checkNotNullExpressionValue(r4, "videoPlaceholder");
        com.yy.weight.extensions.k.Y(r4);
        return;
    L8:
        getVideoCacheIV().yb();
        RadiusCardView r5 = getVideoPlaceholder();
        Intrinsics.checkNotNullExpressionValue(r5, "videoPlaceholder");
        com.yy.weight.extensions.k.E(r5);
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void Z() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void e() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void g() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    @NotNull
    public ViewGroup getBBSParent() {
        YYFrameLayout r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.hagoTvItemVideoLayout");
        return r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "changedView");
        super.onVisibilityChanged(r4, r5);
        boolean r0 = false;
        if (r5 == 0) goto L5;
        com.yy.base.logger.m.l("HagoTvVideoSectionView", "onVisibilityChanged " + r4 + ' ' + r5, new Object[0]);
        return;
    L5:
        if (this.i.b.getChildCount() != 0) goto L17;
        com.yy.hiyo.videorecord.d r6 = this.d;
        if (r6 != null) goto L9;
    L11:
        if (r0 == false) goto L18;
        com.yy.hiyo.videorecord.d r7 = this.d;
        if (r7 == null) goto L19;
        r7.s();
        return;
    L19:
        return;
    L18:
        return;
    L9:
        if (r6.q() != true) goto L11;
        r0 = true;
        goto L11
    }

    public void setChangeState(boolean r2) {
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof VideoSectionInfo) == false) goto L6;
        this.b = (VideoSectionInfo) r2;
        A();
        return;
    }

    public void setEventHandler(@Nullable com.yy.appbase.common.event.b r1) {
        this.h = r1;
    }

    public void setPlayerStateUpdateListener(@NotNull IPlayerStateUpdateListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    public void setPosition(int r2) {
        this.c = r2;
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    public void setPostInfo(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.f = r2;
    }

    public final boolean u() {
        if (this.i.b.getChildCount() > 0) goto L5;
    L9:
        return false;
    L5:
        if (getVisibility() != 0) goto L9;
        if (isAttachToWindow() == false) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void v() {
        BasePostInfo r0 = this.f;
        if (r0 == null) goto L9;
        com.yy.appbase.common.event.b r1 = this.h;
        if (r1 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r1, new com.yy.hiyo.bbs.bussiness.tag.event.b(r0), null, 2, null);
    L7:
        b1.a.p1(r0, 0);
        return;
    }

    public void z() {
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.m(100, 0);
        return;
    }
}
