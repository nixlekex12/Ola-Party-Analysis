package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.base.bean.postinfo.DetailEnterPostInfo;
import com.yy.hiyo.bbs.base.z;

/* JADX INFO: loaded from: classes6.dex */
public class k extends BaseItemBinder.ViewHolder<DetailEnterPostInfo> {
    private TextView b;
    private b c;

    class a implements View.OnClickListener {
        final /* synthetic */ DetailEnterPostInfo a;
        final /* synthetic */ k b;

        a(k r1, DetailEnterPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (k.s(this.b) == null) goto L6;
            k.s(this.b).a(this.a.getPostId());
            return;
        }
    }

    public interface b {
        void a(String r1);
    }

    public k(View r2) {
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.tv_detail_enter);
    }

    static /* synthetic */ b s(k r0) {
        return r0.c;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(DetailEnterPostInfo r1) {
        t(r1);
    }

    public void t(DetailEnterPostInfo r3) {
        super.setData(r3);
        z.b(this.b, w0.d(10.0f));
        this.b.setOnClickListener(new a(this, r3));
    }

    public void u(b r1) {
        this.c = r1;
    }
}
