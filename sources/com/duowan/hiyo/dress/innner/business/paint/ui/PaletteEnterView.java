package com.duowan.hiyo.dress.innner.business.paint.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.PaletteInfo;
import com.duowan.hiyo.dress.innner.service.p;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualmall.resource.CommodityPalette;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.PaletteExtend;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public abstract class PaletteEnterView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private MallBaseItem f;

    @NotNull
    private final String g;

    @Nullable
    private b h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@Nullable MallBaseItem r1);
    }

    static {
        l = new a(null);
    }

    @JvmOverloads
    public PaletteEnterView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.g = "PaletteEnterView";
        this.i = "";
        this.j = "";
        this.k = "";
        s3();
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.COLOR, sourceClass = MallBaseItem.class, thread = 1)
    private final void onColorSaved(com.yy.base.event.kvo.b r1) {
        w3((String) r1.o());
    }

    @KvoMethodAnnotation(flag = 0, name = "colors", sourceClass = CommodityPalette.class, thread = 1)
    private final void onDefaultColorsChange(com.yy.base.event.kvo.b r1) {
        Commodity r2 = (Commodity) r1.o();
        if (r2 == null) goto L14;
        CommodityExtend r3 = r2.commodity_extend;
        if (r3 == null) goto L15;
        PaletteExtend r4 = r3.palette_extend;
        if (r4 == null) goto L16;
        List<String> r5 = r4.colors;
        if (r5 != null) goto L11;
        return;
    L11:
        if ((!r5.isEmpty()) == false) goto L18;
        ViewExtensionsKt.t(this);
        return;
    L18:
        return;
    L16:
        return;
    L15:
        return;
    }

    @KvoMethodAnnotation(name = "makeupList", sourceClass = CommodityItem.class, thread = 1)
    private final void onPaintIdChange(com.yy.base.event.kvo.b r1) {
        List r2 = (List) r1.o();
        if (r2 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        ViewExtensionsKt.q(this);
        return;
    L11:
        ViewExtensionsKt.t(this);
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    @KvoMethodAnnotation(flag = 1, name = "colors", sourceClass = CommodityPalette.class, thread = 1)
    private final void onRecommendColorsChange(com.yy.base.event.kvo.b r1) {
        Commodity r2 = (Commodity) r1.o();
        if (r2 == null) goto L14;
        CommodityExtend r3 = r2.commodity_extend;
        if (r3 == null) goto L15;
        PaletteExtend r4 = r3.palette_extend;
        if (r4 == null) goto L16;
        List<String> r5 = r4.colors;
        if (r5 != null) goto L11;
        return;
    L11:
        if ((!r5.isEmpty()) == false) goto L18;
        ViewExtensionsKt.t(this);
        return;
    L18:
        return;
    L16:
        return;
    L15:
        return;
    }

    public static /* synthetic */ void r3(PaletteEnterView r0, View r1) {
        t3(r0, r1);
    }

    private final void s3() {
        setOnClickListener(new j(this));
    }

    private static final void t3(PaletteEnterView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "color_palette_click").p("game_id", r2.i).p("room_id", r2.j);
        MallBaseItem r0 = r2.f;
        if (r0 == null) goto L7;
        com.duowan.hiyo.dress.innner.service.c r1 = r0.getKey();
        if (r1 == null) goto L7;
        long r5 = r1.b();
    L8:
        com.yy.yylite.commonbase.hiido.a r6 = r4.p("goods_id", String.valueOf(r5));
        MallBaseItem r7 = r2.f;
        if (r7 == null) goto L11;
        String r8 = r7.getColor();
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r6.p("color_data", r8).p("source", r2.k);
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L15;
        String r10 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("color_palette_state", r10));
        b r11 = r2.h;
        if (r11 == null) goto L20;
        r11.a(r2.f);
        return;
    L20:
        return;
    L15:
        r10 = "0";
        goto L16
    L11:
        r8 = null;
    L7:
        r5 = 0;
        goto L8
    }

    @KvoMethodAnnotation(name = "unlock", sourceClass = PaletteInfo.class, thread = 1)
    private final void updateLockState(com.yy.base.event.kvo.b r1) {
        Boolean r2 = (Boolean) r1.o();
        if (r2 == null) goto L6;
        v3(r2.booleanValue());
        return;
    }

    private final void v3(boolean r2) {
        if (r2 == false) goto L13;
        com.yy.base.imageloader.g.P(getIconPalette(), R.drawable.paint_unlock);
        MallBaseItem r3 = this.f;
        String r0 = null;
        if (r3 == null) goto L6;
        String r4 = r3.getColor();
    L8:
        if (CommonExtensionsKt.k(r4) == false) goto L15;
        MallBaseItem r5 = this.f;
        if (r5 == null) goto L12;
        r0 = r5.getColor();
    L12:
        w3(r0);
        return;
    L15:
        return;
    L6:
        r4 = null;
        goto L8
    L13:
        com.yy.base.imageloader.g.P(getIconPalette(), R.drawable.paint_lock);
        ViewExtensionsKt.q(getIconPaletteSaved());
    }

    private final void w3(String r3) {
        if (CommonExtensionsKt.k(r3) == true) goto L5;
        ViewExtensionsKt.q(getIconPaletteSaved());
        return;
    L5:
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L7;
        ViewExtensionsKt.t(getIconPaletteSaved());
    L8:
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(1);
        r0.setColor(com.yy.base.utils.i.c(r3));
        r0.setStroke(CommonExtensionsKt.d(1).intValue(), x0.b(R.color.white));
        getIconPaletteSaved().setBackground(r0);
        return;
    L7:
        ViewExtensionsKt.q(getIconPaletteSaved());
        goto L8
    }

    @NotNull
    public final String getFromGid() {
        return this.i;
    }

    @NotNull
    public final String getFromRoomId() {
        return this.j;
    }

    @NotNull
    public abstract RecycleImageView getIconPalette();

    @NotNull
    public abstract RecycleImageView getIconPaletteSaved();

    @Nullable
    public final b getMCallback() {
        return this.h;
    }

    @NotNull
    public final String getSource() {
        return this.k;
    }

    @NotNull
    public final String getTAG() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        ViewExtensionsKt.q(this);
        this.d.a();
        this.f = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.a();
    }

    public final void setFromGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void setFromRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void setMCallback(@Nullable b r1) {
        this.h = r1;
    }

    public final void setSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void u3(@Nullable MallBaseItem r7) {
        m.d(this.g, "show item = " + r7, new Object[0]);
        this.f = r7;
        if (r7 != null) goto L6;
        m.d(this.g, "show item = null", new Object[0]);
        return;
    L6:
        m.d(this.g, "show item = " + r7, new Object[0]);
        this.d.a();
        CommodityItem r1 = r7.getCommodityItem();
        if (r1 == null) goto L11;
        List<com.duowan.hiyo.virtualmall.resource.c> r2 = r1.getMakeupExtendList();
        if (r2 == null) goto L11;
        int r3 = r2.size();
    L12:
        if (r3 <= 0) goto L14;
        ViewExtensionsKt.t(this);
    L17:
        this.d.d(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo());
        this.d.d(this.f);
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "color_palette_show").p("game_id", this.i).p("room_id", this.j);
        MallBaseItem r4 = this.f;
        if (r4 == null) goto L22;
        com.duowan.hiyo.dress.innner.service.c r5 = r4.getKey();
        if (r5 == null) goto L22;
        long r6 = r5.b();
    L23:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("goods_id", String.valueOf(r6));
        MallBaseItem r10 = this.f;
        if (r10 == null) goto L26;
        String r11 = r10.getColor();
    L27:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("color_data", r11).p("source", this.k);
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L30;
        String r0 = "1";
    L31:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("color_palette_state", r0));
        return;
    L30:
        r0 = "0";
        goto L31
    L26:
        r11 = null;
    L22:
        r6 = 0;
        goto L23
    L14:
        CommodityItem r13 = (CommodityItem) r.k0(((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).Ey(r.r(new com.duowan.hiyo.virtualmall.resource.a[]{r7.getKey()}), false), 0);
        if (r13 == null) goto L17;
        this.d.d(r13);
    L11:
        r3 = 0;
        goto L12
    }
}
