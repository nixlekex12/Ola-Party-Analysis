package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Paint;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TextImageMsg;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import com.yy.weight.FlowLayout;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class z7 extends e<TextImageMsg> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int z = 0;
    private BaseUserTitleView s;
    private RecycleImageView t;
    private RecycleImageView u;
    private YYTextView v;
    private View[] w;
    private Runnable x;
    private final int y;

    static {
        z = com.yy.base.utils.w0.d(0.0f);
        A = com.yy.base.utils.w0.d(2.0f);
        B = com.yy.base.utils.w0.d(10.0f);
    }

    public z7(@NotNull View r3, boolean r4) {
        super(r3, r4);
        this.w = new View[3];
        this.y = com.yy.base.utils.w0.d(0.0f);
        this.s = (BaseUserTitleView) this.itemView.findViewById(R.id.butv_c);
        this.t = (RecycleImageView) this.itemView.findViewById(R.id.iv_c_img);
        this.u = (RecycleImageView) this.itemView.findViewById(R.id.iv_logo);
        YYTextView r5 = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.v = r5;
        View[] r6 = this.w;
        r6[0] = this.itemView;
        r6[1] = this.t;
        r6[2] = r5;
        r5.setOnClickListener(new v7(this));
        this.t.setOnClickListener(new w7(this));
        this.x = new x7(this);
        this.s.setOnMeasuredListener(new y7(this));
    }

    public static /* synthetic */ void i0(z7 r0, int r1, int r2) {
        r0.t0(r1, r2);
    }

    public static /* synthetic */ void j0(z7 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void k0(z7 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void l0(z7 r0) {
        r0.s0();
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.obj = E();
        r3.what = com.yy.hiyo.channel.base.bean.a.E;
        this.d.b(r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void lambda$new$1(View r5) {
        TextImageMsg r0 = (TextImageMsg) E();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L10;
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.channel.base.bean.a.c;
        Bundle r2 = new Bundle();
        r2.putParcelable("view_dimension", new ViewDimension(r5));
        r2.putString("localPath", r0.getImageMsg().getLocalPath());
        r2.putString("imageUrl", r0.getImageMsg().getImageUrl());
        r2.putString(RemoteMessageConst.MSGID, r0.getMsgId());
        r1.obj = r2;
        this.d.b(r1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("share_content_type", "1"));
        return;
    }

    private CharSequence m0(CharSequence r2) {
        if (r0() == true) goto L5;
        return r2;
    L5:
        return SpannableStringBuilder.valueOf(r2).append(" ").append(" ").append(" ");
    }

    private int o0(int r2, float r3) {
        if (r0() == true) goto L5;
        return r2;
    L5:
        return (int) (r2 + (r3 * 3.0f));
    }

    private boolean r0() {
        long r0 = D();
        com.yy.hiyo.wallet.base.privilege.bean.a r2 = PrivilegeHelper.a.c(r0);
        if (r0 <= 0) goto L13;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (this.j != 1) goto L8;
        return false;
    L8:
        if (com.yy.base.utils.p1.E(r2.b()) == false) goto L10;
        String r1 = r2.c();
    L12:
        return !com.yy.base.utils.r.e(r1);
    L10:
        r1 = r2.b();
        goto L12
    L13:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void s0() {
        if (E() != 0) goto L5;
        return;
    L5:
        if (((TextImageMsg) E()).getTextMsg() != null) goto L7;
        return;
    L7:
        if (((TextImageMsg) E()).getTextMsg().getMsgText() == null) goto L12;
        w0(this.f instanceof com.yy.hiyo.component.publicscreen.theme.d, ((TextImageMsg) E()).getTextMsg().getMsgText());
        return;
    }

    private /* synthetic */ void t0(int r1, int r2) {
        if (this.f != null) goto L5;
        return;
    L5:
        if (this.s.getFlowLayout().getRowsCount() <= 0) goto L9;
        y0();
        return;
    }

    private void u0(ImageMsg r3) {
        v0(r3);
        if (com.yy.base.utils.p1.G(r3.getLocalPath()) == false) goto L8;
        RecycleImageView r0 = this.t;
        String r4 = r3.getLocalPath();
    L5:
        com.yy.base.imageloader.g.R(r0, r4, R.drawable.icon_img1_default);
        return;
    L8:
        if (com.yy.base.utils.p1.G(r3.getNanoUrl()) == false) goto L10;
        r4 = r3.getNanoUrl();
    L12:
        if (com.yy.base.utils.p1.G(r4) == true) goto L14;
    L16:
        r0 = this.t;
        goto L5
    L14:
        if (com.yy.base.imageloader.o.l(r4) == true) goto L16;
        r4 = r4 + com.yy.base.utils.x1.s(75);
        goto L16
    L10:
        r4 = r3.getImageUrl();
        goto L12
    }

    private final void v0(ImageMsg r9) {
        RecycleImageView r0 = this.t;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r1 == null) goto L27;
        float r2 = r9.getWidth();
        float r3 = r9.getHigh();
        float r4 = r2 / r3;
        if (r4 < 1.77f) goto L11;
        int r10 = ChannelDefine.c;
        int r5 = (int) (r3 * (r10 / r2));
    L25:
        r1.width = r10;
        r1.height = r5;
        return;
    L11:
        if (r4 > 0.56f) goto L15;
        int r11 = ChannelDefine.c;
        int r6 = (int) (r2 * (r11 / r3));
    L13:
        int r7 = r6;
        r5 = r11;
        r10 = r7;
        goto L25
    L15:
        if (r4 > 1.33f) goto L20;
        if (r4 < 0.75f) goto L20;
    L24:
        r10 = ChannelDefine.b;
        r5 = r10;
    L20:
        if (r4 <= 0.56f) goto L24;
        if (r4 >= 1.77f) goto L24;
        r6 = (int) (com.yy.base.utils.w0.d(r2) * r9.getScale());
        r11 = (int) (com.yy.base.utils.w0.d(r3) * r9.getScale());
        goto L13
    L27:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private void w0(boolean r9, CharSequence r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.length() == 0) goto L37;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
        boolean r1 = false;
        if (r9 == false) goto L18;
        FlowLayout r11 = this.s.getFlowLayout();
        int r3 = r11.getChildSpacing();
        List<Integer> r4 = r11.getChildNumForRow();
        if (r4.size() <= 0) goto L16;
        int r5 = r11.b(r4.size() - 1);
        Paint.FontMetrics r6 = this.v.getPaint().getFontMetrics();
        int r7 = (int) (r6.descent - r6.ascent);
        r4.size();
        int r8 = r5 - ((r5 - r7) / 2);
        int r12 = r11.getChildCount() - r4.get(r4.size() - 1).intValue();
        int r2 = r11.getChildCount();
        int r13 = 0;
    L11:
        if (r12 >= r2) goto L17;
        View r14 = r11.getChildAt(r12);
        if (r14 == null) goto L15;
        r13 = r13 + (r14.getMeasuredWidth() + r3);
    L15:
        r12 = r12 + 1;
    L17:
        r0.topMargin = -r8;
        int r15 = B;
        r0.leftMargin = r15;
        r0.rightMargin = r15;
        r0.setMarginStart(r15);
        float r16 = this.v.getPaint().measureText(" ");
        SpannableString r17 = new SpannableString(r10);
        r17.setSpan(new LeadingMarginSpan.Standard(o0(r13, r16), 0), 0, r17.length(), 18);
        this.v.setText(r17);
        return;
    L16:
        r13 = r11.getMeasuredWidth();
        r8 = 0;
        goto L17
    L18:
        com.yy.hiyo.component.publicscreen.theme.c r18 = this.f;
        if (r18 != null) goto L21;
    L23:
        if (r1 == true) goto L25;
        int r19 = this.y;
        int r20 = B;
        r0.setMarginStart(r19 + r20);
        r0.leftMargin = this.y + r20;
        r0.rightMargin = r20;
        r0.setMarginEnd(r20);
        int r21 = A;
    L30:
        r0.topMargin = r21;
        this.v.setText(m0(r10));
        return;
    L25:
        if (this.i == false) goto L27;
        int r22 = B;
        r0.setMarginStart(r22);
        r0.leftMargin = r22;
        int r23 = this.y;
    L28:
        r0.rightMargin = r23;
        r0.setMarginEnd(r23);
        r21 = z;
        goto L30
    L27:
        r0.setMarginStart(this.y);
        r0.leftMargin = this.y;
        r23 = B;
        goto L28
    L21:
        if (r18.C2() != 1) goto L23;
        r1 = true;
        goto L23
    }

    private void x0(PureTextMsg r4) {
        YYTextView r5 = this.v;
        if (r5 == null) goto L29;
        r5.setAutoLinkMask(0);
        com.yy.hiyo.component.publicscreen.theme.c r6 = this.f;
        if (r6 != null) goto L7;
    L15:
        com.yy.hiyo.component.publicscreen.theme.c r7 = this.f;
        if (r7 != null) goto L18;
    L22:
        com.yy.hiyo.component.publicscreen.theme.c r8 = this.f;
        if (r8 != null) goto L25;
    L27:
        y0();
        return;
    L25:
        if (r8.C2() != 1) goto L27;
        com.yy.hiyo.channel.component.base.util.b.a.a(this.v, null);
        goto L27
    L18:
        if (r7.d("msg_text") == null) goto L22;
        if (this.f.d("msg_text").f() == 0) goto L22;
        this.v.setLinkTextColor(this.f.d("msg_text").f());
        goto L22
    L7:
        if (r6.C2() != 1) goto L15;
        com.yy.appbase.unifyconfig.config.a r9 = UnifyConfig.INSTANCE.getConfigData(BssCode.HYPER_LINK_INTERCEPT_CONFIG);
        if ((r9 instanceof com.yy.appbase.unifyconfig.config.w5) == false) goto L14;
        com.yy.appbase.unifyconfig.config.x5 r10 = ((com.yy.appbase.unifyconfig.config.w5) r9).a();
        if (r10 == null) goto L14;
        if (r10.a() == false) goto L15;
    L14:
        this.v.setAutoLinkMask(1);
        goto L15
    }

    private void y0() {
        com.yy.base.taskexecutor.u.Y(this.x);
        com.yy.base.taskexecutor.u.X(this.x, 100);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        n0((TextImageMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.w;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void n0(@NotNull TextImageMsg r3, int r4) {
        super.A(r3, r4);
        RecycleImageView r5 = this.u;
        if (r3.getImageMsg().getUrlFrom() != 1) goto L5;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        if (r3.getImageMsg().isShareImage() == false) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_type", "1"));
        return;
    L10:
        return;
    L5:
        r0 = 8;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "dataChange", sourceClass = TextImageMsg.class, thread = 1)
    public final void onDataChange(@NotNull com.yy.base.event.kvo.b r2) {
        TextImageMsg r3 = (TextImageMsg) E();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getTextMsg() == null) goto L8;
        x0(r3.getTextMsg());
    L8:
        if (r3.getImageMsg() == null) goto L12;
        u0(r3.getImageMsg());
        return;
    }
}
