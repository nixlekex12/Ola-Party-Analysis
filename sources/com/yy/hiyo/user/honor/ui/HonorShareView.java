package com.yy.hiyo.user.honor.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.honor.HonorInfo;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.user.a;

/* JADX INFO: loaded from: classes9.dex */
public class HonorShareView extends YYLinearLayout {
    private RecycleImageView a;
    private TextView b;
    private TextView c;
    private RecycleImageView d;

    public HonorShareView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r();
    }

    public HonorShareView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r();
    }

    private void r() {
        setOrientation(1);
        View.inflate(getContext(), R.layout.honor_share_view_layout, this);
        this.a = (RecycleImageView) findViewById(R.id.bg_honor_share);
        this.b = (TextView) findViewById(R.id.tv_honor_name);
        this.c = (TextView) findViewById(R.id.tv_honor_desc);
        this.d = (RecycleImageView) findViewById(R.id.iv_honor_img);
        s();
    }

    private void s() {
        DyResLoader.a.f(this.a, a.a);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void u(HonorInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.b.setText(r3.getName());
        this.c.setText(r3.getDesc());
        g.Q(this.d, r3.getBicon());
    }
}
