package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements CommonPostListView.c {

    @Nullable
    private final BasePostInfo a;

    public l(@Nullable BasePostInfo r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.common.CommonPostListView.c
    public void a(int r16, @NotNull com.yy.hiyo.bbs.base.bean.e0 r17, @NotNull com.yy.appbase.common.helper.i r18) {
        Intrinsics.checkNotNullParameter(r17, "itemData");
        Intrinsics.checkNotNullParameter(r18, "visibleInfo");
        if ((r17 instanceof BasePostInfo) == false) goto L34;
        BasePostInfo r4 = (BasePostInfo) r17;
        if (r4.getPostId() == null) goto L35;
        Long r1 = r4.getCreatorUid();
        long r5 = com.yy.appbase.account.b.n();
        if (r1 != null) goto L10;
    L11:
        String r2 = r4.getPostId();
        if (r2 == null) goto L18;
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L18;
        com.yy.hiyo.bbs.base.service.h r6 = (com.yy.hiyo.bbs.base.service.h) r3.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r6 == null) goto L18;
        r6.DM(kotlin.collections.r.e(r2));
    L18:
        b1 r7 = b1.a;
        String r8 = String.valueOf(r16 + 1);
        String r9 = String.valueOf(r18.a());
        String r10 = String.valueOf(r18.b());
        BasePostInfo r11 = this.a;
        if (r11 == null) goto L24;
        String r12 = r11.getToken();
        if (r12 == null) goto L24;
        String r13 = r12;
    L25:
        BasePostInfo r14 = this.a;
        if (r14 == null) goto L31;
        String r15 = r14.getPostId();
        if (r15 == null) goto L31;
        String r19 = r15;
    L32:
        b1.n0(r7, r4, 3, r8, r9, r10, r13, r19, 0, null, 384, null);
        return;
    L31:
        r19 = "";
    L24:
        r13 = "";
        goto L25
    L10:
        if (r1.longValue() == r5) goto L18;
    L35:
        return;
    }
}
