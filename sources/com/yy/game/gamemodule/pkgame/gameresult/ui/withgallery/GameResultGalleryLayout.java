package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameResultGalleryLayout extends YYConstraintLayout {

    @NotNull
    private final com.yy.game.databinding.e d;

    @NotNull
    private final com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a f;

    public GameResultGalleryLayout(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.e r8 = com.yy.game.databinding.e.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Gam…ryLayoutBinding::inflate)");
        this.d = r8;
        com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a r9 = new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a();
        this.f = r9;
        if (isInEditMode() == true) goto L10;
        FontUtils.d(r8.f, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r8.i, FontUtils.b(FontUtils.FontType.HagoTitle));
        int r0 = (w0.i() * 290) / 360;
        r8.k.getLayoutParams().width = r0;
        r8.k.getLayoutParams().height = (r0 * 27) / 29;
    L10:
        r8.k.addOnPageChangeListener(new a(this));
        r8.k.setAdapter(r9);
        DyResLoader r10 = DyResLoader.a;
        YYSvgaImageView r11 = r8.d;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.y;
        Intrinsics.checkNotNullExpressionValue(r1, "game_result_icon_palm");
        r10.k(r11, r1, new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r12 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r8 = com.yy.game.databinding.e.b(r12, this);
        goto L7
    }

    public GameResultGalleryLayout(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.e r8 = com.yy.game.databinding.e.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Gam…ryLayoutBinding::inflate)");
        this.d = r8;
        com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a r9 = new com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a();
        this.f = r9;
        if (isInEditMode() == true) goto L10;
        FontUtils.d(r8.f, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r8.i, FontUtils.b(FontUtils.FontType.HagoTitle));
        int r10 = (w0.i() * 290) / 360;
        r8.k.getLayoutParams().width = r10;
        r8.k.getLayoutParams().height = (r10 * 27) / 29;
    L10:
        r8.k.addOnPageChangeListener(new a(this));
        r8.k.setAdapter(r9);
        DyResLoader r11 = DyResLoader.a;
        YYSvgaImageView r12 = r8.d;
        com.yy.hiyo.dyres.inner.d r13 = com.yy.game.a.y;
        Intrinsics.checkNotNullExpressionValue(r13, "game_result_icon_palm");
        r11.k(r12, r13, new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r14 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r8 = com.yy.game.databinding.e.b(r14, this);
        goto L7
    }

    public static final /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter.a r3(GameResultGalleryLayout r0) {
        return r0.f;
    }

    private final void setGalleryData(ArrayList<String> r4) {
        this.f.b(r4);
        if (r4.size() > 1) goto L5;
        YYTextView r5 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mTvGalleryIndex");
        k.E(r5);
        return;
    L5:
        YYTextView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvGalleryIndex");
        k.Y(r0);
        this.d.g.setText("1/" + r4.size());
    }

    @NotNull
    public final com.yy.game.databinding.e getBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean s3() {
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvHelloTips");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setBtnSayHelloClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.c.setOnClickListener(r2);
    }

    public final void setUserInfo(@NotNull UserInfoKS r5) {
        Intrinsics.checkNotNullParameter(r5, "otherinfo");
        this.d.j.setText(r5.nick);
        this.d.f.setText(String.valueOf(m.e(r5.birthday)));
        int r0 = CommonExtensionsKt.d(12).intValue();
        int r1 = r5.sex;
        if (r1 != UserInfoKS.FEMALE) goto L7;
        int r2 = R.drawable.game_result_female_icon;
    L5:
        Drawable r3 = x0.e(r2);
    L10:
        boolean r4 = false;
        if (r3 == null) goto L13;
        r3.setBounds(0, 0, r0, r0);
    L13:
        this.d.f.setCompoundDrawablesRelative(r3, null, null, null);
        ArrayList<String> r6 = new ArrayList();
        String r7 = r5.avatar;
        if (r7 != null) goto L16;
    L21:
        boolean r8 = false;
    L22:
        if (r8 == false) goto L24;
        r6.add(r5.avatar);
    L24:
        List<String> r9 = r5.album;
        if (r9 != null) goto L27;
    L29:
        if (r4 == false) goto L34;
        List<String> r10 = r5.album;
        if (r10 != null) goto L33;
        r10 = r.m();
    L33:
        r6.addAll(r10);
    L34:
        setGalleryData(r6);
        return;
    L27:
        if ((!r9.isEmpty()) != true) goto L29;
        r4 = true;
        goto L29
    L16:
        if (r7.length() <= 0) goto L18;
        boolean r11 = true;
    L19:
        if (r11 != true) goto L21;
        r8 = true;
        goto L22
    L18:
        r11 = false;
        goto L19
    L7:
        if (r1 != UserInfoKS.MALE) goto L9;
        r2 = R.drawable.game_result_male_icon;
        goto L5
    L9:
        r3 = null;
        goto L10
    }
}
