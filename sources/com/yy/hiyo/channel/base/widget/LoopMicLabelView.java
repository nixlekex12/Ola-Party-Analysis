package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.m7;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LoopMicLabelView extends YYConstraintLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.i d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public LoopMicLabelView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.i r7 = com.yy.hiyo.channel.base.databinding.i.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…selLabelBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.i.c(r8, this, true);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCarouselFlag(int r6) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOOP_MIC_LABEL);
        m7 r3 = null;
        String r4 = "";
        if (r6 != 1) goto L5;
        this.d.c.setText(x0.k(R.string.short_tip_carousel_official_label));
        if ((r0 instanceof m7) == false) goto L18;
        r3 = (m7) r0;
    L18:
        if (r3 == null) goto L22;
        m7.c r7 = r3.a(com.yy.appbase.account.b.v());
        if (r7 == null) goto L22;
        this.d.c.setText(r7.b());
        r4 = r7.c();
    L22:
        RecycleImageView r8 = this.d.b;
        int r1 = R.drawable.icon_pk_official_flag;
    L23:
        com.yy.base.imageloader.g.R(r8, r4, r1);
        setVisibility(0);
        return;
    L5:
        if (r6 == 2) goto L7;
        setVisibility(8);
        return;
    L7:
        this.d.c.setText(x0.k(R.string.short_tip_carousel_union_label));
        if ((r0 instanceof m7) == false) goto L10;
        r3 = (m7) r0;
    L10:
        if (r3 == null) goto L14;
        m7.c r9 = r3.a(com.yy.appbase.account.b.v());
        if (r9 == null) goto L14;
        this.d.c.setText(r9.d());
        r4 = r9.e();
    L14:
        r8 = this.d.b;
        r1 = R.drawable.icon_pk_union_flag;
        goto L23
    }
}
