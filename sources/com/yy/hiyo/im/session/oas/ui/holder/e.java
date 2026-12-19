package com.yy.hiyo.im.session.oas.ui.holder;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends d<com.yy.hiyo.im.session.oas.data.msg.b> {

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final TextView j;

    public e(@NotNull View r2, @NotNull com.yy.hiyo.im.session.oas.ui.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.coverImg);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.coverImg)");
        this.h = (RecycleImageView) r4;
        View r5 = r2.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.title)");
        this.i = (TextView) r5;
        View r6 = r2.findViewById(R.id.button);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.button)");
        this.j = (TextView) r6;
    }

    public void B(@NotNull com.yy.hiyo.im.session.oas.data.msg.b r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.z(r9);
        this.i.setText(r9.r());
        this.j.setText(r9.o());
        int r3 = w0.i() - w0.d(30);
        g.Q(this.h, CommonExtensionsKt.E(r9.q(), r3, (int) ((r3 * 110) / 330.0f), false, 4, null));
    }

    @Override // com.yy.hiyo.im.session.oas.ui.holder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.hiyo.im.session.oas.data.msg.b) r1);
    }

    @Override // com.yy.hiyo.im.session.oas.ui.holder.d
    public /* bridge */ /* synthetic */ void z(com.yy.hiyo.im.session.oas.data.msg.a r1) {
        B((com.yy.hiyo.im.session.oas.data.msg.b) r1);
    }
}
