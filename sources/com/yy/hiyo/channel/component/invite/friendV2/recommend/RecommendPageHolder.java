package com.yy.hiyo.channel.component.invite.friendV2.recommend;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.util.w;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RecommendPageHolder implements com.yy.hiyo.channel.component.invite.friendV2.c {
    static final /* synthetic */ l<Object>[] k = null;

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @NotNull
    private final g c;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friend.b d;
    private CommonStatusLayout f;
    private me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final w i;

    @NotNull
    private final kotlin.j j;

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
        k = new l[]{z.i(new PropertyReference1Impl(RecommendPageHolder.class, "recommendPageService", "getRecommendPageService()Lcom/yy/hiyo/channel/component/invite/friendV2/recommend/IRecommendPageService;", 0))};
    }

    public RecommendPageHolder(@NotNull Context r2, @NotNull j r3, @NotNull g r4, @NotNull com.yy.hiyo.channel.component.invite.friend.b r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "friendInviteBehavior");
        Intrinsics.checkNotNullParameter(r5, "friendListCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = new w(com.yy.hiyo.channel.component.invite.friendV2.recommend.a.class);
        this.j = k.b(new RecommendPageHolder$view$2(this));
    }

    public static final /* synthetic */ j a(RecommendPageHolder r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context b(RecommendPageHolder r0) {
        return r0.a;
    }

    public static final /* synthetic */ g c(RecommendPageHolder r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b d(RecommendPageHolder r0) {
        return r0.d;
    }

    public static final /* synthetic */ me.drakeet.multitype.f e(RecommendPageHolder r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recommend.a f(RecommendPageHolder r0) {
        return r0.i();
    }

    public static final /* synthetic */ void g(RecommendPageHolder r0, me.drakeet.multitype.f r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void h(RecommendPageHolder r0, CommonStatusLayout r1) {
        r0.f = r1;
    }

    private final com.yy.hiyo.channel.component.invite.friendV2.recommend.a i() {
        return (com.yy.hiyo.channel.component.invite.friendV2.recommend.a) this.i.a(this, k[0]);
    }

    private final View j() {
        Object r0 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-view>(...)");
        return (View) r0;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void N() {
        com.yy.hiyo.channel.component.invite.friendV2.c.a.a(this);
        com.yy.hiyo.channel.component.invite.friendV2.recommend.a r0 = i();
        if (r0 == null) goto L12;
        j();
        me.drakeet.multitype.f r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("listAdapter");
        r1 = null;
    L8:
        if (r1.s().isEmpty() == false) goto L10;
        r0.Mz();
    L10:
        this.h.d(r0.getData());
        return;
    }

    @KvoMethodAnnotation(name = "recommendItemList", sourceClass = RecommendPageData.class)
    public final void dataRefreshed(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r0 == null) goto L45;
        KvoListHelper.a r1 = KvoListHelper.a(r6);
        int r7 = a.a[KvoListHelper.b(r6).ordinal()];
        me.drakeet.multitype.f r3 = null;
        if (r7 != 1) goto L7;
        me.drakeet.multitype.f r8 = this.g;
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
        me.drakeet.multitype.f r9 = this.g;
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
        me.drakeet.multitype.f r11 = this.g;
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
        me.drakeet.multitype.f r12 = this.g;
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
        me.drakeet.multitype.f r14 = this.g;
        if (r14 != null) goto L18;
        Intrinsics.x("listAdapter");
        r14 = null;
    L18:
        r14.y(r0);
        me.drakeet.multitype.f r15 = this.g;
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

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NotNull
    public CharSequence name() {
        String r0 = x0.k(R.string.title_tab_share_recommend);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_tab_share_recommend)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void onDetached() {
        com.yy.hiyo.channel.component.invite.friendV2.c.a.b(this);
        this.h.a();
    }

    @KvoMethodAnnotation(name = "recommendPageStatus", sourceClass = RecommendPageData.class)
    @Nullable
    public final RecommendPageData.RequestStatus pageStatus(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        RecommendPageData.RequestStatus r5 = (RecommendPageData.RequestStatus) r4.o();
        CommonStatusLayout r0 = null;
        if (r5 == null) goto L36;
        if (r5 != RecommendPageData.RequestStatus.IDLE) goto L22;
        me.drakeet.multitype.f r1 = this.g;
        if (r1 != null) goto L10;
        Intrinsics.x("listAdapter");
        r1 = null;
    L10:
        if (r1.s().size() != 0) goto L16;
        CommonStatusLayout r2 = this.f;
        if (r2 != null) goto L14;
        Intrinsics.x("statusLayout");
    L15:
        r0.showNoData();
        return r5;
    L14:
        r0 = r2;
        goto L15
    L16:
        CommonStatusLayout r3 = this.f;
        if (r3 != null) goto L19;
        Intrinsics.x("statusLayout");
    L20:
        r0.showContent();
        return r5;
    L19:
        r0 = r3;
        goto L20
    L22:
        if (r5 != RecommendPageData.RequestStatus.REFRESHING) goto L29;
        CommonStatusLayout r6 = this.f;
        if (r6 != null) goto L26;
        Intrinsics.x("statusLayout");
    L27:
        r0.showLoading();
        return r5;
    L26:
        r0 = r6;
        goto L27
    L29:
        if (r5 != RecommendPageData.RequestStatus.ERROR) goto L40;
        CommonStatusLayout r7 = this.f;
        if (r7 != null) goto L33;
        Intrinsics.x("statusLayout");
    L34:
        r0.showError();
        return r5;
    L33:
        r0 = r7;
        goto L34
    L40:
        return r5;
    L36:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NotNull
    public View t0() {
        return j();
    }
}
