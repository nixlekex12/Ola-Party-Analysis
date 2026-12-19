package com.yy.hiyo.channel.component.contribution.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FlowLayout extends YYFrameLayout {
    private List<String> a;
    private CircleImageView b;
    private CircleImageView c;
    private CircleImageView d;

    public FlowLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        createView(r1);
    }

    public FlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        createView(r1);
    }

    private void createView(Context r2) {
        View.inflate(r2, R.layout.layout_flow_header_channel, this);
        this.b = (CircleImageView) findViewById(R.id.iv_flow_first);
        this.c = (CircleImageView) findViewById(R.id.iv_flow_second);
        this.d = (CircleImageView) findViewById(R.id.iv_flow_third);
    }

    private void gc() {
        if (this.a.size() != 0) goto L8;
        this.b.setVisibility(8);
    L5:
        this.c.setVisibility(8);
    L6:
        this.d.setVisibility(8);
        return;
    L8:
        if (this.a.size() != 1) goto L11;
        this.b.setVisibility(0);
        g.R(this.b, this.a.get(0) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        goto L5
    L11:
        if (this.a.size() != 2) goto L14;
        this.b.setVisibility(0);
        g.R(this.b, this.a.get(0) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        this.c.setVisibility(0);
        g.R(this.c, this.a.get(1) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        goto L6
    L14:
        if (this.a.size() < 3) goto L18;
        this.b.setVisibility(0);
        g.R(this.b, this.a.get(0) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        this.c.setVisibility(0);
        g.R(this.c, this.a.get(1) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        this.d.setVisibility(0);
        g.R(this.d, this.a.get(2) + x1.s(w0.d(14.0f)), R.drawable.profile_default_header);
        return;
    }

    public int getUrlSize() {
        List<String> r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setUrls(List<String> r2) {
        this.a.clear();
        this.a.addAll(r2);
        gc();
    }
}
