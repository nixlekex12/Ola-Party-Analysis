package com.duowan.hiyo.dress.innner.business.page.guide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import biz.SourceEntry;
import com.duowan.hiyo.dress.databinding.g2;
import com.duowan.hiyo.dress.databinding.h2;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b3;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.t;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundedImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetV5AllLabelsReq;
import net.ihago.room.api.rrec.GetV5AllLabelsRes;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import net.ihago.room.api.rrec.QuickMatchOne4ClientRes;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.api.rrec.RoomTabItemExtra;
import net.ihago.room.api.rrec.V5Label;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NotifyDataSetChanged", "ViewConstructor"})
@SourceDebugExtension
public final class DressSaveGuideView extends YYRelativeLayout {

    @NotNull
    public static final c k = null;

    @Nullable
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.page.guide.c c;

    @NotNull
    private final String d;

    @NotNull
    private final String f;

    @NotNull
    private final DressGuideLabelData g;

    @NotNull
    private final g2 h;

    @NotNull
    private final RecyclerView.Adapter<d> i;

    @NotNull
    private List<RoomTabItem> j;

    public static final class DressGuideLabelData extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;

        @KvoFieldAnnotation(name = "labelList")
        @NotNull
        private List<V5Label> labelList;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public DressGuideLabelData() {
            this.labelList = r.m();
        }

        @NotNull
        public final List<V5Label> getLabelList() {
            return this.labelList;
        }

