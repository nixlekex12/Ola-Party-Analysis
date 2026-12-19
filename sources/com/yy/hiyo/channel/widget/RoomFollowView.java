package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.follow.room.RoomFollowData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.follow.EFollowPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomFollowView extends YYConstraintLayout {

    @NotNull
    public static final a r = null;

    @Nullable
    private RoomFollowData d;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private b g;
    private int h;
    private Drawable i;
    private Drawable j;
    private int k;
    private int l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;
    private long o;

    @Nullable
    private Drawable p;

    @Nullable
    private Drawable q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(int r1);
    }

    static {
        r = new a(null);
    }

    public RoomFollowView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attributes");
        super(r3, r4);
        this.f = k.b(new RoomFollowView$kvoBinder$2(this));
        this.i = x0.e(R.drawable.shape_ffc102_14);
        this.j = x0.e(R.drawable.shape_following_14_bg);
        this.k = -1;
        this.l = -1;
        this.m = k.b(new RoomFollowView$followTv$2(this));
        this.n = k.b(new RoomFollowView$mIvFollow$2(this));
        View.inflate(r3, R.layout.layout_room_follow_view, this);
        TypedArray r5 = getResources().obtainAttributes(r4, new int[]{R.attr.follow_img, R.attr.follow_text_paddingEnd, R.attr.follow_text_paddingStart, R.attr.follow_text_size, R.attr.following_img, R.attr.rfv_ui_style, R.attr.status_followed_background, R.attr.status_followed_text_color, R.attr.status_unfollow_background, R.attr.status_unfollow_text_color});
        if (r5.hasValue(5) == false) goto L5;
        this.h = r5.getInt(5, 0);
    L5:
        int r6 = this.h;
        if (r6 != 0) goto L8;
        Intrinsics.checkNotNullExpressionValue(r5, "typedArray");
        w3(r5);
    L12:
        r5.recycle();
        setOnClickListener(new j(this));
        return;
    L8:
        if (r6 != 1) goto L12;
        Intrinsics.checkNotNullExpressionValue(r5, "typedArray");
        y3(r5);
        goto L12
    }

    private final YYTextView getFollowTv() {
        return (YYTextView) this.m.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    private final YYImageView getMIvFollow() {
        return (YYImageView) this.n.getValue();
    }

    public static /* synthetic */ void r3(RoomFollowView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(RoomFollowView r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r7 = false;
        if ((System.currentTimeMillis() - r5.o) >= 1000) goto L5;
        m.l("RoomFollowView", "error setOnClickListener lastClickMillis " + r5.o, new Object[0]);
    L5:
        r5.o = System.currentTimeMillis();
        b r0 = r5.g;
        if (r0 == null) goto L12;
        RoomFollowData r1 = r5.d;
        if (r1 == null) goto L10;
        int r2 = r1.getFollowStatus();
    L11:
        r0.a(r2);
        goto L12
    L10:
        r2 = 0;
    L12:
        RoomFollowData r3 = r5.d;
        if (r3 != null) goto L15;
    L17:
        if (r7 == false) goto L24;
        com.hgrouter.service.b r8 = ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class);
        Intrinsics.checkNotNullExpressionValue(r8, "getService(IRoomFollowService::class.java)");
        com.yy.hiyo.channel.follow.room.a r9 = (com.yy.hiyo.channel.follow.room.a) r8;
        RoomFollowData r10 = r5.d;
        if (r10 == null) goto L22;
        String r11 = r10.getCid();
        if (r11 == null) goto L22;
    L23:
        com.yy.hiyo.channel.follow.room.a.C1391a.d(r9, r11, null, 2, null);
        return;
    L22:
        r11 = "";
        goto L23
    L24:
        r5.v3();
        return;
    L15:
        if (r3.getFollowStatus() != 1) goto L17;
        r7 = true;
        goto L17
    }

    public static /* synthetic */ void u3(RoomFollowView r0, String r1, boolean r2, b r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        r0.t3(r1, r2, r3);
    }

    private final void v3() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IRoomFollowService::class.java)");
        com.yy.hiyo.channel.follow.room.a r2 = (com.yy.hiyo.channel.follow.room.a) r0;
        RoomFollowData r1 = this.d;
        if (r1 == null) goto L6;
        String r3 = r1.getCid();
        if (r3 == null) goto L6;
    L7:
        com.yy.hiyo.channel.follow.room.a.C1391a.a(r2, r3, EFollowPath.PATH_SHOW_CAROUSEL, null, 4, null);
        return;
    L6:
        r3 = "";
        goto L7
    }

    private final void w3(TypedArray r6) {
        if (r6.hasValue(3) == false) goto L6;
        getFollowTv().setTextSize(0, r6.getDimensionPixelSize(3, 14));
    L6:
        if (r6.hasValue(8) == false) goto L9;
        this.i = r6.getDrawable(8);
    L9:
        if (r6.hasValue(6) == false) goto L11;
        this.j = r6.getDrawable(6);
    L11:
        this.l = r6.getColor(9, -1);
        this.k = r6.getColor(7, -1);
        if (r6.hasValue(1) == false) goto L14;
        int r0 = r6.getDimensionPixelSize(1, 10);
    L16:
        if (r6.hasValue(2) == false) goto L18;
        int r7 = r6.getDimensionPixelSize(2, 10);
    L19:
        getFollowTv().setPadding(r7, 0, r0, 0);
        YYTextView r8 = getFollowTv();
        Intrinsics.checkNotNullExpressionValue(r8, "followTv");
        com.yy.weight.extensions.k.Y(r8);
        YYImageView r9 = getMIvFollow();
        Intrinsics.checkNotNullExpressionValue(r9, "mIvFollow");
        com.yy.weight.extensions.k.E(r9);
        return;
    L18:
        r7 = com.yy.appbase.f.a;
        goto L19
    L14:
        r0 = com.yy.appbase.f.a;
        goto L16
    }

    private final void y3(TypedArray r7) {
        if (r7.hasValue(0) == false) goto L6;
        this.p = r7.getDrawable(0);
    L6:
        if (r7.hasValue(4) == false) goto L8;
        this.q = r7.getDrawable(4);
    L8:
        StringBuilder r8 = new StringBuilder();
        r8.append("w=");
        Drawable r2 = this.p;
        Integer r3 = null;
        if (r2 == null) goto L11;
        Integer r4 = Integer.valueOf(r2.getIntrinsicWidth());
    L12:
        r8.append(r4);
        r8.append(", h=");
        Drawable r5 = this.p;
        if (r5 == null) goto L15;
        Integer r6 = Integer.valueOf(r5.getIntrinsicHeight());
    L16:
        r8.append(r6);
        m.b("RoomFollowView", r8.toString(), new Object[0]);
        StringBuilder r9 = new StringBuilder();
        r9.append("w=");
        Drawable r1 = this.q;
        if (r1 == null) goto L19;
        Integer r10 = Integer.valueOf(r1.getIntrinsicWidth());
    L20:
        r9.append(r10);
        r9.append(", h=");
        Drawable r11 = this.q;
        if (r11 == null) goto L23;
        r3 = Integer.valueOf(r11.getIntrinsicHeight());
    L23:
        r9.append(r3);
        m.b("RoomFollowView", r9.toString(), new Object[0]);
        YYTextView r12 = getFollowTv();
        Intrinsics.checkNotNullExpressionValue(r12, "followTv");
        com.yy.weight.extensions.k.E(r12);
        YYImageView r13 = getMIvFollow();
        Intrinsics.checkNotNullExpressionValue(r13, "mIvFollow");
        com.yy.weight.extensions.k.Y(r13);
        return;
    L19:
        r10 = null;
        goto L20
    L15:
        r6 = null;
        goto L16
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "isFollowedRoom", sourceClass = RoomFollowData.class)
    public final void onFollowStateChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoSource");
        Integer r5 = (Integer) r4.o();
        if (r5 == null) goto L19;
        m.l("RoomFollowView", "onFollowStateChange " + r5.intValue(), new Object[0]);
        int r0 = this.h;
        if (r0 == 0) goto L14;
        if (r0 == 1) goto L9;
        return;
    L9:
        if (r5.intValue() != 1) goto L11;
        YYImageView r6 = getMIvFollow();
        Drawable r1 = this.q;
    L12:
        r6.setImageDrawable(r1);
        return;
    L11:
        r6 = getMIvFollow();
        r1 = this.p;
        goto L12
    L14:
        if (r5.intValue() != 1) goto L16;
        getFollowTv().setTextColor(this.k);
        getFollowTv().setText(x0.k(R.string.string_following));
        YYTextView r7 = getFollowTv();
        Drawable r2 = this.j;
    L17:
        r7.setBackground(r2);
        return;
    L16:
        getFollowTv().setTextColor(this.l);
        getFollowTv().setText(x0.k(R.string.string_follow));
        r7 = getFollowTv();
        r2 = this.i;
        goto L17
    }

    public final void t3(@NotNull String r3, boolean r4, @Nullable b r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.g = r5;
        RoomFollowData r6 = ((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class)).d7(r3);
        this.d = r6;
        if (r4 == false) goto L11;
        boolean r7 = false;
        if (r6 != null) goto L7;
    L9:
        if (r7 == false) goto L11;
        com.yy.hiyo.channel.follow.room.a.C1391a.b((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class), r3, null, 2, null);
        goto L11
    L7:
        if (r6.getFollowStatus() != 0) goto L9;
        r7 = true;
    L11:
        getKvoBinder().d(this.d);
    }

    public final void z3() {
        getFollowTv().setTypeface(Typeface.DEFAULT_BOLD);
    }
}
