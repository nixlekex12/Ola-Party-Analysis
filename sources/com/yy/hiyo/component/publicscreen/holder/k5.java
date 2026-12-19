package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k5 extends e<ReplyTextMsg> {

    @NotNull
    private final YYTextView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final View[] u;

    public static final class a implements com.yy.hiyo.component.publicscreen.reply.a {
        final /* synthetic */ k5 a;

        a(k5 r1) {
            this.a = r1;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg, java.lang.Object] */
        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @NotNull
        public BaseImMsg a() {
            ?? r0 = this.a.E();
            Intrinsics.checkNotNullExpressionValue(r0, "itemMsg");
            return r0;
        }

        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @Nullable
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.a.d;
            if (r0 == null) goto L8;
            Intrinsics.e(r0);
            Object r1 = r0.c("mvpContext", new Object[0]);
            if ((r1 instanceof com.yy.hiyo.mvp.base.h) == true) goto L7;
            return null;
        L7:
            return (com.yy.hiyo.mvp.base.h) r1;
        L8:
            return null;
        }
    }

    public k5(@NotNull View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "v");
        super(r3, r4);
        View r5 = this.itemView.findViewById(R.id.tv_quote);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_quote)");
        YYTextView r6 = (YYTextView) r5;
        this.s = r6;
        View r7 = this.itemView.findViewById(R.id.tv_c_text);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_c_text)");
        this.t = (YYTextView) r7;
        this.u = new View[]{this.itemView};
        r6.setOnClickListener(new j5(this));
    }

    public static /* synthetic */ void i0(k5 r0, View r1) {
        j0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j0(k5 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.Y0;
        r4.obj = new a(r2);
        com.yy.framework.core.v.r().v(r4);
        ReplyTextMsg r5 = (ReplyTextMsg) r2.E();
        String r0 = null;
        if (r5 == null) goto L5;
        String r6 = r5.getQuoteText();
    L6:
        boolean r7 = com.yy.base.utils.p1.g(r6, com.yy.base.utils.x0.k(R.string.img_tag));
        com.yy.hiyo.component.publicscreen.reply.k r1 = com.yy.hiyo.component.publicscreen.reply.k.a;
        ReplyTextMsg r8 = (ReplyTextMsg) r2.E();
        if (r8 == null) goto L9;
        r0 = r8.getCid();
    L9:
        if (r7 == false) goto L11;
        int r9 = 1;
    L12:
        r1.d(r0, r9);
        return;
    L11:
        r9 = 2;
        goto L12
    L5:
        r6 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m0() {
        if (((ReplyTextMsg) E()).isQuoteRevoked() == false) goto L5;
        YYTextView r0 = this.s;
        CharSequence r1 = com.yy.base.utils.x0.k(R.string.tip_reply_detail_msg_deleted);
    L6:
        r0.setText(r1);
        return;
    L5:
        r0 = this.s;
        r1 = EmojiManager.INSTANCE.getExpressionString(((ReplyTextMsg) E()).getQuoteText());
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((ReplyTextMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        return this.u;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        l0((ReplyTextMsg) r1);
    }

    public void k0(@Nullable ReplyTextMsg r3, int r4) {
        super.A(r3, r4);
        String r5 = null;
        if (r3 == null) goto L5;
        String r0 = r3.getQuoteText();
    L6:
        boolean r1 = com.yy.base.utils.p1.g(r0, com.yy.base.utils.x0.k(R.string.img_tag));
        com.yy.hiyo.component.publicscreen.reply.k r2 = com.yy.hiyo.component.publicscreen.reply.k.a;
        if (r3 == null) goto L9;
        r5 = r3.getCid();
    L9:
        if (r1 == false) goto L11;
        int r6 = 1;
    L12:
        r2.e(r5, r6);
        return;
    L11:
        r6 = 2;
        goto L12
    L5:
        r0 = null;
        goto L6
    }

    public void l0(@NotNull ReplyTextMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.P(r2);
    }

    @KvoMethodAnnotation(name = "kvo_quote_revoked", sourceClass = BaseImMsg.class, thread = 1)
    public final void onQuoteState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        m0();
    }

    @KvoMethodAnnotation(name = "kvo_quote_text", sourceClass = ReplyTextMsg.class, thread = 1)
    public final void onQuoteText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        m0();
    }

    @KvoMethodAnnotation(name = "msgText", sourceClass = PureTextMsg.class, thread = 1)
    public final void onReplyText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        this.t.setText((CharSequence) r2.o());
    }
}
