package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.setting.window.ChannelBackgroundWindow;
import com.yy.hiyo.channel.component.theme.ThemeManager;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.c {

    @NotNull
    public static final a f = null;

    @Nullable
    private ChannelBackgroundWindow a;

    @NotNull
    private final ThemeManager b;

    @NotNull
    private String c;

    @Nullable
    private com.yy.appbase.callback.b<ThemeItemBean> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ThemeManager.h {
        final /* synthetic */ int a;
        final /* synthetic */ e b;

        b(int r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.h
        public void a(long r3, @Nullable String r5) {
            ChannelBackgroundWindow r0 = e.uO(this.b);
            if (r0 == null) goto L9;
            com.yy.hiyo.channel.component.setting.page.b r1 = r0.getPage();
            if (r1 == null) goto L9;
            if (r1.getDataList().size() > 0) goto L9;
            r1.showError();
        L9:
            com.yy.base.logger.m.l("ChannelBackgroundController", "requestThemeList failed, code: " + r3 + ", reason: " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.h
        public void c(@Nullable String r6, @Nullable List<ThemeItemBean> r7) {
            if (r7 == null) goto L25;
            int r8 = this.a;
            e r0 = this.b;
            ArrayList r1 = new ArrayList();
            Iterator<ThemeItemBean> r9 = r7.iterator();
        L5:
            if (r9.hasNext() == false) goto L11;
            ThemeItemBean r2 = r9.next();
            if (r2.getThemeId() != r8) goto L9;
            boolean r4 = true;
        L10:
            r1.add(new com.yy.hiyo.channel.component.setting.data.c(r2, r4));
            goto L5
        L9:
            r4 = false;
            goto L10
        L11:
            ChannelBackgroundWindow r10 = e.uO(r0);
            if (r10 == null) goto L16;
            com.yy.hiyo.channel.component.setting.page.b r11 = r10.getPage();
            if (r11 == null) goto L16;
            r11.setData(r1);
        L16:
            ChannelBackgroundWindow r12 = e.uO(r0);
            if (r12 == null) goto L26;
            com.yy.hiyo.channel.component.setting.page.b r13 = r12.getPage();
            if (r13 == null) goto L27;
            r13.hideLoading();
            return;
        L27:
            return;
        L26:
            return;
        }
    }

    public static final class c implements ThemeManager.g {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void a(@Nullable Result r3, long r4, @Nullable String r6) {
            com.yy.base.logger.m.l("ChannelBackgroundController", "setThemeReq failed, code: " + r4 + ", reason: " + r6, new Object[0]);
            if (com.yy.hiyo.proto.callback.d.k(r3) == true) goto L6;
            ToastUtils.l(e.tO(this.a), R.string.tips_channel_join_net_error);
            return;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void b(@Nullable String r2, @Nullable ThemeItemBean r3) {
            ToastUtils.l(e.tO(this.a), R.string.tips_channel_bg_set_success);
            com.yy.appbase.callback.b r4 = e.wO(this.a);
            if (r4 == null) goto L5;
            r4.O1(r3, new Object[0]);
        L5:
            e.vO(this.a).p(true, e.uO(this.a));
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = ThemeManager.INSTANCE;
        this.c = "";
    }

    public static final /* synthetic */ Context tO(e r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ ChannelBackgroundWindow uO(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f vO(e r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ com.yy.appbase.callback.b wO(e r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.c
    public void Tn(int r1, @NotNull ThemeItemBean r2) {
        Intrinsics.checkNotNullParameter(r2, "themeItemBean");
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        ToastUtils.l(this.mContext, R.string.tips_gif_load_error_by_default);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.c
    public void Y2() {
        ChannelBackgroundWindow r0 = this.a;
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.component.setting.page.b r1 = r0.getPage();
        if (r1 == null) goto L20;
        List<com.yy.hiyo.channel.component.setting.data.c> r2 = r1.getDataList();
        if (r2 == null) goto L21;
        Iterator<T> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L22;
        com.yy.hiyo.channel.component.setting.data.c r4 = (com.yy.hiyo.channel.component.setting.data.c) r3.next();
        if (r4.c() == false) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.M0(String.valueOf(r4.b().getThemeId()));
        this.b.setThemeReq(this.c, r4.b().getThemeId(), new c(this));
        goto L10
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        com.yy.appbase.callback.b<ThemeItemBean> r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.d.f871J;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L41;
        ChannelBackgroundWindow r3 = this.a;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        Bundle r4 = r5.getData();
        if (r4 == null) goto L17;
        int r6 = r4.getInt("backgroundId");
    L18:
        Bundle r7 = r5.getData();
        if (r7 == null) goto L21;
        String r8 = r7.getString("currentGroupId");
    L22:
        if (r8 != null) goto L24;
        r8 = "";
    L24:
        this.c = r8;
        Object r9 = r5.obj;
        if ((r9 instanceof com.yy.appbase.callback.b) == false) goto L27;
        r0 = (com.yy.appbase.callback.b) r9;
    L27:
        this.d = r0;
        Context r10 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r10, "mContext");
        this.a = new ChannelBackgroundWindow(r10, this);
        if (com.yy.base.utils.network.g.N(this.mContext) == false) goto L34;
        ChannelBackgroundWindow r11 = this.a;
        if (r11 == null) goto L39;
        com.yy.hiyo.channel.component.setting.page.b r12 = r11.getPage();
        if (r12 == null) goto L39;
        r12.showLoading();
    L39:
        this.b.requestThemeList(this.c, new b(r6, this));
        this.mWindowMgr.r(this.a, true);
        return;
    L34:
        ChannelBackgroundWindow r13 = this.a;
        if (r13 == null) goto L39;
        com.yy.hiyo.channel.component.setting.page.b r14 = r13.getPage();
        if (r14 == null) goto L39;
        r14.showError();
        goto L39
    L21:
        r8 = null;
        goto L22
    L17:
        r6 = -1;
        goto L18
    L41:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.c.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.c) == false) goto L27;
        ChannelBackgroundWindow r6 = this.a;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.c
    public void onBack() {
        this.mWindowMgr.p(true, this.a);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        ChannelBackgroundWindow r2 = this.a;
        if (r2 == null) goto L5;
        r2.i1();
    L5:
        this.a = null;
    }
}
