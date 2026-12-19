package com.yy.hiyo.user.profile.userlevel;

import android.text.TextUtils;
import biz.ShareEvent;
import biz.ShareEventType;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.cevent.EventType;
import net.ihago.money.api.cevent.PublishReq;
import net.ihago.money.api.cevent.PublishRes;
import net.ihago.money.api.cevent.Source;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoReq;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoRes;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataReq;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    public static final a a = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.userlevel.f$a$a, reason: collision with other inner class name */
        public static final class C2424a extends k<GetUserLevelInfoRes> {
            final /* synthetic */ b g;

            C2424a(b r1) {
                this.g = r1;
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                x((GetUserLevelInfoRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(@NotNull String r4, int r5) {
                Intrinsics.checkNotNullParameter(r4, "reason");
                m.l("UserLevelModel", "fetchLevelInfo error: " + r4 + ", " + r5, new Object[0]);
                b r0 = this.g;
                if (r0 == null) goto L6;
                r0.onError(r5, r4);
                return;
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                x((GetUserLevelInfoRes) r1, r2, r4);
            }

            public void x(@NotNull GetUserLevelInfoRes r1, long r2, @Nullable String r4) {
                Intrinsics.checkNotNullParameter(r1, "res");
                m.l("UserLevelModel", "fetchLevelInfo success: " + r1, new Object[0]);
                a.a(f.a, r1, this.g);
            }
        }

        public static final class b extends k<GetUserLevelStaticDataRes> {
            final /* synthetic */ b g;
            final /* synthetic */ GetUserLevelInfoRes h;

            b(b r1, GetUserLevelInfoRes r2) {
                this.g = r1;
                this.h = r2;
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                x((GetUserLevelStaticDataRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(@NotNull String r4, int r5) {
                Intrinsics.checkNotNullParameter(r4, "reason");
                m.l("UserLevelModel", "fetchRewardInfo error: " + r4 + ", " + r5, new Object[0]);
                b r0 = this.g;
                if (r0 == null) goto L6;
                r0.onError(r5, r4);
                return;
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                x((GetUserLevelStaticDataRes) r1, r2, r4);
            }

            public void x(@NotNull GetUserLevelStaticDataRes r1, long r2, @Nullable String r4) {
                Intrinsics.checkNotNullParameter(r1, "res");
                m.l("UserLevelModel", "fetchRewardInfo success: " + r1, new Object[0]);
                b r3 = this.g;
                if (r3 == null) goto L6;
                r3.a(new com.yy.hiyo.user.profile.userlevel.c(this.h, r1));
                return;
            }
        }

        public static final class c extends k<PublishRes> {
            c() {
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                x((PublishRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(@Nullable String r3, int r4) {
                m.l("UserLevelModel", "sendShareEvent error = " + r3 + ", code = " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                x((PublishRes) r1, r2, r4);
            }

            public void x(@NotNull PublishRes r1, long r2, @Nullable String r4) {
                Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
                m.l("UserLevelModel", "sendShareEvent success", new Object[0]);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0, GetUserLevelInfoRes r1, b r2) {
            r0.d(r1, r2);
        }

        private final void c(b r4) {
            GetUserLevelInfoReq r0 = new GetUserLevelInfoReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
            r.o().M(r0, new C2424a(r4));
        }

        private final void d(GetUserLevelInfoRes r4, b r5) {
            GetUserLevelStaticDataReq.Builder r0 = new GetUserLevelStaticDataReq.Builder();
            Boolean r1 = Boolean.TRUE;
            GetUserLevelStaticDataReq r2 = r0.nameplate(r1).avatar_framework(r1).name_plate_img_url(r1).build();
            r.o().M(r2, new b(r5, r4));
        }

        public final void b(@Nullable b r1) {
            c(r1);
        }

        @NotNull
        public final String e(int r5) {
            if (h(r5) == false) goto L7;
            String r6 = x0.k(R.string.user_level_permanent);
            String r0 = "getString(R.string.user_level_permanent)";
        L5:
            Intrinsics.checkNotNullExpressionValue(r6, r0);
            return r6;
        L7:
            d0 r1 = d0.a;
            String r2 = x0.k(R.string.user_level_limit_sufix);
            Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.user_level_limit_sufix)");
            r6 = String.format(r2, Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
            r0 = "format(format, *args)";
            goto L5
        }

        @NotNull
        public final String f(int r5) {
            d0 r0 = d0.a;
            String r1 = x0.k(R.string.user_level_experience_up);
            Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.user_level_experience_up)");
            String r6 = String.format(r1, Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
            return r6;
        }

        @NotNull
        public final String g(@Nullable Integer r5) {
            d0 r0 = d0.a;
            String r1 = x0.k(R.string.user_level_lv_prefix);
            Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.user_level_lv_prefix)");
            String r6 = String.format(r1, Arrays.copyOf(new Object[]{r5}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
            return r6;
        }

        public final boolean h(int r2) {
            if (r2 < 3650) goto L5;
            return true;
        L5:
            return false;
        }

        public final void i(@NotNull String r5, @Nullable Long r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r5, "cid");
            com.google.gson.m r1 = new com.google.gson.m();
            r1.o("cid", r5);
            if (r6 != null) goto L5;
            List<Long> r8 = Collections.emptyList();
        L6:
            r.o().M(new PublishReq.Builder().id(Integer.valueOf(EventType.Share.getValue())).name("share-event-" + System.currentTimeMillis()).data(new com.google.gson.e().u(new ShareEvent.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).event_type(Long.valueOf(ShareEventType.SHARE_ROOM.getValue())).in_app(Boolean.valueOf(TextUtils.isEmpty(r7))).app(com.yy.base.g.m).third_app(r7).receivers(r8).content(r1.toString()).build())).source(Integer.valueOf(Source.Client.getValue())).build(), new c());
            return;
        L5:
            r8 = Collections.singletonList(r6);
            goto L6
        }
    }

    public interface b {
        void a(@Nullable c r1);

        void onError(int r1, @Nullable String r2);
    }

    static {
        a = new a(null);
    }
}
