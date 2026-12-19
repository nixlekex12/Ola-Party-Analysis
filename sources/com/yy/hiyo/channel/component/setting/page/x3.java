package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x3 extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.x a;

    @NotNull
    private final SimpleTitleBar b;

    @NotNull
    private final YYTextView c;

    public x3(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.callback.x r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2);
        this.a = r3;
        LayoutInflater.from(r2).inflate(R.layout.layout_channel_view_info_channel, this);
        View r4 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.title_bar)");
        this.b = (SimpleTitleBar) r4;
        View r5 = findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.content_tv)");
        YYTextView r6 = (YYTextView) r5;
        this.c = r6;
        r6.setMovementMethod(new LinkMovementMethod());
        r6.setTextIsSelectable(true);
        r6.setLinkTextColor(com.yy.base.utils.x0.b(R.color.color_335aff));
        r6.setAutoLinkMask(1);
        jc();
    }

    public static /* synthetic */ void gc(x3 r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(x3 r0, View r1) {
        mc(r0, r1);
    }

    private final void jc() {
        SimpleTitleBar r0 = this.b;
        r0.C3(R.drawable.icon_nav_back, new v3(this));
        r0.H3(com.yy.base.utils.x0.k(R.string.title_group_edit_identify), new w3(this));
        r0.getRightView().setVisibility(8);
    }

    private static final void lc(x3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void mc(x3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onEdit();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setContent(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        this.c.setText(r4);
        com.yy.hiyo.channel.component.base.util.b.b(com.yy.hiyo.channel.component.base.util.b.a, this.c, null, 2, null);
    }

    public final void setEditBtnVisibility(int r2) {
        this.b.getRightView().setVisibility(r2);
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.b.setLeftTitle(r2);
    }
}
