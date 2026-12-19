package com.yy.hiyo.module.networkdiagnose.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.XQJustifyTextView;
import com.yy.framework.core.ui.f;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.module.networkdiagnose.Act.b;

/* JADX INFO: loaded from: classes8.dex */
public class CheckNetworkWindow extends DefaultWindow implements View.OnClickListener {
    private YYImageView a;
    private YYImageView b;
    private YYTextView c;
    private YYButton d;
    private View f;
    private XQJustifyTextView g;
    private b h;
    private f i;

    public CheckNetworkWindow(Context r1, g0 r2, String r3, f r4) {
        super(r1, r2, r3);
        this.i = r4;
        this.f = LayoutInflater.from(getContext()).inflate(R.layout.layout_checking_network, null);
        getBaseLayer().addView(this.f, new ViewGroup.LayoutParams(-1, -1));
        initView();
    }

    private void initView() {
        this.b = (YYImageView) this.f.findViewById(R.id.check_network_close_iv);
        this.a = (YYImageView) this.f.findViewById(R.id.check_network_status_iv);
        this.c = (YYTextView) this.f.findViewById(R.id.check_network_tips_progress_tv);
        YYButton r0 = (YYButton) this.f.findViewById(R.id.check_network_goto_btn);
        this.d = r0;
        r0.setVisibility(4);
        this.g = (XQJustifyTextView) this.f.findViewById(R.id.check_network_tips_tv);
        this.b.setOnClickListener(this);
        this.c.setText(p1.o(getResources().getString(R.string.check_network_progress_desc), new Object[]{"5%"}));
    }

    public static /* synthetic */ void uc(CheckNetworkWindow r0, View r1) {
        r0.wc(r1);
    }

    private /* synthetic */ void wc(View r2) {
        this.i.p(false, this);
    }

    public void Ac(com.yy.hiyo.module.networkdiagnose.a.C2122a r2) {
        this.h = r2.a();
        if (r2.b() == false) goto L5;
        this.c.setText(R.string.checking_network_config);
        this.d.setText(R.string.btn_ok);
        this.d.setOnClickListener(new a(this));
    L9:
        this.d.setVisibility(0);
        this.g.setVisibility(4);
        return;
    L5:
        b r3 = this.h;
        if (r3 == null) goto L8;
        this.c.setText(r3.a());
    L8:
        this.a.setImageResource(R.drawable.ic_checking_network_error);
        this.d.setOnClickListener(this);
        goto L9
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        this.i.p(false, this);
        if (R.id.check_network_goto_btn != r3.getId()) goto L8;
        b r4 = this.h;
        if (r4 == null) goto L9;
        r4.b((Activity) getContext());
        return;
    L9:
        return;
    }

    public void xc(int r5) {
        this.c.setText(p1.o(getResources().getString(R.string.check_network_progress_desc), new Object[]{r5 + "%"}));
    }
}
