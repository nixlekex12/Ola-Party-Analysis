package com.yy.hiyo.channel.component.setting.controller;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.setting.window.ChannelWhiteListWindow;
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
public final class ChannelWhiteListController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.f {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private ChannelWhiteListWindow c;

    @NotNull
    private String d;

    @NotNull
    private com.yy.hiyo.channel.component.setting.viewmodel.e f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.setting.callback.m {
        final /* synthetic */ ChannelWhiteListController a;

        b(ChannelWhiteListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.m
        public void b(long r3, @Nullable String r5) {
            com.yy.base.logger.m.l("ChannelWhiteListController", "onRemove fail, channelId:%s, errorCode:%s", new Object[]{ChannelWhiteListController.zO(this.a), Long.valueOf(r3)});
            ChannelWhiteListController.AO(this.a).a();
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.m
        public void onSuccess(int r4) {
            com.yy.base.logger.m.l("ChannelWhiteListController", "onRemove success, channelId:%s", new Object[]{ChannelWhiteListController.zO(this.a)});
            ChannelWhiteListController.AO(this.a).a();
            ChannelWhiteListWindow r0 = ChannelWhiteListController.BO(this.a);
            if (r0 == null) goto L6;
            r0.Cc(r4);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public ChannelWhiteListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = kotlin.k.b(ChannelWhiteListController$progressDialog$2.INSTANCE);
        this.d = "";
        this.f = new com.yy.hiyo.channel.component.setting.viewmodel.e();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h AO(ChannelWhiteListController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ ChannelWhiteListWindow BO(ChannelWhiteListController r0) {
        return r0.c;
    }

    private final com.yy.appbase.ui.dialog.m0 CO() {
        return (com.yy.appbase.ui.dialog.m0) this.b.getValue();
    }

    private final void DO() {
        this.f.g().j(vO().G2(), new f0(this));
        this.f.e().j(vO().G2(), new g0(this));
    }

    private static final void EO(ChannelWhiteListController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L9;
        ChannelWhiteListWindow r0 = r1.c;
        if (r0 == null) goto L7;
        r0.Ec(r2);
    L7:
        r1.GO(r2.size());
        return;
    }

    private static final void FO(ChannelWhiteListController r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L9;
        r2.booleanValue();
        ChannelWhiteListWindow r3 = r1.c;
        if (r3 == null) goto L7;
        r3.showError();
    L7:
        r1.GO(0);
        return;
    }

    private final void GO(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "Whitelist_page_show").p("room_id", this.d).p("Number_of_members", String.valueOf(r4)));
    }

    public static /* synthetic */ void xO(ChannelWhiteListController r0, Boolean r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void yO(ChannelWhiteListController r0, List r1) {
        EO(r0, r1);
    }

    public static final /* synthetic */ String zO(ChannelWhiteListController r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.f
    public void S1() {
        Bundle r0 = new Bundle();
        r0.putString(RemoteMessageConst.Notification.CHANNEL_ID, this.d);
        ArrayList r1 = new ArrayList();
        ChannelWhiteListWindow r2 = this.c;
        if (r2 == null) goto L10;
        List<Long> r3 = r2.getData();
        if (r3 == null) goto L10;
        Iterator<T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r1.add(Long.valueOf(((Number) r4.next()).longValue()));
    L10:
        com.yy.base.logger.m.l("ChannelWhiteListController", "onAdd, channelId:%ds, whiteList:%s", new Object[]{this.d, r1});
        r0.putSerializable("whiteList", r1);
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.b.l;
        r5.setData(r0);
        com.yy.framework.core.v.r().v(r5);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.f
    public void Ul(@NotNull com.yy.hiyo.channel.component.setting.data.h r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "item");
        if (com.yy.base.utils.r.e(this.d) == false) goto L6;
        com.yy.base.logger.m.l("ChannelWhiteListController", "onRemove, channelId null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("ChannelWhiteListController", "onRemove, channelId:%s", new Object[]{this.d});
        this.mDialogLinkManager.x(CO());
        this.f.h(r10, this.d, r9.h(), new b(this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        if (r1 == false) goto L18;
        com.yy.hiyo.mvp.base.h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        ChannelWhiteListWindow r3 = new ChannelWhiteListWindow(r2, this, this);
        this.c = r3;
        this.mWindowMgr.r(r3, true);
        Object r0 = null;
        if (r5 == null) goto L11;
        Object r4 = r5.obj;
    L13:
        if ((r4 instanceof String) == false) goto L19;
        if (r5 == null) goto L16;
        r0 = r5.obj;
    L16:
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        String r6 = (String) r0;
        this.d = r6;
        this.f.f(r6);
        DO();
        return;
    L19:
        return;
    L11:
        r4 = null;
        goto L13
    L18:
        return;
    L5:
        if (r5.what != com.yy.hiyo.channel.b.n) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        com.yy.base.logger.m.l("ChannelWhiteListController", "onWindowDetach", new Object[0]);
        this.c = null;
        this.d = "";
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        if (com.yy.base.utils.r.e(this.d) == false) goto L6;
        com.yy.base.logger.m.l("ChannelWhiteListController", "onWindowShown channelId null", new Object[0]);
        return;
    L6:
        this.f.f(this.d);
    }
}
