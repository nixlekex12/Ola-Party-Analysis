package com.yy.mediaservice;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import com.yy.yylite.commonbase.crash.CrashSdk;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class MediaRoom$join$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $audioOnly;
    final /* synthetic */ String $params;
    final /* synthetic */ String $token;
    final /* synthetic */ MediaRoom this$0;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.mediaservice.MediaRoom$join$1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2650a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2650a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.voice.debug.a.class, new C2650a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    MediaRoom$join$1(MediaRoom r1, boolean r2, String r3, String r4) {
        this.this$0 = r1;
        this.$audioOnly = r2;
        this.$params = r3;
        this.$token = r4;
        super(0);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$0();
    }

    private static final void invoke$lambda$0() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.A0));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MediaRoom.E0(this.this$0).c();
        MediaRoom.G0(this.this$0).c(this.this$0);
        MediaRoom r0 = this.this$0;
        if (this.$audioOnly == false) goto L5;
        int r1 = MediaRoomConfig.b.d();
    L6:
        r0.v1(r1);
        if (this.$audioOnly == false) goto L9;
        this.this$0.setRoomMode(1);
    L9:
        com.yy.base.taskexecutor.u.W(new i0());
        String r2 = this.$params;
        if (r2 == null) goto L12;
        this.this$0.setParameters(r2);
    L12:
        MediaRoom.I0(this.this$0).start("");
        com.yy.mediaservice.rtccomponent.d r3 = MediaRoom.C0(this.this$0);
        if (r3 == null) goto L15;
        r3.a(MediaRoom.K0(this.this$0), MediaRoom.D0(this.this$0), this.$token);
    L15:
        com.yy.mediaservice.rtccomponent.c r4 = MediaRoom.s0(this.this$0);
        if (r4 == null) goto L18;
        r4.enableAudioDataIndication(false);
    L18:
        com.yy.mediaservice.rtccomponent.c r5 = MediaRoom.s0(this.this$0);
        if (r5 == null) goto L21;
        r5.enableRenderPcmDataCallBack(false, -1, -1);
    L21:
        com.yy.mediaservice.rtccomponent.c r6 = MediaRoom.s0(this.this$0);
        if (r6 == null) goto L24;
        r6.setAudioVolumeIndication(500, 16, 16, 3);
    L24:
        com.yy.mediaservice.rtccomponent.c r7 = MediaRoom.s0(this.this$0);
        if (r7 == null) goto L28;
        r7.enableCaptureVolumeIndication(500, 16, 16, 3);
    L28:
        if (this.$audioOnly == true) goto L30;
        CrashSdk.INSTANCE.addExtend("isUserLiving", "false");
    L34:
        if (com.yy.base.utils.g.e() == false) goto L37;
        final MediaRoom r8 = this.this$0;
        ServiceManagerProxy.b(new a(new AnonymousClass3(r8)));
        return;
    L37:
        return;
    L30:
        this.this$0.I(1, 0);
        this.this$0.L();
        com.yy.mediaservice.rtccomponent.c r9 = MediaRoom.s0(this.this$0);
        if (r9 == null) goto L34;
        r9.stopLocalAudioStream(false);
        goto L34
    L5:
        r1 = 0;
        goto L6
    }
}
