package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.content.Context;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.party3d.databinding.x;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MicGuideView extends YYRelativeLayout {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final i c;

    @NotNull
    private final x d;

    public MicGuideView(@NotNull String r7, @NotNull String r8, @NotNull Context r9, @NotNull i r10) {
        Intrinsics.checkNotNullParameter(r7, "mCid");
        Intrinsics.checkNotNullParameter(r8, "mPluginId");
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "mListener");
        super(r9);
        this.a = r7;
        this.b = r8;
        this.c = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        x r13 = x.c(r12, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, ViewMicGuideBinding::inflate)");
        this.d = r13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "seat_up_expose").p("room_id", this.a).p("game_id", this.b));
        d1.u("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), true);
        k.k(r13.c, 0, new AnonymousClass1(this), 1, null);
        DyResLoader r14 = DyResLoader.a;
        YYSvgaImageView r15 = r13.d;
        if (e0.i() == false) goto L10;
        com.yy.hiyo.dyres.inner.d r16 = com.duowan.hiyo.dress.base.a.e;
    L11:
        Intrinsics.checkNotNullExpressionValue(r16, "if (LanguageUtils.isRtl(…inger_right\n            }");
        r14.m(r15, r16, true);
        return;
    L10:
        r16 = com.duowan.hiyo.dress.base.a.f;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r17 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r13 = x.c(r17, this, true);
        goto L7
    }

    public static final /* synthetic */ String S(MicGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ i T(MicGuideView r0) {
        return r0.c;
    }

    public static final /* synthetic */ String U(MicGuideView r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
