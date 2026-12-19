package com.yy.hiyo.festival.screen.setting.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.s1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.p0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.celebration.AuditStatus;
import net.ihago.room.srv.celebration.BGInfo;
import net.ihago.room.srv.celebration.BGType;
import net.ihago.room.srv.celebration.DeleteRoomBackgroundListReq;
import net.ihago.room.srv.celebration.DeleteRoomBackgroundListRes;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CustomBgView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.festival.databinding.e a;
    private CustomBgAdapter b;

    @Nullable
    private Function1<? super CustomBgBean, Unit> c;

    @Nullable
    private Function0<Unit> d;

    @Nullable
    private Function1<? super Boolean, Unit> f;

    @Nullable
    private com.yy.hiyo.festival.base.b g;

    public static final class a extends CustomBgAdapter {
        final /* synthetic */ CustomBgView c;

        /* JADX INFO: renamed from: com.yy.hiyo.festival.screen.setting.custom.CustomBgView$a$a, reason: collision with other inner class name */
        public static final class C1816a implements x {
            final /* synthetic */ CustomBgView a;
            final /* synthetic */ int b;

            C1816a(CustomBgView r1, int r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void a() {
                CustomBgView.lc(this.a, this.b);
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void cancel() {
            }
        }

        a(CustomBgView r1) {
            this.c = r1;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r3, @NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "itemContainer");
            CustomBgAdapter r5 = CustomBgView.mc(this.c);
            if (r5 != null) goto L5;
            Intrinsics.x("bgAdapter");
            r5 = null;
        L5:
            CustomBgBean r6 = r5.l(r3);
            if (r6 == null) goto L18;
            CustomBgView r0 = this.c;
            if (r6.getStatus() != 0) goto L11;
            CustomBgView.pc(r0, r3);
            return;
        L11:
            if (r6.getStatus() == 2) goto L13;
            return;
        L13:
            if (r6.isSelected() == true) goto L21;
            r6.setSelected(true);
            Function1<CustomBgBean, Unit> r7 = r0.getOnSelectedChangeListener();
            if (r7 == null) goto L22;
            r7.invoke(r6);
            return;
        L22:
            return;
        L21:
            return;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ void i(int r1, View r2) {
            p(r1, (CustomBgItemView) r2);
        }

        @Override // com.yy.hiyo.festival.screen.setting.custom.CustomBgAdapter
        public void m(int r6) {
            h r0 = new h(this.c.getContext());
            e0 r1 = new e0();
            CustomBgView r2 = this.c;
            String r3 = x0.k(R.string.fes_confirm_delete);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.fes_confirm_delete)");
            r1.q(r3);
            r1.n(new C1816a(r2, r6));
            r0.x(r1);
        }

        @Override // com.yy.hiyo.festival.screen.setting.custom.CustomBgAdapter
        public void n(int r2) {
            CustomBgAdapter r0 = CustomBgView.mc(this.c);
            if (r0 != null) goto L6;
            Intrinsics.x("bgAdapter");
            r0 = null;
        L6:
            if (r0.l(r2) == null) goto L9;
            CustomBgView.pc(this.c, r2);
            return;
        }

        public void p(int r1, @NotNull CustomBgItemView r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;

        b(com.yy.appbase.callback.b<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.appbase.callback.b<String> r5 = this.a;
            if (r5 == null) goto L10;
            if (r4 == null) goto L7;
            String r6 = r4.getMessage();
            if (r6 == null) goto L7;
        L8:
            r5.W8(r3, r6, new Object[0]);
            return;
        L7:
            r6 = "";
            goto L8
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            if (r3 == null) goto L4;
            String r4 = r3.mUrl;
        L5:
            String r5 = t1.p(r4);
            com.yy.appbase.callback.b<String> r0 = this.a;
            if (r0 == null) goto L9;
            r0.O1(r5, new Object[0]);
            return;
        L9:
            return;
        L4:
            r4 = null;
            goto L5
        }
    }

    @JvmOverloads
    public CustomBgView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.festival.databinding.e r7 = com.yy.hiyo.channel.plugins.festival.databinding.e.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…omBgViewBinding::inflate)");
        this.a = r7;
        uc();
        wc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.festival.databinding.e.b(r8, this);
        goto L7
    }

    private static final void Ac(CustomBgView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super Boolean, Unit> r2 = r0.f;
        if (r2 == null) goto L6;
        r2.invoke(Boolean.TRUE);
        return;
    }

    private final void Bc(final int r5) {
        final com.yy.hiyo.camera.base.a r0 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        r0.OI("FTVoiceRoom", new e(this, r0, r5), 8, 1.8333334f);
    }

    private static final void Cc(final CustomBgView r1, com.yy.hiyo.camera.base.a r2, final int r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$cameraService");
        if (CommonExtensionsKt.k(r4) == false) goto L5;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r1.Ec(r4, new CustomBgView$openAlbum$1$1(r3, r1));
    L5:
        r2.Zq();
    }

    private final void Ec(String r7, com.yy.appbase.callback.b<String> r8) {
        String r0 = w1.L(r7);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = ".jpg";
    L11:
        ((y) ServiceManagerProxy.c().U(y.class)).bf("festivalBg/" + (System.currentTimeMillis() / ((long) 1000)) + com.yy.appbase.account.b.n() + r0, r7, new b(r8));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void gc(CustomBgView r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void hc(CustomBgView r0, com.yy.hiyo.camera.base.a r1, int r2, String r3) {
        Cc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void jc(CustomBgView r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ void lc(CustomBgView r0, int r1) {
        r0.qc(r1);
    }

    public static final /* synthetic */ CustomBgAdapter mc(CustomBgView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void pc(CustomBgView r0, int r1) {
        r0.Bc(r1);
    }

    private final void qc(final int r6) {
        CustomBgAdapter r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("bgAdapter");
        r0 = null;
    L5:
        CustomBgBean r1 = r0.l(r6);
        if (r1 == null) goto L14;
        net.ihago.room.srv.celebration.a r2 = (net.ihago.room.srv.celebration.a) p0.a.a(net.ihago.room.srv.celebration.a.class);
        DeleteRoomBackgroundListReq r3 = new DeleteRoomBackgroundListReq.Builder().number(Long.valueOf(r6)).serial(r1.getSerialId()).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n              …                 .build()");
        j0<DeleteRoomBackgroundListReq, DeleteRoomBackgroundListRes> r4 = r2.b(r3);
        com.yy.hiyo.festival.base.b r5 = this.g;
        if (r5 == null) goto L11;
        String r7 = r5.a();
        if (r7 == null) goto L11;
    L12:
        r4.d(r7).a().a(new CustomBgView$deleteImg$1$1(this, r6)).a(CustomBgView$deleteImg$1$2.INSTANCE);
        return;
    L11:
        r7 = "";
        goto L12
    }

    private final void uc() {
        this.a.c.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.a.c.b.dd(6);
        this.a.c.b.Nc(true);
        a r0 = new a(this);
        this.b = r0;
        this.a.c.b.Vc(r0);
    }

    private final void wc() {
        this.a.b.b.setOnClickListener(new c(this));
        this.a.c.c.setOnClickListener(new d(this));
    }

    private static final void xc(CustomBgView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super Boolean, Unit> r2 = r0.f;
        if (r2 == null) goto L6;
        r2.invoke(Boolean.FALSE);
        return;
    }

    @NotNull
    public final List<CustomBgBean> getDatas() {
        CustomBgAdapter r0 = this.b;
        if (r0 != null) goto L6;
        Intrinsics.x("bgAdapter");
        r0 = null;
    L6:
        return r0.k();
    }

    @Nullable
    public final Function0<Unit> getOnBgChangeListener() {
        return this.d;
    }

    @Nullable
    public final Function1<CustomBgBean, Unit> getOnSelectedChangeListener() {
        return this.c;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnUnlockListener() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiyo.festival.base.b getParams() {
        return this.g;
    }

    @NotNull
    public final List<String> getUrls() {
        ArrayList r0 = new ArrayList();
        CustomBgAdapter r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("bgAdapter");
        r1 = null;
    L5:
        Iterator<T> r2 = r1.k().iterator();
    L7:
        if (r2.hasNext() == false) goto L12;
        CustomBgBean r3 = (CustomBgBean) r2.next();
        if (r3.getStatus() != 2) goto L7;
        r0.add(r3.getUrl());
        goto L7
    L12:
        if (r0.isEmpty() == false) goto L14;
        r0.add("https://o-static.ihago.net/cdyres/5fd66a34062800b6f6da66c0602d30dd/fes_custom_bg_default.webp");
    L14:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull GetRoomBackgroundListRes r11) {
        Intrinsics.checkNotNullParameter(r11, "res");
        if (com.yy.hiyo.festival.screen.extension.a.a(r11) == false) goto L65;
        ConstraintLayout r0 = this.a.c.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.unlockLayout.root");
        k.Y(r0);
        ConstraintLayout r1 = this.a.b.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.lockedLayout.root");
        k.E(r1);
        ArrayList r2 = new ArrayList();
        List<BGInfo> r3 = r11.customized_upload_bg_list.bg_infos;
        Intrinsics.checkNotNullExpressionValue(r3, "res.customized_upload_bg_list.bg_infos");
        Iterator<T> r4 = r3.iterator();
    L5:
        boolean r5 = true;
        if (r4.hasNext() == false) goto L34;
        BGInfo r6 = (BGInfo) r4.next();
        CustomBgBean r7 = new CustomBgBean();
        String r8 = r6.url;
        Intrinsics.checkNotNullExpressionValue(r8, "info.url");
        r7.setUrl(r8);
        String r9 = r6.url;
        Intrinsics.checkNotNullExpressionValue(r9, "info.url");
        if (r9.length() != 0) goto L10;
        boolean r10 = true;
    L11:
        if (r10 == false) goto L13;
        int r12 = 0;
    L26:
        r7.setStatus(r12);
        Integer r13 = r11.current_bg_type;
        int r14 = BGType.BGTypeCustomized.getValue();
        if (r13 != null) goto L30;
    L32:
        r5 = false;
    L33:
        r7.setSelected(r5);
        String r15 = r6.serial;
        Intrinsics.checkNotNullExpressionValue(r15, "info.serial");
        r7.setSerialId(r15);
        r2.add(r7);
        goto L5
    L30:
        if (r13.intValue() != r14) goto L32;
    L13:
        Integer r16 = r6.audit_status;
        int r17 = AuditStatus.AuditStatusIng.getValue();
        if (r16 != null) goto L17;
    L19:
        Integer r18 = r6.audit_status;
        int r19 = AuditStatus.AuditStatusSuc.getValue();
        if (r18 != null) goto L23;
    L25:
        r12 = 3;
        goto L26
    L23:
        if (r18.intValue() != r19) goto L25;
        r12 = 2;
        goto L26
    L17:
        if (r16.intValue() != r17) goto L19;
        r12 = 1;
        goto L26
    L10:
        r10 = false;
        goto L11
    L34:
        CustomBgAdapter r20 = this.b;
        if (r20 != null) goto L37;
        Intrinsics.x("bgAdapter");
        r20 = null;
    L37:
        r20.o(r2);
        long r21 = s1.a.b(1);
        Long r22 = r11.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r22, "res.privilege.remain_secs");
        long r23 = r22.longValue();
        if (1 <= r23) goto L40;
    L42:
        boolean r24 = false;
    L44:
        if (r24 == false) goto L64;
        YYConstraintLayout r25 = this.a.c.d;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.unlockLayout.expireLayout");
        k.Y(r25);
        Long r26 = r11.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r26, "res.privilege.remain_secs");
        long r27 = r26.longValue();
        if (1 <= r27) goto L48;
    L50:
        boolean r28 = false;
    L51:
        if (r28 == false) goto L53;
        String r110 = '1' + x0.k(R.string.tip_wemeet_minute);
    L63:
        this.a.c.g.setText(x0.l(R.string.fes_expire_time_tips, new Object[]{r110}));
        return;
    L53:
        long r29 = s1.b.b(1);
        Long r30 = r11.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r30, "res.privilege.remain_secs");
        long r31 = r30.longValue();
        if (61 <= r31) goto L56;
    L58:
        boolean r32 = false;
    L59:
        if (r32 == false) goto L61;
        StringBuilder r33 = new StringBuilder();
        Long r111 = r11.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r111, "res.privilege.remain_secs");
        r33.append(s1.f.d(r111.longValue()));
        int r112 = R.string.tip_wemeet_minutes;
    L62:
        r33.append(x0.k(r112));
        r110 = r33.toString();
        goto L63
    L61:
        r33 = new StringBuilder();
        Long r113 = r11.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r113, "res.privilege.remain_secs");
        r33.append(s1.f.b(r113.longValue()));
        r112 = R.string.tip_wemeet_hours;
        goto L62
    L56:
        if (r31 > r29) goto L58;
        r32 = true;
        goto L59
    L48:
        if (r27 >= 61) goto L50;
        r28 = true;
        goto L51
    L64:
        YYConstraintLayout r114 = this.a.c.d;
        Intrinsics.checkNotNullExpressionValue(r114, "binding.unlockLayout.expireLayout");
        k.E(r114);
        return;
    L40:
        if (r23 > r21) goto L42;
        r24 = true;
        goto L44
    L65:
        ConstraintLayout r115 = this.a.c.b();
        Intrinsics.checkNotNullExpressionValue(r115, "binding.unlockLayout.root");
        k.E(r115);
        ConstraintLayout r116 = this.a.b.b();
        Intrinsics.checkNotNullExpressionValue(r116, "binding.lockedLayout.root");
        k.Y(r116);
    }

    public final void setOnBgChangeListener(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public final void setOnSelectedChangeListener(@Nullable Function1<? super CustomBgBean, Unit> r1) {
        this.c = r1;
    }

    public final void setOnUnlockListener(@Nullable Function1<? super Boolean, Unit> r1) {
        this.f = r1;
    }

    public final void setParams(@Nullable com.yy.hiyo.festival.base.b r1) {
        this.g = r1;
    }
}
