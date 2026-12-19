package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s5 extends e<BaseImMsg> {

    @NotNull
    private TextView s;

    public s5(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.tv_c_text);
        Intrinsics.checkNotNullExpressionValue(r4, "v.findViewById(R.id.tv_c_text)");
        TextView r5 = (TextView) r4;
        this.s = r5;
        if (r3 == false) goto L5;
        int r6 = R.string.im_revoked_message_sent;
    L6:
        r5.setText(com.yy.base.utils.x0.k(r6));
        return;
    L5:
        r6 = R.string.im_revoked_message_rev;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void A(@Nullable BaseImMsg r1, int r2) {
        super.A(r1, r2);
        this.s.setTextColor(com.yy.base.utils.x0.b(R.color.color_black_30));
    }
}
