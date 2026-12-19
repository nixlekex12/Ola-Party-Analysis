package com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost;

import android.content.Context;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BasePost {
    public a(@NotNull Context r2, @NotNull UnknowPostInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "info");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.BasePost
    public void G(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super.G(r2);
        if ((r2 instanceof c) == false) goto L5;
    L6:
        E(r2);
        m r3 = s();
        if (r3 == null) goto L11;
        r3.f3(q());
        return;
    L11:
        return;
    L5:
        if ((r2 instanceof b) == true) goto L6;
    }
}
