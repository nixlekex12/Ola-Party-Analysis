package com.yy.hiyo.bbs.bussiness.post.channelpost;

import android.os.Bundle;
import android.os.Message;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostListPage;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.d0;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends r {

    @NotNull
    public static final C1092a c = null;
    private static boolean d;

    @NotNull
    private static String f;

    @Nullable
    private ChannelPostWindow b;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.channelpost.a$a, reason: collision with other inner class name */
    public static final class C1092a {
        private C1092a() {
        }

        public /* synthetic */ C1092a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return a.xO();
        }

        public final boolean b() {
            return a.yO();
        }
    }

    static {
        c = new C1092a(null);
        f = "";
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    public static final /* synthetic */ String xO() {
        return f;
    }

    public static final /* synthetic */ boolean yO() {
        return d;
    }

    private final String zO(String r3) {
        return "key_last_enter_channel_time" + r3;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r12) {
        super.handleMessage(r12);
        Boolean r0 = null;
        if (r12 == null) goto L5;
        Integer r1 = Integer.valueOf(r12.what);
    L6:
        int r2 = com.yy.appbase.a.C0726a.c;
        if (r1 != null) goto L10;
    L28:
        int r13 = com.yy.appbase.a.C0726a.o;
        if (r1 != null) goto L32;
        return;
    L32:
        if (r1.intValue() != r13) goto L36;
        z.i().l(y.a(a1.a.d()));
        this.mWindowMgr.p(true, this.b);
        this.b = null;
        return;
    L36:
        return;
    L10:
        if (r1.intValue() != r2) goto L28;
        Object r3 = r12.obj;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelDetailInfo");
        ChannelDetailInfo r4 = (ChannelDetailInfo) r3;
        int r8 = r12.arg1;
        int r9 = r12.arg2;
        Bundle r14 = r12.getData();
        if (r14 == null) goto L14;
        boolean r5 = r14.getBoolean("show_family_ban_dialog");
    L15:
        d = r5;
        if (r14 == null) goto L18;
        String r6 = r14.getString("show_family_id");
    L19:
        if (r6 != null) goto L21;
        r6 = "";
    L21:
        f = r6;
        ChannelPostWindow r7 = this.b;
        if (r7 == null) goto L24;
        this.mWindowMgr.p(false, r7);
    L24:
        h r10 = vO();
        Intrinsics.checkNotNullExpressionValue(r10, "mvpContext");
        if (r14 == null) goto L27;
        r0 = Boolean.valueOf(r14.getBoolean("is_show_join"));
    L27:
        ChannelPostWindow r11 = new ChannelPostWindow(r10, this, r4, r8, r9, r0);
        this.b = r11;
        this.mWindowMgr.r(r11, true);
        String r15 = r4.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r15, "channelInfo.baseInfo.channelId");
        d1.x(zO(r15), System.currentTimeMillis() / ((long) 1000));
        y r16 = y.a(a0.r0);
        r16.b = r4.baseInfo.getChannelId();
        z.i().l(r16);
        return;
    L18:
        r6 = null;
        goto L19
    L14:
        r5 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r5) {
        d0 r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.C0726a.q;
        if (r1 != null) goto L10;
    L20:
        Object r6 = super.handleMessageSync(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "super.handleMessageSync(msg)");
        return r6;
    L10:
        if (r1.intValue() != r2) goto L20;
        if (r5 == null) goto L13;
        Object r3 = r5.obj;
    L15:
        if ((r3 instanceof d0) == false) goto L17;
        r0 = (d0) r3;
    L17:
        if (r0 == null) goto L20;
        return new ChannelPostListPage(r0.b(), r0.a(), r0.c(), Boolean.valueOf(r0.d()));
    L13:
        r3 = null;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        z.i().l(y.a(a1.a.d()));
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        d = false;
        f = "";
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        return;
    }
}
