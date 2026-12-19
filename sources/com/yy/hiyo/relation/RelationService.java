package com.yy.hiyo.relation;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.relation.base.RelationModuleData;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.follow.FollowResultHandler;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.apigateway.GetFollowDataReq;
import net.ihago.base.srv.apigateway.GetFollowDataRes;
import net.ihago.room.srv.follow.AddBlackReq;
import net.ihago.room.srv.follow.BatchFollowReq;
import net.ihago.room.srv.follow.BatchGetBlackListReq;
import net.ihago.room.srv.follow.ECode;
import net.ihago.room.srv.follow.EPath;
import net.ihago.room.srv.follow.Error;
import net.ihago.room.srv.follow.FansUserInfo;
import net.ihago.room.srv.follow.FollowNotify;
import net.ihago.room.srv.follow.FollowNotifyUInfo;
import net.ihago.room.srv.follow.FollowUserInfo;
import net.ihago.room.srv.follow.GetRelationReq;
import net.ihago.room.srv.follow.GetRelationRes;
import net.ihago.room.srv.follow.PullFansRangeReq;
import net.ihago.room.srv.follow.PullFollowListReq;
import net.ihago.room.srv.follow.PullFollowListRes;
import net.ihago.room.srv.follow.PullFollowRangeReq;
import net.ihago.room.srv.follow.PullFriendsReq;
import net.ihago.room.srv.follow.RemoveBlackReq;
import net.ihago.room.srv.follow.SetFollowReq;
import net.ihago.room.srv.follow.UnFollowReq;
import net.ihago.room.srv.follow.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RelationService extends com.yy.framework.core.k implements com.yy.hiyo.relation.base.a {

    @NotNull
    public static final a l = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final d i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final RelationModuleData k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements t {
        final /* synthetic */ List<FansUserInfo> a;
        final /* synthetic */ RelationService b;
        final /* synthetic */ Function1<List<com.yy.hiyo.relation.base.fans.a>, Unit> c;
        final /* synthetic */ Function2<Long, String, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(List<FansUserInfo> r1, RelationService r2, Function1<? super List<com.yy.hiyo.relation.base.fans.a>, Unit> r3, Function2<? super Long, ? super String, Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            com.yy.base.logger.m.d("RelationService", "fillInFanUserInfo onError code: " + r5 + " , msg: " + r4, new Object[0]);
            Function2<Long, String, Unit> r0 = this.d;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.invoke(r6, r4);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r15) {
            Intrinsics.checkNotNullParameter(r15, "userInfo");
            ArrayList r0 = new ArrayList();
            List<FansUserInfo> r1 = this.a;
            RelationService r8 = this.b;
            ArrayList r9 = new ArrayList();
            Iterator<T> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L24;
            FansUserInfo r10 = (FansUserInfo) r2.next();
            Iterator<T> r3 = r15.iterator();
        L6:
            com.yy.hiyo.relation.base.fans.a r11 = null;
            if (r3.hasNext() == false) goto L17;
            Object r4 = r3.next();
            long r5 = ((UserInfoKS) r4).uid;
            Long r7 = r10.uid;
            if (r7 != null) goto L12;
        L14:
            boolean r6 = false;
        L15:
            if (r6 == false) goto L6;
        L18:
            UserInfoKS r12 = (UserInfoKS) r4;
            Long r13 = r10.uid;
            Intrinsics.checkNotNullExpressionValue(r13, "serverFanUser.uid");
            long r14 = r13.longValue();
            Long r16 = r10.relation;
            Intrinsics.checkNotNullExpressionValue(r16, "serverFanUser.relation");
            long r17 = r16.longValue();
            Integer r18 = r10.path;
            Intrinsics.checkNotNullExpressionValue(r18, "serverFanUser.path");
            r0.add(RelationService.xO(r8, r14, r17, r18.intValue()));
            if (r12 == null) goto L22;
            Relation r19 = Relation.Companion.a((int) r10.relation.longValue());
            Integer r20 = r10.path;
            Intrinsics.checkNotNullExpressionValue(r20, "serverFanUser.path");
            int r21 = r20.intValue();
            Boolean r22 = r10.is_new;
            Intrinsics.checkNotNullExpressionValue(r22, "serverFanUser.is_new");
            r11 = new com.yy.hiyo.relation.base.fans.a(r12, r19, r21, r22.booleanValue());
        L22:
            if (r11 == null) goto L4;
            r9.add(r11);
            goto L4
        L12:
            if (r5 != r7.longValue()) goto L14;
            r6 = true;
            goto L15
        L17:
            r4 = null;
            goto L18
        L24:
            com.yy.appbase.data.j r110 = RelationService.DO(this.b);
            if (r110 == null) goto L27;
            r110.V(r0, true);
        L27:
            this.c.invoke(r9);
        }
    }

    @SourceDebugExtension
    public static final class c implements t {
        final /* synthetic */ List<FollowUserInfo> a;
        final /* synthetic */ RelationService b;
        final /* synthetic */ Function1<List<com.yy.hiyo.relation.base.follow.b>, Unit> c;
        final /* synthetic */ Function2<Long, String, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        c(List<FollowUserInfo> r1, RelationService r2, Function1<? super List<com.yy.hiyo.relation.base.follow.b>, Unit> r3, Function2<? super Long, ? super String, Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            com.yy.base.logger.m.d("RelationService", "fillInFollowUserInfo onError code: " + r5 + " , msg: " + r4, new Object[0]);
            Function2<Long, String, Unit> r0 = this.d;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.invoke(r6, r4);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r15) {
            Intrinsics.checkNotNullParameter(r15, "userInfo");
            ArrayList r0 = new ArrayList();
            List<FollowUserInfo> r1 = this.a;
            RelationService r8 = this.b;
            ArrayList r9 = new ArrayList();
            Iterator<T> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L24;
            FollowUserInfo r10 = (FollowUserInfo) r2.next();
            Iterator<T> r3 = r15.iterator();
        L6:
            com.yy.hiyo.relation.base.follow.b r11 = null;
            if (r3.hasNext() == false) goto L17;
            Object r4 = r3.next();
            long r5 = ((UserInfoKS) r4).uid;
            Long r7 = r10.uid;
            if (r7 != null) goto L12;
        L14:
            boolean r6 = false;
        L15:
            if (r6 == false) goto L6;
        L18:
            UserInfoKS r12 = (UserInfoKS) r4;
            Long r13 = r10.uid;
            Intrinsics.checkNotNullExpressionValue(r13, "serverFollowUser.uid");
            long r14 = r13.longValue();
            Long r16 = r10.relation;
            Intrinsics.checkNotNullExpressionValue(r16, "serverFollowUser.relation");
            long r17 = r16.longValue();
            Integer r18 = r10.path;
            Intrinsics.checkNotNullExpressionValue(r18, "serverFollowUser.path");
            r0.add(RelationService.xO(r8, r14, r17, r18.intValue()));
            if (r12 == null) goto L22;
            Relation r19 = Relation.Companion.a((int) r10.relation.longValue());
            Integer r20 = r10.path;
            Intrinsics.checkNotNullExpressionValue(r20, "serverFollowUser.path");
            r11 = new com.yy.hiyo.relation.base.follow.b(r12, r19, r20.intValue());
        L22:
            if (r11 == null) goto L4;
            r9.add(r11);
            goto L4
        L12:
            if (r5 != r7.longValue()) goto L14;
            r6 = true;
            goto L15
        L17:
            r4 = null;
            goto L18
        L24:
            com.yy.appbase.data.j r110 = RelationService.DO(this.b);
            if (r110 == null) goto L27;
            r110.V(r0, true);
        L27:
            this.c.invoke(r9);
        }
    }

    public static final class d implements com.yy.hiyo.proto.callback.f<FollowNotify> {
        final /* synthetic */ RelationService a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Uri.values().length];
                r0[Uri.UriFollowNotify.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[Uri.UriInnerFollowNotify.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        d(RelationService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FollowNotify r19) {
            Intrinsics.checkNotNullParameter(r19, "notify");
            Uri r2 = r19.uri;
            if (r2 != null) goto L5;
            int r3 = -1;
        L7:
            if (r3 != 1) goto L9;
            com.yy.base.logger.m.l("RelationService", "onNotify channel uid: " + r19.notify.uid + " , relation: " + r19.notify.relation, new Object[0]);
            FollowNotifyUInfo r1 = r19.notify;
            RelationModuleData r4 = this.a.TO();
            Long r7 = r1.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "uid");
            long r11 = r7.longValue();
            Boolean r8 = r1.is_follow;
            Intrinsics.checkNotNullExpressionValue(r8, "is_follow");
            boolean r13 = r8.booleanValue();
            Integer r5 = r1.relation;
            Intrinsics.checkNotNullExpressionValue(r5, "relation");
            int r14 = r5.intValue();
            Long r6 = r1.path;
            Intrinsics.checkNotNullExpressionValue(r6, "path");
            r4.setRelationChangeNotify(new com.yy.hiyo.relation.base.b(r11, r13, r14, r6.longValue(), true));
            return;
        L9:
            if (r3 == 2) goto L11;
            com.yy.base.logger.m.l("RelationService", "no need to deal with uri: " + r19.getUriValue(), new Object[0]);
            return;
        L11:
            FollowNotifyUInfo r9 = r19.notify;
            RelationService r15 = this.a;
            com.yy.base.logger.m.l("RelationService", "onNotify channel uid: " + r19.notify.uid + " , relation: " + r19.notify.relation, new Object[0]);
            Long r10 = r9.uid;
            Intrinsics.checkNotNullExpressionValue(r10, "uid");
            RelationInfo r12 = RelationService.xO(r15, r10.longValue(), (long) r9.relation.intValue(), (int) r9.path.longValue());
            com.yy.appbase.data.j r16 = RelationService.DO(r15);
            if (r16 == null) goto L14;
            r16.U(r12, true);
        L14:
            RelationModuleData r17 = r15.TO();
            Long r18 = r9.uid;
            Intrinsics.checkNotNullExpressionValue(r18, "uid");
            long r110 = r18.longValue();
            Boolean r20 = r9.is_follow;
            Intrinsics.checkNotNullExpressionValue(r20, "is_follow");
            boolean r111 = r20.booleanValue();
            Integer r21 = r9.relation;
            Intrinsics.checkNotNullExpressionValue(r21, "relation");
            int r112 = r21.intValue();
            Long r22 = r9.path;
            Intrinsics.checkNotNullExpressionValue(r22, "path");
            r17.setRelationChangeNotify(new com.yy.hiyo.relation.base.b(r110, r111, r112, r22.longValue(), false));
            return;
        L5:
            r3 = a.a[r2.ordinal()];
            goto L7
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.follow";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FollowNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class e implements h0 {
        final /* synthetic */ long a;
        final /* synthetic */ RelationService b;
        final /* synthetic */ Function1<BlacklistInfo, Unit> c;
        final /* synthetic */ Function2<Long, String, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        e(long r1, RelationService r3, Function1<? super BlacklistInfo, Unit> r4, Function2<? super Long, ? super String, Unit> r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            RelationService.HO(this.a, this.b, this.c, this.d);
        }
    }

    @SourceDebugExtension
    public static final class f extends com.yy.hiyo.proto.callback.k<PullFollowListRes> {
        final /* synthetic */ long g;
        final /* synthetic */ RelationService h;

        f(long r1, RelationService r3) {
            this.g = r1;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((PullFollowListRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            com.yy.base.logger.m.d("RelationService", "requestFollowListFromServer onError code: " + r11 + " , msg: " + r10, new Object[0]);
            this.h.mP("follow/followlist", SystemClock.uptimeMillis() - this.g, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((PullFollowListRes) r1);
        }

        public void x(@Nullable PullFollowListRes r23) {
            super.v(r23);
            String r2 = null;
            if (r23 == null) goto L7;
            Error r3 = r23.err;
            if (r3 == null) goto L7;
            Long r4 = r3.code;
        L8:
            if (r4 != null) goto L10;
            long r5 = -1;
        L11:
            long r10 = r5;
            if (r23 == null) goto L16;
            Error r6 = r23.err;
            if (r6 == null) goto L16;
            r2 = r6.tips;
        L16:
            if (r2 != null) goto L18;
            r2 = "";
        L18:
            com.yy.base.logger.m.l("RelationService", "requestFullFollowListFromServer onResponse code: " + r10 + " , msg: " + r2, new Object[0]);
            long r14 = SystemClock.uptimeMillis() - this.g;
            if (r23 == null) goto L33;
            List<FollowUserInfo> r1 = r23.users;
            if (r1 == null) goto L33;
            Collection r7 = new ArrayList();
            Iterator<T> r8 = r1.iterator();
        L24:
            if (r8.hasNext() == false) goto L35;
            Object r9 = r8.next();
            FollowUserInfo r11 = (FollowUserInfo) r9;
            if (r11 == null) goto L30;
            Long r12 = r11.uid;
            Intrinsics.checkNotNullExpressionValue(r12, "it.uid");
            if (r12.longValue() <= 0) goto L30;
            boolean r13 = true;
        L31:
            if (r13 == false) goto L24;
            r7.add(r9);
        L30:
            r13 = false;
        L35:
            if (r10 != ECode.EOK.getValue()) goto L44;
            RelationService r15 = this.h;
            ArrayList r16 = new ArrayList(r.w(r7, 10));
            Iterator r17 = r7.iterator();
        L38:
            if (r17.hasNext() == false) goto L40;
            FollowUserInfo r18 = (FollowUserInfo) r17.next();
            Long r19 = r18.uid;
            Intrinsics.checkNotNullExpressionValue(r19, "it.uid");
            long r110 = r19.longValue();
            Long r20 = r18.relation;
            Intrinsics.checkNotNullExpressionValue(r20, "it.relation");
            long r111 = r20.longValue();
            Integer r21 = r18.path;
            Intrinsics.checkNotNullExpressionValue(r21, "it.path");
            r16.add(RelationService.xO(r15, r110, r111, r21.intValue()));
            goto L38
        L40:
            com.yy.appbase.data.j r22 = RelationService.DO(this.h);
            if (r22 == null) goto L43;
            r22.V(r16, true);
        L43:
            this.h.mP("follow/followlist", r14, true, 0);
            return;
        L44:
            this.h.mP("follow/followlist", r14, false, r10);
            return;
        L33:
            r7 = r.m();
            goto L35
        L10:
            r5 = r4.longValue();
        L7:
            r4 = null;
            goto L8
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<GetFollowDataRes> {
        final /* synthetic */ long g;
        final /* synthetic */ RelationService h;
        final /* synthetic */ Function1<RelationNumInfo, Unit> i;
        final /* synthetic */ Function2<Long, String, Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        g(long r1, RelationService r3, Function1<? super RelationNumInfo, Unit> r4, Function2<? super Long, ? super String, Unit> r5) {
            this.g = r1;
            this.h = r3;
            this.i = r4;
            this.j = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFollowDataRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("RelationService", "requestRelationNumInfo onError uid: " + this.g + " , code: " + r5 + " , msg: " + r4, new Object[0]);
            Function2<Long, String, Unit> r0 = this.j;
            if (r0 == null) goto L9;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFollowDataRes) r1, r2, r4);
        }

        public void x(@NotNull GetFollowDataRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("RelationService", "requestRelationNumInfo onResponse uid: " + this.g + " , code: " + r5 + " , msg: " + r7, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L7;
            RelationNumInfo r6 = this.h.Eq(this.g);
            Long r8 = r4.data.following_num;
            Intrinsics.checkNotNullExpressionValue(r8, "res.data.following_num");
            r6.setFollowNum(r8.longValue());
            Long r9 = r4.data.fans_num;
            Intrinsics.checkNotNullExpressionValue(r9, "res.data.fans_num");
            r6.setFansNum(r9.longValue());
            Long r10 = r4.data.friends_num;
            Intrinsics.checkNotNullExpressionValue(r10, "res.data.friends_num");
            r6.setFriendNum(r10.longValue());
            Long r11 = r4.data.channel_num;
            Intrinsics.checkNotNullExpressionValue(r11, "res.data.channel_num");
            r6.setChannelNum(r11.longValue());
            Function1<RelationNumInfo, Unit> r12 = this.i;
            if (r12 == null) goto L14;
            r12.invoke(r6);
            return;
        L14:
            return;
        L7:
            Function2<Long, String, Unit> r13 = this.j;
            if (r13 == null) goto L16;
            Long r14 = Long.valueOf(r5);
            if (r7 != null) goto L12;
            r7 = "";
        L12:
            r13.invoke(r14, r7);
            return;
        }
    }

    @SourceDebugExtension
    public static final class h extends com.yy.hiyo.proto.callback.k<GetRelationRes> {
        final /* synthetic */ RelationService g;
        final /* synthetic */ Function1<List<RelationInfo>, Unit> h;
        final /* synthetic */ Function2<Long, String, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        h(RelationService r1, Function1<? super List<RelationInfo>, Unit> r2, Function2<? super Long, ? super String, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetRelationRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("RelationService", "requestRelations onError code: " + r5 + " , msg: " + r4, new Object[0]);
            Function2<Long, String, Unit> r0 = this.i;
            if (r0 == null) goto L9;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetRelationRes) r1);
        }

        public void x(@Nullable GetRelationRes r14) {
            super.v(r14);
            List<net.ihago.room.srv.follow.Relation> r0 = null;
            if (r14 == null) goto L7;
            Error r1 = r14.err;
            if (r1 == null) goto L7;
            Long r2 = r1.code;
        L8:
            if (r2 != null) goto L10;
            long r3 = -1;
        L11:
            if (r14 == null) goto L15;
            Error r4 = r14.err;
            if (r4 == null) goto L15;
            String r5 = r4.tips;
        L16:
            if (r5 != null) goto L18;
            r5 = "";
        L18:
            if (r14 == null) goto L21;
            r0 = r14.relations;
        L21:
            if (com.yy.hiyo.proto.r.u(r3) == true) goto L23;
        L40:
            Function2<Long, String, Unit> r15 = this.i;
            if (r15 == null) goto L47;
            r15.invoke(Long.valueOf(r3), r5);
            return;
        L47:
            return;
        L23:
            if (r0 != null) goto L25;
        L28:
            boolean r6 = true;
        L29:
            if (r6 == true) goto L40;
            RelationService r7 = this.g;
            ArrayList r8 = new ArrayList(r.w(r0, 10));
            Iterator<T> r9 = r0.iterator();
        L32:
            if (r9.hasNext() == false) goto L34;
            net.ihago.room.srv.follow.Relation r10 = (net.ihago.room.srv.follow.Relation) r9.next();
            Long r11 = r10.uid;
            Intrinsics.checkNotNullExpressionValue(r11, "it.uid");
            r8.add(RelationService.NO(r7, r11.longValue(), r10.relation.intValue(), 0, 4, null));
            goto L32
        L34:
            com.yy.appbase.data.j r12 = RelationService.DO(this.g);
            if (r12 == null) goto L37;
            r12.V(r8, true);
        L37:
            Function1<List<RelationInfo>, Unit> r16 = this.h;
            if (r16 == null) goto L45;
            r16.invoke(r8);
            return;
        L45:
            return;
        L25:
            if (r0.isEmpty() == true) goto L28;
            r6 = false;
        L15:
            r5 = null;
            goto L16
        L10:
            r3 = r2.longValue();
        L7:
            r2 = null;
            goto L8
        }
    }

    public static final class i implements h0 {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ Function0<Unit> b;

        i(Function0<Unit> r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            Function0<Unit> r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.b.invoke();
        }
    }

    static {
        l = new a(null);
    }

    public RelationService(@Nullable com.yy.framework.core.m r3) {
        super(r3);
        this.a = kotlin.k.b(RelationService$relationRpcService$2.INSTANCE);
        this.b = kotlin.k.b(RelationService$relationInfoCache$2.INSTANCE);
        this.c = kotlin.k.b(RelationService$relationNumInfoCache$2.INSTANCE);
        this.d = kotlin.k.b(RelationService$blacklistInfoCache$2.INSTANCE);
        this.f = kotlin.k.b(RelationService$followListPage$2.INSTANCE);
        this.g = kotlin.k.b(RelationService$fanListPage$2.INSTANCE);
        this.h = kotlin.k.b(new RelationService$followFailHandler$2(this));
        d r4 = new d(this);
        this.i = r4;
        this.j = kotlin.k.b(RelationService$rpcService$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.s, this);
        com.yy.hiyo.proto.r.o().B(r4);
        this.k = new RelationModuleData();
    }

    public static final /* synthetic */ FollowResultHandler AO(RelationService r0) {
        return r0.RO();
    }

    public static final /* synthetic */ com.yy.hiyo.proto.r.d BO(RelationService r0) {
        return r0.SO();
    }

    public static final /* synthetic */ Context CO(RelationService r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.appbase.data.j DO(RelationService r0) {
        return r0.VO();
    }

    public static final /* synthetic */ void EO(RelationService r0, com.yy.hiyo.proto.r.d r1, Page r2) {
        r0.ZO(r1, r2);
    }

    public static final /* synthetic */ void FO(RelationService r0, List r1, KvoPageList r2, com.yy.hiyo.proto.r.d r3) {
        r0.bP(r1, r2, r3);
    }

    public static final /* synthetic */ void GO(RelationService r0, long r1, long r3, String r5, Function2 r6, long r7) {
        r0.dP(r1, r3, r5, r6, r7);
    }

    public static final /* synthetic */ void HO(long r0, RelationService r2, Function1 r3, Function2 r4) {
        gP(r0, r2, r3, r4);
    }

    public static final /* synthetic */ void IO(long r0, Function2 r2, RelationService r3, long r4, String r6, long r7) {
        lP(r0, r2, r3, r4, r6, r7);
    }

    private final void JO(List<FansUserInfo> r9, Function1<? super List<com.yy.hiyo.relation.base.fans.a>, Unit> r10, Function2<? super Long, ? super String, Unit> r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r9.iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        Long r3 = ((FansUserInfo) r2).uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        if (r3.longValue() <= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        r4 = false;
        goto L9
    L11:
        ArrayList r5 = new ArrayList(r.w(r0, 10));
        Iterator r6 = r0.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        r5.add(((FansUserInfo) r6.next()).uid);
        goto L13
    L15:
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).O6(r5, new b(r9, this, r10, r11));
    }

    private final void KO(List<FollowUserInfo> r9, Function1<? super List<com.yy.hiyo.relation.base.follow.b>, Unit> r10, Function2<? super Long, ? super String, Unit> r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r9.iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        Long r3 = ((FollowUserInfo) r2).uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        if (r3.longValue() <= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        r4 = false;
        goto L9
    L11:
        ArrayList r5 = new ArrayList(r.w(r0, 10));
        Iterator r6 = r0.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        r5.add(((FollowUserInfo) r6.next()).uid);
        goto L13
    L15:
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).O6(r5, new c(r9, this, r10, r11));
    }

    private final Integer LO(RelationInfo r3, Relation r4, int r5) {
        if (r3.getRelation() == r4) goto L16;
        if (r5 == 0) goto L11;
        if (r3.getRelation() != Relation.FAN) goto L19;
        if (r4 != Relation.FRIEND) goto L19;
        return null;
    L19:
        return Integer.valueOf(r5);
    L11:
        if (r4 != Relation.FAN) goto L13;
        return null;
    L13:
        if (r4 != Relation.FRIEND) goto L22;
        return null;
    L22:
        return 0;
    L16:
        if (r3.getPath() == r5) goto L23;
        if (r5 != 0) goto L19;
        return null;
    L23:
        return null;
    }

    private final RelationInfo MO(long r1, long r3, int r5) {
        RelationInfo r2 = zE(r1);
        Relation.a r4 = Relation.Companion;
        int r6 = (int) r3;
        Integer r7 = LO(r2, r4.a(r6), r5);
        if (r7 == null) goto L5;
        r2.setValue("path", Integer.valueOf(r7.intValue()));
    L5:
        r2.setRelation(r4.a(r6));
        return r2;
    }

    static /* synthetic */ RelationInfo NO(RelationService r6, long r7, long r9, int r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r9 = 0;
    L5:
        long r3 = r9;
        if ((r12 & 4) == 0) goto L9;
        r11 = EPath.PATH_OTHER.getValue();
    L9:
        return r6.MO(r7, r3, r11);
    }

    private final com.yy.base.cache.e<BlacklistInfo> OO() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-blacklistInfoCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> PO() {
        return ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(BlacklistInfo.class);
    }

    private final com.yy.hiyo.proto.r.d QO() {
        return (com.yy.hiyo.proto.r.d) this.g.getValue();
    }

    private final FollowResultHandler RO() {
        return (FollowResultHandler) this.h.getValue();
    }

    private final com.yy.hiyo.proto.r.d SO() {
        return (com.yy.hiyo.proto.r.d) this.f.getValue();
    }

    private final com.yy.base.cache.e<RelationInfo> UO() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-relationInfoCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> VO() {
        return ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(RelationInfo.class);
    }

    private final com.yy.base.cache.e<RelationNumInfo> WO() {
        return (com.yy.base.cache.e) this.c.getValue();
    }

    private final net.ihago.room.srv.follow.a XO() {
        return (net.ihago.room.srv.follow.a) this.a.getValue();
    }

    private final void Xq() {
        com.yy.base.logger.m.l("RelationService", "user account changed , clear old user data.", new Object[0]);
        RelationModuleData r0 = TO();
        r0.getFollowList().combineList(r.m(), 0, 20, 0, 0, 0);
        r0.getFanList().combineList(r.m(), 0, 20, 0, 0, 0);
        r0.getBlacklist().d(r.m());
        r0.setRelationChangeNotify(null);
        r0.setFollowOtherNotify(null);
        UO().k();
        WO().k();
        OO().k();
    }

    private final net.ihago.room.srv.follow.b YO() {
        return (net.ihago.room.srv.follow.b) this.j.getValue();
    }

    private final void ZO(com.yy.hiyo.proto.r.d r5, Page r6) {
        if (r6 != null) goto L4;
        long r0 = 0;
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
    L5:
        r5.d = r0;
        return;
    L4:
        Long r1 = r6.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "serverPage.snap");
        r5.a = r1.longValue();
        Long r2 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "serverPage.offset");
        r5.b = r2.longValue();
        Long r3 = r6.limit;
        Intrinsics.checkNotNullExpressionValue(r3, "serverPage.limit");
        r5.c = r3.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "serverPage.total");
        r0 = r7.longValue();
        goto L5
    }

    static /* synthetic */ void aP(RelationService r0, com.yy.hiyo.proto.r.d r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r2 = null;
    L5:
        r0.ZO(r1, r2);
    }

    private final <T> void bP(List<? extends T> r27, KvoPageList<T> r28, com.yy.hiyo.proto.r.d r29) {
        if ((!r27.isEmpty()) == false) goto L8;
        if (r29 == null) goto L8;
        long r4 = r29.a;
        long r6 = r29.c;
        long r8 = r29.d;
        long r12 = r29.b;
        r28.combineList(r27, r4, r6, r8, r12, r12);
        return;
    L8:
        if (r28.datas.isEmpty() == false) goto L11;
        r28.combineList(r.m(), 0, 20, 0, 0, 0);
        return;
    }

    static /* synthetic */ void cP(RelationService r0, List r1, KvoPageList r2, com.yy.hiyo.proto.r.d r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.bP(r1, r2, r3);
    }

    private final void dP(long r8, long r10, String r12, Function2<? super Long, ? super String, Unit> r13, long r14) {
        com.yy.base.logger.m.d("RelationService", "requestFollow onError uid: " + r8 + " , code: " + r10 + " , msg: " + r12, new Object[0]);
        if (r13 == null) goto L5;
        r13.invoke(Long.valueOf(r10), r12);
    L5:
        FollowResultHandler r15 = RO();
        int r0 = (int) r10;
        if (r12 != null) goto L8;
        r12 = "";
    L8:
        r15.c(r8, r0, r12);
        if (r0 != 3010) goto L11;
        r10 = 0;
    L11:
        mP("follow/follow", SystemClock.uptimeMillis() - r14, false, r10);
    }

    private static final void eP(RelationService r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if ((!r2.isEmpty()) == false) goto L6;
        r1.oP(r2);
        return;
    }

    private static final void fP(RelationService r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if ((!r2.isEmpty()) == false) goto L6;
        r1.nP(r2);
        return;
    }

    private static final void gP(long r1, final RelationService r3, final Function1<? super BlacklistInfo, Unit> r4, final Function2<? super Long, ? super String, Unit> r5) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r1));
        AddBlackReq.Builder r2 = new AddBlackReq.Builder();
        r2.black_uid = r0;
        AddBlackReq r6 = r2.build();
        net.ihago.room.srv.follow.a r7 = r3.XO();
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        r7.a(r6).a().a(new RelationService$requestAddBlacklist$requestAddBlacklistReq$1(r3, r4)).a(new RelationService$requestAddBlacklist$requestAddBlacklistReq$2(r5));
    }

    private final void hP(long r4, long r6, final kotlin.jvm.functions.o<? super List<com.yy.hiyo.relation.base.fans.a>, ? super Boolean, ? super Long, ? super Long, Unit> r8, final Function2<? super Long, ? super String, Unit> r9) {
        Page r0 = com.yy.hiyo.proto.r.z(QO());
        final Long r1 = r0.offset;
        PullFansRangeReq.Builder r5 = new PullFansRangeReq.Builder().uid(Long.valueOf(r4)).page(r0).timestamp(Long.valueOf(r6));
        Boolean r7 = Boolean.TRUE;
        PullFansRangeReq r10 = r5.get_relation(r7).get_new_fans_flag(r7).build();
        com.yy.hiyo.proto.r.o().H(r10, new RelationService$requestFanListFromServer$1(this, r1, r9, r8));
    }

    private final void iP(final long r12, final kotlin.jvm.functions.n<? super List<com.yy.hiyo.relation.base.follow.b>, ? super Boolean, ? super Long, Unit> r14, final Function2<? super Long, ? super String, Unit> r15) {
        final long r3 = SystemClock.uptimeMillis();
        PullFollowRangeReq r8 = new PullFollowRangeReq.Builder().uid(Long.valueOf(r12)).get_relation(Boolean.TRUE).page(com.yy.hiyo.proto.r.z(SO())).build();
        com.yy.hiyo.proto.r.o().H(r8, new RelationService$requestFollowListFromServer$1(r12, r3, this, r15, r14));
    }

    private final void jP() {
        long r0 = SystemClock.uptimeMillis();
        PullFollowListReq r2 = new PullFollowListReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).version(-1L).build();
        com.yy.hiyo.proto.r.o().H(r2, new f(r0, this));
    }

    private static final void kP(final long r12, final RelationService r14, final Function1<? super RelationInfo, Unit> r15, final Function2<? super Long, ? super String, Unit> r16) {
        final long r8 = SystemClock.uptimeMillis();
        UnFollowReq r0 = new UnFollowReq.Builder().uid(Long.valueOf(r12)).build();
        net.ihago.room.srv.follow.b r1 = r14.YO();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.e(r0).a().a(new RelationService$requestUnfollow$requestUnfollowInner$1(r8, r14, r12, r15, r16)).a(new RelationService$requestUnfollow$requestUnfollowInner$2(r8, r12, r16, r14));
    }

    private static final void lP(long r7, Function2<? super Long, ? super String, Unit> r9, RelationService r10, long r11, String r13, long r14) {
        com.yy.base.logger.m.d("RelationService", "requestUnfollow onError uid: " + r7 + " , code: " + r11 + " , msg: " + r13, new Object[0]);
        if (r9 == null) goto L6;
        r9.invoke(Long.valueOf(r11), r13);
    L6:
        if (((int) r11) != ECode.ErrOperationTooBusy.getValue()) goto L8;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_follow_operation_too_busy), 0);
    L8:
        r10.mP("follow/unfollow", SystemClock.uptimeMillis() - r14, false, r11);
    }

    private final void nP(List<BlacklistInfo> r6) {
        Iterator<T> r0 = r6.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        BlacklistInfo r1 = (BlacklistInfo) r0.next();
        BlacklistInfo r2 = Wk(r1.getUid());
        r2.setBlacked(r1.getBlacked());
        r2.setTimestamp(r1.getTimestamp());
        goto L4
    L6:
        TO().getBlacklist().d(r6);
    }

    private final void oP(List<RelationInfo> r4) {
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        RelationInfo r0 = (RelationInfo) r5.next();
        RelationInfo r1 = zE(r0.getUid());
        r1.setRelation(r0.getRelation());
        r1.setPath(r0.getPath());
        goto L4
    }

    public static /* synthetic */ void tO(RelationService r0, ArrayList r1) {
        eP(r0, r1);
    }

    public static /* synthetic */ void uO(RelationService r0, ArrayList r1) {
        fP(r0, r1);
    }

    public static final /* synthetic */ void vO(RelationService r0, List r1, Function1 r2, Function2 r3) {
        r0.JO(r1, r2, r3);
    }

    public static final /* synthetic */ void wO(RelationService r0, List r1, Function1 r2, Function2 r3) {
        r0.KO(r1, r2, r3);
    }

    public static final /* synthetic */ RelationInfo xO(RelationService r0, long r1, long r3, int r5) {
        return r0.MO(r1, r3, r5);
    }

    public static final /* synthetic */ com.yy.appbase.data.j yO(RelationService r0) {
        return r0.PO();
    }

    public static final /* synthetic */ com.yy.hiyo.proto.r.d zO(RelationService r0) {
        return r0.QO();
    }

    @Override // com.yy.hiyo.relation.base.a
    public void Bd(final long r16, int r18, @Nullable final Function1<? super RelationInfo, Unit> r19, @Nullable final Function2<? super Long, ? super String, Unit> r20) {
        if (com.yy.base.env.l.F() == true) goto L5;
    L14:
        int r2 = r18;
    L16:
        if (com.yy.hiyo.login.base.utils.a.a(13) == false) goto L21;
        com.yy.base.logger.m.l("RelationService", "need show guide login dialog.", new Object[0]);
        if (r20 == null) goto L27;
        r20.invoke(-1L, "login by guest.");
        return;
    L27:
        return;
    L21:
        com.yy.hiyo.channel.statistics.a.a.g();
        final long r11 = SystemClock.uptimeMillis();
        if (com.yy.appbase.extensions.f.d(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r16)) == false) goto L24;
        int r0 = EPath.PATH_FROM_HAGO_FOLLOW_MT.getValue();
        com.yy.base.logger.m.l("RelationService", "follow mt user uid:" + r16, new Object[0]);
    L25:
        SetFollowReq r1 = new SetFollowReq.Builder().uid(Long.valueOf(r16)).path(Integer.valueOf(r0)).build();
        net.ihago.room.srv.follow.b r3 = YO();
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        r3.d(r1).a().a(new RelationService$requestFollow$2(r11, this, r19, r16, r20)).a(new RelationService$requestFollow$3(this, r16, r20, r11));
        return;
    L24:
        r0 = r2;
        goto L25
    L5:
        if (com.yy.base.g.f == false) goto L14;
        r2 = r18;
        if (r2 == EPath.PATH_CHANNEL.getValue()) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == true) goto L16;
        throw new IllegalStateException("Please resolve EPath.PATH_CHANNEL to EPath.PATH_PATH_VOICE, EPath.PATH_VIDEO or EPath.PATH_GROUP.".toString());
    L9:
        r4 = false;
        goto L10
    }

    @Override // com.yy.hiyo.relation.base.a
    public void By(@NotNull final List<Long> r4, @Nullable final Function0<Unit> r5, @Nullable final Function2<? super Long, ? super String, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "uidList");
        BatchFollowReq r0 = new BatchFollowReq.Builder().uids(r4).path(Integer.valueOf(EPath.PATH_OTHER.getValue())).build();
        net.ihago.room.srv.follow.b r1 = YO();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new RelationService$requestFollow$4(r4, this, r5)).a(new RelationService$requestFollow$5(r6));
    }

    @Override // com.yy.hiyo.relation.base.a
    @NotNull
    public RelationNumInfo Eq(long r3) {
        RelationNumInfo r4 = WO().m(com.yy.base.cache.h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "relationNumInfoCache[JCacheKey.buildCacheKey(uid)]");
        return r4;
    }

    @Override // com.yy.hiyo.relation.base.a
    public void Gf(final long r3, @Nullable final Function1<? super BlacklistInfo, Unit> r5, @Nullable Function2<? super Long, ? super String, Unit> r6) {
        RemoveBlackReq.Builder r7 = new RemoveBlackReq.Builder();
        r7.black_uid = r3;
        RemoveBlackReq r8 = r7.build();
        net.ihago.room.srv.follow.a r0 = XO();
        Intrinsics.checkNotNullExpressionValue(r8, HiAnalyticsConstant.Direction.REQUEST);
        r0.d(r8).a().a(new RelationService$requestDeleteBlacklist$1(this, r3, r5)).a(RelationService$requestDeleteBlacklist$2.INSTANCE);
    }

    @Override // com.yy.hiyo.relation.base.a
    public void Jy(long r8, @Nullable final kotlin.jvm.functions.n<? super List<com.yy.hiyo.relation.base.fans.a>, ? super Boolean, ? super Long, Unit> r10, @Nullable final Function2<? super Long, ? super String, Unit> r11) {
        hP(r8, -1, new RelationService$loadMoreFanList$1(r10, this), new RelationService$loadMoreFanList$2(r11, this));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return TO();
    }

    @Override // com.yy.hiyo.relation.base.a
    public void M9(long r8, long r10, @Nullable final kotlin.jvm.functions.o<? super List<com.yy.hiyo.relation.base.fans.a>, ? super Boolean, ? super Long, ? super Long, Unit> r12, @Nullable final Function2<? super Long, ? super String, Unit> r13) {
        aP(this, QO(), null, 1, null);
        hP(r8, r10, new RelationService$refreshFanList$1(r12, this), new RelationService$refreshFanList$2(r13, this));
    }

    @Override // com.yy.hiyo.relation.base.a
    public void PK(long r4, @Nullable final kotlin.jvm.functions.n<? super List<com.yy.hiyo.relation.base.follow.b>, ? super Boolean, ? super Long, Unit> r6, @Nullable final Function2<? super Long, ? super String, Unit> r7) {
        aP(this, SO(), null, 1, null);
        iP(r4, new RelationService$refreshFollowList$1(r6, this), new RelationService$refreshFollowList$2(r7, this));
    }

    @Override // com.yy.hiyo.relation.base.a
    public void TK(@Nullable final Function1<? super List<BlacklistInfo>, Unit> r4, @Nullable final Function2<? super Long, ? super String, Unit> r5) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(com.yy.appbase.account.b.n()));
        BatchGetBlackListReq.Builder r1 = new BatchGetBlackListReq.Builder();
        r1.uids = r0;
        BatchGetBlackListReq r2 = r1.build();
        net.ihago.room.srv.follow.a r3 = XO();
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.b(r2).a().a(new RelationService$requestBlacklist$1(r4, this, r5)).a(new RelationService$requestBlacklist$2(r5));
    }

    @NotNull
    public RelationModuleData TO() {
        return this.k;
    }

    @Override // com.yy.hiyo.relation.base.a
    @NotNull
    public BlacklistInfo Wk(long r3) {
        BlacklistInfo r4 = OO().m(com.yy.base.cache.h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "blacklistInfoCache[JCacheKey.buildCacheKey(uid)]");
        return r4;
    }

    @Override // com.yy.hiyo.relation.base.a
    public void h9(long r2, long r4, long r6, @Nullable final p<? super List<Long>, ? super Long, ? super Boolean, ? super List<Long>, ? super Long, Unit> r8, @Nullable final Function2<? super Long, ? super String, Unit> r9) {
        PullFriendsReq r3 = new PullFriendsReq.Builder().uid(Long.valueOf(r2)).version(Long.valueOf(r4)).timestamp(Long.valueOf(r6)).build();
        net.ihago.room.srv.follow.b r5 = YO();
        Intrinsics.checkNotNullExpressionValue(r3, HiAnalyticsConstant.Direction.REQUEST);
        r5.c(r3).a().a(new RelationService$requestAllFriendList$1(r8, this)).a(new RelationService$requestAllFriendList$2(r9));
    }

    @Override // com.yy.hiyo.relation.base.a
    public void ic(@NotNull List<Long> r3, @Nullable Function1<? super List<RelationInfo>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "uidList");
        if (com.yy.base.utils.g.e() == true) goto L5;
    L9:
        GetRelationReq r6 = new GetRelationReq.Builder().uids(r3).build();
        com.yy.hiyo.proto.r.o().H(r6, new h(this, r4, r5));
        return;
    L5:
        if (r3.isEmpty() == false) goto L9;
        throw new IllegalArgumentException("uidList不能为空");
    }

    @Override // com.yy.hiyo.relation.base.a
    public void ik(long r2, @Nullable final kotlin.jvm.functions.n<? super List<com.yy.hiyo.relation.base.follow.b>, ? super Boolean, ? super Long, Unit> r4, @Nullable final Function2<? super Long, ? super String, Unit> r5) {
        iP(r2, new RelationService$loadMoreFollowList$1(r4, this), new RelationService$loadMoreFollowList$2(r5, this));
    }

    @Override // com.yy.hiyo.relation.base.a
    public void l3(long r9, @Nullable Function1<? super BlacklistInfo, Unit> r11, @Nullable Function2<? super Long, ? super String, Unit> r12) {
        f0 r10 = new f0.e().e(x0.k(R.string.tips_block_user)).h(x0.k(R.string.str_button_cancel)).f(x0.k(R.string.dialog_btn_yes)).d(new e(r9, this, r11, r12)).a();
        this.mDialogLinkManager.x(r10);
    }

    @Override // com.yy.hiyo.relation.base.a
    public void lC(long r10, @Nullable Function1<? super RelationNumInfo, Unit> r12, @Nullable Function2<? super Long, ? super String, Unit> r13) {
        GetFollowDataReq r0 = new GetFollowDataReq.Builder().uid(Long.valueOf(r10)).build();
        com.yy.hiyo.proto.r.o().H(r0, new g(r10, this, r12, r13));
    }

    public final void mP(@NotNull String r2, long r3, boolean r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (c1.d() == true) goto L5;
        return;
    L5:
        if (r5 == false) goto L7;
    L12:
        if (r5 == false) goto L14;
        String r7 = "0";
    L11:
        com.yy.yylite.commonbase.hiido.i.I(r2, r3, r7);
        return;
    L14:
        r7 = String.valueOf(r6);
        goto L11
    L7:
        if (com.yy.hiyo.proto.r.o().v() == true) goto L9;
    L10:
        r7 = "250";
        goto L11
    L9:
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L12;
        goto L10
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.a);
    L6:
        int r0 = com.yy.framework.core.e.q;
        if (r4 != null) goto L10;
    L12:
        int r1 = com.yy.framework.core.e.s;
        if (r4 != null) goto L16;
        return;
    L16:
        if (r4.intValue() != r1) goto L20;
        Xq();
        return;
    L20:
        return;
    L10:
        if (r4.intValue() != r0) goto L12;
        preload();
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.relation.base.a
    public void preload() {
        Object[] r0 = new Object[0];
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.d("RelationService", "user is not logged in.", r0);
        return;
    L6:
        com.yy.base.logger.m.l("RelationService", "start preload relations.", r0);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r1 = VO();
        if (r1 == null) goto L9;
        r1.F(new n(this));
    L9:
        com.yy.appbase.data.j<com.yy.appbase.data.b> r2 = PO();
        if (r2 == null) goto L12;
        r2.F(new o(this));
    L12:
        com.yy.hiyo.relation.base.a.C2277a.a(this, null, null, 3, null);
        jP();
    }

    @Override // com.yy.hiyo.relation.base.a
    public void sO(long r1, @Nullable Function1<? super RelationInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4) {
        kP(r1, this, r3, r4);
    }

    @Override // com.yy.hiyo.relation.base.a
    public void ut(long r1, @Nullable final Function1<? super RelationInfo, Unit> r3, @Nullable final Function2<? super Long, ? super String, Unit> r4) {
        ic(r.e(Long.valueOf(r1)), new RelationService$requestRelation$1(r3), new RelationService$requestRelation$2(r4));
    }

    @Override // com.yy.hiyo.relation.base.a
    public void yi(long r3, @NotNull String r5, @NotNull String r6, @NotNull String r7, @Nullable Function0<Unit> r8, @NotNull Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r6, "cancelLabel");
        Intrinsics.checkNotNullParameter(r7, "okLabel");
        Intrinsics.checkNotNullParameter(r9, "okBlock");
        if ((!kotlin.text.h.C(r5)) == true) goto L7;
        UserInfoKS r4 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "serviceManager.getServic…ss.java).getUserInfo(uid)");
        r5 = x0.l(R.string.tips_profile_card_unfollow_dialog, new Object[]{r4.nick});
    L7:
        if ((!kotlin.text.h.C(r6)) == true) goto L11;
        r6 = x0.k(R.string.btn_profile_card_dialog_cancel);
    L11:
        if ((!kotlin.text.h.C(r7)) == true) goto L14;
        r7 = x0.k(R.string.btn_profile_card_dialog_unfollow);
    L14:
        this.mDialogLinkManager.x(new f0.e().e(r5).h(r6).f(r7).c(true).g(true).d(new i(r8, r9)).a());
    }

    @Override // com.yy.hiyo.relation.base.a
    @NotNull
    public RelationInfo zE(long r3) {
        RelationInfo r4 = UO().m(com.yy.base.cache.h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "relationInfoCache[JCacheKey.buildCacheKey(uid)]");
        return r4;
    }
}
