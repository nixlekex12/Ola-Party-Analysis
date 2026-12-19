package com.yy.im.chatim.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewStub;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.im.chatim.IMContext;
import com.yy.im.databinding.f0;
import com.yy.im.module.room.post.PostQuoteView;
import com.yy.im.module.room.refactor.viewmodel.IMPostVM;
import com.yy.im.module.room.refactor.viewmodel.ImGiftVM;
import com.yy.im.module.room.widget.ChatBottomEmotionGuideLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends YYFrameLayout {

    @NotNull
    private final f0 a;

    public f(@NotNull IMContext r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7.getContext());
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        f0 r0 = f0.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…mRoomNewBinding::inflate)");
        this.a = r0;
        r7.G().kf(r0.m);
        r7.J().bf(r0.q);
        r7.D().nf(r0.s);
        r7.X().ef(r0.r);
        r7.y().mf(r0.n);
        r7.n().df(r0.u);
        r7.p().Df((ViewStub) r0.b().findViewById(R.id.mGameIconGuide));
        IMPostVM r1 = r7.T();
        ChatBottomEmotionGuideLayout r4 = r0.v;
        PostQuoteView r5 = r0.w;
        YYImageView r6 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.btnHiGuide");
        r1.qf(r4, r5, r6);
        r7.t().wf(r0.t);
        r7.Y().pf(r0.g);
        ImGiftVM r8 = r7.v();
        YYFrameLayout r9 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.giftLayer");
        YYConstraintLayout r10 = r0.j;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.giftSmallEffectLayer");
        YYFrameLayout r11 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.giftBigEffectLayer");
        r8.zf(r9, r10, r11);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r12 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r0 = f0.c(r12, this, true);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
