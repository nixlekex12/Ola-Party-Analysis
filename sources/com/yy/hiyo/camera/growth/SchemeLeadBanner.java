package com.yy.hiyo.camera.growth;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.growth.l;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.ani.f;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.camera.AssistActivityController;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SchemeLeadBanner extends ConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @Nullable
    private d f;

    @Nullable
    private Runnable g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public SchemeLeadBanner(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = k.b(new SchemeLeadBanner$mRoomOneView$2(this));
        this.b = k.b(new SchemeLeadBanner$mRoomTwoView$2(this));
        this.c = k.b(new SchemeLeadBanner$mRoomThreeView$2(this));
        this.d = k.b(new SchemeLeadBanner$mTitleView$2(this));
        View.inflate(r2, R.layout.layout_scheme_lead_channel, this);
        setBackgroundColor(x0.b(R.color.black_333333));
        int r5 = w0.d(10.0f);
        setPadding(r5, r5, r5, r5);
        setClipChildren(false);
        setClipToPadding(false);
        View.OnClickListener r6 = new b(this);
        getMRoomOneView().setOnClickListener(r6);
        getMRoomTwoView().setOnClickListener(r6);
        getMRoomThreeView().setOnClickListener(r6);
        getMTitleView().setOnClickListener(new c(this));
    }

    public /* synthetic */ SchemeLeadBanner(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final String B3(int r2) {
        if (r2 != l.M) goto L6;
        return "4";
    L6:
        if (r2 != l.O) goto L9;
        return "1";
    L9:
        if (r2 != l.P) goto L12;
        return "0";
    L12:
        if (r2 != l.N) goto L14;
        return "3";
    L14:
        return "";
    }

    private final void C3(d.a r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Intent r0 = g.b.getPackageManager().getLaunchIntentForPackage(g.m);
        int r1 = 0;
        if (r0 == null) goto L19;
        r0.setData(Uri.parse(com.yy.base.env.a.a() + "channel/exactlyChannel?channelId=" + r6.a()));
        r0.putExtra("intent_from", "channel_banner");
        d r2 = this.f;
        if (r2 != null) goto L9;
    L11:
        boolean r3 = false;
    L13:
        if (r3 == false) goto L17;
        Context r4 = getContext();
        if ((r4 instanceof Activity) == true) goto L18;
        r0.addFlags(268435456);
    L18:
        r4.startActivity(r0);
        AssistActivityController.a.d(l.R, r0);
        goto L19
    L17:
        r0.addFlags(268435456);
        r0.addFlags(32768);
        r4 = g.b;
        goto L18
    L9:
        if (r2.d() != l.M) goto L11;
        r3 = true;
    L19:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "external_banner_click").p("room_type", z3(r6.b()));
        d r5 = this.f;
        if (r5 == null) goto L22;
        r1 = r5.d();
    L22:
        i.O(r7.p(UserInfoKS.kvo_scene, B3(r1)));
    }

    private final void D3(d r9) {
        List<d.a> r0 = r9.a();
        if (r0 == null) goto L6;
        List r1 = r.X0(r0);
        if (r1 == null) goto L6;
    L7:
        final int r6 = r9.c();
        final int r3 = (r1.size() / r6) * r6;
        final ArrayList r5 = new ArrayList();
        if (r3 == r1.size()) goto L10;
        boolean r10 = true;
    L11:
        int r2 = 0;
    L12:
        if (r2 >= r3) goto L17;
        if (r10 == false) goto L15;
        int r4 = com.yy.appbase.abtest.localab.g.i(r1.size());
        r5.add(r1.get(r4));
        r1.remove(r4);
    L16:
        r2 = r2 + 1;
        goto L12
    L15:
        r5.add(r1.get(r2));
        goto L16
    L17:
        r1.clear();
        if (r3 != r6) goto L20;
        w3(r5, 0, r6);
        return;
    L20:
        final Ref$IntRef r7 = new Ref$IntRef();
        if (this.g != null) goto L23;
        this.g = new com.yy.hiyo.camera.growth.a(r7, r3, this, r5, r6);
    L23:
        Runnable r11 = this.g;
        if (r11 == null) goto L31;
        r11.run();
        return;
    L31:
        return;
    L10:
        r10 = false;
    L6:
        r1 = new ArrayList();
        goto L7
    }

    private static final void H3(Ref$IntRef r1, int r2, SchemeLeadBanner r3, List r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "$begin");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$targetList");
        if (r1.element < r2) goto L5;
        r1.element = 0;
    L5:
        r3.w3(r4, r1.element, r5);
        r1.element += r5;
        Runnable r6 = r3.g;
        if (r6 == null) goto L9;
        u.X(r6, 3500);
        return;
    }

    private final RecycleImageView getMRoomOneView() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRoomOneView>(...)");
        return (RecycleImageView) r0;
    }

    private final RecycleImageView getMRoomThreeView() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRoomThreeView>(...)");
        return (RecycleImageView) r0;
    }

    private final RecycleImageView getMRoomTwoView() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRoomTwoView>(...)");
        return (RecycleImageView) r0;
    }

    private final TextView getMTitleView() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTitleView>(...)");
        return (TextView) r0;
    }

    public static /* synthetic */ void p3(SchemeLeadBanner r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void r3(Ref$IntRef r0, int r1, SchemeLeadBanner r2, List r3, int r4) {
        H3(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void s3(SchemeLeadBanner r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(SchemeLeadBanner r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Object r3 = r2.getTag();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.camera.growth.SchemeLeadData.LeadChannel");
        r1.C3((d.a) r3);
    }

    private static final void u3(SchemeLeadBanner r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.f;
        if (r3 == null) goto L10;
        List<d.a> r4 = r3.a();
        if (r4 == null) goto L7;
        d.a r5 = (d.a) r.C0(r4, Random.Default);
    L8:
        r1.C3(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public static final /* synthetic */ TextView v3(SchemeLeadBanner r0) {
        return r0.getMTitleView();
    }

    private final void w3(List<d.a> r7, int r8, int r9) {
        int r0 = r8 + r9;
    L3:
        if (r8 >= r0) goto L8;
        if (r8 >= r7.size()) goto L7;
        RecycleImageView r1 = y3(r8, r9);
        r1.setTag(r7.get(r8));
        com.yy.base.imageloader.g.R(r1, r7.get(r8).c() + x1.s(50), R.drawable.ico_default_channel_cover);
        AnimatorSet r2 = f.a();
        r2.setDuration(500);
        com.yy.base.ani.a.c(r2, r1, "");
        r2.play(com.yy.base.ani.g.a(r1, View.SCALE_X, new float[]{1.0f, 1.1f, 1.0f})).with(com.yy.base.ani.g.a(r1, View.SCALE_Y, new float[]{1.0f, 1.1f, 1.0f}));
        r2.start();
    L7:
        r8 = r8 + 1;
        goto L3
    }

    private final RecycleImageView y3(int r1, int r2) {
        int r3 = r1 % r2;
        if (r3 == 0) goto L9;
        if (r3 == 1) goto L11;
        return getMRoomThreeView();
    L11:
        return getMRoomTwoView();
    L9:
        return getMRoomOneView();
    }

    private final String z3(int r2) {
        if (r2 != PluginType.PT_KTV.getValue()) goto L5;
        return "1";
    L5:
        return "0";
    }

    public final void J3(@NotNull d r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        this.f = r12;
        Runnable r0 = this.g;
        if (r0 == null) goto L5;
        u.Y(r0);
        this.g = null;
    L5:
        int r1 = 0;
        if (r12.b() != PluginType.PT_KTV.getValue()) goto L9;
        r1 = R.drawable.icon_scheme_lead_ktv;
    L11:
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        if (r1 == 0) goto L14;
        IChainSpan.DefaultImpls.a(r2, x0.e(r1), null, com.yy.weight.span.c.g(w0.d(3.0f)), false, 8, null);
    L14:
        r2.append(r12.e()).a(new SchemeLeadBanner$updateData$2(this)).build();
        D3(r12);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "external_banner_show").p("room_type", z3(r12.b())).p(UserInfoKS.kvo_scene, B3(r12.d())));
        return;
    L9:
        if (r12.b() != PluginType.PT_RADIO.getValue()) goto L11;
        r1 = R.drawable.icon_scheme_lead_live;
        goto L11
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g == null) goto L5;
        return;
    L5:
        d r0 = this.f;
        if (r0 != null) goto L8;
        return;
    L8:
        J3(r0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable r0 = this.g;
        if (r0 == null) goto L6;
        u.Y(r0);
        this.g = null;
        return;
    }
}
