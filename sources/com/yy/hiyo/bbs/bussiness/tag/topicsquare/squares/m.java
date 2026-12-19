package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends BaseItemBinder.ViewHolder<k> {

    @NotNull
    private final BreakHyphenationTextView b;
    private final View c;
    private final View d;

    public m(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.tabText);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tabText)");
        this.b = (BreakHyphenationTextView) r0;
        this.c = r3.findViewById(R.id.indicator);
        this.d = r3.findViewById(R.id.redDot);
    }

    public void s(@NotNull k r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.b();
        this.b.setText(r5.f());
        BreakHyphenationTextView r0 = this.b;
        boolean r2 = true;
        int r3 = 0;
        if (r5.d() != true) goto L5;
        boolean r1 = true;
    L6:
        r0.setSelected(r1);
        View r4 = this.c;
        if (r5.d() == true) goto L10;
        r2 = false;
    L10:
        if (r2 == false) goto L12;
        int r6 = 0;
    L13:
        r4.setVisibility(r6);
        View r7 = this.d;
        LiveData<Boolean> r8 = r5.c();
        if (r8 == null) goto L16;
        boolean r9 = Intrinsics.c(r8.f(), Boolean.TRUE);
    L17:
        if (r9 == true) goto L20;
        r3 = 8;
    L20:
        r7.setVisibility(r3);
        return;
    L16:
        r9 = false;
        goto L17
    L12:
        r6 = 4;
        goto L13
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(k r1) {
        s(r1);
    }
}
