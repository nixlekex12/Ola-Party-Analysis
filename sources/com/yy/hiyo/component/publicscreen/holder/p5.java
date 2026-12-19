package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RequestPermissionMsg;
import com.yy.weight.FlowLayout;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class p5 extends e<RequestPermissionMsg> {
    private static int x;
    private YYTextView s;
    private YYTextView t;
    private YYTextView u;
    private RequestPermissionMsg v;
    private ConstraintLayout w;

    class a implements com.yy.hiyo.component.publicscreen.theme.e.a {
        final /* synthetic */ p5 a;

        a(p5 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.theme.e.a
        public boolean a(@Nullable com.yy.hiyo.component.publicscreen.theme.h r4) {
            if (this.a.j != 1) goto L13;
            int r0 = r4.b().intValue();
            if (r0 == 0) goto L8;
            p5.m0(this.a).setTextColor(com.yy.base.utils.x0.b(r0));
        L8:
            if (p5.n0(this.a) == null) goto L12;
            Drawable r5 = r4.a();
            if (r5 == null) goto L12;
            p5.n0(this.a).setBackground(r5);
        L12:
            return true;
        L13:
            return false;
        }
    }

    static {
        x = com.yy.base.utils.x0.d(R.dimen.dp_30);
    }

    public p5(@NotNull View r2) {
        super(r2, false);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_join);
        YYTextView r3 = (YYTextView) this.itemView.findViewById(R.id.tv_c_result);
        this.t = r3;
        r3.setVisibility(8);
        this.u = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.w = (ConstraintLayout) this.itemView.findViewById(R.id.layout_content);
        this.s.setOnClickListener(new m5(this));
        ((com.yy.hiyo.component.publicscreen.theme.e) this.u).setThemeInterceptor(new a(this));
        e0().setOnMeasuredListener(new n5(this));
    }

    public static /* synthetic */ void i0(p5 r0, Spannable r1) {
        r0.r0(r1);
    }

    public static /* synthetic */ void j0(p5 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void k0(p5 r0, int r1, int r2) {
        r0.s0(r1, r2);
    }

    public static /* synthetic */ void l0(p5 r0, int r1, Spannable r2) {
        r0.t0(r1, r2);
    }

    private /* synthetic */ void lambda$new$0(View r3) {
        if (this.d == null) goto L5;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.q;
        r4.obj = E();
        this.d.b(r4);
    L5:
        RequestPermissionMsg r5 = this.v;
        if (r5 == null) goto L9;
        RoomTrack.INSTANCE.reportSamecityLocationGuideClick(r5.getCid(), String.valueOf(this.v.getRole()));
        return;
    }

    static /* synthetic */ YYTextView m0(p5 r0) {
        return r0.u;
    }

    static /* synthetic */ ConstraintLayout n0(p5 r0) {
        return r0.w;
    }

    private /* synthetic */ void r0(Spannable r2) {
        this.u.setText(r2);
    }

    private /* synthetic */ void s0(int r1, int r2) {
        if (this.j != 1) goto L5;
        return;
    L5:
        e0().getFlowLayout().getRowsCount();
        v0();
    }

    private /* synthetic */ void t0(int r1, Spannable r2) {
        u0(r2, r1);
    }

    private void u0(Spannable r4, int r5) {
        r4.setSpan(new LeadingMarginSpan.Standard(x + r5, 0), 0, r4.length(), 18);
        this.u.setText(r4);
    }

    private void v0() {
        FlowLayout r0 = e0().getFlowLayout();
        List<Integer> r1 = r0.getChildNumForRow();
        if (r1.size() <= 0) goto L5;
        final int r2 = r0.getLastRowWidth();
        int r3 = r0.b(r1.size() - 1);
    L6:
        Paint.FontMetrics r4 = this.u.getPaint().getFontMetrics();
        int r5 = (int) (r4.descent - r4.ascent);
        int r6 = r5 + ((r3 - r5) / 2);
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) this.w.getLayoutParams();
        r7.topMargin = (-r6) - 9;
        this.w.setLayoutParams(r7);
        if (com.yy.base.utils.r.e(this.v.getMyNick()) == true) goto L9;
        ChainSpan.L().w("@" + this.v.getMyNick(), new Object[]{com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#FED77A")).b()}).d().append(com.yy.base.utils.x0.k(R.string.tips_msg_request_location_permission)).y(new o5(this, r2)).build();
        return;
    L9:
        SpannableString r8 = new SpannableString(com.yy.base.utils.x0.k(R.string.tips_msg_request_location_permission));
        this.u.setText(R.string.tips_msg_request_location_permission);
        u0(r8, r2);
        return;
    L5:
        r2 = r0.getMeasuredWidth();
        r3 = r0.getMeasuredHeight();
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        o0((RequestPermissionMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void o0(@NotNull RequestPermissionMsg r6, int r7) {
        super.A(r6, r7);
        this.v = r6;
        this.q.e(RemoteMessageConst.MessageBody.MSG, r6);
        if (r6.getPermissionType() != 1) goto L11;
        this.s.setText(R.string.btn_samecity_publicscreen_location_permission);
        if (this.j == 1) goto L7;
        v0();
        goto L11
    L7:
        if (com.yy.base.utils.r.e(this.v.getMyNick()) == true) goto L9;
        ChainSpan.L().w("@" + this.v.getMyNick(), new Object[]{com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#FED77A")).b()}).d().append(com.yy.base.utils.x0.k(R.string.tips_msg_request_location_permission)).y(new l5(this)).build();
        goto L11
    L9:
        SpannableString r8 = new SpannableString(com.yy.base.utils.x0.k(R.string.tips_msg_request_location_permission));
        this.u.setText(R.string.tips_msg_request_location_permission);
        this.u.setText(r8);
    L11:
        RoomTrack.INSTANCE.reportSamecityLocationGuideShow(this.v.getCid(), String.valueOf(this.v.getRole()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "clickState", sourceClass = RequestPermissionMsg.class, thread = 1)
    public void onPermissionState(com.yy.base.event.kvo.b r6) {
        RequestPermissionMsg r7 = (RequestPermissionMsg) E();
        if (r7 == null) goto L9;
        com.yy.base.logger.m.l("RequestPermissionHolder", "clickState : %d", new Object[]{Integer.valueOf(r7.getClickState())});
        if (r7.getClickState() != 1) goto L7;
        this.t.setVisibility(0);
        this.s.setVisibility(8);
        return;
    L7:
        this.t.setVisibility(8);
        this.s.setVisibility(0);
        this.s.setEnabled(true);
        return;
    }
}
