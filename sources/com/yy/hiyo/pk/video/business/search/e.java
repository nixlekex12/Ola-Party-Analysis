package com.yy.hiyo.pk.video.business.search;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.databinding.y;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.StageLv;
import net.ihago.show.api.pk.UserPkStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends BaseItemBinder.ViewHolder<PkUserData> {

    @NotNull
    public static final a f = null;

    @NotNull
    private static String g;

    @NotNull
    private final y b;

    @NotNull
    private final com.yy.hiyo.pk.video.business.search.a c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.search.e$a$a, reason: collision with other inner class name */
        public static final class C2227a extends BaseItemBinder<PkUserData, e> {
            final /* synthetic */ com.yy.hiyo.pk.video.business.search.a b;

            C2227a(com.yy.hiyo.pk.video.business.search.a r1) {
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
            protected e q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                y r4 = y.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new e(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PkUserData, e> a(@NotNull com.yy.hiyo.pk.video.business.search.a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C2227a(r2);
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            e.w(r2);
        }
    }

    static {
        f = new a(null);
        g = "";
    }

    public e(@NotNull y r2, @NotNull com.yy.hiyo.pk.video.business.search.a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        r2.c.setOnClickListener(new c(this));
        r2.j.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void s(e r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(e r0, View r1) {
        v(r0, r1);
    }

    private static final void u(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.pk.video.business.search.a r3 = r1.c;
        PkUserData r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.b(r4);
    }

    private static final void v(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.d(r0.getData());
    }

    public static final /* synthetic */ void w(String r0) {
        g = r0;
    }

    private final void y(int r8) {
        if (r8 != UserPkStatus.USER_PKSTATUS_PKING.getValue()) goto L7;
        String r9 = x0.l(R.string.tips_tittle_other_pking, new Object[]{30});
    L5:
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_tittle_other_pking, 30)");
        z(0, r9, com.yy.base.utils.i.e("#999999"));
        return;
    L7:
        if (r8 != UserPkStatus.USER_PKSTATUS_INVITED.getValue()) goto L10;
        r9 = x0.l(R.string.tips_tittle_other_pking, new Object[]{30});
        goto L5
    L10:
        if (r8 == UserPkStatus.USER_PKSTATUS_INVITING.getValue()) goto L14;
        String r0 = x0.k(R.string.button_pk_invite);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.button_pk_invite)");
        z(R.drawable.shape_bg_ffb717_20dp, r0, -1);
        return;
    }

    private final void z(int r2, String r3, int r4) {
        YYTextView r0 = this.b.j;
        r0.setBackgroundResource(r2);
        r0.setText(r3);
        r0.setTextColor(r4);
    }

    @KvoMethodAnnotation(name = "kvo_pkStageLevel", sourceClass = PkUserData.class, thread = 1)
    public final void onPkStageLevelChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        StageLv r5 = (StageLv) r4.o();
        if (r5 == null) goto L5;
        YYConstraintLayout r1 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkStageLevelLy");
        k.Y(r1);
        RecycleImageView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pkStageLevelIv");
        k.q(r0, r5.icon, 27, 27);
        this.b.i.setText(com.yy.hiyo.pk.video.business.e.a.d(r5));
        return;
    L5:
        YYConstraintLayout r6 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.pkStageLevelLy");
        k.E(r6);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(PkUserData r1) {
        x(r1);
    }

    public void x(@NotNull PkUserData r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        com.yy.base.imageloader.g.Q(this.b.c, com.yy.hiyo.pk.video.business.e.a.e(r9.getAvatar()));
        boolean r3 = false;
        this.b.f.setText(com.yy.hiyo.search.base.d.f(r9.getNick(), g, 0, 4, null));
        if (r9.getVid().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYTextView r1 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.userVid");
        k.E(r1);
    L10:
        com.yy.appbase.nation.a r2 = GlobalNationManager.h(GlobalNationManager.a, r9.getCountryCode(), null, 2, null);
        if (r9.getCountryCode().length() != 0) goto L14;
        r3 = true;
    L14:
        if (r3 == true) goto L20;
        if (r2 == null) goto L20;
        if (Intrinsics.c(com.yy.appbase.account.b.v(), r9.getCountryCode()) == true) goto L20;
        RoundImageView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.flag");
        k.Y(r4);
        com.yy.base.imageloader.g.Q(this.b.b, r2.b());
    L21:
        y(r9.getPkStatus());
        this.d.a();
        this.d.d(r9);
        return;
    L20:
        RoundImageView r5 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.flag");
        k.E(r5);
        goto L21
    L9:
        SpannableStringBuilder r6 = new SpannableStringBuilder().append("ID: ").append(com.yy.hiyo.search.base.d.f(r9.getVid(), g, 0, 4, null));
        this.b.k.setText(r6);
        YYTextView r7 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.userVid");
        k.Y(r7);
        goto L10
    L5:
        r0 = false;
        goto L7
    }
}
