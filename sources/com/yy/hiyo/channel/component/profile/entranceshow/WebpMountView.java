package com.yy.hiyo.channel.component.profile.entranceshow;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.component.profile.entranceshow.data.EntranceShowConfigBean;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.inshow.InShowResourceUrl;
import net.ihago.money.api.inshow.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class WebpMountView extends YYConstraintLayout {

    @Nullable
    private Function0<Unit> d;

    @SourceDebugExtension
    public static final class a extends androidx.vectordrawable.graphics.drawable.b {
        final /* synthetic */ VideoFlashView a;
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a b;
        final /* synthetic */ EntranceShowConfigBean c;
        final /* synthetic */ WebpMountView d;

        a(VideoFlashView r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, EntranceShowConfigBean r3, WebpMountView r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(WebpMountView r0) {
            b(r0);
        }

        private static final void b(WebpMountView r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getParent() != null) goto L5;
        L13:
            Function0<Unit> r3 = r2.getOnFinished();
            if (r3 == null) goto L19;
            r3.invoke();
            return;
        L19:
            return;
        L5:
            if ((r2.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void onAnimationEnd(@Nullable Drawable r2) {
            super.onAnimationEnd(r2);
            this.a.gc();
            final WebpMountView r3 = this.d;
            r3.post(new a0(r3));
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void onAnimationStart(@Nullable Drawable r3) {
            super.onAnimationStart(r3);
            this.a.lc(this.b, this.c.a());
            this.a.startAnim();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public WebpMountView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public WebpMountView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        View.inflate(r2, R.layout.entrance_show_big_mount, this);
    }

    public /* synthetic */ WebpMountView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void s3(com.yy.hiyo.channel.component.profile.entranceshow.data.a r6, EntranceShowConfigBean r7, String r8) {
        VideoFlashView r0 = (VideoFlashView) findViewById(R.id.userInfoView);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        WebPImageView r1 = new WebPImageView(r2, null, 2, null);
        r1.setLoopCount(1);
        r1.setAutoStart(true);
        r1.setAnimationCallback(new a(r0, r6, r7, this));
        ((ViewGroup) findViewById(R.id.animateContainer)).addView(r1, -1, -1);
        if (kotlin.text.h.U(r8, "?", false, 2, null) == false) goto L5;
        StringBuilder r9 = new StringBuilder();
        r9.append(r8);
        String r10 = "&anim=1";
    L6:
        r9.append(r10);
        com.yy.weight.extensions.k.s(r1, r9.toString());
        return;
    L5:
        r9 = new StringBuilder();
        r9.append(r8);
        r10 = "?anim=1";
        goto L6
    }

    @Nullable
    public final Function0<Unit> getOnFinished() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(@NotNull com.yy.hiyo.channel.component.profile.entranceshow.data.a r3, @NotNull EntranceShowConfigBean r4) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        Intrinsics.checkNotNullParameter(r4, "bean");
        InShowResourceUrl r0 = r4.c().get(ResourceType.ResourceTypeWebp.getValue());
        if (r0 == null) goto L5;
        String r1 = r0.url;
        Intrinsics.checkNotNullExpressionValue(r1, "resourceUrl.url");
        s3(r3, r4, r1);
        return;
    L5:
        Function0<Unit> r5 = this.d;
        if (r5 == null) goto L10;
        r5.invoke();
        return;
    }

    public final void setOnFinished(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }
}
