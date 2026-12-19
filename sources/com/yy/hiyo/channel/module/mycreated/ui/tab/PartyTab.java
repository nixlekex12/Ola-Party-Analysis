package com.yy.hiyo.channel.module.mycreated.ui.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.databinding.k5;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyTab extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    private final k5 d;

    @Nullable
    private b f;

    @JvmOverloads
    public PartyTab(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PartyTab(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k5 r8 = k5.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Tab…yChannelBinding::inflate)");
        this.d = r8;
        r8.b.setOnClickListener(this);
        r8.k.setOnClickListener(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = k5.b(r9, this);
        goto L7
    }

    public /* synthetic */ PartyTab(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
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
    public void onClick(@Nullable View r3) {
        if (Intrinsics.c(r3, this.d.b) == false) goto L9;
        b r4 = this.f;
        if (r4 == null) goto L7;
        r4.X2(24);
    L7:
        RoomTrack.INSTANCE.oldUserChannelCreateClick();
        return;
    L9:
        if (Intrinsics.c(r3, this.d.k) == false) goto L15;
        b r5 = this.f;
        if (r5 == null) goto L16;
        b.a.a(r5, null, 1, null);
        return;
    L16:
        return;
    }

    public void setUiCallBack(@Nullable b r1) {
        this.f = r1;
    }
}
