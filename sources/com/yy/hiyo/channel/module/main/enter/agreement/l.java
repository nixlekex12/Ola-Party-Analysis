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
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class l extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    public static boolean i;
    private View a;
    private YYTextView b;
    private Context c;
    private List<String> d;
    private a f;
    private h0 g;
    private final String h;

    public interface a {
        void a();

        void b();

        void onCancel();
    }

    static {
    }

    public l(@NonNull Context r2, String r3) {
        super(r2, R.style.normal_yydialog);
        this.d = new ArrayList();
        this.c = r2;
        this.h = r3;
        z();
        m.a.a(r3, RoomTrack.INSTANCE.getReportAgreementShowEvent());
    }

    private void B() {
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

    private /* synthetic */ void C() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        h0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.sw(UriProvider.U1(), "");
    L5:
        a r1 = this.f;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        dismiss();
    }

    private /* synthetic */ void D() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        h0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.sw(UriProvider.T1(), "");
    L5:
        a r1 = this.f;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        dismiss();
    }

    private /* synthetic */ void E() {
        this.b.setHighlightColor(x0.b(android.R.color.transparent));
        dismiss();
        h0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.sw(UriProvider.R1(), "");
    L5:
        a r1 = this.f;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        dismiss();
    }

    private /* synthetic */ void F(Spannable r2) {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public static /* synthetic */ void p(l r0, Spannable r1) {
        r0.F(r1);
    }

    public static /* synthetic */ void r(l r0) {
        r0.C();
    }

    public static /* synthetic */ void s(l r0) {
        r0.D();
    }

    public static /* synthetic */ void v(l r0) {
        r0.E();
    }

    private void z() {
        B();
        this.a = View.inflate(this.c, R.layout.dialog_agreement_channel_v2, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams((w0.j(this.c) * 5) / 6, -2);
        setContentView(this.a, r0);
        YYTextView r1 = (YYTextView) this.a.findViewById(R.id.tv_more);
        this.b = r1;
        r1.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        ChainSpan.L().e().append(x0.k(R.string.short_tips_terms_of_service)).f(true, x0.b(R.color.color_333333), new h(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_privacy_policy)).f(true, x0.b(R.color.color_333333), new i(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e().append(x0.k(R.string.short_tips_platform_rule)).f(true, x0.b(R.color.color_333333), new j(this)).g().y(new k(this)).build();
        this.a.findViewById(R.id.exitTv).setOnClickListener(this);
        this.a.findViewById(R.id.btn_agree).setOnClickListener(this);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        RecyclerView r2 = (RecyclerView) this.a.findViewById(R.id.rv_agreement);
        androidx.recyclerview.widget.i r3 = new androidx.recyclerview.widget.i(this.c, 1);
        r3.setDrawable(x0.e(R.drawable.shape_agreement_divider));
        r2.addItemDecoration(r3);
        r2.setLayoutManager(new LinearLayoutManager(this.c));
        r2.setAdapter(new com.yy.hiyo.channel.module.main.enter.agreement.a(this.c, this.d));
    }

    public void H(a r1) {
        this.f = r1;
    }

    public void I(h0 r1) {
        this.g = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.exitTv) goto L9;
        a r5 = this.f;
        if (r5 == null) goto L7;
        r5.onCancel();
        com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_ChannelAgreementDialogExitClick, new Object[0]);
    L7:
        m.a.a(this.h, RoomTrack.INSTANCE.getReportAgreementCancelClickEvent());
        dismiss();
        return;
    L9:
        if (r4.getId() != R.id.btn_agree) goto L16;
        a r6 = this.f;
        if (r6 == null) goto L13;
        r6.a();
    L13:
        m.a.a(this.h, RoomTrack.INSTANCE.getReportAgreementOKClickEvent());
        dismiss();
        i = false;
        z.i().l(y.a(com.yy.appbase.notify.a.Z0));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        i = true;
    }
}
