package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelIntroWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends com.yy.framework.core.k {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @Nullable
    private ChannelIntroWindow b;

    @Nullable
    private GroupSettingViewModel c;

    @NotNull
    private String d;

    @NotNull
    private String f;
    private int g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("ChannelIntroController", "updateIntro onError errorCode:" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            com.yy.base.logger.m.l("ChannelIntroController", "updateIntro onSuccess", new Object[0]);
            this.a.onBack();
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            com.yy.base.logger.m.d("ChannelIntroController", "updateIntro onFailUnauthorized", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            com.yy.base.logger.m.d("ChannelIntroController", "updateIntro onContainSensitiveWord", new Object[0]);
            ToastUtils.l(this.a.getEnv().getContext(), R.string.short_tips_channel_intro_sensitive_word);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    static {
        h = new a(null);
    }

    public k(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
        this.d = "";
        this.f = "";
    }

    private final void vO(Message r4) {
        Bundle r0 = r4.getData();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getString("currentGroupId");
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.f = r2;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L12;
        r1 = r5.getString("contentData");
    L12:
        if (r1 == null) goto L15;
        r3 = r1;
    L15:
        this.d = r3;
        this.g = r4.arg1;
        this.c = new GroupSettingViewModel(this.f);
        if (this.b != null) goto L18;
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        ChannelIntroWindow r7 = new ChannelIntroWindow(r6, this);
        this.b = r7;
        this.mWindowMgr.r(r7, true);
    L18:
        ChannelIntroWindow r8 = this.b;
        if (r8 == null) goto L22;
        r8.setIntroInfo(this.d);
        return;
    L22:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public final com.yy.framework.core.m getEnv() {
        return this.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.a.d.c1) goto L6;
        vO(r3);
        return;
    }

    public void onBack() {
        ChannelIntroWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }

    @NotNull
    public String tO() {
        return String.valueOf(this.g);
    }

    public boolean uO() {
        if (this.g >= 10) goto L13;
        GroupSettingViewModel r0 = this.c;
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L13;
        return false;
    L7:
        if (r0.M(Long.valueOf(com.yy.appbase.account.b.n())) != true) goto L9;
        r1 = true;
    L13:
        return true;
    }

    public void wO(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "intro");
        if (TextUtils.isEmpty(r4) == false) goto L7;
        com.yy.base.logger.m.l("ChannelIntroController", "updateIntro intro isEmpty", new Object[0]);
        return;
    L7:
        if (Intrinsics.c(r4, this.d) == false) goto L10;
        com.yy.base.logger.m.l("ChannelIntroController", "updateIntro intro same with mContent", new Object[0]);
        return;
    L10:
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L14;
        r0.g0(r4, new b(this));
        return;
    }
}
