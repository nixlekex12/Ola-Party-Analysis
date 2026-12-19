package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class e<T extends BasePostInfo> extends BaseVH<T> {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.a d;

    @NotNull
    private final CommonPostListView f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l g;

    public e(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.a r3, @NotNull CommonPostListView r4) {
        Intrinsics.checkNotNullParameter(r3, "postView");
        Intrinsics.checkNotNullParameter(r4, "commonPostListData");
        super(r3, null, 2, null);
        this.d = r3;
        this.f = r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((BasePostInfo) r1);
    }

    public void w(@NotNull T r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l r0 = this.g;
        if (r0 != null) goto L13;
        com.yy.hiyo.bbs.bussiness.post.f r1 = com.yy.hiyo.bbs.bussiness.post.f.a;
        Context r2 = this.d.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "postView.context");
        com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l r3 = r1.a(r2, r8, this.d, this.f.getPostAttachType(), this.f.getDetailFrom());
        this.g = r3;
        if (r3 == null) goto L7;
        r3.b(this.f.u0(r8));
    L7:
        com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l r4 = this.g;
        if (r4 == null) goto L10;
        com.yy.appbase.common.event.b r5 = t();
        Intrinsics.e(r5);
        r4.c(r5, r8);
    L10:
        com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l r9 = this.g;
        if (r9 == null) goto L16;
        r9.setChannelPostInfo(this.f.getChannelPostInfo());
    L16:
        if (this.f.Q0() == true) goto L19;
        this.d.onPageHide();
        return;
    L19:
        return;
    L13:
        if (r0 == null) goto L16;
        r0.a(r8);
        goto L16
    }
}
