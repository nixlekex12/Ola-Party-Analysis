package com.yy.hiyo.channel.zone;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.d;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.channelzone.ChannelZoneModuleData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelZoneLayout extends YYFrameLayout implements View.OnClickListener, t {

    @NotNull
    private final j a;

    @NotNull
    private final kotlin.j b;
    private long c;
    private long d;

    @NotNull
    private final Runnable f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public ChannelZoneLayout(@NotNull Context r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r2);
        this.a = r3;
        this.b = k.b(new ChannelZoneLayout$mTvTitle$2(this));
        this.f = new a(this);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r2).inflate(R.layout.channel_space_layout, this);
        setOnClickListener(this);
        Ac();
        z.i().p(a0.r0, this);
    }

    private final void Ac() {
        com.yy.yylite.commonbase.hiido.a r0 = e.a("20028823").p("function_id", "zone_icon_show").p("room_id", this.a.e()).p("themeone_id", jc(this.a.e())).p("themetwo_id", lc(this.a.e()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(\"2002882…meTwo(channel.channelId))");
        e.b(r0);
    }

    private final void Bc() {
        this.c = 0;
        mc(false);
        this.a.X2().M().setPostCount(this.c);
    }

    private final void Cc() {
        this.d = 0;
        this.a.X2().M().setReplyCount(this.d);
    }

    private final void Ec() {
        YYTextView r0 = getMTvTitle();
        if (r0 == null) goto L7;
        r0.setText(x0.k(R.string.channel_zone_str));
        return;
    }

    public static /* synthetic */ void gc(ChannelZoneLayout r0) {
        qc(r0);
    }

    private final long getMLastEnterTime() {
        return this.a.X2().Zc();
    }

    private final YYTextView getMTvTitle() {
        return (YYTextView) this.b.getValue();
    }

    public static /* synthetic */ void hc(ChannelZoneLayout r0) {
        uc(r0);
    }

    private final String jc(String r2) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L13;
        j r3 = r0.tm(r2);
        if (r3 == null) goto L13;
        y r4 = r3.x();
        if (r4 == null) goto L13;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.firstType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    private final String lc(String r2) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L13;
        j r3 = r0.tm(r2);
        if (r3 == null) goto L13;
        y r4 = r3.x();
        if (r4 == null) goto L13;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.secondType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    private final void mc(boolean r4) {
        View r0 = findViewById(R.id.redPoint);
        Intrinsics.checkNotNullExpressionValue(r0, "redPointView");
        if (r4 == false) goto L5;
        com.yy.weight.extensions.k.Y(r0);
        MaterialShapeDrawable r5 = new MaterialShapeDrawable();
        r5.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        r5.setTint(Color.parseColor("#FF4A6D"));
        r5.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r5.setStrokeWidth(w0.d((float) 0.5d));
        r5.setStrokeColor(ContextCompat.getColorStateList(g.b, R.color.white));
        r0.setBackground(r5);
        return;
    L5:
        com.yy.weight.extensions.k.E(r0);
    }

    private final boolean pc(int r3) {
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == (-1)) goto L10;
        return false;
    L10:
        return true;
    }

    private static final void qc(ChannelZoneLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ec();
    }

    private final void setNewPost(long r9) {
        this.c = r9;
        if (r9 > 0) goto L6;
        return;
    L6:
        if (this.d > 0) goto L9;
        getMTvTitle().setText(x0.l(R.string.channel_zone_entrance_new_post_str, new Object[]{Long.valueOf(r9)}));
        u.X(this.f, 5000);
    L9:
        if (getMLastEnterTime() == 0) goto L11;
    L13:
        mc(true);
        return;
    L11:
        if (r9 <= 1) goto L13;
        u.Z(this.f);
        getMTvTitle().setText(x0.k(R.string.channel_zone_str));
        this.c = 0;
        goto L13
    }

    private final void setNewReply(long r5) {
        this.d = r5;
        if (r5 > 0) goto L5;
        return;
    L5:
        u.Z(this.f);
        getMTvTitle().setText(x0.l(R.string.channel_zone_entrance_new_reply_str, new Object[]{Long.valueOf(r5)}));
    }

    private static final void uc(ChannelZoneLayout r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        v.r().a(d.OPEN_WINDOW_BBS_NOTICE_LIST);
        r4.a.X2().Ja(System.currentTimeMillis() / ((long) 1000));
    }

    private final void wc() {
        Bundle r0 = new Bundle();
        r0.putBoolean("is_show_join", pc(this.a.t3().d4()));
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.C0726a.c;
        r1.arg1 = this.a.t3().d4();
        r1.arg2 = 0;
        ChannelDetailInfo r2 = this.a.x().a1();
        if (r2 != null) goto L5;
        r2 = new ChannelDetailInfo();
        ChannelInfo r3 = r2.baseInfo;
        r3.gid = this.a.e();
    L5:
        r1.obj = r2;
        r1.setData(r0);
        v.r().v(r1);
    }

    private final void xc() {
        com.yy.yylite.commonbase.hiido.a r0 = e.a("20028823").p("function_id", "zone_icon_click").p("room_id", this.a.e()).p("themeone_id", jc(this.a.e())).p("themetwo_id", lc(this.a.e()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(\"2002882…meTwo(channel.channelId))");
        e.b(r0);
    }

    @NotNull
    public final j getChannel() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 == null) goto L4;
        Object r3 = r2.b;
    L5:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        String r4 = CommonExtensionsKt.h((String) r3);
        if (r4 != null) goto L8;
        return;
    L8:
        if (Intrinsics.c(r4, this.a.e()) == false) goto L12;
        Bc();
        Ec();
        xc();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.d(this.a.X2().M());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        wc();
        Bc();
        if (this.d <= 0) goto L5;
        u.X(new b(this), 300);
        Cc();
    L5:
        Ec();
        xc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.a();
        z.i().t(a0.r0, this);
    }

    @KvoMethodAnnotation(name = "post_count", sourceClass = ChannelZoneModuleData.class, thread = 1)
    public final void onPostCountChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Object r4 = r3.n(0L);
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(0L)");
        setNewPost(((Number) r4).longValue());
    }

    @KvoMethodAnnotation(name = "reply_count", sourceClass = ChannelZoneModuleData.class, thread = 1)
    public final void onReplyCountChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Object r4 = r3.n(0L);
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(0L)");
        setNewReply(((Number) r4).longValue());
    }
}
