package com.yy.hiyo.channel.plugins.general.party.panel.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EmptyPartyView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.h d;

    @JvmOverloads
    public EmptyPartyView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.h r7 = com.yy.hiyo.channel.plugins.general.databinding.h.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…RoomPageBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.bg_channel_create_party_bg);
        setPadding(0, 0, 0, CommonExtensionsKt.d(20).intValue());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.general.databinding.h.b(r8, this);
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.general.databinding.h getBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(boolean r3) {
        if (r3 == false) goto L5;
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(8);
        return;
    L5:
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(0);
    }
}
