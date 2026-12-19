package com.yy.hiyo.channel.component.play.activity;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class e extends a {
    private CircleImageView b;
    private TextView c;
    private YYTextView d;
    private YYTextView f;
    private ActivityAction g;
    private b h;
    private int i;

    public e(View r2, int r3) {
        super(r2);
        this.i = r3;
        CircleImageView r4 = (CircleImageView) r2.findViewById(R.id.iv_activity_image);
        this.b = r4;
        r4.l(false);
        this.c = (TextView) r2.findViewById(R.id.tv_activity_name);
        this.d = (YYTextView) r2.findViewById(R.id.view_activity_red);
        this.f = (YYTextView) r2.findViewById(R.id.view_activity_yellow);
        this.c.setTextColor(this.i);
        r2.setOnClickListener(new d(this));
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        b r3 = this.h;
        if (r3 == null) goto L6;
        r3.p6(this.g);
        return;
    }

    public static /* synthetic */ void t(e r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private boolean u() {
        String r0 = com.yy.appbase.account.b.w();
        if ("AE".equalsIgnoreCase(r0) == false) goto L5;
    L20:
        return true;
    L5:
        if ("VN".equalsIgnoreCase(r0) == true) goto L20;
        if ("TH".equalsIgnoreCase(r0) == true) goto L20;
        if ("SA".equalsIgnoreCase(r0) == true) goto L20;
        if ("EG".equalsIgnoreCase(r0) == true) goto L20;
        if ("BR".equalsIgnoreCase(r0) == true) goto L20;
        if ("IN".equalsIgnoreCase(r0) == true) goto L20;
        if ("ID".equalsIgnoreCase(r0) == true) goto L20;
        return false;
    }

    private void w(ActivityAction r9) {
        int r1 = 0;
        if (TextUtils.isEmpty(r9.floatGameLabel) == true) goto L6;
        this.d.setBackgroundResource(R.drawable.shape_f93f55_7dp);
        this.d.setText(r9.floatGameLabel);
        this.d.setVisibility(0);
        return;
    L6:
        if (r9.linkType != ActivityAction.LinkShowType.APP) goto L9;
    L7:
        this.d.setVisibility(8);
        return;
    L9:
        if (r9.linkUrl.contains("iscp=true") == false) goto L15;
        long r4 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.cp.base.a.class)).Iq().getCpApplyCount();
        if (r4 <= 0) goto L15;
        this.d.setText(r4 + "");
        this.d.setBackgroundResource(R.drawable.shape_ff4a6d_7dp);
        this.d.setVisibility(0);
        return;
    L15:
        if (u() == false) goto L7;
        this.d.setText(x0.k(R.string.tips_activity_new));
        this.d.setBackgroundResource(R.drawable.shape_ff4a6d_7dp);
        YYTextView r0 = this.d;
        if (r9.hasRead == false) goto L20;
        r1 = 8;
    L20:
        r0.setVisibility(r1);
    }

    @Override // com.yy.hiyo.channel.component.play.activity.a
    void s(ActivityAction r5) {
        super.s(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        this.g = r5;
        this.c.setText(r5.title);
        com.yy.base.imageloader.g.Q(this.b, this.g.iconUrl);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.b.getLayoutParams())).topMargin = w0.d(10.0f);
        if (TextUtils.isEmpty(r5.tagName) == false) goto L8;
        this.f.setVisibility(8);
    L9:
        w(r5);
        if (r5.linkType == ActivityAction.LinkShowType.FLOAT_GAME) goto L12;
        return;
    L12:
        if ("danzhu".equals(r5.linkUrl) == false) goto L16;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", com.yy.appbase.account.b.n() + "").p("game_id", "danzhu").p("exposure_position", "1").p("exposure_click", "2"));
        return;
    L16:
        return;
    L8:
        this.f.setVisibility(0);
        this.f.setText(r5.tagName);
        goto L9
    }

    public void v(b r1) {
        this.h = r1;
    }
}
