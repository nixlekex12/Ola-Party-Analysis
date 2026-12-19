package com.yy.hiyo.channel.component.youtubeshare.palyer;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.component.youtubeshare.g;
import com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage;
import com.yy.hiyo.channel.databinding.n4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout implements SearchWebViewPage.b {

    @NotNull
    private final String a;

    @NotNull
    private final n4 b;

    @Nullable
    private a c;

    @Nullable
    private View d;

    public interface a {
        void onBackPress();
    }

    public c(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        n4 r7 = n4.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ayerPageBinding::inflate)");
        this.b = r7;
        setBackgroundColor(Color.rgb(0, 0, 0));
        r7.d.setBackground(Color.rgb(0, 0, 0));
        hc();
        jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = n4.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(c r0, View r1) {
        lc(r0, r1);
    }

    private final void hc() {
        this.b.d.lc("", this.a);
    }

    private final void jc() {
        this.b.c.setNavigationOnClickListener(new b(this));
        this.b.d.setPageAction(this);
    }

    private static final void lc(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBackPress();
        return;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void Ua(@Nullable String r1) {
        SearchWebViewPage.b.a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void Vb(@Nullable String r1) {
        SearchWebViewPage.b.a.a(this, r1);
    }

    @Nullable
    public final View getFullScreenView() {
        return this.d;
    }

    @Nullable
    public final a getPlayerAction() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void onHideCustomView() {
        View r0 = this.d;
        if (r0 == null) goto L8;
        this.b.b.removeView(r0);
        this.b.b.setVisibility(8);
        if ((getContext() instanceof Activity) == false) goto L9;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        Activity r2 = (Activity) r1;
        g.a r3 = g.a;
        Window r4 = r2.getWindow();
        Intrinsics.checkNotNullExpressionValue(r4, "activity.window");
        r3.b(r4);
        r2.setRequestedOrientation(1);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void onShowCustomView(@NotNull View r4, @Nullable WebChromeClient.CustomViewCallback r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((getContext() instanceof Activity) == false) goto L6;
        Context r6 = getContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Activity");
        Activity r7 = (Activity) r6;
        this.d = r4;
        this.b.b.addView(r4, new ViewGroup.LayoutParams(-1, -1));
        this.b.b.setVisibility(0);
        g.a r8 = g.a;
        Window r1 = r7.getWindow();
        Intrinsics.checkNotNullExpressionValue(r1, "activity.window");
        r8.a(r1);
        r7.setRequestedOrientation(0);
        return;
    }

    public final void setFullScreenView(@Nullable View r1) {
        this.d = r1;
    }

    public final void setPlayerAction(@Nullable a r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void ta(@NotNull String r1, int r2) {
        SearchWebViewPage.b.a.b(this, r1, r2);
    }
}
