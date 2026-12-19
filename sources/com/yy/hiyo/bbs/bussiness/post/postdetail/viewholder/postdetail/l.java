package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;

/* JADX INFO: loaded from: classes6.dex */
public class l extends BaseItemBinder.ViewHolder<BackFlowInfo> {
    private YYTextView b;

    public l(View r2) {
        super(r2);
        this.b = (YYTextView) this.itemView.findViewById(R.id.tv_hago_square);
    }

    public void s(BackFlowInfo r2) {
        super.setData(r2);
        if (r2 == null) goto L11;
        int r3 = r2.from;
        if (r3 != 1) goto L9;
        YYTextView r4 = this.b;
        int r0 = R.string.title_go_to_hago_square;
    L7:
        r4.setText(x0.k(r0));
        return;
    L9:
        if (r3 != 2) goto L13;
        r4 = this.b;
        r0 = R.string.title_go_to_channel_zone;
        goto L7
    L13:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(BackFlowInfo r1) {
        s(r1);
    }
}
