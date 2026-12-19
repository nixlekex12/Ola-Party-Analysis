package com.yy.hiyo.channel.component.action;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.ActionItemData;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseVH<ActionItemData> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final c d;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYImageView k;

    @NotNull
    private final com.yy.base.event.kvo.helper.a l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.action.b$a$a, reason: collision with other inner class name */
        public static final class C1244a extends BaseItemBinder<ActionItemData, b> {
            final /* synthetic */ c b;

            C1244a(c r1) {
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
            protected b q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_virtual_game_aciton, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…me_aciton, parent, false)");
                return new b(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ActionItemData, b> a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1244a(r2);
        }
    }

    static {
        m = new a(null);
    }

    public b(@NotNull View r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r3, null, 2, null);
        this.d = r4;
        View r5 = r3.findViewById(R.id.itemBg);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.itemBg)");
        this.f = (RecycleImageView) r5;
        View r6 = r3.findViewById(R.id.itemSelect);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.itemSelect)");
        this.g = (RecycleImageView) r6;
        View r7 = r3.findViewById(R.id.itemIv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.itemIv)");
        this.h = (RecycleImageView) r7;
        View r8 = r3.findViewById(R.id.actionName);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.actionName)");
        this.i = (YYTextView) r8;
        View r9 = r3.findViewById(R.id.actionTimeTv);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.actionTimeTv)");
        this.j = (YYTextView) r9;
        View r10 = r3.findViewById(R.id.actionLabel);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.actionLabel)");
        this.k = (YYImageView) r10;
        this.l = new com.yy.base.event.kvo.helper.a(this);
        r3.setOnClickListener(new com.yy.hiyo.channel.component.action.a(this));
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.P8(r0.getData());
    }

    private final String y(long r12) {
        if (r12 <= 3600) goto L5;
        long r6 = r12 / ((long) BuildConfig.VERSION_CODE);
        StringBuilder r8 = new StringBuilder();
        d0 r9 = d0.a;
        String r7 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r8.append(r7);
        r8.append(':');
        String r10 = r8.toString();
    L6:
        long r11 = 60;
        long r13 = (r12 % ((long) BuildConfig.VERSION_CODE)) / r11;
        StringBuilder r1 = new StringBuilder();
        r1.append(r10);
        d0 r14 = d0.a;
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r1.append(r15);
        r1.append(':');
        String r16 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r12 % r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r1.append(r16);
        return r1.toString();
    L5:
        r10 = "00:";
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.g.getDrawable().setLevel(getData().getSelect());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((ActionItemData) r1);
    }

    @KvoMethodAnnotation(name = "key_ad_3d_revenue_motion_count", sourceClass = Motion3dExpandData.class)
    public final void updateCountDown(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        Long r6 = (Long) r5.o();
        if (r6 != null) goto L5;
        r6 = 0L;
    L5:
        long r2 = r6.longValue();
        if (r2 <= 0) goto L8;
        k.E(this.k);
        k.Y(this.j);
        this.j.setText(y(r2));
        return;
    L8:
        k.E(this.j);
        k.Y(this.k);
    }

    @KvoMethodAnnotation(name = "kvo_action_drawable", sourceClass = ActionItemData.class)
    public final void updateDrawable(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(0);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(0)");
        int r4 = ((Number) r3).intValue();
        if (r4 == 0) goto L6;
        com.yy.base.imageloader.g.P(this.h, r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_action_icon", sourceClass = ActionItemData.class)
    public final void updateIcon(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(\"\")");
        String r5 = (String) r4;
        if (TextUtils.isEmpty(r5) == true) goto L6;
        com.yy.base.imageloader.g.C(this.h, r5, 65, 65);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_action_name", sourceClass = ActionItemData.class)
    public final void updateName(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(\"\")");
        YYTextView r0 = this.i;
        r0.setText((String) r3);
    }

    @KvoMethodAnnotation(name = "kvo_action_select", sourceClass = ActionItemData.class)
    public final void updateSelect(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(0);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(0)");
        int r4 = ((Number) r3).intValue();
        this.g.getDrawable().setLevel(r4);
    }

    public void z(@NotNull ActionItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.l.a();
        this.g.setImageResource(R.drawable.virtual_game_aciont_item_level);
        this.g.getDrawable().setLevel(r3.getSelect());
        this.l.d(r3);
        k.E(this.k);
        k.E(this.j);
        if (r3.getMotionAdExpand() == null) goto L6;
        this.l.d(r3.getMotionAdExpand());
        return;
    }
}