        public final void setLabelList(@NotNull List<V5Label> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            setValue("labelList", r2);
        }
    }

    public static final class a extends RecyclerView.Adapter<d> {
        final /* synthetic */ Context i;
        final /* synthetic */ DressSaveGuideView j;

        a(Context r1, DressSaveGuideView r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return DressSaveGuideView.c0(this.j).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((d) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull d r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.y((RoomTabItem) DressSaveGuideView.c0(this.j).get(r3));
        }

        @NotNull
        public d s(@NotNull ViewGroup r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "parent");
            h2 r1 = h2.c(LayoutInflater.from(this.i), r8, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …  false\n                )");
            return new d(r1, DressSaveGuideView.b0(this.j), DressSaveGuideView.d0(this.j), DressSaveGuideView.Y(this.j), DressSaveGuideView.Z(this.j), DressSaveGuideView.f0(this.j));
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            int r7 = r5.getChildLayoutPosition(r4);
            int r8 = w0.d(3.0f);
            if (r7 != 0) goto L5;
        L7:
            float r9 = 10;
        L8:
            r3.set(r8, w0.d(r9), w0.d(3.0f), w0.d(3));
            return;
        L5:
            if (r7 == 1) goto L7;
            r9 = 3;
            goto L8
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    private static final class d extends RecyclerView.a0 {

        @NotNull
        private final h2 b;

        @NotNull
        private final com.duowan.hiyo.dress.innner.business.page.guide.c c;

        @Nullable
        private final String d;

        @Nullable
        private final String f;

        @NotNull
        private final String g;
        private final double h;

        @Nullable
        private RoomTabItem i;

        public static final class a implements EnterParam.d {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onError(int r3, @Nullable String r4) {
                m.l("DressSaveGuideView", "item enter error code: " + r3 + ", info: " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onSuccess() {
                m.l("DressSaveGuideView", "item enter onSuccess", new Object[0]);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_enter_success").p("room_id", d.u(this.a)).p("game_id", d.v(this.a)).p("save_source", d.w(this.a)).p("enter_source", "1"));
            }
        }

        public d(@NotNull h2 r3, @NotNull DressGuideLabelData r4, @NotNull com.duowan.hiyo.dress.innner.business.page.guide.c r5, @Nullable String r6, @Nullable String r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r3, "mBinding");
            Intrinsics.checkNotNullParameter(r4, "labelData");
            Intrinsics.checkNotNullParameter(r5, "mListener");
            Intrinsics.checkNotNullParameter(r8, "mSaveSource");
            super(r3.b());
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.f = r7;
            this.g = r8;
            double r9 = ((double) ((a1.f().m() - (w0.d(7.0f) * 2)) - (w0.d(3.0f) * 3))) * 0.5d;
            this.h = r9;
            r3.b.setLabelData(r4);
            RoundedImageView r10 = r3.d;
            Intrinsics.checkNotNullExpressionValue(r10, "mBinding.vdsgiCoverView");
            ViewGroup.LayoutParams r11 = r10.getLayoutParams();
            if (r11 == null) goto L14;
            if (r9 <= 0.0d) goto L7;
            int r12 = (int) r9;
        L8:
            r11.height = r12;
            r10.setLayoutParams(r11);
            FontUtils.d(r3.n, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
            FontUtils.d(r3.k, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
            FontUtils.d(r3.l, FontUtils.b(FontUtils.FontType.HagoNumber));
            RoomTabItem r13 = this.i;
            if (r13 == null) goto L11;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_recommand_expose").p("room_id", r13.id).p("game_id", r13.gameid).p("mic_num", String.valueOf(r13.uid_on_game_seat.size())).p("owner_uid", String.valueOf(r13.on_seat_num)));
        L11:
            this.itemView.setOnClickListener(new h(this));
            return;
        L7:
            r12 = w0.d(167);
            goto L8
        L14:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }

        public static /* synthetic */ void s(d r0, View r1) {
            t(r0, r1);
        }

        private static final void t(d r7, View r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            RoomTabItem r9 = r7.i;
            if (r9 == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_recommand_click").p("room_id", r9.id).p("game_id", r9.gameid).p("save_source", r7.g).p("mic_num", String.valueOf(r9.uid_on_game_seat.size())).p("owner_uid", String.valueOf(r9.on_seat_num)));
            r7.c.b();
            FirstEntType r2 = FirstEntType.DRESS_SAVE_GUIDE;
            if (r7.d != null) goto L7;
            String r1 = "1";
        L8:
            EntryInfo r0 = new EntryInfo(r2, r1, null, 4, null);
            EnterParam r10 = EnterParam.of(r9.id).a0(r0).Z(SourceEntry.SOURCE_ENTRY_NONE.getValue()).W(new a(r7)).V();
            Intrinsics.checkNotNullExpressionValue(r10, "private class DressSaveG…b).load()\n        }\n    }");
            c0 r11 = ServiceManagerProxy.d();
            Intrinsics.e(r11);
            ((t) r11.U(t.class)).zd(r10);
            return;
        L7:
            r1 = "3";
            goto L8
        }

        public static final /* synthetic */ String u(d r0) {
            return r0.d;
        }

        public static final /* synthetic */ String v(d r0) {
            return r0.f;
        }

        public static final /* synthetic */ String w(d r0) {
            return r0.g;
        }

        private final void x(RoomTabItem r9) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_AVATAR_LIST);
            boolean r2 = false;
            if ((r0 instanceof b3) == false) goto L5;
            boolean r1 = ((b3) r0).a().contains(r9.url);
        L6:
            String r3 = r9.video_cover;
            String r4 = "";
            if (r3 != null) goto L10;
            r3 = "";
        L10:
            if (r3.length() != 0) goto L12;
            boolean r5 = true;
        L13:
            if (r5 == false) goto L17;
            r3 = r9.url;
            if (r3 != null) goto L17;
            r3 = "";
        L17:
            String r6 = r9.video_cover;
            Intrinsics.checkNotNullExpressionValue(r6, "data.video_cover");
            if (r6.length() != 0) goto L20;
            boolean r7 = true;
        L22:
            if (r7 == false) goto L24;
        L27:
            char r8 = 2;
        L28:
            if (r8 != 2) goto L32;
            if (r1 == true) goto L32;
            String r10 = r9.url;
        L33:
            RoundedImageView r11 = this.b.d;
            if (r10 == null) goto L38;
            r4 = r10;
        L38:
            if (r4.length() != 0) goto L40;
            r2 = true;
        L40:
            if (r2 == true) goto L43;
            r3 = r4;
        L43:
            com.yy.base.imageloader.g.s0(r11, r3).y(o.s((int) (((double) a1.f().m()) * 0.5d), true), o.s((int) (((double) a1.f().m()) * 0.5d), true)).p(R.drawable.shape_vdsgi_bg_e2e5eb).m();
            return;
        L32:
            r10 = r3;
            goto L33
        L24:
            if (r9.video_cover.equals(r9.backup_cover) == true) goto L27;
            r8 = 1;
            goto L28
        L20:
            r7 = false;
            goto L22
        L12:
            r5 = false;
            goto L13
        L5:
            r1 = false;
            goto L6
        }

        private final void z(RecycleImageView r4, String r5) {
            g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
            if (r0 == null) goto L7;
            UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
            if (r1 == null) goto L7;
            String r2 = r1.country;
        L8:
            if (r2 != null) goto L11;
            r2 = "";
        L11:
            if (com.yy.appbase.util.r.a(r2, r5) == false) goto L15;
            String r6 = GlobalNationManager.a.f(r5);
            if (CommonExtensionsKt.k(r6) == false) goto L15;
            r4.setVisibility(0);
            int r3 = com.yy.appbase.f.c;
            com.yy.base.imageloader.g.C(r4, r6, r3, r3);
            return;
        L15:
            r4.setVisibility(8);
            return;
        L7:
            r2 = null;
            goto L8
        }

        public final void y(@NotNull RoomTabItem r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            this.i = r8;
            RecycleImageView r0 = this.b.h;
            Intrinsics.checkNotNullExpressionValue(r0, "mBinding.vdsgiIvFlag");
            String r1 = r8.owner_country;
            String r2 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            z(r0, r1);
            x(r8);
            this.b.l.setText(String.valueOf(r8.player_num));
            this.b.n.setText(r8.name);
            RoomTabItemExtra r3 = r8.extra;
            String r4 = null;
            if (r3 == null) goto L8;
            String r5 = r3.nearby_avatar;
        L9:
            if (r5 != null) goto L11;
            r5 = "";
        L11:
            boolean r6 = false;
            if (r5.length() != 0) goto L14;
            boolean r7 = true;
        L15:
            if (r7 == false) goto L19;
            r5 = r8.url;
            if (r5 != null) goto L19;
            r5 = "";
        L19:
            CircleImageView r9 = this.b.f;
            Intrinsics.checkNotNullExpressionValue(r9, "mBinding.vdsgiImgAvatar");
            k.s(r9, r5);
            float r10 = 20;
            com.yy.base.imageloader.g.s0(this.b.f, r5).y(o.s(w0.d(r10), true), o.s(w0.d(r10), true)).p(R.drawable.icon_avatar_default_female).m();
            YYTextView r11 = this.b.k;
            RoomTabItemExtra r12 = r8.extra;
            if (r12 == null) goto L22;
            r4 = r12.nearby_nickname;
        L22:
            if (r4 != null) goto L25;
            r4 = "";
        L25:
            if (r4.length() != 0) goto L27;
            boolean r13 = true;
        L28:
            if (r13 == false) goto L34;
            String r14 = r8.nick_name;
            if (r14 == null) goto L33;
            r2 = r14;
        L33:
            r4 = r2;
        L34:
            r11.setText(r4);
            DressSaveGuideChannelListLabelView r15 = this.b.b;
            Long r16 = r8.v5_label_id;
            Intrinsics.checkNotNullExpressionValue(r16, "data.v5_label_id");
            r15.X(r16.longValue());
            String r17 = r8.rec_reason.msg;
            Intrinsics.checkNotNullExpressionValue(r17, "data.rec_reason.msg");
            if (r17.length() != 0) goto L37;
            boolean r18 = true;
        L39:
            if (r18 == false) goto L41;
            YYTextView r19 = this.b.m;
            Intrinsics.checkNotNullExpressionValue(r19, "mBinding.vdsgiTvReasion");
            k.E(r19);
        L42:
            String r20 = r8.rec_reason.icon;
            Intrinsics.checkNotNullExpressionValue(r20, "data.rec_reason.icon");
            if (r20.length() != 0) goto L46;
            r6 = true;
        L46:
            if (r6 == false) goto L48;
            RecycleImageView r21 = this.b.g;
            Intrinsics.checkNotNullExpressionValue(r21, "mBinding.vdsgiImgReasion");
            k.E(r21);
            return;
        L48:
            RecycleImageView r22 = this.b.g;
            Intrinsics.checkNotNullExpressionValue(r22, "mBinding.vdsgiImgReasion");
            k.Y(r22);
            RecycleImageView r23 = this.b.g;
            Intrinsics.checkNotNullExpressionValue(r23, "mBinding.vdsgiImgReasion");
            k.s(r23, r8.rec_reason.icon);
            return;
        L41:
            YYTextView r24 = this.b.m;
            Intrinsics.checkNotNullExpressionValue(r24, "mBinding.vdsgiTvReasion");
            k.Y(r24);
            this.b.m.setText(r8.rec_reason.msg);
            goto L42
        L37:
            r18 = false;
            goto L39
        L27:
            r13 = false;
            goto L28
        L14:
            r7 = false;
            goto L15
        L8:
            r5 = null;
            goto L9
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<QuickMatchOne4ClientRes> {
        final /* synthetic */ DressSaveGuideView g;
        final /* synthetic */ String h;

        public static final class a implements EnterParam.d {
            final /* synthetic */ DressSaveGuideView a;
            final /* synthetic */ String b;

            a(DressSaveGuideView r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onError(int r3, @Nullable String r4) {
                m.l("DressSaveGuideView", "quick match error code: " + r3 + ", info: " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.EnterParam.d
            public void onSuccess() {
                m.l("DressSaveGuideView", "quick match onSuccess", new Object[0]);
                DressSaveGuideView.d0(this.a).b();
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_enter_success").p("room_id", DressSaveGuideView.Y(this.a)).p("game_id", this.b).p("save_source", DressSaveGuideView.f0(this.a)).p("enter_source", "2"));
            }
        }

        e(DressSaveGuideView r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((QuickMatchOne4ClientRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("DressSaveGuideView", "matchChannel onError reason: " + r3 + ", code: " + r4, new Object[0]);
            ToastUtils.n(this.g.getContext(), r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((QuickMatchOne4ClientRes) r1, r2, r4);
        }

        public void x(@NotNull QuickMatchOne4ClientRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.w(r7, r8, r10);
            m.l("DressSaveGuideView", "matchChannel: code=" + r8 + ", msg: " + r10 + ", res: " + com.yy.base.utils.json.a.o(r7), new Object[0]);
            if (com.yy.hiyo.proto.r.u(r8) == true) goto L5;
            ToastUtils.n(this.g.getContext(), r10);
            return;
        L5:
            FirstEntType r1 = FirstEntType.DRESS_SAVE_GUIDE;
            if (DressSaveGuideView.Y(this.g) != null) goto L8;
            String r9 = "2";
        L9:
            EnterParam r11 = EnterParam.of(r7.cid).Z(SourceEntry.SOURCE_ENTRY_NONE.getValue()).a0(new EntryInfo(r1, r9, null, 4, null)).W(new a(this.g, this.h)).V();
            Message r12 = Message.obtain();
            r12.what = com.yy.appbase.a.d.f;
            r12.obj = r11;
            v.r().v(r12);
            return;
        L8:
            r9 = "4";
            goto L9
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetV5AllLabelsRes> {
        final /* synthetic */ DressSaveGuideView g;

        f(DressSaveGuideView r1) {
            this.g = r1;
            super("DressSaveGuideView");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetV5AllLabelsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("DressSaveGuideView", "refreshLabel onError reason: " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetV5AllLabelsRes) r1, r2, r4);
        }

        public void x(@NotNull GetV5AllLabelsRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l("DressSaveGuideView", "refreshLabel onResponse code: " + r4 + ", msg: " + r6, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L6;
            DressGuideLabelData r5 = DressSaveGuideView.b0(this.g);
            List<V5Label> r7 = r3.labels;
            Intrinsics.checkNotNullExpressionValue(r7, "message.labels");
            r5.setLabelList(r7);
            return;
        }
    }

    static {
        k = new c(null);
    }

    public DressSaveGuideView(@NotNull Context r4, @Nullable String r5, @NotNull String r6, @NotNull com.duowan.hiyo.dress.innner.business.page.guide.c r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "mGid");
        Intrinsics.checkNotNullParameter(r7, "mListener");
        Intrinsics.checkNotNullParameter(r8, "mSaveSource");
        Intrinsics.checkNotNullParameter(r9, "showSource");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.f = r9;
        this.g = new DressGuideLabelData();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        g2 r12 = g2.c(r11, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Vie…aveGuideBinding::inflate)");
        this.h = r12;
        this.j = new ArrayList();
        ViewGroup.LayoutParams r13 = r12.j.getLayoutParams();
        r13.height = (w0.f() / 4) * 3;
        r12.j.setLayoutParams(r13);
        r12.d.setOnClickListener(new com.duowan.hiyo.dress.innner.business.page.guide.e(this));
        final com.yy.hiyo.channel.creator.bean.d r14 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(d1.o("key_last_create_3d_fill_in_info"), com.yy.hiyo.channel.creator.bean.d.class);
        r12.g.setOnClickListener(new com.duowan.hiyo.dress.innner.business.page.guide.f(this, r14));
        int r15 = 0;
        if (TextUtils.isEmpty(this.a) == false) goto L10;
    L12:
        YYRelativeLayout r16 = r12.g;
    L13:
        r16.setVisibility(r15);
        if (r14 != null) goto L16;
    L20:
        View r17 = r12.c;
        int r18 = R.drawable.icon_create_my_party_room;
    L21:
        r17.setBackground(x0.e(r18));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_guide_room_expose").p("room_id", this.a).p("game_id", this.b).p("save_source", this.d).p("click_suorce", this.f).p("if_create_bnt", "1"));
        a r19 = new a(r4, this);
        this.i = r19;
        r12.f.addItemDecoration(new b());
        r12.f.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        r12.f.setAdapter(r19);
        i0();
        r12.b.setOnClickListener(new g(this));
        return;
    L16:
        if (TextUtils.isEmpty(r14.c()) == true) goto L20;
        if (TextUtils.isEmpty(r14.b()) == true) goto L20;
        r17 = r12.c;
        r18 = R.drawable.icon_enter_my_party_room;
        goto L21
    L10:
        if (((l) ServiceManagerProxy.getService(l.class)).tm(this.a).t3().S1() == false) goto L12;
        r16 = r12.g;
        r15 = 8;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r20 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r12 = g2.c(r20, this, true);
        goto L7
    }

    public static /* synthetic */ void S(DressSaveGuideView r0, com.yy.hiyo.channel.creator.bean.d r1, View r2) {
        W(r0, r1, r2);
    }

    public static /* synthetic */ void T(DressSaveGuideView r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void U(DressSaveGuideView r0, View r1) {
        V(r0, r1);
    }

    private static final void V(DressSaveGuideView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.g0(r2.b);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_mate_click").p("room_id", r2.a).p("game_id", r2.b).p("save_source", r2.d));
    }

    private static final void W(DressSaveGuideView r3, com.yy.hiyo.channel.creator.bean.d r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.b();
        if (r4 != null) goto L5;
    L9:
        com.yy.hiyo.channel.base.bean.create.a r6 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().g("9").d(new i(r3.a, r3.b, r3.d)).c();
        Message r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.V;
        r7.obj = r6;
        r7.arg1 = 7;
    L10:
        v.r().v(r7);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_generate_click").p("room_id", r3.a).p("game_id", r3.b).p("save_source", r3.d));
        return;
    L5:
        if (TextUtils.isEmpty(r4.c()) == true) goto L9;
        if (TextUtils.isEmpty(r4.b()) == true) goto L9;
        r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.M0;
        Bundle r0 = new Bundle();
        r0.putString("gid", r4.b());
        r0.putBoolean("recommend", true);
        r7.setData(r0);
        goto L10
    }

    private static final void X(DressSaveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.b();
    }

    public static final /* synthetic */ String Y(DressSaveGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ String Z(DressSaveGuideView r0) {
        return r0.b;
    }

    public static final /* synthetic */ DressGuideLabelData b0(DressSaveGuideView r0) {
        return r0.g;
    }

    public static final /* synthetic */ List c0(DressSaveGuideView r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.page.guide.c d0(DressSaveGuideView r0) {
        return r0.c;
    }

    public static final /* synthetic */ String f0(DressSaveGuideView r0) {
        return r0.d;
    }

    private final void g0(String r4) {
        QuickMatchOne4ClientReq r0 = new QuickMatchOne4ClientReq.Builder().match_gid("pub_3d").sex("").source_entry(Integer.valueOf(SourceEntry.SE_QUICK_JOIN.getValue())).gangup_filters(new LinkedHashMap()).build();
        com.yy.hiyo.proto.r.o().M(r0, new e(this, r4));
    }

    private final void i0() {
        GetV5AllLabelsReq r0 = new GetV5AllLabelsReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new f(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0(@NotNull List<RoomTabItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        this.i.notifyDataSetChanged();
    }
}
