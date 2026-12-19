package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends e<BillboardMsg> {
    private final YYTextView s;

    public v(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        super(r3, false, 1006);
        this.s = (YYTextView) r3.findViewById(R.id.tv_c_text);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        i0((BillboardMsg) r1);
    }

    public void i0(@NotNull BillboardMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.P(r2);
        this.s.setText(r2.getContent());
    }
}
