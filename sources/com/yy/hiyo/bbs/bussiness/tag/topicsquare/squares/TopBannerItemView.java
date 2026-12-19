package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class TopBannerItemView extends YYConstraintLayout {

    @NotNull
    private final String d;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.d f;

    @JvmOverloads
    public TopBannerItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TopBannerItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        String r6 = x1.v(CommonExtensionsKt.d(164).intValue(), CommonExtensionsKt.d(68).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r6, "getThumbnailPostfixPx(16…p2Px(), 68.dp2Px(), true)");
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.d r9 = com.yy.hiyo.bbs.databinding.d.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Bbs…opBannerBinding::inflate)");
        this.f = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.bbs.databinding.d.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ TopBannerItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void r3(@NotNull g0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        RoundImageView r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        com.yy.weight.extensions.k.t(r0, r4.a() + this.d, R.drawable.yylite_launcher);
        this.f.f.setText(r4.d());
        this.f.d.setText(r4.c());
    }
}
