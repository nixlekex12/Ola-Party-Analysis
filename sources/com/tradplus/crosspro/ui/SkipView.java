package com.tradplus.crosspro.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.common.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SkipView extends LinearLayout {
    private Context context;
    private LinearLayout cp_layout_skip;
    private TextView cp_tv_skip;

    class a implements View.OnClickListener {
        final /* synthetic */ PlayerView.OnPlayerListener a;
        final /* synthetic */ SkipView b;

        a(SkipView r1, PlayerView.OnPlayerListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.onVideoSkip();
        }
    }

    public SkipView(Context r1) {
        super(r1);
    }

    public SkipView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public void hideView() {
        this.cp_layout_skip.setVisibility(8);
    }

    public void init(Context r3, PlayerView.OnPlayerListener r4) {
        this.context = r3;
        View.inflate(r3, ResourceUtils.getLayoutIdByName(r3, "cp_layout_skip"), this);
        this.cp_tv_skip = (TextView) findViewById(ResourceUtils.getViewIdByName(r3, "cp_tv_skip"));
        this.cp_layout_skip = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(r3, "cp_layout_skip"));
        if (TradPlus.invoker().getChinaHandler() == null) goto L5;
        TextView r5 = this.cp_tv_skip;
        String r0 = "关闭";
    L6:
        r5.setText(r0);
        this.cp_layout_skip.setOnClickListener(new a(this, r4));
        return;
    L5:
        r5 = this.cp_tv_skip;
        r0 = "Close";
        goto L6
    }

    public void showView() {
        this.cp_layout_skip.setVisibility(0);
    }
}
