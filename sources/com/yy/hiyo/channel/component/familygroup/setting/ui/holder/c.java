package com.yy.hiyo.channel.component.familygroup.setting.ui.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.channel.family.MemberPageData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.ChannelRoleType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.family.d> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final View b;
    private final CircleImageView c;
    private final CircleImageView d;
    private final CircleImageView f;
    private final CircleImageView g;
    private final YYImageView h;
    private final YYTextView i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;
    private int k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.ui.holder.c$a$a, reason: collision with other inner class name */
        public static final class C1288a extends BaseItemBinder<com.yy.hiyo.channel.family.d, c> {
            final /* synthetic */ com.yy.hiyo.channel.component.familygroup.setting.callback.a b;

            C1288a(com.yy.hiyo.channel.component.familygroup.setting.callback.a r1) {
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
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_family_inactive_entrance, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new c(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.family.d, c> a(@NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "statusClickListener");
            return new C1288a(r2);
        }
    }

    static {
        l = new a(null);
    }

    public c(@NotNull View r3, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.b = r3;
        this.c = (CircleImageView) r3.findViewById(R.id.avatar1Img);
        this.d = (CircleImageView) r3.findViewById(R.id.avatar2Img);
        this.f = (CircleImageView) r3.findViewById(R.id.avatar3Img);
        this.g = (CircleImageView) r3.findViewById(R.id.avatar4Img);
        this.h = (YYImageView) r3.findViewById(R.id.arrowImg);
        this.i = (YYTextView) r3.findViewById(R.id.numberTv);
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.j = r5;
        r5.d(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData());
        r5.d(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getInActivityPageData());
        r3.setOnClickListener(new b());
    }

    private static final void _init_$lambda$0(View r1) {
        com.yy.hiyo.channel.component.familygroup.setting.d.a.f(String.valueOf(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getRole()));
        v.r().a(com.yy.appbase.a.d.n1);
    }

    public static /* synthetic */ void s(View r0) {
        _init_$lambda$0(r0);
    }

    private final void t() {
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.family.a> r0 = ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getInActivityPageData().getTotalList();
        ArrayList r1 = new ArrayList();
        Iterator<com.yy.hiyo.channel.family.a> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        com.yy.hiyo.channel.family.a r3 = r2.next();
        if ((r3 instanceof FamilyMemberItemData) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        this.k = r1.size();
        int r4 = 0;
    L10:
        if (r4 >= 4) goto L34;
        UserInfo r5 = null;
        if (r4 != 0) goto L14;
        CircleImageView r6 = this.c;
        Intrinsics.checkNotNullExpressionValue(r6, "avatar1Img");
        FamilyMemberItemData r7 = (FamilyMemberItemData) r.k0(r1, r4);
        if (r7 == null) goto L32;
    L31:
        r5 = r7.getUser();
    L32:
        u(r6, r5);
    L33:
        r4 = r4 + 1;
        goto L10
    L14:
        if (r4 != 1) goto L16;
        r6 = this.d;
        Intrinsics.checkNotNullExpressionValue(r6, "avatar2Img");
        r7 = (FamilyMemberItemData) r.k0(r1, r4);
        if (r7 == null) goto L32;
    L16:
        if (r4 != 2) goto L18;
        r6 = this.f;
        Intrinsics.checkNotNullExpressionValue(r6, "avatar3Img");
        r7 = (FamilyMemberItemData) r.k0(r1, r4);
        if (r7 == null) goto L32;
    L18:
        if (r4 != 3) goto L33;
        r6 = this.g;
        Intrinsics.checkNotNullExpressionValue(r6, "avatar4Img");
        r7 = (FamilyMemberItemData) r.k0(r1, r4);
        if (r7 == null) goto L32;
    }

    private final void v(long r8, int r10) {
        boolean r1 = false;
        if (r8 > 0) goto L5;
    L17:
        View r9 = this.b;
        Intrinsics.checkNotNullExpressionValue(r9, "itemView");
        k.E(r9);
        View r11 = this.b;
        Intrinsics.checkNotNullExpressionValue(r11, "itemView");
        ViewGroup.LayoutParams r12 = r11.getLayoutParams();
        if (r12 == null) goto L22;
        r12.height = 0;
        r11.setLayoutParams(r12);
        return;
    L22:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L5:
        if (r10 != ChannelRoleType.CRT_OWNER.getValue()) goto L7;
    L8:
        this.i.setText(x0.l(R.string.tips_family_in_activity, new Object[]{Long.valueOf(r8)}));
        View r13 = this.b;
        Intrinsics.checkNotNullExpressionValue(r13, "itemView");
        if (r13.getVisibility() != 0) goto L11;
        r1 = true;
    L11:
        if (r1 == true) goto L23;
        View r14 = this.b;
        Intrinsics.checkNotNullExpressionValue(r14, "itemView");
        k.Y(r14);
        View r15 = this.b;
        Intrinsics.checkNotNullExpressionValue(r15, "itemView");
        ViewGroup.LayoutParams r16 = r15.getLayoutParams();
        if (r16 == null) goto L16;
        r16.height = w0.d(80);
        r15.setLayoutParams(r16);
        com.yy.hiyo.channel.component.familygroup.setting.d.a.g(String.valueOf(r10));
        return;
    L16:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L23:
        return;
    L7:
        if (r10 != ChannelRoleType.CRT_MASTER.getValue()) goto L17;
        goto L8
    }

    public final void u(@NotNull CircleImageView r3, @Nullable UserInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        if (r4 != null) goto L5;
        return;
    L5:
        float r0 = 30;
        com.yy.base.imageloader.g.C(r3, r4.avatar, w0.d(r0), w0.d(r0));
    }

    @KvoMethodAnnotation(name = "kvo_family_list", sourceClass = MemberPageData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        MemberPageData r4 = ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getInActivityPageData();
        if (this.k >= 4) goto L5;
    L7:
        t();
        return;
    L5:
        if (r4.getTotalList().size() < 4) goto L7;
    }

    @KvoMethodAnnotation(name = "kvo_member_num", sourceClass = MemberPageData.class)
    public final void updateNumber(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r0 = ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getRole();
        Long r5 = (Long) r4.o();
        if (r5 != null) goto L5;
        r5 = 0L;
    L5:
        v(r5.longValue(), r0);
    }

    @KvoMethodAnnotation(name = "kvo_role_family", sourceClass = FamilyModuleData.class)
    public final void updateRoleType(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Integer r4 = (Integer) r3.o();
        if (r4 != null) goto L5;
        r4 = 0;
    L5:
        int r5 = r4.intValue();
        v(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getInActivityPageData().getMemberNum(), r5);
    }
}
