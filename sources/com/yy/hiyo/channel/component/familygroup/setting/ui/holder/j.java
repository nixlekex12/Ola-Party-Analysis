package com.yy.hiyo.channel.component.familygroup.setting.ui.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.channel.family.MemberPageData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.ScoreType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.family.e> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.channel.component.familygroup.setting.callback.a c;
    private final YYTextView d;
    private final YYTextView f;
    private final YYImageView g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.ui.holder.j$a$a, reason: collision with other inner class name */
        public static final class C1290a extends BaseItemBinder<com.yy.hiyo.channel.family.e, j> {
            final /* synthetic */ com.yy.hiyo.channel.component.familygroup.setting.callback.a b;

            C1290a(com.yy.hiyo.channel.component.familygroup.setting.callback.a r1) {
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
            protected j q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_member_number_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new j(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.family.e, j> a(@NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "statusClickListener");
            return new C1290a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public j(@NotNull View r4, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.b = r4;
        this.c = r5;
        this.d = (YYTextView) r4.findViewById(R.id.numberTv);
        YYTextView r6 = (YYTextView) r4.findViewById(R.id.sortTv);
        this.f = r6;
        YYImageView r7 = (YYImageView) r4.findViewById(R.id.sortImg);
        this.g = r7;
        com.yy.base.event.kvo.helper.a r1 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r1;
        ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getSortType();
        r7.setOnClickListener(new h(this));
        r6.setOnClickListener(new i(this));
        r1.d(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData());
        r1.d(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getMemberPageData());
        com.yy.hiyo.channel.component.familygroup.setting.d.a.j(String.valueOf(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getRole()));
    }

    public static /* synthetic */ void s(j r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(j r0, View r1) {
        v(r0, r1);
    }

    private static final void u(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.rI();
    }

    private static final void v(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.rI();
    }

    @KvoMethodAnnotation(name = "kvo_member_num", sourceClass = MemberPageData.class)
    public final void updateNumber(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Long r5 = (Long) r4.o();
        this.d.setText(x0.l(R.string.tips_family_all_member, new Object[]{r5}));
    }

    @KvoMethodAnnotation(name = "kvo_sort_type", sourceClass = FamilyModuleData.class)
    public final void updateSort(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Integer r3 = (Integer) r2.o();
        if (r3 != null) goto L5;
        r3 = 0;
    L5:
        int r4 = r3.intValue();
        if (r4 != ScoreType.SCORE_TYPE_CONTRIBUTE.getValue()) goto L10;
        YYTextView r5 = this.f;
        int r0 = R.string.tips_family_default_sort;
    L8:
        r5.setText(x0.k(r0));
        return;
    L10:
        if (r4 != ScoreType.SCORE_TYPE_ACC_CONTRIBUTE.getValue()) goto L13;
        r5 = this.f;
        r0 = R.string.tips_family_cal_sort;
        goto L8
    L13:
        if (r4 != ScoreType.SCORE_TYPE_ACC_GIFT.getValue()) goto L16;
        r5 = this.f;
        r0 = R.string.tips_family_gift_sort;
        goto L8
    L16:
        if (r4 != ScoreType.SCORE_TYPE_ACC_SIGNIN.getValue()) goto L19;
        r5 = this.f;
        r0 = R.string.tips_family_days_sort;
        goto L8
    }
}
