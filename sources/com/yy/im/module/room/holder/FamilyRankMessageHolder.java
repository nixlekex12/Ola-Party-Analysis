package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FamilyRankMessageHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.b binding;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.FamilyRankMessageHolder$a$a, reason: collision with other inner class name */
        public static final class C2608a extends BaseItemBinder<com.yy.im.model.a, FamilyRankMessageHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2608a(com.yy.hiyo.mvp.base.h r1) {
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
            protected FamilyRankMessageHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.b r5 = com.yy.im.databinding.b.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new FamilyRankMessageHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, FamilyRankMessageHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2608a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public FamilyRankMessageHolder(@NotNull com.yy.im.databinding.b r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b(), r3);
        this.binding = r2;
    }

    public static /* synthetic */ void s(Ref$ObjectRef r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$0(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void setData$lambda$0(Ref$ObjectRef r2, com.yy.im.model.a r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$messageType");
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "IM_message_click").p("IM_message_type", (String) r2.element));
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L12;
        com.yy.appbase.service.i0 r6 = (com.yy.appbase.service.i0) r5.U(com.yy.appbase.service.i0.class);
        if (r6 == null) goto L13;
        ImMessageDBBean r7 = r3.a;
        if (r7 == null) goto L9;
        String r8 = r7.getJumpUrl();
    L10:
        r6.nO(r8);
        return;
    L9:
        r8 = null;
        goto L10
    L13:
        return;
    }

    @NotNull
    public final com.yy.im.databinding.b getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        RoundImageView r0 = this.binding.d;
        ImMessageDBBean r1 = r11.a;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getToUserHeader();
    L6:
        com.yy.base.imageloader.g.R(r0, r3, R.drawable.ico_default_channel_cover);
        ImMessageDBBean r4 = r11.a;
        if (r4 == null) goto L9;
        Integer r5 = Integer.valueOf(r4.getFamilyLevel());
    L11:
        if (r5 == null) goto L18;
        if (r5.intValue() != 1) goto L18;
        RecycleImageView r6 = this.binding.h;
        int r7 = R.drawable.im_family_qingtong;
    L16:
        com.yy.base.imageloader.g.P(r6, r7);
    L29:
        final Ref$ObjectRef r8 = new Ref$ObjectRef();
        r8.element = "1";
        ImMessageDBBean r9 = r11.a;
        if (r9 == null) goto L32;
        String r10 = r9.getReserve1();
    L33:
        if (r10 == null) goto L54;
        int r12 = r10.hashCode();
        if (r12 == 3645428) goto L50;
        if (r12 == 104080000) goto L46;
        if (r12 != 1984987798) goto L54;
        if (r10.equals("session") == false) goto L54;
        r8.element = "3";
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "IM_message_show").p("IM_message_type", "1"));
        YYTextView r13 = this.binding.l;
        int r14 = R.string.title_im_season_rank;
    L53:
        r13.setText(com.yy.base.utils.x0.k(r14));
        goto L54
    L46:
        if (r10.equals("month") == false) goto L54;
        r8.element = "2";
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "IM_message_show").p("IM_message_type", "2"));
        r13 = this.binding.l;
        r14 = R.string.title_family_month;
        goto L53
    L50:
        if (r10.equals("week") == false) goto L54;
        r8.element = "1";
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "IM_message_show").p("IM_message_type", "1"));
        r13 = this.binding.l;
        r14 = R.string.title_family_week;
    L54:
        YYTextView r15 = this.binding.g;
        ImMessageDBBean r16 = r11.a;
        if (r16 == null) goto L57;
        String r17 = r16.getFamilyName();
    L58:
        r15.setText(r17);
        YYTextView r18 = this.binding.f;
        StringBuilder r19 = new StringBuilder();
        ImMessageDBBean r20 = r11.a;
        if (r20 == null) goto L61;
        Long r21 = Long.valueOf(r20.getMemberCount());
    L62:
        r19.append(r21);
        r19.append('/');
        ImMessageDBBean r22 = r11.a;
        if (r22 == null) goto L65;
        Long r23 = Long.valueOf(r22.getMemberLimit());
    L66:
        r19.append(r23);
        r18.setText(r19.toString());
        YYTextView r24 = this.binding.i;
        ImMessageDBBean r25 = r11.a;
        if (r25 == null) goto L69;
        String r26 = r25.getReserve4();
    L70:
        r24.setText(r26);
        YYTextView r27 = this.binding.j;
        ImMessageDBBean r28 = r11.a;
        if (r28 == null) goto L73;
        r2 = r28.getReserve5();
    L73:
        r27.setText(r2);
        this.itemView.setOnClickListener(new z1(r8, r11));
        return;
    L69:
        r26 = null;
        goto L70
    L65:
        r23 = null;
        goto L66
    L61:
        r21 = null;
        goto L62
    L57:
        r17 = null;
        goto L58
    L32:
        r10 = null;
    L18:
        if (r5 == null) goto L24;
        if (r5.intValue() != 2) goto L24;
        r6 = this.binding.h;
        r7 = R.drawable.im_family_baiyin;
    L24:
        if (r5 == null) goto L29;
        if (r5.intValue() != 3) goto L29;
        r6 = this.binding.h;
        r7 = R.drawable.im_family_huangjin;
        goto L16
    L9:
        r5 = null;
        goto L11
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
