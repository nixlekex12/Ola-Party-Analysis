package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.VideoDetailPostInfoView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.hiyo.videorecord.VideoConstant;
import com.yy.hiyo.videorecord.s;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j<T extends BasePostInfo> extends com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<T> implements com.yy.hiyo.videorecord.d.InterfaceC2432d {
    static final /* synthetic */ l<Object>[] A = null;

    @NotNull
    public static final c z = null;
    private final VideoDetailPostInfoView f;
    private final DoubleClickToLikeRelativeLayout g;
    private final TextView h;
    private final TextView i;

    @NotNull
    private final View j;

    @NotNull
    private final SeekBar k;

    @NotNull
    private final SeekBar l;

    @NotNull
    private final TextView m;

    @NotNull
    private final TextView n;

    @NotNull
    private final TextView o;

    @NotNull
    private final FrameLayout p;

    @NotNull
    private final ViewGroup q;
    private final YYTextView r;

    @Nullable
    private com.yy.hiyo.bbs.util.b s;

    @Nullable
    private com.yy.hiyo.videorecord.d t;
    private long u;
    private int v;
    private float w;

    @Nullable
    private SeekBar.OnSeekBarChangeListener x;

    @NotNull
    private final kotlin.properties.c y;

    public static final class a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ j<T> a;

        a(j<T> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = this.a.u();
            if (r0 == null) goto L6;
            r0.l3();
            return;
        }
    }

    public static final class b implements SeekBar.OnSeekBarChangeListener {
        private int a;
        private int b;
        final /* synthetic */ j<T> c;

        b(j<T> r1) {
            this.c = r1;
            this.a = 8;
            this.b = 8;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r4, int r5, boolean r6) {
            if (r6 == false) goto L8;
            m.l("VideoDetailHolder", "onProgressChanged", new Object[0]);
            j.T(this.c).setText(a1.w(r5));
            TextView r0 = j.S(this.c);
            if (r4 == null) goto L6;
            long r1 = r4.getMax();
        L7:
            r0.setText(a1.w(r1));
            goto L8
        L6:
            r1 = 0;
        L8:
            SeekBar.OnSeekBarChangeListener r2 = this.c.X();
            if (r2 == null) goto L12;
            r2.onProgressChanged(r4, r5, r6);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r6) {
            m.l("VideoDetailHolder", "onStartTrackingTouch", new Object[0]);
            j.P(this.c).animate().cancel();
            j.Q(this.c).animate().cancel();
            long r3 = kotlin.math.a.d(kotlin.ranges.l.h(1.0f - Math.abs(j.P(this.c).getScaleY()), 0.0f, 1.0f) * 200.0f);
            j.Q(this.c).animate().scaleY(0.0f).setDuration(r3).start();
            j.P(this.c).animate().scaleY(1.0f).setDuration(r3).start();
            com.yy.hiyo.videorecord.d r0 = j.L(this.c);
            if (r0 == null) goto L5;
            r0.pause();
        L5:
            int r1 = j.O(this.c).getVisibility();
            this.a = r1;
            if (r1 != 0) goto L8;
            TextView r2 = j.O(this.c);
            Intrinsics.checkNotNullExpressionValue(r2, "makeSameVideo");
            k.J(r2);
        L8:
            int r4 = j.N(this.c).getVisibility();
            this.b = r4;
            if (r4 != 0) goto L11;
            TextView r5 = j.N(this.c);
            Intrinsics.checkNotNullExpressionValue(r5, "makeSameRollingText");
            k.J(r5);
        L11:
            VideoDetailPostInfoView r7 = j.R(this.c);
            Intrinsics.checkNotNullExpressionValue(r7, "videoDetailPostInfoView");
            k.J(r7);
            k.Y(j.S(this.c));
            k.Y(j.T(this.c));
            k.Y(j.U(this.c));
            SeekBar.OnSeekBarChangeListener r8 = this.c.X();
            if (r8 == null) goto L15;
            r8.onStartTrackingTouch(r6);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r6) {
            m.l("VideoDetailHolder", "onStopTrackingTouch", new Object[0]);
            j.P(this.c).animate().cancel();
            j.Q(this.c).animate().cancel();
            long r3 = kotlin.math.a.d(kotlin.ranges.l.h(Math.abs(j.P(this.c).getScaleY()), 0.0f, 1.0f) * 314);
            j.Q(this.c).animate().scaleY(1.0f).setDuration(r3).start();
            j.P(this.c).animate().scaleY(0.0f).setDuration(r3).start();
            if (r6 == null) goto L7;
            Long r0 = Long.valueOf(r6.getProgress());
            j<T> r1 = this.c;
            long r2 = r0.longValue();
            com.yy.hiyo.videorecord.d r4 = j.L(r1);
            if (r4 == null) goto L7;
            r4.o(r2);
        L7:
            com.yy.hiyo.videorecord.d r5 = j.L(this.c);
            if (r5 == null) goto L10;
            r5.resume();
        L10:
            VideoDetailPostInfoView r7 = j.R(this.c);
            Intrinsics.checkNotNullExpressionValue(r7, "videoDetailPostInfoView");
            k.Y(r7);
            j.O(this.c).setVisibility(this.a);
            j.N(this.c).setVisibility(this.b);
            k.E(j.S(this.c));
            k.E(j.T(this.c));
            k.E(j.U(this.c));
            SeekBar.OnSeekBarChangeListener r8 = this.c.X();
            if (r8 == null) goto L14;
            r8.onStopTrackingTouch(r6);
            return;
        }
    }

    public static final class c {

        public static final class a extends BaseItemBinder<T, j<T>> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a b;

            a(com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1) {
                this.b = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                q((j) r1, (BasePostInfo) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void j(RecyclerView.a0 r1) {
                s((j) r1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, Object r2) {
                q((j) r1, (BasePostInfo) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull j<T> r2, @NotNull T r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "postInfo");
                r2.B(r3);
            }

            @NotNull
            protected j<T> r(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                j<T> r4 = new j(r3);
                r4.C(this.b);
                return r4;
            }

            protected void s(@NotNull j<T> r3) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                super.j(r3);
                r3.A();
                m.l("VideoDetailHolder", "onViewRecycled " + r3, new Object[0]);
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T extends BasePostInfo> me.drakeet.multitype.d<T, j<T>> a(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2) {
            Intrinsics.checkNotNullParameter(r2, "eventListener");
            return new a(r2);
        }
    }

    @SourceDebugExtension
    public static final class d implements IPlayerStateUpdateListener {
        final /* synthetic */ j<T> a;
        final /* synthetic */ com.yy.hiyo.videorecord.d b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.videorecord.d a;
            final /* synthetic */ long b;

            public a(com.yy.hiyo.videorecord.d r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(this.b);
            }
        }

        d(j<T> r1, com.yy.hiyo.videorecord.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.IPlayerStateUpdateListener
        public void G7(int r6) {
            com.yy.hiyo.bbs.util.b r0 = j.M(this.a);
            if (r0 == null) goto L6;
            r0.a(this.b, r6);
        L6:
            if (r6 != 4) goto L24;
            T r7 = this.a.getData();
            if (r7 == null) goto L12;
            VideoSectionInfo r8 = o.i(r7);
            if (r8 == null) goto L12;
            long r2 = r8.getMVideoPlayStartPosition();
        L14:
            if (r2 <= 0) goto L25;
            T r9 = this.a.getData();
            if (r9 == null) goto L18;
            VideoSectionInfo r10 = o.i(r9);
        L19:
            if (r10 == null) goto L22;
            r10.setMVideoPlayStartPosition(0);
        L22:
            u.X(new a(this.b, r2), 0);
            return;
        L18:
            r10 = null;
            goto L19
        L25:
            return;
        L12:
            r2 = 0;
            goto L14
        }
    }

    @SourceDebugExtension
    public static final class e extends kotlin.properties.b<Boolean> {
        final /* synthetic */ j c;

        public e(Object r1, j r2) {
            this.c = r2;
            super(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.properties.b
        protected void afterChange(@NotNull l<?> r5, Boolean r6, Boolean r7) {
            Intrinsics.checkNotNullParameter(r5, "property");
            boolean r8 = r7.booleanValue();
            r6.booleanValue();
            Long r9 = ((BasePostInfo) this.c.getData()).getCreatorUid();
            long r0 = com.yy.appbase.account.b.n();
            if (r9 != null) goto L6;
        L11:
            YYTextView r10 = j.V(this.c);
            Intrinsics.checkNotNullExpressionValue(r10, "viewCountTv");
            k.E(r10);
            return;
        L6:
            if (r9.longValue() != r0) goto L11;
            if (CommonExtensionsKt.k(((BasePostInfo) this.c.getData()).getViewCnt()) == false) goto L11;
            if (r8 == false) goto L11;
            YYTextView r11 = j.V(this.c);
            Intrinsics.checkNotNullExpressionValue(r11, "viewCountTv");
            k.Y(r11);
            j.V(this.c).setText(((BasePostInfo) this.c.getData()).getViewCnt());
        }
    }

    static {
        A = new l[]{z.e(new MutablePropertyReference1Impl(j.class, "viewCountVisibility", "getViewCountVisibility()Z", 0))};
        z = new c(null);
    }

    public j(@NotNull ViewGroup r11) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        View r12 = LayoutInflater.from(r11.getContext()).inflate(R.layout.layout_post_detail_item_video, r11, false);
        Intrinsics.checkNotNullExpressionValue(r12, "from(parent.context).inf…      parent, false\n    )");
        super(r12);
        this.f = (VideoDetailPostInfoView) this.itemView.findViewById(R.id.videoDetailPostInfoView);
        DoubleClickToLikeRelativeLayout r13 = (DoubleClickToLikeRelativeLayout) this.itemView.findViewById(R.id.doubleClickLayout);
        this.g = r13;
        TextView r0 = (TextView) this.itemView.findViewById(R.id.makeSameVideo);
        this.h = r0;
        TextView r1 = (TextView) this.itemView.findViewById(R.id.makeSameVideoRollingText);
        this.i = r1;
        View r3 = this.itemView.findViewById(R.id.videoSeekBarContainer);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.videoSeekBarContainer)");
        this.j = r3;
        View r4 = this.itemView.findViewById(R.id.videoSeekBarBright);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.videoSeekBarBright)");
        SeekBar r5 = (SeekBar) r4;
        this.k = r5;
        View r6 = this.itemView.findViewById(R.id.videoSeekBarDark);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.videoSeekBarDark)");
        SeekBar r7 = (SeekBar) r6;
        this.l = r7;
        View r8 = this.itemView.findViewById(R.id.videoPositionText);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.videoPositionText)");
        TextView r9 = (TextView) r8;
        this.m = r9;
        View r10 = this.itemView.findViewById(R.id.videoDurationText);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.videoDurationText)");
        TextView r14 = (TextView) r10;
        this.n = r14;
        View r15 = this.itemView.findViewById(R.id.videoTextDivider);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.videoTextDivider)");
        TextView r16 = (TextView) r15;
        this.o = r16;
        View r17 = this.itemView.findViewById(R.id.videoContainer);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.videoContainer)");
        this.p = (FrameLayout) r17;
        View r18 = this.itemView.findViewById(R.id.postDetailRootContainer);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.….postDetailRootContainer)");
        this.q = (ViewGroup) r18;
        this.r = (YYTextView) this.itemView.findViewById(R.id.viewCountTv);
        this.v = -1;
        this.w = 1.0f;
        kotlin.properties.a r19 = kotlin.properties.a.a;
        this.y = new e(Boolean.FALSE, this);
        r13.setMOnClickBack(new a(this));
        r0.setOnClickListener(new h(this));
        r1.setOnClickListener(new i(this));
        k.H(r9);
        k.H(r14);
        k.H(r16);
        r7.setEnabled(false);
        r5.setOnSeekBarChangeListener(new b(this));
    }

    public static /* synthetic */ void D(j r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void E(j r0, long r1) {
        r0.b0(r1);
    }

    public static /* synthetic */ void F(j r0, View r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void G(j r0) {
        i0(r0);
    }

    public static /* synthetic */ void H(j r0, long r1) {
        r0.c0(r1);
    }

    public static /* synthetic */ ViewGroup I(j r0) {
        return Z(r0);
    }

    private static final void J(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.u();
        if (r2 == null) goto L6;
        r2.Pd();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void K(j r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = r1.u();
        if (r3 == null) goto L5;
        r3.Pd();
    L5:
        b1 r4 = b1.a;
        T r5 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        VideoSectionInfo r6 = o.i((BasePostInfo) r5);
        if (r6 == null) goto L9;
        String r7 = r6.getMMtvSongId();
        if (r7 == null) goto L9;
    L10:
        r4.S0(r7);
        return;
    L9:
        r7 = "";
        goto L10
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.d L(j r0) {
        return r0.t;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.util.b M(j r0) {
        return r0.s;
    }

    public static final /* synthetic */ TextView N(j r0) {
        return r0.i;
    }

    public static final /* synthetic */ TextView O(j r0) {
        return r0.h;
    }

    public static final /* synthetic */ SeekBar P(j r0) {
        return r0.k;
    }

    public static final /* synthetic */ SeekBar Q(j r0) {
        return r0.l;
    }

    public static final /* synthetic */ VideoDetailPostInfoView R(j r0) {
        return r0.f;
    }

    public static final /* synthetic */ TextView S(j r0) {
        return r0.n;
    }

    public static final /* synthetic */ TextView T(j r0) {
        return r0.m;
    }

    public static final /* synthetic */ TextView U(j r0) {
        return r0.o;
    }

    public static final /* synthetic */ YYTextView V(j r0) {
        return r0.r;
    }

    private static final ViewGroup Z(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        return r1.p;
    }

    private final void b0(long r3) {
        if (this.j.getVisibility() != 8) goto L5;
        return;
    L5:
        this.l.setProgress((int) r3);
    }

    private final void c0(long r6) {
        if (r6 != this.u) goto L5;
        return;
    L5:
        View r0 = this.j;
        int r3 = 0;
        if (r6 <= 20000) goto L8;
        this.u = r6;
        SeekBar r1 = this.l;
        int r7 = (int) r6;
        r1.setMax(r7);
        r1.setProgress(0);
        SeekBar r8 = this.k;
        r8.setMax(r7);
        r8.setProgress(0);
    L9:
        r0.setVisibility(r3);
        return;
    L8:
        this.u = 0;
        r3 = 8;
        goto L9
    }

    private final void f0(boolean r4) {
        this.y.setValue(this, A[0], Boolean.valueOf(r4));
    }

    private final void g0() {
        ViewGroup.LayoutParams r0 = this.p.getLayoutParams();
        float r1 = this.w;
        if (r1 != 1.0f) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        int r3 = this.v;
    L16:
        r0.height = r3;
        this.p.requestLayout();
        return;
    L8:
        int r4 = this.v;
        if (r4 < 0) goto L11;
        r3 = (int) (r4 * r1);
        goto L16
    L11:
        if (this.q.getHeight() <= 0) goto L13;
        int r5 = this.q.getHeight();
    L14:
        r3 = (int) (r5 * this.w);
        goto L16
    L13:
        r5 = a1.f().e();
        goto L14
    L5:
        r2 = false;
        goto L6
    }

    private final void h0(T r10) {
        y(r10);
        z(r10);
        this.h.setBackgroundResource(R.drawable.bg_bbs_post_detail_make_same_video_bg);
        String r4 = null;
        if (o.a(r10) == null) goto L15;
        ArrayList<TagBean> r11 = r10.getMTags();
        if (r11 == null) goto L7;
        TagBean r12 = (TagBean) r.k0(r11, 0);
    L8:
        f0(false);
        TextView r0 = this.i;
        Intrinsics.checkNotNullExpressionValue(r0, "makeSameRollingText");
        k.E(r0);
        TextView r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "makeSameVideo");
        k.Y(r1);
        if (r12 == null) goto L12;
        r4 = r12.getMGid();
    L12:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        this.h.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_post_detail_play, 0, 0, 0);
        this.h.setText(R.string.bbs_tag_new_style_play);
        this.h.setBackgroundResource(R.drawable.bg_bbs_post_detail_make_same_video_bg_white);
    L64:
        this.f.b0(true);
        return;
    L14:
        this.h.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_post_detail_play_same_game, 0, 0, 0);
        this.h.setText(R.string.btn_bbs_banner_challenge);
        goto L64
    L7:
        r12 = null;
        goto L8
    L15:
        VideoSectionInfo r2 = o.i(r10);
        if (r2 == null) goto L18;
        String r3 = r2.getMMtvSongId();
    L20:
        if (CommonExtensionsKt.k(r3) == false) goto L63;
        f0(false);
        Integer r5 = r10.getSource();
        SourceType r6 = SourceType.MTV;
        int r7 = r6.getValue();
        if (r5 != null) goto L25;
    L26:
        VideoSectionInfo r8 = o.i(r10);
        if (r8 == null) goto L29;
        String r9 = r8.getMSongName();
    L31:
        if (TextUtils.isEmpty(r9) == true) goto L46;
        TextView r13 = this.h;
        Intrinsics.checkNotNullExpressionValue(r13, "makeSameVideo");
        k.E(r13);
        TextView r14 = this.i;
        Intrinsics.checkNotNullExpressionValue(r14, "makeSameRollingText");
        k.Y(r14);
        TextView r15 = this.i;
        VideoSectionInfo r16 = o.i(r10);
        String r17 = "";
        if (r16 == null) goto L38;
        String r18 = r16.getMSongName();
        if (r18 == null) goto L38;
    L39:
        r15.setText(r18);
        this.i.postDelayed(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.d(this), 500);
        b1 r19 = b1.a;
        VideoSectionInfo r20 = o.i(r10);
        if (r20 == null) goto L45;
        String r21 = r20.getMMtvSongId();
        if (r21 == null) goto L45;
        r17 = r21;
    L45:
        r19.T0(r17);
    L47:
        VideoSectionInfo r22 = o.i(r10);
        if (r22 == null) goto L51;
        r4 = r22.getMMtvSongId();
    L51:
        if (CommonExtensionsKt.k(r4) == false) goto L64;
        Integer r23 = r10.getSource();
        int r24 = r6.getValue();
        if (r23 != null) goto L56;
    L57:
        Integer r110 = r10.getSource();
        int r25 = SourceType.MTV_EXPORT.getValue();
        if (r110 == null) goto L64;
        if (r110.intValue() != r25) goto L64;
    L62:
        this.f.setTextSectionViewVisibility(false);
        goto L64
    L56:
        if (r23.intValue() == r24) goto L62;
    L38:
        r18 = "";
    L46:
        TextView r26 = this.i;
        Intrinsics.checkNotNullExpressionValue(r26, "makeSameRollingText");
        k.E(r26);
        TextView r27 = this.h;
        Intrinsics.checkNotNullExpressionValue(r27, "makeSameVideo");
        k.Y(r27);
        this.h.setText(R.string.bbs_post_detail_use_this_effect);
        this.h.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_post_detail_sing_same_song, 0, 0, 0);
        goto L47
    L29:
        r9 = null;
        goto L31
    L25:
        if (r5.intValue() == r7) goto L46;
    L63:
        f0(true);
        TextView r111 = this.h;
        Intrinsics.checkNotNullExpressionValue(r111, "makeSameVideo");
        k.E(r111);
        TextView r112 = this.i;
        Intrinsics.checkNotNullExpressionValue(r112, "makeSameRollingText");
        k.E(r112);
        goto L64
    L18:
        r3 = null;
        goto L20
    }

    private static final void i0(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i.setSelected(true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void A() {
        super.A();
        com.yy.hiyo.videorecord.d r0 = this.t;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.t = null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void B(@NotNull T r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.B(r11);
        this.w = 1.0f;
        int r0 = -1;
        this.v = -1;
        VideoSectionInfo r1 = o.i(r11);
        this.f.setViewEventListener(u());
        if (r1 == null) goto L13;
        com.yy.hiyo.videorecord.d r2 = ((s) ServiceManagerProxy.getService(s.class)).or(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.e(this), com.yy.hiyo.bbs.base.b.b(r1), true, s.Y7, null, VideoConstant.VideoType.DETAIL.getType());
        r2.w(false);
        r2.i(1);
        this.t = r2;
        com.yy.hiyo.bbs.util.b r3 = new com.yy.hiyo.bbs.util.b();
        r3.e(r11);
        r3.d(1);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = u();
        if (r4 == null) goto L7;
        int r5 = r4.getPostDetailFrom();
    L8:
        r3.f(r5);
        this.s = r3;
        StringBuilder r6 = new StringBuilder();
        r6.append("== =====");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = u();
        if (r7 == null) goto L11;
        Boolean r8 = Boolean.valueOf(r7.pa());
    L12:
        r6.append(r8);
        m.l("petertest", r6.toString(), new Object[0]);
        goto L13
    L11:
        r8 = null;
        goto L12
    L7:
        r5 = -1;
    L13:
        h0(r11);
        VideoDetailPostInfoView r9 = this.f;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r10 = u();
        if (r10 == null) goto L16;
        r0 = r10.getPostDetailFrom();
    L16:
        r9.c0(r11, r0, getAdapterPosition());
        c0(0);
        b0(0);
    }

    public final void W() {
        TextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.clearFocus();
        return;
    }

    @Nullable
    public final SeekBar.OnSeekBarChangeListener X() {
        return this.x;
    }

    public final void Y(@FloatRange float r2) {
        if (r2 != this.w) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        this.w = r2;
        g0();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void a0(@Nullable SeekBar.OnSeekBarChangeListener r1) {
        this.x = r1;
    }

    public final void d0() {
        T r0 = getData();
        if (r0 == null) goto L5;
        VideoSectionInfo r1 = o.i(r0);
    L6:
        if (r1 == null) goto L14;
        com.yy.hiyo.videorecord.d r2 = this.t;
        if (r2 == null) goto L11;
        long r3 = r2.c();
    L12:
        r1.setMVideoPlayStartPosition(r3);
        return;
    L11:
        r3 = 0;
        goto L12
    L14:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void e0(@Nullable IPlayerStateUpdateListener r2) {
        com.yy.hiyo.bbs.util.b r0 = this.s;
        if (r0 == null) goto L7;
        r0.g(r2);
        return;
    }

    public final void j0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        com.yy.hiyo.videorecord.d r0 = this.t;
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.util.b r1 = this.s;
        if (r1 == null) goto L9;
        r1.b(r0, r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.videorecord.d.InterfaceC2432d
    public void m(boolean r9) {
        if (r9 == false) goto L13;
        b1 r0 = b1.a;
        T r10 = getData();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.DATA);
        T r11 = r10;
        int r3 = getAdapterPosition();
        T r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        VideoSectionInfo r2 = o.i(r4);
        if (r2 == null) goto L6;
        String r5 = r2.getMUrl();
    L7:
        String r6 = r5;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = u();
        if (r7 == null) goto L10;
        int r8 = r7.getPostDetailFrom();
    L11:
        r0.k0(1, r11, r3, "3", r6, -1, r8);
        return;
    L10:
        r8 = 0;
        goto L11
    L6:
        r5 = null;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        w((BasePostInfo) r1, r2);
    }

    @Override // com.yy.hiyo.videorecord.d.InterfaceC2432d
    public void p(boolean r9) {
        if (r9 == false) goto L13;
        b1 r0 = b1.a;
        T r10 = getData();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.DATA);
        T r11 = r10;
        int r3 = getAdapterPosition();
        T r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        VideoSectionInfo r2 = o.i(r4);
        if (r2 == null) goto L6;
        String r5 = r2.getMUrl();
    L7:
        String r6 = r5;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = u();
        if (r7 == null) goto L10;
        int r8 = r7.getPostDetailFrom();
    L11:
        r0.k0(1, r11, r3, "3", r6, -1, r8);
        return;
    L10:
        r8 = 0;
        goto L11
    L6:
        r5 = null;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((BasePostInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void v() {
        super.v();
        com.yy.hiyo.videorecord.d r0 = this.t;
        if (r0 == null) goto L5;
        r0.u(null);
        r0.h(null);
        r0.t(null);
        r0.f(null);
    L5:
        com.yy.hiyo.videorecord.d r1 = this.t;
        if (r1 == null) goto L11;
        com.yy.hiyo.bbs.util.b r2 = this.s;
        if (r2 == null) goto L12;
        r2.b(r1, "scroll Hide");
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void w(@NotNull T r2, @Nullable List<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super.w(r2, r3);
        T r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        h0(r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void x() {
        super.x();
        com.yy.hiyo.videorecord.d r0 = this.t;
        if (r0 == null) goto L25;
        T r1 = getData();
        int r2 = -1;
        if (r1 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        VideoSectionInfo r3 = o.i(r1);
        if (r3 == null) goto L24;
        Integer r4 = r3.getMWidth();
        Integer r5 = r3.getMHeight();
        if (r4 != null) goto L11;
    L23:
        r2 = Integer.valueOf(r2).intValue();
        goto L24
    L11:
        if (r4.intValue() == 0) goto L23;
        if (r5 == null) goto L23;
        if (r5.intValue() == 0) goto L23;
        int r6 = this.q.getWidth();
        int r7 = this.q.getHeight();
        if (r6 == 0) goto L19;
        if (r7 == 0) goto L19;
    L20:
        float r8 = r6;
        float r9 = (r7 * 1.0f) / r8;
        float r10 = (r5.intValue() * 1.0f) / r4.intValue();
        if (r10 <= r9) goto L23;
        r2 = (int) (r8 * r10);
    L19:
        r6 = a1.f().m();
        r7 = a1.f().e();
    L24:
        this.v = r2;
        g0();
        r0.u(this);
        r0.h(new f(this));
        r0.t(new g(this));
        r0.f(new d(this, r0));
        r0.l(100, true);
    L25:
        m.l("VideoDetailHolder", "onShown " + this.t, new Object[0]);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void y(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        VideoDetailPostInfoView r4 = this.f;
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.f0(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void z(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        VideoDetailPostInfoView r4 = this.f;
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.setTextSection(r0);
    }
}
