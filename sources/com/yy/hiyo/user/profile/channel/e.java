package com.yy.hiyo.user.profile.channel;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends k implements b {

    @Nullable
    private ProfileChannelListWindow a;

    @NotNull
    private List<z> b;

    public e(@Nullable m r1) {
        super(r1);
        this.b = new ArrayList();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r11) {
        super.handleMessage(r11);
        boolean r1 = false;
        if (r11 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L15;
        ProfileChannelListWindow r3 = this.a;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        Object r12 = r11.obj;
        if ((r12 instanceof com.yy.hiyo.user.profile.bean.f) == false) goto L22;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.user.profile.bean.ProfileChannelListBean");
        com.yy.hiyo.user.profile.bean.f r13 = (com.yy.hiyo.user.profile.bean.f) r12;
        List<Object> r4 = r13.a();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yy.hiyo.channel.base.MyChannelItem>");
        this.b = e0.c(r4);
        ProfileChannelListWindow r5 = new ProfileChannelListWindow(this.mContext, r13.b(), this, null, 8, null);
        this.a = r5;
        r5.setData(this.b);
        this.mWindowMgr.r(this.a, true);
        return;
    L22:
        return;
    L15:
        if (r11 != null) goto L17;
    L19:
        if (r1 == false) goto L24;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    L24:
        return;
    L17:
        if (r11.what != com.yy.hiyo.user.base.e.j) goto L19;
        r1 = true;
        goto L19
    L5:
        if (r11.what != com.yy.hiyo.user.base.e.i) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.user.profile.channel.b
    public void onBack() {
        sendMessage(com.yy.hiyo.user.base.e.j);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }
}
