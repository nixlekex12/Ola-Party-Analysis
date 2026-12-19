package com.duowan.hiyo.dress.innner.business.paint;

import android.content.Context;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.innner.business.paint.ui.i;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.duowan.hiyo.dress.innner.service.p;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class PaintPanelHandle {

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.b a;

    @Nullable
    private i b;

    @Nullable
    private a c;

    @Nullable
    private MallBaseItem d;

    @NotNull
    private f e;

    @NotNull
    private final String f;

    @NotNull
    private final c g;

    @NotNull
    private final PaintPanelHandle$mPanelCallback$1 h;

    public interface a {
        void A(@NotNull MallBaseItem r1, @NotNull String r2);

        void B(@Nullable MallBaseItem r1);

        @NotNull
        String getRoomId();

        @NotNull
        String z();
    }

    @SourceDebugExtension
    public static final class b implements c {
        final /* synthetic */ PaintPanelHandle a;

        b(PaintPanelHandle r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.c
        @NotNull
        public d a() {
            return this.a.h();
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.c
        public void b(@Nullable MallBaseItem r4, @NotNull String r5, @NotNull SelectState r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.COLOR);
            Intrinsics.checkNotNullParameter(r6, "selectState");
            if (r4 == null) goto L31;
            PaintPanelHandle r0 = this.a;
            if (r6.getSelected() == false) goto L7;
            PaintPanelHandle.d(r0, r4, r5);
        L8:
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "color_click");
            a r8 = r0.f();
            String r9 = null;
            if (r8 == null) goto L11;
            String r10 = r8.z();
        L12:
            com.yy.yylite.commonbase.hiido.a r11 = r7.p("game_id", r10);
            a r12 = r0.f();
            if (r12 == null) goto L15;
            String r13 = r12.getRoomId();
        L16:
            com.yy.yylite.commonbase.hiido.a r14 = r11.p("room_id", r13);
            MallBaseItem r15 = r0.g();
            if (r15 == null) goto L21;
            com.duowan.hiyo.dress.innner.service.c r16 = r15.getKey();
            if (r16 == null) goto L21;
            long r1 = r16.b();
        L22:
            com.yy.yylite.commonbase.hiido.a r17 = r14.p("goods_id", String.valueOf(r1));
            MallBaseItem r18 = r0.g();
            if (r18 == null) goto L25;
            r9 = r18.getColor();
        L25:
            com.yy.yylite.commonbase.hiido.a r19 = r17.p("color_data", r9);
            if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L28;
            String r20 = "1";
        L29:
            com.yy.yylite.commonbase.hiido.i.O(r19.p("color_palette_state", r20));
            return;
        L28:
            r20 = "0";
        L21:
            r1 = 0;
            goto L22
        L15:
            r13 = null;
            goto L16
        L11:
            r10 = null;
            goto L12
        L7:
            PaintPanelHandle.e(r0, r4, r5);
            goto L8
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.c
        public void c(int r5, @NotNull com.duowan.hiyo.virtualmall.resource.c r6) {
            Intrinsics.checkNotNullParameter(r6, "curSelectTab");
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "color_palette_dashboard_show");
            a r0 = this.a.f();
            TopMallTab r1 = null;
            if (r0 == null) goto L5;
            String r2 = r0.z();
        L6:
            com.yy.yylite.commonbase.hiido.a r8 = r7.p("game_id", r2);
            a r3 = this.a.f();
            if (r3 == null) goto L9;
            String r4 = r3.getRoomId();
        L10:
            com.yy.yylite.commonbase.hiido.a r9 = r8.p("room_id", r4);
            MallBaseItem r10 = this.a.g();
            if (r10 == null) goto L15;
            com.duowan.hiyo.dress.innner.service.c r11 = r10.getKey();
            if (r11 == null) goto L15;
            long r12 = r11.b();
        L16:
            com.yy.yylite.commonbase.hiido.a r13 = r9.p("goods_id", String.valueOf(r12));
            MallBaseItem r14 = this.a.g();
            if (r14 == null) goto L19;
            String r15 = r14.getColor();
        L20:
            com.yy.yylite.commonbase.hiido.a r16 = r13.p("color_data", r15);
            MallBaseItem r17 = this.a.g();
            if (r17 == null) goto L25;
            SubMallTab r18 = r17.getParentTab();
            if (r18 == null) goto L25;
            r1 = r18.getTopTab();
        L25:
            boolean r19 = r1 instanceof WardrobeTab;
            String r20 = "1";
            if (r19 == false) goto L28;
            String r21 = "2";
        L29:
            com.yy.yylite.commonbase.hiido.a r22 = r16.p("source", r21);
            if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L32;
            String r23 = "1";
        L33:
            com.yy.yylite.commonbase.hiido.a r24 = r22.p("color_palette_state", r23);
            if (Intrinsics.c(r6.b(), "all") == false) goto L36;
            r20 = "0";
        L36:
            com.yy.yylite.commonbase.hiido.i.O(r24.p("tab_type", r20));
            return;
        L32:
            r23 = "0";
            goto L33
        L28:
            r21 = "1";
            goto L29
        L19:
            r15 = null;
        L15:
            r12 = 0;
            goto L16
        L9:
            r4 = null;
            goto L10
        L5:
            r2 = null;
            goto L6
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle$mPanelCallback$1] */
    public PaintPanelHandle(@NotNull com.duowan.hiyo.dress.base.dresspage.b r2) {
        Intrinsics.checkNotNullParameter(r2, "appHandle");
        this.a = r2;
        this.e = new f();
        this.f = "PaintPanelHandle";
        this.g = new b(this);
        this.h = new PaintPanelHandle$mPanelCallback$1(this);
    }

    public static final /* synthetic */ i a(PaintPanelHandle r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(PaintPanelHandle r0, MallBaseItem r1, String r2) {
        r0.j(r1, r2);
    }

    public static final /* synthetic */ void c(PaintPanelHandle r0, MallBaseItem r1, String r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ void d(PaintPanelHandle r0, MallBaseItem r1, String r2) {
        r0.p(r1, r2);
    }

    public static final /* synthetic */ void e(PaintPanelHandle r0, MallBaseItem r1, String r2) {
        r0.q(r1, r2);
    }

    private final void j(MallBaseItem r2, String r3) {
        this.e.a(r3).setSelected(false);
        l(r3, false);
    }

    private final void k(MallBaseItem r2, String r3) {
        this.e.a(r3).setSelected(true);
        l(r3, true);
    }

    private final void l(String r3, boolean r4) {
        Iterator<Map.Entry<String, SelectState>> r5 = this.e.b().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Map.Entry<String, SelectState> r0 = r5.next();
        if (Intrinsics.c(r0.getKey(), r3) == true) goto L4;
        r0.getValue().setSelected(false);
        goto L4
    }

    private final void p(final MallBaseItem r6, final String r7) {
        this.a.i(new DressUpItem(r6.getKey().b(), r6.getKey().a(), r7), new PaintPanelHandle$takeoffColor$1(this, r6, r7));
    }

    private final void q(final MallBaseItem r6, final String r7) {
        this.a.p(new DressUpItem(r6.getKey().b(), r6.getKey().a(), r7), new PaintPanelHandle$wearColor$1(this, r6, r7));
    }

    @Nullable
    public final a f() {
        return this.c;
    }

    @Nullable
    public final MallBaseItem g() {
        return this.d;
    }

    @NotNull
    public final f h() {
        return this.e;
    }

    @NotNull
    public final String i() {
        return this.f;
    }

    public final void m(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "source");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "pay_click");
        a r1 = this.c;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.z();
    L6:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("game_id", r3);
        a r7 = this.c;
        if (r7 == null) goto L9;
        r2 = r7.getRoomId();
    L9:
        com.yy.yylite.commonbase.hiido.a r8 = r4.p("room_id", r2);
        MallBaseItem r9 = this.d;
        if (r9 == null) goto L14;
        com.duowan.hiyo.dress.innner.service.c r10 = r9.getKey();
        if (r10 == null) goto L14;
        long r11 = r10.b();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("goods_id", String.valueOf(r11)).p("buy_source", r5).p("pay_button", String.valueOf(r6)));
        return;
    L14:
        r11 = 0;
        goto L15
    L5:
        r3 = null;
        goto L6
    }

    public final void n(@Nullable a r1) {
        this.c = r1;
    }

    public final void o(@NotNull Context r3, @NotNull MallBaseItem r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "item");
        this.d = r4;
        this.e = new f();
        i r0 = new i(r3, r4, this.g);
        this.b = r0;
        r0.U(this.h);
        i r5 = this.b;
        Intrinsics.e(r5);
        r5.show();
    }
}
