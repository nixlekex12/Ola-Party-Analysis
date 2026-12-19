package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import com.yy.weight.FlowLayout;
import com.yy.weight.span.ChainSpan;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class c7 extends e<SwitchLBSMsg> {
    private static final int y = 0;
    private YYTextView s;
    private YYTextView t;
    private SwitchLBSMsg u;
    private BaseUserTitleView v;
    private View w;
    private int x;

    class a implements com.yy.hiyo.component.publicscreen.theme.e.a {
        final /* synthetic */ c7 a;

        a(c7 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.theme.e.a
        public boolean a(@Nullable com.yy.hiyo.component.publicscreen.theme.h r4) {
            if (this.a.j != 1) goto L13;
            int r0 = r4.b().intValue();
            if (r0 == 0) goto L8;
            c7.l0(this.a).setTextColor(com.yy.base.utils.x0.b(r0));
        L8:
            if (c7.m0(this.a) == null) goto L12;
            Drawable r5 = r4.a();
            if (r5 == null) goto L12;
            c7.m0(this.a).setBackground(r5);
        L12:
            return true;
        L13:
            return false;
        }
    }

    static {
        y = com.yy.base.utils.x0.d(R.dimen.dp_5);
    }

    public c7(@NotNull View r2) {
        super(r2, false);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_join);
        this.t = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.w = this.itemView.findViewById(R.id.layout_content);
        BaseUserTitleView r3 = (BaseUserTitleView) this.itemView.findViewById(R.id.butv_c);
        this.v = r3;
        r3.getFlowLayout().setMaxRows(1);
        this.s.setOnClickListener(new z6(this));
        ((com.yy.hiyo.component.publicscreen.theme.e) this.t).setThemeInterceptor(new a(this));
        this.v.setOnMeasuredListener(new a7(this));
    }

    public static /* synthetic */ void i0(c7 r0, Spannable r1) {
        r0.s0(r1);
    }

    public static /* synthetic */ void j0(c7 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void k0(c7 r0, int r1, int r2) {
        r0.r0(r1, r2);
    }

    static /* synthetic */ YYTextView l0(c7 r0) {
        return r0.t;
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.y;
        r3.obj = E();
        this.d.b(r3);
        return;
    }

    static /* synthetic */ View m0(c7 r0) {
        return r0.w;
    }

    private int o0(ViewGroup.MarginLayoutParams r10) {
        FlowLayout r0 = this.v.getFlowLayout();
        r0.setMaxRows(1);
        if (r0.getRowsCount() <= 0) goto L5;
        int r1 = r0.b(0);
        Paint.FontMetrics r2 = this.t.getPaint().getFontMetrics();
        int r3 = (int) (r2.descent - r2.ascent);
        int r4 = r3 + ((r1 - r3) / 2);
    L6:
        int r5 = this.v.getWidth();
        t0();
        int r6 = y;
        r10.leftMargin = r6;
        int r7 = this.x;
        if (r7 > 0) goto L9;
    L12:
        r10.topMargin = r6;
        this.w.setLayoutParams(r10);
        return 0;
    L9:
        if ((r5 / r7) > 0.9d) goto L12;
        r10.topMargin = (-r4) - 9;
        this.w.setLayoutParams(r10);
        return r5;
    L5:
        r4 = 0;
        goto L6
    }

    private /* synthetic */ void r0(int r1, int r2) {
        v0();
    }

    private /* synthetic */ void s0(Spannable r3) {
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.f;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        this.t.setText(r3);
        return;
    L10:
        u0(r3, o0((ViewGroup.MarginLayoutParams) this.w.getLayoutParams()));
        return;
    L5:
        if (r0.C2() != 1) goto L7;
        goto L7
    }

    private void t0() {
        if (this.x == 0) goto L5;
        return;
    L5:
        Object r0 = this.itemView.getParent();
        if (r0 != null) goto L8;
        return;
    L8:
        this.x = ((View) r0).getWidth();
    }

    private void u0(CharSequence r4, int r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r4);
        r0.setSpan(new com.yy.hiyo.channel.component.publicscreen.holder.a(1, r5), 0, r0.length(), 17);
        this.t.setText(r0);
    }

    private void v0() {
        SwitchLBSMsg r0 = this.u;
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = r0.getMyNick();
        if (com.yy.base.utils.r.e(r1) == false) goto L8;
        return;
    L8:
        ChainSpan.L().w("@" + r1, new Object[]{com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#FED77A")).b()}).d().append(com.yy.base.utils.x0.k(R.string.tips_enter_room_enable_lbs)).y(new b7(this)).build();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        n0((SwitchLBSMsg) r1, r2);
    }

    public void n0(@NotNull SwitchLBSMsg r2, int r3) {
        super.A(r2, r3);
        this.q.e(RemoteMessageConst.MessageBody.MSG, r2);
        this.u = r2;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "clickState", sourceClass = SwitchLBSMsg.class, thread = 1)
    public void onBtnState(com.yy.base.event.kvo.b r5) {
        SwitchLBSMsg r6 = (SwitchLBSMsg) E();
        this.u = r6;
        if (r6 == null) goto L13;
        com.yy.base.logger.m.l("SwitchLBSHolder", "clickState : %d", new Object[]{Integer.valueOf(r6.getClickState())});
        if (this.u.getClickState() == 1) goto L7;
        this.s.setAlpha(1.0f);
        this.s.setEnabled(true);
        return;
    L7:
        if (this.j != 1) goto L9;
        YYTextView r7 = this.s;
        float r0 = 0.3f;
    L10:
        r7.setAlpha(r0);
        this.s.setEnabled(false);
        return;
    L9:
        r7 = this.s;
        r0 = 0.5f;
        goto L10
    }
}
