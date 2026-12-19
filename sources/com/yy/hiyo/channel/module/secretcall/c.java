package com.yy.hiyo.channel.module.secretcall;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.secretcall.SecretCallData;
import com.yy.hiyo.channel.secretcall.SecretCallMatchInfo;
import com.yy.hiyo.channel.secretcall.SecretCallStatus;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.secretcall.InviteType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final a g = null;

    @NotNull
    private final o a;

    @NotNull
    private final com.yy.hiyo.channel.secretcall.a b;

    @Nullable
    private com.yy.hiyo.channel.module.mini.m c;

    @NotNull
    private com.yy.hiyo.channel.module.secretcall.secretvoice.b d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a e;

    @NotNull
    private com.yy.appbase.util.m f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public c(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r4;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ISecretCallService::class.java)");
        com.yy.hiyo.channel.secretcall.a r1 = (com.yy.hiyo.channel.secretcall.a) r0;
        this.b = r1;
        this.d = new com.yy.hiyo.channel.module.secretcall.secretvoice.b(r4);
        com.yy.base.event.kvo.helper.a r2 = new com.yy.base.event.kvo.helper.a(this);
        this.e = r2;
        this.f = new com.yy.appbase.util.m();
        this.c = new com.yy.hiyo.channel.module.secretcall.secretmini.b(r4);
        r2.d(r1.a());
    }

    private final void a() {
        com.yy.base.logger.m.l("SecretCallPresenter", "bindOtherFollowStatus", new Object[0]);
        if (ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class) == null) goto L11;
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L7;
        RelationInfo r1 = r0.zE(this.b.fj());
    L8:
        if (r1 == null) goto L12;
        com.yy.base.logger.m.l("SecretCallPresenter", "bindOtherFollowStatus:info:" + r1, new Object[0]);
        this.e.e("SecretCallFollow", r1);
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L8
    }

    private final void d(long r3, boolean r5) {
        String r4 = new JSONObject(j0.k(new Pair[]{kotlin.o.a("uid", Long.valueOf(r3)), kotlin.o.a("follow", Boolean.valueOf(r5))})).toString();
        Intrinsics.checkNotNullExpressionValue(r4, "JSONObject(\n            …   )\n        ).toString()");
        com.yy.base.logger.m.l("SecretCallPresenter", "notifyWebFollowStatus: %s", new Object[]{r4});
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        ((h0) r6.U(h0.class)).Ih("", com.yy.appbase.web.h.w, r4);
    }

    private final void e() {
        String r0 = this.b.Ub();
        com.yy.base.logger.m.l("SecretCallPresenter", "notify secret call status json: %s", new Object[]{r0});
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((h0) r1.U(h0.class)).Ih("", com.yy.appbase.web.h.t, r0);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    private final void onFollowStatusChanged(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        RelationInfo r5 = (RelationInfo) r4;
        d(r5.getUid(), r5.isFollow());
    }

    public final void b() {
        com.yy.base.logger.m.l("SecretCallPresenter", "closeSpeaker", new Object[0]);
        this.d.e();
    }

    public final void c() {
        com.yy.base.logger.m.l("SecretCallPresenter", "destroy", new Object[0]);
        this.e.b("SecretCallFollow");
        com.yy.appbase.util.m r1 = this.f;
        Context r2 = this.a.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r1.b((Activity) r2);
        com.yy.hiyo.channel.module.mini.m r3 = this.c;
        if (r3 == null) goto L5;
        r3.Q3();
    L5:
        this.d.r(false);
        this.d.g();
    }

    public final void f() {
        com.yy.base.logger.m.l("SecretCallPresenter", "onStartSecretPage", new Object[0]);
        this.d.n();
    }

    public final void g() {
        com.yy.base.logger.m.l("SecretCallPresenter", "openSpeaker", new Object[0]);
        this.d.o();
    }

    public final void h(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "soundType");
        com.yy.base.logger.m.l("SecretCallPresenter", "playSound soundType:" + r4, new Object[0]);
        this.d.p(r4);
    }

    public final void i() {
        com.yy.base.logger.m.l("SecretCallPresenter", "resumeWebView", new Object[0]);
        com.yy.hiyo.channel.module.mini.m r0 = this.c;
        if (r0 == null) goto L6;
        r0.pB();
        return;
    }

    public final void j() {
        com.yy.base.logger.m.l("SecretCallPresenter", "startMatch", new Object[0]);
        this.d.j(true);
        a();
        com.yy.appbase.util.m r0 = this.f;
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.a((Activity) r1);
    }

    public final void k() {
        com.yy.base.logger.m.l("SecretCallPresenter", "stopMatch", new Object[0]);
        this.d.j(false);
        this.d.r(false);
        com.yy.appbase.util.m r0 = this.f;
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.b((Activity) r1);
    }

    public final void l(boolean r4) {
        com.yy.base.logger.m.l("SecretCallPresenter", "switchMic:" + r4, new Object[0]);
        this.d.r(r4);
    }

    @KvoMethodAnnotation(name = "kvo_secret_call_mini", sourceClass = SecretCallData.class)
    public final void updateMiniWindow(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.logger.m.l("SecretCallPresenter", "secret call mini show:" + this.b.a().getShowMiniWebView() + ' ', new Object[0]);
        if (this.b.a().getShowMiniWebView() == false) goto L7;
        com.yy.hiyo.channel.module.mini.m r4 = this.c;
        if (r4 == null) goto L11;
        r4.ah();
        return;
    L11:
        return;
    L7:
        com.yy.hiyo.channel.module.mini.m r5 = this.c;
        if (r5 == null) goto L13;
        r5.Q3();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_secret_call_status", sourceClass = SecretCallData.class)
    public final void updateWebNotifyFromService(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "eventIntent");
        SecretCallMatchInfo r11 = this.b.a().getMatchInfo();
        if (r11.getStatus() != SecretCallStatus.MATCH) goto L17;
        String r0 = this.b.a().getAcceptInfo().getChannelId();
        if (r11.getMatchPath() != 1) goto L13;
        if (r11.getInviteType() != InviteType.INVITE_PARTY.getValue()) goto L13;
        if (TextUtils.isEmpty(r0) == true) goto L13;
        v.r().d(com.yy.appbase.a.d.g, -1, -1, r0);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.p.c;
        Bundle r7 = new Bundle();
        r7.putInt("inviteType", r11.getInviteType());
        r7.putString("sid", r11.getSid());
        r7.putString("matchId", r11.getMatchId());
        r7.putLong("otherUid", r11.getOtherUid());
        r7.putLong("heartBeat", r11.getHeartBeat());
        r7.putString("backChannelId", r0);
        r1.setData(r7);
        v.r().v(r1);
        d.a.i(r11.getOtherUid(), "2", r0);
        return;
    L13:
        if (r11.getMatchPath() != 1) goto L17;
        if (r11.getInviteType() != InviteType.INVITE_PULLDOWN_POPUPS.getValue()) goto L17;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.p.c;
        Bundle r8 = new Bundle();
        r8.putInt("inviteType", r11.getInviteType());
        r8.putString("sid", r11.getSid());
        r8.putString("matchId", r11.getMatchId());
        r8.putLong("otherUid", r11.getOtherUid());
        r8.putLong("heartBeat", r11.getHeartBeat());
        r2.setData(r8);
        v.r().v(r2);
        d.a.i(r11.getOtherUid(), "1", r0);
    L17:
        e();
    }
}
