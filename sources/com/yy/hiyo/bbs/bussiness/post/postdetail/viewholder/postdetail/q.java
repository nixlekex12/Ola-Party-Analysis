package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentExpandPostInfo;

/* JADX INFO: loaded from: classes6.dex */
public class q extends BaseItemBinder.ViewHolder<CommentExpandPostInfo> {
    private TextView b;
    private View c;
    private b d;

    class a implements View.OnClickListener {
        final /* synthetic */ CommentExpandPostInfo a;
        final /* synthetic */ q b;

        a(q r1, CommentExpandPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (q.s(this.b) == null) goto L6;
            q.s(this.b).a(this.a);
            return;
        }
    }

    public interface b {
        void a(CommentExpandPostInfo r1);
    }

    public q(@NonNull View r2) {
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.tv_content);
        this.c = r2.findViewById(R.id.view_reply_down_divide);
    }

    static /* synthetic */ b s(q r0) {
        return r0.d;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentExpandPostInfo r1) {
        t(r1);
    }

    public void t(CommentExpandPostInfo r5) {
        super.setData(r5);
        TextView r0 = this.b;
        if (r5.hasShowAll == false) goto L5;
        int r1 = R.string.btn_post_content_collapse;
    L6:
        r0.setText(x0.k(r1));
        if (r5.hasShowAll == false) goto L9;
        int r2 = R.drawable.icon_arrow_up;
    L10:
        Drawable r3 = x0.e(r2);
        r3.setBounds(0, 0, w0.d(20.0f), w0.d(20.0f));
        this.b.setCompoundDrawables(null, null, r3, null);
        this.b.setOnClickListener(new a(this, r5));
        return;
    L9:
        r2 = R.drawable.icon_reply_view_down;
        goto L10
    L5:
        r1 = R.string.im_offical_view_more;
        goto L6
    }

    public void u(b r1) {
        this.d = r1;
    }
}
