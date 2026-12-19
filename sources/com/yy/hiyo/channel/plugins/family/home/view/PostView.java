package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PostView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.j d;

    @NotNull
    private final YYTextView f;

    @Nullable
    private ChannelDetailInfo g;
    private int h;

    @JvmOverloads
    public PostView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.j r7 = com.yy.hiyo.channel.plugins.family.databinding.j.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…duleViewBinding::inflate)");
        this.d = r7;
        YYTextView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvRelease");
        this.f = r8;
        this.h = -1;
        r8.setOnClickListener(new j(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.family.databinding.j.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(PostView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(PostView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t3();
        com.yy.hiyo.channel.plugins.family.base.g.a.z();
    }

    private final void t3() {
        ChannelDetailInfo r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == (-1)) goto L21;
        Intrinsics.e(r0);
        ChannelInfo r1 = r0.baseInfo;
        Intrinsics.checkNotNullExpressionValue(r1, "channelDetail!!.baseInfo");
        ChannelTag r2 = r1.tag;
        if (r2 == null) goto L9;
        ChannelTagItem r3 = r2.getFirstTag();
    L10:
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.v;
        r4.arg1 = 6;
        r4.arg2 = -1;
        Bundle r5 = new Bundle();
        r5.putString(RemoteMessageConst.Notification.CHANNEL_ID, r1.gid);
        r5.putInt("userRole", this.h);
        r4.setData(r5);
        if (r3 != null) goto L13;
    L17:
        r4.obj = null;
    L18:
        v.r().v(r4);
        return;
    L13:
        if (r.e(r3.getName()) == true) goto L17;
        if (r.e(r3.getTagId()) == true) goto L17;
        TagBean.a r6 = TagBean.Companion.a();
        String r7 = r3.getName();
        Intrinsics.e(r7);
        TagBean.a r8 = r6.o0(r7);
        String r9 = r3.getTagId();
        Intrinsics.e(r9);
        r4.obj = r8.Y(r9).f(true).h();
        goto L18
    L9:
        r3 = null;
        goto L10
    }

    @NotNull
    public final YYTextView getBtnPost() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.d.b.c(r2);
    }

    public final void v3(@NotNull ChannelDetailInfo r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.g = r2;
        this.h = r3;
    }
}
