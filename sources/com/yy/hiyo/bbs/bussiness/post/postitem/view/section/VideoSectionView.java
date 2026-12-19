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
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.databinding.i3;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class VideoSectionView extends BaseSectionView implements com.yy.hiyo.videorecord.d.a {

    @Nullable
    private VideoSectionInfo b;
    private int c;

    @Nullable
    private com.yy.hiyo.videorecord.d d;

    @Nullable
    private BasePostInfo f;
    private int g;

    @Nullable
    private a h;

    @Nullable
    private DoubleClickToLikeRelativeLayout i;

    @Nullable
    private com.yy.hiyo.bbs.util.b j;

    @NotNull
    private final i3 k;

    public interface a {
        void a();
    }

    public static final class b implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ VideoSectionView a;

        b(VideoSectionView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            a r0 = this.a.getMOnCallBack();
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements IPlayerStateUpdateListener {
        final /* synthetic */ VideoSectionView a;
        final /* synthetic */ com.yy.hiyo.videorecord.d b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.videorecord.d a;
            final /* synthetic */ long b;

            public a(com.yy.hiyo.videorecord.d r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(this.b);
            }
        }

        c(VideoSectionView r1, com.yy.hiyo.videorecord.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.IPlayerStateUpdateListener
        public void G7(int r6) {
            com.yy.hiyo.bbs.util.b r0 = this.a.getMVideoReporter();
            if (r0 == null) goto L6;
            r0.a(this.b, r6);
        L6:
            if (r6 != 4) goto L19;
            VideoSectionInfo r7 = VideoSectionView.s(this.a);
            if (r7 == null) goto L10;
            long r2 = r7.getMVideoPlayStartPosition();
        L12:
            if (r2 <= 0) goto L20;
            VideoSectionInfo r8 = VideoSectionView.s(this.a);
            if (r8 == null) goto L17;
            r8.setMVideoPlayStartPosition(0);
        L17:
            com.yy.base.taskexecutor.u.X(new a(this.b, r2), 0);
            return;
        L20:
            return;
        L10:
            r2 = 0;
            goto L12
        }
    }

    public VideoSectionView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i3 r6 = i3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…ostVideoBinding::inflate)");
        this.k = r6;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = i3.b(r7, this);
        goto L7
    }

    public VideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        i3 r8 = i3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ostVideoBinding::inflate)");
        this.k = r8;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = i3.b(r9, this);
        goto L7
    }

    public VideoSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        i3 r9 = i3.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…ostVideoBinding::inflate)");
        this.k = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = i3.b(r10, this);
        goto L7
    }

    private final void F() {
        this.c = 0;
        VideoSectionInfo r1 = this.b;
        if (r1 == null) goto L6;
        com.yy.weight.span.d r2 = r1.getMVideoSize();
        if (r2 == null) goto L6;
    L7:
        com.yy.weight.span.d r6 = r2;
        ViewGroup.LayoutParams r3 = this.k.d.getLayoutParams();
        if (r6 == null) goto L10;
        int r4 = r6.a;
    L11:
        r3.width = r4;
        if (r6 == null) goto L14;
        int r5 = r6.b;
    L15:
        r3.height = r5;
        this.k.d.setLayoutParams(r3);
        u();
        com.yy.hiyo.bbs.util.b r7 = new com.yy.hiyo.bbs.util.b();
        r7.e(this.f);
        r7.d(this.g);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = getMViewEventListener();
        if (r8 == null) goto L18;
        int r9 = r8.getPostDetailFrom();
    L19:
        r7.f(r9);
        this.j = r7;
        com.yy.hiyo.videorecord.s r10 = getVideoPlayer();
        com.yy.hiyo.videorecord.base.a r11 = com.yy.hiyo.bbs.base.b.b(this.b);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r12 = getMViewEventListener();
        if (r12 != null) goto L22;
    L24:
        boolean r13 = false;
    L25:
        com.yy.hiyo.videorecord.d r0 = r10.fF(this, r11, r13, r6, this.i);
        if (r0 == null) goto L28;
        r0.f(new c(this, r0));
    L29:
        this.d = r0;
        return;
    L28:
        r0 = null;
        goto L29
    L22:
        if (r12.Md() != 1) goto L24;
        r13 = true;
        goto L25
    L18:
        r9 = -1;
        goto L19
    L14:
        r5 = w0.d(220.0f);
        goto L15
    L10:
        r4 = w0.d(220.0f);
    L6:
        float r14 = 220;
        r2 = com.yy.weight.span.d.a(w0.d(r14), w0.d(r14));
        goto L7
    }

    private final com.yy.hiyo.videorecord.s getVideoPlayer() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlayService::class.java)");
        return (com.yy.hiyo.videorecord.s) r0;
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public static final /* synthetic */ VideoSectionInfo s(VideoSectionView r0) {
        return r0.b;
    }

    public void A() {
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.x();
        return;
    }

    public final void B() {
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        this.d = null;
        return;
    }

    public void C() {
    }

    public final void D() {
        float r0 = w0.d(5.0f);
        this.k.f.b(r0, r0, r0, r0);
        com.yy.hiyo.videorecord.d r1 = this.d;
        if (r1 == null) goto L6;
        r1.r(r0, r0, r0, r0);
        return;
    }

    public final void E() {
        float r0 = w0.d(5.0f);
        this.k.f.b(r0, r0, 0.0f, 0.0f);
        com.yy.hiyo.videorecord.d r1 = this.d;
        if (r1 == null) goto L6;
        r1.r(r0, r0, 0.0f, 0.0f);
        return;
    }

    public final void H(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.util.b r1 = this.j;
        if (r1 == null) goto L9;
        r1.b(r0, r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void O0(@Nullable Bitmap r2, boolean r3) {
        if (r3 == false) goto L8;
        if (r2 == null) goto L8;
        if (r2.isRecycled() == true) goto L8;
        this.k.c.setImageBitmap(r2);
        RadiusCardView r4 = this.k.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.videoPlaceholder");
        com.yy.weight.extensions.k.Y(r4);
        return;
    L8:
        this.k.c.yb();
        RadiusCardView r5 = this.k.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.videoPlaceholder");
        com.yy.weight.extensions.k.E(r5);
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void Z() {
        b1 r0 = b1.a;
        int r1 = this.g;
        BasePostInfo r2 = this.f;
        if (r2 != null) goto L5;
        r2 = new BasePostInfo();
    L5:
        int r3 = this.c;
        VideoSectionInfo r4 = this.b;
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

    @Override // com.yy.hiyo.videorecord.d.a
    public void e() {
        com.yy.hiyo.bbs.common.b.a.b();
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void g() {
        com.yy.hiyo.bbs.common.b.a.b();
    }

    @Override // com.yy.hiyo.videorecord.d.a
    @NotNull
    public ViewGroup getBBSParent() {
        YYFrameLayout r0 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.videoIv");
        return r0;
    }

    @NotNull
    protected final i3 getBinding() {
        return this.k;
    }

    @Nullable
    public final DoubleClickToLikeRelativeLayout getMDoubleClickToGiveLiveRelativeLayout() {
        return this.i;
    }

    @Nullable
    public final a getMOnCallBack() {
        return this.h;
    }

    @Nullable
    public final com.yy.hiyo.bbs.util.b getMVideoReporter() {
        return this.j;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.util.b r1 = this.j;
        if (r1 == null) goto L9;
        r1.b(r0, "Detached");
        return;
    L9:
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "changedView");
        super.onVisibilityChanged(r5, r6);
        boolean r0 = false;
        if (r6 == 0) goto L5;
        com.yy.hiyo.videorecord.d r1 = this.d;
        if (r1 == null) goto L20;
        com.yy.hiyo.bbs.util.b r2 = this.j;
        if (r2 == null) goto L20;
        r2.b(r1, "Visibility Changed");
    L20:
        com.yy.base.logger.m.l("VideoSectionView", "onVisibilityChanged " + r5 + ' ' + r6, new Object[0]);
        return;
    L5:
        if (this.k.d.getChildCount() != 0) goto L22;
        com.yy.hiyo.videorecord.d r7 = this.d;
        if (r7 != null) goto L9;
    L11:
        if (r0 == false) goto L23;
        com.yy.hiyo.videorecord.d r8 = this.d;
        if (r8 == null) goto L24;
        r8.s();
        return;
    L24:
        return;
    L23:
        return;
    L9:
        if (r7.q() != true) goto L11;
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
        F();
        return;
    }

    public final void setMDoubleClickToGiveLiveRelativeLayout(@Nullable DoubleClickToLikeRelativeLayout r1) {
        this.i = r1;
    }

    public final void setMOnCallBack(@Nullable a r1) {
        this.h = r1;
    }

    public final void setMVideoReporter(@Nullable com.yy.hiyo.bbs.util.b r1) {
        this.j = r1;
    }

    public void setPosition(int r2) {
        this.c = r2;
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    public void setPostDefine(int r2) {
        this.g = r2;
        com.yy.hiyo.bbs.util.b r0 = this.j;
        if (r0 == null) goto L7;
        r0.d(r2);
        return;
    }

    public void setPostInfo(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.f = r2;
        com.yy.hiyo.bbs.util.b r0 = this.j;
        if (r0 == null) goto L7;
        r0.e(r2);
        return;
    }

    public final void setViewBorderColor(int r2) {
        this.k.f.setBorderColor(r2);
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.p(r2);
        return;
    }

    public final void setViewBorderWidth(int r2) {
        this.k.f.setBorderWidth(r2);
        com.yy.hiyo.videorecord.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.n(r2);
        return;
    }

    public final void u() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        DoubleClickToLikeRelativeLayout r0 = new DoubleClickToLikeRelativeLayout(r1, null, 2, null);
        this.i = r0;
        r0.setMOnClickBack(new b(this));
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void v() {
        VideoSectionInfo r0 = this.b;
        if (r0 == null) goto L14;
        if (r0 == null) goto L11;
        com.yy.hiyo.videorecord.d r1 = this.d;
        if (r1 == null) goto L9;
        long r2 = r1.c();
    L10:
        r0.setMVideoPlayStartPosition(r2);
        goto L11
    L9:
        r2 = 0;
    L11:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = getMViewEventListener();
        if (r3 == null) goto L14;
        VideoSectionInfo r4 = this.b;
        Intrinsics.e(r4);
        r3.W5(r4);
    L14:
        com.yy.hiyo.videorecord.d r5 = this.d;
        if (r5 == null) goto L20;
        com.yy.hiyo.bbs.util.b r6 = this.j;
        if (r6 == null) goto L21;
        r6.b(r5, "enter detail");
        return;
    L21:
        return;
    }

    public final boolean z() {
        if (this.k.d.getChildCount() > 0) goto L5;
    L9:
        return false;
    L5:
        if (getVisibility() != 0) goto L9;
        if (isAttachToWindow() == false) goto L9;
        return true;
    }
}
