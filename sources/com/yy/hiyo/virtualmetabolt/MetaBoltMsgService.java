package com.yy.hiyo.virtualmetabolt;

import android.os.Message;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.metabolt.IMTBLogCallback;
import com.metabolt.MTBMsgDelegate;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class MetaBoltMsgService implements com.yy.hiyo.virtualmetaboltbase.d, com.yy.hiyo.game.utils.c.InterfaceC1871c, IMTBLogCallback {

    @NotNull
    public static final a Companion = null;

    @NotNull
    public static final String TAG = "MetaBoltMsgService";

    @NotNull
    private String mSessionId;

    @NotNull
    private b msgSender;

    @Nullable
    private MTBMsgDelegate.MTBReceiver receiver;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements MTBMsgDelegate.MTBSender {

        @NotNull
        private String a;

        @NotNull
        private String b;

        public b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mSessionId");
            this.a = r2;
            this.b = "";
        }

        private final void a(String r3, int r4, String r5) {
            com.yy.hiyo.game.service.callback.p r0 = ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).qc(this.a);
            if (r0 == null) goto L6;
            Message r1 = Message.obtain();
            r1.what = r4;
            r1.obj = r5;
            r1.arg1 = 1;
            Unit r6 = Unit.a;
            Intrinsics.checkNotNullExpressionValue(r1, "obtain().apply {\n       …_CALL_UNITY\n            }");
            r0.b(r3, r1);
            return;
        }

        private final String b(String r3, int r4, String r5) {
            com.yy.hiyo.game.service.callback.p r0 = ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).qc(this.a);
            if (r0 == null) goto L6;
            Message r1 = Message.obtain();
            r1.what = r4;
            r1.obj = r5;
            r1.arg1 = 1;
            Unit r6 = Unit.a;
            Intrinsics.checkNotNullExpressionValue(r1, "obtain().apply {\n       …L_UNITY\n                }");
            return r0.a(r3, r1);
        L6:
            return "";
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void d(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "sessionId");
            com.yy.base.logger.m.l(MetaBoltMsgService.TAG, "setSessionId sessionId:" + r4, new Object[0]);
            this.a = r4;
        }

        @Override // com.metabolt.MTBMsgDelegate.MTBSender
        public void sendMsgAsync(int r3, int r4, @Nullable String r5) {
            if (r3 != 0) goto L4;
            if (r5 == null) goto L11;
            com.yy.hiyo.game.framework.engine.c.a.c(this.b, r4, r5, r3);
            return;
        L11:
            return;
        L4:
            if (r3 != 1) goto L12;
            a(this.b, r4, r5);
            return;
        }

        @Override // com.metabolt.MTBMsgDelegate.MTBSender
        @NotNull
        public String sendMsgSync(int r3, int r4, @Nullable String r5) {
            if (r3 != 0) goto L4;
            if (r5 != null) goto L10;
            return "";
        L10:
            return com.yy.hiyo.game.framework.engine.c.a.d(this.b, r4, r5, r3);
        L4:
            if (r3 == 1) goto L7;
            return "";
        L7:
            return b(this.b, r4, r5);
        }
    }

    static {
        Companion = new a(null);
    }

    public MetaBoltMsgService() {
        this.mSessionId = "";
        this.msgSender = new b("");
    }

    public void destroyMsg() {
        com.metabolt.b.c();
    }

    @NotNull
    public final String getMSessionId() {
        return this.mSessionId;
    }

    @NotNull
    public final b getMsgSender() {
        return this.msgSender;
    }

    @Nullable
    public final MTBMsgDelegate.MTBReceiver getReceiver() {
        return this.receiver;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.d
    public void initMsgRegister(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "handlerId");
        com.yy.base.logger.m.l(TAG, "initMsgRegister", new Object[0]);
        this.msgSender.c(r4);
        this.receiver = com.metabolt.b.a(this.msgSender);
    }

    @Override // com.metabolt.IMTBLogCallback
    public void onMTBLog(int r6, @Nullable String r7, @Nullable String r8) {
        if (r6 != 0) goto L5;
        com.yy.base.logger.m.u("MetaBoltMsgService_GAME", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8);
        return;
    L5:
        if (r6 != 2) goto L7;
        com.yy.base.logger.m.l("MetaBoltMsgService_GAME", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    L7:
        if (r6 != 3) goto L9;
        com.yy.base.logger.m.w("MetaBoltMsgService_GAME", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    L9:
        if (r6 != 4) goto L19;
        com.yy.base.logger.m.d("MetaBoltMsgService_GAME", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.utils.c.InterfaceC1871c
    public void register() {
        com.yy.base.logger.m.l(TAG, "register", new Object[0]);
        com.metabolt.b.b(this);
        initMsgRegister("GAME_TO_APP_HANDLER");
    }

    @NotNull
    public String sendMsgSyncToMetaBolt(int r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        MTBMsgDelegate.MTBReceiver r0 = this.receiver;
        if (r0 == null) goto L5;
        String r5 = r0.onRecvMsgSync(r2, r3, r4);
    L6:
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5;
    L5:
        r5 = null;
        goto L6
    }

    public void sendMsgToMetaBolt(int r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        MTBMsgDelegate.MTBReceiver r0 = this.receiver;
        if (r0 == null) goto L6;
        r0.onRecvMsgAsync(r2, r3, r4);
        return;
    }

    public final void setMSessionId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mSessionId = r2;
    }

    public final void setMsgSender(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.msgSender = r2;
    }

    public final void setReceiver(@Nullable MTBMsgDelegate.MTBReceiver r1) {
        this.receiver = r1;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.d
    public void setSessionId(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        com.yy.base.logger.m.l(TAG, "setSessionId sessionId:" + r4, new Object[0]);
        this.mSessionId = r4;
        this.msgSender.d(r4);
    }
}
