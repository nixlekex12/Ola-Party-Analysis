package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.setting.page.s2;
import com.yy.hiyo.channel.component.setting.window.PartyBackgroundWindow;
import com.yy.hiyo.channel.component.theme.ThemeManager;
import com.yy.hiyo.channel.component.theme.ThemeResManager;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class n0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.c {

    @NotNull
    public static final a f = null;

    @Nullable
    private PartyBackgroundWindow a;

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
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ n0 b;

        b(Ref$IntRef r1, n0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.h
        public void a(long r3, @Nullable String r5) {
            PartyBackgroundWindow r0 = n0.uO(this.b);
            if (r0 == null) goto L9;
            s2 r1 = r0.getPage();
            if (r1 == null) goto L9;
            if (r1.getDataList().size() > 0) goto L9;
            r1.showError();
        L9:
            com.yy.base.logger.m.l("ChannelBackgroundController", "requestThemeList failed, code: " + r3 + ", reason: " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.h
        public void c(@Nullable String r7, @Nullable List<ThemeItemBean> r8) {
            if (r8 == null) goto L25;
            Ref$IntRef r9 = this.a;
            n0 r0 = this.b;
            ArrayList r1 = new ArrayList();
            Iterator<ThemeItemBean> r10 = r8.iterator();
        L5:
            if (r10.hasNext() == false) goto L11;
            ThemeItemBean r2 = r10.next();
            if (r2.getThemeId() != r9.element) goto L9;
            boolean r4 = true;
        L10:
            r1.add(new com.yy.hiyo.channel.component.setting.data.k(r2, r4));
            goto L5
        L9:
            r4 = false;
            goto L10
        L11:
            PartyBackgroundWindow r11 = n0.uO(r0);
            if (r11 == null) goto L16;
            s2 r12 = r11.getPage();
            if (r12 == null) goto L16;
            r12.setData(r1);
        L16:
            PartyBackgroundWindow r13 = n0.uO(r0);
            if (r13 == null) goto L26;
            s2 r14 = r13.getPage();
            if (r14 == null) goto L27;
            r14.hideLoading();
            return;
        L27:
            return;
        L26:
            return;
        }
    }

    public static final class c implements ThemeManager.g {
        final /* synthetic */ n0 a;

        c(n0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void a(@Nullable Result r3, long r4, @Nullable String r6) {
            com.yy.base.logger.m.l("ChannelBackgroundController", "setPartyThemeReq failed, code: " + r4 + ", reason: " + r6, new Object[0]);
            if (com.yy.hiyo.proto.callback.d.k(r3) == true) goto L6;
            ToastUtils.l(n0.tO(this.a), R.string.tips_channel_join_net_error);
            return;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void b(@Nullable String r2, @Nullable ThemeItemBean r3) {
            ThemeResManager.INSTANCE.setPartyTheme(r2, r3);
            ToastUtils.l(n0.tO(this.a), R.string.tips_channel_bg_set_success);
            com.yy.appbase.callback.b r4 = n0.wO(this.a);
            if (r4 == null) goto L5;
            r4.O1(r3, new Object[0]);
        L5:
            n0.vO(this.a).p(true, n0.uO(this.a));
        }
    }

    static {
        f = new a(null);
    }

    public n0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = ThemeManager.INSTANCE;
        this.c = "";
    }

    public static final /* synthetic */ Context tO(n0 r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ PartyBackgroundWindow uO(n0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f vO(n0 r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ com.yy.appbase.callback.b wO(n0 r0) {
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
        PartyBackgroundWindow r0 = this.a;
        if (r0 == null) goto L14;
        s2 r1 = r0.getPage();
        if (r1 == null) goto L20;
        List<com.yy.hiyo.channel.component.setting.data.k> r2 = r1.getDataList();
        if (r2 == null) goto L21;
        Iterator<T> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L22;
        com.yy.hiyo.channel.component.setting.data.k r4 = (com.yy.hiyo.channel.component.setting.data.k) r3.next();
        if (r4.c() == false) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.U3(String.valueOf(r4.b().getThemeId()));
        this.b.setPartyThemeReq(this.c, r4.b().getThemeId(), new c(this));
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
        int r2 = com.yy.appbase.a.d.i0;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L46;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.V3();
        PartyBackgroundWindow r3 = this.a;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        Ref$IntRef r4 = new Ref$IntRef();
        Bundle r6 = r5.getData();
        if (r6 == null) goto L17;
        int r7 = r6.getInt("backgroundId");
    L18:
        r4.element = r7;
        Bundle r8 = r5.getData();
        if (r8 == null) goto L21;
        String r9 = r8.getString("currentGroupId");
    L22:
        if (r9 != null) goto L24;
        r9 = "";
    L24:
        this.c = r9;
        if (r4.element > 0) goto L29;
        ThemeItemBean r10 = ThemeResManager.INSTANCE.getCurrentPartyTheme(r9);
        if (r10 == null) goto L29;
        r4.element = r10.getThemeId();
    L29:
        Object r11 = r5.obj;
        if ((r11 instanceof com.yy.appbase.callback.b) == false) goto L32;
        r0 = (com.yy.appbase.callback.b) r11;
    L32:
        this.d = r0;
        Context r12 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r12, "mContext");
        this.a = new PartyBackgroundWindow(r12, this, this);
        if (com.yy.base.utils.network.g.N(this.mContext) == false) goto L39;
        PartyBackgroundWindow r13 = this.a;
        if (r13 == null) goto L44;
        s2 r14 = r13.getPage();
        if (r14 == null) goto L44;
        r14.showLoading();
    L44:
        this.b.requestPartyThemeList(this.c, new b(r4, this));
        this.mWindowMgr.r(this.a, true);
        return;
    L39:
        PartyBackgroundWindow r15 = this.a;
        if (r15 == null) goto L44;
        s2 r16 = r15.getPage();
        if (r16 == null) goto L44;
        r16.showError();
        goto L44
    L21:
        r9 = null;
        goto L22
    L17:
        r7 = -1;
        goto L18
    L46:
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
        PartyBackgroundWindow r6 = this.a;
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
        this.a = null;
    }
}
