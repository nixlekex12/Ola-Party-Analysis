package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.component.setting.window.MyChannelListWindow;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends com.yy.framework.core.k implements MyChannelListWindow.a {

    @Nullable
    private MyChannelListWindow a;

    @Nullable
    private ArrayList<String> b;
    private boolean c;

    public m0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.b = new ArrayList();
    }

    private final void hideWindow() {
        MyChannelListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.window.MyChannelListWindow.a
    public void L0() {
        this.c = false;
        hideWindow();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        if (this.a != null) goto L29;
        Bundle r7 = r6.getData();
        if (r7 == null) goto L29;
        if (r7.containsKey("channelIdList") == false) goto L29;
        if (r7.containsKey(RemoteMessageConst.Notification.TAG) == false) goto L29;
        ArrayList<String> r3 = r7.getStringArrayList("channelIdList");
        if (r3 == null) goto L23;
        if (r3.size() <= 0) goto L23;
        this.b = r3;
    L23:
        if (r7.getSerializable(RemoteMessageConst.Notification.TAG) != null) goto L25;
        TagBean r8 = TagBean.Companion.a().h();
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        ArrayList<String> r5 = this.b;
        Intrinsics.e(r5);
        MyChannelListWindow r9 = new MyChannelListWindow(r4, this, r5, r8);
    L26:
        this.a = r9;
        MyChannelListWindow r10 = this.a;
        if (r10 == null) goto L29;
        r10.setUiCallback(this);
        goto L29
    L25:
        Serializable r11 = r7.getSerializable(RemoteMessageConst.Notification.TAG);
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.TagBean");
        Context r12 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r12, "mContext");
        ArrayList<String> r13 = this.b;
        Intrinsics.e(r13);
        r9 = new MyChannelListWindow(r12, this, r13, (TagBean) r11);
    L29:
        this.c = false;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_pg_show"));
        this.mWindowMgr.r(this.a, true);
        return;
    L5:
        if (r6.what != com.yy.framework.core.d.OPEN_MY_CHANNEL_LIST) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        this.a = null;
        Message r5 = Message.obtain();
        r5.what = com.yy.framework.core.d.GET_CHANNEL_SELECED;
        Bundle r0 = new Bundle();
        if (this.c == true) goto L5;
        ArrayList<String> r1 = new ArrayList();
    L6:
        r0.putStringArrayList(RemoteMessageConst.Notification.CHANNEL_ID, r1);
        r5.setData(r0);
        sendMessage(r5);
        if (this.c == true) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_pg_synchro_cancel_click"));
        return;
    L10:
        return;
    L5:
        r1 = this.b;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.window.MyChannelListWindow.a
    public void pg(@Nullable ArrayList<String> r2) {
        this.c = true;
        hideWindow();
        this.b = r2;
    }
}
