package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoSectionViewV1 extends VideoSectionView {

    @Nullable
    private VideoSectionInfo l;
    private int m;

    @Nullable
    private com.yy.hiyo.videorecord.d n;

    @Nullable
    private BasePostInfo o;
    private int p;
    private int q;

    public static final class a implements IPlayerStateUpdateListener {
        final /* synthetic */ VideoSectionViewV1 a;
        final /* synthetic */ com.yy.hiyo.videorecord.d b;

        a(VideoSectionViewV1 r1, com.yy.hiyo.videorecord.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.IPlayerStateUpdateListener
        public void G7(int r4) {
            com.yy.hiyo.bbs.util.b r0 = this.a.getMVideoReporter();
            if (r0 == null) goto L6;
            com.yy.hiyo.videorecord.d r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "this@apply");
            r0.a(r1, r4);
            return;
        }
    }

    public VideoSectionViewV1(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        initView();
    }

    public VideoSectionViewV1(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        initView();
    }

    private final void F() {
        this.m = 0;
        com.yy.weight.span.d r5 = getVideoSize();
        ViewGroup.LayoutParams r1 = getBinding().d.getLayoutParams();
        r1.width = r5.a;
        r1.height = r5.b;
        getBinding().d.setLayoutParams(r1);
        u();
        com.yy.hiyo.bbs.util.b r2 = new com.yy.hiyo.bbs.util.b();
        r2.e(this.o);
        r2.d(this.p);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = getMViewEventListener();
        if (r3 == null) goto L5;
        int r4 = r3.getPostDetailFrom();
    L6:
        r2.f(r4);
        setMVideoReporter(r2);
        com.yy.hiyo.videorecord.s r6 = getVideoPlayer();
        com.yy.hiyo.videorecord.base.a r7 = com.yy.hiyo.bbs.base.b.b(this.l);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = getMViewEventListener();
        boolean r9 = true;
        if (r8 != null) goto L9;
    L11:
        r9 = false;
    L12:
        com.yy.hiyo.videorecord.d r0 = r6.fF(this, r7, r9, r5, getMDoubleClickToGiveLiveRelativeLayout());
        r0.f(new a(this, r0));
        this.n = r0;
        return;
    L9:
        if (r8.Md() != 1) goto L11;
    L5:
        r4 = -1;
        goto L6
    }

    private final void getDisplayWidth() {
        this.q = w0.i();
    }

    private final com.yy.hiyo.videorecord.s getVideoPlayer() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlayService::class.java)");
        return (com.yy.hiyo.videorecord.s) r0;
    }

    private final com.yy.weight.span.d getVideoSize() {
        VideoSectionInfo r0 = this.l;
        Integer r1 = null;
        if (r0 == null) goto L5;
        Integer r2 = r0.getMWidth();
    L6:
        VideoSectionInfo r3 = this.l;
        if (r3 == null) goto L9;
        r1 = r3.getMHeight();
    L9:
        com.yy.weight.span.d r4 = new com.yy.weight.span.d();
        if (this.l == null) goto L19;
        if (r2 == null) goto L19;
        if (r1 == null) goto L19;
        if (r2.intValue() <= 0) goto L19;
        if (r1.intValue() <= 0) goto L19;
        int r5 = this.q - w0.d(30.0f);
        r4.a = r5;
        r4.b = (r5 * r1.intValue()) / r2.intValue();
    L20:
        return r4;
    L19:
        r4.a = w0.d(220.0f);
        r4.b = w0.d(300.0f);
        goto L20
    L5:
        r2 = null;
        goto L6
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        getDisplayWidth();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void A() {
        com.yy.hiyo.videorecord.d r0 = this.n;
        if (r0 == null) goto L6;
        r0.x();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void C() {
        com.yy.hiyo.videorecord.d r0 = this.n;
        if (r0 == null) goto L6;
        r0.l(100, true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView, com.yy.hiyo.videorecord.d.a
    public void Z() {
        b1 r0 = b1.a;
        int r1 = this.p;
        BasePostInfo r2 = this.o;
        if (r2 != null) goto L5;
        r2 = new BasePostInfo();
    L5:
        int r3 = this.m;
        VideoSectionInfo r4 = this.l;
        if (r4 == null) goto L8;
        String r5 = r4.getMUrl();
    L9:
        String r6 = r5;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = getMViewEventListener();
        if (r7 == null) goto L12;
        int r8 = r7.getPostDetailFrom();
    L13:
        r0.k0(r1, r2, r3, "3", r6, -1, r8);
        return;
    L12:
        r8 = -1;
        goto L13
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView, com.yy.hiyo.videorecord.d.a
    @NotNull
    public ViewGroup getBBSParent() {
        YYFrameLayout r0 = getBinding().d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.videoIv");
        return r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView, android.view.View
    protected void onVisibilityChanged(@NotNull View r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "changedView");
        super.onVisibilityChanged(r7, r8);
        if (r8 == 0) goto L5;
        return;
    L5:
        if (getBinding().d.getChildCount() != 0) goto L19;
        com.yy.hiyo.videorecord.d r9 = this.n;
        boolean r10 = true;
        if (r9 != null) goto L9;
    L11:
        r10 = false;
    L12:
        if (r10 == false) goto L20;
        com.yy.hiyo.videorecord.d r11 = this.n;
        if (r11 == null) goto L16;
        r11.s();
    L16:
        u();
        this.n = getVideoPlayer().fF(this, com.yy.hiyo.bbs.base.b.b(this.l), true, getVideoSize(), getMDoubleClickToGiveLiveRelativeLayout());
        return;
    L20:
        return;
    L9:
        if (r9.q() != true) goto L11;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void setChangeState(boolean r2) {
        com.yy.hiyo.videorecord.d r0 = this.n;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof VideoSectionInfo) == false) goto L6;
        this.l = (VideoSectionInfo) r2;
        F();
        C();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void setPosition(int r2) {
        this.m = r2;
        com.yy.hiyo.videorecord.d r0 = this.n;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void setPostDefine(int r2) {
        this.p = r2;
        com.yy.hiyo.bbs.util.b r0 = getMVideoReporter();
        if (r0 == null) goto L7;
        r0.d(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView
    public void setPostInfo(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.o = r2;
        com.yy.hiyo.bbs.util.b r0 = getMVideoReporter();
        if (r0 == null) goto L7;
        r0.e(r2);
        return;
    }
}
