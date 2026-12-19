package com.yy.im.module.room.inchannel;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.im.b;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InChannelView extends YYLinearLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final YYView a;

    @NotNull
    private final SVGAImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private d f;
    private long g;

    @NotNull
    private String h;

    @NotNull
    private String i;
    private boolean j;

    @Nullable
    private ObjectAnimator k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public InChannelView(@Nullable Context r8) {
        super(r8);
        d r0 = b.f;
        Intrinsics.checkNotNullExpressionValue(r0, "im_in_party");
        this.f = r0;
        this.h = "";
        this.i = "";
        this.j = true;
        View.inflate(r8, R.layout.layout_im_in_channel, this);
        setOrientation(0);
        setGravity(16);
        setElevation(CommonExtensionsKt.d(6).floatValue());
        k.k(this, 0, new AnonymousClass1(this), 1, null);
        View r9 = findViewById(R.id.bg_svga);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.bg_svga)");
        this.a = (YYView) r9;
        View r10 = findViewById(R.id.svga_in_channel);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.svga_in_channel)");
        this.b = (SVGAImageView) r10;
        View r11 = findViewById(R.id.tv_in_cahnnel);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.tv_in_cahnnel)");
        this.c = (YYTextView) r11;
        View r12 = findViewById(R.id.iv_arrow_in_channel);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.iv_arrow_in_channel)");
        RecycleImageView r1 = (RecycleImageView) r12;
        this.d = r1;
        k.W(r1, w0.d(4));
        k.k(r1, 0, new AnonymousClass2(this), 1, null);
    }

    public static final /* synthetic */ void r(InChannelView r0) {
        r0.u();
    }

    public static final /* synthetic */ void s(InChannelView r0) {
        r0.z();
    }

    @SuppressLint({"Recycle"})
    private final void u() {
        float r0 = (a1.f().m() - (w0.d(10.0f) * 2)) - w0.d(29.0f);
        if (e0.i() == false) goto L5;
        ObjectAnimator r1 = g.b(this, "translationX", new float[]{0.0f, -r0});
    L6:
        ObjectAnimator r2 = r1.setDuration(500);
        this.k = r2;
        if (r2 == null) goto L9;
        r2.start();
    L9:
        this.j = false;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "chat_box_float_pack_up"));
        return;
    L5:
        r1 = g.b(this, "translationX", new float[]{0.0f, r0});
        goto L6
    }

    private final void z() {
        if (h.C(this.h) == false) goto L5;
        return;
    L5:
        String r3 = "2";
        EnterParam r0 = EnterParam.of(this.h).Z(13).a0(new EntryInfo(FirstEntType.IM, "2", "3")).V();
        r0.setExtra("follow_uid", String.valueOf(this.g));
        t r1 = (t) ServiceManagerProxy.getService(t.class);
        if (r1 == null) goto L9;
        r1.zd(r0);
    L9:
        if (this.j == false) goto L11;
        r3 = "1";
    L11:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "chat_box_float_click").p("chat_box_float_status", r3).p("opposite_uid", String.valueOf(this.g)).p("room_id", this.h).p("gid", this.i));
    }

    public final void A() {
        if (this.b.m() == false) goto L5;
        return;
    L5:
        DyResLoader.a.m(this.b, this.f, true);
    }

    public final void B() {
        if (this.b.m() == false) goto L5;
        this.b.I();
    L5:
        ObjectAnimator r0 = this.k;
        if (r0 == null) goto L9;
        r0.cancel();
        return;
    }

    public final void C(long r2, @NotNull String r4, boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r6, "pluginId");
        this.g = r2;
        this.h = r4;
        this.i = r6;
        if (r5 == false) goto L5;
        setBackgroundResource(R.drawable.shape_im_in_live);
        this.a.setBackgroundResource(R.drawable.shape_im_live_svga_bg);
        this.b.setImageResource(R.drawable.pre_info_room_status_icon_live);
        d r3 = b.e;
        Intrinsics.checkNotNullExpressionValue(r3, "im_in_live");
        this.f = r3;
        this.c.setTextColor(com.yy.base.utils.i.e("#FFC102"));
        YYTextView r7 = this.c;
        int r8 = R.string.title_i_am_in_live;
    L6:
        r7.setText(x0.k(r8));
        A();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "chat_box_float_show").p("opposite_uid", String.valueOf(this.g)).p("room_id", this.h).p("gid", r6));
        return;
    L5:
        setBackgroundResource(R.drawable.shape_im_in_party);
        this.a.setBackgroundResource(R.drawable.shape_im_party_svga_bg);
        this.b.setImageResource(R.drawable.pre_info_room_status_icon_party);
        d r9 = b.f;
        Intrinsics.checkNotNullExpressionValue(r9, "im_in_party");
        this.f = r9;
        this.c.setTextColor(com.yy.base.utils.i.e("#38B95F"));
        r7 = this.c;
        r8 = R.string.title_i_am_in_party;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
