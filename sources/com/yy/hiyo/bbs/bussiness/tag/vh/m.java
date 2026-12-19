package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.HagoTvVideoSectionView;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m extends BaseVH<BasePostInfo> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final n2 d;

    @NotNull
    private final String f;

    @NotNull
    private CircleImageView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private YYTextView i;

    @NotNull
    private RecycleImageView j;

    @NotNull
    private HagoTvVideoSectionView k;

    @NotNull
    private View l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.m$a$a, reason: collision with other inner class name */
        public static final class C1158a extends BaseItemBinder<BasePostInfo, m> {
            final /* synthetic */ n2 b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            C1158a(n2 r1, com.yy.appbase.common.event.c r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_bbs_hago_tv, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                m r6 = new m(r5, this.b);
                r6.v(this.c);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<BasePostInfo, m> a(@NotNull com.yy.appbase.common.event.c r2, @NotNull n2 r3) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            Intrinsics.checkNotNullParameter(r3, "dataListListener");
            return new C1158a(r3, r2);
        }
    }

    public static final class b implements IPlayerStateUpdateListener {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.IPlayerStateUpdateListener
        public void G7(int r2) {
            if (r2 != 4) goto L5;
            m.y(this.a);
            return;
        L5:
            m.x(this.a);
        }
    }

    static {
        m = new a(null);
    }

    public m(@NotNull View r3, @NotNull n2 r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "dataListListener");
        super(r3, null, 2, null);
        this.d = r4;
        String r5 = com.yy.base.utils.x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r5, "getCircleThumbnailPostfi…HUMBNAIL_SMALL_SIZE\n    )");
        this.f = r5;
        View r6 = r3.findViewById(R.id.header_view);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.header_view)");
        this.g = (CircleImageView) r6;
        View r7 = r3.findViewById(R.id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_user_name)");
        this.h = (YYTextView) r7;
        View r8 = r3.findViewById(R.id.tv_tag_view);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_tag_view)");
        this.i = (YYTextView) r8;
        View r9 = r3.findViewById(R.id.tv_image);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_image)");
        this.j = (RecycleImageView) r9;
        View r10 = r3.findViewById(R.id.hago_tv_video_section_view);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.…go_tv_video_section_view)");
        this.k = (HagoTvVideoSectionView) r10;
        View r11 = r3.findViewById(R.id.hago_tv_item_shadow);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.hago_tv_item_shadow)");
        this.l = r11;
    }

    private final void A() {
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.i.setVisibility(0);
    }

    private final void B() {
        this.j.setVisibility(8);
        this.k.setVisibility(0);
        this.l.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.i.setVisibility(8);
    }

    private static final void D(m r2, BasePostInfo r3, int r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.appbase.common.event.b r6 = r2.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.b(r3), null, 2, null);
    L5:
        com.yy.hiyo.bbs.b1.a.p1(r3, r4);
    }

    public static /* synthetic */ void w(m r0, BasePostInfo r1, int r2, View r3) {
        D(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void x(m r0) {
        r0.A();
    }

    public static final /* synthetic */ void y(m r0) {
        r0.B();
    }

    private final void z() {
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        this.l.setVisibility(0);
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.i.setVisibility(0);
    }

    public void C(@NotNull final BasePostInfo r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        com.yy.base.imageloader.g.R(this.g, r12.getCreatorAvatar() + this.f, R.drawable.ico_profile_default_avatar);
        this.h.setText(r12.getCreatorNick());
        YYTextView r0 = this.i;
        ArrayList<TagBean> r1 = r12.getMTags();
        boolean r2 = false;
        String r3 = null;
        byte[] r4 = null;
        if (r1 == null) goto L7;
        TagBean r5 = r1.get(0);
        if (r5 == null) goto L7;
        String r6 = r5.getMTvName();
    L8:
        r0.setText(r6);
        final int r7 = this.d.o(r12);
        this.itemView.setOnClickListener(new l(this, r12, r7));
        com.yy.weight.span.d r8 = com.yy.weight.span.d.a(com.yy.base.utils.w0.d(120.0f), com.yy.base.utils.w0.d(160.0f));
        com.yy.hiyo.videorecord.base.a r9 = com.yy.hiyo.bbs.base.b.b(com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r12));
        if (r7 != 0) goto L14;
        A();
        VideoSectionInfo r10 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r12);
        if (r10 == null) goto L13;
        this.k.setData(r10);
    L13:
        this.k.setEventHandler(t());
        this.k.setPostInfo(r12);
        this.k.setPosition(r7);
        this.k.setPlayerStateUpdateListener(new b(this));
    L15:
        if (r9 == null) goto L17;
        byte[] r13 = r9.a();
    L18:
        if (r13 == null) goto L35;
        if (r9 == null) goto L25;
        byte[] r14 = r9.a();
        if (r14 == null) goto L25;
        if (r14.length != 0) goto L25;
        r2 = true;
    L25:
        if (r2 == true) goto L35;
        RecycleImageView r15 = this.j;
        if (r9 == null) goto L30;
        String r11 = r9.c();
    L31:
        String r16 = CommonExtensionsKt.C(r11, 120, 160, false, 4, null);
        if (r9 == null) goto L34;
        r4 = r9.a();
    L34:
        com.yy.base.imageloader.g.Y(r15, r16, r4, r8.a, r8.b);
        return;
    L30:
        r11 = null;
    L35:
        RecycleImageView r17 = this.j;
        if (r9 == null) goto L38;
        String r18 = r9.c();
    L39:
        String r19 = CommonExtensionsKt.C(r18, 120, 160, false, 4, null);
        if (r9 == null) goto L42;
        r3 = r9.b();
    L42:
        com.yy.base.imageloader.g.W(r17, r19, r3, r8.a, r8.b);
        return;
    L38:
        r18 = null;
        goto L39
    L17:
        r13 = null;
        goto L18
    L14:
        z();
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        n2 r0 = this.d;
        BasePostInfo r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        int r2 = r0.o(r1);
        com.yy.hiyo.bbs.b1 r3 = com.yy.hiyo.bbs.b1.a;
        BasePostInfo r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.r1(r4, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((BasePostInfo) r1);
    }
}
