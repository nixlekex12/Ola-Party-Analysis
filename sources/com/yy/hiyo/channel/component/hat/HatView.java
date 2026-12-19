package com.yy.hiyo.channel.component.hat;

import android.content.Context;
import android.util.AttributeSet;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.component.hat.data.UserHatData;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class HatView extends YYSvgaImageView {

    @NotNull
    public static final a K = null;

    @NotNull
    private final j H;

    @Nullable
    private UserHatData I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f936J;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ HatView b;

        b(String r1, HatView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l(com.yy.appbase.extensions.b.a(this), "onFailed url " + this.a, new Object[0]);
            this.b.setImageDrawable(null);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            if (r4 == null) goto L5;
            this.b.setImageDrawable(new h(r4, r0));
        L5:
            this.b.A();
        }
    }

    static {
        K = new a(null);
    }

    public HatView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.H = k.b(new HatView$mBinder$2(this));
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.H.getValue();
    }

    public final void W(long r4) {
        if (this.I == null) goto L6;
        getMBinder().a();
    L6:
        if (r4 == this.f936J) goto L8;
        setImageDrawable(null);
    L8:
        this.f936J = r4;
        if (r4 > 0) goto L11;
        return;
    L11:
        this.I = ((c) ServiceManagerProxy.getService(c.class)).Fk(r4);
        getMBinder().d(this.I);
    }

    public final void X() {
        getMBinder().a();
    }

    @Override // com.yy.framework.core.ui.svga.YYSvgaImageView, com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        X();
    }

    @KvoMethodAnnotation(name = "kvo_config", sourceClass = UserHatData.class)
    public final void onHatChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.hiyo.channel.component.hat.data.a r3 = (com.yy.hiyo.channel.component.hat.data.a) r2.o();
        if (r3 != null) goto L5;
        setImageDrawable(null);
        return;
    L5:
        if (r3.b().length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        String r4 = r3.b();
    L11:
        i.l(this, r4, new b(r4, this));
        return;
    L10:
        r4 = r3.c();
        goto L11
    L7:
        r0 = false;
        goto L8
    }
}
