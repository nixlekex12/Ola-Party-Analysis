package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import android.content.Context;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BasePost {
    public e(@NotNull Context r2, @NotNull CommonPostItemInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "info");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost
    public void G(@NotNull m r5) {
        Intrinsics.checkNotNullParameter(r5, "view");
        super.G(r5);
        boolean r0 = r5 instanceof CommonPostItemView;
        if (r0 == false) goto L5;
        ((CommonPostItemView) r5).setPageType(o());
    L5:
        boolean r1 = r5 instanceof k;
        if (r1 == false) goto L8;
        ((k) r5).setPageType(o());
    L8:
        if (r0 == true) goto L10;
        if (r1 == true) goto L10;
        return;
    L10:
        E(r5);
        m r6 = s();
        if (r6 == null) goto L15;
        r6.f3(q());
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void b(int r2) {
        super.b(r2);
        if ((s() instanceof CommonPostItemView) == false) goto L6;
        m r3 = s();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postitem.posttype.CommonPostItemView");
        ((CommonPostItemView) r3).setPosition(r());
    L6:
        if ((s() instanceof k) == false) goto L9;
        m r4 = s();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postitem.posttype.CommonPostItemViewDetailV1");
        ((k) r4).setPosition(r());
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost
    @Nullable
    protected ArrayList<PostImage> n() {
        if ((q() instanceof CommonPostItemInfo) == false) goto L12;
        BasePostInfo r0 = q();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo");
        if (((CommonPostItemInfo) r0).getImageSectionInfo() == null) goto L12;
        BasePostInfo r1 = q();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r2 = ((CommonPostItemInfo) r1).getImageSection();
        if (r2 != null) goto L13;
        return null;
    L13:
        return r2.a();
    L12:
        return super.n();
    }
}
