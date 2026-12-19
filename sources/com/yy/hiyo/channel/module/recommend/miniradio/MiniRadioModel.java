package com.yy.hiyo.channel.module.recommend.miniradio;

import android.content.Context;
import com.hiyo.grace.v1;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.ui.dialog.n0;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ReportParamBean;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECode;
import net.ihago.room.api.rrec.GetRadioChannelReq;
import net.ihago.room.api.rrec.GetRadioChannelRes;
import net.ihago.room.api.rrec.GetRadioPostReq;
import net.ihago.room.api.rrec.GetRadioPostRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MiniRadioModel {
    private long a;

    @Nullable
    private a b;
    private boolean c;

    @DontProguardClass
    private final class ReportData {

        @Nullable
        private String sessionId;
        final /* synthetic */ MiniRadioModel this$0;

        public ReportData(MiniRadioModel r1) {
            this.this$0 = r1;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }

        public final void setSessionId(@Nullable String r1) {
            this.sessionId = r1;
        }
    }

    public interface a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioModel$a$a, reason: collision with other inner class name */
        public static final class C1439a {
            public static void a(@NotNull a r0, @Nullable com.yy.hiyo.channel.module.recommend.miniradio.b r1, long r2) {
            }

            public static void b(@NotNull a r0, @Nullable List<String> r1) {
            }
        }

        void b(long r1, @Nullable String r3);

        void onSuccess(@Nullable List<String> r1);

        void vg(@Nullable com.yy.hiyo.channel.module.recommend.miniradio.b r1, long r2);
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetRadioPostRes> {
        final /* synthetic */ MiniRadioModel d;

        b(MiniRadioModel r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(MiniRadioModel r0) {
            q(r0);
        }

        public static /* synthetic */ void n(MiniRadioModel r0, int r1) {
            p(r0, r1);
        }

        private static final void p(MiniRadioModel r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            a r4 = MiniRadioModel.b(r2);
            if (r4 == null) goto L6;
            r4.b(r3, x0.k(R.string.tips_network_error));
            return;
        }

        private static final void q(MiniRadioModel r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            a r4 = MiniRadioModel.b(r3);
            if (r4 == null) goto L6;
            r4.b(-1, x0.k(R.string.tips_network_timeout));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @NotNull String r4, final int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "getRandomAvatar 结果:%s", new Object[]{Integer.valueOf(r5)});
            final MiniRadioModel r6 = this.d;
            com.yy.base.taskexecutor.u.W(new j(r6, r5));
            MiniRadioModel.d(this.d, false);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "getRandomAvatar 结果: timeout", new Object[0]);
            final MiniRadioModel r0 = this.d;
            com.yy.base.taskexecutor.u.W(new i(r0));
            MiniRadioModel.d(this.d, false);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRadioPostRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetRadioPostRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.l(r7, r8, r10);
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "getRandomAvatar code:%s", new Object[]{Long.valueOf(r8)});
            if (r8 != ECode.EOK.getValue()) goto L7;
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "getRandomAvatar size:%s", new Object[]{Integer.valueOf(r7.img_urls.size())});
            a r9 = MiniRadioModel.b(this.d);
            if (r9 == null) goto L10;
            r9.onSuccess(r7.img_urls);
        L10:
            MiniRadioModel.d(this.d, false);
            return;
        L7:
            a r11 = MiniRadioModel.b(this.d);
            if (r11 == null) goto L10;
            r11.b(r8, r10);
            goto L10
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetRadioChannelRes> {
        final /* synthetic */ MiniRadioModel d;

        c(MiniRadioModel r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(MiniRadioModel r0) {
            q(r0);
        }

        public static /* synthetic */ void n(MiniRadioModel r0, int r1) {
            p(r0, r1);
        }

        private static final void p(MiniRadioModel r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            a r4 = MiniRadioModel.b(r2);
            if (r4 == null) goto L6;
            r4.b(r3, x0.k(R.string.tips_network_error));
            return;
        }

        private static final void q(MiniRadioModel r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            a r4 = MiniRadioModel.b(r3);
            if (r4 == null) goto L6;
            r4.b(-1, x0.k(R.string.tips_network_timeout));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @NotNull String r4, final int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "matchPeople 结果:%s", new Object[]{Integer.valueOf(r5)});
            final MiniRadioModel r6 = this.d;
            com.yy.base.taskexecutor.u.W(new k(r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "matchPeople 结果: timeout", new Object[0]);
            final MiniRadioModel r0 = this.d;
            com.yy.base.taskexecutor.u.W(new l(r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRadioChannelRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetRadioChannelRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.l(r7, r8, r10);
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "matchPeople code:%s", new Object[]{Long.valueOf(r8)});
            if (r8 != ECode.EOK.getValue()) goto L8;
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "roomid:%s,userid:%s", new Object[]{r7.rid, r7.user.uid});
            com.yy.hiyo.channel.module.recommend.miniradio.b r9 = new com.yy.hiyo.channel.module.recommend.miniradio.b(r7.rid, r7.token, com.yy.hiyo.channel.module.recommend.miniradio.b.d.a(r7.user));
            a r11 = MiniRadioModel.b(this.d);
            if (r11 == null) goto L16;
            r11.vg(r9, System.currentTimeMillis() - MiniRadioModel.c(this.d));
            return;
        L16:
            return;
        L8:
            if (r8 != ECode.ENotFountRadioRoom.getValue()) goto L12;
            a r12 = MiniRadioModel.b(this.d);
            if (r12 == null) goto L18;
            r10 = x0.k(R.string.match_fail);
        L14:
            r12.b(r8, r10);
            return;
        L18:
            return;
        L12:
            r12 = MiniRadioModel.b(this.d);
            if (r12 != null) goto L14;
        }
    }

    public static final class d implements INetOriginRespStringCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b;
        final /* synthetic */ String c;

        public static final class a implements n0.i {
            final /* synthetic */ String a;

            a(String r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.n0.i
            public void a() {
                RoomTrack.INSTANCE.reportPopBlankClick(this.a);
            }

            @Override // com.yy.appbase.ui.dialog.n0.i
            public void b() {
            }
        }

        public static final class b extends com.google.gson.reflect.a<BaseResponseBean<ReportData>> {
            b() {
            }
        }

        d(Context r1, com.yy.framework.core.ui.dialog.frame.h r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(String r0, Context r1, com.yy.framework.core.ui.dialog.frame.h r2, String r3) {
            e(r0, r1, r2, r3);
        }

        public static /* synthetic */ void b(Context r0) {
            f(r0);
        }

        public static /* synthetic */ void c(com.yy.framework.core.ui.dialog.frame.h r0, String r1) {
            g(r0, r1);
        }

        public static /* synthetic */ void d(Context r0) {
            h(r0);
        }

        private static final void e(String r3, final Context r4, final com.yy.framework.core.ui.dialog.frame.h r5, final String r6) {
            Intrinsics.checkNotNullParameter(r3, "$response");
            BaseResponseBean r7 = (BaseResponseBean) com.yy.base.utils.json.a.l(r3, new b().getType());
            if (r7 != null) goto L7;
            com.yy.base.taskexecutor.u.W(new n(r4));
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report response null", new Object[0]);
            return;
        L7:
            if (r7.isSuccess() == false) goto L9;
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report success", new Object[0]);
            com.yy.base.taskexecutor.u.W(new o(r5, r6));
            return;
        L9:
            com.yy.base.taskexecutor.u.W(new p(r4));
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report error，code:%s, message:%s", new Object[]{Integer.valueOf(r7.code), r7.message});
        }

        private static final void f(Context r2) {
            ToastUtils.m(r2, R.string.network_error, 0);
        }

        private static final void g(com.yy.framework.core.ui.dialog.frame.h r2, String r3) {
            n0 r0 = new n0(R.drawable.img_im_report_success);
            r0.l(new a(r3));
            if (r2 == null) goto L6;
            r2.y(r0);
            return;
        }

        private static final void h(Context r2) {
            ToastUtils.m(r2, R.string.network_error, 0);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report request error = " + r3, new Object[0]);
            ToastUtils.m(this.a, R.string.network_error, 0);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull final String r6, @NotNull BaseResponseBean<String> r7, int r8) {
            Intrinsics.checkNotNullParameter(r6, "response");
            Intrinsics.checkNotNullParameter(r7, "res");
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report request sucess = " + r6, new Object[0]);
            if (com.yy.base.utils.r.e(r6) == true) goto L12;
            com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report response:%s", new Object[]{r6});
            final Context r0 = this.a;     // Catch: Exception -> L7
            final com.yy.framework.core.ui.dialog.frame.h r2 = this.b;     // Catch: Exception -> L7
            final String r3 = this.c;     // Catch: Exception -> L7
            com.yy.base.taskexecutor.u.q(new m(r6, r0, r2, r3));     // Catch: Exception -> L7
            return;
        L7:
            e = move-exception;
            com.yy.base.featurelog.d.a("FTVoiceRoomMiniRadio", "parse json error:%s", new Object[]{e.toString()});
            return;
        }
    }

    public MiniRadioModel(@Nullable a r1) {
        this.b = r1;
    }

    public static /* synthetic */ void a(ReportParamBean r0, Context r1, com.yy.framework.core.ui.dialog.frame.h r2, String r3) {
        h(r0, r1, r2, r3);
    }

    public static final /* synthetic */ a b(MiniRadioModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ long c(MiniRadioModel r2) {
        return r2.a;
    }

    public static final /* synthetic */ void d(MiniRadioModel r0, boolean r1) {
        r0.c = r1;
    }

    private static final void h(ReportParamBean r4, Context r5, com.yy.framework.core.ui.dialog.frame.h r6, String r7) {
        Intrinsics.checkNotNullParameter(r4, "$bean");
        String r8 = com.yy.base.utils.json.a.o(r4);
        String r0 = UriProvider.s0() + "/inform_against/submit";
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "send report request, json:%s,url:%s", new Object[]{r8, r0});
        HttpUtil.postString().url(r0).content(r8).execute(new d(r5, r6, r7));
    }

    public final void e() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "getRandomAvatar, isFetching=%s", new Object[]{Boolean.valueOf(this.c)});
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        com.yy.hiyo.proto.r.o().M(new GetRadioPostReq.Builder().build(), new b(this));
    }

    public final void f() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "matchPeople", new Object[0]);
        this.a = System.currentTimeMillis();
        GetRadioChannelReq r0 = new GetRadioChannelReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new c(this));
    }

    public final void g(@Nullable final Context r4, @Nullable final com.yy.framework.core.ui.dialog.frame.h r5, @Nullable Long r6, @Nullable final String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        final ReportParamBean r0 = new ReportParamBean();
        r0.type = 11;
        Intrinsics.e(r6);
        r0.reportedUid = r6.longValue();
        r0.roomId = r7;
        r0.reportedUserName = r8;
        r0.reportedAvatarUrl = r9;
        r0.reportUserName = r10;
        r0.ip = com.yy.base.utils.network.g.u();
        r0.mac = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        r0.makeSign();
        com.yy.base.taskexecutor.u.q(new h(r0, r4, r5, r7));
    }
}
