package com.yy.hiyo.channel.component.voicechat;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.voice.base.offlinevoice.b;
import com.yy.hiyo.voice.base.offlinevoice.d;
import com.yy.hiyo.voice.base.offlinevoice.e;
import com.yy.hiyo.voice.base.offlinevoice.f;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceChatPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements b, com.yy.hiyo.voice.base.offlinevoice.a {

    @Nullable
    private e h;

    @Nullable
    private View i;

    @Nullable
    private ViewGroup j;

    public static final class a implements d {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ VoiceChatPresenter b;
        final /* synthetic */ long c;

        a(BaseImMsg r1, VoiceChatPresenter r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void a() {
            this.a.setMsgState(2);
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void finish(@Nullable String r8) {
            g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            String r2 = this.b.e();
            if (r8 != null) goto L5;
            r8 = "";
        L5:
            BaseImMsg r9 = r1.Z(r2, r8, this.c, this.b.getChannel().t3().d4());
            this.a.setSections(r9.getSections());
            j r10 = ((IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r10 == null) goto L9;
            r10.U3(this.a);
            return;
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void prepare() {
            this.a.setMsgState(0);
            j r0 = ((IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r0 == null) goto L6;
            r0.b8(this.a);
            return;
        }
    }

    public VoiceChatPresenter() {
    }

    private final void kf() {
        if (this.h == null) goto L11;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        f r1 = (f) r0.U(f.class);
        if (r1 == null) goto L9;
        r1.E7(e());
    L9:
        this.h = null;
        return;
    }

    private final e lf() {
        if (this.h != null) goto L5;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(f.class);
        Intrinsics.e(r1);
        e r2 = ((f) r1).lG(e(), this);
        this.h = r2;
        Intrinsics.e(r2);
        r2.h(this);
    L5:
        e r3 = this.h;
        Intrinsics.e(r3);
        return r3;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void Ha() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_but_slither");
        e0 r1 = getChannel();
        Integer r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.e();
    L6:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("room_id", r3);
        e0 r5 = getChannel();
        if (r5 == null) goto L13;
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 == null) goto L13;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L13;
        String r8 = r7.getId();
    L14:
        com.yy.yylite.commonbase.hiido.a r9 = r4.p("gid", r8);
        StringBuilder r10 = new StringBuilder();
        r10.append("");
        e0 r11 = getChannel();
        if (r11 == null) goto L19;
        d1 r12 = r11.t3();
        if (r12 == null) goto L19;
        r2 = Integer.valueOf(r12.d4());
    L19:
        r10.append(r2);
        i.O(r9.p("user_role", r10.toString()).p("scene_type", "2"));
        return;
    L13:
        r8 = null;
        goto L14
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.a
    @Nullable
    public d Kc(@NotNull String r7, long r8, @Nullable com.yy.hiyo.voice.base.offlinevoice.c r10) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        return new a(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().u0(e(), r7, r8, getChannel().t3().d4()), this, r8);
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.a
    @NotNull
    public Rect getRecordIconRect() {
        return new Rect();
    }

    @NotNull
    public final View jf(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return lf().j(r2, r3);
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.a
    public boolean k7() {
        return ((BottomPresenter) getPresenter(BottomPresenter.class)).Uf();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void m4(long r1) {
        b.a.a(this, r1);
    }

    public final void mf(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        this.j = r3;
        View r0 = this.i;
        if (r0 == null) goto L6;
        r3.setVisibility(0);
        r3.addView(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        kf();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void onFinish() {
        if (isDestroyed() == false) goto L6;
        m.e("VoiceChatPresenter", new RuntimeException("onFinish invalid"));
        return;
    L6:
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf().Z3();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void onPause() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_voice_stop_click");
        e0 r1 = getChannel();
        Integer r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.e();
    L6:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("room_id", r3);
        e0 r5 = getChannel();
        if (r5 == null) goto L13;
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 == null) goto L13;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L13;
        String r8 = r7.getId();
    L14:
        com.yy.yylite.commonbase.hiido.a r9 = r4.p("gid", r8);
        StringBuilder r10 = new StringBuilder();
        r10.append("");
        e0 r11 = getChannel();
        if (r11 == null) goto L19;
        d1 r12 = r11.t3();
        if (r12 == null) goto L19;
        r2 = Integer.valueOf(r12.d4());
    L19:
        r10.append(r2);
        i.O(r9.p("user_role", r10.toString()).p("scene_type", "2"));
        return;
    L13:
        r8 = null;
        goto L14
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void onStart() {
        if (isDestroyed() == false) goto L6;
        m.e("VoiceChatPresenter", new RuntimeException("onStart invalid"));
        return;
    L6:
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf().Jb();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.a
    public void q0() {
        com.yy.hiyo.voice.base.offlinevoice.a.C2438a.a(this);
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.b
    public void u1(long r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_but_click");
        e0 r1 = getChannel();
        Integer r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.e();
    L6:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("room_id", r3);
        e0 r5 = getChannel();
        if (r5 == null) goto L13;
        com.yy.hiyo.channel.base.service.plugin.a r7 = r5.R2();
        if (r7 == null) goto L13;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L13;
        String r9 = r8.getId();
    L14:
        com.yy.yylite.commonbase.hiido.a r10 = r4.p("gid", r9);
        StringBuilder r11 = new StringBuilder();
        r11.append("");
        e0 r12 = getChannel();
        if (r12 == null) goto L19;
        d1 r13 = r12.t3();
        if (r13 == null) goto L19;
        r2 = Integer.valueOf(r13.d4());
    L19:
        r11.append(r2);
        i.O(r10.p("user_role", r11.toString()).p("scene_type", "2").p("remain_time", "" + r6));
        return;
    L13:
        r9 = null;
        goto L14
    L5:
        r3 = null;
        goto L6
    }
}
