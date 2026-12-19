package com.yy.hiyo.channel.module.mycreated.ui.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.databinding.l5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreateChannelTab extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    private final x d;
    private boolean f;
    private boolean g;

    @NotNull
    private final l5 h;

    @Nullable
    private b i;

    public CreateChannelTab(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        com.hgrouter.service.b r6 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r6, "getService(ICreatedChannelService::class.java)");
        this.d = (x) r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        l5 r9 = l5.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Tab…eChannelBinding::inflate)");
        this.h = r9;
        s3();
        return;
    L5:
        e = move-exception;
        c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = l5.b(r10, this);
        goto L7
    }

    public CreateChannelTab(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        com.hgrouter.service.b r7 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(ICreatedChannelService::class.java)");
        this.d = (x) r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        l5 r10 = l5.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Tab…eChannelBinding::inflate)");
        this.h = r10;
        s3();
        return;
    L5:
        e = move-exception;
        c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = l5.b(r11, this);
        goto L7
    }

    private final void r3() {
        if (this.g == false) goto L5;
    L8:
        float r0 = 160.0f;
    L9:
        t3(r0);
        return;
    L5:
        if (this.f == false) goto L8;
        r0 = 240.0f;
        goto L9
    }

    private final void t3(float r3) {
        YYConstraintLayout r0 = this.h.b;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        r2.height = w0.d(r3);
        this.h.b.setLayoutParams(r2);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean getHide() {
        return this.g;
    }

    @NotNull
    public final x getService() {
        return this.d;
    }

    public final boolean getShow() {
        return this.f;
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        b r3 = this.i;
        if (r3 == null) goto L6;
        r3.X2(23);
        return;
    }

    public final void s3() {
        ChannelPermissionData r0 = this.d.a().getPermissionData();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        this.f = r1;
        r3();
        this.h.c.setOnClickListener(this);
        this.h.d.setOnClickListener(this);
        return;
    L5:
        if (r0.hasLive() != true) goto L7;
        goto L7
    }

    public final void setHide(boolean r1) {
        this.g = r1;
    }

    public final void setShow(boolean r1) {
        this.f = r1;
    }

    public void setUiCallBack(@Nullable b r1) {
        this.i = r1;
    }
}
