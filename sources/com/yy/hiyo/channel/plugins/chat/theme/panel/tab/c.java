package com.yy.hiyo.channel.plugins.chat.theme.panel.tab;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends YYConstraintLayout {

    @NotNull
    private final YYSvgaImageView d;

    @NotNull
    private final CardView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final ProgressBar k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final YYImageView n;

    @NotNull
    private String o;
    private boolean p;
    private int q;
    private int r;

    public c(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.o = "";
        this.q = a1.f().m() - w0.d(70.0f);
        this.r = w0.d(230.0f);
        View.inflate(r3, R.layout.panel_theme_room_theme_level_tab, this);
        View r4 = findViewById(R.id.panel_theme_level_style_ly);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.panel_theme_level_style_ly)");
        this.f = (CardView) r4;
        View r5 = findViewById(R.id.panel_theme_level_style_svga);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.panel_theme_level_style_svga)");
        this.d = (YYSvgaImageView) r5;
        View r6 = findViewById(R.id.panel_theme_level_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.panel_theme_level_tv)");
        this.g = (YYTextView) r6;
        View r7 = findViewById(R.id.panel_theme_level_pre_tv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.panel_theme_level_pre_tv)");
        this.i = (YYTextView) r7;
        View r8 = findViewById(R.id.panel_theme_level_target_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.panel_theme_level_target_tv)");
        this.j = (YYTextView) r8;
        View r9 = findViewById(R.id.panel_theme_level_val_percent);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.panel_theme_level_val_percent)");
        ProgressBar r10 = (ProgressBar) r9;
        this.k = r10;
        View r0 = findViewById(R.id.panel_theme_level_name_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.panel_theme_level_name_tv)");
        this.h = (YYTextView) r0;
        View r1 = findViewById(R.id.panel_theme_cur_level_text);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.panel_theme_cur_level_text)");
        this.l = (YYTextView) r1;
        View r2 = findViewById(R.id.panel_theme_cur_level_config);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.panel_theme_cur_level_config)");
        this.m = (YYTextView) r2;
        View r11 = findViewById(R.id.panel_theme_cur_level_text_bg);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.panel_theme_cur_level_text_bg)");
        this.n = (YYImageView) r11;
        r10.setMax(100);
    }

    private final void setFullMargin(boolean r4) {
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
    L6:
        if (r1 == null) goto L22;
        if (r4 == false) goto L9;
        float r2 = 254.0f;
    L10:
        this.r = w0.d(r2);
        int r3 = a1.f().m();
        if (r4 == false) goto L13;
        float r5 = 40.0f;
    L14:
        this.q = r3 - w0.d(r5);
        if (r4 == false) goto L17;
        float r6 = 20.0f;
    L18:
        r1.setMarginStart(w0.d(r6));
        r1.setMarginEnd(w0.d(r6));
        ((ViewGroup.MarginLayoutParams) r1).height = this.r;
        this.f.setLayoutParams(r1);
        ViewGroup.LayoutParams r7 = this.d.getLayoutParams();
        if (r7 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r7, "layoutParams");
        r7.height = this.r;
        r7.width = this.q;
        this.d.setLayoutParams(r7);
        return;
    L23:
        return;
    L17:
        r6 = 35.0f;
        goto L18
    L13:
        r5 = 70.0f;
        goto L14
    L9:
        r2 = 230.0f;
        goto L10
    L22:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void destroy() {
        this.p = true;
        this.d.I();
        this.d.setImageDrawable(null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(@NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        if (this.p == false) goto L6;
        m.d("ThemeLevelTab", "bindConfig return", new Object[0]);
        return;
    L6:
        this.g.setText(x0.l(R.string.chat_room_theme_upgraded_level, new Object[]{Integer.valueOf(r7)}));
        this.j.setText(String.valueOf(r8));
        if (p1.k(this.o, r6) == false) goto L9;
        return;
    L9:
        this.o = r6;
        if (TextUtils.isEmpty(r6) == false) goto L12;
        return;
    L12:
        if (o.n(r6) == false) goto L14;
        g.C(this.d, r6, w0.k(this.q), w0.k(this.r));
        return;
    L14:
        i.m(this.d, r6, true);
    }

    public final void s3(int r4, int r5, boolean r6, long r7) {
        if (this.p == false) goto L6;
        m.d("ThemeLevelTab", "bindUserData return", new Object[0]);
        return;
    L6:
        this.i.setText(String.valueOf(r4));
        if (r5 <= 0) goto L9;
        int r8 = (int) ((r4 / r5) * 100);
    L11:
        if (r8 >= 2) goto L13;
        r8 = 2;
    L13:
        this.k.setProgress(r8);
        k.E(this.h);
        this.m.setText(x0.l(R.string.chat_room_theme_upgraded_time, new Object[]{Long.valueOf(r7)}));
        YYTextView r9 = this.g;
        if (r6 == false) goto L16;
        k.Y(r9);
        k.Y(this.k);
        k.Y(this.i);
        k.Y(this.j);
        k.Y(this.l);
        k.Y(this.m);
        k.Y(this.n);
        this.g.setBackgroundResource(R.drawable.icon_theme_cur_level_top_name_grap);
    L17:
        setFullMargin(!r6);
        return;
    L16:
        k.E(r9);
        k.E(this.k);
        k.E(this.i);
        k.E(this.j);
        k.E(this.l);
        k.E(this.m);
        k.E(this.n);
        goto L17
    L9:
        r8 = 0;
        goto L11
    }

    public final void t3(int r4, int r5, long r6) {
        if (this.p == false) goto L6;
        m.d("ThemeLevelTab", "hideProgressView return", new Object[0]);
        return;
    L6:
        k.E(this.k);
        k.E(this.i);
        k.E(this.j);
        k.Y(this.h);
        if (r5 <= r4) goto L9;
        YYTextView r7 = this.h;
        String r8 = x0.k(R.string.chat_room_theme_level_enable);
    L10:
        r7.setText(r8);
        this.g.setBackgroundResource(R.drawable.icon_theme_level_top_name_grap);
        return;
    L9:
        r7 = this.h;
        r8 = x0.l(R.string.chat_room_theme_level_unable, new Object[]{Long.valueOf(r6), Integer.valueOf(r5)});
        goto L10
    }
}
