package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.bean.k1;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.o0;
import com.yy.mediaservice.w0;
import com.yy.weight.BiasPlayerContainer;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LiveChannelSpecialView extends AbsChannelSpecialView {

    @NotNull
    public static final a x = null;

    @NotNull
    private static final kotlin.j<Integer> y = null;

    @NotNull
    private static final kotlin.j<Integer> z = null;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final d p;

    @Nullable
    private com.yy.hiyo.video.base.player.b q;
    private boolean r;

    @NotNull
    private final kotlin.j s;
    private boolean t;
    private boolean u;
    private boolean v;

    @Nullable
    private String w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0) {
            return r0.c();
        }

        public static final /* synthetic */ int b(a r0) {
            return r0.d();
        }

        private final int c() {
            return ((Number) LiveChannelSpecialView.J3().getValue()).intValue();
        }

        private final int d() {
            return ((Number) LiveChannelSpecialView.K3().getValue()).intValue();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ LiveChannelSpecialView a;
        final /* synthetic */ ChannelSpecialItemData b;

        public b(LiveChannelSpecialView r1, ChannelSpecialItemData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveChannelSpecialView.C3(this.a) == true) goto L22;
            LiveChannelSpecialView.N3(this.a, true);
            String r2 = this.b.getSpecialCover();     // Catch: Exception -> L16
            if (Intrinsics.c(LiveChannelSpecialView.B3(this.a), r2) == true) goto L12;
            LiveChannelSpecialView.M3(this.a, r2);     // Catch: Exception -> L16
            com.yy.hiyo.video.base.a r3 = (com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class);     // Catch: Exception -> L16
            String r4 = LiveChannelSpecialView.B3(this.a);     // Catch: Exception -> L16
            if (r4 != null) goto L11;
            r4 = "";
        L11:
            com.yy.hiyo.video.base.player.b r5 = r3.Nr(new VideoPlayerParam(r4, VideoPlayerParam.c.a.b()));     // Catch: Exception -> L16
            LiveChannelSpecialView.O3(this.a, r5);     // Catch: Exception -> L16
        L12:
            LiveChannelSpecialView.v3(this.a).removeAllViews();     // Catch: Exception -> L16
            com.yy.hiyo.video.base.player.b r6 = LiveChannelSpecialView.D3(this.a);     // Catch: Exception -> L16
            if (r6 == null) goto L21;
            YYFrameLayout r7 = LiveChannelSpecialView.v3(this.a);     // Catch: Exception -> L16
            com.yy.hiyo.video.base.player.f r8 = com.yy.hiyo.video.base.player.f.h.a();     // Catch: Exception -> L16
            r8.n(false);     // Catch: Exception -> L16
            r8.l(true);     // Catch: Exception -> L16
            Unit r1 = Unit.a;     // Catch: Exception -> L16
            r6.e(r7, r8, LiveChannelSpecialView.w3(this.a));     // Catch: Exception -> L16
            return;
        L21:
            return;
        L16:
            e = move-exception;
            com.yy.base.logger.m.c("LiveChannelSpecialView", "playAnimVideo error", e, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ LiveChannelSpecialView a;
        final /* synthetic */ ChannelSpecialItemData b;

        public c(LiveChannelSpecialView r1, ChannelSpecialItemData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveChannelSpecialView.C3(this.a) == false) goto L6;
            return;
        L6:
            if (this.b.getSpecialCover() != null) goto L9;
            return;
        L9:
            if (this.b.matchSpecialCoverState(new int[]{1, 2, 3}) == false) goto L12;
            LiveChannelSpecialView.P3(this.a, true);
            return;
        L12:
            if (com.yy.appbase.account.b.n() <= 0) goto L30;
            LiveChannelSpecialView.N3(this.a, true);
            String r0 = this.b.getSpecialCover();     // Catch: Exception -> L21
            if (Intrinsics.c(LiveChannelSpecialView.B3(this.a), r0) == true) goto L18;
            LiveChannelSpecialView.M3(this.a, r0);     // Catch: Exception -> L21
        L18:
            if (r0 == null) goto L27;
            LiveChannelSpecialView.L3(this.a).c(LiveChannelSpecialView.H3(this.a));     // Catch: Exception -> L21
            com.yy.mediaservice.u r1 = LiveChannelSpecialView.L3(this.a);     // Catch: Exception -> L21
            String r3 = this.b.roomId;     // Catch: Exception -> L21
            Intrinsics.checkNotNullExpressionValue(r3, "data.roomId");     // Catch: Exception -> L21
            r1.b(new o0.a(r3).c(From.EXT_LIST_PREVIEW).e(r0).d((int) com.yy.hiyo.voice.base.c.l).a(), LiveChannelSpecialView.z3(this.a));     // Catch: Exception -> L21
            return;
        L27:
            return;
        L21:
            e = move-exception;
            com.yy.base.logger.m.c("LiveChannelSpecialView", "playLiveVideo error", e, new Object[0]);
            return;
        }
    }

    public static final class d extends w0 {
        final /* synthetic */ LiveChannelSpecialView a;

        d(LiveChannelSpecialView r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            StringBuilder r5 = new StringBuilder();
            r5.append("onVideoPlay isValid: ");
            r5.append(r2);
            r5.append(", roomId: ");
            ChannelSpecialItemData r6 = this.a.getMData();
            if (r6 == null) goto L5;
            String r7 = r6.roomId;
        L6:
            r5.append(r7);
            com.yy.base.logger.m.b("LiveChannelSpecialView", r5.toString(), new Object[0]);
            if (LiveChannelSpecialView.C3(this.a) == false) goto L20;
            ChannelSpecialItemData r8 = this.a.getMData();
            if (r8 != null) goto L11;
        L13:
            boolean r9 = false;
        L14:
            if (r9 == false) goto L21;
            ChannelSpecialItemData r10 = this.a.getMData();
            if (r10 == null) goto L18;
            r10.setSpecialCoverStateIf(1, new int[]{0});
        L18:
            LiveChannelSpecialView.P3(this.a, false);
            return;
        L21:
            return;
        L11:
            if (r8.isSpecialCoverTarget() != true) goto L13;
            r9 = true;
            goto L14
        L20:
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            if (LiveChannelSpecialView.C3(this.a) == false) goto L13;
            ChannelSpecialItemData r6 = this.a.getMData();
            boolean r0 = true;
            if (r6 != null) goto L7;
        L9:
            r0 = false;
        L10:
            if (r0 == false) goto L14;
            LiveChannelSpecialView.z3(this.a).gc(r4, r5);
            return;
        L14:
            return;
        L7:
            if (r6.isSpecialCoverTarget() != true) goto L9;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlayerErrorReason r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "reason");
            StringBuilder r5 = new StringBuilder();
            r5.append("onWatchFailCallback roomId: ");
            ChannelSpecialItemData r0 = this.a.getMData();
            if (r0 == null) goto L5;
            String r1 = r0.roomId;
        L6:
            r5.append(r1);
            r5.append(", reason: ");
            r5.append(r4.name());
            com.yy.base.logger.m.d("LiveChannelSpecialView", r5.toString(), new Object[0]);
            if (LiveChannelSpecialView.C3(this.a) == false) goto L21;
            ChannelSpecialItemData r6 = this.a.getMData();
            boolean r2 = true;
            if (r6 != null) goto L11;
        L13:
            r2 = false;
        L14:
            if (r2 == false) goto L22;
            ChannelSpecialItemData r7 = this.a.getMData();
            if (r7 == null) goto L23;
            LiveChannelSpecialView.R3(this.a, r7);
            r7.setSpecialCoverStateIf(3, new int[0]);
            ChannelSpecialDataCenter r8 = r7.getDataCenter();
            if (r8 == null) goto L24;
            String r9 = r7.roomId;
            Intrinsics.checkNotNullExpressionValue(r9, "it.roomId");
            r8.O(r9);
            return;
        L24:
            return;
        L23:
            return;
        L22:
            return;
        L11:
            if (r6.isSpecialCoverTarget() != true) goto L13;
        L21:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ LiveChannelSpecialView a;
        final /* synthetic */ ChannelSpecialItemData b;

        public e(LiveChannelSpecialView r1, ChannelSpecialItemData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveChannelSpecialView.C3(this.a) == false) goto L19;
            LiveChannelSpecialView.N3(this.a, false);
            LiveChannelSpecialView.M3(this.a, null);
            com.yy.hiyo.video.base.player.b r0 = LiveChannelSpecialView.D3(this.a);     // Catch: Exception -> L13
            if (r0 == null) goto L9;
            r0.a();     // Catch: Exception -> L13
        L9:
            com.yy.hiyo.video.base.player.b r1 = LiveChannelSpecialView.D3(this.a);     // Catch: Exception -> L13
            if (r1 == null) goto L15;
            r1.destroy();     // Catch: Exception -> L13
        L15:
            LiveChannelSpecialView.v3(this.a).removeAllViews();
            return;
        L13:
            e = move-exception;
            com.yy.base.logger.m.c("LiveChannelSpecialView", "stopAnimVideo error", e, new Object[0]);
            goto L15
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ LiveChannelSpecialView a;
        final /* synthetic */ ChannelSpecialItemData b;

        public f(LiveChannelSpecialView r1, ChannelSpecialItemData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveChannelSpecialView.C3(this.a) == false) goto L14;
            LiveChannelSpecialView.N3(this.a, false);
            LiveChannelSpecialView.M3(this.a, null);
            LiveChannelSpecialView.L3(this.a).c(null);     // Catch: Exception -> L8
            LiveChannelSpecialView.L3(this.a).stop();     // Catch: Exception -> L8
        L10:
            LiveChannelSpecialView.z3(this.a).removeAllViews();
            this.b.setSpecialCoverStateIf(0, new int[]{1});
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.c("LiveChannelSpecialView", "stopLiveVideo error", e, new Object[0]);
            goto L10
        }
    }

    static {
        x = new a(null);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        y = kotlin.k.a(r0, LiveChannelSpecialView$Companion$sRightBoundary$2.INSTANCE);
        z = kotlin.k.a(r0, LiveChannelSpecialView$Companion$sBottomBoundary$2.INSTANCE);
    }

    public LiveChannelSpecialView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, null, 0, 6, null);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.f = kotlin.k.a(r0, new LiveChannelSpecialView$mLiveContainer$2(this));
        this.g = kotlin.k.a(r0, new LiveChannelSpecialView$mAnimContainer$2(this));
        this.h = kotlin.k.a(r0, new LiveChannelSpecialView$mBgLayout$2(this));
        this.i = kotlin.k.a(r0, new LiveChannelSpecialView$mIvBg$2(this));
        this.j = kotlin.k.a(r0, new LiveChannelSpecialView$mTvName$2(this));
        this.k = kotlin.k.a(r0, new LiveChannelSpecialView$mTvOnline$2(this));
        this.l = kotlin.k.a(r0, new LiveChannelSpecialView$mTvTag$2(this));
        this.m = kotlin.k.a(r0, new LiveChannelSpecialView$mSizeBoundary$2(this));
        this.n = kotlin.k.a(r0, new LiveChannelSpecialView$mAnimVideoCallBack$2(this));
        this.o = kotlin.k.b(LiveChannelSpecialView$streamPreviewer$2.INSTANCE);
        this.p = new d(this);
        this.s = kotlin.k.a(r0, LiveChannelSpecialView$mBgRect$2.INSTANCE);
        this.t = true;
        this.u = true;
        View.inflate(r8, R.layout.layout_home_live_item_special, this);
    }

    public static final /* synthetic */ String B3(LiveChannelSpecialView r0) {
        return r0.w;
    }

    public static final /* synthetic */ boolean C3(LiveChannelSpecialView r0) {
        return r0.v;
    }

    public static final /* synthetic */ com.yy.hiyo.video.base.player.b D3(LiveChannelSpecialView r0) {
        return r0.q;
    }

    public static final /* synthetic */ d H3(LiveChannelSpecialView r0) {
        return r0.p;
    }

    public static final /* synthetic */ kotlin.j J3() {
        return z;
    }

    public static final /* synthetic */ kotlin.j K3() {
        return y;
    }

    public static final /* synthetic */ com.yy.mediaservice.u L3(LiveChannelSpecialView r0) {
        return r0.getStreamPreviewer();
    }

    public static final /* synthetic */ void M3(LiveChannelSpecialView r0, String r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void N3(LiveChannelSpecialView r0, boolean r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void O3(LiveChannelSpecialView r0, com.yy.hiyo.video.base.player.b r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void P3(LiveChannelSpecialView r0, boolean r1) {
        r0.i4(r1);
    }

    public static final /* synthetic */ void Q3(LiveChannelSpecialView r0, ChannelSpecialItemData r1) {
        r0.j4(r1);
    }

    public static final /* synthetic */ void R3(LiveChannelSpecialView r0, ChannelSpecialItemData r1) {
        r0.l4(r1);
    }

    private final boolean V3() {
        if (ChannelSpecialDataCenter.j.u() == true) goto L5;
    L7:
        boolean r0 = false;
    L9:
        if (this.t == r0) goto L12;
        this.t = r0;
        return true;
    L12:
        return false;
    L5:
        if (this.u == false) goto L7;
        r0 = W3();
        goto L9
    }

    private final boolean W3() {
        boolean r0 = getMBgLayout().getGlobalVisibleRect(getMBgRect());
        if (r0 == true) goto L5;
        return r0;
    L5:
        if (getMBgRect().left > 0) goto L7;
    L21:
        return false;
    L7:
        if (getMBgRect().right <= 0) goto L21;
        if (getMBgRect().top <= 0) goto L21;
        if (getMBgRect().bottom <= 0) goto L21;
        int r1 = getMBgRect().right;
        a r2 = x;
        if (r1 > a.b(r2)) goto L21;
        if ((getMBgRect().right - getMBgRect().left) < getMSizeBoundary().getFirst().intValue()) goto L21;
        if (getMBgRect().bottom > a.a(r2)) goto L21;
        if ((getMBgRect().bottom - getMBgRect().top) < getMSizeBoundary().getSecond().intValue()) goto L21;
        return true;
    }

    private final void Y3(ChannelSpecialItemData r9) {
        String r0 = r9.tagId;
        int r1 = 0;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L20;
        String r3 = r9.getTagContent();
        if (r3 != null) goto L14;
    L17:
        boolean r4 = true;
    L18:
        if (r4 == false) goto L20;
    L19:
        getMTvTag().setText("");
        com.yy.weight.extensions.k.E(getMTvTag());
    L51:
        getMTvName().setText(r9.name);
        com.yy.weight.extensions.k.H(getMTvOnline());
        getMTvOnline().setText(String.valueOf(r9.playNum));
        androidx.constraintlayout.widget.b r5 = new androidx.constraintlayout.widget.b();
        r5.l(this);
        Pair<Integer, Integer> r6 = s3(true, r9);
        r5.r(getMBgLayout().getId(), r6.getFirst().intValue());
        r5.q(getMBgLayout().getId(), r6.getSecond().intValue());
        com.yy.base.imageloader.g.R(getMIvBg(), r9.avatar + x1.v(r6.getFirst().intValue(), r6.getSecond().intValue(), true), R.drawable.ic_default_live_cover);
        if (t3(r9) == false) goto L54;
        r5.j(getMTvOnline().getId(), 4);
        r5.j(getMTvName().getId(), 3);
        r5.n(getMTvOnline().getId(), 3, getMBgLayout().getId(), 3);
        r5.n(getMTvOnline().getId(), 7, getMBgLayout().getId(), 7);
        r5.n(getMTvName().getId(), 6, getMBgLayout().getId(), 6);
        r5.n(getMTvName().getId(), 7, getMBgLayout().getId(), 7);
        r5.n(getMTvName().getId(), 4, getMBgLayout().getId(), 4);
        getMTvName().setTextColor(x0.b(R.color.white));
        getMTvName().setPadding(getMTvName().getPaddingStart(), getMTvName().getPaddingTop(), getMTvName().getPaddingEnd(), com.yy.base.utils.w0.d(8.0f));
        TextView r10 = getMTvName();
        r1 = R.drawable.bg_home_live_bottom_shadow;
    L55:
        r10.setBackgroundResource(r1);
        r5.d(this);
        i4(true);
        return;
    L54:
        r5.j(getMTvOnline().getId(), 3);
        r5.j(getMTvName().getId(), 4);
        r5.n(getMTvOnline().getId(), 4, getMBgLayout().getId(), 4);
        r5.n(getMTvOnline().getId(), 7, getMBgLayout().getId(), 7);
        r5.n(getMTvName().getId(), 6, getMBgLayout().getId(), 6);
        r5.n(getMTvName().getId(), 7, getMBgLayout().getId(), 7);
        r5.n(getMTvName().getId(), 3, getMBgLayout().getId(), 4);
        getMTvName().setTextColor(x0.b(R.color.black_333333));
        getMTvName().setPadding(getMTvName().getPaddingStart(), getMTvName().getPaddingTop(), getMTvName().getPaddingEnd(), 0);
        r10 = getMTvName();
        goto L55
    L14:
        if (r3.length() == 0) goto L17;
        r4 = false;
    L20:
        String r7 = r9.tagId;
        if (r7 != null) goto L23;
    L26:
        boolean r8 = true;
    L27:
        String r11 = null;
        if (r8 == true) goto L34;
        ChannelLabelBox r12 = ChannelLabelBox.a;
        String r13 = r9.tagId;
        Intrinsics.checkNotNullExpressionValue(r13, "data.tagId");
        k1 r14 = r12.i(Long.parseLong(r13));
        if (r14 == null) goto L34;
        Map<String, String> r15 = r14.e();
        if (r15 == null) goto L34;
        r11 = r15.get(SystemUtils.f());
    L34:
        if (r11 != null) goto L36;
    L39:
        boolean r16 = true;
    L40:
        if (r16 == false) goto L42;
        r11 = r9.getTagContent();
    L42:
        if (r11 != null) goto L44;
    L47:
        boolean r17 = true;
    L48:
        if (r17 == true) goto L19;
        com.yy.weight.extensions.k.Y(getMTvTag());
        getMTvTag().setText(r11);
        goto L51
    L44:
        if (r11.length() == 0) goto L47;
        r17 = false;
        goto L48
    L36:
        if (r11.length() == 0) goto L39;
        r16 = false;
        goto L40
    L23:
        if (r7.length() == 0) goto L26;
        r8 = false;
        goto L27
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    private final void a4(ChannelSpecialItemData r1) {
        ChannelSpecialDataCenter.j.g(this);
    }

    private final void c4(ChannelSpecialItemData r4) {
        boolean r0 = S3();
        int r1 = r4.getSpecialCoverType();
        if (r1 != 1) goto L5;
        if (r0 == true) goto L16;
    L22:
        l4(r4);
        return;
    L16:
        if (r4.isSpecialCoverTarget() == false) goto L22;
        if (ChannelSpecialDataCenter.j.q() == true) goto L22;
        if (com.yy.base.g.t == false) goto L22;
        e4(r4);
        return;
    L5:
        if (r1 != 2) goto L27;
        if (r0 == true) goto L9;
    L13:
        j4(r4);
        return;
    L9:
        if (r4.isSpecialCoverTarget() == false) goto L13;
        if (com.yy.base.g.t == false) goto L13;
        d4(r4);
        return;
    }

    private final void d4(ChannelSpecialItemData r4) {
        if (com.yy.base.g.q == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new b(this, r4), 0);
    }

    private final void e4(ChannelSpecialItemData r4) {
        if (com.yy.base.g.q == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new c(this, r4), 0);
    }

    private static final void f4(LiveChannelSpecialView r4, View.OnClickListener r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ChannelSpecialItemData r7 = r4.getMData();
        if (r7 == null) goto L20;
        ChannelSpecialDataCenter.a r0 = ChannelSpecialDataCenter.j;
        String r1 = r7.roomId;
        Intrinsics.checkNotNullExpressionValue(r1, "data.roomId");
        r0.t(r1, 2, new int[]{1, 0});
        ChannelSpecialDataCenter r2 = r7.getDataCenter();
        String r3 = null;
        if (r2 == null) goto L7;
        LiveChannelSpecialView r8 = r2.I();
    L8:
        ChannelSpecialDataCenter r9 = r7.getDataCenter();
        if (r9 == null) goto L11;
        r3 = r9.H();
    L11:
        if (r3 != null) goto L13;
    L16:
        boolean r10 = true;
    L17:
        if (r10 == true) goto L20;
        if (r8 == null) goto L20;
        r8.T3();
        goto L20
    L13:
        if (r3.length() == 0) goto L16;
        r10 = false;
        goto L17
    L7:
        r8 = null;
    L20:
        if (r5 == null) goto L23;
        r5.onClick(r6);
        return;
    }

    private final YYFrameLayout getMAnimContainer() {
        Object r0 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mAnimContainer>(...)");
        return (YYFrameLayout) r0;
    }

    private final com.yy.hiyo.video.base.player.a getMAnimVideoCallBack() {
        return (com.yy.hiyo.video.base.player.a) this.n.getValue();
    }

    private final CardView getMBgLayout() {
        Object r0 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mBgLayout>(...)");
        return (CardView) r0;
    }

    private final Rect getMBgRect() {
        return (Rect) this.s.getValue();
    }

    private final RecycleImageView getMIvBg() {
        Object r0 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mIvBg>(...)");
        return (RecycleImageView) r0;
    }

    private final BiasPlayerContainer getMLiveContainer() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mLiveContainer>(...)");
        return (BiasPlayerContainer) r0;
    }

    private final Pair<Integer, Integer> getMSizeBoundary() {
        return (Pair) this.m.getValue();
    }

    private final TextView getMTvName() {
        Object r0 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTvName>(...)");
        return (TextView) r0;
    }

    private final TextView getMTvOnline() {
        Object r0 = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTvOnline>(...)");
        return (TextView) r0;
    }

    private final TextView getMTvTag() {
        Object r0 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTvTag>(...)");
        return (TextView) r0;
    }

    private final com.yy.mediaservice.u getStreamPreviewer() {
        return (com.yy.mediaservice.u) this.o.getValue();
    }

    private final void i4(boolean r3) {
        ChannelSpecialItemData r0 = getMData();
        if (r0 == null) goto L28;
        boolean r1 = true;
        if (r3 == false) goto L17;
        com.yy.weight.extensions.k.J(getMLiveContainer());
        com.yy.weight.extensions.k.J(getMAnimContainer());
        com.yy.weight.extensions.k.Y(getMTvOnline());
        CharSequence r4 = getMTvTag().getText();
        if (r4 != null) goto L9;
    L12:
        TextView r5 = getMTvTag();
        if (r1 == false) goto L15;
        com.yy.weight.extensions.k.E(r5);
    L26:
        com.yy.weight.extensions.k.Y(getMTvName());
        return;
    L15:
        com.yy.weight.extensions.k.Y(r5);
        goto L26
    L9:
        if (r4.length() == 0) goto L12;
        r1 = false;
        goto L12
    L17:
        if (r0.getSpecialCoverType() != 1) goto L21;
        YYFrameLayout r6 = getMLiveContainer();
    L19:
        com.yy.weight.extensions.k.Y(r6);
    L23:
        com.yy.weight.extensions.k.E(getMTvOnline());
        com.yy.weight.extensions.k.E(getMTvTag());
        if (t3(r0) == false) goto L26;
        com.yy.weight.extensions.k.E(getMTvName());
        return;
    L21:
        if (r0.getSpecialCoverType() != 2) goto L23;
        r6 = getMAnimContainer();
        goto L19
    }

    private final void j4(ChannelSpecialItemData r4) {
        if (com.yy.base.g.q == true) goto L5;
        return;
    L5:
        i4(true);
        com.yy.base.taskexecutor.u.X(new e(this, r4), 0);
    }

    private final void l4(ChannelSpecialItemData r4) {
        if (com.yy.base.g.q == true) goto L5;
        return;
    L5:
        i4(true);
        com.yy.base.taskexecutor.u.X(new f(this, r4), 0);
    }

    public static /* synthetic */ void u3(LiveChannelSpecialView r0, View.OnClickListener r1, View r2) {
        f4(r0, r1, r2);
    }

    public static final /* synthetic */ YYFrameLayout v3(LiveChannelSpecialView r0) {
        return r0.getMAnimContainer();
    }

    public static final /* synthetic */ com.yy.hiyo.video.base.player.a w3(LiveChannelSpecialView r0) {
        return r0.getMAnimVideoCallBack();
    }

    public static final /* synthetic */ CardView y3(LiveChannelSpecialView r0) {
        return r0.getMBgLayout();
    }

    public static final /* synthetic */ BiasPlayerContainer z3(LiveChannelSpecialView r0) {
        return r0.getMLiveContainer();
    }

    public final boolean S3() {
        V3();
        if (this.r == false) goto L5;
    L7:
        return false;
    L5:
        if (this.t == false) goto L7;
        return true;
    }

    public final void T3() {
        ChannelSpecialItemData r0 = getMData();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getSpecialCoverType() != 1) goto L8;
        l4(r0);
        return;
    L8:
        if (r0.getSpecialCoverType() != 2) goto L13;
        j4(r0);
        return;
    }

    public final void X3() {
        ChannelSpecialItemData r0 = getMData();
        if (r0 == null) goto L6;
        c4(r0);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.AbsChannelSpecialView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getMData() != null) goto L6;
        return;
    L6:
        if (this.r == false) goto L9;
        this.r = false;
        this.u = true;
        X3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ChannelSpecialItemData r0 = getMData();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.r == true) goto L11;
        this.r = true;
        this.u = false;
        T3();
        ChannelSpecialDataCenter r1 = r0.getDataCenter();
        if (r1 == null) goto L12;
        String r2 = r0.roomId;
        Intrinsics.checkNotNullExpressionValue(r2, "data.roomId");
        r1.O(r2);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.AbsChannelSpecialView
    public void r3(@NotNull ChannelSpecialItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.r3(r2);
        Y3(r2);
        a4(r2);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable final View.OnClickListener r2) {
        super.setOnClickListener(new k(this, r2));
    }
}
