package com.yy.hiyo.channel.component.debug;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class DebugPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a k = null;

    @Nullable
    private YYTextView h;

    @NotNull
    private String i;

    @NotNull
    private final b j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            boolean r0 = d1.g("key_channel_show_debug_info_view", false);
            if (g.e() == false) goto L7;
            if (r0 == false) goto L8;
            return true;
        L8:
            return false;
        L7:
            return false;
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ DebugPresenter a;

        b(DebugPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r4, "pluginData");
            YYTextView r5 = DebugPresenter.kf(this.a);
            if (r5 == null) goto L7;
            r5.setText("gid: " + this.a.Ze().baseInfo.gid + ", uid: " + com.yy.appbase.account.b.n() + ", plugin: " + this.a.getChannel().R2().yf().getId() + ", version:" + this.a.Ze().baseInfo.version);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@NotNull String r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CHANNEL_ID);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        }
    }

    static {
        k = new a(null);
    }

    public DebugPresenter() {
        this.i = "";
        this.j = new b(this);
    }

    private final void initView() {
        int r0 = w0.d(4.0f);
        YYTextView r1 = this.h;
        if (r1 == null) goto L6;
        r1.setMovementMethod(ScrollingMovementMethod.getInstance());
    L6:
        YYTextView r2 = this.h;
        if (r2 == null) goto L10;
        r2.setVerticalScrollBarEnabled(true);
    L10:
        YYTextView r3 = this.h;
        if (r3 == null) goto L13;
        r3.setPadding(r0, r0, r0, r0);
    L13:
        YYTextView r4 = this.h;
        if (r4 == null) goto L17;
        r4.setTextSize(12.0f);
    L17:
        YYTextView r5 = this.h;
        if (r5 == null) goto L20;
        r5.setTextColor(-1);
    L20:
        YYTextView r6 = this.h;
        if (r6 == null) goto L25;
        r6.setText("gid: " + Ze().baseInfo.gid + ", uid: " + com.yy.appbase.account.b.n() + ", plugin: " + getChannel().R2().yf().getId() + ", version:" + Ze().baseInfo.version);
        return;
    }

    public static /* synthetic */ void jf(View r0) {
        lf(r0);
    }

    public static final /* synthetic */ YYTextView kf(DebugPresenter r0) {
        return r0.h;
    }

    private static final void lf(View r2) {
        if ((r2 instanceof TextView) == true) goto L5;
        return;
    L5:
        TextView r3 = (TextView) r2;
        if (r3.getMaxLines() != Integer.MAX_VALUE) goto L8;
        r3.setMaxLines(3);
        return;
    L8:
        r3.setMaxLines(Integer.MAX_VALUE);
    }

    public final void mf() {
        YYTextView r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (k.a() == false) goto L8;
        int r1 = 0;
    L9:
        r0.setVisibility(r1);
        return;
    L8:
        r1 = 8;
        goto L9
    }

    @SuppressLint({"SetTextI18n"})
    public final void nf(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "debugInfo");
        if (k.a() == true) goto L5;
        return;
    L5:
        YYTextView r0 = this.h;
        if (r0 == null) goto L8;
        CharSequence r1 = r0.getText();
    L9:
        String r2 = h.J(String.valueOf(r1), ' ' + this.i, "", false, 4, null);
        this.i = r9;
        YYTextView r10 = this.h;
        if (r10 == null) goto L14;
        r10.setText(r2 + ' ' + this.i);
        return;
    L14:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    @SuppressLint({"SetTextI18n"})
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if (g.e() == true) goto L6;
        return;
    L6:
        if ((r5 instanceof YYPlaceHolderView) == false) goto L10;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        YYTextView r0 = new YYTextView(r6.getContext());
        r0.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        r0.setMaxLines(3);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setTextColor(-1);
        r0.setBackgroundColor(i.a(-16777216, 25));
        r0.setOnClickListener(new com.yy.hiyo.channel.component.debug.b());
        this.h = r0;
        r6.c(r0);
    L8:
        initView();
    L18:
        mf();
        getChannel().R2().Y2(this.j);
        return;
    L10:
        if ((r5 instanceof YYTextView) == false) goto L18;
        if (ff() == true) goto L14;
        return;
    L14:
        if (this.h != null) goto L20;
        this.h = (YYTextView) r5;
        goto L8
    }
}
