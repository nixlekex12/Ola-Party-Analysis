package com.yy.hiyo.channel.subpage.module.channelinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupModuleView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.f d;

    @JvmOverloads
    public GroupModuleView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.f r7 = com.yy.hiyo.channel.subpage.databinding.f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…opModuleBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.bg_channel_drawer_group_module);
        setPaddingRelative(CommonExtensionsKt.d(10).intValue(), 0, CommonExtensionsKt.d(10).intValue(), 0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.subpage.databinding.f.b(r8, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCover(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.D(this.d.b, r4, 56, 56, R.drawable.ic_default_channel_avatar);
    }

    public final void setMember(int r4) {
        this.d.c.setText(x0.l(R.string.drawer_group_member_total, new Object[]{String.valueOf(r4)}));
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.d.d.setText(r2);
    }
}
