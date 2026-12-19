package com.yy.hiyo.channel.module.main.enter.agreement;

import android.content.Context;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class g extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    private View a;
    private YYTextView b;
    private Context c;
    private List<String> d;
    private a f;
    private h0 g;
    private final String h;

    public interface a {
        void a();

        void onCancel();
    }

    public g(@NonNull Context r2, String r3) {
        super(r2, R.style.normal_yydialog);
        this.d = new ArrayList();
        this.c = r2;
        this.h = r3;
        B();
        m.a.a(r3, RoomTrack.INSTANCE.getReportAgreementShowEvent());
    }

    private void B() {
        C();
        this.a = View.inflate(this.c, R.layout.dialog_agreement_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams((w0.j(this.c) * 5) / 6, -2);
        setContentView(this.a, r0);
        YYTextView r1 = (YYTextView) this.a.findViewById(R.id.tv_more);
        this.b = r1;
        r1.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        ChainSpan.L().e().append(x0.k(R.string.short_tips_terms_of_service)).f(true, x0.b(R.color.color_333333), new b(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_privacy_policy)).f(true, x0.b(R.color.color_333333), new c(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_platform_rule)).f(true, x0.b(R.color.color_333333), new d(this)).g().y(new e(this)).build();
        this.a.findViewById(R.id.iv_close).setOnClickListener(this);
        this.a.findViewById(R.id.btn_agree).setOnClickListener(this);
        RecyclerView r2 = (RecyclerView) this.a.findViewById(R.id.rv_agreement);
        androidx.recyclerview.widget.i r3 = new androidx.recyclerview.widget.i(this.c, 1);
        r3.setDrawable(x0.e(R.drawable.shape_agreement_divider));
        r2.addItemDecoration(r3);
        r2.setLayoutManager(new LinearLayoutManager(this.c));
        r2.setAdapter(new com.yy.hiyo.channel.module.main.enter.agreement.a(this.c, this.d));
    }

    private void C() {
        this.d.clear();
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ENTER_ROOM_TIPS);
        if ((r0 instanceof com.yy.appbase.unifyconfig.d) == false) goto L7;
        com.yy.appbase.unifyconfig.d r1 = (com.yy.appbase.unifyconfig.d) r0;
        if (r1.a().isEmpty() == true) goto L7;
        List<String> r2 = r1.a();
        this.d.addAll(r2);
        return;
    L7:
        this.d.add(x0.k(R.string.tips_room_agreement_1));
        this.d.add(x0.k(R.string.tips_room_agreement_2));
        this.d.add(x0.k(R.string.tips_room_agreement_3));
        this.d.add(x0.k(R.string.tips_room_agreement_4));
        this.d.add(x0.k(R.string.tips_channel_agreement_5));
    }

    private /* synthetic */ void D() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        dismiss();
        h0 r0 = this.g;
        if (r0 == null) goto L6;
        r0.sw(UriProvider.U1(), "");
        return;
    }

    private /* synthetic */ void E() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        dismiss();
        h0 r0 = this.g;
        if (r0 == null) goto L6;
        r0.sw(UriProvider.T1(), "");
        return;
    }

    private /* synthetic */ void F() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        dismiss();
        h0 r0 = this.g;
        if (r0 == null) goto L6;
        r0.sw(UriProvider.R1(), "");
        return;
    }

    private /* synthetic */ void H(Spannable r2) {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public static /* synthetic */ void p(g r0) {
        r0.F();
    }

    public static /* synthetic */ void r(g r0) {
        r0.D();
    }

    public static /* synthetic */ void s(g r0) {
        r0.E();
    }

    public static /* synthetic */ void v(g r0, Spannable r1) {
        r0.H(r1);
    }

    public void I(a r1) {
        this.f = r1;
    }

    public void K(h0 r1) {
        this.g = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_close) goto L10;
        a r4 = this.f;
        if (r4 == null) goto L7;
        r4.onCancel();
    L7:
        m.a r5 = m.a;
        String r0 = this.h;
        com.yy.yylite.commonbase.hiido.a r1 = RoomTrack.INSTANCE.getReportAgreementCancelClickEvent();
    L8:
        r5.a(r0, r1);
        dismiss();
        return;
    L10:
        if (r3.getId() != R.id.btn_agree) goto L16;
        a r6 = this.f;
        if (r6 == null) goto L14;
        r6.a();
    L14:
        r5 = m.a;
        r0 = this.h;
        r1 = RoomTrack.INSTANCE.getReportAgreementOKClickEvent();
        goto L8
    }

    public void z() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        a r0 = this.f;
        if (r0 == null) goto L8;
        r0.onCancel();
    L8:
        dismiss();
    }
}
