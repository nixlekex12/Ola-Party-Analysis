package com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.e;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b extends YYLinearLayout {
    private RecyclerView a;
    private InterfaceC1559b b;
    private com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.a c;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.r(this.a) != null) goto L5;
            return;
        L5:
            if (b.s(this.a) == null) goto L9;
            b.r(this.a).a(b.s(this.a).u(b.s(this.a).v()));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.b$b, reason: collision with other inner class name */
    public interface InterfaceC1559b {
        void a(com.yy.hiyo.channel.plugins.bocai.data.bean.d r1);
    }

    public b(Context r1, InterfaceC1559b r2) {
        super(r1);
        this.b = r2;
        u();
    }

    static /* synthetic */ InterfaceC1559b r(b r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.a s(b r0) {
        return r0.c;
    }

    private void u() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        e.d(this, 0, 0, 0, w0.d(20.0f));
        setBackgroundColor(Color.parseColor("#E6272735"));
        setOrientation(1);
        YYTextView r4 = new YYTextView(getContext());
        r4.setText(x0.k(R.string.short_title_bocai_name));
        r4.setTextColor(x0.b(R.color.white));
        r4.setTextSize(15.0f);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.topMargin = w0.d(25.0f);
        r7.leftMargin = w0.d(15.0f);
        r7.rightMargin = w0.d(15.0f);
        r7.setMarginStart(w0.d(15.0f));
        r7.setMarginEnd(w0.d(15.0f));
        r4.setLayoutParams(r7);
        addView(r4);
        YYTextView r5 = new YYTextView(getContext());
        r5.setText(x0.k(R.string.tips_wealth_diamond_setting));
        r5.setTextColor(Color.parseColor("#80ffffff"));
        r5.setTextSize(9.0f);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.topMargin = w0.d(12.0f);
        r8.leftMargin = w0.d(15.0f);
        r8.rightMargin = w0.d(15.0f);
        r8.setMarginStart(w0.d(15.0f));
        r8.setMarginEnd(w0.d(15.0f));
        r5.setLayoutParams(r8);
        addView(r5);
        this.a = new YYRecyclerView(getContext(), "DiamondSettingPanel");
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -2);
        r6.topMargin = w0.d(15.0f);
        r6.leftMargin = w0.d(5.0f);
        r6.rightMargin = w0.d(5.0f);
        r6.setMarginStart(w0.d(5.0f));
        r6.setMarginEnd(w0.d(5.0f));
        this.a.setLayoutParams(r6);
        GridLayoutManager r1 = new GridLayoutManager(getContext(), 4);
        this.a.setLayoutManager(r1);
        addView(this.a);
        YYTextView r2 = new YYTextView(getContext());
        r2.setTextSize(18.0f);
        r2.setText(x0.k(R.string.ok));
        r2.setTextColor(x0.b(R.color.white));
        r2.setBackgroundResource(R.drawable.shape_ffc102_24);
        r2.setGravity(17);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(w0.d(200.0f), w0.d(40.0f));
        r3.gravity = 1;
        r3.topMargin = w0.d(20.0f);
        r2.setLayoutParams(r3);
        r2.setOnClickListener(new a(this));
        addView(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setData(List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> r2) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.a r0 = new com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.a(r2);
        this.c = r0;
        RecyclerView r3 = this.a;
        if (r3 == null) goto L5;
        r3.setAdapter(r0);
    L5:
        int r4 = d1.l("key_wealth_config_select", 0);
        this.c.y(r4);
    }
}
