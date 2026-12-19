package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelPartyNotifyLayout extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.b d;

    @Nullable
    private a f;

    public interface a {
        void a();

        void c();
    }

    public ChannelPartyNotifyLayout(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.b r6 = com.yy.hiyo.channel.base.databinding.b.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Cha…fyLayoutBinding::inflate)");
        this.d = r6;
        r6.c.setOnClickListener(new c(this));
        setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.base.databinding.b.b(r7, this);
        goto L7
    }

    public ChannelPartyNotifyLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.b r7 = com.yy.hiyo.channel.base.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…fyLayoutBinding::inflate)");
        this.d = r7;
        r7.c.setOnClickListener(new c(this));
        setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.b.b(r8, this);
        goto L7
    }

    public ChannelPartyNotifyLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.b r7 = com.yy.hiyo.channel.base.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…fyLayoutBinding::inflate)");
        this.d = r7;
        r7.c.setOnClickListener(new c(this));
        setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.b.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(ChannelPartyNotifyLayout r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(ChannelPartyNotifyLayout r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(ChannelPartyNotifyLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void u3(ChannelPartyNotifyLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    @Nullable
    public final a getMListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@Nullable ActInfo r7) {
        if (r7 == null) goto L5;
        this.d.f.setText(r7.name);
        YYTextView r0 = this.d.h;
        StringBuilder r1 = new StringBuilder();
        com.yy.base.utils.d r2 = com.yy.base.utils.d.a;
        Long r3 = r7.start_at;
        Intrinsics.checkNotNullExpressionValue(r3, "start_at");
        r1.append(r2.e(r3.longValue(), "yyyyMMdd HHmm"));
        r1.append(" - ");
        Long r8 = r7.end_at;
        Intrinsics.checkNotNullExpressionValue(r8, "end_at");
        r1.append(r2.e(r8.longValue(), "yyyyMMdd HHmm"));
        r0.setText(r1.toString());
        return;
    }

    public final void setMListener(@Nullable a r1) {
        this.f = r1;
    }
}
