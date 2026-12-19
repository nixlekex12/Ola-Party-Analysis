package com.yy.hiyo.channel.plugins.teamup.screenlive.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorPanelView extends YYConstraintLayout {

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @Nullable
    private a i;
    private int j;

    public interface a {
        void A();

        void B();

        void C();

        void D();
    }

    @JvmOverloads
    public AnchorPanelView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AnchorPanelView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.team_up_screen_live_anchor_panel_view, this);
        View r5 = findViewById(R.id.tv_close);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_close)");
        YYTextView r6 = (YYTextView) r5;
        this.d = r6;
        View r7 = findViewById(R.id.tv_pause);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_pause)");
        YYTextView r8 = (YYTextView) r7;
        this.f = r8;
        View r9 = findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.tv_desc)");
        this.g = (YYTextView) r9;
        View r10 = findViewById(R.id.tv_start_game);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.tv_start_game)");
        YYTextView r11 = (YYTextView) r10;
        this.h = r11;
        r8.setOnClickListener(new com.yy.hiyo.channel.plugins.teamup.screenlive.view.a(this));
        r6.setOnClickListener(new b(this));
        r11.setOnClickListener(new c(this));
    }

    public /* synthetic */ AnchorPanelView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(AnchorPanelView r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(AnchorPanelView r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void t3(AnchorPanelView r0, View r1) {
        w3(r0, r1);
    }

    private static final void u3(AnchorPanelView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r3 = r1.j;
        if (r3 != 1) goto L5;
        a r4 = r1.i;
        if (r4 == null) goto L16;
        r4.C();
        return;
    L16:
        return;
    L5:
        if (r3 != 2) goto L17;
        a r5 = r1.i;
        if (r5 == null) goto L14;
        r5.B();
        return;
    L14:
        return;
    }

    private static final void v3(AnchorPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.i;
        if (r2 == null) goto L6;
        r2.D();
        return;
    }

    private static final void w3(AnchorPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.i;
        if (r2 == null) goto L6;
        r2.A();
        return;
    }

    @Nullable
    public final a getClickListener() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickListener(@Nullable a r1) {
        this.i = r1;
    }

    public final void y3(int r3) {
        this.j = r3;
        if (r3 != 1) goto L5;
        k.Y(this.f);
        this.f.setText(x0.k(R.string.screen_live_btn_pause));
        this.f.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_screen_live_pause, 0, 0, 0);
        YYTextView r4 = this.g;
        int r0 = R.string.screen_live_sharing;
    L9:
        r4.setText(x0.k(r0));
        return;
    L5:
        if (r3 != 2) goto L11;
        k.Y(this.f);
        this.f.setText(x0.k(R.string.screen_live_btn_continue));
        this.f.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_screen_live_restart, 0, 0, 0);
        r4 = this.g;
        r0 = R.string.screen_live_paused;
        goto L9
    }
}
