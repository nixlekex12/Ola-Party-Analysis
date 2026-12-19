package com.yy.hiyo.ktvtool.list.songlist.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends BaseItemBinder.ViewHolder<KTVRoomSongInfo> {

    @NotNull
    public static final a p = null;

    @NotNull
    private final com.yy.hiyo.ktvtool.list.songlist.holder.b b;

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.b c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYImageView i;

    @NotNull
    private final YYImageView j;

    @NotNull
    private final YYImageView k;

    @NotNull
    private final SVGAImageView l;

    @NotNull
    private final CircleImageView m;

    @NotNull
    private final ConstraintLayout n;

    @NotNull
    private final View o;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.songlist.holder.e$a$a, reason: collision with other inner class name */
        public static final class C1998a extends BaseItemBinder<KTVRoomSongInfo, e> {
            final /* synthetic */ com.yy.hiyo.ktvtool.list.songlist.holder.b b;
            final /* synthetic */ com.yy.hiyo.ktvtool.base.common.b c;

            C1998a(com.yy.hiyo.ktvtool.list.songlist.holder.b r1, com.yy.hiyo.ktvtool.base.common.b r2) {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_song_list_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new e(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<KTVRoomSongInfo, e> a(@NotNull com.yy.hiyo.ktvtool.list.songlist.holder.b r2, @NotNull com.yy.hiyo.ktvtool.base.common.b r3) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            Intrinsics.checkNotNullParameter(r3, "handler");
            return new C1998a(r2, r3);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            if (e.u(this.a) == null) goto L6;
            e.u(this.a).A();
            return;
        }
    }

    static {
        p = new a(null);
    }

    public e(@NotNull View r2, @NotNull com.yy.hiyo.ktvtool.list.songlist.holder.b r3, @NotNull com.yy.hiyo.ktvtool.base.common.b r4) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "listener");
        Intrinsics.checkNotNullParameter(r4, "handler");
        super(r2);
        this.b = r3;
        this.c = r4;
        View r5 = this.itemView.findViewById(R.id.tv_bottom);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_bottom)");
        this.d = (YYTextView) r5;
        View r6 = this.itemView.findViewById(R.id.tv_number);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tv_number)");
        YYTextView r7 = (YYTextView) r6;
        this.f = r7;
        View r8 = this.itemView.findViewById(R.id.iv_delete);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.iv_delete)");
        this.i = (YYImageView) r8;
        View r9 = this.itemView.findViewById(R.id.iv_set_top);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.iv_set_top)");
        this.j = (YYImageView) r9;
        View r10 = this.itemView.findViewById(R.id.iv_sort);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.iv_sort)");
        this.k = (YYImageView) r10;
        View r11 = this.itemView.findViewById(R.id.civ_cover);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.civ_cover)");
        this.m = (CircleImageView) r11;
        View r12 = this.itemView.findViewById(R.id.tv_singer);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.tv_singer)");
        this.h = (YYTextView) r12;
        View r13 = this.itemView.findViewById(R.id.tv_song_title);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.tv_song_title)");
        this.g = (YYTextView) r13;
        View r14 = this.itemView.findViewById(R.id.svga_playing);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.svga_playing)");
        this.l = (SVGAImageView) r14;
        View r15 = this.itemView.findViewById(R.id.cl_btn_container);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.cl_btn_container)");
        this.n = (ConstraintLayout) r15;
        View r16 = this.itemView.findViewById(R.id.tv_line);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.tv_line)");
        this.o = r16;
        FontUtils.d(r7, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public static /* synthetic */ void s(e r0, KTVRoomSongInfo r1, View r2) {
        x(r0, r1, r2);
    }

    public static /* synthetic */ void t(e r0, KTVRoomSongInfo r1, View r2) {
        y(r0, r1, r2);
    }

    public static final /* synthetic */ SVGAImageView u(e r0) {
        return r0.l;
    }

    private static final void x(e r0, KTVRoomSongInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$songInfo");
        r0.b.s2(r1);
    }

    private static final void y(e r0, KTVRoomSongInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$songInfo");
        r0.b.b1(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(KTVRoomSongInfo r1) {
        w(r1);
    }

    @NotNull
    public final SVGAImageView v() {
        return this.l;
    }

    public void w(@NotNull final KTVRoomSongInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "songInfo");
        super.setData(getData());
        this.f.setText(String.valueOf(getPosition() + 1));
        g.Q(this.m, r9.getAvatar() + x1.s(75));
        if (r9.getSongName() != null) goto L5;
        String r1 = "";
    L6:
        StringBuilder r0 = new StringBuilder(r1);
        r0.append(" - ");
        r0.append(r9.getOriginalSinger());
        Intrinsics.checkNotNullExpressionValue(r0, "StringBuilder(if (songIn…Info.getOriginalSinger())");
        this.g.setText(r0.toString());
        this.h.setText(r9.getNick());
        if (r9.getStatus() == 1) goto L13;
        if (r9.getStatus() == 2) goto L13;
        if (r9.getStatus() == 0) goto L13;
    L16:
        if (this.c.g().isKTVPlayManager(com.yy.appbase.account.b.n()) == false) goto L22;
        this.l.setVisibility(8);
        this.l.I();
        this.n.setVisibility(0);
        this.i.setVisibility(0);
        this.k.setVisibility(0);
        if (getPosition() != 1) goto L20;
        YYImageView r2 = this.j;
    L24:
        r2.setVisibility(8);
    L26:
        this.j.setOnClickListener(new c(this, r9));
        this.i.setOnClickListener(new d(this, r9));
        this.itemView.setBackgroundResource(x0.b(R.color.transparent));
        return;
    L20:
        this.j.setVisibility(0);
        goto L26
    L22:
        if (r9.getUid() != com.yy.appbase.account.b.n()) goto L25;
        this.l.setVisibility(8);
        this.l.I();
        this.n.setVisibility(0);
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        r2 = this.k;
        goto L24
    L25:
        this.l.I();
        this.n.setVisibility(8);
    L13:
        if (getPosition() != 0) goto L16;
        this.l.setVisibility(0);
        this.n.setVisibility(0);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        i.l(this.l, "playing_wave.svga", new b(this));
        goto L26
    L5:
        r1 = r9.getSongName();
        goto L6
    }

    public final void z(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.itemView;
        int r0 = R.drawable.icon_ktv_song_list_item_bg;
    L5:
        r3.setBackgroundResource(r0);
        return;
    L4:
        r3 = this.itemView;
        r0 = x0.b(R.color.transparent);
        goto L5
    }
}
