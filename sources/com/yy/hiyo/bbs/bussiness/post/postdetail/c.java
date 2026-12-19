package com.yy.hiyo.bbs.bussiness.post.postdetail;

import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends g0 {
    void clickBack();

    void clickHeader(long r1);

    void clickMore(@NotNull BasePostInfo r1);

    void clickShare(@NotNull BasePostInfo r1);

    void commentChanged(@NotNull String r1, long r2);

    void delete(@NotNull String r1, @Nullable m0 r2);

    void getFullText(@NotNull String r1, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r2);

    int getPostDetaiFrom();

    void goToHagoSquare(@NotNull BackFlowInfo r1);

    void jumpDetail(@NotNull String r1);

    void like(@NotNull String r1, boolean r2, @Nullable m0 r3);

    void likeChanged(@NotNull String r1, boolean r2, long r3);

    void openAtWindow(int r1, int r2, @Nullable BasePostInfo r3, @NotNull CharSequence r4);

    void postDeleted(@NotNull String r1);

    void postShown(@NotNull String r1);

    void pullLiked(@NotNull String r1, @NotNull com.yy.hiyo.proto.r.d r2, boolean r3);

    void pullReply(@NotNull com.yy.hiyo.proto.r.d r1, @NotNull String r2, int r3);

    void refresh(@NotNull String r1);

    void report(int r1, @NotNull String r2, long r3, @NotNull String r5, @NotNull String r6, @NotNull com.yy.hiyo.bbs.base.callback.s r7);

    void requestPostDetail();

    void sendReply(@NotNull BasePostInfo r1, @Nullable BasePostInfo r2, @NotNull String r3, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r4);

    void setWindowEnableSwipeGesture(boolean r1);

    void topViewInited(@NotNull BasePostInfo r1);

    void viewReply(@NotNull com.yy.hiyo.proto.r.d r1, @NotNull String r2, int r3, @NotNull com.yy.hiyo.bbs.base.callback.t r4);
}
