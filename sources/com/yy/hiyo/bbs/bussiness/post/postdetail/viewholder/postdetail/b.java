package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentErrorPostInfo;

/* JADX INFO: loaded from: classes6.dex */
public class b extends BaseItemBinder.ViewHolder<CommentErrorPostInfo> {
    private RecycleImageView b;
    private TextView c;

    public b(View r2) {
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.rv_detail_error);
        this.c = (TextView) r2.findViewById(R.id.tv_detail_error);
    }

    public void s(CommentErrorPostInfo r2) {
        super.setData(r2);
        int r3 = r2.getStatus();
        if (r3 != 0) goto L7;
        this.c.setText(x0.k(R.string.tips_reply_null));
        RecycleImageView r4 = this.b;
        int r0 = R.drawable.default_no_data;
    L5:
        com.yy.base.imageloader.g.P(r4, r0);
        return;
    L7:
        if (r3 != 1) goto L10;
        this.c.setText(x0.k(R.string.str_network_not_capable));
        r4 = this.b;
        r0 = R.drawable.default_error_status;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentErrorPostInfo r1) {
        s(r1);
    }
}
