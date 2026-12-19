package com.yy.hiyo.mixmodule.feedback;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends RecyclerView.a0 {
    private YYTextView b;
    public View c;
    private b d;
    private com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a f;
    private int g;
    private String h;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            c.u(this.a).a(c.s(this.a), c.t(this.a));
        }
    }

    public c(View r2) {
        super(r2);
        this.c = r2;
        YYTextView r3 = (YYTextView) r2.findViewById(R.id.fk_types);
        this.b = r3;
        r3.setOnClickListener(new a(this));
    }

    static /* synthetic */ b s(c r0) {
        return r0.d;
    }

    static /* synthetic */ int t(c r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a u(c r0) {
        return r0.f;
    }

    private void w(int r3) {
        this.b.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, 0, 0, 0);
    }

    private String x(int r2) {
        if (r2 != 1) goto L8;
        int r3 = R.string.login_problem_report;
    L5:
        String r4 = x0.k(r3);
    L6:
        this.h = r4;
    L38:
        return this.h;
    L8:
        if (r2 != 2) goto L11;
        r3 = R.string.short_summary_game_related;
        goto L5
    L11:
        if (r2 != 3) goto L14;
        r3 = R.string.short_summary_personal_profile;
        goto L5
    L14:
        if (r2 != 4) goto L17;
        r3 = R.string.short_summary_chat_box;
        goto L5
    L17:
        if (r2 != 5) goto L20;
        r3 = R.string.short_summary_other_problems;
        goto L5
    L20:
        if (r2 != 6) goto L23;
        r3 = R.string.appeal_to_report;
        goto L5
    L23:
        if (r2 != 7) goto L26;
        r3 = R.string.short_summary_recharge_problem;
        goto L5
    L26:
        if (r2 != 8) goto L29;
        r4 = "产品体验";
        goto L6
    L29:
        if (r2 != 9) goto L32;
        r4 = "UI视检";
        goto L6
    L32:
        if (r2 != 10) goto L35;
        r4 = "功能BUG";
        goto L6
    L35:
        if (r2 != 11) goto L38;
        r3 = R.string.short_summary_premade_team;
        goto L5
    }

    public void v(int r2, b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.g = r2;
        this.d = r3;
        this.b.setText(x(r3.a()));
        if (r3.b() == false) goto L7;
        int r4 = R.drawable.feedback_radio_pre;
    L8:
        w(r4);
        return;
    L7:
        r4 = R.drawable.feedback_radio_nor;
        goto L8
    }

    public void y(com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a r1) {
        this.f = r1;
    }
}
