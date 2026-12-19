package com.yy.hiyo.bbs.bussiness.post;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @Nullable
    public final <T extends BasePostInfo> l a(@NotNull Context r2, @NotNull T r3, @NotNull m r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((r3 instanceof CommonPostItemInfo) == false) goto L6;
        BasePost r0 = new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.e(r2, (CommonPostItemInfo) r3);
    L9:
        if (r0 == null) goto L11;
        r0.D(r5);
    L11:
        if (r0 == null) goto L13;
        r0.F(r6);
    L13:
        if (r0 == null) goto L15;
        r0.G(r4);
    L15:
        return r0;
    L6:
        if ((r3 instanceof UnknowPostInfo) == false) goto L8;
        r0 = new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.a(r2, (UnknowPostInfo) r3);
        goto L9
    L8:
        r0 = null;
        goto L9
    }
}
