package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.app.Dialog;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MediaData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.GameComponentHandler;
import com.yy.hiyo.game.base.GameAvatorLocationBean;
import com.yy.hiyo.game.base.RoomUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.widget.GameWebPanel;
import com.yy.hiyo.game.base.wrapper.IGameWrapper;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.weight.image.RoundImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class AbsGamePlayPresenter extends IGamePlayPresenter implements j1, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a.InterfaceC1667a {

    @NotNull
    public static final a w = null;

    @Nullable
    private IGameWrapper h;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.h i;

    @NotNull
    private final GameComponentHandler j;

    @NotNull
    private final GameInnerStatus k;

    @NotNull
    private final i0 l;

    @Nullable
    private GameInfo m;
    private final com.yy.base.taskexecutor.j n;

    @NotNull
    private final androidx.lifecycle.t<List<GameAvatorLocationBean>> o;

    @NotNull
    private final androidx.lifecycle.t<GameAvatorLocationBean> p;
    private boolean q;

    @NotNull
    private final com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a r;

    @NotNull
    private final com.yy.base.event.kvo.helper.a s;

    @NotNull
    private final com.yy.hiyo.game.service.callback.t t;

    @NotNull
    private final com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide.a u;

    @NotNull
    private final c v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b implements com.yy.hiyo.game.service.callback.t {

        @Nullable
        private final WeakReference<com.yy.hiyo.game.service.callback.t> a;

        public b(@NotNull com.yy.hiyo.game.service.callback.t r2) {
            Intrinsics.checkNotNullParameter(r2, "roomGameBridge");
            this.a = new WeakReference(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void A0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.A0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void B0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.B0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void C0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.C0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void D0(@Nullable IComGameCallAppCallBack r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.D0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void E0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.E0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void F0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.F0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void G0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.G0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void H0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.H0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void I0(@Nullable IComGameCallAppCallBack r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.I0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void J0(int r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.J0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void K0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.K0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void L0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.L0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void M0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.M0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void N0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.N0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void O0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.O0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void P0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.P0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Q0(@Nullable IComGameCallAppCallBack r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.Q0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void R0(@NotNull CocosProxyType r2, @NotNull String r3, @NotNull IComGameCallAppCallBack r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "type");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r4, "callback");
            Intrinsics.checkNotNullParameter(r5, "gameCallAppType");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.R0(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void S0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.S0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void T0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "json");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.T0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void U0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.U0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void V0() {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.V0();
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void W0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.W0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void X0() {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.X0();
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Y0(@Nullable IComGameCallAppCallBack r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.Y0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Z0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.Z0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void a1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.a1(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void b1(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.b1(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void c1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.c1(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void d1(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "json");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.d1(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void e1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.e1(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void f1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.f1(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void g1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.g1(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        @Nullable
        public com.yy.hiyo.game.service.callback.a h1() {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return null;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 != null) goto L8;
            return null;
        L8:
            return r1.h1();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void j0() {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.j0();
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void k0(long r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.k0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void l0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, "json");
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.l0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void m0(@Nullable IComGameCallAppCallBack r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.m0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void n0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.n0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        @Nullable
        public com.yy.hiyo.game.service.callback.interactiveGame.a o0() {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return null;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 != null) goto L8;
            return null;
        L8:
            return r1.o0();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void p0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.p0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void q0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.q0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void r0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.r0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void s0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.s0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void t0(@Nullable String r2, @Nullable IComGameCallAppCallBack r3) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.t0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void u0(@NotNull GameInfo r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "gameInfo");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.u0(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void v0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.v0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void w0(@Nullable String r2) {
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.w0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void x0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.x0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void y0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.y0(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void z0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "callback");
            WeakReference<com.yy.hiyo.game.service.callback.t> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.hiyo.game.service.callback.t r1 = r0.get();
            if (r1 == null) goto L9;
            r1.z0(r2, r3);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ AbsGamePlayPresenter a;

        c(AbsGamePlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r3, @Nullable ChannelDetailInfo r4, @Nullable com.yy.hiyo.channel.base.bean.x r5) {
            if (r3 == true) goto L4;
            return;
        L4:
            if (this.a.vf() == null) goto L8;
            IGameWrapper r6 = this.a.vf();
            Intrinsics.e(r6);
            r6.appNotifyGame(0, AppNotifyGameDefine.NotifyReEnterChannel, null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class d implements com.yy.framework.core.ui.dialog.frame.f {

        @Nullable
        private YYTextView a;

        @Nullable
        private YYTextView b;

        @Nullable
        private RoundImageView c;
        final /* synthetic */ GameInfo d;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h f;

        d(GameInfo r1, com.yy.framework.core.ui.dialog.frame.h r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void a(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
            b(r0, r1);
        }

        private static final void b(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$manager");
            r0.a();
        }

        private final void c(View r2) {
            this.c = (RoundImageView) r2.findViewById(R.id.content_img);
            this.b = (YYTextView) r2.findViewById(R.id.content_title);
            this.a = (YYTextView) r2.findViewById(R.id.content_text);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@NotNull Dialog r3) {
            Intrinsics.checkNotNullParameter(r3, "dialog");
            r3.setContentView(R.layout.seat_game_rule_channel);
            r3.setCanceledOnTouchOutside(true);
            r3.setCancelable(true);
            View r4 = r3.findViewById(R.id.rule_container);
            Intrinsics.checkNotNullExpressionValue(r4, "ruleView");
            c(r4);
            View r5 = r4.findViewById(R.id.close_icon);
            final com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
            r5.setOnClickListener(new v(r0));
            YYTextView r6 = this.b;
            Intrinsics.e(r6);
            r6.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
            YYTextView r7 = this.b;
            Intrinsics.e(r7);
            r7.setText(this.d.getGname());
            if (com.yy.base.utils.r.f(this.d.getGameRuleList()) == true) goto L6;
            com.yy.base.imageloader.g.Q(this.c, this.d.getGameRuleList().get(0).getBgUrl());
            YYTextView r8 = this.a;
            Intrinsics.e(r8);
            r8.setMovementMethod(new ScrollingMovementMethod());
            YYTextView r9 = this.a;
            Intrinsics.e(r9);
            r9.setText(this.d.getGameRuleList().get(0).getContent());
            return;
        }
    }

    public static final class e implements com.yy.appbase.service.web.d {
        final /* synthetic */ AbsGamePlayPresenter a;
        final /* synthetic */ GameWebPanel b;

        e(AbsGamePlayPresenter r1, GameWebPanel r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            this.a.ef().getPanelLayer().jc(this.b, true);
            this.b.destroy();
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            com.yy.appbase.service.web.c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    static {
        w = new a(null);
    }

    public AbsGamePlayPresenter() {
        this.j = new GameComponentHandler();
        this.k = new GameInnerStatus();
        this.l = new i0();
        this.n = com.yy.base.taskexecutor.u.k();
        this.o = new androidx.lifecycle.t();
        this.p = new androidx.lifecycle.t();
        this.r = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a(this);
        this.s = new com.yy.base.event.kvo.helper.a(this);
        this.t = new AbsGamePlayPresenter$roomGameBridge$1(this);
        this.u = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.guide.a(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.a(this));
        this.v = new c(this);
    }

    private final String Cf() {
        if (this.m == null) goto L9;
        Object[] r0 = new Object[2];
        r0[0] = e();
        GameInfo r2 = this.m;
        if (r2 == null) goto L7;
        String r3 = r2.gid;
    L8:
        r0[1] = r3;
        return p1.p("tk_%s_%s", r0);
    L7:
        r3 = null;
        goto L8
    L9:
        return "";
    }

    private final void Df() {
        ef().getPanelLayer().jc(this.u.b(), false);
    }

    private static final void Ff(AbsGamePlayPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Df();
    }

    private final void Hf(final String r3, final boolean r4) {
        this.n.execute(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.b(r3, this, r4), 0);
    }

    private static final void If(String r6, final AbsGamePlayPresenter r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "$json");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.base.logger.m.o();
        final List r1 = com.yy.base.utils.json.a.i(r6, GameAvatorLocationBean.class);     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r1, "parseJsonList(json, Game…LocationBean::class.java)");     // Catch: Exception -> L22
        if (r7.isDestroyed() == true) goto L18;
        Iterator r2 = r1.iterator();     // Catch: Exception -> L22
    L7:
        if (r2.hasNext() == false) goto L18;
        GameAvatorLocationBean r3 = (GameAvatorLocationBean) r2.next();     // Catch: Exception -> L22
        if (com.yy.base.utils.e0.i() == false) goto L16;
        if (r3.getPointx() <= 0) goto L16;
        if (r3.getPointx() >= a1.f().m()) goto L16;
        r3.setPointx(-(a1.f().m() - r3.getPointx()));     // Catch: Exception -> L22
    L16:
        if (r3.isTransform() == false) goto L7;
        r3.setPointy(r3.getPointy() + ((RoomGamePresenter) r7.getPresenter(RoomGamePresenter.class)).cg());     // Catch: Exception -> L22
    L18:
        if (r8 == true) goto L20;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.c(r7, r1));     // Catch: Exception -> L22
        return;
    L20:
        final GameAvatorLocationBean r9 = (GameAvatorLocationBean) com.yy.base.utils.json.a.j(r6, GameAvatorLocationBean.class);     // Catch: Exception -> L22
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.d(r7, r9));     // Catch: Exception -> L22
        return;
    L22:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    private static final void Jf(AbsGamePlayPresenter r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$list");
        r2.o.q(r3);
        if (r2.B() != 102) goto L8;
        com.yy.hiyo.channel.service.bocaigame.b r4 = (com.yy.hiyo.channel.service.bocaigame.b) r2.getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class);
        if (r4 == null) goto L9;
        r4.Th(r3);
        return;
    L9:
        return;
    }

    private static final void Kf(AbsGamePlayPresenter r1, GameAvatorLocationBean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p.q(r2);
    }

    private final void Lf(List<? extends MicStatusBean> r2, IComGameCallAppCallBack r3) {
        IGameWrapper r0 = this.h;
        if (r0 == null) goto L6;
        r0.onMicListStatusCallback(r2, r3);
        return;
    }

    public static /* synthetic */ void lf(AbsGamePlayPresenter r0, GameAvatorLocationBean r1) {
        Kf(r0, r1);
    }

    public static /* synthetic */ void mf(String r0, AbsGamePlayPresenter r1, boolean r2) {
        If(r0, r1, r2);
    }

    public static /* synthetic */ void nf(AbsGamePlayPresenter r0) {
        Ff(r0);
    }

    public static /* synthetic */ void pf(AbsGamePlayPresenter r0, List r1) {
        Jf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.h qf(AbsGamePlayPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ String rf(AbsGamePlayPresenter r0) {
        return r0.Cf();
    }

    public static final /* synthetic */ void sf(AbsGamePlayPresenter r0, String r1, boolean r2) {
        r0.Hf(r1, r2);
    }

    public static final /* synthetic */ void tf(AbsGamePlayPresenter r0, List r1, IComGameCallAppCallBack r2) {
        r0.Lf(r1, r2);
    }

    @Nullable
    public final GameInfo Af() {
        return this.m;
    }

    @NotNull
    protected final List<MicStatusBean> Bf() {
        List<m1> r0 = getChannel().T2().Af();
        if (r0 == null) goto L5;
        ArrayList r1 = new ArrayList(r0);
    L6:
        ArrayList r2 = new ArrayList();
        if (r1.isEmpty() == true) goto L18;
        int r3 = r1.size();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L18;
        m1 r5 = (m1) r1.get(r4);
        long r6 = r5.c;
        Long r9 = Long.valueOf(r5.b);
        if (com.yy.hiyo.channel.base.e0.f(r6) == false) goto L14;
        int r7 = 1;
    L17:
        MicStatusBean r8 = new MicStatusBean(r9, r7);
        r8.setIndex(r5.a);
        r2.add(r8);
        r4 = r4 + 1;
        goto L9
    L14:
        if (com.yy.hiyo.channel.base.e0.e(r6) == false) goto L16;
        r7 = 2;
        goto L17
    L16:
        r7 = 0;
    L18:
        int r10 = 8 - r2.size();
        if (r10 <= 0) goto L23;
        int r11 = 0;
    L21:
        if (r11 >= r10) goto L23;
        r2.add(new MicStatusBean(0L, 0));
        r11 = r11 + 1;
    L23:
        return r2;
    L5:
        r1 = new ArrayList();
        goto L6
    }

    public boolean Ef(long r4) {
        if (getChannel().t3().O(r4) == true) goto L9;
        if (Ze().baseInfo.roomShowType == 2) goto L7;
    L11:
        return false;
    L7:
        if (Ze().baseInfo.showUid != r4) goto L11;
    L9:
        if (getChannel().T2().X1(r4) == false) goto L11;
        return true;
    }

    protected final void Gf() {
        RoomUserInfo r0 = new RoomUserInfo();
        r0.setCanControlGame(Ef(com.yy.appbase.account.b.n()));
        r0.setOwner(getChannel().t3().S1());
        r0.setUid(com.yy.appbase.account.b.n());
        this.r.b(r0);
    }

    protected final void Mf(@NotNull List<? extends MicStatusBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "micStatusList");
        IGameWrapper r0 = this.h;
        if (r0 == null) goto L6;
        r0.onMicListStatusChange(r2);
        return;
    }

    protected void Nf(@NotNull Map<Long, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "speakList");
        IGameWrapper r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.onUserSpeakStatus(r2);
        return;
    }

    public void Of(@Nullable f0 r2) {
        this.l.d(r2);
    }

    public final void Pf(@Nullable IGameWrapper r1) {
        this.h = r1;
    }

    public final void Qf(@Nullable GameInfo r1) {
        this.m = r1;
    }

    public void Rf(@Nullable GameInfo r4) {
        com.yy.framework.core.ui.l r5 = this.u.a(getContext(), r4, e());
        Intrinsics.checkNotNullExpressionValue(r5, "mGameGuideHandler.create…      channelId\n        )");
        ef().getPanelLayer().xc(r5, false);
    }

    protected void Sf(@Nullable String r3) {
        if (com.yy.base.utils.r.e(r3) == false) goto L5;
        return;
    L5:
        GameWebPanel r0 = new GameWebPanel(getContext());
        r0.loadUrl(r3, new e(this, r0));
        ef().getPanelLayer().xc(r0, true);
    }

    @Nullable
    protected final FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    @NotNull
    public com.yy.hiyo.game.service.callback.t getRoomGameBridge() {
        return new b(this.t);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    @NotNull
    public androidx.lifecycle.t<List<GameAvatorLocationBean>> getSeatLocationBeanList() {
        return this.o;
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    @Nullable
    public androidx.lifecycle.t<GameAvatorLocationBean> getSeatLongClickLocationBean() {
        return this.p;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        this.s.d(r4.getChannel().D3().E8());
        getChannel().T2().o2(this);
        FragmentActivity r5 = r4.getContext();
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        this.i = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.h(r5, (com.yy.hiyo.share.base.c) r1.U(com.yy.hiyo.share.base.c.class));
        getChannel().R2().Y2(this.v);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.s.a();
        getChannel().T2().Q6(this);
        getChannel().R2().k1(this.v);
        this.l.b();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onHide() {
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "onHide", new Object[0]);
        IGameWrapper r0 = this.h;
        if (r0 == null) goto L6;
        r0.onHide(getChannel().R2().yf().getPluginId());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r3) {
        Mf(Bf());
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "onSeatUpdate", new Object[0]);
        if (this.q == Ef(com.yy.appbase.account.b.n())) goto L6;
        this.q = Ef(com.yy.appbase.account.b.n());
        Gf();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onShow() {
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "onShow", new Object[0]);
        IGameWrapper r0 = this.h;
        if (r0 == null) goto L6;
        r0.onShow(getChannel().R2().yf().getPluginId());
        return;
    }

    @KvoMethodAnnotation(name = MediaData.kvo_listUpdated, sourceClass = MediaData.class, thread = 1)
    public void onSpeakListChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.MediaData");
        HashMap<Long, Boolean> r4 = ((MediaData) r3).getSpeakList();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<KvoSource>() as MediaData).speakList");
        Nf(r4);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void showGameRule(@Nullable GameInfo r3) {
        if (r3 != null) goto L5;
        com.yy.base.featurelog.d.a("FTVoiceRoom", "showGameRule error,game info null", new Object[0]);
        return;
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        r0.x(new d(r3, r0));
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void showGameRuleViewPage(@Nullable GameInfo r1) {
        Rf(r1);
    }

    public void uf(@Nullable f0 r2) {
        this.l.a(r2);
    }

    @Nullable
    public final IGameWrapper vf() {
        return this.h;
    }

    @NotNull
    protected final GameComponentHandler wf() {
        return this.j;
    }

    @NotNull
    public final GameInnerStatus xf() {
        return this.k;
    }

    @NotNull
    protected final com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a yf() {
        return this.r;
    }

    @NotNull
    public final i0 zf() {
        return this.l;
    }
}
