package com.yy.hiyo.channel.component.invite.friendV2.recent;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.util.w;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements com.yy.hiyo.channel.component.invite.friendV2.c {
    static final /* synthetic */ l<Object>[] l = null;

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friend.behavior.g c;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friend.b d;
    private CommonStatusLayout f;
    private SmartRefreshLayout g;
    private me.drakeet.multitype.f h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final w j;

    @NotNull
    private final kotlin.j k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    static {
        l = new l[]{z.i(new PropertyReference1Impl(c.class, "shareRecentPlayerService", "getShareRecentPlayerService()Lcom/yy/hiyo/channel/component/invite/friendV2/recent/IShareRecentPlayerService;", 0))};
    }

    public static final /* synthetic */ j a(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context b(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.g c(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b d(c r0) {
        return r0.d;
    }

    public static final /* synthetic */ me.drakeet.multitype.f e(c r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recent.a f(c r0) {
        return r0.j();
    }

    public static final /* synthetic */ void g(c r0, me.drakeet.multitype.f r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void h(c r0, SmartRefreshLayout r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void i(c r0, CommonStatusLayout r1) {
        r0.f = r1;
    }

    private final com.yy.hiyo.channel.component.invite.friendV2.recent.a j() {
        return (com.yy.hiyo.channel.component.invite.friendV2.recent.a) this.j.a(this, l[0]);
    }

    private final View k() {
        Object r0 = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-view>(...)");
        return (View) r0;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void N() {
        com.yy.hiyo.channel.component.invite.friendV2.c.a.a(this);
        com.yy.hiyo.channel.component.invite.friendV2.recent.a r0 = j();
        if (r0 == null) goto L6;
        k();
        this.i.d(r0.getData());
        String r1 = this.b.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.refresh(r1);
        return;
    }

    @KvoMethodAnnotation(name = "recentItemDataList", sourceClass = ShareRecentPlayerData.class)
    public final void dataRefreshed(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r0 == null) goto L45;
        KvoListHelper.a r1 = KvoListHelper.a(r6);
        int r7 = a.a[KvoListHelper.b(r6).ordinal()];
        me.drakeet.multitype.f r3 = null;
        if (r7 != 1) goto L7;
        me.drakeet.multitype.f r8 = this.h;
        if (r8 != null) goto L42;
        Intrinsics.x("listAdapter");
    L43:
        r3.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L42:
        r3 = r8;
        goto L43
    L7:
        if (r7 != 2) goto L9;
        me.drakeet.multitype.f r9 = this.h;
        if (r9 != null) goto L36;
        Intrinsics.x("listAdapter");
    L37:
        int r10 = r1.a;
        int r2 = r1.b;
    L38:
        r3.notifyItemRangeChanged(r10, r2);
        return;
    L36:
        r3 = r9;
        goto L37
    L9:
        if (r7 != 3) goto L11;
        me.drakeet.multitype.f r11 = this.h;
        if (r11 != null) goto L31;
        Intrinsics.x("listAdapter");
    L32:
        r3.notifyItemRangeRemoved(r1.a, r1.b);
        return;
    L31:
        r3 = r11;
        goto L32
    L11:
        if (r7 != 4) goto L13;
        me.drakeet.multitype.f r12 = this.h;
        if (r12 != null) goto L26;
        Intrinsics.x("listAdapter");
    L27:
        int r13 = r1.a;
        r3.notifyItemMoved(r13, r1.b + r13);
        return;
    L26:
        r3 = r12;
        goto L27
    L13:
        if (r7 != 5) goto L49;
        me.drakeet.multitype.f r14 = this.h;
        if (r14 != null) goto L18;
        Intrinsics.x("listAdapter");
        r14 = null;
    L18:
        r14.y(r0);
        me.drakeet.multitype.f r15 = this.h;
        if (r15 != null) goto L21;
        Intrinsics.x("listAdapter");
    L22:
        r10 = 0;
        r2 = r0.size();
        goto L38
    L21:
        r3 = r15;
        goto L22
    L49:
        return;
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = ShareRecentPlayerData.class)
    public final void hasMoreData(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Boolean r5 = (Boolean) r4.o();
        if (r5 != null) goto L5;
        r5 = Boolean.FALSE;
    L5:
        boolean r6 = r5.booleanValue();
        SmartRefreshLayout r0 = this.g;
        SmartRefreshLayout r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L8:
        r0.r();
        SmartRefreshLayout r2 = this.g;
        if (r2 != null) goto L11;
        Intrinsics.x("refreshLayout");
    L12:
        r1.K(r6);
        return;
    L11:
        r1 = r2;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NotNull
    public CharSequence name() {
        String r0 = x0.k(R.string.title_share_to_recent_player);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_share_to_recent_player)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void onDetached() {
        com.yy.hiyo.channel.component.invite.friendV2.c.a.b(this);
        this.i.a();
    }

    @KvoMethodAnnotation(name = "requestStatus", sourceClass = ShareRecentPlayerData.class)
    @Nullable
    public final ShareRecentPlayerData.RequestStatus pageStatus(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        ShareRecentPlayerData.RequestStatus r6 = (ShareRecentPlayerData.RequestStatus) r5.o();
        CommonStatusLayout r0 = null;
        if (r6 == null) goto L45;
        if (r6 != ShareRecentPlayerData.RequestStatus.IDLE) goto L25;
        SmartRefreshLayout r1 = this.g;
        if (r1 != null) goto L9;
        Intrinsics.x("refreshLayout");
        r1 = null;
    L9:
        r1.r();
        me.drakeet.multitype.f r2 = this.h;
        if (r2 != null) goto L13;
        Intrinsics.x("listAdapter");
        r2 = null;
    L13:
        if (r2.s().size() != 0) goto L19;
        CommonStatusLayout r3 = this.f;
        if (r3 != null) goto L17;
        Intrinsics.x("statusLayout");
    L18:
        r0.showNoData(R.string.tip_share_to_recent_no_data);
        return r6;
    L17:
        r0 = r3;
        goto L18
    L19:
        CommonStatusLayout r4 = this.f;
        if (r4 != null) goto L22;
        Intrinsics.x("statusLayout");
    L23:
        r0.showContent();
        return r6;
    L22:
        r0 = r4;
        goto L23
    L25:
        if (r6 != ShareRecentPlayerData.RequestStatus.REFRESHING) goto L35;
        SmartRefreshLayout r7 = this.g;
        if (r7 != null) goto L29;
        Intrinsics.x("refreshLayout");
        r7 = null;
    L29:
        r7.r();
        CommonStatusLayout r8 = this.f;
        if (r8 != null) goto L32;
        Intrinsics.x("statusLayout");
    L33:
        r0.showLoading();
        return r6;
    L32:
        r0 = r8;
        goto L33
    L35:
        if (r6 != ShareRecentPlayerData.RequestStatus.REFRESHING_ERROR) goto L49;
        SmartRefreshLayout r9 = this.g;
        if (r9 != null) goto L39;
        Intrinsics.x("refreshLayout");
        r9 = null;
    L39:
        r9.r();
        CommonStatusLayout r10 = this.f;
        if (r10 != null) goto L42;
        Intrinsics.x("statusLayout");
    L43:
        r0.showError();
        return r6;
    L42:
        r0 = r10;
        goto L43
    L49:
        return r6;
    L45:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NotNull
    public View t0() {
        return k();
    }
}
