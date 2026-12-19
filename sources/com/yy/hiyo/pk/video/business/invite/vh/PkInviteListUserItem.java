package com.yy.hiyo.pk.video.business.invite.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.StageLv;
import net.ihago.show.api.pk.UserPkStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PkInviteListUserItem extends BaseItemBinder.ViewHolder<PkUserData> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.e b;

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.ui.a c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.PkInviteListUserItem$a$a, reason: collision with other inner class name */
        public static final class C2216a extends BaseItemBinder<PkUserData, PkInviteListUserItem> {
            final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.a b;

            C2216a(com.yy.hiyo.pk.video.business.invite.ui.a r1) {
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
            protected PkInviteListUserItem q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.pk.databinding.e r4 = com.yy.hiyo.pk.databinding.e.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new PkInviteListUserItem(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PkUserData, PkInviteListUserItem> a(@NotNull com.yy.hiyo.pk.video.business.invite.ui.a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C2216a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public PkInviteListUserItem(@NotNull com.yy.hiyo.pk.databinding.e r8, @NotNull com.yy.hiyo.pk.video.business.invite.ui.a r9) {
        Intrinsics.checkNotNullParameter(r8, "binding");
        Intrinsics.checkNotNullParameter(r9, "listener");
        super(r8.b());
        this.b = r8;
        this.c = r9;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        r8.d.setOnClickListener(new q(this));
        com.yy.weight.extensions.k.k(r8.k, 0, new AnonymousClass2(this), 1, null);
    }

    public static /* synthetic */ void s(PkInviteListUserItem r0, View r1) {
        t(r0, r1);
    }

    private static final void t(PkInviteListUserItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.b(r0.getData());
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.a u(PkInviteListUserItem r0) {
        return r0.c;
    }

    private final String v() {
        if (getData().isCarousel() == false) goto L8;
        if (CommonExtensionsKt.k(getData().getRoomAvatar()) == false) goto L8;
        return getData().getRoomAvatar();
    L8:
        return getData().getAvatar();
    }

    private final void x(int r8) {
        if (r8 != UserPkStatus.USER_PKSTATUS_PKING.getValue()) goto L7;
        String r9 = x0.l(R.string.tips_tittle_other_pking, new Object[]{30});
    L5:
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_tittle_other_pking, 30)");
        y(0, r9, com.yy.base.utils.i.e("#999999"));
        return;
    L7:
        if (r8 != UserPkStatus.USER_PKSTATUS_INVITED.getValue()) goto L10;
        r9 = x0.l(R.string.tips_tittle_other_pking, new Object[]{30});
        goto L5
    L10:
        if (r8 == UserPkStatus.USER_PKSTATUS_INVITING.getValue()) goto L14;
        String r0 = x0.k(R.string.button_pk_invite);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.button_pk_invite)");
        y(R.drawable.shape_bg_ffb717_20dp, r0, -1);
        return;
    }

    private final void y(int r2, String r3, int r4) {
        YYTextView r0 = this.b.k;
        r0.setBackgroundResource(r2);
        r0.setText(r3);
        r0.setTextColor(r4);
    }

    @KvoMethodAnnotation(name = "kvo_pkStageLevel", sourceClass = PkUserData.class, thread = 1)
    public final void onPkStageLevelChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        StageLv r5 = (StageLv) r4.o();
        if (r5 == null) goto L5;
        YYConstraintLayout r1 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkStageLevelLy");
        com.yy.weight.extensions.k.Y(r1);
        RecycleImageView r0 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pkStageLevelIv");
        com.yy.weight.extensions.k.q(r0, r5.icon, 27, 27);
        this.b.j.setText(com.yy.hiyo.pk.video.business.e.a.d(r5));
        return;
    L5:
        YYConstraintLayout r6 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.pkStageLevelLy");
        com.yy.weight.extensions.k.E(r6);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(PkUserData r1) {
        w(r1);
    }

    public void w(@NotNull PkUserData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.base.imageloader.g.Q(this.b.d, v());
        YYTextView r0 = this.b.g;
        if (r6.isCarousel() == false) goto L5;
        String r1 = r6.getName();
    L6:
        r0.setText(r1);
        com.yy.appbase.nation.a r2 = GlobalNationManager.h(GlobalNationManager.a, r6.getCountryCode(), null, 2, null);
        if (r6.getCountryCode().length() != 0) goto L9;
        boolean r3 = true;
    L11:
        if (r3 == true) goto L17;
        if (r2 == null) goto L17;
        if (Intrinsics.c(com.yy.appbase.account.b.v(), r6.getCountryCode()) == true) goto L17;
        YYTextView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.country");
        com.yy.weight.extensions.k.Y(r4);
        RoundImageView r5 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.flag");
        com.yy.weight.extensions.k.Y(r5);
        this.b.b.setText(r2.c());
        com.yy.base.imageloader.g.Q(this.b.c, r2.b());
    L18:
        x(r6.getPkStatus());
        this.d.a();
        this.d.d(r6);
        return;
    L17:
        YYTextView r7 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.country");
        com.yy.weight.extensions.k.E(r7);
        RoundImageView r8 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.flag");
        com.yy.weight.extensions.k.E(r8);
        goto L18
    L9:
        r3 = false;
        goto L11
    L5:
        r1 = r6.getNick();
        goto L6
    }
}
