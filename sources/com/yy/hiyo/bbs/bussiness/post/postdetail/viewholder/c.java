package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a<UnknowPostInfo, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.b> {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.b f;

    public c(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.b r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.f = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((UnknowPostInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a
    public /* bridge */ /* synthetic */ void u(BasePostInfo r1) {
        w((UnknowPostInfo) r1);
    }

    public void w(@NotNull UnknowPostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.u(r2);
    }
}
