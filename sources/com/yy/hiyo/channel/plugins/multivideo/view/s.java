package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.unifyconfig.config.v7;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.appbase.unifyconfig.config.z6;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class s extends YYRelativeLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private SVGAImageView a;

    @NotNull
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public s(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        super(r2);
        this.b = "";
        LayoutInflater.from(r2).inflate(R.layout.layout_light_effect_view, this);
        View r3 = findViewById(R.id.svgaBg);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.svgaBg)");
        this.a = (SVGAImageView) r3;
    }

    public final void S() {
        this.b = "";
        this.a.I();
        setVisibility(8);
    }

    public final void T(@NotNull x7 r5, @NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r6, "container");
        z6 r0 = r5.a();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.b();
    L7:
        if (Intrinsics.c(r2, this.b) == false) goto L9;
        return;
    L9:
        StringBuilder r3 = new StringBuilder();
        r3.append("showLight , data");
        z6 r4 = r5.a();
        if (r4 == null) goto L12;
        r1 = r4.a();
    L12:
        r3.append(r1);
        r3.append(" c:");
        r3.append(r6);
        com.yy.base.logger.m.l("LightEffectView", r3.toString(), new Object[0]);
        if (getParent() != null) goto L15;
    L23:
        r6.addView(this, new RelativeLayout.LayoutParams(-1, -1));
        DyResLoader r7 = DyResLoader.a;
        SVGAImageView r8 = this.a;
        v7.a r9 = v7.b;
        z6 r10 = r5.a();
        Intrinsics.e(r10);
        r7.m(r8, r9.a(r10), true);
        z6 r11 = r5.a();
        if (r11 == null) goto L27;
        String r12 = r11.b();
        if (r12 == null) goto L27;
    L28:
        this.b = r12;
        setVisibility(0);
        return;
    L27:
        r12 = "";
        goto L28
    L15:
        if ((getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r13 = getParent();     // Catch: Exception -> L18
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r13).removeView(this);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L23;
        throw e;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
