package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.recommend.bean.g;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLvConf;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h<T extends com.yy.appbase.recommend.bean.g> extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<T> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.m0 f;

    @Nullable
    private String g;
    private int h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.h$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1516a extends BaseItemBinder<T, h<T>> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1516a(com.yy.appbase.common.event.c r1) {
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
            protected h<T> q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.m0 r8 = com.yy.hiyo.channel.module.recommend.databinding.m0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                h<T> r9 = new h(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.m0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T extends com.yy.appbase.recommend.bean.g> BaseItemBinder<T, h<T>> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1516a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.base.service.h0 {
        private final int a;
        final /* synthetic */ h<T> b;
        final /* synthetic */ RecycleImageView c;

        b(int r1, h<T> r2, RecycleImageView r3) {
            this.b = r2;
            this.c = r3;
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.a
        public void a(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            if (h.B(this.b) == this.a) goto L5;
            return;
        L5:
            this.c.setVisibility(4);
        }

        @Override // com.yy.hiyo.channel.base.service.h0
        public void b(@NotNull List<FamilyLvConf> r9) {
            Intrinsics.checkNotNullParameter(r9, "configList");
            if (h.B(this.b) == this.a) goto L5;
            return;
        L5:
            Iterator<T> r10 = r9.iterator();
        L7:
            if (r10.hasNext() == false) goto L17;
            Object r0 = r10.next();
            Integer r2 = ((FamilyLvConf) r0).lv;
            int r3 = this.a;
            if (r2 != null) goto L12;
        L14:
            boolean r4 = false;
        L15:
            if (r4 == false) goto L7;
        L18:
            FamilyLvConf r1 = (FamilyLvConf) r0;
            RecycleImageView r11 = this.c;
            if (r1 == null) goto L21;
            r11.setVisibility(0);
            com.yy.base.imageloader.g.Q(r11, CommonExtensionsKt.C(r1.icon, 12, 12, false, 4, null));
            return;
        L21:
            r11.setVisibility(4);
            return;
        L12:
            if (r2.intValue() != r3) goto L14;
            r4 = true;
            goto L15
        L17:
            r0 = null;
            goto L18
        }
    }

    static {
        i = new a(null);
    }

    public h(@NotNull com.yy.hiyo.channel.module.recommend.databinding.m0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.itemView.setOnClickListener(new f(this));
        CircleImageView r1 = r3.h;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new g(this));
    L5:
        YYTextView r2 = r3.r;
        if (r2 == null) goto L8;
        com.yy.weight.extensions.k.H(r2);
    L8:
        YYTextView r4 = r3.p;
        if (r4 == null) goto L11;
        com.yy.weight.extensions.k.H(r4);
    L11:
        this.h = -1;
    }

    private static final void A(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C();
    }

    public static final /* synthetic */ int B(h r0) {
        return r0.h;
    }

    private final void C() {
        if (com.yy.base.utils.r.e(this.g) == true) goto L5;
        LinkedHashMap r0 = new LinkedHashMap();
        String r1 = this.g;
        Intrinsics.e(r1);
        r0.put("live_cover_url", r1);
    L6:
        com.yy.appbase.common.event.b r2 = t();
        if (r2 == null) goto L10;
        T r3 = getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r2.ne(new com.yy.appbase.recommend.common.c(r3), r0);
        return;
    L10:
        return;
    L5:
        r0 = null;
        goto L6
    }

    private final void E(com.yy.appbase.recommend.bean.g r8) {
        Group r0 = this.f.f;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.getPking() == false) goto L10;
        this.f.d.setVisibility(0);
        this.f.p.setText(R.string.short_audio_pk);
        com.yy.base.imageloader.g.P(this.f.n, R.drawable.icon_audio_pk_tag);
        return;
    L10:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L25;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L25;
        this.f.d.setVisibility(8);
        Group r2 = this.f.f;
        if (r2 == null) goto L17;
        r2.setVisibility(0);
    L17:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L32;
        YYTextView r3 = this.f.s;
        if (r3 == null) goto L23;
        r3.setText(r9.b());
    L23:
        com.yy.base.imageloader.g.Q(this.f.b, CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null));
        return;
    L32:
        return;
    L25:
        if (r8.getCardLabelId() != 0) goto L27;
    L29:
        this.f.d.setVisibility(4);
        return;
    L27:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L29;
        this.f.d.setVisibility(0);
        this.f.p.setText(r8.getCardLabelMsg());
        String r4 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.f.n, CommonExtensionsKt.C(r4, 10, 10, false, 4, null));
    }

    private final void G(com.yy.appbase.recommend.bean.g r15) {
        com.yy.appbase.recommend.bean.i r0 = r15.getFamilyUserInfo();
        this.f.o.setVisibility(4);
        this.f.c.setVisibility(4);
        this.f.k.setVisibility(4);
        this.f.j.setVisibility(4);
        if (r0 == null) goto L48;
        Boolean r1 = r0.g();
        Boolean r2 = Boolean.TRUE;
        int r4 = -1;
        int r7 = 0;
        if (Intrinsics.c(r1, r2) == true) goto L7;
    L16:
        String r10 = "";
        if (Intrinsics.c(r0.g(), r2) == false) goto L29;
        this.f.c.setVisibility(0);
        this.f.k.setVisibility(0);
        this.f.o.setVisibility(0);
        this.f.c.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_e9b66c_to_transparent));
        this.f.o.setTextColor(com.yy.base.utils.i.e("#E9B66C"));
        YYTextView r16 = this.f.o;
        Object[] r3 = new Object[1];
        String r5 = r0.d();
        if (r5 != null) goto L21;
        r5 = "";
    L21:
        r3[0] = r5;
        r16.setText(com.yy.base.utils.x0.l(R.string.short_tips_family_member_in_room, r3));
        StringBuilder r17 = new StringBuilder();
        String r6 = r0.a();
        if (r6 == null) goto L25;
        r10 = r6;
    L25:
        r17.append(r10);
        r17.append(x1.s(75));
        String r18 = r17.toString();
        Long r8 = r0.e();
        if (r8 == null) goto L28;
    L27:
        r7 = (int) r8.longValue();
    L28:
        int r9 = com.yy.appbase.ui.utils.b.a(r7);
        com.yy.base.imageloader.g.S(this.f.k, r18, r9, r9);
        return;
    L29:
        Long r11 = r0.f();
        long r12 = r15.getOwnerUid();
        if (r11 != null) goto L33;
    L38:
        this.f.c.setVisibility(0);
        this.f.k.setVisibility(0);
        this.f.o.setVisibility(0);
        this.f.c.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_f7f7f7_to_transparent));
        this.f.o.setTextColor(com.yy.base.utils.i.e("#999999"));
        YYTextView r19 = this.f.o;
        Object[] r13 = new Object[1];
        String r14 = r0.d();
        if (r14 != null) goto L41;
        r14 = "";
    L41:
        r13[0] = r14;
        r19.setText(com.yy.base.utils.x0.l(R.string.short_tips_family_member_in_room, r13));
        StringBuilder r110 = new StringBuilder();
        String r20 = r0.a();
        if (r20 == null) goto L45;
        r10 = r20;
    L45:
        r110.append(r10);
        r110.append(x1.s(75));
        r18 = r110.toString();
        r8 = r0.e();
        if (r8 == null) goto L28;
    L33:
        if (r11.longValue() != r12) goto L38;
        this.f.c.setVisibility(0);
        this.f.j.setVisibility(0);
        this.f.o.setVisibility(0);
        this.f.c.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_f7f7f7_to_transparent));
        this.f.o.setTextColor(com.yy.base.utils.i.e("#999999"));
        this.f.o.setText(r0.c());
        Long r111 = r0.b();
        if (r111 == null) goto L37;
    L36:
        r4 = (int) r111.longValue();
    L37:
        RecycleImageView r112 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r112, "binding.ivBottomBar");
        H(this, r4, r112);
        return;
    L7:
        if (r0.f() == null) goto L16;
        long r21 = r15.getOwnerUid();
        Long r22 = r0.f();
        if (r22 == null) goto L16;
        if (r21 != r22.longValue()) goto L16;
        this.f.c.setVisibility(0);
        this.f.j.setVisibility(0);
        this.f.o.setVisibility(0);
        this.f.c.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_e9b66c_to_transparent));
        this.f.o.setTextColor(com.yy.base.utils.i.e("#E9B66C"));
        this.f.o.setText(r0.c());
        r111 = r0.b();
        if (r111 == null) goto L37;
    }

    private static final <T extends com.yy.appbase.recommend.bean.g> void H(h<T> r1, int r2, RecycleImageView r3) {
        ((h) r1).h = r2;
        b r0 = new b(r2, r1, r3);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).wI(r0);
    }

    public static /* synthetic */ void x(h r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void y(h r0, View r1) {
        z(r0, r1);
    }

    private static final void z(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C();
    }

    public void D(@NotNull T r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.f.q.setText(r10.getName());
        YYTextView r0 = this.f.r;
        if (r0 == null) goto L7;
        r0.setText(r10.getPlayerNum() + " · " + com.yy.base.utils.x0.k(f1.a.a(r10.getPluginType())));
    L7:
        if ((r10 instanceof com.yy.hiyo.channel.module.recommend.base.bean.y0) == false) goto L9;
        this.g = ((com.yy.hiyo.channel.module.recommend.base.bean.y0) r10).f();
    L9:
        F(r10);
        w();
        E(r10);
        RecycleImageView r1 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivFlag");
        r1.setVisibility(8);
        GlobalNationManager r2 = GlobalNationManager.a;
        if (r2.m() == false) goto L19;
        String r3 = r2.f(r10.getOwnerCountry());
        if (r3 == null) goto L19;
        if (r3.length() != 0) goto L16;
        boolean r4 = true;
    L17:
        if (r4 == true) goto L19;
        RecycleImageView r5 = this.f.l;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivFlag");
        r5.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f.l, CommonExtensionsKt.C(r3, 20, 20, false, 4, null));
        goto L19
    L16:
        r4 = false;
    L19:
        G(r10);
    }

    public final void F(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r1 = (int) r4.getOwnerGender();
        StringBuilder r0 = new StringBuilder();
        if (r4.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L11:
        String r5 = r4.getOwnerAvatar();
    L12:
        r0.append(r5);
        r0.append(x1.s(75));
        String r6 = r0.toString();
        int r3 = com.yy.appbase.ui.utils.b.a(r1);
        com.yy.base.imageloader.g.S(this.f.g, r6, r3, r3);
        return;
    L8:
        if (r4.getPking() == true) goto L11;
        r5 = r4.getAnchorAvatar();
        goto L12
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }
}
