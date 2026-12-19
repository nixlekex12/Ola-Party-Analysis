package com.yy.hiyo.festival.screen.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.ui.widget.banner.e;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.plugins.festival.databinding.k;
import com.yy.hiyo.festival.base.ScreenData;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScreenView extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final k d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private e g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends e {
        b() {
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r1, @NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemContainer");
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ void i(int r1, View r2) {
            n(r1, (RecycleImageView) r2);
        }

        public void n(int r1, @NotNull RecycleImageView r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
        }
    }

    static {
        h = new a(null);
    }

    @JvmOverloads
    public ScreenView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        k r7 = k.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…reenViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        s3();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = k.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ScreenView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void s3() {
        this.d.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.d.b.Yc(0);
        this.d.b.Nc(true);
        b r0 = new b();
        this.g = r0;
        this.d.b.Vc(r0);
        this.d.b.kd(false);
        e r1 = this.g;
        if (r1 != null) goto L5;
        Intrinsics.x("mImageBannerActionAdapter");
        r1 = null;
    L5:
        r1.l(false);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(@NotNull ScreenData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        this.f.a();
        this.f.d(r2);
    }

    public final void setTextVisible(boolean r3) {
        YYTextView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvCelebrate");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_cur_bg_urls", sourceClass = ScreenData.class)
    public final void updateBanner(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        List<String> r3 = (List) r2.o();
        if (r3 == null) goto L9;
        e r0 = this.g;
        if (r0 != null) goto L7;
        Intrinsics.x("mImageBannerActionAdapter");
        r0 = null;
    L7:
        r0.m(r3);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cur_text_content", sourceClass = ScreenData.class)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(\"\")");
        YYTextView r0 = this.d.c;
        r0.setText((String) r3);
    }

    @KvoMethodAnnotation(name = "kvo_cur_text_color", sourceClass = ScreenData.class)
    public final void updateTextColor(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n(-1);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(ColorUtils.WHITE)");
        int r4 = ((Number) r3).intValue();
        this.d.c.setTextColor(r4);
    }
}
