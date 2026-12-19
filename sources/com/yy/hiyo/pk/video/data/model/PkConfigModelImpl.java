package com.yy.hiyo.pk.video.data.model;

import android.text.TextUtils;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.q;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.BcLv;
import net.ihago.money.api.pksys.GetPkInfoReq;
import net.ihago.money.api.pksys.GetPkInfoRes;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.GetOtherMediaStatusReq;
import net.ihago.show.api.pk.GetOtherMediaStatusRes;
import net.ihago.show.api.pk.MediaStatus;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.SetOtherSideMediaStatusReq;
import net.ihago.show.api.pk.SetOtherSideMediaStatusRes;
import net.ihago.show.api.pk.UserPkStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkConfigModelImpl implements h {

    @Nullable
    private com.yy.hiyo.pk.video.data.entity.h a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    public static final class a extends k<GetOtherMediaStatusRes> {
        final /* synthetic */ PkConfigModelImpl g;
        final /* synthetic */ String h;

        a(PkConfigModelImpl r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOtherMediaStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            m.d("FTPK_PkData", "GetOtherMediaStatusReq code :" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOtherMediaStatusRes) r1, r2, r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void x(@NotNull GetOtherMediaStatusRes r12, long r13, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r12, "res");
            super.w(r12, r13, r15);
            if (r.u(r13) == false) goto L33;
            com.yy.hiyo.pk.video.data.entity.f r14 = (com.yy.hiyo.pk.video.data.entity.f) PkConfigModelImpl.c(this.g).f();
            Long r16 = null;
            if (r14 == null) goto L7;
            com.yy.hiyo.pk.video.data.entity.g r17 = r14.a();
        L8:
            MediaStatus r18 = r12.media_status;
            MediaStatus r1 = MediaStatus.MS_Video;
            if (r18 == r1) goto L11;
            boolean r19 = true;
        L12:
            if (r19 == true) goto L14;
            if (r17 != null) goto L14;
        L20:
            PkPhaseInfo r110 = (PkPhaseInfo) PkConfigModelImpl.J(this.g).f();
            if (r110 == null) goto L25;
            PkInfo r111 = r110.other_pk_info;
            if (r111 == null) goto L25;
            r16 = r111.uid;
        L25:
            if (r16 != null) goto L27;
            long r112 = 0;
        L28:
            long r5 = r112;
            String r4 = this.h;
            if (r12.media_status == r1) goto L31;
            boolean r7 = true;
        L32:
            this.g.p(new com.yy.hiyo.pk.video.data.entity.g(r4, r5, r7, false, 8, null));
            return;
        L31:
            r7 = false;
            goto L32
        L27:
            r112 = r16.longValue();
        L14:
            if (r17 != null) goto L16;
        L18:
            boolean r113 = false;
        L19:
            if (r113 == false) goto L20;
            return;
        L16:
            if (r19 != r17.c()) goto L18;
            r113 = true;
            goto L19
        L11:
            r19 = false;
            goto L12
        L7:
            r17 = null;
            goto L8
        L33:
            m.d("FTPK_PkData", "GetOtherMediaStatusReq code :" + r13, new Object[0]);
        }
    }

    public static final class b extends k<GetPkInfoRes> {
        final /* synthetic */ PkConfigModelImpl g;

        b(PkConfigModelImpl r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPkInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            m.d("FTPK_PkData", "GetPkInfoReq fail code :" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPkInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPkInfoRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (r.u(r5) == false) goto L11;
            com.yy.hiyo.pk.video.data.entity.m r6 = new com.yy.hiyo.pk.video.data.entity.m();
            r6.h(r4.my_icon);
            r6.f(r4.other_icon);
            Long r8 = r4.my_add_power;
            Intrinsics.checkNotNullExpressionValue(r8, "res.my_add_power");
            if (r8.longValue() <= 0) goto L7;
            r6.g(r4.my_add_power);
        L7:
            Long r9 = r4.other_add_power;
            Intrinsics.checkNotNullExpressionValue(r9, "res.other_add_power");
            if (r9.longValue() <= 0) goto L10;
            r6.e(r4.other_add_power);
        L10:
            PkConfigModelImpl.I(this.g).q(r6);
            return;
        L11:
            m.d("FTPK_PkData", "GetPkInfoReq fail code :" + r5, new Object[0]);
        }
    }

    public static final class c extends k<SetOtherSideMediaStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        c(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetOtherSideMediaStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetOtherSideMediaStatusRes) r1, r2, r4);
        }

        public void x(@NotNull SetOtherSideMediaStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r4 = this.g;
            if (r4 == null) goto L11;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r6 = this.g;
            if (r6 == null) goto L13;
            r6.W8((int) r3, r5, new Object[0]);
            return;
        }
    }

    public PkConfigModelImpl() {
        this.b = kotlin.k.b(PkConfigModelImpl$mVideoPkRoomStatusData$2.INSTANCE);
        this.c = kotlin.k.b(PkConfigModelImpl$mVideoPkRoomData$2.INSTANCE);
        this.d = kotlin.k.b(PkConfigModelImpl$mVideoPkRankingData$2.INSTANCE);
        this.e = kotlin.k.b(PkConfigModelImpl$mMediaStatusData$2.INSTANCE);
        this.f = kotlin.k.b(PkConfigModelImpl$mPkRoomLevelData$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a I(PkConfigModelImpl r0) {
        return r0.O();
    }

    public static final /* synthetic */ t J(PkConfigModelImpl r0) {
        return r0.S();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.f> L() {
        return (t) this.e.getValue();
    }

    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.video.data.entity.m> O() {
        return (com.yy.appbase.safelivedata.a) this.f.getValue();
    }

    private final t<q> R() {
        return (t) this.d.getValue();
    }

    private final t<PkPhaseInfo> S() {
        return (t) this.c.getValue();
    }

    private final t<ConnectInfo> T() {
        return (t) this.b.getValue();
    }

    private final List<PkUserData> U(List<Long> r17, List<String> r18) {
        if (r17 == null) goto L17;
        if (r18 == null) goto L17;
        if (r17.size() != r18.size()) goto L17;
        ArrayList r1 = new ArrayList();
        int r2 = 0;
        Iterator<T> r3 = r17.iterator();
    L10:
        if (r3.hasNext() == false) goto L15;
        Object r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L14;
        kotlin.collections.r.v();
    L14:
        r1.add(new PkUserData(((Number) r4).longValue(), "", r18.get(r2), UserPkStatus.USER_PKSTATUS_NONE.getValue(), "", null, 32, null));
        r2 = r5;
        goto L10
    L15:
        return r1;
    L17:
        return new ArrayList();
    }

    private final boolean W(List<PkUserData> r8, List<Long> r9) {
        if (r8.size() == r9.size()) goto L5;
        return false;
    L5:
        Iterator<T> r10 = r8.iterator();
        int r0 = 0;
    L7:
        if (r10.hasNext() == false) goto L15;
        Object r1 = r10.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        if (((PkUserData) r1).getUid() != r9.get(r0).longValue()) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final boolean Z(List<PkUserData> r5, List<String> r6) {
        if (r5.size() == r6.size()) goto L5;
        return false;
    L5:
        Iterator<T> r7 = r5.iterator();
        int r0 = 0;
    L7:
        if (r7.hasNext() == false) goto L15;
        Object r1 = r7.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        if (Intrinsics.c(((PkUserData) r1).getAvatar(), r6.get(r0)) == false) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final boolean a0(q r3, List<Long> r4, List<String> r5, List<Long> r6, List<String> r7) {
        if (r3.b().isEmpty() == true) goto L5;
    L15:
        List<PkUserData> r0 = r3.b();
        if (r4 != null) goto L19;
        r4 = new ArrayList();
    L19:
        if (W(r0, r4) == false) goto L36;
        List<PkUserData> r8 = r3.b();
        if (r5 != null) goto L24;
        r5 = new ArrayList();
    L24:
        if (Z(r8, r5) == false) goto L38;
        List<PkUserData> r9 = r3.a();
        if (r6 != null) goto L29;
        r6 = new ArrayList();
    L29:
        if (W(r9, r6) == false) goto L39;
        List<PkUserData> r10 = r3.a();
        if (r7 != null) goto L34;
        r7 = new ArrayList();
    L34:
        if (Z(r10, r7) == false) goto L40;
        return true;
    L40:
        return false;
    L39:
        return false;
    L38:
        return false;
    L36:
        return false;
    L5:
        if (com.yy.base.utils.r.f(r4) == true) goto L9;
        if (com.yy.base.utils.r.f(r5) == false) goto L15;
    L9:
        if (r3.a().isEmpty() == false) goto L13;
        if (com.yy.base.utils.r.f(r6) == false) goto L13;
    L14:
        return true;
    L13:
        if (com.yy.base.utils.r.f(r7) == false) goto L15;
        goto L14
    }

    private final void b0(ConnectInfo r3) {
        ConnectInfo r0 = T().f();
        if (r0 != null) goto L5;
    L6:
        T().q(r3);
        return;
    L5:
        if (Intrinsics.c(r0.status, r3.status) == false) goto L6;
    }

    public static final /* synthetic */ t c(PkConfigModelImpl r0) {
        return r0.L();
    }

    private final void c0(PkPhaseInfo r5) {
        if (TextUtils.isEmpty(r5.pk_id) == false) goto L5;
        return;
    L5:
        PkPhaseInfo r0 = S().f();
        if (r0 == null) goto L13;
        Integer r1 = r5.phase;
        int r2 = EPhase.EPHASE_PK_NOSTART.getValue();
        if (r1 == null) goto L13;
        if (r1.intValue() != r2) goto L13;
        PkPhaseInfo.Builder r3 = new PkPhaseInfo.Builder();
        r3.pk_id = r5.pk_id;
        Integer r4 = r5.phase;
        Intrinsics.checkNotNullExpressionValue(r4, "info.phase");
        r3.phase = r4.intValue();
        Long r6 = r5.count_down;
        Intrinsics.checkNotNullExpressionValue(r6, "info.count_down");
        r3.count_down = r6.longValue();
        Long r7 = r5.start_timestamp;
        Intrinsics.checkNotNullExpressionValue(r7, "info.start_timestamp");
        r3.start_timestamp = r7.longValue();
        r3.pk_info = r0.pk_info;
        r3.other_pk_info = r0.other_pk_info;
        r3.punish = r0.punish;
        S().q(r3.build());
        return;
    L13:
        S().q(r5);
        PkInfo r8 = r5.pk_info;
        List<String> r9 = null;
        if (r8 == null) goto L16;
        List<Long> r10 = r8.contribution_uids;
    L17:
        if (r8 == null) goto L19;
        List<String> r11 = r8.contribution_avatars;
    L20:
        PkInfo r12 = r5.other_pk_info;
        if (r12 == null) goto L23;
        List<Long> r13 = r12.contribution_uids;
    L24:
        if (r12 == null) goto L26;
        r9 = r12.contribution_avatars;
    L26:
        d0(r10, r11, r13, r9);
        return;
    L23:
        r13 = null;
        goto L24
    L19:
        r11 = null;
        goto L20
    L16:
        r10 = null;
        goto L17
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void B(@NotNull u<PkPhaseInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        S().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void C(long r8, long r10) {
        O().q(com.yy.hiyo.pk.video.data.entity.m.e.b(O().f(), r8, r10));
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void H(@NotNull u<com.yy.hiyo.pk.video.data.entity.f> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        L().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void K(@NotNull String r3, long r4, long r6, @NotNull PkPhaseInfo r8) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r8, "pkData");
        Integer r0 = r8.phase;
        int r1 = EPhase.EPHASE_PKING.getValue();
        if (r0 != null) goto L6;
    L7:
        Integer r2 = r8.phase;
        int r5 = EPhase.EPHASE_PK_SHOWRESULT.getValue();
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.intValue() == r5) goto L13;
        return;
    L13:
        Integer r7 = r8.phase;
        int r9 = EPhase.EPHASE_PK_SHOWRESULT.getValue();
        if (r7 != null) goto L17;
    L19:
        String r10 = "";
    L20:
        GetPkInfoReq r11 = new GetPkInfoReq.Builder().my_uid(Long.valueOf(r4)).other_uid(Long.valueOf(r6)).pk_id(r10).build();
        r.o().N(r3, r11, new b(this));
        return;
    L17:
        if (r7.intValue() != r9) goto L19;
        r10 = r8.pk_id;
        goto L20
    L6:
        if (r0.intValue() == r1) goto L13;
        goto L7
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void P(@NotNull PkPhaseInfo r2, @NotNull ConnectInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "status");
        c0(r2);
        b0(r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.a
    public void a() {
        t<q> r0 = R();
        PkDataManager.a r1 = PkDataManager.f;
        r0.p(r1.c());
        S().p(r1.c());
        T().p(r1.c());
        O().p(r1.c());
    }

    public void d0(@Nullable List<Long> r8, @Nullable List<String> r9, @Nullable List<Long> r10, @Nullable List<String> r11) {
        q r2 = R().f();
        if (r2 != null) goto L5;
    L6:
        R().q(new q(U(r8, r9), U(r10, r11)));
        m.l("FTPK_PkData", "add info :" + R().f(), new Object[0]);
        return;
    L5:
        if (a0(r2, r8, r9, r10, r11) == false) goto L6;
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void f(@NotNull u<com.yy.hiyo.pk.video.data.entity.m> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        O().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void h(@NotNull u<com.yy.hiyo.pk.video.data.entity.m> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        O().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void i(@NotNull u<q> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        R().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void j(@NotNull String r3, @NotNull MediaStatus r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "status");
        SetOtherSideMediaStatusReq r6 = new SetOtherSideMediaStatusReq.Builder().media_status(r4).build();
        r.o().N(r3, r6, new c(r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void l(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "otherCid");
        GetOtherMediaStatusReq r0 = new GetOtherMediaStatusReq.Builder().build();
        r.o().N(r4, r0, new a(this, r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void m(@NotNull BcLv r5, @NotNull BcLv r6) {
        Intrinsics.checkNotNullParameter(r5, "myStage");
        Intrinsics.checkNotNullParameter(r6, "otherStage");
        com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.video.data.entity.m> r0 = O();
        com.yy.hiyo.pk.video.data.entity.m.a r1 = com.yy.hiyo.pk.video.data.entity.m.e;
        com.yy.hiyo.pk.video.data.entity.m r2 = O().f();
        String r7 = r5.icon;
        Intrinsics.checkNotNullExpressionValue(r7, "myStage.icon");
        String r8 = r6.icon;
        Intrinsics.checkNotNullExpressionValue(r8, "otherStage.icon");
        r0.q(r1.a(r2, r7, r8));
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void o(@NotNull u<q> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        R().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void p(@NotNull com.yy.hiyo.pk.video.data.entity.g r23) {
        Intrinsics.checkNotNullParameter(r23, "pkMediaStatus");
        PkPhaseInfo r1 = r().f();
        long r4 = 0;
        String r6 = "";
        if (r1 == null) goto L7;
        PkInfo r2 = r1.pk_info;
        if (r2 == null) goto L7;
        String r7 = r2.room_id;
        Intrinsics.checkNotNullExpressionValue(r7, "it.room_id");
        Long r3 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        String r11 = r7;
        long r12 = r3.longValue();
    L8:
        PkPhaseInfo r5 = r().f();
        if (r5 == null) goto L13;
        PkInfo r8 = r5.other_pk_info;
        if (r8 == null) goto L13;
        r6 = r8.room_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.room_id");
        Long r9 = r8.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "it.uid");
        r4 = r9.longValue();
    L13:
        long r16 = r4;
        String r15 = r6;
        String r10 = r23.a();
        com.yy.hiyo.pk.video.data.entity.g r13 = null;
        boolean r14 = true;
        boolean r17 = false;
        if (Intrinsics.c(r10, r15) == false) goto L23;
        com.yy.hiyo.pk.video.data.entity.f r18 = L().f();
        if (r18 == null) goto L18;
        r13 = r18.b();
    L18:
        if (r13 != null) goto L20;
        r13 = new com.yy.hiyo.pk.video.data.entity.g(r11, r12, true, false, 8, null);
        r17 = true;
    L20:
        t<com.yy.hiyo.pk.video.data.entity.f> r19 = L();
        com.yy.hiyo.pk.video.data.entity.f r20 = new com.yy.hiyo.pk.video.data.entity.f(r13, r23, true, r17);
    L21:
        r19.q(r20);
        return;
    L23:
        if (Intrinsics.c(r10, r11) == false) goto L31;
        com.yy.hiyo.pk.video.data.entity.f r21 = L().f();
        if (r21 == null) goto L27;
        r13 = r21.a();
    L27:
        if (r13 != null) goto L29;
        r13 = new com.yy.hiyo.pk.video.data.entity.g(r15, r16, true, false, 8, null);
    L30:
        r19 = L();
        r20 = new com.yy.hiyo.pk.video.data.entity.f(r23, r13, false, r14);
        goto L21
    L29:
        r14 = false;
        goto L30
    L31:
        m.d("FTPK_PkData", "updateOtherMediaStatus: target cid: " + r23.a() + ", owner cid:" + r11 + ", other cid: " + r15, new Object[0]);
        return;
    L7:
        r12 = 0;
        r11 = "";
        goto L8
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    @NotNull
    public t<PkPhaseInfo> r() {
        return S();
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void t(@NotNull u<PkPhaseInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        S().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    @NotNull
    public t<q> v() {
        return R();
    }

    @Override // com.yy.hiyo.pk.video.data.model.h
    public void x(@NotNull com.yy.hiyo.pk.video.data.entity.h r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.a = r2;
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    public void y(@NotNull u<com.yy.hiyo.pk.video.data.entity.f> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        L().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.b
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.m> z() {
        return O();
    }
}
