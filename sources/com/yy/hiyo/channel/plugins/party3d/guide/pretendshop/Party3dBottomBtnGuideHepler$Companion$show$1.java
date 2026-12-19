package com.yy.hiyo.channel.plugins.party3d.guide.pretendshop;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.popmanager.c;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.highlight.parameter.b;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class Party3dBottomBtnGuideHepler$Companion$show$1 extends Lambda implements Function0<b> {
    final /* synthetic */ Function0<Unit> $clickCB;
    final /* synthetic */ int $key;
    final /* synthetic */ Ref$ObjectRef<com.yy.hiyo.highlight.a> $mHighlightPro;
    final /* synthetic */ View $targetView;

    Party3dBottomBtnGuideHepler$Companion$show$1(View r1, int r2, Ref$ObjectRef<com.yy.hiyo.highlight.a> r3, Function0<Unit> r4) {
        this.$targetView = r1;
        this.$key = r2;
        this.$mHighlightPro = r3;
        this.$clickCB = r4;
        super(0);
    }

    public static /* synthetic */ void a(Ref$ObjectRef r0, Function0 r1, View r2) {
        invoke$lambda$1$lambda$0(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void invoke$lambda$1$lambda$0(Ref$ObjectRef r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$mHighlightPro");
        Intrinsics.checkNotNullParameter(r1, "$clickCB");
        com.yy.hiyo.highlight.a r3 = (com.yy.hiyo.highlight.a) r0.element;
        if (r3 == null) goto L5;
        r3.a();
    L5:
        r1.invoke();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final b invoke() {
        b.a r1 = new b.a().e(this.$targetView);
        LayoutInflater r2 = LayoutInflater.from(this.$targetView.getContext());
        if (this.$key != c.a.b()) goto L5;
        int r3 = R.layout.layout_party_3d_up_mic_guide_dialog;
    L6:
        View r4 = r2.inflate(r3, new FrameLayout(this.$targetView.getContext()), false);
        final Ref$ObjectRef<com.yy.hiyo.highlight.a> r5 = this.$mHighlightPro;
        final Function0<Unit> r6 = this.$clickCB;
        YYSvgaImageView r7 = (YYSvgaImageView) r4.findViewById(R.id.iv_guide);
        DyResLoader r8 = DyResLoader.a;
        if (e0.i() == false) goto L9;
        d r9 = com.duowan.hiyo.dress.base.a.e;
    L10:
        Intrinsics.checkNotNullExpressionValue(r9, "if (LanguageUtils.isRtl(…                        }");
        r8.m(r7, r9, true);
        ((YYImageView) r4.findViewById(R.id.iv_area)).setOnClickListener(new a(r5, r6));
        Intrinsics.checkNotNullExpressionValue(r4, "from(targetView.context)…                        }");
        b.a r10 = r1.h(r4).c(new com.yy.hiyo.highlight.shape.a(0.0f, 0.0f, 3, null));
        if (e0.i() == false) goto L13;
        com.yy.hiyo.highlight.parameter.c r11 = new com.yy.hiyo.highlight.parameter.c(0, 0, w0.d((float) (-8.0d)), w0.d((float) (-10.0d)), 3, null);
    L14:
        b.a r12 = r10.f(r11);
        if (e0.i() == false) goto L17;
        List<? extends com.yy.hiyo.highlight.parameter.a> r13 = r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.c.a, com.yy.hiyo.highlight.parameter.a.C1942a.a});
    L19:
        return r12.b(r13).a();
    L17:
        r13 = r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.f.a, com.yy.hiyo.highlight.parameter.a.C1942a.a});
        goto L19
    L13:
        r11 = new com.yy.hiyo.highlight.parameter.c(w0.d((float) (-8.0d)), 0, 0, w0.d((float) (-10.0d)), 6, null);
        goto L14
    L9:
        r9 = com.duowan.hiyo.dress.base.a.f;
        goto L10
    L5:
        r3 = R.layout.layout_party_3d_pretend_shop_guide_dialog;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ b invoke() {
        return invoke();
    }
}
