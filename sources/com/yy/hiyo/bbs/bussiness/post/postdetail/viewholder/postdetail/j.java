package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;

/* JADX INFO: loaded from: classes6.dex */
public class j<CommentLikePostInfo> extends BaseItemBinder.ViewHolder<CommentLikePostInfo> {
    public TextView b;

    public j(View r2) {
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.tv_comment_like);
    }
}
