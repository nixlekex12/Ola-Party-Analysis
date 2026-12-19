package com.yy.hiyo.relation.symbol;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.service.o;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.RelationModuleData;
import com.yy.hiyo.relation.symbol.widget.SymbolUpgradeDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.ymicro.srv.cpadvanced.BatchGetCurrentFriendSignReq;
import net.ihago.ymicro.srv.cpadvanced.BatchGetCurrentFriendSignRes;
import net.ihago.ymicro.srv.cpadvanced.CurrFriendSignInfo;
import net.ihago.ymicro.srv.cpadvanced.FriendSignChangeNotify;
import net.ihago.ymicro.srv.cpadvanced.FriendSignLevelUpNotify;
import net.ihago.ymicro.srv.cpadvanced.FriendSignNotify;
import net.ihago.ymicro.srv.cpadvanced.GetCurrentFriendSignReq;
import net.ihago.ymicro.srv.cpadvanced.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FriendSymbolService implements com.yy.hiyo.relation.base.symbol.c, t {

    @NotNull
    public static final a j = null;

    @NotNull
    private final j a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @Nullable
    private FriendSignLevelUpNotify f;

    @NotNull
    private final b g;

    @NotNull
    private final j h;

    @NotNull
    private final Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<FriendSignNotify> {
        final /* synthetic */ FriendSymbolService a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Uri.values().length];
                r0[Uri.URI_FRIEND_SIGN_CHANGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[Uri.URI_FRIEND_SIGN_LEVEL_UP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        b(FriendSymbolService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FriendSignNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            Uri r0 = r3.uri;
            if (r0 != null) goto L5;
            int r1 = -1;
        L7:
            if (r1 != 1) goto L9;
            FriendSymbolService r2 = this.a;
            FriendSignChangeNotify r4 = r3.friend_sign_change_notify;
            Intrinsics.checkNotNullExpressionValue(r4, "notify.friend_sign_change_notify");
            FriendSymbolService.l(r2, r4);
            return;
        L9:
            if (r1 != 2) goto L15;
            FriendSymbolService r5 = this.a;
            FriendSignLevelUpNotify r6 = r3.friend_sign_level_up_notify;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.friend_sign_level_up_notify");
            FriendSymbolService.h(r5, r6);
            return;
        L15:
            return;
        L5:
            r1 = a.a[r0.ordinal()];
            goto L7
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.srv.cpadvanced";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FriendSignNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c extends com.yy.appbase.callback.a<FriendSymbolInfo> {
        final /* synthetic */ FriendSymbolService a;
        final /* synthetic */ long b;

        c(FriendSymbolService r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((FriendSymbolInfo) r1, r2);
        }

        public void a(@NotNull FriendSymbolInfo r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4.getHasShowPermit() == false) goto L6;
            FriendSymbolService.d(this.a).x(new com.yy.hiyo.relation.symbol.widget.d(this.b, FriendSymbolService.d(this.a)));
            com.yy.hiyo.relation.symbol.a.a().e().putBoolean("flag_has_showed_guide", true);
            com.yy.hiyo.relation.base.symbol.a.a.b(this.b);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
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

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.relation.base.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        j = new a(null);
    }

    public FriendSymbolService() {
        this.a = k.b(FriendSymbolService$dialogManager$2.INSTANCE);
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = k.b(FriendSymbolService$symbolInfoCache$2.INSTANCE);
        this.d = k.b(FriendSymbolService$cRpcService$2.INSTANCE);
        b r0 = new b(this);
        this.g = r0;
        if (com.yy.hiyo.relation.symbol.a.a().e().getBoolean("flag_has_showed_guide", false) == true) goto L5;
        ServiceManagerProxy.b(new d(new AnonymousClass1(this)));
    L5:
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.k, this);
        z.i().p(com.yy.framework.core.e.s, this);
        r.o().B(r0);
        this.h = k.b(FriendSymbolService$moduleData$2.INSTANCE);
        this.i = new com.yy.hiyo.relation.symbol.b(this);
    }

    private final void A(long r3, CurrFriendSignInfo r5, List<FriendSymbolInfo> r6) {
        FriendSymbolInfo r4 = I6(r3);
        r4.setUpdated(true);
        Boolean r0 = r5.has_permission;
        Intrinsics.checkNotNullExpressionValue(r0, "signInfo.has_permission");
        r4.setHasShowPermit(r0.booleanValue());
        r4.setWearing(true ^ r5.current_friend_sign.__isDefaultInstance());
        Integer r7 = r5.current_friend_sign.friend_sign_type;
        Intrinsics.checkNotNullExpressionValue(r7, "signInfo.current_friend_sign.friend_sign_type");
        r4.setType(r7.intValue());
        Integer r8 = r5.current_friend_sign.level;
        Intrinsics.checkNotNullExpressionValue(r8, "signInfo.current_friend_sign.level");
        r4.setLevel(r8.intValue());
        String r9 = r5.current_friend_sign.image;
        Intrinsics.checkNotNullExpressionValue(r9, "signInfo.current_friend_sign.image");
        r4.setSymbolIcon(r9);
        r6.add(r4);
    }

    private final void C(FriendSignChangeNotify r5) {
        Long r0 = r5.peer_uid;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.peer_uid");
        FriendSymbolInfo r1 = I6(r0.longValue());
        r1.setUpdated(true);
        r1.setHasShowPermit(true);
        Boolean r2 = r5.is_wearing;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.is_wearing");
        r1.setWearing(r2.booleanValue());
        Integer r3 = r5.friend_sign_meta.friend_sign_type;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.friend_sign_meta.friend_sign_type");
        r1.setType(r3.intValue());
        Integer r4 = r5.friend_sign_meta.level;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.friend_sign_meta.level");
        r1.setLevel(r4.intValue());
        String r6 = r5.friend_sign_meta.image;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.friend_sign_meta.image");
        r1.setSymbolIcon(r6);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r7 = s();
        if (r7 == null) goto L6;
        r7.U(r1, true);
        return;
    }

    private final void D(List<FriendSymbolInfo> r4) {
        m.l("FriendSymbolService", "updateFromDB size: " + r4.size(), new Object[0]);
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        FriendSymbolInfo r0 = (FriendSymbolInfo) r5.next();
        FriendSymbolInfo r1 = I6(r0.getUid());
        if ((!r1.getUpdated()) == true) goto L9;
        r1 = null;
    L9:
        if (r1 == null) goto L4;
        r1.setType(r0.getType());
        r1.setLevel(r0.getLevel());
        r1.setSymbolIcon(r0.getSymbolIcon());
        r1.setWearing(r0.isWearing());
        r1.setHasShowPermit(r0.getHasShowPermit());
        goto L4
    }

    private final void E(FriendSymbolInfo r4, CurrFriendSignInfo r5) {
        r4.setUpdated(true);
        Boolean r1 = r5.has_permission;
        Intrinsics.checkNotNullExpressionValue(r1, "res.has_permission");
        r4.setHasShowPermit(r1.booleanValue());
        r4.setWearing(!r5.current_friend_sign.__isDefaultInstance());
        Integer r2 = r5.current_friend_sign.friend_sign_type;
        Intrinsics.checkNotNullExpressionValue(r2, "res.current_friend_sign.friend_sign_type");
        r4.setType(r2.intValue());
        Integer r3 = r5.current_friend_sign.level;
        Intrinsics.checkNotNullExpressionValue(r3, "res.current_friend_sign.level");
        r4.setLevel(r3.intValue());
        String r6 = r5.current_friend_sign.image;
        Intrinsics.checkNotNullExpressionValue(r6, "res.current_friend_sign.image");
        r4.setSymbolIcon(r6);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r7 = s();
        if (r7 == null) goto L6;
        r7.U(r4, true);
        return;
    }

    public static /* synthetic */ void b(FriendSymbolService r0, ArrayList r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void c(FriendSymbolService r0) {
        v(r0);
    }

    public static final /* synthetic */ h d(FriendSymbolService r0) {
        return r0.q();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a e(FriendSymbolService r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.appbase.data.j f(FriendSymbolService r0) {
        return r0.s();
    }

    public static final /* synthetic */ void h(FriendSymbolService r0, FriendSignLevelUpNotify r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void i(FriendSymbolService r0, long r1, CurrFriendSignInfo r3, List r4) {
        r0.A(r1, r3, r4);
    }

    public static final /* synthetic */ void l(FriendSymbolService r0, FriendSignChangeNotify r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void n(FriendSymbolService r0, FriendSymbolInfo r1, CurrFriendSignInfo r2) {
        r0.E(r1, r2);
    }

    private final net.ihago.ymicro.srv.cpadvanced.a p() {
        return (net.ihago.ymicro.srv.cpadvanced.a) this.d.getValue();
    }

    private final h q() {
        return (h) this.a.getValue();
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> s() {
        o r0 = (o) ServiceManagerProxy.getService(o.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Pk(FriendSymbolInfo.class);
    }

    private final com.yy.base.cache.e<FriendSymbolInfo> t() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-symbolInfoCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    private static final void v(final FriendSymbolService r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.d("FriendSymbolService", "user is not logged in.", new Object[0]);
        return;
    L6:
        m.l("FriendSymbolService", "start loadCache symbolInfos", new Object[0]);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r0 = r7.s();
        if (r0 == null) goto L10;
        r0.F(new com.yy.hiyo.relation.symbol.c(r7));
        return;
    }

    private static final void x(FriendSymbolService r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if ((!r2.isEmpty()) == false) goto L6;
        r1.D(r2);
        return;
    }

    private final void y(long r4) {
        if (com.yy.hiyo.relation.symbol.a.a().e().getBoolean("flag_has_showed_guide", false) == true) goto L6;
        z4(r4, true, new c(this, r4));
        return;
    }

    private final void z(FriendSignLevelUpNotify r13) {
        com.yy.hiyo.game.service.f r0 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class);
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isPlaying());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        this.f = r13;
        return;
    L10:
        Long r2 = r13.uid;
        long r3 = com.yy.appbase.account.b.n();
        if (r2 != null) goto L14;
    L15:
        Long r4 = r13.uid;
    L17:
        FriendSymbolInfo r5 = new FriendSymbolInfo();
        Intrinsics.checkNotNullExpressionValue(r4, "uid");
        r5.setUid(r4.longValue());
        Integer r6 = r13.friend_sign_meta.friend_sign_type;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.friend_sign_meta.friend_sign_type");
        r5.setType(r6.intValue());
        Integer r7 = r13.friend_sign_meta.level;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.friend_sign_meta.level");
        r5.setLevel(r7.intValue());
        String r8 = r13.friend_sign_meta.image;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.friend_sign_meta.image");
        r5.setSymbolIcon(r8);
        if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == true) goto L21;
        h r10 = q();
        long r9 = r4.longValue();
        String r11 = r13.up_notify_title;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.up_notify_title");
        String r12 = r13.up_task_content;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.up_task_content");
        List<String> r14 = r13.reward_bigemoji_urls;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.reward_bigemoji_urls");
        r10.x(new SymbolUpgradeDialog(r9, r5, r11, r12, r14, true, q()));
        return;
    L21:
        return;
    L14:
        if (r2.longValue() != r3) goto L15;
        r4 = r13.peer_uid;
        goto L17
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.relation.base.symbol.c
    @NotNull
    public FriendSymbolInfo I6(long r3) {
        FriendSymbolInfo r4 = t().m(com.yy.base.cache.h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "symbolInfoCache.get(JCacheKey.buildCacheKey(uid))");
        return r4;
    }

    @Override // com.yy.hiyo.relation.base.symbol.c
    public void Ll() {
        FriendSignLevelUpNotify r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        z(r0);
        this.f = null;
        return;
    }

    public void Xq() {
        u.Z(this.i);
        t().k();
        this.f = null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v14, types: [T, java.util.List] */
    @Override // com.yy.hiyo.relation.base.symbol.c
    public void Xx(@NotNull List<Long> r6, @Nullable final com.yy.appbase.callback.b<BatchGetCurrentFriendSignRes> r7) {
        Intrinsics.checkNotNullParameter(r6, "uids");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        Object r2 = r8.next();
        if ((!I6(((Number) r2).longValue()).getUpdated()) == false) goto L4;
        r1.add(r2);
        goto L4
    L8:
        r0.element = r1;
        if (((List) r1).isEmpty() == false) goto L13;
        m.l("FriendSymbolService", "reqSymbols all uid updated return", new Object[0]);
        return;
    L13:
        if (((List) r0.element).size() <= 50) goto L15;
        r0.element = ((List) r0.element).subList(0, 50);
    L15:
        BatchGetCurrentFriendSignReq r9 = new BatchGetCurrentFriendSignReq.Builder().peer_uids((List) r0.element).build();
        net.ihago.ymicro.srv.cpadvanced.a r3 = p();
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        r3.a(r9).a().a(new FriendSymbolService$reqSymbols$1(r0, this, r7)).a(new FriendSymbolService$reqSymbols$2(r7));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.a);
    L5:
        int r0 = com.yy.framework.core.e.q;
        if (r4 != null) goto L9;
    L11:
        int r1 = com.yy.framework.core.e.k;
        if (r4 != null) goto L15;
    L17:
        int r2 = com.yy.framework.core.e.s;
        if (r4 != null) goto L21;
        return;
    L21:
        if (r4.intValue() != r2) goto L25;
        Xq();
        return;
    L25:
        return;
    L15:
        if (r4.intValue() != r1) goto L17;
    L10:
        u();
        return;
    L9:
        if (r4.intValue() != r0) goto L11;
    L4:
        r4 = null;
        goto L5
    }

    @KvoMethodAnnotation(name = "followOtherNotify", sourceClass = RelationModuleData.class)
    public final void onFollowOtherNotify(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.hiyo.relation.base.b r4 = (com.yy.hiyo.relation.base.b) r3.o();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.c() == false) goto L9;
        y(r4.b());
        return;
    }

    @Override // com.yy.hiyo.relation.base.symbol.c
    public void rO(long r4) {
        FriendSymbolInfo r5 = ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).I6(r4);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "web/url/" + android.net.Uri.encode(UriProvider.a0(String.valueOf(r5.getUid()), String.valueOf(r5.getType()))) + "?usePageTitle=false&coverStyle=1&backgroundColor=00ffffff");
        com.yy.hiyo.relation.base.symbol.a.a.c(r5.getUid(), r5.getType(), r5.getLevel());
    }

    public void u() {
        u.V(2000, this.i);
    }

    @Override // com.yy.hiyo.relation.base.symbol.c
    @NotNull
    public FriendSymbolInfo z4(final long r9, boolean r11, @Nullable final com.yy.appbase.callback.b<FriendSymbolInfo> r12) {
        final FriendSymbolInfo r6 = I6(r9);
        if (r11 == false) goto L5;
    L8:
        net.ihago.ymicro.srv.cpadvanced.a r13 = p();
        GetCurrentFriendSignReq r0 = new GetCurrentFriendSignReq.Builder().peer_uid(Long.valueOf(r9)).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().peer_uid(uid).build()");
        r13.b(r0).a().a(new FriendSymbolService$reqSymbol$1(r9, this, r6, r12)).a(new FriendSymbolService$reqSymbol$2(r9, r12));
    L9:
        return r6;
    L5:
        if (r6.getUpdated() == false) goto L8;
        if (r12 == null) goto L9;
        r12.O1(r6, new Object[0]);
        goto L9
    }
}
