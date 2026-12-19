package com.yy.hiyo.channel.plugins.bocai.ui.view.rule;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f {

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ b b;

        a(b r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.rule.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC1564b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ b b;

        ViewOnClickListenerC1564b(b r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public b() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r13) {
        View r0 = View.inflate(r13.getContext(), R.layout.layout_bocai_rule_channel, null);
        r13.setContentView(r0);
        ((RecycleImageView) r0.findViewById(R.id.rv_rule_close)).setOnClickListener(new a(this, r13));
        ((TextView) r0.findViewById(R.id.tv_rule_ok)).setOnClickListener(new ViewOnClickListenerC1564b(this, r13));
        Drawable r14 = x0.e(R.drawable.shape_rule_oval);
        r14.setBounds(0, 0, w0.d(8.0f), w0.d(8.0f));
        ImageSpan r1 = new ImageSpan(r14, 1);
        SpannableString r15 = new SpannableString("[] " + x0.k(R.string.tips_wealth_rule_first));
        r15.setSpan(r1, 0, 2, 33);
        ((TextView) r0.findViewById(R.id.tv_rule_first)).setText(r15);
        TextView r16 = (TextView) r0.findViewById(R.id.tv_rule_second);
        SpannableString r7 = new SpannableString("[] " + x0.k(R.string.tips_wealth_rule_second));
        r7.setSpan(r1, 0, 2, 33);
        r16.setText(r7);
        TextView r17 = (TextView) r0.findViewById(R.id.tv_rule_third);
        StringBuilder r8 = new StringBuilder();
        r8.append("[] ");
        WealthDataService r10 = WealthDataService.INSTANCE;
        r8.append(x0.l(R.string.tips_wealth_rule_third, new Object[]{Integer.valueOf(r10.getWealthDataModel().e())}));
        SpannableString r9 = new SpannableString(r8.toString());
        r9.setSpan(r1, 0, 2, 33);
        r17.setText(r9);
        TextView r18 = (TextView) r0.findViewById(R.id.tv_rule_four);
        SpannableString r2 = new SpannableString("[] " + x0.l(R.string.tips_wealth_rule_four, new Object[]{Integer.valueOf(r10.getWealthDataModel().e())}));
        r2.setSpan(r1, 0, 2, 33);
        r18.setText(r2);
    }
}
