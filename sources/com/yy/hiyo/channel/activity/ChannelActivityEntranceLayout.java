package com.yy.hiyo.channel.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.hgrouter.service.b;
import com.live.party.R;
import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.map.s;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.channelpartyactivity.ChannelActivityModuleData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.weight.extensions.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelActivityEntranceLayout extends YYFrameLayout implements View.OnClickListener {

    @NotNull
    private final j a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.activity.ChannelActivityEntranceLayout$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1203a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1203a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new C1203a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public ChannelActivityEntranceLayout(@NotNull Context r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r2);
        this.a = r3;
        this.b = "ChannelActivityEntranceLayout";
        this.c = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r2).inflate(R.layout.channel_activity_entrance_layout, this);
        setOnClickListener(this);
        pc();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a gc(ChannelActivityEntranceLayout r0) {
        return r0.c;
    }

    private final String getKey() {
        return "key_is_show_entrance_red_point" + this.a.e();
    }

    private final String hc(String r2) {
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
        Integer r7 = Integer.valueOf(r6.secondType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    private final void lc() {
        d1.u(getKey(), false);
        ((com.yy.hiyo.channel.base.service.channelpartyactivity.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class)).Li().getRedPointMap().put(this.a.e(), Boolean.FALSE);
    }

    private final void mc() {
        com.yy.yylite.commonbase.hiido.a r0 = e.a("20028823").p("function_id", "event_icon_click").p("room_id", this.a.e()).p("themeone_id", hc(this.a.e())).p("themetwo_id", jc(this.a.e()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(\"2002882…meTwo(channel.channelId))");
        e.b(r0);
    }

    private final void pc() {
        com.yy.yylite.commonbase.hiido.a r0 = e.a("20028823").p("function_id", "event_icon_show").p("room_id", this.a.e()).p("themeone_id", hc(this.a.e())).p("themetwo_id", jc(this.a.e()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(\"2002882…meTwo(channel.channelId))");
        e.b(r0);
    }

    private final void qc(boolean r4) {
        View r0 = findViewById(R.id.redPoint);
        Intrinsics.checkNotNullExpressionValue(r0, "redPointView");
        if (r4 == false) goto L5;
        k.Y(r0);
        MaterialShapeDrawable r5 = new MaterialShapeDrawable();
        r5.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        r5.setTint(Color.parseColor("#FF4A6D"));
        r5.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r5.setStrokeWidth(w0.d((float) 0.5d));
        r5.setStrokeColor(ContextCompat.getColorStateList(g.b, R.color.white));
        r0.setBackground(r5);
        return;
    L5:
        k.E(r0);
    }

    @NotNull
    public final j getChannel() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        lc();
        Message r6 = Message.obtain();
        r6.what = com.yy.hiyo.channel.b.B;
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r6.obj = new com.yy.hiyo.channel.activity.a(r1, null, this.a.t3().d4());
        v.r().v(r6);
        mc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.a();
    }

    @KvoMethodAnnotation(name = "red_point_map", sourceClass = ChannelActivityModuleData.class)
    public final void onNewActivityCreated(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        s r3 = (s) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.get(this.a.e());
        if (r4 != null) goto L8;
        r4 = Boolean.FALSE;
    L8:
        qc(r4.booleanValue());
    }
}
