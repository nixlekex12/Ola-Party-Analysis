package com.yy.hiyo.channel.plugins.party3d.action;

import android.content.Context;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.party3d.databinding.z;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ActionGuideView extends YYRelativeLayout {

    @NotNull
    private final b a;

    @NotNull
    private final z b;

    public ActionGuideView(@NotNull Context r14, @NotNull b r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "mListener");
        super(r14);
        this.a = r15;
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r1 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z r17 = z.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(this, Vie…ionGuideBinding::inflate)");
        this.b = r17;
        d1.u("key_ktv_action_guide" + com.yy.appbase.account.b.n(), true);
        k.k(r17.c, 0, new AnonymousClass1(this), 1, null);
        k.k(r17.f, 0, new AnonymousClass2(this), 1, null);
        k.k(r17.b(), 0, new AnonymousClass3(this), 1, null);
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r18 = r17.d;
        if (e0.i() == false) goto L10;
        d r2 = com.duowan.hiyo.dress.base.a.e;
    L11:
        Intrinsics.checkNotNullExpressionValue(r2, "if (LanguageUtils.isRtl(…inger_right\n            }");
        r0.m(r18, r2, true);
        return;
    L10:
        r2 = com.duowan.hiyo.dress.base.a.f;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r19 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r17 = z.c(r19, this, true);
        goto L7
    }

    public static final /* synthetic */ b S(ActionGuideView r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
