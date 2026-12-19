package com.hago.android.discover.modules.party;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.DiscoverTabScene;
import com.hago.android.discover.data.DiscoverStatusType;
import com.hago.android.discover.data.g;
import com.hago.android.discover.databinding.k;
import com.hago.android.discover.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.advance.e;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.f;
import com.yy.weight.textview.MarqueeTextView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverPartyVH extends BaseItemBinder.ViewHolder<g> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final k b;

    @NotNull
    private final DiscoverTabScene c;
    private final int d;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.party.DiscoverPartyVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0401a extends BaseItemBinder<g, DiscoverPartyVH> {
            final /* synthetic */ DiscoverTabScene b;

            C0401a(DiscoverTabScene r1) {
                this.b = r1;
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
            protected DiscoverPartyVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                k r8 = k.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…verPartyBinding::inflate)");
                return new DiscoverPartyVH(r8, this.b);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = k.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<g, DiscoverPartyVH> a(@NotNull DiscoverTabScene r2) {
            Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
            return new C0401a(r2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[DiscoverStatusType.values().length];
            r0[DiscoverStatusType.MIC.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[DiscoverStatusType.FAN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L29:
            r0[DiscoverStatusType.CHARM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L23:
            r0[DiscoverStatusType.RANK_LIST.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L8:
            a = r0;
            int[] r1 = new int[DiscoverTabScene.values().length];
            r1[DiscoverTabScene.HOME_DISCOVER_TAB.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L25:
            r1[DiscoverTabScene.MASTER_SQUARE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L11:
            b = r1;
        }
    }

    static {
        k = new a(null);
    }

    public DiscoverPartyVH(@NotNull k r13, @NotNull DiscoverTabScene r14) {
        Intrinsics.checkNotNullParameter(r13, "viewBinding");
        Intrinsics.checkNotNullParameter(r14, UserInfoKS.kvo_scene);
        super(r13.b());
        this.b = r13;
        this.c = r14;
        int r15 = (a1.f().m() - w0.d(40.0f)) / 2;
        this.d = r15;
        int r0 = (r15 * 196) / 160;
        this.f = r0;
        int r1 = w0.k(r15);
        this.g = r1;
        this.h = (r1 * TJ.FLAG_FORCESSE3) / 160;
        this.i = w0.d(20.0f);
        int r2 = w0.d(75.0f);
        this.j = r2;
        ViewGroup.LayoutParams r3 = r13.b().getLayoutParams();
        r3.width = r15;
        r3.height = r0;
        ViewGroup.LayoutParams r16 = r13.d.getLayoutParams();
        r16.width = r2;
        r16.height = r2;
        r13.i.setMarquee(true);
        r13.i.b();
        com.yy.weight.extensions.k.k(r13.b, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r13.b(), 0, new AnonymousClass4(this), 1, null);
    }

    private final void A(List<com.hago.android.discover.data.k> r10) {
        if (r10.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L7:
        if (r11.hasNext() == false) goto L35;
        com.hago.android.discover.data.k r1 = (com.hago.android.discover.data.k) r11.next();
        int r2 = b.a[r1.a().ordinal()];
        if (r2 != 1) goto L11;
        int r3 = R.drawable.icon_discover_status_in_seat;
        String r4 = x0.l(R.string.text_in_seat_time, new Object[]{Long.valueOf(w(r1.b()))});
        String r5 = "getString(R.string.text_…InSeatTime(status.value))";
    L32:
        Intrinsics.checkNotNullExpressionValue(r4, r5);
        SpannableStringBuilder r6 = x(r3, r4);
    L33:
        if (r6 == null) goto L7;
        r0.add(r6);
        goto L7
    L11:
        if (r2 != 2) goto L13;
        r3 = R.drawable.icon_discover_status_fans;
        r4 = x0.l(R.string.text_new_fans, new Object[]{Long.valueOf(r1.b())});
        r5 = "getString(R.string.text_new_fans, status.value)";
        goto L32
    L13:
        if (r2 != 3) goto L15;
        r3 = R.drawable.icon_discover_status_charm;
        r4 = x0.l(R.string.text_new_charm, new Object[]{v(r1.b())});
        r5 = "getString(R.string.text_…attedCharm(status.value))";
        goto L32
    L15:
        if (r2 == 4) goto L17;
        r6 = null;
        goto L33
    L17:
        long r7 = r1.b();
        if (r7 != 1) goto L21;
        r4 = x0.l(R.string.text_discover_topped, new Object[]{x0.k(R.string.title_discover_game_master)});
    L26:
        r3 = R.drawable.icon_discover_status_topped;
        r5 = "text";
        goto L32
    L21:
        if (r7 != 2) goto L24;
        r4 = x0.l(R.string.text_discover_topped, new Object[]{x0.k(R.string.title_discover_party_master)});
        goto L26
    L24:
        if (r7 != 3) goto L28;
        r4 = x0.l(R.string.text_discover_topped, new Object[]{x0.k(R.string.title_discover_ktv_master)});
        goto L26
    L28:
        throw new IllegalStateException("error rank list type.");
    L35:
        Context r8 = this.b.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "viewBinding.root.context");
        e r12 = new e(r8);
        r12.j(r.X0(r0));
        this.b.k.setMarqueeFactory(r12);
    }

    private final void B(String r5) {
        if (Intrinsics.c(r5, "pickme") == false) goto L5;
        DyResLoader r6 = DyResLoader.a;
        YYSvgaImageView r1 = this.b.h;
        d r2 = com.hago.android.discover.a.d;
        Intrinsics.checkNotNullExpressionValue(r2, "svga_discover_pick_me_room");
        r6.m(r1, r2, true);
        MarqueeTextView r7 = this.b.i;
        int r0 = R.string.text_discover_pick_me_room;
    L6:
        r7.setText(x0.k(r0));
        return;
    L5:
        DyResLoader r8 = DyResLoader.a;
        YYSvgaImageView r3 = this.b.h;
        d r4 = com.hago.android.discover.a.a;
        Intrinsics.checkNotNullExpressionValue(r4, "svga_discover_chat_room");
        r8.m(r3, r4, true);
        r7 = this.b.i;
        r0 = R.string.text_discover_chat_room;
        goto L6
    }

    public static final /* synthetic */ void s(DiscoverPartyVH r0, g r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void t(DiscoverPartyVH r0, g r1) {
        r0.y(r1);
    }

    private final void u(g r8) {
        DiscoverTabScene r0 = this.c;
        int r1 = b.b[r0.ordinal()];
        if (r1 != 1) goto L5;
        EntryInfo r2 = new EntryInfo(FirstEntType.DISCOVER_TAB, "3", null, 4, null);
    L10:
        EnterParam r3 = EnterParam.of(r8.a()).Z(202).a0(r2).e0(false).Y(r8.f().uid).V();
        ((t) ServiceManagerProxy.getService(t.class)).zd(r3);
        if (this.c != DiscoverTabScene.HOME_DISCOVER_TAB) goto L14;
        o.a.s(r8.b());
        return;
    L14:
        return;
    L5:
        if (r1 != 2) goto L8;
        r2 = new EntryInfo(FirstEntType.DISCOVER_TAB, "4", "2");
        goto L10
    L8:
        throw new NoWhenBranchMatchedException();
    }

    private final String v(long r4) {
        if (r4 < 1000) goto L7;
        double r5 = new BigDecimal(r4 / 1000.0d).setScale(1, RoundingMode.HALF_UP).doubleValue();
        StringBuilder r0 = new StringBuilder();
        r0.append(r5);
        r0.append('k');
        return r0.toString();
    L7:
        return String.valueOf(r4);
    }

    private final long w(long r4) {
        long r5 = r4 / ((long) 60);
        if (r5 > 0) goto L7;
        return 1;
    L7:
        return r5;
    }

    private final SpannableStringBuilder x(@DrawableRes int r6, String r7) {
        ChainSpan r0 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        int r1 = this.i;
        IChainSpan r8 = r0.q(r6, com.yy.weight.span.d.a(r1, r1), com.yy.weight.span.c.f().h(w0.d(2.0f)));
        f r2 = f.d().c(x0.b(R.color.color_050505)).e(11);
        Intrinsics.checkNotNullExpressionValue(r2, "of().color(ResourceUtils…r.color_050505)).size(11)");
        return r8.w(r7, new Object[]{r2}).l();
    }

    private final void y(g r6) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r6.f().uid));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.w()));
        DiscoverTabScene r1 = this.c;
        DiscoverTabScene r2 = DiscoverTabScene.HOME_DISCOVER_TAB;
        if (r1 != r2) goto L5;
        r0.setDiscoverTabBlockType(2);
        r0.setDiscoverTabBlockItemIndex(Integer.valueOf(r6.b()));
    L5:
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
        if (this.c != r2) goto L9;
        o.a.r(r6.b());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        this.b.k.stopFlipping();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        this.b.k.startFlipping();
        if (this.c != DiscoverTabScene.HOME_DISCOVER_TAB) goto L6;
        o.a.t(getData().b());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(g r1) {
        z(r1);
    }

    public void z(@NotNull g r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.base.imageloader.g.D(this.b.f, r6.c(), this.g, this.h, R.drawable.icon_default_photo);
        com.yy.base.imageloader.g.D(this.b.d, r6.f().avatar, 75, 75, R.drawable.icon_avatar_default_male);
        if (com.yy.appbase.extensions.f.n(r6.f(), false, 1, null) == false) goto L5;
        RecycleImageView r0 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.sexIv");
        com.yy.weight.extensions.k.J(r0);
    L10:
        this.b.g.setText(r6.f().nick);
        A(r6.e());
        B(r6.d());
        return;
    L5:
        RecycleImageView r1 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.sexIv");
        com.yy.weight.extensions.k.Y(r1);
        if (r6.f().sex != 0) goto L8;
        int r2 = R.drawable.icon_discover_female;
    L9:
        this.b.j.setImageResource(r2);
        goto L10
    L8:
        r2 = R.drawable.icon_discover_male;
        goto L9
    }
}
