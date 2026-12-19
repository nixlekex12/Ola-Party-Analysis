package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.DressPropReceiveMsg;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DressPropReceiveMsgHolder extends d<DressPropReceiveMsg> {

    @NotNull
    private final YYTextView r;

    public DressPropReceiveMsgHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        View r3 = r2.findViewById(R.id.tvMsgTip);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tvMsgTip)");
        this.r = (YYTextView) r3;
    }

    public static final /* synthetic */ YYTextView e0(DressPropReceiveMsgHolder r0) {
        return r0.r;
    }

    private final void f0() {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        if (TextUtils.isEmpty(E().getDressName()) == true) goto L5;
        String r1 = ' ' + kotlin.text.h.f1(E().getDressName()).toString();
    L6:
        boolean r6 = false;
        String r2 = com.yy.base.utils.x0.l(R.string.tips_dress_prop_receive_result, new Object[]{E().getSenderName() + ' ', ' ' + E().getReceiveName() + ' ', r1});
        r0.append(r2);
        if (E().getSenderName().length() <= 0) goto L9;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L14;
        r0.setSpan(new ForegroundColorSpan(Color.parseColor("#FFEC86")), 0, E().getSenderName().length(), 17);
    L14:
        if (E().getReceiveName().length() <= 0) goto L16;
        r6 = true;
    L16:
        if (r6 == false) goto L22;
        Intrinsics.checkNotNullExpressionValue(r2, "text");
        int r4 = kotlin.text.h.h0(r2, E().getReceiveName(), 0, false, 6, null);
        int r7 = E().getReceiveName().length() + r4;
        if (r4 <= 0) goto L22;
        if (r7 >= r2.length()) goto L22;
        r0.setSpan(new ForegroundColorSpan(Color.parseColor("#FFEC86")), r4, r7, 17);
    L22:
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r0).x(g0(), com.yy.base.utils.w0.d(26.0f), com.yy.base.utils.w0.d(26.0f), R.drawable.public_screen_gift).a(new DressPropReceiveMsgHolder$buildDressContent$1(this)).build();
        return;
    L9:
        r3 = false;
        goto L11
    L5:
        r1 = E().getDressName();
        goto L6
    }

    private final String g0() {
        if (TextUtils.isEmpty(E().getDressUrl()) == true) goto L9;
        if (kotlin.text.h.U(E().getDressUrl(), "?", false, 2, null) == true) goto L9;
        return E().getDressUrl() + com.yy.base.utils.x1.s(75);
    L9:
        return E().getDressUrl();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        h0((DressPropReceiveMsg) r1);
    }

    public void h0(@Nullable DressPropReceiveMsg r1) {
        super.P(r1);
        f0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.r.setMovementMethod(null);
        this.r.setSingleLine();
        this.r.setEllipsize(TextUtils.TruncateAt.END);
        this.itemView.setBackground(null);
    }
}
