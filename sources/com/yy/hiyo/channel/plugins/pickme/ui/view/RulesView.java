package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public class RulesView extends YYLinearLayout {
    private YYTextView a;

    public RulesView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r(r1);
    }

    public RulesView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r(r1);
    }

    private void r(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_rules_item_view_channel, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setOrientation(0);
        this.a = (YYTextView) findViewById(R.id.tv_rule);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setRule(String r2) {
        this.a.setText(r2);
    }
}
