package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.f0;
import com.yy.hiyo.bbs.base.bean.j0;
import com.yy.hiyo.bbs.base.bean.r0;
import com.yy.hiyo.bbs.bussiness.common.LiveRoomStreamCardView;
import com.yy.hiyo.bbs.bussiness.common.RoomCardView;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ShareChannelSectionView extends BaseSectionView {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.p d;
    private boolean f;
    private boolean g;
    private boolean h;

    public ShareChannelSectionView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.b = kotlin.k.b(new ShareChannelSectionView$liveStreamView$2(r2, this));
        this.c = kotlin.k.b(new ShareChannelSectionView$normalRoomView$2(r2, this));
        setOrientation(1);
    }

    public /* synthetic */ ShareChannelSectionView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void A(boolean r2) {
        getLiveStreamView().B3(r2);
    }

    private final void D(boolean r1) {
        A(r1);
    }

    private final void E(boolean r2) {
        if (this.h == r2) goto L6;
        this.h = r2;
        D(r2);
        return;
    }

    private final LiveRoomStreamCardView getLiveStreamView() {
        return (LiveRoomStreamCardView) this.b.getValue();
    }

    private final RoomCardView getNormalRoomView() {
        return (RoomCardView) this.c.getValue();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a s(ShareChannelSectionView r0) {
        return r0.getMViewEventListener();
    }

    public final void B(boolean r1) {
        this.g = r1;
        if (r1 == true) goto L5;
    L7:
        boolean r2 = false;
    L8:
        E(r2);
        return;
    L5:
        if (this.f == false) goto L7;
        r2 = true;
        goto L8
    }

    public final void C(boolean r1) {
        this.f = r1;
        E(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    @Deprecated
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    public final boolean u() {
        com.yy.hiyo.bbs.base.bean.sectioninfo.p r0 = this.d;
        f0 r1 = null;
        if (r0 == null) goto L5;
        r0 r2 = r0.a();
    L7:
        if ((r2 instanceof f0) == false) goto L10;
        r1 = (f0) r2;
    L10:
        if (r1 != null) goto L12;
        return false;
    L12:
        if (r1.i() == true) goto L16;
        return true;
    L16:
        return false;
    L5:
        r2 = null;
        goto L7
    }

    public final void z(@Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.p r2) {
        A(false);
        this.d = r2;
        if (r2 != null) goto L6;
        D(false);
        com.yy.weight.extensions.k.E(this);
        return;
    L6:
        if (r2 == null) goto L22;
        r0 r3 = r2.a();
        if (r3 == null) goto L23;
        removeAllViews();
        if ((r3 instanceof f0) == false) goto L16;
        LiveRoomStreamCardView r0 = getLiveStreamView();
        r0.set((f0) r3);
        View r1 = r0;
        if (this.h == false) goto L18;
        A(true);
        r1 = r0;
    L18:
        addView(r1);
        com.yy.weight.extensions.k.Y(this);
        return;
    L16:
        if ((r3 instanceof j0) == false) goto L21;
        RoomCardView r4 = getNormalRoomView();
        r4.set((j0) r3);
        r1 = r4;
        goto L18
    L21:
        throw new NoWhenBranchMatchedException();
    L23:
        return;
    }
}
