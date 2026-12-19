package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.b0;

/* JADX INFO: loaded from: classes6.dex */
public class m extends BaseItemBinder.ViewHolder<b0> {
    private RecycleImageView b;
    private TextView c;

    public m(View r2) {
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.rv_detail_error);
        this.c = (TextView) r2.findViewById(R.id.tv_detail_error);
    }

    public void s(b0 r2) {
        super.setData(r2);
        int r3 = r2.a();
        if (r3 != 0) goto L7;
        this.c.setText(x0.k(R.string.tips_post_like_list_empty));
        RecycleImageView r4 = this.b;
        int r0 = R.drawable.ic_post_like_empty;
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
    public /* bridge */ /* synthetic */ void setData(b0 r1) {
        s(r1);
    }
}
