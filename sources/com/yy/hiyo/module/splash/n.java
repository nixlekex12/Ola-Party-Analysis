package com.yy.hiyo.module.splash;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.splash.UserSplashConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n extends YYRelativeLayout {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final float l;
    private final int m;
    private final int n;

    @NotNull
    private final com.yy.hiyo.main.databinding.c o;

    public n(@NotNull Context r9, @NotNull UserSplashConfig r10, @NotNull Bitmap r11, float r12) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "splashData");
        Intrinsics.checkNotNullParameter(r11, "bitmap");
        super(r9);
        double r2 = r12;
        this.a = (int) (0.394d * r2);
        this.b = (int) (((double) w0.i()) * 0.212d);
        this.c = (int) (0.454d * r2);
        this.d = (int) (((double) w0.i()) * 0.187d);
        int r13 = (int) (0.039d * r2);
        this.f = r13;
        this.g = (int) (((double) w0.i()) * 0.237d);
        this.h = (int) (((double) w0.i()) * 0.251d);
        this.i = (int) (0.025d * r2);
        this.j = (int) (r2 * 0.022d);
        this.k = (int) (((double) w0.i()) * 0.037d);
        this.l = w0.i() * 0.024074074f;
        this.m = (int) (((double) w0.i()) * 0.069d);
        this.n = r13 / 2;
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        LayoutInflater r3 = LayoutInflater.from(r14);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.main.databinding.c r15 = com.yy.hiyo.main.databinding.c.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(this, Vie…lashRankBinding::inflate)");
        this.o = r15;
        ViewGroup.LayoutParams r0 = r15.b.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.topMargin = this.a;
        int r4 = this.b;
        r1.width = r4;
        r1.height = r4;
        r15.b.setLayoutParams(r1);
        r15.b.setBorderRadius(this.b / 2);
        ViewGroup.LayoutParams r5 = r15.c.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) r5;
        r6.topMargin = this.i;
        r6.height = this.f;
        r6.width = this.g;
        r15.c.setLayoutParams(r6);
        r15.c.setBackground(S());
        r15.c.setTextSize(0, this.l);
        ViewGroup.LayoutParams r7 = r15.g.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r8 = (RelativeLayout.LayoutParams) r7;
        r8.topMargin = this.c;
        r8.setMarginStart(this.m);
        int r16 = this.d;
        r8.width = r16;
        r8.height = r16;
        r15.g.setLayoutParams(r8);
        r15.g.setBorderRadius(this.d / 2);
        ViewGroup.LayoutParams r17 = r15.h.getLayoutParams();
        Intrinsics.f(r17, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r18 = (RelativeLayout.LayoutParams) r17;
        r18.topMargin = this.j;
        r18.setMarginStart(this.k);
        r18.height = this.f;
        r18.width = this.h;
        r15.h.setLayoutParams(r18);
        r15.h.setBackground(S());
        r15.h.setTextSize(0, this.l);
        ViewGroup.LayoutParams r19 = r15.d.getLayoutParams();
        Intrinsics.f(r19, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r20 = (RelativeLayout.LayoutParams) r19;
        r20.topMargin = this.c;
        r20.setMarginEnd(this.m);
        int r21 = this.d;
        r20.width = r21;
        r20.height = r21;
        r15.d.setLayoutParams(r20);
        r15.d.setBorderRadius(this.d / 2);
        ViewGroup.LayoutParams r22 = r15.f.getLayoutParams();
        Intrinsics.f(r22, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r23 = (RelativeLayout.LayoutParams) r22;
        r23.topMargin = this.j;
        r23.setMarginEnd(this.k);
        r23.height = this.f;
        r23.width = this.h;
        r15.f.setLayoutParams(r23);
        r15.f.setBackground(S());
        r15.f.setTextSize(0, this.l);
        setBackground(new BitmapDrawable(getResources(), r11));
        YYTextView r110 = r15.c;
        String r24 = r10.rank_info.users.get(0).nick_name;
        String r25 = "";
        if (r24 != null) goto L11;
        r24 = "";
    L11:
        r110.setText(r24);
        YYTextView r111 = r15.h;
        String r26 = r10.rank_info.users.get(1).nick_name;
        if (r26 != null) goto L15;
        r26 = "";
    L15:
        r111.setText(r26);
        YYTextView r112 = r15.f;
        String r27 = r10.rank_info.users.get(2).nick_name;
        if (r27 == null) goto L18;
        r25 = r27;
    L18:
        r112.setText(r25);
        RoundImageView r113 = r15.b;
        ResPersistUtils.Dir r28 = ResPersistUtils.Dir.SPLASH;
        r113.setImageBitmap(BitmapFactory.decodeFile(ResPersistUtils.f(r28, r10.rank_info.users.get(0).image)));
        r15.g.setImageBitmap(BitmapFactory.decodeFile(ResPersistUtils.f(r28, r10.rank_info.users.get(1).image)));
        r15.d.setImageBitmap(BitmapFactory.decodeFile(ResPersistUtils.f(r28, r10.rank_info.users.get(2).image)));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r14, e);
        LayoutInflater r29 = LayoutInflater.from(r14);
        Intrinsics.checkNotNullExpressionValue(r29, "from(context)");
        r15 = com.yy.hiyo.main.databinding.c.c(r29, this, true);
        goto L7
    }

    private final ShapeDrawable S() {
        int r1 = this.n;
        ShapeDrawable r0 = new ShapeDrawable(new RoundRectShape(new float[]{r1, r1, r1, r1, r1, r1, r1, r1}, null, null));
        r0.getPaint().setColor(838860799);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
