package com.duowan.hiyo.furniture;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import com.duowan.hiyo.dress.base.bean.FLevelInfo;
import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.duowan.hiyo.furniture.base.model.FurnitureRepository;
import com.duowan.hiyo.furniture.base.model.bean.FurnitureResourceInfo;
import com.duowan.hiyo.furniture.dialog.BuyFurnitureTicketDialog;
import com.duowan.hiyo.furniture.dialog.UpgradeFurnitureDialog;
import com.duowan.hiyo.furniture.resource.FurnitureResourceManager;
import com.duowan.hiyo.furniture.view.SceneUpgradeHandler;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.f;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.theme3d.FurnitureStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class FurnitureService extends k implements com.duowan.hiyo.furniture.base.c {

    @NotNull
    public static final a i = null;

    @NotNull
    private final m a;

    @NotNull
    private final androidx.collection.a<String, com.duowan.hiyo.furniture.base.b> b;

    @NotNull
    private FurnitureModuleData c;

    @Nullable
    private Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<List<? extends FurnitureInfo>> {
        final /* synthetic */ Function1<List<? extends FurnitureInfo>, Unit> a;
        final /* synthetic */ Function2<Integer, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super List<? extends FurnitureInfo>, Unit> r1, Function2<? super Integer, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Function2<Integer, String, Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf((int) r2), r4);
            return;
        }

        public void b(@Nullable List<? extends FurnitureInfo> r2) {
            Function1<List<? extends FurnitureInfo>, Unit> r0 = this.a;
            if (r0 == null) goto L6;
            Intrinsics.e(r2);
            r0.invoke(r2);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends FurnitureInfo> r1) {
            b(r1);
        }
    }

    public static final class c implements f<FurnitureInfo> {
        final /* synthetic */ Function1<List<? extends FurnitureInfo>, Unit> a;
        final /* synthetic */ Function2<Integer, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super List<? extends FurnitureInfo>, Unit> r1, Function2<? super Integer, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Function2<Integer, String, Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf((int) r2), r4);
            return;
        }

        public void b(@Nullable FurnitureInfo r4) {
            Function1<List<? extends FurnitureInfo>, Unit> r0 = this.a;
            if (r0 == null) goto L6;
            Intrinsics.e(r4);
            r0.invoke(r.r(new FurnitureInfo[]{r4}));
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(FurnitureInfo r1) {
            b(r1);
        }
    }

    public static final class d implements f<List<? extends FurnitureInfo>> {
        final /* synthetic */ Function1<List<? extends FurnitureInfo>, Unit> a;
        final /* synthetic */ Function2<Integer, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super List<? extends FurnitureInfo>, Unit> r1, Function2<? super Integer, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Function2<Integer, String, Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf((int) r2), r4);
            return;
        }

        public void b(@Nullable List<? extends FurnitureInfo> r2) {
            Function1<List<? extends FurnitureInfo>, Unit> r0 = this.a;
            if (r0 == null) goto L6;
            Intrinsics.e(r2);
            r0.invoke(r2);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends FurnitureInfo> r1) {
            b(r1);
        }
    }

    public static final class e implements f<FurnitureInfo> {
        final /* synthetic */ Function1<List<? extends FurnitureInfo>, Unit> a;
        final /* synthetic */ FurnitureService b;
        final /* synthetic */ Function2<Integer, String, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super List<? extends FurnitureInfo>, Unit> r1, FurnitureService r2, Function2<? super Integer, ? super String, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Function2<Integer, String, Unit> r0 = this.c;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf((int) r2), r4);
            return;
        }

        public void b(@Nullable FurnitureInfo r7) {
            Function1<List<? extends FurnitureInfo>, Unit> r0 = this.a;
            if (r0 == null) goto L5;
            Intrinsics.e(r7);
            r0.invoke(r.r(new FurnitureInfo[]{r7}));
        L5:
            FurnitureRepository.y(FurnitureService.wO(this.b), this.b.b3(), null, null, 6, null);
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(FurnitureInfo r1) {
            b(r1);
        }
    }

    static {
        i = new a(null);
    }

    public FurnitureService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
        this.b = new androidx.collection.a();
        this.c = new FurnitureModuleData();
        this.f = kotlin.k.b(FurnitureService$resourceManager$2.INSTANCE);
        this.g = kotlin.k.b(new FurnitureService$sceneUpgradeHandler$2(this));
        this.h = kotlin.k.b(new FurnitureService$repository$2(this));
        yO().w();
        com.duowan.hiyo.furniture.base.a r3 = com.duowan.hiyo.furniture.base.a.a;
        registerMessage(r3.c());
        registerMessage(r3.a());
        registerMessage(r3.b());
    }

    private final FurnitureResourceManager AO() {
        return (FurnitureResourceManager) this.f.getValue();
    }

    private final SceneUpgradeHandler BO() {
        return (SceneUpgradeHandler) this.g.getValue();
    }

    private static final void CO(FurnitureService r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.jg(null);
    }

    public static /* synthetic */ void tO(FurnitureService r0, DialogInterface r1) {
        CO(r0, r1);
    }

    public static final /* synthetic */ androidx.collection.a uO(FurnitureService r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context vO(FurnitureService r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ FurnitureRepository wO(FurnitureService r0) {
        return r0.yO();
    }

    private final FurnitureRepository yO() {
        return (FurnitureRepository) this.h.getValue();
    }

    private final FurnitureResourceInfo zO(String r2) {
        return AO().l(r2);
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void Kq(long r2, @Nullable Function2<? super Long, ? super Long, Unit> r4, @Nullable Function2<? super Integer, ? super String, Unit> r5) {
        yO().g(r2, r4, r5);
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void Ku(@NotNull Context r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        com.yy.base.logger.m.l("FurnitureService", "openSceneUpgradeDialog,id=" + r5 + ",themeId=" + b3(), new Object[0]);
        UpgradeFurnitureDialog r0 = new UpgradeFurnitureDialog(r4, r5);
        r0.show();
        r0.setOnDismissListener(new com.duowan.hiyo.furniture.c(this));
    }

    @Override // com.duowan.hiyo.furniture.base.c
    @NotNull
    public FurnitureModuleData M() {
        return this.c;
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void T5(long r3, @NotNull String r5, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "themeId");
        yO().D(r3, r5, new e(r6, this, r7));
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void Vz(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        com.yy.base.logger.m.l("FurnitureService", "removeGameHandler,themeId=" + r4, new Object[0]);
        this.b.remove(r4);
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void XE(long r3, @NotNull String r5, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "themeId");
        yO().n(r3, r5, new b(r6, r7));
    }

    @Override // com.duowan.hiyo.furniture.base.c
    @NotNull
    public String b3() {
        if ((!this.b.isEmpty()) == false) goto L6;
        androidx.collection.a<String, com.duowan.hiyo.furniture.base.b> r0 = this.b;
        String r1 = r0.l(r0.size() - 1);
        Intrinsics.checkNotNullExpressionValue(r1, "gameHandlerMap.keyAt(gameHandlerMap.size - 1)");
        return r1;
    L6:
        return "";
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void bJ(@NotNull final Context r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "themeId");
        Iterator<T> r10 = M().getFurnitureList().iterator();
        long r2 = 0;
    L4:
        if (r10.hasNext() == false) goto L12;
        FurnitureInfo r4 = (FurnitureInfo) r10.next();
        if (r4.getStatus() != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L4;
        FLevelInfo r5 = r4.getNext();
        if (r5 == null) goto L10;
        long r6 = r5.getCrystal();
    L11:
        r2 = r2 + r6;
        goto L4
    L10:
        r6 = 0;
        goto L11
    L12:
        d0 r11 = d0.a;
        String r12 = x0.k(R.string.content_speed_up_upgrade);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.content_speed_up_upgrade)");
        String r13 = String.format(r12, Arrays.copyOf(new Object[]{Long.valueOf(r2)}, 1));
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        e0 r0 = new e0();
        r0.q(r13);
        String r14 = x0.k(R.string.button_sure_speed_up);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.button_sure_speed_up)");
        r0.s(r14);
        String r15 = x0.k(R.string.button_cancel_speed_up);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.button_cancel_speed_up)");
        r0.o(r15);
        r0.p(false);
        r0.u(false);
        r0.n(new FurnitureService$openSpeedUpUpgradeDialog$dialog$1$1(this, r8));
        getDialogLinkManager().x(r0);
        com.duowan.hiyo.furniture.base.common.a.a.o();
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void e4(long r8, @NotNull String r10, boolean r11, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r12, @Nullable Function2<? super Integer, ? super String, Unit> r13) {
        Intrinsics.checkNotNullParameter(r10, "themeId");
        yO().B(r8, r10, r11, new d(r12, r13));
    }

    @Override // com.duowan.hiyo.furniture.base.c
    @Nullable
    public FurnitureInfo ex(long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "themeId");
        Iterator<T> r8 = M().getFurnitureList().iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        Object r0 = r8.next();
        if (((FurnitureInfo) r0).getId() != r5) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
    L13:
        return (FurnitureInfo) r0;
    L8:
        r1 = false;
        goto L9
    L11:
        r0 = null;
        goto L13
    }

    @NotNull
    public final m getEnv() {
        return this.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        if (r5 == null) goto L4;
        Integer r0 = Integer.valueOf(r5.what);
    L5:
        com.duowan.hiyo.furniture.base.a r1 = com.duowan.hiyo.furniture.base.a.a;
        int r2 = r1.c();
        if (r0 != null) goto L9;
    L16:
        int r3 = r1.a();
        if (r0 != null) goto L20;
    L26:
        int r4 = r1.b();
        if (r0 != null) goto L30;
        return;
    L30:
        if (r0.intValue() != r4) goto L42;
        Object r6 = r5.obj;
        if ((r6 instanceof com.duowan.hiyo.furniture.base.model.bean.a) == false) goto L43;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.duowan.hiyo.furniture.base.model.bean.FurnitureNotify");
        com.duowan.hiyo.furniture.base.model.bean.a r7 = (com.duowan.hiyo.furniture.base.model.bean.a) r6;
        com.duowan.hiyo.furniture.base.b r8 = this.b.get(r7.b());
        if (r8 == null) goto L44;
        r8.D9(r7);
        return;
    L44:
        return;
    L43:
        return;
    L42:
        return;
    L20:
        if (r0.intValue() != r3) goto L26;
        Object r9 = r5.obj;
        if ((r9 instanceof String) == false) goto L39;
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.String");
        androidx.collection.a<String, com.duowan.hiyo.furniture.base.b> r10 = this.b;
        com.duowan.hiyo.furniture.base.b r11 = r10.get((String) r9);
        if (r11 == null) goto L40;
        r11.f6();
        return;
    L40:
        return;
    L39:
        return;
    L9:
        if (r0.intValue() != r2) goto L16;
        Object r12 = r5.obj;
        if ((r12 instanceof com.duowan.hiyo.furniture.base.model.bean.b) == false) goto L37;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.duowan.hiyo.furniture.base.model.bean.SceneUpgradeParam");
        com.duowan.hiyo.furniture.base.model.bean.b r13 = (com.duowan.hiyo.furniture.base.model.bean.b) r12;
        com.duowan.hiyo.furniture.base.b r14 = this.b.get(r13.b());
        if (r14 == null) goto L15;
        r14.xa();
    L15:
        com.duowan.hiyo.furniture.base.common.a.a.m(r13.a(), r13.b());
        return;
    L37:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void j4(@NotNull com.yy.framework.core.ui.e0 r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        FurnitureRepository.y(yO(), b3(), null, null, 6, null);
        BO().vO(r8, b3());
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void jg(@Nullable Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> r1) {
        this.d = r1;
    }

    @Override // com.duowan.hiyo.furniture.base.c
    @NotNull
    public List<FurnitureResourceInfo> l2(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "urls");
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(zO((String) r4.next()));
        goto L4
    L6:
        return r0;
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void m7(long r4) {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        BuyFurnitureTicketDialog r0 = new BuyFurnitureTicketDialog(r1);
        r0.X(r4);
        r0.show();
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void nD(@NotNull String r8, long r9, int r11, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r12, @Nullable Function2<? super Integer, ? super String, Unit> r13) {
        Intrinsics.checkNotNullParameter(r8, "themeId");
        yO().z(r8, r9, r11, new c(r12, r13));
    }

    @Override // com.duowan.hiyo.furniture.base.c
    public void sk(@NotNull String r4, @Nullable com.duowan.hiyo.furniture.base.b r5) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        com.yy.base.logger.m.l("FurnitureService", "addGameHandler,themeId=" + r4, new Object[0]);
        this.b.put(r4, r5);
    }

    @Nullable
    public Function1<com.duowan.hiyo.furniture.base.model.bean.a, Unit> xO() {
        return this.d;
    }
}
