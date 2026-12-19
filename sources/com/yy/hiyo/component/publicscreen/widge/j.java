package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    public static final j a = null;

    static {
        a = new j();
    }

    private j() {
    }

    @NotNull
    public final YYRelativeLayout a(@NotNull Context r13, @NotNull PopLevelAwardConfig r14) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, "awardConfig");
        YYRelativeLayout r0 = new YYRelativeLayout(r13);
        r0.setId(R.id.ps_ktv_medal_layout);
        RecycleImageView r1 = new RecycleImageView(r13);
        RecycleImageView r2 = new RecycleImageView(r13);
        YYTextView r3 = new YYTextView(r13);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(-2, w0.d(16));
        r15.addRule(15, -1);
        r15.setMarginStart(w0.d(8));
        r2.setScaleType(ImageView.ScaleType.FIT_XY);
        r0.addView(r2, r15);
        r15.addRule(19, R.id.ps_ktv_medal_text);
        r15.addRule(18, R.id.ps_ktv_medal_icon);
        float r7 = 20;
        r0.addView(r1, new RelativeLayout.LayoutParams(w0.d(r7), w0.d(r7)));
        r1.setId(R.id.ps_ktv_medal_icon);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-2, -2);
        r3.setTextSize(10.0f);
        r3.setId(R.id.ps_ktv_medal_text);
        r3.setTextColor(-1);
        r16.addRule(15, -1);
        r16.addRule(17, R.id.ps_ktv_medal_icon);
        r3.setPadding(w0.d(2), 0, w0.d(4), 0);
        r0.addView(r3, r16);
        String r17 = x1.v(w0.d(r7), w0.d(r7), true);
        Intrinsics.checkNotNullExpressionValue(r17, "getThumbnailPostfixPx(20.dp, 20.dp, true)");
        com.yy.base.imageloader.g.Q(r1, r14.icon_url + r17);
        com.yy.base.imageloader.g.Q(r2, r14.background_url);
        r3.setText(r14.background_text);
        return r0;
    }
}
