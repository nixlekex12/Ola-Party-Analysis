package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.AwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class ActivityItemInnerView extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.e a;

    @JvmOverloads
    public ActivityItemInnerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        com.yy.hiyo.newchannellist.databinding.e r4 = com.yy.hiyo.newchannellist.databinding.e.c(LayoutInflater.from(r2), this, true);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(\n        LayoutI… this,\n        true\n    )");
        this.a = r4;
    }

    public /* synthetic */ ActivityItemInnerView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final String a(long r4) {
        return new SimpleDateFormat("MM.dd HH:mm", Locale.ENGLISH).format(Long.valueOf(r4));
    }

    @SuppressLint({"SetTextI18n"})
    public final void b(@NotNull a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        RoundImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.coverView");
        com.yy.weight.extensions.k.q(r0, r5.a(), 126, 70);
        this.a.d.setText(r5.f());
        this.a.f.setText(a(r5.e()) + " - " + a(r5.b()));
        YYPlaceHolderView r1 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.actAward");
        List<AwardConfig> r6 = r5.d().award_config;
        Intrinsics.checkNotNullExpressionValue(r6, "data.info.award_config");
        com.yy.hiyo.cactivity.base.view.a.b(r1, !r6.isEmpty(), 0, 2, null);
    }
}
