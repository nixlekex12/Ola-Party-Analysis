package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a<CommonPostItemInfo, k> {

    @NotNull
    private final k f;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.a$a, reason: collision with other inner class name */
    public static final class C1104a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a {
        final /* synthetic */ a a;

        C1104a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a
        public void a(@Nullable String r2) {
            if (r.e(r2) == true) goto L6;
            this.a.t().B3(r2);
            return;
        }
    }

    public a(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.f = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((CommonPostItemInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a
    public /* bridge */ /* synthetic */ void u(BasePostInfo r1) {
        w((CommonPostItemInfo) r1);
    }

    public void w(@NotNull CommonPostItemInfo r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (r3.getImageSection() == null) goto L7;
        com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b r0 = s();
        if (r0 == null) goto L7;
        t().setDefaultImageIndex(r0.getDefaultImageIndex());
    L7:
        super.u(r3);
        TextSectionInfo r4 = r3.getTextSection();
        if (r4 == null) goto L15;
        String r5 = r4.getMUrl();
        if (r5 == null) goto L16;
        com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b r1 = s();
        if (r1 == null) goto L17;
        r1.getFullText(r5, new C1104a(this));
        return;
    L17:
        return;
    L16:
        return;
    }
}
