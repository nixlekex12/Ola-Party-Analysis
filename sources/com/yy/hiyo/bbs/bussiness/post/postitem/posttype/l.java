package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface l {
    void a(@NotNull BasePostInfo r1);

    void b(int r1);

    void c(@NotNull com.yy.appbase.common.event.b r1, @NotNull BasePostInfo r2);

    void d(@NotNull com.yy.hiyo.bbs.bussiness.post.b r1);

    void setChannelPostInfo(@Nullable ChannelPostInfo r1);
}
