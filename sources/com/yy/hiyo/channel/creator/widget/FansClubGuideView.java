package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FansClubGuideView extends YYConstraintLayout {

    @NotNull
    private final YYSvgaImageView d;

    @NotNull
    private final YYTextView f;

    @SourceDebugExtension
    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ FansClubGuideView a;
        final /* synthetic */ b b;

        a(FansClubGuideView r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L10;
            FansClubGuideView r4 = this.a;
            b r0 = this.b;
            if (r4.getVisibility() != 0) goto L6;
            boolean r1 = true;
        L7:
            if (r1 == false) goto L11;
            FansClubGuideView.r3(r4).setCallback(r0);
            FansClubGuideView.r3(r4).A();
            return;
        L11:
            return;
        L6:
            r1 = false;
            goto L7
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ FansClubGuideView a;

        b(FansClubGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            com.yy.weight.extensions.k.Y(FansClubGuideView.s3(this.a));
        }
    }

    @JvmOverloads
    public FansClubGuideView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FansClubGuideView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        LayoutInflater.from(r2).inflate(R.layout.layout_fans_club_create_guide, this, true);
        View r5 = findViewById(R.id.fansClubArrowIv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.fansClubArrowIv)");
        this.d = (YYSvgaImageView) r5;
        View r6 = findViewById(R.id.fansClubArrowTv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.fansClubArrowTv)");
        this.f = (YYTextView) r6;
    }

    public /* synthetic */ FansClubGuideView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ YYSvgaImageView r3(FansClubGuideView r0) {
        return r0.d;
    }

    public static final /* synthetic */ YYTextView s3(FansClubGuideView r0) {
        return r0.f;
    }

    private final void t3() {
        b r0 = new b(this);
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.d;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.creator.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r3, "fans_club_create_guide");
        r1.k(r2, r3, new a(this, r0));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L9;
        t3();
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setGuideText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.f.setText(r2);
    }
}
