package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkRankingListItem extends com.yy.appbase.ui.adapter.b<com.yy.hiyo.channel.plugins.audiopk.databinding.h, com.yy.hiyo.pk.base.audio.bean.a> {

    @NotNull
    public static final a f = null;
    private final boolean c;

    @NotNull
    private final Function2<com.yy.hiyo.pk.base.audio.bean.a, Boolean, Unit> d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkRankingListItem$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<LayoutInflater, ViewGroup, Boolean, com.yy.hiyo.channel.plugins.audiopk.databinding.h> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(3, com.yy.hiyo.channel.plugins.audiopk.databinding.h.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/channel/plugins/audiopk/databinding/LayoutChannelAudioPkRankingItemBinding;", 0);
        }

        @NotNull
        public final com.yy.hiyo.channel.plugins.audiopk.databinding.h invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return com.yy.hiyo.channel.plugins.audiopk.databinding.h.c(r2, r3, r4);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.h invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
            return invoke(r1, r2, r3.booleanValue());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkRankingListItem$a$a, reason: collision with other inner class name */
        public static final class C1546a extends BaseItemBinder<com.yy.hiyo.pk.base.audio.bean.a, PkRankingListItem> {
            final /* synthetic */ boolean b;
            final /* synthetic */ Function2<com.yy.hiyo.pk.base.audio.bean.a, Boolean, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            C1546a(boolean r1, Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r2) {
                this.b = r1;
                this.c = r2;
            }

            private final int q(boolean r2) {
                if (r2 == true) goto L4;
            L5:
                if (r2 == false) goto L7;
            L9:
                return R.drawable.audio_pk_icon_right_top1;
            L7:
                if (e0.i() == false) goto L9;
            L8:
                return R.drawable.audio_pk_icon_left_top1;
            L4:
                if (e0.i() == false) goto L8;
                goto L5
            }

            private final int r(boolean r2) {
                if (r2 == true) goto L4;
            L5:
                if (r2 == false) goto L7;
            L9:
                return R.drawable.audio_pk_icon_right_top2;
            L7:
                if (e0.i() == false) goto L9;
            L8:
                return R.drawable.audio_pk_icon_left_top2;
            L4:
                if (e0.i() == false) goto L8;
                goto L5
            }

            private final int s(boolean r2) {
                if (r2 == true) goto L4;
            L5:
                if (r2 == false) goto L7;
            L9:
                return R.drawable.audio_pk_icon_right_top3;
            L7:
                if (e0.i() == false) goto L9;
            L8:
                return R.drawable.audio_pk_icon_left_top3;
            L4:
                if (e0.i() == false) goto L8;
                goto L5
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                t((PkRankingListItem) r1, (com.yy.hiyo.pk.base.audio.bean.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return u(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.pk.base.audio.bean.a r2) {
                t((PkRankingListItem) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return u(r1, r2);
            }

            protected void t(@NotNull PkRankingListItem r6, @NotNull com.yy.hiyo.pk.base.audio.bean.a r7) {
                Intrinsics.checkNotNullParameter(r6, "holder");
                Intrinsics.checkNotNullParameter(r7, "item");
                super.l(r6, r7);
                if (c(r6) != 0) goto L5;
                r6.s().f.setVisibility(0);
            L6:
                int r0 = c(r6);
                if (r0 == 0) goto L27;
                if (r0 != 1) goto L10;
                r6.s().c.setBorderColor(x0.b(R.color.color_D7E1EB));
                if (this.b == false) goto L26;
                r6.s().f.setVisibility(0);
                RecycleImageView r8 = r6.s().f;
                int r1 = r(true);
            L30:
                r8.setImageResource(r1);
                r6.s().b.setVisibility(8);
                return;
            L26:
                r6.s().f.setVisibility(8);
                r6.s().b.setVisibility(0);
                RecycleImageView r9 = r6.s().b;
                int r10 = r(false);
            L32:
                r9.setImageResource(r10);
                return;
            L10:
                if (r0 != 2) goto L12;
                r6.s().c.setBorderColor(x0.b(R.color.color_DE8C73));
                if (this.b == false) goto L22;
                r6.s().f.setVisibility(0);
                r8 = r6.s().f;
                r1 = s(true);
                goto L30
            L22:
                r6.s().f.setVisibility(8);
                r6.s().b.setVisibility(0);
                r9 = r6.s().b;
                r10 = s(false);
                goto L32
            L12:
                if (r0 != 3) goto L36;
                r6.s().f.setVisibility(0);
                r6.s().b.setVisibility(8);
                int r11 = r7.d();
                int r2 = TeamTheme.TEAM_THEME_ICE.getValue();
                CircleImageView r12 = r6.s().c;
                if (r11 != r2) goto L17;
                int r13 = R.color.color_285783;
            L18:
                r12.setBorderColor(x0.b(r13));
                return;
            L17:
                r13 = R.color.color_6C282F;
                goto L18
            L36:
                return;
            L27:
                r6.s().c.setBorderColor(x0.b(R.color.color_F9E395));
                if (this.b == false) goto L31;
                r6.s().f.setVisibility(0);
                r8 = r6.s().f;
                r1 = q(true);
                goto L30
            L31:
                r6.s().f.setVisibility(8);
                r6.s().b.setVisibility(0);
                r9 = r6.s().b;
                r10 = q(false);
                goto L32
            L5:
                r6.s().f.setVisibility(4);
                goto L6
            }

            @NotNull
            protected PkRankingListItem u(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                return new PkRankingListItem(r4, r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.base.audio.bean.a, PkRankingListItem> a(boolean r2, @NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "listener");
            return new C1546a(r2, r3);
        }
    }

    static {
        f = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PkRankingListItem(@NotNull LayoutInflater r2, @NotNull ViewGroup r3, boolean r4, @NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r2, r3, AnonymousClass1.INSTANCE);
        this.c = r4;
        this.d = r5;
        CircleImageView r6 = s().c;
        if (r6 == null) goto L7;
        r6.setBorderWidth(w0.d(1.0f));
        return;
    }

    public static /* synthetic */ void t(PkRankingListItem r0, com.yy.hiyo.pk.base.audio.bean.a r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void v(PkRankingListItem r0, com.yy.hiyo.pk.base.audio.bean.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.d.invoke(r1, Boolean.valueOf(r0.c));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((com.yy.hiyo.pk.base.audio.bean.a) r1);
    }

    public void u(@NotNull final com.yy.hiyo.pk.base.audio.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        CircleImageView r0 = s().c;
        if (r0 == null) goto L5;
        r0.setImageBitmap(null);
        com.yy.base.imageloader.g.R(s().c, r5.a() + x1.t(75, true), R.drawable.audio_pk_ranking_empty);
    L5:
        CircleImageView r1 = s().c;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new n(this, r5));
        return;
    }
}
