package com.yy.hiyo.channel.component.textgroup.gameplay.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<a> {

    @Nullable
    private CircleImageView b;

    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (CircleImageView) r2.findViewById(R.id.avatar);
    }

    private final void u(a r4) {
        CircleImageView r0 = this.b;
        String r1 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L6:
        if (r2 == null) goto L12;
        if (r4 == null) goto L10;
        Integer r3 = Integer.valueOf(r4.b());
    L11:
        r2.height = r3.intValue();
        goto L12
    L10:
        r3 = null;
    L12:
        if (r2 == null) goto L18;
        if (r4 == null) goto L16;
        Integer r5 = Integer.valueOf(r4.b());
    L17:
        r2.width = r5.intValue();
        goto L18
    L16:
        r5 = null;
    L18:
        CircleImageView r6 = this.b;
        if (r6 == null) goto L22;
        r6.setLayoutParams(r2);
    L22:
        if (r4 == null) goto L24;
        String r7 = r4.a();
    L26:
        if (TextUtils.isEmpty(r7) == true) goto L31;
        CircleImageView r8 = this.b;
        StringBuilder r9 = new StringBuilder();
        if (r4 == null) goto L30;
        r1 = r4.a();
    L30:
        r9.append(r1);
        r9.append(x1.s(75));
        g.S(r8, r9.toString(), R.drawable.icon_default_photo, R.drawable.icon_default_photo);
        return;
    L31:
        if (r4 == null) goto L37;
        int r10 = r4.c();
        CircleImageView r11 = this.b;
        if (r11 == null) goto L38;
        r11.setImageResource(r10);
        return;
    L38:
        return;
    L37:
        return;
    L24:
        r7 = null;
        goto L26
    L5:
        r2 = null;
        goto L6
    }

    public void s(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        u(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        s(r1);
    }

    public final void t(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        u(r2);
    }
}
