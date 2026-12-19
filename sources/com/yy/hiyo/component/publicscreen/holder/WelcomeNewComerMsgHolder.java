package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.cbase.publicscreen.msg.WelcomeNewComerMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class WelcomeNewComerMsgHolder extends d<WelcomeNewComerMsg> {

    @NotNull
    public static final a w = null;

    @Nullable
    private CircleImageView r;

    @Nullable
    private YYTextView s;

    @Nullable
    private YYTextView t;

    @Nullable
    private UserTagsLayout u;

    @Nullable
    private YYTextView v;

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

    public WelcomeNewComerMsgHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
    }

    public static /* synthetic */ void e0(WelcomeNewComerMsgHolder r0, WelcomeNewComerMsg r1, View r2) {
        n0(r0, r1, r2);
    }

    public static /* synthetic */ void f0(WelcomeNewComerMsgHolder r0, WelcomeNewComerMsg r1, View r2) {
        m0(r0, r1, r2);
    }

    public static /* synthetic */ void g0(WelcomeNewComerMsgHolder r0) {
        t0(r0);
    }

    public static /* synthetic */ void h0(WelcomeNewComerMsgHolder r0) {
        o0(r0);
    }

    public static /* synthetic */ void i0(WelcomeNewComerMsgHolder r0, View r1) {
        l0(r0, r1);
    }

    public static final /* synthetic */ void j0(WelcomeNewComerMsgHolder r0, CharSequence r1, int r2) {
        r0.r0(r1, r2);
    }

    private static final void l0(WelcomeNewComerMsgHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.l0;
        com.yy.hiyo.component.publicscreen.callback.e r4 = r1.d;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    private static final void m0(WelcomeNewComerMsgHolder r2, WelcomeNewComerMsg r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        if (r3 == null) goto L5;
        Long r6 = Long.valueOf(r3.getOwnerUid());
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

    private static final void n0(WelcomeNewComerMsgHolder r2, WelcomeNewComerMsg r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        if (r3 == null) goto L5;
        Long r6 = Long.valueOf(r3.getOwnerUid());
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

    private static final void o0(WelcomeNewComerMsgHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s0();
    }

    private final void r0(CharSequence r10, int r11) {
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

    private final void s0() {
        if (E() == null) goto L14;
        YYTextView r0 = this.t;
        if (r0 == null) goto L7;
        int r1 = r0.getMeasuredWidth();
    L8:
        final int r2 = ((r1 + com.yy.base.utils.w0.d(25.0f)) + com.yy.base.utils.w0.d(6.0f)) + com.yy.base.utils.w0.d(6.0f);
        UserInfoKS r3 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        YYTextView r4 = this.s;
        if (r4 == null) goto L12;
        r4.setMovementMethod(com.yy.appbase.ui.utils.c.a());
    L12:
        IChainSpan r5 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e();
        String r6 = '@' + r3.nick;
        com.yy.weight.span.f r7 = com.yy.weight.span.f.d().e(14).c(com.yy.base.utils.i.e("#42ECFF"));
        Intrinsics.checkNotNullExpressionValue(r7, "of().size(14).color(Colo…ls.parseColor(\"#42ECFF\"))");
        r5.w(r6, new Object[]{r7}).f(true, com.yy.base.utils.i.e("#42ECFF"), new l8(this)).g().d().append(com.yy.base.utils.x0.k(R.string.tips_welcome_new_comer_msg_content)).a(new WelcomeNewComerMsgHolder$updateText$2(this, r2)).build();
        return;
    L7:
        r1 = 0;
        goto L8
    }

    private static final void t0(WelcomeNewComerMsgHolder r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(com.yy.appbase.account.b.n());
        com.yy.hiyo.component.publicscreen.callback.e r4 = r3.d;
        if (r4 == null) goto L6;
        r4.b(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        k0((WelcomeNewComerMsg) r1);
    }

    public void k0(@Nullable final WelcomeNewComerMsg r5) {
        super.P(r5);
        this.r = (CircleImageView) this.itemView.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.t = (YYTextView) this.itemView.findViewById(R.id.ownerNick);
        this.u = (UserTagsLayout) this.itemView.findViewWithTag(Integer.valueOf(R.id.userTagsLayout));
        YYTextView r0 = (YYTextView) this.itemView.findViewById(R.id.upMicBtn);
        this.v = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new h8(this));
    L5:
        CircleImageView r1 = this.r;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new i8(this, r5));
    L8:
        YYTextView r2 = this.t;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new j8(this, r5));
    L11:
        StringBuilder r3 = new StringBuilder();
        r3.append("load avatar:");
        String r4 = null;
        if (r5 == null) goto L14;
        String r6 = r5.getOwnerAvatar();
    L15:
        r3.append(r6);
        com.yy.base.logger.m.l("WelcomeNewComerMsgHolder", r3.toString(), new Object[0]);
        CircleImageView r7 = this.r;
        if (r5 == null) goto L18;
        String r8 = r5.getOwnerAvatar();
    L19:
        com.yy.base.imageloader.g.C(r7, r8, 25, 25);
        YYTextView r9 = this.t;
        if (r9 == null) goto L25;
        if (r5 == null) goto L24;
        r4 = r5.getOwnerNick();
    L24:
        r9.setText(r4);
    L25:
        YYTextView r10 = this.t;
        if (r10 == null) goto L29;
        r10.post(new k8(this));
        return;
    L29:
        return;
    L18:
        r8 = null;
        goto L19
    L14:
        r6 = null;
        goto L15
    }
}
