package com.yy.hiyo.channel.component.channellist.content.layout;

import android.view.animation.AccelerateDecelerateInterpolator;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.w0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class RecommendRoomContentLayout$scaleRecommendAdapter$2 extends Lambda implements Function0<com.yy.appbase.animation.c> {
    final /* synthetic */ c this$0;

    RecommendRoomContentLayout$scaleRecommendAdapter$2(c r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.appbase.animation.c invoke() {
        com.yy.appbase.animation.c r0 = new com.yy.appbase.animation.c(this.this$0.getAdapter());
        r0.y(w0.d(180.0f));
        r0.A(0.8f);
        r0.t(false);
        r0.setDuration(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        r0.x(false);
        r0.u(new AccelerateDecelerateInterpolator());
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.appbase.animation.c invoke() {
        return invoke();
    }
}
