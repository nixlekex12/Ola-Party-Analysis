package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.recommend.bean.q;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.hiyo.channel.base.service.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p extends com.yy.hiyo.channel.module.recommend.v2.data.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.n e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.f<GetGroups4NewUserRes> {
        final /* synthetic */ p a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> b;

        b(p r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("TeamUpHallGroupRepository", "requestRefresh(groupId=" + this.a.i().c() + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable GetGroups4NewUserRes r7) {
            t<Boolean> r0 = this.a.c();
            Boolean r1 = Boolean.FALSE;
            r0.q(r1);
            this.a.d().clear();
            this.a.b().q(r1);
            if (r7 == null) goto L5;
            p r2 = this.a;
            List<GroupInfo> r8 = r7.groups;
            Intrinsics.checkNotNullExpressionValue(r8, "data.groups");
            List r9 = p.h(r2, r8);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r9, false)));
            this.a.d().addAll(r9);
            return;
        L5:
            this.a.g(0);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(GetGroups4NewUserRes r1) {
            b(r1);
        }
    }

    static {
        f = new a(null);
    }

    public p(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r2) {
        Intrinsics.checkNotNullParameter(r2, "group");
        this.e = r2;
    }

    public static final /* synthetic */ List h(p r0, List r1) {
        return r0.j(r1);
    }

    private final List<com.yy.appbase.recommend.bean.c> j(List<GroupInfo> r9) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION);
        if ((r0 instanceof c5) == false) goto L5;
        c5 r1 = (c5) r0;
    L6:
        if (r1 == null) goto L8;
        List<GroupChatClassificationData> r2 = r1.a();
    L9:
        ArrayList r3 = new ArrayList(r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L11:
        if (r10.hasNext() == false) goto L27;
        q r4 = DataBeanFactory.a.y((GroupInfo) r10.next());
        if (r2 == null) goto L25;
        Iterator<T> r5 = r2.iterator();
    L16:
        if (r5.hasNext() == false) goto L23;
        Object r6 = r5.next();
        if (((GroupChatClassificationData) r6).getId() != r4.getFirstType()) goto L20;
        boolean r7 = true;
    L21:
        if (r7 == false) goto L16;
    L24:
        GroupChatClassificationData r8 = (GroupChatClassificationData) r6;
    L26:
        r4.setClassificationData(r8);
        r3.add(r4);
        goto L11
    L20:
        r7 = false;
        goto L21
    L23:
        r6 = null;
        goto L24
    L25:
        r8 = null;
        goto L26
    L27:
        return r3;
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> e(@Nullable String r1) {
        return new t();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> f(@Nullable String r4) {
        c().q(Boolean.TRUE);
        t r5 = new t();
        ((n1) ServiceManagerProxy.c().U(n1.class)).bI(true, new b(this, r5));
        return r5;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n i() {
        return this.e;
    }
}
