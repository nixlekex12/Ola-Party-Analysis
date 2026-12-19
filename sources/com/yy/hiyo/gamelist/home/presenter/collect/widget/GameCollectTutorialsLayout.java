package com.yy.hiyo.gamelist.home.presenter.collect.widget;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameCollectTutorialsLayout extends YYConstraintLayout {

    @NotNull
    private static final a j = null;

    @Nullable
    private YYSvgaImageView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @NotNull
    private final SVGADynamicEntity h;

    @Nullable
    private String i;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public GameCollectTutorialsLayout(@NotNull Context r11, @Nullable AttributeSet r12) {
        Intrinsics.checkNotNullParameter(r11, "context");
        super(r11, r12);
        this.h = new SVGADynamicEntity();
        View.inflate(getContext(), R.layout.game_list_collect_tutorials_layout, this);
        this.d = (YYSvgaImageView) findViewById(R.id.svga_tutorials);
        this.f = (YYTextView) findViewById(R.id.tv_long_press_tips);
        this.g = (YYTextView) findViewById(R.id.tv_my_game_tips);
        int r13 = a1.f().j();
        int r14 = (r13 * 191) / LocationRequest.PRIORITY_LOW_POWER;
        YYSvgaImageView r0 = this.d;
        ConstraintLayout.LayoutParams r1 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L6:
        if (r2 == null) goto L9;
        r2.width = r13;
    L9:
        YYSvgaImageView r15 = this.d;
        if (r15 == null) goto L12;
        ViewGroup.LayoutParams r16 = r15.getLayoutParams();
    L13:
        if (r16 == null) goto L16;
        r16.height = r14;
    L16:
        int r17 = (r14 * 248) / 476;
        YYTextView r3 = this.f;
        if (r3 == null) goto L19;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
    L21:
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L23;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
    L24:
        if (r5 == null) goto L27;
        ((ViewGroup.MarginLayoutParams) r5).topMargin = r17;
    L27:
        int r18 = (r14 * 240) / 476;
        YYTextView r19 = this.g;
        if (r19 == null) goto L30;
        ViewGroup.LayoutParams r110 = r19.getLayoutParams();
    L32:
        if ((r110 instanceof ConstraintLayout.LayoutParams) == false) goto L34;
        r1 = (ConstraintLayout.LayoutParams) r110;
    L34:
        if (r1 == null) goto L37;
        ((ViewGroup.MarginLayoutParams) r1).topMargin = r18;
    L37:
        String r6 = x0.k(R.string.game_list_collect_tutorials_my_game);
        Intrinsics.checkNotNullExpressionValue(r6, "myGameText");
        v3(this, r6, 34.0f, -13421773, "MyGames", null, null, 0, 112, null);
        String r7 = x0.k(R.string.game_list_collect_tutorials_invite);
        Intrinsics.checkNotNullExpressionValue(r7, "menuInviteText");
        v3(this, r7, 17.0f, -13421773, "Invite", null, null, 0, 112, null);
        String r8 = x0.k(R.string.game_list_collect_tutorials_add_to_favorite);
        Intrinsics.checkNotNullExpressionValue(r8, "menuAddToFavText");
        v3(this, r8, 17.0f, -13421773, "addtofav", null, null, 0, 112, null);
        YYSvgaImageView r111 = this.d;
        if (r111 == null) goto L41;
        r111.setLoops(1);
    L41:
        YYSvgaImageView r112 = this.d;
        if (r112 == null) goto L46;
        r112.setCallback(new com.yy.hiyo.gamelist.home.presenter.collect.widget.a(this));
        return;
    L46:
        return;
    L30:
        r110 = null;
        goto L32
    L23:
        r5 = null;
        goto L24
    L19:
        r4 = null;
        goto L21
    L12:
        r16 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public GameCollectTutorialsLayout(@NotNull Context r11, @Nullable AttributeSet r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "context");
        super(r11, r12, r13);
        this.h = new SVGADynamicEntity();
        View.inflate(getContext(), R.layout.game_list_collect_tutorials_layout, this);
        this.d = (YYSvgaImageView) findViewById(R.id.svga_tutorials);
        this.f = (YYTextView) findViewById(R.id.tv_long_press_tips);
        this.g = (YYTextView) findViewById(R.id.tv_my_game_tips);
        int r14 = a1.f().j();
        int r15 = (r14 * 191) / LocationRequest.PRIORITY_LOW_POWER;
        YYSvgaImageView r16 = this.d;
        ConstraintLayout.LayoutParams r0 = null;
        if (r16 == null) goto L5;
        ViewGroup.LayoutParams r17 = r16.getLayoutParams();
    L6:
        if (r17 == null) goto L9;
        r17.width = r14;
    L9:
        YYSvgaImageView r18 = this.d;
        if (r18 == null) goto L12;
        ViewGroup.LayoutParams r19 = r18.getLayoutParams();
    L13:
        if (r19 == null) goto L16;
        r19.height = r15;
    L16:
        int r110 = (r15 * 248) / 476;
        YYTextView r111 = this.f;
        if (r111 == null) goto L19;
        ViewGroup.LayoutParams r112 = r111.getLayoutParams();
    L21:
        if ((r112 instanceof ConstraintLayout.LayoutParams) == false) goto L23;
        ConstraintLayout.LayoutParams r113 = (ConstraintLayout.LayoutParams) r112;
    L24:
        if (r113 == null) goto L27;
        ((ViewGroup.MarginLayoutParams) r113).topMargin = r110;
    L27:
        int r114 = (r15 * 240) / 476;
        YYTextView r115 = this.g;
        if (r115 == null) goto L30;
        ViewGroup.LayoutParams r116 = r115.getLayoutParams();
    L32:
        if ((r116 instanceof ConstraintLayout.LayoutParams) == false) goto L34;
        r0 = (ConstraintLayout.LayoutParams) r116;
    L34:
        if (r0 == null) goto L37;
        ((ViewGroup.MarginLayoutParams) r0).topMargin = r114;
    L37:
        String r1 = x0.k(R.string.game_list_collect_tutorials_my_game);
        Intrinsics.checkNotNullExpressionValue(r1, "myGameText");
        v3(this, r1, 34.0f, -13421773, "MyGames", null, null, 0, 112, null);
        String r2 = x0.k(R.string.game_list_collect_tutorials_invite);
        Intrinsics.checkNotNullExpressionValue(r2, "menuInviteText");
        v3(this, r2, 17.0f, -13421773, "Invite", null, null, 0, 112, null);
        String r3 = x0.k(R.string.game_list_collect_tutorials_add_to_favorite);
        Intrinsics.checkNotNullExpressionValue(r3, "menuAddToFavText");
        v3(this, r3, 17.0f, -13421773, "addtofav", null, null, 0, 112, null);
        YYSvgaImageView r117 = this.d;
        if (r117 == null) goto L41;
        r117.setLoops(1);
    L41:
        YYSvgaImageView r118 = this.d;
        if (r118 == null) goto L46;
        r118.setCallback(new com.yy.hiyo.gamelist.home.presenter.collect.widget.a(this));
        return;
    L46:
        return;
    L30:
        r116 = null;
        goto L32
    L23:
        r113 = null;
        goto L24
    L19:
        r112 = null;
        goto L21
    L12:
        r19 = null;
        goto L13
    L5:
        r17 = null;
        goto L6
    }

    public static final /* synthetic */ String r3(GameCollectTutorialsLayout r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYTextView s3(GameCollectTutorialsLayout r0) {
        return r0.f;
    }

    public static final /* synthetic */ YYTextView t3(GameCollectTutorialsLayout r0) {
        return r0.g;
    }

    private final void u3(String r15, float r16, @ColorInt int r17, String r18, Layout.Alignment r19, TextUtils.TruncateAt r20, int r21) {
        TextPaint r4 = new TextPaint();
        r4.setTextSize(r16);
        r4.setColor(r17);
        if (Build.VERSION.SDK_INT < 23) goto L5;
        StaticLayout r0 = d1.a(com.google.android.material.internal.a.a(v0.a(c1.a(u0.a(r15, 0, r15.length(), r4, r21), 1), r19), r20));
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, "if (Build.VERSION.SDK_IN…llipsizedWidth)\n        }");
        this.h.q(r0, r18);
        return;
    L5:
        r0 = new StaticLayout(r15, 0, r15.length(), r4, 0, r19, 1.0f, 0.0f, true, r20, r21);
        goto L6
    }

    static /* synthetic */ void v3(GameCollectTutorialsLayout r9, String r10, float r11, int r12, String r13, Layout.Alignment r14, TextUtils.TruncateAt r15, int r16, int r17, Object r18) {
        if ((r17 & 16) == 0) goto L5;
        Layout.Alignment r6 = Layout.Alignment.ALIGN_NORMAL;
    L7:
        if ((r17 & 32) == 0) goto L9;
        TextUtils.TruncateAt r7 = null;
    L11:
        if ((r17 & 64) == 0) goto L13;
        int r8 = 0;
    L14:
        r9.u3(r10, r11, r12, r13, r6, r7, r8);
        return;
    L13:
        r8 = r16;
        goto L14
    L9:
        r7 = r15;
        goto L11
    L5:
        r6 = r14;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
