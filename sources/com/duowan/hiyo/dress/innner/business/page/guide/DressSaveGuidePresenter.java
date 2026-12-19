package com.duowan.hiyo.dress.innner.business.page.guide;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetDressUp3DRoomListReq;
import net.ihago.room.api.rrec.GetDressUp3DRoomListRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressSaveGuidePresenter {

    @NotNull
    public static final a b = null;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetDressUp3DRoomListRes> {
        final /* synthetic */ com.yy.base.callback.a<List<RoomTabItem>> g;

        b(com.yy.base.callback.a<List<RoomTabItem>> r1) {
            this.g = r1;
            super("DressSaveGuidePresenter");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetDressUp3DRoomListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("DressSaveGuidePresenter", "onError reason: " + r3 + ", code: " + r4, new Object[0]);
            this.g.onResponse(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetDressUp3DRoomListRes) r1, r2, r4);
        }

        public void x(@NotNull GetDressUp3DRoomListRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l("DressSaveGuidePresenter", "onResponse code: " + r4 + ", msg: " + r6, new Object[0]);
            if (r.u(r4) == false) goto L5;
            com.yy.base.callback.a<List<RoomTabItem>> r5 = this.g;
            List<RoomTabItem> r7 = r3.chs;
            Intrinsics.checkNotNullExpressionValue(r7, "message.chs");
            r5.onResponse(kotlin.collections.r.X0(r7));
            return;
        L5:
            this.g.onResponse(null);
        }
    }

    static {
        b = new a(null);
    }

    public DressSaveGuidePresenter() {
    }

    public static /* synthetic */ void a(DressSaveGuidePresenter r0, Context r1, String r2, String r3, String r4, String r5, Function1 r6, List r7) {
        g(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void b(DressSaveGuidePresenter r0, com.yy.framework.core.ui.dialog.frame.h r1) {
        r0.a = r1;
    }

    private final void e(com.yy.base.callback.a<List<RoomTabItem>> r5) {
        GetDressUp3DRoomListReq r0 = new GetDressUp3DRoomListReq.Builder().page(new Page.Builder().offset(0L).limit(100L).build()).build();
        r.o().M(r0, new b(r5));
    }

    private final void f(final Context r10, final String r11, final String r12, final String r13, final String r14, final Function1<? super Integer, Unit> r15) {
        e(new d(this, r10, r11, r12, r13, r14, r15));
    }

    private static final void g(final DressSaveGuidePresenter r12, Context r13, String r14, String r15, String r16, String r17, final Function1 r18, List r19) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r13, "$context");
        Intrinsics.checkNotNullParameter(r15, "$gid");
        Intrinsics.checkNotNullParameter(r16, "$source");
        Intrinsics.checkNotNullParameter(r17, "$showSource");
        Intrinsics.checkNotNullParameter(r18, "$dismissListener");
        if (r19 == null) goto L5;
        int r4 = r19.size();
    L7:
        if (r4 >= 4) goto L9;
        r18.invoke(1);
        return;
    L9:
        if (r12.a != null) goto L11;
        r12.a = new com.yy.framework.core.ui.dialog.frame.h(r13);
    L11:
        com.duowan.hiyo.dress.innner.business.page.guide.b r1 = new com.duowan.hiyo.dress.innner.business.page.guide.b(r14, r15, r16, new DressSaveGuidePresenter$showDialogInner$1$mDismissListener$1(r18, r12), r17);
        com.yy.framework.core.ui.dialog.frame.h r0 = r12.a;
        if (r0 == null) goto L14;
        r0.x(r1);
    L14:
        Intrinsics.e(r19);
        r1.c(r19);
        if (TextUtils.isEmpty(r14) == true) goto L19;
        ((l) ServiceManagerProxy.getService(l.class)).tm(r14).M2().b6(true);
        return;
    L19:
        return;
    L5:
        r4 = 0;
        goto L7
    }

    public final void c(@NotNull Context r8, @NotNull String r9, @NotNull String r10, @NotNull Function1<? super Integer, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "gid");
        Intrinsics.checkNotNullParameter(r10, "showSource");
        Intrinsics.checkNotNullParameter(r11, "dismissListener");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        if (com.yy.appbase.extensions.f.f(r0) == false) goto L5;
    L8:
        f(r8, null, r9, "1", r10, r11);
        return;
    L5:
        if (d1.g("key_show_sync_3d_avatar_dialog", true) == false) goto L8;
        r11.invoke(0);
    }

    public final void d() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.a = null;
    }

    public final void h(@NotNull Context r9, @Nullable String r10, @NotNull String r11, @NotNull String r12, @NotNull Function1<? super Integer, Unit> r13) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r11, "gid");
        Intrinsics.checkNotNullParameter(r12, "showSource");
        Intrinsics.checkNotNullParameter(r13, "dismissListener");
        f(r9, r10, r11, "1", r12, r13);
    }
}
