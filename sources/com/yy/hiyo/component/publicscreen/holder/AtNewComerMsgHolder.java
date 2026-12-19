package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Paint;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.cbase.publicscreen.msg.AtComerMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AtNewComerMsgHolder extends d<AtComerMsg> {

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

    public AtNewComerMsgHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
    }

    public static /* synthetic */ void e0(AtNewComerMsgHolder r0, AtComerMsg r1, View r2) {
        o0(r0, r1, r2);
    }

    public static /* synthetic */ void f0(AtComerMsg r0, AtNewComerMsgHolder r1, View r2) {
        n0(r0, r1, r2);
    }

    public static /* synthetic */ void g0(AtNewComerMsgHolder r0) {
        r0(r0);
    }

    public static final /* synthetic */ void h0(AtNewComerMsgHolder r0, CharSequence r1, int r2) {
        r0.s0(r1, r2);
    }

    private final int i0(ViewGroup.MarginLayoutParams r9) {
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
        l0();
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

    private final void j0(AtComerMsg r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("load avatar:");
        String r1 = null;
        if (r5 == null) goto L5;
        String r2 = r5.getAvatarUrl();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("AtNewComerMsgHolder", r0.toString(), new Object[0]);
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

    private final void k0(long r13) {
        ArrayList r1 = new ArrayList();
        com.yy.hiyo.channel.base.bean.e2 r0 = new com.yy.hiyo.channel.base.bean.e2(new com.yy.hiyo.channel.base.bean.d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
        r0.f(true);
        r1.add(r0);
        UserTagsLayout r2 = this.t;
        if (r2 == null) goto L6;
        r2.setVisibility(0);
    L6:
        UserTagsLayout r3 = this.t;
        if (r3 == null) goto L10;
        r3.t(r1, UserTagLocation.LOCATION_MSG_APP.getLocation(), r13, com.yy.base.utils.w0.d(20.0f));
        return;
    }

    private final void l0() {
        if (this.v == 0) goto L5;
        return;
    L5:
        Object r0 = this.itemView.getParent();
        if (r0 != null) goto L8;
        return;
    L8:
        this.v = ((View) r0).getWidth();
    }

    private static final void n0(AtComerMsg r2, AtNewComerMsgHolder r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k0;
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

    private static final void o0(AtNewComerMsgHolder r2, AtComerMsg r3, View r4) {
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

    private static final void r0(AtNewComerMsgHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.t0();
    }

    private final void s0(CharSequence r10, int r11) {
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

    private final void t0() {
        YYTextView r0 = this.s;
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        final int r2 = i0((ViewGroup.MarginLayoutParams) r1) + com.yy.base.utils.w0.d(35.0f);
        if (E() == null) goto L10;
        YYTextView r3 = this.s;
        if (r3 == null) goto L8;
        r3.setMovementMethod(LinkMovementMethod.getInstance());
    L8:
        String r4 = com.yy.base.utils.x0.l(R.string.tips_invited_new_comer_msg, new Object[]{E().getNick(), "olaparty"});
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.MessageBody.MSG);
        String r7 = E().getNick();
        Intrinsics.checkNotNullExpressionValue(r7, "itemMsg.nick");
        int r5 = kotlin.text.h.h0(r4, r7, 0, false, 6, null);
        int r6 = E().getNick().length() + r5;
        ChainSpan r8 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        com.yy.weight.span.f r9 = com.yy.weight.span.f.d().e(14).c(com.yy.base.utils.i.e("#FFFFFF"));
        Intrinsics.checkNotNullExpressionValue(r9, "of().size(14).color(Colo…ls.parseColor(\"#FFFFFF\"))");
        r8.w(r4, new Object[]{r9}).i(new ChainSpan.ClickSpan(false, -4986, new AtNewComerMsgHolder$updateText$1(this)), r5, r6).a(new AtNewComerMsgHolder$updateText$2(this, r2)).build();
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        m0((AtComerMsg) r1);
    }

    public void m0(@Nullable final AtComerMsg r3) {
        super.P(r3);
        this.r = (CircleImageView) this.itemView.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.t = (UserTagsLayout) this.itemView.findViewById(R.id.userTagsLayout);
        j0(r3);
        YYTextView r0 = (YYTextView) this.itemView.findViewById(R.id.atBtn);
        this.u = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new m(r3, this));
    L5:
        CircleImageView r1 = this.r;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new n(this, r3));
    L8:
        if (r3 == null) goto L13;
        k0(r3.getUid());
        UserTagsLayout r4 = this.t;
        if (r4 == null) goto L14;
        r4.post(new o(this));
        return;
    L14:
        return;
    }
}
