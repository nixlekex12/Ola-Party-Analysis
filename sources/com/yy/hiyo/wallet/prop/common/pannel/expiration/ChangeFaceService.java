package com.yy.hiyo.wallet.prop.common.pannel.expiration;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceGiftItemInfo;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceUserData;
import com.yy.hiyo.wallet.base.expiration.bean.RoomChangeFaceMuduleData;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.k;
import com.yy.weight.bubble.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.changeface.ChangeFaceItem;
import net.ihago.money.api.changeface.EUri;
import net.ihago.money.api.changeface.ListRoomCFReq;
import net.ihago.money.api.changeface.NotifyUserUpdate;
import net.ihago.money.api.changeface.UserCFItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChangeFaceService implements com.yy.hiyo.wallet.base.expiration.a {

    @NotNull
    public static final a p = null;

    @NotNull
    private final j a;

    @Nullable
    private k b;

    @Nullable
    private YYTextView c;
    private int d;

    @NotNull
    private String f;
    private int g;
    private int h;

    @NotNull
    private final RoomChangeFaceMuduleData i;

    @Nullable
    private GiftItemInfo j;

    @Nullable
    private com.yy.hiyo.wallet.base.revenue.gift.param.b k;

    @Nullable
    private WeakReference<View> l;

    @Nullable
    private WeakReference<ViewGroup> m;

    @NotNull
    private final b n;

    @NotNull
    private final Function0<Unit> o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<NotifyUserUpdate> {
        final /* synthetic */ ChangeFaceService a;

        b(ChangeFaceService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyUserUpdate r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("UserGiftExpirationService", "uri: " + r4.uri, new Object[0]);
            if (r4.uri != EUri.URI_USER_CF_UPDATE) goto L6;
            RoomChangeFaceMuduleData r0 = ChangeFaceService.e(this.a);
            Long r1 = r4.now;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.now");
            r0.setServiceLastSecond(r1.longValue());
            ChangeFaceService.e(this.a).setLocalLastMillis(System.currentTimeMillis());
            ChangeFaceService.n(this.a, r4.info);
            ChangeFaceService.l(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.changeface";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyUserUpdate) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements l {
        c() {
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            m.l("UserGiftExpirationService", "onDismiss", new Object[0]);
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ ChangeFaceUserData a;
        final /* synthetic */ ChangeFaceService b;
        final /* synthetic */ UserCFItem c;

        d(ChangeFaceUserData r1, ChangeFaceService r2, UserCFItem r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r5) {
            ChangeFaceUserData r0 = this.a;
            ChangeFaceService r1 = this.b;
            List<ChangeFaceItem> r2 = this.c.list;
            Intrinsics.checkNotNullExpressionValue(r2, "info.list");
            r0.setGiftList(ChangeFaceService.i(r1, r2, r5));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            this.a.setGiftList(new ArrayList());
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ ChangeFaceUserData a;
        final /* synthetic */ ChangeFaceService b;
        final /* synthetic */ UserCFItem c;

        e(ChangeFaceUserData r1, ChangeFaceService r2, UserCFItem r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r5) {
            ChangeFaceUserData r0 = this.a;
            if (r5 == null) goto L5;
            ChangeFaceService r1 = this.b;
            ChangeFaceItem r2 = this.c.using;
            Intrinsics.checkNotNullExpressionValue(r2, "info.using");
            ChangeFaceGiftItemInfo r6 = ChangeFaceService.h(r1, r2, r5);
        L6:
            r0.setUsing(r6);
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            this.a.setUsing(null);
        }
    }

    static {
        p = new a(null);
    }

    public ChangeFaceService() {
        this.a = kotlin.k.b(ChangeFaceService$rpcService$2.INSTANCE);
        this.f = "";
        this.i = new RoomChangeFaceMuduleData();
        this.n = new b(this);
        this.o = new ChangeFaceService$runnable$1(this);
    }

    private final List<ChangeFaceGiftItemInfo> A(List<ChangeFaceItem> r8, List<? extends GiftItemInfo> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L22;
        ChangeFaceItem r1 = (ChangeFaceItem) r10.next();
        if (r9 == null) goto L4;
        Iterator<T> r2 = r9.iterator();
    L9:
        if (r2.hasNext() == false) goto L16;
        Object r3 = r2.next();
        if (((GiftItemInfo) r3).getPropsId() != ((int) r1.id.longValue())) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == false) goto L9;
    L17:
        GiftItemInfo r5 = (GiftItemInfo) r3;
        if (r5 == null) goto L4;
        ChangeFaceGiftItemInfo r6 = z(r1, r5);
        if (r6 == null) goto L4;
        r0.add(r6);
        goto L4
    L13:
        r4 = false;
        goto L14
    L16:
        r3 = null;
        goto L17
    L22:
        return r0;
    }

    private final void C() {
        r.o().S(this.n);
    }

    private final void D() {
        GiftItemInfo r0 = this.j;
        boolean r1 = false;
        if (r0 == null) goto L8;
        if (r0.getType() != 30) goto L8;
        r1 = true;
    L8:
        if (r1 == false) goto L21;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r2 = this.k;
        long r3 = 0;
        if (r2 == null) goto L12;
        long r4 = r2.p();
    L14:
        if (r4 <= 0) goto L21;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = this.k;
        if (r5 == null) goto L18;
        r3 = r5.p();
    L18:
        ChangeFaceUserData r6 = bM(r3);
        if (r6.getGiftList().size() <= 0) goto L21;
        this.i.setSelectUserData(r6);
        return;
    L12:
        r4 = 0;
    L21:
        this.i.setSelectUserData(null);
    }

    private final void E(UserCFItem r9) {
        if (r9 != null) goto L5;
        return;
    L5:
        Long r1 = r9.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "info.uid");
        ChangeFaceUserData r2 = bM(r1.longValue());
        List<ChangeFaceItem> r3 = r9.list;
        Intrinsics.checkNotNullExpressionValue(r3, "info.list");
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r3, 10));
        Iterator<T> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L10;
        r4.add(Integer.valueOf((int) ((ChangeFaceItem) r5.next()).id.longValue()));
        goto L7
    L10:
        if (r4.isEmpty() == false) goto L12;
        r2.setGiftList(new ArrayList());
    L17:
        Long r6 = r9.using.id;
        Intrinsics.checkNotNullExpressionValue(r6, "info.using.id");
        if (r6.longValue() <= 0) goto L20;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).K6((int) r9.using.id.longValue(), new e(r2, this, r9));
    L21:
        m.l("UserGiftExpirationService", "updateServiceData now " + r9, new Object[0]);
        return;
    L20:
        r2.setUsing(null);
        goto L21
    L12:
        com.yy.hiyo.wallet.base.k r7 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        List<ChangeFaceItem> r8 = r9.list;
        Intrinsics.checkNotNullExpressionValue(r8, "info.list");
        ArrayList r10 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r11 = r8.iterator();
    L14:
        if (r11.hasNext() == false) goto L16;
        r10.add(Integer.valueOf((int) ((ChangeFaceItem) r11.next()).id.longValue()));
        goto L14
    L16:
        r7.PF(r10, new d(r2, this, r9));
        goto L17
    }

    public static /* synthetic */ void b(Function0 r0) {
        u(r0);
    }

    public static /* synthetic */ void c(Function0 r0) {
        t(r0);
    }

    public static final /* synthetic */ String d(ChangeFaceService r0) {
        return r0.f;
    }

    public static final /* synthetic */ RoomChangeFaceMuduleData e(ChangeFaceService r0) {
        return r0.i;
    }

    public static final /* synthetic */ void f(ChangeFaceService r0, String r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ ChangeFaceGiftItemInfo h(ChangeFaceService r0, ChangeFaceItem r1, GiftItemInfo r2) {
        return r0.z(r1, r2);
    }

    public static final /* synthetic */ List i(ChangeFaceService r0, List r1, List r2) {
        return r0.A(r1, r2);
    }

    public static final /* synthetic */ void l(ChangeFaceService r0) {
        r0.D();
    }

    public static final /* synthetic */ void n(ChangeFaceService r0, UserCFItem r1) {
        r0.E(r1);
    }

    private final void p() {
        k r0 = this.b;
        if (r0 == null) goto L5;
        r0.lc();
    L5:
        this.b = null;
        this.c = null;
    }

    private final String q(long r12) {
        String r0 = "";
        if (r12 > 0) goto L5;
        return "";
    L5:
        long r4 = BuildConfig.VERSION_CODE;
        long r6 = r12 / r4;
        long r13 = r12 - (r4 * r6);
        long r3 = 60;
        long r8 = r13 / r3;
        long r14 = (r13 - (r3 * r8)) / ((long) 1);
        if (r6 <= 0) goto L20;
        if (r8 <= 0) goto L10;
    L13:
        if (r8 > 0) goto L15;
    L17:
        String r15 = x0.l(R.string.change_face_time_hour_minute_second, new Object[]{Long.valueOf(r6), Long.valueOf(r8), Long.valueOf(r14)});
    L18:
        r0 = r15;
        String r16 = "{\n            if (minute…)\n            }\n        }";
    L29:
        Intrinsics.checkNotNullExpressionValue(r0, r16);
    L30:
        return r0;
    L15:
        if (r14 > 0) goto L17;
        x0.l(R.string.change_face_time_hour_minute, new Object[]{Long.valueOf(r6), Long.valueOf(r8)});
        goto L17
    L10:
        if (r14 > 0) goto L13;
        r15 = x0.l(R.string.change_face_time_hour, new Object[]{Long.valueOf(r6)});
        goto L18
    L20:
        if (r8 <= 0) goto L27;
        if (r14 <= 0) goto L24;
        String r17 = x0.l(R.string.change_face_time_minute_second, new Object[]{Long.valueOf(r8), Long.valueOf(r14)});
    L25:
        r0 = r17;
        r16 = "{\n            if (second…)\n            }\n        }";
        goto L29
    L24:
        r17 = x0.l(R.string.change_face_time_minute, new Object[]{Long.valueOf(r8)});
        goto L25
    L27:
        if (r14 <= 0) goto L30;
        r0 = x0.l(R.string.change_face_time_second, new Object[]{Long.valueOf(r14)});
        r16 = "{\n            ResourceUt…second, second)\n        }";
        goto L29
    }

    private final net.ihago.money.api.changeface.a s() {
        return (net.ihago.money.api.changeface.a) this.a.getValue();
    }

    private static final void t(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void u(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void v() {
        r.o().B(this.n);
    }

    private final void x(String r4) {
        s().a(new ListRoomCFReq(r4, Integer.valueOf(this.h))).d(r4).a().a(new ChangeFaceService$reqListRoomCF$1(this));
    }

    private final void y() {
        WeakReference<View> r0 = this.l;
        if (r0 == null) goto L5;
        View r1 = r0.get();
    L6:
        WeakReference<ViewGroup> r2 = this.m;
        if (r2 == null) goto L9;
        ViewGroup r3 = r2.get();
    L11:
        if (r1 == null) goto L75;
        if (r3 == null) goto L75;
        GiftItemInfo r5 = this.j;
        if (r5 == null) goto L75;
        boolean r7 = true;
        if (this.d <= 1) goto L75;
        if (r5 != null) goto L20;
    L22:
        boolean r6 = false;
    L23:
        if (r6 == true) goto L27;
        m.l("UserGiftExpirationService", "showDressBubbleWindow return type", new Object[0]);
    L25:
        p();
        return;
    L27:
        GiftItemInfo r8 = this.j;
        if (r8 == null) goto L30;
        Long r9 = r8.faceChangingTimes();
    L32:
        if (r9 != null) goto L34;
        long r10 = 0;
    L35:
        String r11 = q(((long) this.d) * r10);
        if (r11.length() != 0) goto L38;
        boolean r12 = true;
    L39:
        if (r12 == false) goto L41;
        m.l("UserGiftExpirationService", "showDressBubbleWindow return text " + r11, new Object[0]);
        goto L25
    L41:
        k r4 = this.b;
        if (r4 != null) goto L44;
    L46:
        r7 = false;
    L47:
        if (r7 == true) goto L49;
        View r13 = View.inflate(r1.getContext(), R.layout.layout_change_face_bubble, null);
        this.c = (YYTextView) r13.findViewById(R.id.tv_tips);
        BubbleLinearLayout r14 = (BubbleLinearLayout) r13.findViewById(R.id.bubbleContainer);
        YYTextView r15 = this.c;
        if (r15 == null) goto L59;
        r15.setText(r11);
    L59:
        r14.setFillColor(x0.b(R.color.color_cc000000));
        YYTextView r16 = this.c;
        if (r16 == null) goto L62;
        r16.setTextColor(x0.b(R.color.white));
    L62:
        r14.setCornerRadius(w0.d(5.0f));
        Intrinsics.checkNotNullExpressionValue(r13, "createBubbleView");
        Intrinsics.checkNotNullExpressionValue(r14, "linearLayout");
        k r17 = new k(r13, r14);
        this.b = r17;
        r17.setFocusable(false);
        k r18 = this.b;
        if (r18 == null) goto L65;
        r18.setCancelOnTouchOutside(false);
    L65:
        k r19 = this.b;
        if (r19 == null) goto L68;
        r19.setCancelOnLater(0);
    L68:
        k r20 = this.b;
        if (r20 == null) goto L71;
        r20.setOnDismissListener(new c());
    L71:
        k r21 = this.b;
        if (r21 == null) goto L78;
        r21.Bc(r1, r3, BubbleStyle.ArrowDirection.Down, w0.d(2));
        return;
    L78:
        return;
    L49:
        if (CommonExtensionsKt.k(r11) == false) goto L76;
        YYTextView r22 = this.c;
        if (r22 == null) goto L77;
        r22.setText(r11);
        return;
    L77:
        return;
    L76:
        return;
    L44:
        if (r4.isShowing() != true) goto L46;
    L38:
        r12 = false;
        goto L39
    L34:
        r10 = r9.longValue();
        goto L35
    L30:
        r9 = null;
        goto L32
    L20:
        if (r5.getType() != 30) goto L22;
        r6 = true;
    L75:
        m.l("UserGiftExpirationService", "showDressBubbleWindow return count " + this.d, new Object[0]);
        goto L25
    L9:
        r3 = null;
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    private final ChangeFaceGiftItemInfo z(ChangeFaceItem r8, GiftItemInfo r9) {
        Long r0 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r0, "id");
        if (r0.longValue() > 0) goto L5;
        return null;
    L5:
        m.l("UserGiftExpirationService", "toBean id " + r8.id, new Object[0]);
        Long r1 = r8.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r1, "expire_ts");
        if (r1.longValue() > 0) goto L8;
        return null;
    L8:
        ChangeFaceGiftItemInfo r2 = new ChangeFaceGiftItemInfo(r9);
        Long r10 = r8.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r10, "expire_ts");
        r2.setExpiration(r10.longValue());
        Long r11 = r8.recv_ts;
        Intrinsics.checkNotNullExpressionValue(r11, "recv_ts");
        r2.setRecyTs(r11.longValue());
        return r2;
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void NH(int r1) {
        this.d = r1;
        y();
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void as(@NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.f = r3;
        this.h = r5;
        this.g = r4;
        m.l("UserGiftExpirationService", "initRoom cid " + r3, new Object[0]);
        v();
        final Function0<Unit> r6 = this.o;
        u.X(new com.yy.hiyo.wallet.prop.common.pannel.expiration.b(r6), 2000);
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    @NotNull
    public ChangeFaceUserData bM(long r4) {
        ChangeFaceUserData r0 = this.i.getUserMap().get(Long.valueOf(r4));
        if (r0 != null) goto L6;
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        ChangeFaceUserData r2 = new ChangeFaceUserData(r1);
        Long r5 = Long.valueOf(r4);
        this.i.getUserMap().put(r5, r2);
        return r2;
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public long cO() {
        return (long) (this.i.getServiceLastSecond() + ((System.currentTimeMillis() - this.i.getLocalLastMillis()) * 0.001d));
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void fx(@NotNull List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "selectedReceiver");
        if (r3.size() <= 1) goto L5;
    L8:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r4 = null;
    L9:
        this.k = r4;
        D();
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r4 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) kotlin.collections.r.j0(r3);
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void g() {
        this.j = null;
        this.l = null;
        this.k = null;
        this.d = 1;
        p();
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    @NotNull
    public RoomChangeFaceMuduleData getData() {
        return this.i;
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void oD(@Nullable View r2, @Nullable ViewGroup r3) {
        this.l = new WeakReference(r2);
        this.m = new WeakReference(r3);
        y();
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void onDestroy() {
        m.l("UserGiftExpirationService", "onDestroy", new Object[0]);
        final Function0<Unit> r1 = this.o;
        u.Z(new com.yy.hiyo.wallet.prop.common.pannel.expiration.a(r1));
        C();
        this.i.clean();
        this.l = null;
        this.g = 0;
        this.h = 0;
        this.f = "";
    }

    @Override // com.yy.hiyo.wallet.base.expiration.a
    public void uB(@Nullable GiftItemInfo r1) {
        this.j = r1;
        y();
        D();
    }
}
