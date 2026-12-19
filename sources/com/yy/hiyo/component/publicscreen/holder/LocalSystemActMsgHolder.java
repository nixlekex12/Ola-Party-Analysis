package com.yy.hiyo.component.publicscreen.holder;

import android.text.TextUtils;
import android.view.View;
import com.hiyo.hgimage.HgImageLoader;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemActTipMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class LocalSystemActMsgHolder extends d<LocalSystemActTipMsg> {

    @NotNull
    private final YYTextView r;

    @NotNull
    private final CircleImageView s;

    @NotNull
    private final YYButton t;

    public LocalSystemActMsgHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8, false);
        View r0 = r8.findViewById(R.id.tvMsg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tvMsg)");
        this.r = (YYTextView) r0;
        View r1 = r8.findViewById(R.id.ivHead);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.ivHead)");
        this.s = (CircleImageView) r1;
        View r9 = r8.findViewById(R.id.okBtn);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.okBtn)");
        YYButton r2 = (YYButton) r9;
        this.t = r2;
        com.yy.weight.extensions.k.k(r2, 0, new AnonymousClass1(this), 1, null);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        e0((LocalSystemActTipMsg) r1);
    }

    public void e0(@Nullable LocalSystemActTipMsg r4) {
        super.P(r4);
        YYTextView r0 = this.r;
        String r1 = "";
        if (r4 == null) goto L7;
        String r2 = r4.getText();
        if (r2 == null) goto L7;
    L8:
        r0.setText(r2);
        if (r4 == null) goto L15;
        String r5 = r4.getActIcon();
        if (r5 == null) goto L15;
        r1 = r5;
    L15:
        if (TextUtils.isEmpty(r1) == true) goto L17;
        CircleImageView r6 = this.s;
        float r3 = 25;
        HgImageLoader.t(r6).l(r1).y(com.yy.base.utils.w0.d(r3), com.yy.base.utils.w0.d(r3)).m();
        return;
    L17:
        com.yy.base.imageloader.g.Z(R.drawable.yylite_launcher, this.s, com.yy.base.imageloader.d.a());
        return;
    L7:
        r2 = "";
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.r.setMovementMethod(null);
        this.r.setSingleLine();
        this.r.setEllipsize(TextUtils.TruncateAt.END);
    }
}
