package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class g extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.g a;

    public g(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.component.publicscreen.databinding.g r6 = com.yy.hiyo.component.publicscreen.databinding.g.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…roupViewBinding::inflate)");
        this.a = r6;
        int r7 = x0.d(R.dimen.channel_chat_title_icon_height);
        setLayoutParams(new ViewGroup.LayoutParams((int) (r7 * 2.6666667f), r7));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = com.yy.hiyo.component.publicscreen.databinding.g.b(r8, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setDate(@NotNull com.yy.hiyo.channel.component.profile.fanslv.b r4) {
        Intrinsics.checkNotNullParameter(r4, "mFansGroupData");
        com.yy.hiyo.channel.component.profile.fanslv.a r0 = r4.b().f();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.component.profile.fanslv.a.C1332a r1 = r0.a();
        if (r1 == null) goto L9;
        String r2 = r1.a();
        if (r2 == null) goto L9;
        com.yy.base.imageloader.g.Q(this.a.b, r2 + x1.s(75));
    L9:
        this.a.c.setText(r4.d());
    }
}
