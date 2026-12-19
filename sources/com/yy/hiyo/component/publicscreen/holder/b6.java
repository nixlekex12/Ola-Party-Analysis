package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RoomGameMatchMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends d<RoomGameMatchMsg> {
    private final CircleImageView r;
    private final YYTextView s;

    public b6(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        this.r = (CircleImageView) r2.findViewById(R.id.iv_c_head);
        this.s = (YYTextView) r2.findViewById(R.id.tv_c_text);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        e0((RoomGameMatchMsg) r1, r2);
    }

    public void e0(@NotNull RoomGameMatchMsg r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "newData");
        super.A(r3, r4);
        String r5 = r3.getAvatarUrl();
        if (r5 != null) goto L5;
    L8:
        boolean r6 = true;
    L9:
        if (r6 == false) goto L11;
        com.yy.base.imageloader.g.P(this.r, R.drawable.yylite_launcher);
    L12:
        this.s.setText(r3.getShowTips());
        return;
    L11:
        com.yy.base.imageloader.g.Q(this.r, r3.getAvatarUrl() + com.yy.base.utils.x1.r());
        goto L12
    L5:
        if (r5.length() == 0) goto L8;
        r6 = false;
        goto L9
    }
}
