package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback;

import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static int a(@NotNull b r0) {
            return 0;
        }
    }

    int getDefaultImageIndex();

    @Deprecated
    void getFullText(@NotNull String r1, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r2);

    int getPostDetailFrom();

    void postDeleted(@NotNull String r1);
}
