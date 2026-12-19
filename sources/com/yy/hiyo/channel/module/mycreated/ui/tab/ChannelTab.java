package com.yy.hiyo.channel.module.mycreated.ui.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.databinding.j5;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelTab extends ConstraintLayout implements View.OnClickListener {

    @NotNull
    private final j5 a;

    @Nullable
    private b b;

    @Nullable
    private com.yy.hiyo.channel.module.mycreated.data.a c;

    @NotNull
    private final x d;

    @JvmOverloads
    public ChannelTab(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChannelTab(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        j5 r8 = j5.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Tab…dChannelBinding::inflate)");
        this.a = r8;
        com.hgrouter.service.b r9 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r9, "getService(ICreatedChannelService::class.java)");
        this.d = (x) r9;
        p3();
        r8.b.setOnClickListener(this);
        r8.p.setOnClickListener(this);
        r8.o.setOnClickListener(this);
        r8.g.setOnClickListener(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = j5.b(r10, this);
        goto L7
    }

    public /* synthetic */ ChannelTab(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void p3() {
        ChannelPermissionData r0 = this.d.a().getPermissionData();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        com.yy.hiyo.channel.module.mycreated.data.a r3 = this.c;
        if (r3 != null) goto L11;
    L13:
        boolean r4 = false;
    L15:
        if (r4 == false) goto L18;
        if (r2 == true) goto L18;
        this.a.b.setVisibility(8);
        this.a.p.setVisibility(8);
        this.a.o.setVisibility(8);
        this.a.g.setVisibility(0);
        return;
    L18:
        com.yy.hiyo.channel.module.mycreated.data.a r5 = this.c;
        if (r5 != null) goto L21;
    L23:
        r1 = false;
    L24:
        if (r1 == false) goto L27;
        if (r2 == false) goto L27;
        this.a.b.setVisibility(8);
    L29:
        this.a.p.setVisibility(0);
        this.a.o.setVisibility(0);
    L31:
        this.a.g.setVisibility(8);
        return;
    L27:
        if (r2 == false) goto L30;
        this.a.b.setVisibility(0);
        goto L29
    L30:
        this.a.b.setVisibility(0);
        this.a.p.setVisibility(0);
        this.a.o.setVisibility(8);
        goto L31
    L21:
        if (r5.b() != true) goto L23;
    L11:
        if (r3.b() != true) goto L13;
        r4 = true;
        goto L15
    L5:
        if (r0.hasLive() != true) goto L7;
        r2 = true;
        goto L8
    }

    @NotNull
    public final x getService() {
        return this.d;
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        if (Intrinsics.c(r2, this.a.b) == false) goto L10;
        com.yy.hiyo.channel.module.mycreated.data.a r3 = this.c;
        if (r3 == null) goto L30;
        b r0 = this.b;
        if (r0 == null) goto L31;
        r0.J1(r3);
        return;
    L31:
        return;
    L30:
        return;
    L10:
        if (Intrinsics.c(r2, this.a.p) == false) goto L17;
        com.yy.hiyo.channel.module.mycreated.data.a r4 = this.c;
        if (r4 == null) goto L33;
        b r1 = this.b;
        if (r1 == null) goto L34;
    L15:
        r1.V8(r4);
        return;
    L34:
        return;
    L33:
        return;
    L17:
        if (Intrinsics.c(r2, this.a.o) == false) goto L24;
        com.yy.hiyo.channel.module.mycreated.data.a r5 = this.c;
        if (r5 == null) goto L36;
        b r6 = this.b;
        if (r6 == null) goto L37;
        r6.K1(r5);
        return;
    L37:
        return;
    L36:
        return;
    L24:
        if (Intrinsics.c(r2, this.a.g) == false) goto L39;
        r4 = this.c;
        if (r4 == null) goto L40;
        r1 = this.b;
        if (r1 != null) goto L15;
        return;
    L40:
        return;
    }

    public void setUiCallBack(@Nullable b r1) {
        this.b = r1;
    }
}
