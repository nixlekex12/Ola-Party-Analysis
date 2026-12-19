package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Paint;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.cbase.publicscreen.msg.InviteNewComerMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class InvitedNewComerMsgHolder extends d<InviteNewComerMsg> {

    @NotNull
    public static final a w = null;

    @Nullable
    private CircleImageView r;

    @Nullable
    private YYTextView s;

    @Nullable
    private UserTagsLayout t;

    @Nullable
    private YYTextView u;
    private int v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        w = new a(null);
    }

    public InvitedNewComerMsgHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
    }

    public static /* synthetic */ void e0(InvitedNewComerMsgHolder r0, InviteNewComerMsg r1, View r2) {
        r0(r0, r1, r2);
    }

    public static /* synthetic */ void f0(InvitedNewComerMsgHolder r0) {
        s0(r0);
    }

    public static /* synthetic */ void g0(InvitedNewComerMsgHolder r0) {
        t0(r0);
    }

    public static /* synthetic */ void h0(InviteNewComerMsg r0, InvitedNewComerMsgHolder r1, View r2) {
        o0(r0, r1, r2);
    }

    public static final /* synthetic */ void i0(InvitedNewComerMsgHolder r0, CharSequence r1, int r2) {
        r0.u0(r1, r2);
    }

    private final int j0(ViewGroup.MarginLayoutParams r9) {
        UserTagsLayout r0 = this.t;
        if (r0 != null) goto L5;
        return 0;
    L5:
        Intrinsics.e(r0);
        if (r0.getRowsCount() <= 0) goto L8;
        UserTagsLayout r1 = this.t;
        Intrinsics.e(r1);
        UserTagsLayout r2 = this.t;
        Intrinsics.e(r2);
        int r3 = r1.b(r2.getRowsCount() - 1);
        YYTextView r4 = this.s;
        Intrinsics.e(r4);
        Paint.FontMetricsInt r5 = r4.getPaint().getFontMetricsInt();
        int r6 = r5.bottom - r5.top;
        int r7 = r6 + ((r3 - r6) / 2);
    L9:
        UserTagsLayout r8 = this.t;
        Intrinsics.e(r8);
        int r10 = r8.getLastRowWidth();
        m0();
        int r11 = this.v;
        if (r11 > 0) goto L12;
    L15:
        r9.topMargin = com.yy.base.utils.x0.d(R.dimen.dp_5);
        YYTextView r12 = this.s;
        Intrinsics.e(r12);
        r12.setLayoutParams(r9);
        return 0;
    L12:
        if ((r10 / r11) > 0.9d) goto L15;
        r9.topMargin = -r7;
        YYTextView r13 = this.s;
        Intrinsics.e(r13);
        r13.setLayoutParams(r9);
        return r10 + com.yy.base.utils.x0.d(R.dimen.dp_2);
    L8:
        r7 = 0;
        goto L9
    }

    private final void k0(InviteNewComerMsg r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("load avatar:");
        String r1 = null;
        if (r5 == null) goto L5;
        String r2 = r5.getAvatarUrl();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("InvitedNewComerMsgHolder", r0.toString(), new Object[0]);
        CircleImageView r3 = this.r;
        if (r5 == null) goto L9;
        r1 = r5.getAvatarUrl();
    L9:
        com.yy.base.imageloader.g.C(r3, r1, 25, 25);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void l0(long r13) {
        ArrayList r1 = new ArrayList();
        com.yy.hiyo.channel.base.bean.e2 r0 = new com.yy.hiyo.channel.base.bean.e2(new com.yy.hiyo.channel.base.bean.d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
        r0.f(true);
        UserTagsLayout r2 = this.t;
        if (r2 == null) goto L6;
        r2.setVisibility(0);
    L6:
        r1.add(r0);
        UserTagsLayout r3 = this.t;
        if (r3 == null) goto L10;
        r3.t(r1, UserTagLocation.LOCATION_MSG_APP.getLocation(), r13, com.yy.base.utils.w0.d(20.0f));
        return;
    }

    private final void m0() {
        if (this.v == 0) goto L5;
        return;
    L5:
        Object r0 = this.itemView.getParent();
        if (r0 != null) goto L8;
        return;
    L8:
        this.v = ((View) r0).getWidth();
    }

    private static final void o0(InviteNewComerMsg r2, InvitedNewComerMsgHolder r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.j0;
        if (r2 == null) goto L5;
        Long r6 = Long.valueOf(r2.getUid());
    L6:
        r5.obj = r6;
        com.yy.hiyo.component.publicscreen.callback.e r7 = r3.d;
        if (r7 == null) goto L10;
        r7.b(r5);
        return;
    L10:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private static final void r0(InvitedNewComerMsgHolder r2, InviteNewComerMsg r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        if (r3 == null) goto L5;
        Long r6 = Long.valueOf(r3.getUid());
    L6:
        r5.obj = r6;
        com.yy.hiyo.component.publicscreen.callback.e r7 = r2.d;
        if (r7 == null) goto L10;
        r7.b(r5);
        return;
    L10:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private static final void s0(final InvitedNewComerMsgHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.taskexecutor.u.W(new z3(r1));
    }

    private static final void t0(InvitedNewComerMsgHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v0();
    }

    private final void u0(CharSequence r10, int r11) {
        if (com.yy.base.utils.e0.i() == false) goto L8;
        YYTextView r0 = this.s;
        if (r0 == null) goto L8;
        r0.setGravity(5);
    L8:
        SpannableStringBuilder r1 = new SpannableStringBuilder(r10);
        com.yy.hiyo.channel.component.publicscreen.holder.a r2 = new com.yy.hiyo.channel.component.publicscreen.holder.a(1, r11);
        int r12 = kotlin.text.h.h0(r10.toString(), "\n", 0, false, 6, null);
        if (r12 != (-1)) goto L11;
        r12 = r1.length();
    L11:
        r1.setSpan(r2, 0, r12, 17);
        YYTextView r13 = this.s;
        Intrinsics.e(r13);
        r13.setText(r1);
    }

    private final void v0() {
        YYTextView r0 = this.s;
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        final int r2 = j0((ViewGroup.MarginLayoutParams) r1) + com.yy.base.utils.w0.d(38.0f);
        if (E() == null) goto L19;
        YYTextView r3 = this.s;
        if (r3 == null) goto L9;
        r3.setMovementMethod(LinkMovementMethod.getInstance());
    L9:
        if (E().getHasGift() == true) goto L11;
    L17:
        String r4 = com.yy.base.utils.x0.l(R.string.tips_invited_new_comer_no_gift, new Object[]{E().getNick(), "olaparty"});
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.MessageBody.MSG);
        String r7 = E().getNick();
        Intrinsics.checkNotNullExpressionValue(r7, "itemMsg.nick");
        int r5 = kotlin.text.h.h0(r4, r7, 0, false, 6, null);
        int r6 = E().getNick().length() + r5;
        IChainSpan r8 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e();
        com.yy.weight.span.f r9 = com.yy.weight.span.f.d().e(14).c(com.yy.base.utils.i.e("#FFFFFF"));
        Intrinsics.checkNotNullExpressionValue(r9, "of().size(14).color(Colo…ls.parseColor(\"#FFFFFF\"))");
        r8.w(r4, new Object[]{r9}).i(new ChainSpan.ClickSpan(false, -4986, new InvitedNewComerMsgHolder$updateText$2(this)), r5, r6).g().a(new InvitedNewComerMsgHolder$updateText$3(this, r2)).build();
        return;
    L11:
        if (TextUtils.isEmpty(E().getGiftIcon()) == true) goto L17;
        YYTextView r10 = this.s;
        if (r10 == null) goto L16;
        r10.setMovementMethod(LinkMovementMethod.getInstance());
    L16:
        com.yy.base.imageloader.g.H(this.itemView.getContext(), E().getGiftIcon(), new InvitedNewComerMsgHolder$updateText$1(this, r2));
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        n0((InviteNewComerMsg) r1);
    }

    public void n0(@Nullable final InviteNewComerMsg r3) {
        super.P(r3);
        this.r = (CircleImageView) this.itemView.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.t = (UserTagsLayout) this.itemView.findViewById(R.id.userTagsLayout);
        this.u = (YYTextView) this.itemView.findViewById(R.id.invitedBtn);
        k0(r3);
        YYTextView r0 = this.u;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new w3(r3, this));
    L5:
        CircleImageView r1 = this.r;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new x3(this, r3));
    L8:
        if (r3 == null) goto L17;
        YYTextView r2 = this.s;
        if (r2 == null) goto L13;
        r2.setText(r3.getMsgText());
    L13:
        l0(r3.getUid());
        UserTagsLayout r4 = this.t;
        if (r4 == null) goto L18;
        r4.post(new y3(this));
        return;
    L18:
        return;
    }
}
