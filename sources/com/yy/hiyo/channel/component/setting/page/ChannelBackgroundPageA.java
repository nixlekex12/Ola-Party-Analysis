package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.theme.handler.VideoThemeHandler;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.RoundFrameLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.SourceType;
import net.ihago.money.api.privilegemall.GetEntranceConfigReq;
import net.ihago.money.api.privilegemall.GetEntranceConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class ChannelBackgroundPageA extends com.yy.hiyo.channel.component.setting.page.b {

    @NotNull
    public static final a p = null;
    private YYTextView g;
    private SVGAImageView h;
    private YYTextView i;
    private RecycleImageView j;

    @Nullable
    private VideoThemeHandler k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetEntranceConfigRes> {
        b() {
            super("ChannelBackgroundPageA");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntranceConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            long r4 = com.yy.appbase.account.b.n();
            Boolean r6 = r2.has;
            Intrinsics.checkNotNullExpressionValue(r6, "message.has");
            if (r6.booleanValue() == false) goto L6;
            com.yy.base.utils.d1.u("key_privilege_mall_had" + r4, true);
            com.yy.base.utils.d1.y("key_privilege_mall_icon" + r4, r2.icon_url);
            com.yy.base.utils.d1.y("key_privilege_mall_text" + r4, r2.title);
            com.yy.base.utils.d1.y("key_privilege_mall_url" + r4, r2.jump_url);
            return;
        }
    }

    static {
        p = new a(null);
    }

    public ChannelBackgroundPageA(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2, r3);
        this.l = kotlin.k.b(new ChannelBackgroundPageA$webpView$2(this));
        this.m = kotlin.k.b(new ChannelBackgroundPageA$svgaView$2(this));
        this.n = kotlin.k.b(ChannelBackgroundPageA$previewWidth$2.INSTANCE);
        this.o = kotlin.k.b(new ChannelBackgroundPageA$previewHeight$2(this));
    }

    private static final void Ac(ChannelBackgroundPageA r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.setting.callback.c r2 = r0.getUiCallback();
        if (r2 == null) goto L6;
        r2.Y2();
        return;
    }

    private final void Bc() {
        RoundFrameLayout r0 = (RoundFrameLayout) findViewById(R.id.im_chatroom_container);
        if (r0 == null) goto L6;
        this.k = new VideoThemeHandler(r0);
        return;
    }

    private final boolean Cc(String r2) {
        if (com.yy.base.imageloader.o.o(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (com.yy.base.imageloader.o.q(r2) == true) goto L10;
        if (com.yy.base.imageloader.o.l(r2) == true) goto L10;
        return false;
    }

    private final boolean Ec(ThemeItemBean r3) {
        if (r3.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L5;
    L9:
        return false;
    L5:
        if (com.yy.base.g.a() != 3) goto L9;
        if (TextUtils.isEmpty(r3.getVideoUrl()) == true) goto L9;
        return true;
    }

    private final boolean Fc(ThemeItemBean r3) {
        if (r3.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L5;
    L11:
        return false;
    L5:
        if (com.yy.base.g.a() == 3) goto L11;
        if (TextUtils.isEmpty(r3.getWebpAnimUrl()) == true) goto L11;
        if (com.yy.base.imageloader.o.r(r3.getWebpAnimUrl()) == false) goto L11;
        return true;
    }

    private final void Ic() {
        GetEntranceConfigReq r0 = new GetEntranceConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new b());
    }

    private final void Jc(com.yy.hiyo.channel.component.setting.data.c r4) {
        if (Ec(r4.b()) == false) goto L11;
        if (this.k != null) goto L7;
        Bc();
    L7:
        YYSvgaImageView r0 = getSvgaView();
        Intrinsics.checkNotNullExpressionValue(r0, "svgaView");
        com.yy.weight.extensions.k.E(r0);
        WebPImageView r1 = getWebpView();
        Intrinsics.checkNotNullExpressionValue(r1, "webpView");
        com.yy.weight.extensions.k.E(r1);
        VideoThemeHandler r2 = this.k;
        if (r2 == null) goto L25;
        r2.H(r4.b().getVideoUrl());
        return;
    L25:
        return;
    L11:
        if (Fc(r4.b()) == false) goto L17;
        YYSvgaImageView r3 = getSvgaView();
        Intrinsics.checkNotNullExpressionValue(r3, "svgaView");
        com.yy.weight.extensions.k.E(r3);
        WebPImageView r5 = getWebpView();
        Intrinsics.checkNotNullExpressionValue(r5, "webpView");
        com.yy.weight.extensions.k.Y(r5);
        VideoThemeHandler r6 = this.k;
        if (r6 == null) goto L15;
        r6.I();
    L15:
        ImageView r7 = getWebpView();
        String r8 = r4.b().getWebpAnimUrl();
    L16:
        com.yy.base.imageloader.g.s0(r7, r8).y(getPreviewWidth(), getPreviewHeight()).m();
        return;
    L17:
        YYSvgaImageView r9 = getSvgaView();
        Intrinsics.checkNotNullExpressionValue(r9, "svgaView");
        com.yy.weight.extensions.k.Y(r9);
        WebPImageView r10 = getWebpView();
        Intrinsics.checkNotNullExpressionValue(r10, "webpView");
        com.yy.weight.extensions.k.E(r10);
        VideoThemeHandler r11 = this.k;
        if (r11 == null) goto L20;
        r11.I();
    L20:
        r8 = uc(r4.b());
        if (Cc(r8) == false) goto L23;
        r7 = getSvgaView();
        goto L16
    L23:
        com.yy.framework.core.ui.svga.i.m(getSvgaView(), r8, true);
    }

    private final int getPreviewHeight() {
        return ((Number) this.o.getValue()).intValue();
    }

    private final int getPreviewWidth() {
        return ((Number) this.n.getValue()).intValue();
    }

    private final YYSvgaImageView getSvgaView() {
        return (YYSvgaImageView) this.m.getValue();
    }

    private final WebPImageView getWebpView() {
        return (WebPImageView) this.l.getValue();
    }

    public static /* synthetic */ void mc(ChannelBackgroundPageA r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void pc(com.yy.appbase.unifyconfig.config.a r0, View r1) {
        xc(r0, r1);
    }

    public static final /* synthetic */ int qc(ChannelBackgroundPageA r0) {
        return r0.getPreviewWidth();
    }

    private final String uc(ThemeItemBean r4) {
        String r0 = r4.getSvgaUrl();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        String r5 = r4.getSvgaUrl();
        Intrinsics.checkNotNullExpressionValue(r5, "itemBean.svgaUrl");
        return r5;
    L11:
        return r4.getUrl() + com.yy.base.utils.x1.v(getPreviewWidth(), getPreviewHeight(), false);
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void wc() {
        final com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        View r4 = null;
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.q2) == true) goto L5;
    L33:
        YYTextView r1 = this.i;
        if (r1 != null) goto L36;
        Intrinsics.x("shopEntry");
        r1 = null;
    L36:
        com.yy.weight.extensions.k.E(r1);
        RecycleImageView r2 = this.j;
        if (r2 != null) goto L39;
    L38:
        Intrinsics.x("shopEntryIcon");
    L40:
        com.yy.weight.extensions.k.E(r4);
        return;
    L39:
        r4 = r2;
        goto L40
    L5:
        if (CommonExtensionsKt.k(((com.yy.appbase.unifyconfig.config.q2) r0).a().X1) == false) goto L33;
        String r3 = com.yy.base.utils.d1.p("key_privilege_mall_icon" + com.yy.appbase.account.b.n(), "");
        String r5 = com.yy.base.utils.d1.p("key_privilege_mall_text" + com.yy.appbase.account.b.n(), "");
        if (CommonExtensionsKt.k(r3) == true) goto L9;
    L27:
        Ic();
        YYTextView r6 = this.i;
        if (r6 != null) goto L30;
        Intrinsics.x("shopEntry");
        r6 = null;
    L30:
        com.yy.weight.extensions.k.E(r6);
        r2 = this.j;
        if (r2 != null) goto L39;
    L9:
        if (CommonExtensionsKt.k(r5) == false) goto L27;
        YYTextView r7 = this.i;
        if (r7 != null) goto L13;
        Intrinsics.x("shopEntry");
        r7 = null;
    L13:
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.i;
        if (r8 != null) goto L16;
        Intrinsics.x("shopEntry");
        r8 = null;
    L16:
        r8.setText(r5);
        RecycleImageView r9 = this.j;
        if (r9 != null) goto L19;
        Intrinsics.x("shopEntryIcon");
        r9 = null;
    L19:
        com.yy.base.imageloader.g.K(r9, r3, 0);
        RecycleImageView r10 = this.j;
        if (r10 != null) goto L22;
        Intrinsics.x("shopEntryIcon");
        r10 = null;
    L22:
        com.yy.weight.extensions.k.Y(r10);
        YYTextView r11 = this.i;
        if (r11 != null) goto L25;
        Intrinsics.x("shopEntry");
    L26:
        r4.setOnClickListener(new d(r0));
        return;
    L25:
        r4 = r11;
        goto L26
    }

    private static final void xc(com.yy.appbase.unifyconfig.config.a r1, View r2) {
        WebEnvSettings r3 = new WebEnvSettings();
        r3.url = ((com.yy.appbase.unifyconfig.config.q2) r1).a().X1;
        r3.enableTranslucent = true;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        com.yy.appbase.service.h0 r5 = (com.yy.appbase.service.h0) r4.U(com.yy.appbase.service.h0.class);
        if (r5 == null) goto L9;
        r5.loadUrl(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b, com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r1, int r2) {
        super.K3(r1, r2);
        if (r1 >= 0) goto L5;
        return;
    L5:
        if (r1 >= getMAdapter().getItemCount()) goto L10;
        Jc((com.yy.hiyo.channel.component.setting.data.c) getMAdapter().r().get(r1));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    public int getLayout() {
        return R.layout.layout_channel_background_a;
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    @NotNull
    public GridLayoutManager getLayoutManager() {
        return new GridLayoutManager(getContext(), 4);
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    public void hc() {
        super.hc();
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("btnConfirm");
        r0 = null;
    L5:
        r0.setOnClickListener(new c(this));
        wc();
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    public void i1() {
        super.i1();
        VideoThemeHandler r0 = this.k;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    protected void initView() {
        super.initView();
        View r0 = findViewById(R.id.btnConfirm);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.btnConfirm)");
        this.g = (YYTextView) r0;
        View r1 = findViewById(R.id.im_chatroom);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.im_chatroom)");
        this.h = (SVGAImageView) r1;
        View r2 = findViewById(R.id.shop_entry);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.shop_entry)");
        this.i = (YYTextView) r2;
        View r3 = findViewById(R.id.shop_entry_icon);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.shop_entry_icon)");
        this.j = (RecycleImageView) r3;
    }

    @Override // com.yy.hiyo.channel.component.setting.page.b
    public void setData(@NotNull List<com.yy.hiyo.channel.component.setting.data.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        super.setData(r3);
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        com.yy.hiyo.channel.component.setting.data.c r0 = (com.yy.hiyo.channel.component.setting.data.c) r4.next();
        if (r0.c() == false) goto L4;
        Jc(r0);
        goto L4
    }
}
