package com.yy.hiyo.mixmodule.feedback;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class k extends YYFrameLayout {
    private static final int[] C = null;
    private static final int[] D = null;
    private final List<com.yy.hiyo.mixmodule.feedback.b> A;
    com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a B;
    private Context a;
    private r b;
    private RoundImageView c;
    private YYTextView d;
    private YYImageView f;
    private YYEditText g;
    private YYRelativeLayout h;
    private View i;
    private final int j;
    private Drawable k;
    private Drawable l;
    private YYEditText m;
    private String n;
    private int o;
    private List<YYTextView> p;
    private RecyclerView q;
    private com.yy.hiyo.mixmodule.feedback.a r;
    private View s;
    private boolean t;
    private long u;
    private YYTextView v;
    private YYEditText w;
    private String x;
    private com.yy.framework.core.ui.dialog.frame.h y;
    private int[] z;

    class a implements View.OnClickListener {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            k.gc(this.a).Av();
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
            k.hc(this.a);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class c implements TextWatcher {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
            k.hc(this.a);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ k a;

        d(k r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.yy.base.imageloader.g.R(k.qc(this.a), null, -1);
            k.uc(this.a).setVisibility(4);
            k.qc(this.a).setVisibility(4);
            k.xc(this.a, null);
            k.Bc(this.a, null);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ k a;

        e(k r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            if ((System.currentTimeMillis() - k.Cc(this.a)) <= 1000) goto L19;
            k.Ec(this.a, System.currentTimeMillis());
            if (k.Fc(this.a) == true) goto L7;
            String r5 = k.lc(this.a);
            if (p1.E(r5) == false) goto L17;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.feedback_contact_info), 1);
            return;
        L17:
            k.gc(this.a).PB(k.Jc(this.a), k.wc(this.a), k.jc(this.a), r5, k.Ac(this.a));
            return;
        L7:
            if (k.Ic(this.a).getText() != null) goto L9;
        L12:
            ToastUtils.q(com.yy.base.g.b, "请填写报告人，再提交Bug!", 1);
            return;
        L9:
            if (p1.E(k.Ic(this.a).getText().toString()) == true) goto L12;
            k.gc(this.a).PB(k.Jc(this.a), k.wc(this.a), k.jc(this.a) + "    " + k.Ic(this.a).getText().toString(), k.lc(this.a), k.Ac(this.a));
            return;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ k a;

        f(k r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            a0.b(k.mc(this.a), r2);
        }
    }

    class g implements com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a {
        final /* synthetic */ k a;

        g(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.a
        public void a(com.yy.hiyo.mixmodule.feedback.b r2, int r3) {
            k.pc(this.a, r2.a(), false);
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.a a;
        final /* synthetic */ k b;

        h(k r1, com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.a();
            d1.u("feedback_recharge_tip_show", false);
        }
    }

    static {
        C = new int[]{1, 2, 3, 11, 4, 5, 7};
        D = new int[]{8, 9, 10};
    }

    public k(Context r3, int r4, r r5, boolean r6) {
        super(r3);
        this.j = 10;
        this.o = -1;
        this.p = new ArrayList();
        this.u = 0;
        this.A = new ArrayList();
        this.B = new g(this);
        this.a = r3;
        this.b = r5;
        this.y = new com.yy.framework.core.ui.dialog.frame.h(this.a);
        this.t = r6;
        Mc();
    }

    static /* synthetic */ String Ac(k r0) {
        return r0.x;
    }

    static /* synthetic */ String Bc(k r0, String r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ long Cc(k r2) {
        return r2.u;
    }

    static /* synthetic */ long Ec(k r0, long r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ boolean Fc(k r0) {
        return r0.t;
    }

    static /* synthetic */ YYEditText Ic(k r0) {
        return r0.w;
    }

    static /* synthetic */ int Jc(k r0) {
        return r0.o;
    }

    private void Kc() {
        YYEditText r0 = this.g;
        if (r0 != null) goto L5;
    L13:
        cd(false);
        return;
    L5:
        if (r0.getText() == null) goto L13;
        if (p1.E(this.g.getText().toString()) == true) goto L13;
        String r1 = getContactInfo();
        if (this.t == false) goto L11;
    L12:
        cd(true);
        return;
    L11:
        if (p1.G(r1) == false) goto L13;
        goto L12
    }

    private void Mc() {
        this.s = LayoutInflater.from(this.a).inflate(R.layout.layout_feedback_pager, this);
        Nc();
    }

    private void Nc() {
        this.h = (YYRelativeLayout) findViewById(R.id.rl_feedback_root);
        this.c = (RoundImageView) findViewById(R.id.fk_select_img);
        RecyclerView r0 = (RecyclerView) findViewById(R.id.feedback_list);
        this.q = r0;
        r0.setLayoutManager(new LinearLayoutManager(this.a));
        com.yy.hiyo.mixmodule.feedback.a r1 = new com.yy.hiyo.mixmodule.feedback.a();
        this.r = r1;
        this.q.setAdapter(r1);
        if (this.t == false) goto L5;
        this.z = D;
    L6:
        int[] r2 = this.z;
        int r3 = r2.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        Integer r5 = Integer.valueOf(r2[r4]);
        this.A.add(new com.yy.hiyo.mixmodule.feedback.b(r5, false));
        r4 = r4 + 1;
        goto L7
    L9:
        this.r.t(this.B);
        this.r.setData(this.A);
        this.f = (YYImageView) findViewById(R.id.image_del);
        this.g = (YYEditText) findViewById(R.id.fk_suggest_edit);
        this.d = (YYTextView) findViewById(R.id.btn_submit);
        this.i = findViewById(R.id.add_pic_container);
        this.m = (YYEditText) findViewById(R.id.fk_contactinfo);
        View r6 = findViewById(R.id.people);
        this.v = (YYTextView) findViewById(R.id.people_name);
        this.w = (YYEditText) findViewById(R.id.people_name_edit);
        if (this.t == false) goto L12;
        r6.setVisibility(0);
        this.v.setVisibility(0);
        this.w.setVisibility(0);
    L12:
        Drawable r7 = getResources().getDrawable(R.drawable.feedback_radio_pre);
        this.k = r7;
        r7.setBounds(0, 0, r7.getMinimumWidth(), this.k.getMinimumHeight());
        Drawable r8 = getResources().getDrawable(R.drawable.feedback_radio_nor);
        this.l = r8;
        r8.setBounds(0, 0, r8.getMinimumWidth(), this.l.getMinimumHeight());
        TextView r9 = (TextView) findViewById(R.id.feedback_agreement);
        if (r9 == null) goto L15;
        r9.setText(x0.k(R.string.tips_feedback_video_report));
    L15:
        this.i.setOnClickListener(new a(this));
        this.g.addTextChangedListener(new b(this));
        this.m.addTextChangedListener(new c(this));
        this.f.setOnClickListener(new d(this));
        this.d.setOnClickListener(new e(this));
        this.h.setOnClickListener(new f(this));
        Kc();
        return;
    L5:
        this.z = C;
        goto L6
    }

    private void Oc(int r4, boolean r5) {
        this.o = r4;
        Iterator<com.yy.hiyo.mixmodule.feedback.b> r0 = this.A.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.mixmodule.feedback.b r1 = r0.next();
        if (r1.a() != r4) goto L8;
        boolean r2 = true;
    L9:
        r1.c(r2);
        goto L4
    L8:
        r2 = false;
        goto L9
    L11:
        if (this.A.size() <= 0) goto L14;
        this.r.notifyDataSetChanged();
    L14:
        if (this.o != 7) goto L21;
        if (r5 == false) goto L22;
        Uc();
        return;
    L22:
        return;
    }

    private void Uc() {
        if (d1.g("feedback_recharge_tip_show", true) == false) goto L6;
        com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.a r0 = new com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.a(this.h, this.a);
        r0.c("不再提醒", new h(this, r0)).g(x0.k(R.string.desc_recharge_problem_tips)).h(R.color.white).d(R.color.black_333333).e(R.color.colorAccent).f(4000).i();
        return;
    }

    static /* synthetic */ r gc(k r0) {
        return r0.b;
    }

    private String getContactInfo() {
        if (this.m.getText() == null) goto L5;
        String r0 = this.m.getText().toString();
    L7:
        if (com.yy.base.utils.r.e(r0) == false) goto L10;
        return "";
    L10:
        return r0;
    L5:
        r0 = "";
        goto L7
    }

    private String getMsg() {
        int r0 = this.o;
        if (r0 != 1) goto L7;
        int r1 = R.string.login_problem_report;
    L5:
        String r2 = x0.k(r1);
    L38:
        if (this.g.getText() == null) goto L40;
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        r3.append("--");
        r3.append(this.g.getText().toString());
    L42:
        return r3.toString();
    L40:
        r3 = new StringBuilder();
        r3.append(r2);
        r3.append("--");
        goto L42
    L7:
        if (r0 != 2) goto L10;
        r1 = R.string.short_summary_game_related;
        goto L5
    L10:
        if (r0 != 3) goto L13;
        r1 = R.string.short_summary_personal_profile;
        goto L5
    L13:
        if (r0 != 4) goto L16;
        r1 = R.string.short_summary_chat_box;
        goto L5
    L16:
        if (r0 != 5) goto L19;
        r1 = R.string.short_summary_other_problems;
        goto L5
    L19:
        if (r0 != 6) goto L22;
        r1 = R.string.appeal_to_report;
        goto L5
    L22:
        if (r0 != 7) goto L25;
        r1 = R.string.short_summary_recharge_problem;
        goto L5
    L25:
        if (r0 != 11) goto L28;
        r2 = "gangup issue";
        goto L38
    L28:
        if (r0 != 8) goto L31;
        r2 = "产品体验";
        goto L38
    L31:
        if (r0 != 9) goto L34;
        r2 = "UI视检";
        goto L38
    L34:
        if (r0 != 10) goto L36;
        r2 = "功能BUG";
        goto L38
    L36:
        r2 = "";
        goto L38
    }

    static /* synthetic */ void hc(k r0) {
        r0.Kc();
    }

    static /* synthetic */ String jc(k r0) {
        return r0.getMsg();
    }

    static /* synthetic */ String lc(k r0) {
        return r0.getContactInfo();
    }

    static /* synthetic */ Context mc(k r0) {
        return r0.a;
    }

    static /* synthetic */ void pc(k r0, int r1, boolean r2) {
        r0.Oc(r1, r2);
    }

    static /* synthetic */ RoundImageView qc(k r0) {
        return r0.c;
    }

    static /* synthetic */ YYImageView uc(k r0) {
        return r0.f;
    }

    static /* synthetic */ String wc(k r0) {
        return r0.n;
    }

    static /* synthetic */ String xc(k r0, String r1) {
        r0.n = r1;
        return r1;
    }

    public void Sc(String r4) {
        if (p1.G(r4) == false) goto L5;
        com.yy.base.imageloader.g.R(this.c, r4, -1);
        RoundImageView r0 = this.c;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.f.setVisibility(r1);
        this.n = r4;
        return;
    L5:
        com.yy.base.imageloader.g.R(this.c, null, -1);
        r0 = this.c;
        r1 = 4;
        goto L6
    }

    public void Tc() {
        m0 r0 = new m0();
        com.yy.framework.core.ui.dialog.frame.h r1 = this.y;
        if (r1 == null) goto L6;
        r1.x(r0);
        return;
    }

    public void Vc(String r3, String r4) {
        if (p1.G(r3) == false) goto L5;
        com.yy.base.imageloader.g.R(this.c, r3, -1);
        RoundImageView r5 = this.c;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        this.f.setVisibility(r0);
        this.x = r4;
        return;
    L5:
        com.yy.base.imageloader.g.R(this.c, null, -1);
        r5 = this.c;
        r0 = 4;
        goto L6
    }

    public void Yc(String r1) {
    }

    public void ad(String r2) {
        if (r2 == null) goto L5;
        this.g.setText(r2);
        return;
    }

    public void bd(int r1, boolean r2) {
        Oc(r1, r2);
    }

    public void cd(boolean r3) {
        if (r3 == false) goto L4;
        this.d.setEnabled(true);
        YYTextView r4 = this.d;
        Resources r0 = getResources();
        int r1 = R.drawable.btn_presubmit_;
    L5:
        r4.setBackgroundDrawable(r0.getDrawable(r1));
        return;
    L4:
        this.d.setEnabled(false);
        r4 = this.d;
        r0 = getResources();
        r1 = R.drawable.btn_submit;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hideProgress() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.y;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }
}
