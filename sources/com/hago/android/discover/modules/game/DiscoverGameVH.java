package com.hago.android.discover.modules.game;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hago.android.discover.DiscoverTabScene;
import com.hago.android.discover.data.d;
import com.hago.android.discover.databinding.h;
import com.hago.android.discover.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.extensions.k;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverGameVH extends BaseItemBinder.ViewHolder<d> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final h b;

    @NotNull
    private final DiscoverTabScene c;
    private final int d;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    public static final class a {

        /* JADX INFO: renamed from: com.hago.android.discover.modules.game.DiscoverGameVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0395a extends BaseItemBinder<d, DiscoverGameVH> {
            final /* synthetic */ DiscoverTabScene b;

            C0395a(DiscoverTabScene r1) {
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
            protected DiscoverGameVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                h r8 = h.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…overGameBinding::inflate)");
                return new DiscoverGameVH(r8, this.b);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = h.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<d, DiscoverGameVH> a(@NotNull DiscoverTabScene r2) {
            Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
            return new C0395a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public DiscoverGameVH(@NotNull h r14, @NotNull DiscoverTabScene r15) {
        Intrinsics.checkNotNullParameter(r14, "viewBinding");
        Intrinsics.checkNotNullParameter(r15, UserInfoKS.kvo_scene);
        super(r14.b());
        this.b = r14;
        this.c = r15;
        int r16 = (a1.f().m() - w0.d(40.0f)) / 2;
        this.d = r16;
        int r0 = (r16 * 203) / 160;
        this.f = r0;
        int r1 = w0.k(r16);
        this.g = r1;
        this.h = (r1 * TJ.FLAG_FORCESSE3) / 160;
        int r2 = w0.d(75.0f);
        this.i = r2;
        ViewGroup.LayoutParams r3 = r14.b().getLayoutParams();
        r3.width = r16;
        r3.height = r0;
        ViewGroup.LayoutParams r17 = r14.d.getLayoutParams();
        r17.width = r2;
        r17.height = r2;
        r14.h.setMarquee(true);
        r14.h.b();
        YYTextView r18 = r14.m;
        Intrinsics.checkNotNullExpressionValue(r18, "viewBinding.timeTv");
        k.H(r18);
        YYTextView r19 = r14.o;
        Intrinsics.checkNotNullExpressionValue(r19, "viewBinding.winTv");
        k.H(r19);
        k.k(r14.b, 0, new AnonymousClass3(this), 1, null);
        k.k(r14.b(), 0, new AnonymousClass4(this), 1, null);
    }

    public static final /* synthetic */ void s(DiscoverGameVH r0, d r1) {
        r0.w(r1);
    }

    public static final /* synthetic */ void t(DiscoverGameVH r0, d r1) {
        r0.x(r1);
    }

    private final String u(long r6) {
        if (r6 >= 60) goto L7;
        String r7 = x0.l(R.string.text_discover_play_game_second, new Object[]{Long.valueOf(r6)});
        String r8 = "getString(R.string.text_…r_play_game_second, time)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r7, r8);
        return r7;
    L7:
        if (r6 >= 3600) goto L9;
        r7 = x0.l(R.string.text_discover_play_game_minute, new Object[]{Long.valueOf(r6 / ((long) 60))});
        r8 = "getString(R.string.text_…y_game_minute, time / 60)";
        goto L5
    L9:
        if (r6 >= 3600) goto L11;
        r7 = x0.l(R.string.text_discover_play_game_hour, new Object[]{Long.valueOf(r6 / ((long) BuildConfig.VERSION_CODE))});
        r8 = "getString(R.string.text_…y_game_hour, time / 3600)";
        goto L5
    L11:
        return "-";
    }

    private final String v(float r4) {
        int r5 = (int) (new BigDecimal(r4).setScale(2, RoundingMode.HALF_UP).floatValue() * 100);
        StringBuilder r0 = new StringBuilder();
        r0.append(r5);
        r0.append('%');
        return r0.toString();
    }

    private final void w(d r5) {
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", r5.g().uid);
        r0.putString("im_game_id", r5.c());
        r0.putString("im_game_name", r5.b());
        r0.putInt("im_page_source", 21);
        int r2 = 1;
        r0.putInt("im_panel_type", 1);
        DiscoverTabScene r1 = this.c;
        DiscoverTabScene r3 = DiscoverTabScene.HOME_DISCOVER_TAB;
        if (r1 == r3) goto L6;
        r2 = 2;
    L6:
        r0.putInt("discover_page_type", r2);
        Message r4 = Message.obtain();
        r4.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r4.setData(r0);
        v.r().n(r4);
        if (this.c != r3) goto L10;
        o.a.h(r5.d());
        return;
    }

    private final void x(d r6) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r6.g().uid));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.w()));
        DiscoverTabScene r1 = this.c;
        DiscoverTabScene r2 = DiscoverTabScene.HOME_DISCOVER_TAB;
        if (r1 != r2) goto L5;
        r0.setDiscoverTabBlockType(1);
        r0.setDiscoverTabBlockItemIndex(Integer.valueOf(r6.d()));
    L5:
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
        if (this.c != r2) goto L9;
        o.a.g(r6.d());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        if (this.c != DiscoverTabScene.HOME_DISCOVER_TAB) goto L6;
        o.a.i(getData().d());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(d r1) {
        y(r1);
    }

    public void y(@NotNull d r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        g.D(this.b.i, r6.e(), this.g, this.h, R.drawable.icon_default_photo);
        g.D(this.b.d, r6.g().avatar, 75, 75, R.drawable.icon_avatar_default_male);
        boolean r1 = false;
        if (f.n(r6.g(), false, 1, null) == false) goto L5;
        RecycleImageView r0 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.sexIv");
        k.J(r0);
    L10:
        this.b.j.setText(r6.g().nick);
        this.b.m.setText(u(r6.f()));
        YYTextView r2 = this.b.o;
        if (r6.h() != 0.0f) goto L13;
        r1 = true;
    L13:
        if (r1 == false) goto L15;
        String r3 = "-";
    L16:
        r2.setText(r3);
        g.F(this.b.g, r6.a(), 30, 30, new ColorDrawable(i.e("#E2E5EB")));
        this.b.h.setText(r6.b());
        return;
    L15:
        r3 = v(r6.h());
        goto L16
    L5:
        RecycleImageView r4 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.sexIv");
        k.Y(r4);
        if (r6.g().sex != 0) goto L8;
        int r5 = R.drawable.icon_discover_female;
    L9:
        this.b.k.setImageResource(r5);
        goto L10
    L8:
        r5 = R.drawable.icon_discover_male;
        goto L9
    }
}
