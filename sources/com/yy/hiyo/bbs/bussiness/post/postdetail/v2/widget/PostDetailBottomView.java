package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PostDetailBottomView extends BottomView {
    public PostDetailBottomView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public PostDetailBottomView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView, com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView
    public int h0() {
        return R.layout.view_post_bottom_v2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView
    public boolean r() {
        return false;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView, com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        if (o.i(r5) != null) goto L5;
        getLikeCntTv().setTextColor(getResources().getColor(R.color.color_0b0505));
        getCommentCntTv().setTextColor(getResources().getColor(R.color.color_0b0505));
        getLikeIv().setImageResource(R.drawable.post_like);
        getCommentIv().setImageResource(R.drawable.icon_post_comment);
        getShareIcon().setImageResource(R.drawable.bbs_icon_share);
        setBackgroundColor(-1);
    L6:
        super.setData(r5);
        k.E(getTimeTv());
        k.E(getBottomTv());
        k.E(getLikeAvatars());
        k.Y(this);
        return;
    L5:
        getLikeCntTv().setTextColor(-1);
        getCommentCntTv().setTextColor(-1);
        getLikeIv().setImageResource(R.drawable.post_like_white);
        getCommentIv().setImageResource(R.drawable.icon_post_comment_white);
        getShareIcon().setImageResource(R.drawable.icon_bbs_share_white);
        setBackgroundToNull();
        goto L6
    }
}
