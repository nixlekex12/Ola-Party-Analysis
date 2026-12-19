package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemTipMsg;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class LocalSystemTipMsgHolder extends d<LocalSystemTipMsg> {

    @NotNull
    private final YYTextView r;

    public LocalSystemTipMsgHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        View r3 = r2.findViewById(R.id.tvMsgTip);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tvMsgTip)");
        this.r = (YYTextView) r3;
    }

    public static /* synthetic */ void e0(LocalSystemTipMsgHolder r0, View r1) {
        h0(r0, r1);
    }

    public static final /* synthetic */ YYTextView f0(LocalSystemTipMsgHolder r0) {
        return r0.r;
    }

    private final void g0() {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        String r1 = E().getSenderName() + ' ' + E().getText();
        r0.append(r1);
        if (E().getSenderName().length() <= 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        r0.setSpan(new ForegroundColorSpan(Color.parseColor("#80FFFFFF")), 0, E().getSenderName().length(), 17);
    L10:
        if (E().getText().length() <= 0) goto L12;
        boolean r3 = true;
    L13:
        if (r3 == false) goto L20;
        int r4 = kotlin.text.h.h0(r1, E().getText(), 0, false, 6, null);
        int r5 = E().getText().length() + r4;
        if (r4 <= 0) goto L20;
        if (r5 > r1.length()) goto L20;
        r0.setSpan(new ForegroundColorSpan(Color.parseColor("#FFEC86")), r4, r5, 17);
    L20:
        if (CommonExtensionsKt.k(E().getJumpUrl()) == false) goto L22;
        this.r.setOnClickListener(new j4(this));
        r0.append(" ");
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.icon_local_system_tip_more_btn);
        r6.setBounds(0, com.yy.base.utils.w0.d(1.0f), com.yy.base.utils.w0.d(8.0f), com.yy.base.utils.w0.d(13.0f));
        r0.setSpan(new com.yy.weight.d(r6, 2, com.yy.base.utils.w0.d(2.8f), com.yy.base.utils.w0.d(2.8f)), r1.length(), r1.length() + 1, 17);
    L22:
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r0).a(new LocalSystemTipMsgHolder$buildDressContent$2(this)).build();
        return;
    L12:
        r3 = false;
        goto L13
    L5:
        r2 = false;
        goto L7
    }

    private static final void h0(LocalSystemTipMsgHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r1.E().getJumpUrl());
        r1.i0();
    }

    private final void i0() {
        if (com.yy.base.utils.p1.k(E().getJumpUrl(), UriProvider.G0()) == false) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "list_button_click").p("scenes_id", E().getGid()));
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        j0((LocalSystemTipMsg) r1);
    }

    public void j0(@Nullable LocalSystemTipMsg r1) {
        super.P(r1);
        g0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.r.setMovementMethod(null);
        this.r.setSingleLine();
        this.r.setEllipsize(TextUtils.TruncateAt.END);
    }
}
