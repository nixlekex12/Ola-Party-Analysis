package com.yy.hiyo.channel.creator.page.threedparty;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.r0;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final ImageView a;

    @Nullable
    private final r0 b;

    @Nullable
    private final GameInfo c;

    public d(@NotNull ImageView r2, @Nullable r0 r3, @Nullable GameInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final void a() {
        GameInfo r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        this.a.setImageResource(R.drawable.bg_3d_party);
        return;
    L5:
        if (TextUtils.isEmpty(r0.getBgPicUrl()) == true) goto L8;
        com.yy.base.imageloader.g.s0(this.a, this.c.getBgPicUrl()).w(true).q(new ColorDrawable(-16777216)).y(com.yy.base.imageloader.o.i(), com.yy.base.imageloader.o.h()).t(true).m();
    }
}
