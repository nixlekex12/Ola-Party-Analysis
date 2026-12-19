package com.yy.hiyo.channel.plugins.multivideo.mainpage;

import android.content.Context;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import biz.CInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.module.recommend.base.s;
import com.yy.hiyo.mvp.base.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends r implements l {

    @NotNull
    public static final a i = null;

    @Nullable
    private MultiVideoMainPageWindow b;
    private boolean c;
    private boolean d;
    private boolean f;
    private boolean g;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a
        public void a(long r1) {
            MultiVideoMainPageWindow r2 = k.zO(this.a);
            if (r2 == null) goto L6;
            r2.Ac("");
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.a
        public void b(@NotNull List<CInfo> r3) {
            Intrinsics.checkNotNullParameter(r3, "roomList");
            if (com.yy.base.utils.r.f(r3) == true) goto L7;
            MultiVideoMainPageWindow r0 = k.zO(this.a);
            if (r0 == null) goto L11;
            String r4 = r3.get(0).cid;
            Intrinsics.checkNotNullExpressionValue(r4, "roomList[0].cid");
            r0.Ac(r4);
            return;
        L11:
            return;
        L7:
            MultiVideoMainPageWindow r5 = k.zO(this.a);
            if (r5 == null) goto L13;
            r5.Ac("");
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c {
        final /* synthetic */ k a;
        final /* synthetic */ long b;

        c(k r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c
        public void a(long r2) {
            MultiVideoMainPageWindow r0 = k.zO(this.a);
            if (r0 == null) goto L6;
            r0.Ec(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.c
        public void b(@NotNull List<? extends com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> r9, long r10, boolean r12) {
            Intrinsics.checkNotNullParameter(r9, "list");
            MultiVideoMainPageWindow r1 = k.zO(this.a);
            if (r1 == null) goto L6;
            r1.Cc(r9, r10, r12, this.b);
        L6:
            if (this.b == 0) goto L8;
            return;
        L8:
            if (k.AO(this.a) == true) goto L12;
            k.DO(this.a, true);
            k.EO(this.a, com.yy.base.utils.r.f(r9));
            this.a.IO();
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b {
        final /* synthetic */ k a;
        final /* synthetic */ int b;

        public static final class a implements com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a {
            final /* synthetic */ k a;
            final /* synthetic */ String b;

            a(k r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a
            public void a(@NotNull String r4, int r5, @Nullable String r6) {
                Intrinsics.checkNotNullParameter(r4, "cid");
                k.xO(this.a, "onEnterVideoRoomError cid:" + r4 + ", code:" + r5 + ", msg:" + r6);
            }

            @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a
            public void onVideoClick() {
                this.a.b8(this.b);
            }
        }

        d(k r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b
        public void a(long r5) {
            MultiVideoMainPageWindow r0 = k.zO(this.a);
            if (r0 == null) goto L5;
            r0.Bc(0, null, null, new ArrayList());
        L5:
            MultiVideoMainPageWindow r1 = k.zO(this.a);
            if (r1 == null) goto L9;
            r1.xc();
        L9:
            if (r5 != 8) goto L12;
            k.CO(this.a, true);
            this.a.IO();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.listener.b
        public void b(int r4, @NotNull String r5, @NotNull String r6, @NotNull List<String> r7) {
            Intrinsics.checkNotNullParameter(r5, "cid");
            Intrinsics.checkNotNullParameter(r6, "streamInfo");
            Intrinsics.checkNotNullParameter(r7, "avatarList");
            MultiVideoMainPageWindow r0 = k.zO(this.a);
            if (r0 == null) goto L5;
            r0.Bc(r4, r5, r6, r7);
        L5:
            String r8 = "";
            if (com.yy.base.utils.g.e() == false) goto L8;
            String r9 = d1.o("multivideo_ramdon_room_id");
            Intrinsics.checkNotNullExpressionValue(r9, "getStringValue(SettingFl…Y_MULTIVIDEO_RANDOM_ROOM)");
        L9:
            com.yy.hiyo.channel.base.service.j r10 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            StringBuilder r1 = new StringBuilder();
            r1.append("getMultiVideoMainPageData currentChannel:");
            if (r10 == null) goto L12;
            String r2 = r10.e();
        L13:
            if (r2 == null) goto L16;
            r8 = r2;
        L16:
            r1.append(r8);
            r1.append(", cid:");
            r1.append(r5);
            r1.append(", window:");
            r1.append(k.zO(this.a));
            r1.append(", settingRoom:");
            r1.append(r9);
            r1.append(", from:");
            r1.append(this.b);
            m.l("MultiVideoMainPageController", r1.toString(), new Object[0]);
            if (p1.G(r5) == true) goto L19;
            return;
        L19:
            if (k.zO(this.a) == null) goto L32;
            if (r10 != null) goto L33;
            this.a.m3();
            k.BO(this.a, new com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e());
            com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e r11 = k.yO(this.a);
            if (r11 == null) goto L34;
            FragmentActivity r12 = this.a.getActivity();
            MultiVideoMainPageWindow r3 = k.zO(this.a);
            Intrinsics.e(r3);
            YYFrameLayout r13 = r3.getPreviewContainer();
            if (p1.G(r9) == true) goto L26;
        L28:
            r9 = r5;
        L29:
            r11.j(r12, r13, r9, new a(this.a, r5));
            return;
        L26:
            if (this.b != 0) goto L28;
        L34:
            return;
        L33:
            return;
        L32:
            return;
        L12:
            r2 = null;
            goto L13
        L8:
            r9 = "";
            goto L9
        }
    }

    static {
        i = new a(null);
    }

    public k(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        r2.getContext();
        this.g = true;
    }

    public static final /* synthetic */ boolean AO(k r0) {
        return r0.d;
    }

    public static final /* synthetic */ void BO(k r0, com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void CO(k r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void DO(k r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void EO(k r0, boolean r1) {
        r0.g = r1;
    }

    private final void FO(String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("checkToRandomNextRoom msg:");
        r0.append(r5);
        r0.append(", ");
        if (this.b == null) goto L5;
        boolean r6 = true;
    L6:
        r0.append(r6);
        r0.append(" && ");
        r0.append(Intrinsics.c(this.mWindowMgr.f(), this.b));
        m.l("MultiVideoMainPageController", r0.toString(), new Object[0]);
        if (this.b != null) goto L9;
        return;
    L9:
        if (Intrinsics.c(this.mWindowMgr.f(), this.b) == false) goto L13;
        a8(1);
        return;
    L13:
        return;
    L5:
        r6 = false;
        goto L6
    }

    private final void GO(long r3) {
        com.yy.hiyo.channel.plugins.multivideo.mainpage.data.b.a.c(r3, new c(this, r3));
    }

    private final void HO(boolean r7) {
        z r0 = z.i();
        int r4 = 0;
        Integer[] r2 = {Integer.valueOf(com.yy.appbase.notify.a.I), Integer.valueOf(com.yy.appbase.notify.a.Q), Integer.valueOf(com.yy.appbase.notify.a.F), Integer.valueOf(com.yy.appbase.notify.a.T)};
    L3:
        if (r4 >= 4) goto L9;
        int r3 = r2[r4].intValue();
        if (r7 == false) goto L7;
        r0.p(r3, this);
    L8:
        r4 = r4 + 1;
        goto L3
    L7:
        r0.t(r3, this);
        goto L8
    }

    public static final /* synthetic */ void xO(k r0, String r1) {
        r0.FO(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e yO(k r0) {
        return r0.h;
    }

    public static final /* synthetic */ MultiVideoMainPageWindow zO(k r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void FC() {
        m.l("MultiVideoMainPageController", "enter RandomRoom", new Object[0]);
        m3();
        EnterParam r0 = EnterParam.of(new com.yy.hiyo.channel.base.c("multivideo", 0, "")).Z(66).V();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r0;
        v.r().v(r1);
    }

    public final void IO() {
        if (this.f == false) goto L6;
        return;
    L6:
        if (this.c == true) goto L8;
        return;
    L8:
        if (this.d == false) goto L19;
        this.f = true;
        if (this.g == false) goto L14;
        MultiVideoMainPageWindow r0 = this.b;
        if (r0 == null) goto L20;
        r0.uc();
        return;
    L20:
        return;
    L14:
        MultiVideoMainPageWindow r1 = this.b;
        if (r1 == null) goto L22;
        r1.wc();
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void Ns() {
        this.f = false;
        com.yy.hiyo.channel.module.recommend.base.k.a.a(((s) ServiceManagerProxy.c().U(s.class)).HG(), 2, null, null, false, 14, null);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void a8(int r3) {
        com.yy.hiyo.channel.plugins.multivideo.mainpage.data.b.a.b(new d(this, r3));
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void b8(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("MultiVideoMainPageController", "fromMainJoinRoom cid" + r4, new Object[0]);
        m3();
        EnterParam r5 = EnterParam.of(r4).Z(67).o0("pluginType", 15).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r5;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void cC() {
        com.yy.hiyo.channel.plugins.multivideo.mainpage.data.b.a.a(new b(this));
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void cy(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("MultiVideoMainPageController", "fromMainJoinRoom cid" + r4, new Object[0]);
        m3();
        EnterParam r5 = EnterParam.of(r4).Z(68).o0("pluginType", 15).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r5;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void f() {
        MultiVideoMainPageWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        m.l("MultiVideoMainPageController", "OPEN_MULTI_VIDEO_ROOM_MAIN_PAGE msg", new Object[0]);
        boolean r7 = r6.getData().getBoolean("to_multi_video_list_page", false);
        this.c = false;
        this.d = false;
        this.f = false;
        this.g = true;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        MultiVideoMainPageWindow r1 = new MultiVideoMainPageWindow(r3, r7, this);
        this.b = r1;
        this.mWindowMgr.r(r1, true);
        return;
    L11:
        return;
    L5:
        if (r6.what != com.yy.appbase.a.d.k0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void lI(long r1) {
        GO(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.l
    public void m3() {
        com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.e r0 = this.h;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.l();
    L6:
        this.h = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        super.notify(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        String r6 = "CHANNEL_EXITED";
    L10:
        FO(r6);
        return;
    L11:
        if (r5 != null) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == false) goto L18;
        r6 = "CHANNEL_FORCE_LEAVE";
        goto L10
    L18:
        if (r5 != null) goto L20;
    L22:
        boolean r4 = false;
    L23:
        if (r4 == false) goto L25;
        r6 = "CHANNEL_MYSELF_IS_KICK_OFF";
        goto L10
    L25:
        if (r5 != null) goto L27;
    L29:
        r0 = false;
    L30:
        if (r0 == false) goto L33;
        r6 = "CHANNEL_LEAVE_ROOM_CREATER_MSG";
        goto L10
    L33:
        return;
    L27:
        if (r5.a != com.yy.appbase.notify.a.T) goto L29;
    L20:
        if (r5.a != com.yy.appbase.notify.a.F) goto L22;
        r4 = true;
        goto L23
    L13:
        if (r5.a != com.yy.appbase.notify.a.Q) goto L15;
        r3 = true;
        goto L16
    L5:
        if (r5.a != com.yy.appbase.notify.a.I) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        HO(true);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        m3();
        this.b = null;
        HO(false);
    }
}
