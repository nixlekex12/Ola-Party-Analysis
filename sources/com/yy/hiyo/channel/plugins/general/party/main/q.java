package com.yy.hiyo.channel.plugins.general.party.main;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.animator.RippleBackGround;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.PartyStatus;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class q extends RecyclerView.Adapter<RecyclerView.a0> {

    @NotNull
    public static final d m = null;
    private static final int n = 0;

    @NotNull
    private static final String o = null;

    @NotNull
    private final Context i;

    @NotNull
    private final List<f1> j;

    @Nullable
    private k k;
    private boolean l;

    public static class a extends RecyclerView.a0 {

        @NotNull
        private final RoundConerImageView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final CircleImageView g;

        @NotNull
        public final CircleImageView s() {
            return this.g;
        }

        @NotNull
        public final RoundConerImageView t() {
            return this.b;
        }

        @NotNull
        public final YYTextView u() {
            return this.f;
        }

        @NotNull
        public final YYTextView v() {
            return this.c;
        }

        @NotNull
        public final YYTextView w() {
            return this.d;
        }
    }

    public static final class b extends a {

        @NotNull
        private RippleBackGround h;

        @NotNull
        private YYSvgaImageView i;

        @NotNull
        public final RippleBackGround x() {
            return this.h;
        }

        @NotNull
        public final YYSvgaImageView y() {
            return this.i;
        }
    }

    public static final class c extends RecyclerView.a0 {

        @NotNull
        private final CircleImageView b;

        @NotNull
        private final YYImageView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final RecycleImageView g;

        @NotNull
        private final View h;

        @NotNull
        private final YYTextView i;

        @NotNull
        private final YYTextView j;

        @NotNull
        private final YYTextView k;

        @NotNull
        private final YYImageView l;

        public c(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_avatar)");
            this.b = (CircleImageView) r0;
            View r1 = r3.findViewById(R.id.iv_gender);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.iv_gender)");
            this.c = (YYImageView) r1;
            View r2 = r3.findViewById(R.id.tv_game_status);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_game_status)");
            this.d = (YYTextView) r2;
            View r4 = r3.findViewById(R.id.tv_mode);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_mode)");
            this.f = (YYTextView) r4;
            View r5 = r3.findViewById(R.id.iv_mode);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.iv_mode)");
            this.g = (RecycleImageView) r5;
            View r6 = r3.findViewById(R.id.mode_layout);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.mode_layout)");
            this.h = r6;
            View r7 = r3.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_title)");
            this.i = (YYTextView) r7;
            View r8 = r3.findViewById(R.id.tv_convene);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_convene)");
            this.j = (YYTextView) r8;
            View r9 = r3.findViewById(R.id.tv_member_count);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_member_count)");
            this.k = (YYTextView) r9;
            View r10 = r3.findViewById(R.id.iv_front);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.iv_front)");
            this.l = (YYImageView) r10;
        }

        @NotNull
        public final YYTextView A() {
            return this.f;
        }

        @NotNull
        public final YYTextView getTvTitle() {
            return this.i;
        }

        @NotNull
        public final CircleImageView s() {
            return this.b;
        }

        @NotNull
        public final YYImageView t() {
            return this.l;
        }

        @NotNull
        public final YYImageView u() {
            return this.c;
        }

        @NotNull
        public final RecycleImageView v() {
            return this.g;
        }

        @NotNull
        public final View w() {
            return this.h;
        }

        @NotNull
        public final YYTextView x() {
            return this.j;
        }

        @NotNull
        public final YYTextView y() {
            return this.d;
        }

        @NotNull
        public final YYTextView z() {
            return this.k;
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class e extends RecyclerView.a0 {
        public e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }
    }

    public static final class f extends RecyclerView.a0 {

        @NotNull
        private final YYLinearLayout b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        public f(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.createLayout);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.createLayout)");
            this.b = (YYLinearLayout) r0;
            View r1 = r3.findViewById(R.id.emptyTitleTv);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.emptyTitleTv)");
            YYTextView r2 = (YYTextView) r1;
            this.c = r2;
            View r4 = r3.findViewById(R.id.emptyContentTv);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.emptyContentTv)");
            this.d = (YYTextView) r4;
            com.yy.weight.extensions.k.I(r2);
        }

        @NotNull
        public final YYLinearLayout s() {
            return this.b;
        }

        @NotNull
        public final YYTextView t() {
            return this.d;
        }
    }

    public static final class g extends a {

        @NotNull
        private YYSvgaImageView h;

        @NotNull
        public final YYSvgaImageView x() {
            return this.h;
        }
    }

    public static final class h extends a {

        @NotNull
        private YYSvgaImageView h;

        @NotNull
        private RecycleImageView i;

        @NotNull
        public final RecycleImageView x() {
            return this.i;
        }

        @NotNull
        public final YYSvgaImageView y() {
            return this.h;
        }
    }

    public static final class i extends RecyclerView.Adapter<Object> {
    }

    public static final class j extends a {

        @NotNull
        private final YYImageView h;

        @NotNull
        private final RecycleImageView i;

        @NotNull
        private final RecycleImageView j;

        @NotNull
        private final RecycleImageView k;

        @Nullable
        private ObjectAnimator l;

        @Nullable
        private ObjectAnimator m;
        private boolean n;

        @NotNull
        public final RecycleImageView A() {
            return this.k;
        }

        @NotNull
        public final YYImageView B() {
            return this.h;
        }

        @NotNull
        public final i C() {
            return null;
        }

        @NotNull
        public final RecycleImageView D() {
            return this.i;
        }

        public final boolean E() {
            return this.n;
        }

        public final void F(@Nullable ObjectAnimator r1) {
            this.m = r1;
        }

        public final void G(@Nullable ObjectAnimator r1) {
            this.l = r1;
        }

        public final void H(boolean r1) {
            this.n = r1;
        }

        @Nullable
        public final ObjectAnimator x() {
            return this.m;
        }

        @Nullable
        public final ObjectAnimator y() {
            return this.l;
        }

        @NotNull
        public final RecycleImageView z() {
            return this.j;
        }
    }

    public interface k {
        void K();

        void a(@NotNull f1 r1);

        void b(@NotNull f1 r1);
    }

    public static final class l extends a {

        @NotNull
        private RippleBackGround h;

        @NotNull
        private YYSvgaImageView i;

        @NotNull
        public final RippleBackGround x() {
            return this.h;
        }

        @NotNull
        public final YYSvgaImageView y() {
            return this.i;
        }
    }

    public static final class m extends a {

        @NotNull
        private YYSvgaImageView h;

        @NotNull
        private RecycleImageView i;

        @NotNull
        public final RecycleImageView x() {
            return this.i;
        }

        @NotNull
        public final YYSvgaImageView y() {
            return this.h;
        }
    }

    public static final class n implements com.opensource.svgaplayer.e {
        n() {
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class o implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;

        o(SVGADynamicEntity r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.a.n(r3, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class p implements com.yy.appbase.callback.b<List<? extends String>> {
        final /* synthetic */ RecyclerView.a0 a;

        p(RecyclerView.a0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<String> r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (ViewExtensionsKt.g(this.a.itemView) == false) goto L5;
            return;
        L5:
            String r10 = "";
            if (r8 == null) goto L17;
            Iterator<T> r11 = r8.iterator();
            String r0 = "";
        L9:
            if (r11.hasNext() == false) goto L15;
            String r1 = (String) r11.next();
            if (TextUtils.isEmpty(r1) == false) goto L13;
            String r2 = "";
        L14:
            r0 = r0 + (r2 + r1);
            goto L9
        L13:
            r2 = "/";
            goto L14
        L15:
            r10 = r0;
        L17:
            if (TextUtils.isEmpty(r10) == false) goto L19;
            return;
        L19:
            if (r10.charAt(0) != '/') goto L21;
            String r3 = kotlin.text.h.L(r10, "/", "", false, 4, null);
        L23:
            if (TextUtils.isEmpty(r3) == true) goto L30;
            ((c) this.a).x().setText(x0.l(R.string.tip_team_up_convene_prefix, new Object[]{r10}));
            com.yy.weight.extensions.k.Y(((c) this.a).x());
            return;
        L30:
            return;
        L21:
            r3 = r10;
            goto L23
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.party.main.q$q, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1582q implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ f1 b;
        final /* synthetic */ q c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.party.main.q$q$a */
        public static final class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ q a;
            final /* synthetic */ z b;
            final /* synthetic */ RecyclerView.a0 c;

            a(q r1, z r2, RecyclerView.a0 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
                q.z(this.a, this.b, ((b) this.c).y());
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<UserInfoKS> r4) {
                Intrinsics.checkNotNullParameter(r4, "userInfo");
                if (r4.size() != 1) goto L7;
                q.z(this.a, this.b, ((b) this.c).y());
                return;
            L7:
                if (r4.size() != 2) goto L10;
                q.z(this.a, this.b, ((b) this.c).y());
                return;
            L10:
                ArrayList r0 = new ArrayList();
                Iterator<UserInfoKS> r5 = r4.iterator();
            L12:
                if (r5.hasNext() == false) goto L14;
                r0.add(r5.next().avatar);
                goto L12
            L14:
                q.x(this.a, this.b, r0, (b) this.c);
            }
        }

        C1582q(RecyclerView.a0 r1, f1 r2, q r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            ((a) this.a).s().setVisibility(0);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r6) {
            ((a) this.a).s().setVisibility(8);
            if (this.b.i() != null) goto L5;
        L9:
            q.z(this.c, r6, ((b) this.a).y());
            return;
        L5:
            if (this.b.i().size() == 0) goto L9;
            ((g0) ServiceManagerProxy.getService(g0.class)).O6(this.b.i().subList(0, 4), new a(this.c, r6, this.a));
        }
    }

    public static final class r implements com.yy.appbase.service.callback.t {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ q b;

        public static final class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ RecyclerView.a0 a;
            final /* synthetic */ q b;
            final /* synthetic */ List<UserInfoKS> c;

            /* JADX WARN: Multi-variable type inference failed */
            a(RecyclerView.a0 r1, q r2, List<? extends UserInfoKS> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(@Nullable Exception r2) {
                ((a) this.a).s().setVisibility(0);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(@Nullable z r5) {
                ((a) this.a).s().setVisibility(0);
                if (r5 != null) goto L5;
                return;
            L5:
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                q r2 = this.b;
                String r1 = this.c.get(0).avatar;
                Intrinsics.checkNotNullExpressionValue(r1, "userInfo[0].avatar");
                q.y(r2, r0, r1, "radio-host");
                com.opensource.svgaplayer.h r3 = new com.opensource.svgaplayer.h(r5, r0);
                ((m) this.a).y().setImageDrawable(r3);
            }
        }

        r(RecyclerView.a0 r1, q r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            ((a) this.a).s().setVisibility(0);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r7) {
            Intrinsics.checkNotNullParameter(r7, "userInfo");
            if (r7.size() != 0) goto L6;
            ((a) this.a).s().setVisibility(0);
            return;
        L6:
            DyResLoader r0 = DyResLoader.a;
            YYSvgaImageView r1 = ((m) this.a).y();
            com.yy.hiyo.dyres.inner.d r2 = x2.O;
            Intrinsics.checkNotNullExpressionValue(r2, "radio");
            r0.k(r1, r2, new a(this.a, this.b, r7));
        }
    }

    @SourceDebugExtension
    public static final class s implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ f1 b;
        final /* synthetic */ q c;

        public static final class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ q a;
            final /* synthetic */ z b;
            final /* synthetic */ RecyclerView.a0 c;

            a(q r1, z r2, RecyclerView.a0 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
                q.z(this.a, this.b, ((l) this.c).y());
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<? extends UserInfoKS> r4) {
                Intrinsics.checkNotNullParameter(r4, "userInfo");
                if (r4.size() != 1) goto L6;
                q.z(this.a, this.b, ((l) this.c).y());
                return;
            L6:
                ArrayList r0 = new ArrayList();
                Iterator<? extends UserInfoKS> r5 = r4.iterator();
            L8:
                if (r5.hasNext() == false) goto L10;
                r0.add(r5.next().avatar);
                goto L8
            L10:
                q.A(this.a, r0, this.b, (l) this.c);
            }
        }

        s(RecyclerView.a0 r1, f1 r2, q r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            ((a) this.a).s().setVisibility(0);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r6) {
            ((a) this.a).s().setVisibility(8);
            if (this.b.i() != null) goto L5;
        L9:
            q.z(this.c, r6, ((l) this.a).y());
            return;
        L5:
            if (this.b.i().size() == 0) goto L9;
            ((g0) ServiceManagerProxy.getService(g0.class)).O6(this.b.i(), new a(this.c, r6, this.a));
        }
    }

    public static final class t implements com.yy.appbase.service.callback.t {
        final /* synthetic */ RecyclerView.a0 a;

        t(RecyclerView.a0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("RoomAdapter", "getUserInfo onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            com.yy.base.logger.m.l("RoomAdapter", "getUserInfo onUISuccess userInfo.size:" + Integer.valueOf(r4.size()), new Object[0]);
            if (r4.isEmpty() == false) goto L5;
            return;
        L5:
            ((j) this.a).C();
            throw null;
        }
    }

    public static final class u implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ View a;
        final /* synthetic */ q b;
        final /* synthetic */ YYSvgaImageView c;

        u(View r1, q r2, YYSvgaImageView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            this.a.setVisibility(0);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            this.a.setVisibility(8);
            q.z(this.b, r3, this.c);
        }
    }

    static {
        m = new d(null);
        int r0 = w0.j(com.yy.base.g.b);
        n = r0;
        String r1 = x1.v(r0, com.yy.appbase.f.l, true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(\n …50_DP, true\n            )");
        o = r1;
    }

    public q(@NotNull Context r2, @NotNull List<f1> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mList");
        this.i = r2;
        this.j = r3;
    }

    public static final /* synthetic */ void A(q r0, ArrayList r1, z r2, l r3) {
        r0.K(r1, r2, r3);
    }

    private final void B(z r6, ArrayList<String> r7, b r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        SVGADynamicEntity r0 = new SVGADynamicEntity();
        int r1 = 0;
        Iterator<T> r9 = r7.iterator();
    L6:
        if (r9.hasNext() == false) goto L29;
        Object r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        String r4 = (String) r2;
        if (r1 != 0) goto L13;
        String r5 = "img_187";
    L24:
        if (p1.G(r4) == false) goto L28;
        if (p1.G(r5) == false) goto L28;
        C(r0, r4, r5);
    L28:
        r1 = r3;
        goto L6
    L13:
        if (r1 != 1) goto L15;
        r5 = "img_188";
        goto L24
    L15:
        if (r1 != 2) goto L17;
        r5 = "img_189";
        goto L24
    L17:
        if (r1 == 3) goto L19;
        r5 = "";
        goto L24
    L19:
        r5 = "img_190";
        goto L24
    L29:
        com.opensource.svgaplayer.h r10 = new com.opensource.svgaplayer.h(r6, r0);
        r8.y().setImageDrawable(r10);
        r8.y().A();
        r8.y().setCallback(new n());
    }

    private final void C(SVGADynamicEntity r3, String r4, String r5) {
        com.yy.base.imageloader.g.H(com.yy.base.g.b, r4 + x1.j(75), new o(r3, r5));
    }

    private final void D(z r2, YYSvgaImageView r3) {
        if (r2 == null) goto L5;
        r3.setImageDrawable(new com.opensource.svgaplayer.h(r2));
        r3.A();
        return;
    }

    private static final void E(q r0, f1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        k r3 = r0.k;
        if (r3 == null) goto L6;
        r3.b(r1);
        return;
    }

    private static final void F(q r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k r2 = r0.k;
        if (r2 == null) goto L6;
        r2.K();
        return;
    }

    private static final void G(q r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (com.yy.hiyo.login.base.utils.a.a(9) == false) goto L5;
        return;
    L5:
        k r2 = r0.k;
        if (r2 == null) goto L9;
        r2.K();
        return;
    }

    private static final void H(q r0, f1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        k r3 = r0.k;
        if (r3 == null) goto L6;
        r3.b(r1);
        return;
    }

    private static final boolean I(q r0, f1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        k r3 = r0.k;
        if (r3 == null) goto L7;
        r3.a(r1);
        return true;
    L7:
        return true;
    }

    private static final void J(RecyclerView.a0 r8) {
        Intrinsics.checkNotNullParameter(r8, "$holder");
        j r9 = (j) r8;
        if (r9.E() == false) goto L42;
        r9.z().setVisibility(0);
        r9.A().setVisibility(0);
        float r0 = r9.z().getWidth();
        r9.G(com.yy.base.ani.g.b(r9.z(), "translationX", new float[]{0.0f, r0}));
        r9.F(com.yy.base.ani.g.b(r9.A(), "translationX", new float[]{-r0, 0.0f}));
        ObjectAnimator r1 = r9.y();
        if (r1 == null) goto L8;
        r1.setRepeatMode(1);
    L8:
        ObjectAnimator r2 = r9.x();
        if (r2 == null) goto L12;
        r2.setRepeatMode(1);
    L12:
        ObjectAnimator r3 = r9.y();
        if (r3 == null) goto L16;
        r3.setRepeatCount(-1);
    L16:
        ObjectAnimator r4 = r9.x();
        if (r4 == null) goto L20;
        r4.setRepeatCount(-1);
    L20:
        ObjectAnimator r5 = r9.y();
        if (r5 == null) goto L24;
        r5.setDuration(3300);
    L24:
        ObjectAnimator r6 = r9.x();
        if (r6 == null) goto L28;
        r6.setDuration(3300);
    L28:
        ObjectAnimator r7 = r9.y();
        if (r7 == null) goto L32;
        r7.setInterpolator(new LinearInterpolator());
    L32:
        ObjectAnimator r10 = r9.x();
        if (r10 == null) goto L36;
        r10.setInterpolator(new LinearInterpolator());
    L36:
        ObjectAnimator r11 = r9.y();
        if (r11 == null) goto L39;
        r11.start();
    L39:
        ObjectAnimator r12 = r9.x();
        if (r12 == null) goto L44;
        r12.start();
        return;
    L44:
        return;
    L42:
        r9.z().setVisibility(8);
        r9.A().setVisibility(8);
    }

    private final void K(ArrayList<String> r6, z r7, l r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        SVGADynamicEntity r0 = new SVGADynamicEntity();
        int r1 = 0;
        Iterator<T> r9 = r6.iterator();
    L6:
        if (r9.hasNext() == false) goto L23;
        Object r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        String r4 = (String) r2;
        if (r1 != 0) goto L13;
        String r5 = "img_20";
    L18:
        if (p1.G(r4) == false) goto L22;
        if (p1.G(r5) == false) goto L22;
        C(r0, r4, r5);
    L22:
        r1 = r3;
        goto L6
    L13:
        if (r1 == 1) goto L15;
        r5 = "";
        goto L18
    L15:
        r5 = "img_21";
        goto L18
    L23:
        com.opensource.svgaplayer.h r10 = new com.opensource.svgaplayer.h(r7, r0);
        r8.y().setImageDrawable(r10);
        r8.y().A();
    }

    private final void M(View r2, int r3) {
        if (r3 != 11) goto L5;
        int r4 = R.drawable.shape_bg_party_item_tag_ktv;
    L12:
        r2.setBackgroundResource(r4);
        return;
    L5:
        if (r3 != 13) goto L7;
        r4 = R.drawable.shape_bg_party_item_tag_date;
        goto L12
    L7:
        if (ChannelDefine.f(r3) == false) goto L9;
        r4 = R.drawable.shape_bg_party_item_tag_game;
        goto L12
    L9:
        r4 = R.drawable.shape_bg_party_item_tag_chat;
        goto L12
    }

    private final void O(YYSvgaImageView r3, com.yy.hiyo.dyres.inner.d r4, View r5) {
        DyResLoader.a.k(r3, r4, new u(r5, this, r3));
    }

    public static /* synthetic */ void r(RecyclerView.a0 r0) {
        J(r0);
    }

    public static /* synthetic */ void s(q r0, f1 r1, View r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void t(q r0, View r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void u(q r0, f1 r1, View r2) {
        E(r0, r1, r2);
    }

    public static /* synthetic */ boolean v(q r0, f1 r1, View r2) {
        return I(r0, r1, r2);
    }

    public static /* synthetic */ void w(q r0, View r1) {
        F(r0, r1);
    }

    public static final /* synthetic */ void x(q r0, z r1, ArrayList r2, b r3) {
        r0.B(r1, r2, r3);
    }

    public static final /* synthetic */ void y(q r0, SVGADynamicEntity r1, String r2, String r3) {
        r0.C(r1, r2, r3);
    }

    public static final /* synthetic */ void z(q r0, z r1, YYSvgaImageView r2) {
        r0.D(r1, r2);
    }

    public final void L(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.k = r2;
    }

    public final void N(boolean r1) {
        this.l = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.j.isEmpty() == false) goto L7;
        return 1;
    L7:
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r1) {
        if (this.j.isEmpty() == false) goto L6;
        return 0;
    L6:
        return 8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"IfUsage"})
    public void onBindViewHolder(@NotNull RecyclerView.a0 r19, int r20) {
        Intrinsics.checkNotNullParameter(r19, "holder");
        int r12 = 8;
        String r13 = null;
        if ((r19 instanceof a) == false) goto L123;
        final f1 r2 = this.j.get(r20);
        g0 r5 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r5 == null) goto L9;
        UserInfoKS r6 = r5.u3(r2.a().ownerUid);
        if (r6 == null) goto L9;
        String r7 = r6.avatar;
    L11:
        if (r2.a().showUid == 0) goto L18;
        g0 r8 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r8 == null) goto L17;
        UserInfoKS r9 = r8.u3(r2.a().showUid);
        if (r9 == null) goto L17;
        r7 = r9.avatar;
    L17:
        r7 = null;
    L18:
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L21;
        GameInfo r4 = r3.getGameInfoByGid(r2.e().getId());
    L22:
        a r10 = (a) r19;
        com.yy.weight.extensions.k.I(r10.v());
        r10.v().setText(r2.a().name);
        r10.w().setText(String.valueOf(r2.d()));
        YYTextView r11 = r10.u();
        if (r4 == null) goto L25;
        String r14 = r4.getGname();
    L26:
        r11.setText(r14);
        r19.itemView.setOnClickListener(new com.yy.hiyo.channel.plugins.general.party.main.k(this, r2));
        if ((r19 instanceof b) == false) goto L43;
        a r15 = (a) r19;
        r15.u().setText(x0.k(R.string.title_default_tag_name));
        com.yy.base.imageloader.g.Q(r15.t(), r7 + x1.s(75));
        b r16 = (b) r19;
        RippleBackGround.hc(r16.x(), 0, 0.0f, 3, null);
        r15.s().setVisibility(0);
        com.yy.base.imageloader.g.Q(r15.s(), r7 + x1.s(75));
        if (r2.d() != 0) goto L31;
    L40:
        r16.x().lc();
        r16.y().setVisibility(8);
        r16.y().I();
        return;
    L31:
        if (r2.i() == null) goto L40;
        if (r2.i().size() <= 0) goto L37;
        r16.x().jc();
    L37:
        if (r2.i().size() >= 4) goto L39;
        return;
    L39:
        r15.s().setVisibility(8);
        r16.y().setVisibility(0);
        DyResLoader r17 = DyResLoader.a;
        YYSvgaImageView r18 = r16.y();
        com.yy.hiyo.dyres.inner.d r21 = x2.f;
        Intrinsics.checkNotNullExpressionValue(r21, "chat_svga");
        r17.k(r18, r21, new C1582q(r19, r2, this));
        return;
    L43:
        if ((r19 instanceof h) == false) goto L56;
        a r22 = (a) r19;
        com.yy.base.imageloader.g.Q(r22.t(), r7 + x1.s(75));
        com.yy.base.imageloader.g.Q(r22.s(), r7 + x1.s(75));
        if (r2.d() != 0) goto L47;
    L53:
        r22.s().setVisibility(0);
        h r1 = (h) r19;
        r1.y().setVisibility(8);
        r1.y().I();
        r1.x().setVisibility(0);
        return;
    L47:
        if (r2.i() == null) goto L53;
        if (r2.i().size() == 0) goto L53;
        h r23 = (h) r19;
        r23.y().setVisibility(0);
        r23.x().setVisibility(8);
        YYSvgaImageView r24 = r23.y();
        com.yy.hiyo.dyres.inner.d r25 = x2.a;
        Intrinsics.checkNotNullExpressionValue(r25, "KTV");
        CircleImageView r26 = r22.s();
    L52:
        O(r24, r25, r26);
        return;
    L56:
        if ((r19 instanceof m) == false) goto L68;
        a r27 = (a) r19;
        com.yy.base.imageloader.g.Q(r27.t(), r7 + x1.s(75));
        com.yy.base.imageloader.g.Q(r27.s(), r7 + x1.s(75));
        if (r2.d() != 0) goto L60;
    L65:
        r27.s().setVisibility(0);
        m r28 = (m) r19;
        r28.y().setVisibility(8);
        r28.y().I();
        r28.x().setVisibility(8);
        return;
    L60:
        if (r2.i() == null) goto L65;
        if (r2.i().size() == 0) goto L65;
        m r29 = (m) r19;
        r29.y().setVisibility(0);
        r29.x().setVisibility(8);
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r2.i().get(0).longValue(), new r(r19, this));
        return;
    L68:
        if ((r19 instanceof l) == false) goto L84;
        a r30 = (a) r19;
        RoundConerImageView r31 = r30.t();
        StringBuilder r32 = new StringBuilder();
        if (r4 == null) goto L72;
        String r33 = r4.getIconUrl();
    L73:
        r32.append(r33);
        r32.append(x1.s(75));
        com.yy.base.imageloader.g.Q(r31, r32.toString());
        com.yy.base.imageloader.g.Q(r30.s(), r7 + x1.s(75));
        l r34 = (l) r19;
        RippleBackGround.hc(r34.x(), 0, 0.0f, 3, null);
        if (r2.d() != 0) goto L76;
    L81:
        r30.s().setVisibility(0);
        r34.y().setVisibility(8);
        r34.x().lc();
        return;
    L76:
        if (r2.i() == null) goto L81;
        if (r2.i().size() == 0) goto L81;
        r34.x().jc();
        r34.y().setVisibility(0);
        DyResLoader r35 = DyResLoader.a;
        YYSvgaImageView r36 = r34.y();
        com.yy.hiyo.dyres.inner.d r37 = x2.g;
        Intrinsics.checkNotNullExpressionValue(r37, "date");
        r35.k(r36, r37, new s(r19, r2, this));
        return;
    L72:
        r33 = null;
        goto L73
    L84:
        if ((r19 instanceof g) == false) goto L99;
        a r38 = (a) r19;
        RoundConerImageView r39 = r38.t();
        StringBuilder r40 = new StringBuilder();
        if (r4 == null) goto L88;
        r13 = r4.getImIconUrl();
    L88:
        r40.append(r13);
        r40.append(x1.s(75));
        com.yy.base.imageloader.g.Q(r39, r40.toString());
        com.yy.base.imageloader.g.Q(r38.s(), r7 + x1.s(75));
        if (r2.d() != 0) goto L91;
    L96:
        r38.s().setVisibility(0);
        ((g) r19).x().setVisibility(8);
        return;
    L91:
        if (r2.i() == null) goto L96;
        if (r2.i().size() == 0) goto L96;
        g r41 = (g) r19;
        r41.x().setVisibility(0);
        r24 = r41.x();
        r25 = x2.i;
        Intrinsics.checkNotNullExpressionValue(r25, "game");
        r26 = r38.s();
        goto L52
    L99:
        if ((r19 instanceof j) == false) goto L198;
        a r42 = (a) r19;
        if (TextUtils.isEmpty(r42.u().getText()) == false) goto L103;
        r42.u().setText(x0.k(R.string.party_card_multi_video_name));
    L103:
        j r43 = (j) r19;
        com.yy.base.imageloader.g.Q(r43.D(), r7 + o);
        ArrayList r44 = new ArrayList();
        r44.addAll(r2.i());
        if (r44.contains(Long.valueOf(r2.a().ownerUid)) == false) goto L107;
        r44.remove(Long.valueOf(r2.a().ownerUid));
    L107:
        if (r44.size() != 0) goto L115;
        r43.H(false);
        ObjectAnimator r45 = r43.y();
        if (r45 == null) goto L111;
        r45.cancel();
    L111:
        ObjectAnimator r46 = r43.x();
        if (r46 == null) goto L114;
        r46.cancel();
    L114:
        r43.z().setVisibility(8);
        r43.A().setVisibility(8);
        r43.B().setVisibility(0);
        return;
    L115:
        r43.H(true);
        ObjectAnimator r47 = r43.y();
        if (r47 == null) goto L118;
        r47.start();
    L118:
        ObjectAnimator r48 = r43.x();
        if (r48 == null) goto L121;
        r48.start();
    L121:
        r43.z().setVisibility(0);
        r43.A().setVisibility(0);
        r43.B().setVisibility(8);
        ((g0) ServiceManagerProxy.getService(g0.class)).O6(r44, new t(r19));
        return;
    L198:
        return;
    L25:
        r14 = null;
        goto L26
    L21:
        r4 = null;
    L9:
        r7 = null;
        goto L11
    L123:
        if ((r19 instanceof e) == false) goto L127;
        View r49 = r19.itemView;
        View.OnClickListener r50 = new com.yy.hiyo.channel.plugins.general.party.main.l(this);
    L125:
        r49.setOnClickListener(r50);
        return;
    L127:
        if ((r19 instanceof f) == false) goto L133;
        f r51 = (f) r19;
        if (this.l == false) goto L131;
        r51.s().setVisibility(0);
        r51.t().setVisibility(4);
        r49 = r51.s();
        r50 = new com.yy.hiyo.channel.plugins.general.party.main.m(this);
        goto L125
    L131:
        r51.s().setVisibility(8);
        r51.t().setVisibility(0);
        return;
    L133:
        if ((r19 instanceof c) == false) goto L203;
        final f1 r52 = this.j.get(r20);
        g0 r53 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r53 == null) goto L137;
        UserInfoKS r54 = r53.u3(r52.a().ownerUid);
    L139:
        if (r52.a().showUid == 0) goto L144;
        g0 r55 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r55 == null) goto L143;
        r54 = r55.u3(r52.a().showUid);
        goto L144
    L143:
        r54 = null;
    L144:
        if (r54 == null) goto L146;
        String r56 = r54.avatar;
    L147:
        c r57 = (c) r19;
        com.yy.base.imageloader.g.Q(r57.s(), r56 + x1.s(75));
        if (r54 != null) goto L150;
    L152:
        boolean r58 = false;
    L153:
        if (r58 == true) goto L155;
        com.yy.base.imageloader.g.P(r57.u(), R.drawable.icon_party_item_male);
    L155:
        r57.z().setText(String.valueOf(r52.d()));
        r57.getTvTitle().setText(r52.a().name);
        com.yy.weight.extensions.k.H(r57.A());
        com.yy.hiyo.game.service.i r59 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r59 == null) goto L158;
        GameInfo r60 = r59.getGameInfoByGid(r52.e().getId());
    L159:
        if (r60 == null) goto L161;
        String r61 = r60.getGname();
    L163:
        if (CommonExtensionsKt.k(r61) == false) goto L168;
        YYTextView r62 = r57.A();
        if (r60 == null) goto L167;
        r13 = r60.getGname();
    L167:
        r62.setText(r13);
    L170:
        if (r52.h().length() <= 0) goto L172;
        boolean r63 = true;
    L173:
        RecycleImageView r64 = r57.v();
        if (r63 == false) goto L176;
        com.yy.base.imageloader.g.Q(r64, r52.h() + x1.r());
    L177:
        M(r57.w(), r52.e().mode);
        if (r52.c() != PartyStatus.PS_TEAM.getValue()) goto L182;
        YYTextView r65 = r57.y();
        int r66 = R.string.tip_team_up_status_team_up;
    L180:
        r65.setText(x0.k(r66));
        com.yy.weight.extensions.k.Y(r57.y());
    L185:
        r19.itemView.setOnClickListener(new com.yy.hiyo.channel.plugins.general.party.main.n(this, r52));
        r19.itemView.setOnLongClickListener(new com.yy.hiyo.channel.plugins.general.party.main.o(this, r52));
        YYImageView r67 = ((c) r19).t();
        if (r52.j() == false) goto L188;
        r12 = 0;
    L188:
        r67.setVisibility(r12);
        ConveneInfo r68 = r52.b();
        if (r68 == null) goto L204;
        net.ihago.room.srv.teamupmatch.GameInfo r69 = r68.info;
        if (r69 == null) goto L205;
        ((m1) ServiceManagerProxy.getService(m1.class)).nI(r69, new p(r19));
        return;
    L205:
        return;
    L204:
        return;
    L182:
        if (r52.c() != PartyStatus.PS_TEAM_UP.getValue()) goto L184;
        r65 = r57.y();
        r66 = R.string.tip_team_up_status_gaming;
        goto L180
    L184:
        com.yy.weight.extensions.k.E(r57.y());
        goto L185
    L176:
        com.yy.base.imageloader.g.P(r64, R.drawable.icon_party_item_label_default);
        goto L177
    L172:
        r63 = false;
        goto L173
    L168:
        r57.A().setText(x0.k(R.string.title_default_tag_name));
        goto L170
    L161:
        r61 = null;
        goto L163
    L158:
        r60 = null;
        goto L159
    L150:
        if (r54.sex != UserInfoKS.FEMALE) goto L152;
        r58 = true;
        goto L153
    L146:
        r56 = null;
        goto L147
    L137:
        r54 = null;
        goto L139
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        if (r6 != 0) goto L5;
        View r7 = LayoutInflater.from(this.i).inflate(R.layout.item_party_room_empty, r5, false);
        Intrinsics.checkNotNullExpressionValue(r7, "from(mContext).inflate(\n…  false\n                )");
        return new f(r7);
    L5:
        if (r6 == 1) goto L7;
        View r8 = LayoutInflater.from(this.i).inflate(R.layout.item_party_room_common, r5, false);
        Intrinsics.checkNotNullExpressionValue(r8, "from(mContext)\n         …om_common, parent, false)");
        return new c(r8);
    L7:
        View r9 = LayoutInflater.from(this.i).inflate(R.layout.item_party_room_create, r5, false);
        Intrinsics.checkNotNullExpressionValue(r9, "from(mContext).inflate(\n…  false\n                )");
        return new e(r9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull final RecyclerView.a0 r3) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        super.onViewAttachedToWindow(r3);
        if ((r3 instanceof j) == false) goto L6;
        ((j) r3).z().post(new com.yy.hiyo.channel.plugins.general.party.main.p(r3));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull RecyclerView.a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewDetachedFromWindow(r2);
        if ((r2 instanceof j) == false) goto L11;
        j r3 = (j) r2;
        ObjectAnimator r0 = r3.y();
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        ObjectAnimator r4 = r3.x();
        if (r4 == null) goto L12;
        r4.cancel();
        return;
    L12:
        return;
    }
}
