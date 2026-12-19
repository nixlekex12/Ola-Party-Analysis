package com.yy.hiyo.module.guide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ba;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class UserGuidePageItem extends YYRelativeLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final YYTextView a;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final YYTextView g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public UserGuidePageItem(@Nullable Context r3) {
        super(r3);
        View.inflate(getContext(), R.layout.view_user_guide_item, this);
        View r4 = findViewById(R.id.vugi_toptitle);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.vugi_toptitle)");
        YYTextView r5 = (YYTextView) r4;
        this.a = r5;
        View r0 = findViewById(R.id.vugi_topsubtitle);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.vugi_topsubtitle)");
        this.b = (YYTextView) r0;
        View r1 = findViewById(R.id.vugi_bg);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.vugi_bg)");
        this.c = (RecycleImageView) r1;
        View r2 = findViewById(R.id.vugi_foreground);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.vugi_foreground)");
        this.d = (RecycleImageView) r2;
        View r6 = findViewById(R.id.vugi_middle_foreground);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.vugi_middle_foreground)");
        this.f = (RecycleImageView) r6;
        View r7 = findViewById(R.id.vugi_play);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.vugi_play)");
        YYTextView r8 = (YYTextView) r7;
        this.g = r8;
        TextPaint r9 = r5.getPaint();
        r9.setStrokeWidth(3.0f);
        r9.setStyle(Paint.Style.FILL_AND_STROKE);
        r8.setOnClickListener(new h());
    }

    public UserGuidePageItem(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        View.inflate(getContext(), R.layout.view_user_guide_item, this);
        View r4 = findViewById(R.id.vugi_toptitle);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.vugi_toptitle)");
        YYTextView r5 = (YYTextView) r4;
        this.a = r5;
        View r6 = findViewById(R.id.vugi_topsubtitle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.vugi_topsubtitle)");
        this.b = (YYTextView) r6;
        View r7 = findViewById(R.id.vugi_bg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.vugi_bg)");
        this.c = (RecycleImageView) r7;
        View r8 = findViewById(R.id.vugi_foreground);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.vugi_foreground)");
        this.d = (RecycleImageView) r8;
        View r9 = findViewById(R.id.vugi_middle_foreground);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.vugi_middle_foreground)");
        this.f = (RecycleImageView) r9;
        View r10 = findViewById(R.id.vugi_play);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.vugi_play)");
        YYTextView r11 = (YYTextView) r10;
        this.g = r11;
        TextPaint r12 = r5.getPaint();
        r12.setStrokeWidth(3.0f);
        r12.setStyle(Paint.Style.FILL_AND_STROKE);
        r11.setOnClickListener(new h());
    }

    public UserGuidePageItem(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View.inflate(getContext(), R.layout.view_user_guide_item, this);
        View r4 = findViewById(R.id.vugi_toptitle);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.vugi_toptitle)");
        YYTextView r5 = (YYTextView) r4;
        this.a = r5;
        View r6 = findViewById(R.id.vugi_topsubtitle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.vugi_topsubtitle)");
        this.b = (YYTextView) r6;
        View r7 = findViewById(R.id.vugi_bg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.vugi_bg)");
        this.c = (RecycleImageView) r7;
        View r8 = findViewById(R.id.vugi_foreground);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.vugi_foreground)");
        this.d = (RecycleImageView) r8;
        View r9 = findViewById(R.id.vugi_middle_foreground);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.vugi_middle_foreground)");
        this.f = (RecycleImageView) r9;
        View r10 = findViewById(R.id.vugi_play);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.vugi_play)");
        YYTextView r11 = (YYTextView) r10;
        this.g = r11;
        TextPaint r12 = r5.getPaint();
        r12.setStrokeWidth(3.0f);
        r12.setStyle(Paint.Style.FILL_AND_STROKE);
        r11.setOnClickListener(new h());
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r1) {
        v.r().a(com.yy.framework.core.d.CLOSE_USER_GUIDE_PAGE);
    }

    public final void U(@NotNull com.yy.appbase.service.userguide.b r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "imageInfo");
        this.c.setImageResource(r7.a());
        String r2 = "";
        if (r8 == false) goto L10;
        this.g.setVisibility(0);
        this.f.setVisibility(0);
        this.d.setVisibility(8);
        this.a.setText("");
        this.b.setText("");
        this.g.setTextColor(Color.parseColor(r7.d()));     // Catch: Exception -> L7
        float r3 = w0.d(5.0f);     // Catch: Exception -> L7
        ShapeDrawable r4 = new ShapeDrawable(new RoundRectShape(new float[]{r3, r3, r3, r3, r3, r3, r3, r3}, null, null));     // Catch: Exception -> L7
        r4.getPaint().setColor(Color.parseColor(r7.b()));     // Catch: Exception -> L7
        this.g.setBackground(r4);     // Catch: Exception -> L7
    L9:
        this.g.setText(r7.c());
        this.f.setImageResource(r7.e());
        ViewGroup.LayoutParams r10 = this.f.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r11 = (RelativeLayout.LayoutParams) r10;
        r11.topMargin = ((r9 - 843) / 2) - w0.d(80.0f);
        this.f.setLayoutParams(r11);
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePageItem", "update error: " + Log.getStackTraceString(e), new Object[0]);
        goto L9
    L10:
        this.g.setVisibility(8);
        this.f.setVisibility(8);
        this.d.setVisibility(0);
        this.a.setTextColor(Color.parseColor(r7.g()));     // Catch: Exception -> L13
        this.b.setTextColor(Color.parseColor(r7.f()));     // Catch: Exception -> L13
    L15:
        YYTextView r12 = this.a;
        String r13 = r7.i();
        if (r13 != null) goto L19;
        r13 = "";
    L19:
        r12.setText(r13);
        YYTextView r14 = this.b;
        String r15 = r7.h();
        if (r15 == null) goto L22;
        r2 = r15;
    L22:
        r14.setText(r2);
        this.d.setImageResource(r7.e());
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePageItem", "update error: " + Log.getStackTraceString(e), new Object[0]);
        goto L15
    }

    public final void V(@NotNull ba r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "imageInfo");
        this.c.setImageBitmap(BitmapFactory.decodeFile(r7.a()));
        String r2 = "";
        if (r8 == false) goto L10;
        this.g.setVisibility(0);
        this.f.setVisibility(0);
        this.d.setVisibility(8);
        this.a.setText("");
        this.b.setText("");
        this.g.setTextColor(Color.parseColor(r7.d()));     // Catch: Exception -> L7
        float r3 = w0.d(5.0f);     // Catch: Exception -> L7
        ShapeDrawable r4 = new ShapeDrawable(new RoundRectShape(new float[]{r3, r3, r3, r3, r3, r3, r3, r3}, null, null));     // Catch: Exception -> L7
        r4.getPaint().setColor(Color.parseColor(r7.b()));     // Catch: Exception -> L7
        this.g.setBackground(r4);     // Catch: Exception -> L7
    L9:
        this.g.setText(r7.c());
        Bitmap r10 = BitmapFactory.decodeFile(r7.e());
        this.f.setImageBitmap(r10);
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.topMargin = ((r9 - r10.getHeight()) / 2) - w0.d(80.0f);
        this.f.setLayoutParams(r1);
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePageItem", "update error: " + Log.getStackTraceString(e), new Object[0]);
        goto L9
    L10:
        this.g.setVisibility(8);
        this.f.setVisibility(8);
        this.d.setVisibility(0);
        this.a.setTextColor(Color.parseColor(r7.g()));     // Catch: Exception -> L13
        this.b.setTextColor(Color.parseColor(r7.f()));     // Catch: Exception -> L13
    L15:
        YYTextView r11 = this.a;
        String r12 = r7.i();
        if (r12 != null) goto L19;
        r12 = "";
    L19:
        r11.setText(r12);
        YYTextView r13 = this.b;
        String r14 = r7.h();
        if (r14 == null) goto L22;
        r2 = r14;
    L22:
        r13.setText(r2);
        this.d.setImageBitmap(BitmapFactory.decodeFile(r7.e()));
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePageItem", "update error: " + Log.getStackTraceString(e), new Object[0]);
        goto L15
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
