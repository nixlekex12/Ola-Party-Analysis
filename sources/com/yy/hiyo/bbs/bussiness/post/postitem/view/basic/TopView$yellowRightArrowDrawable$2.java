package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TopView$yellowRightArrowDrawable$2 extends Lambda implements Function0<Drawable> {
    public static final TopView$yellowRightArrowDrawable$2 INSTANCE = null;

    static {
        INSTANCE = new TopView$yellowRightArrowDrawable$2();
    }

    TopView$yellowRightArrowDrawable$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Drawable invoke() {
        Drawable r0 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.icon_bbs_jiantou));
        r0.mutate();
        r0.setBounds(0, w0.d(0.8f), w0.d(7.0f), w0.d(7.8f));
        androidx.core.graphics.drawable.a.n(r0, com.yy.base.utils.i.e("#FFBC09"));
        Intrinsics.checkNotNullExpressionValue(r0, "wrap(ResourceUtils.getDr…\"#FFBC09\"))\n            }");
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Drawable invoke() {
        return invoke();
    }
}
