package com.yy.hiyo.ktvtool.panel.view.quality;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.g;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.ktv.srv.popularity.ToneQuality;
import net.ihago.ktv.srv.popularity.ToneQualityConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseItemBinder.a<g> {

    @Nullable
    private c.a b;
    private final YYTextView c;
    private final YYTextView d;
    private final YYImageView f;

    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.c = (YYTextView) r2.findViewById(R.id.tv_quality_name);
        this.d = (YYTextView) r2.findViewById(R.id.tv_quality_desc);
        this.f = (YYImageView) r2.findViewById(R.id.iv_check);
        r2.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void v(b r0, View r1) {
        w(r0, r1);
    }

    private static final void w(b r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.getData().a = true;
        c.a r4 = r2.b;
        if (r4 == null) goto L5;
        g r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.a(r0);
    L5:
        r2.f.setVisibility(0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((g) r1);
    }

    public void x(@NotNull g r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (r7.a != true) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.f.setVisibility(0);
    L9:
        YYTextView r1 = this.c;
        ToneQualityConf r3 = r7.b;
        if (r3 == null) goto L14;
        String r4 = r3.text;
        if (r4 == null) goto L14;
    L15:
        r1.setText(r4);
        ToneQualityConf r2 = r7.b;
        Integer r5 = null;
        if (r2 == null) goto L18;
        ToneQuality r6 = r2.level;
    L20:
        if (r6 != ToneQuality.TONE_QUALITY_NONE) goto L22;
        YYTextView r8 = this.d;
        Intrinsics.checkNotNullExpressionValue(r8, "tvQualityDesc");
        k.E(r8);
    L23:
        YYTextView r9 = this.d;
        d0 r10 = d0.a;
        String r11 = x0.k(R.string.user_quality_level_lv_prefix);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.user_quality_level_lv_prefix)");
        Object[] r12 = new Object[1];
        ToneQualityConf r13 = r7.b;
        if (r13 == null) goto L26;
        r5 = Integer.valueOf(r13.getLevelValue());
    L26:
        r12[0] = r5;
        String r14 = String.format(r11, Arrays.copyOf(r12, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r9.setText(r14);
        return;
    L22:
        YYTextView r15 = this.d;
        Intrinsics.checkNotNullExpressionValue(r15, "tvQualityDesc");
        k.Y(r15);
        goto L23
    L18:
        r6 = null;
    L14:
        r4 = "";
        goto L15
    L8:
        this.f.setVisibility(8);
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    public final void y(@Nullable c.a r1) {
        this.b = r1;
    }
}
