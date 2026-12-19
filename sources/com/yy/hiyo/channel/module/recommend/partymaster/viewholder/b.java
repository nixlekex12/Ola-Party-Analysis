package com.yy.hiyo.channel.module.recommend.partymaster.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.recommend.bean.n;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.databinding.w1;
import com.yy.hiyo.channel.module.recommend.v2.common.m;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseVH<n> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final w1 d;

    @NotNull
    private String f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.partymaster.viewholder.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1443a extends BaseItemBinder<n, b> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1443a(com.yy.appbase.common.event.c r1) {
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
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                w1 r8 = w1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                b r9 = new b(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = w1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<n, b> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1443a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull w1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = "1";
        r4.b.setOnClickListener(new com.yy.hiyo.channel.module.recommend.partymaster.viewholder.a(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        LinkedHashMap r5 = new LinkedHashMap();
        r5.put("type", r3.f);
        com.yy.appbase.common.event.b r0 = r3.t();
        if (r0 == null) goto L6;
        n r6 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r0.ne(new m(r6), r5);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((n) r1);
    }

    public void y(@NotNull n r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        z(r11);
        if (r11.b() != 1) goto L5;
        this.d.f.setBackground(x0.e(R.drawable.shape_party_master_age_male));
        int r0 = R.drawable.icon_male;
    L6:
        Drawable r1 = x0.e(r0);
        this.d.f.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, null, null, null);
        this.d.f.setText(String.valueOf(r11.a()));
        this.d.h.setText(r11.getOwnerNick());
        String r12 = r11.getGid();
        switch(r12.hashCode()) {
            case -2002556367: goto L27;
            case -1743418833: goto L26;
            case -988477063: goto L22;
            case -595039942: goto L20;
            case 106541: goto L17;
            case 3052376: goto L13;
            case 21675644: goto L11;
            case 103890722: goto L9;
            default: goto L28;
        };
    L9:
        String r2 = "micup";
    L10:
        r12.equals(r2);
        goto L28
    L11:
        r2 = "dayingjia";
        goto L10
    L20:
        r2 = "nihuawocai_yn";
        goto L10
    L26:
        r2 = "yangyangxiaochu";
        goto L10
    L27:
        r2 = "baijiale";
    L28:
        this.d.g.setBackgroundColor(Color.rgb(255, 246, 213));
        this.d.g.setTextColor(Color.rgb(255, 156, 19));
        this.d.g.setText(x0.k(R.string.party_master_card_game_tips));
        this.d.d.setImageResource(R.drawable.icon_party_master_game);
        this.f = "3";
        return;
    L13:
        if (r12.equals("chat") == false) goto L28;
        this.d.g.setBackgroundColor(Color.rgb(221, 253, 239));
        this.d.g.setTextColor(Color.rgb(0, 183, 107));
        this.d.g.setText(x0.k(R.string.party_master_card_chat_tips));
        this.d.d.setImageResource(R.drawable.icon_party_master_chat);
        String r13 = "2";
    L25:
        this.f = r13;
        return;
    L17:
        if (r12.equals("ktv") == false) goto L28;
        this.d.g.setBackgroundColor(Color.rgb(217, 246, 255));
        this.d.g.setTextColor(Color.rgb(0, 174, 238));
        this.d.g.setText(x0.k(R.string.party_master_card_sing_tips));
        this.d.d.setImageResource(R.drawable.icon_party_master_sing);
        r13 = "1";
        goto L25
    L22:
        if (r12.equals("pickme") == false) goto L28;
        this.d.g.setBackgroundColor(Color.rgb(255, 236, 241));
        this.d.g.setTextColor(Color.rgb(247, LocationRequest.PRIORITY_LOW_POWER, 98));
        this.d.g.setText(x0.k(R.string.party_master_card_pick_me_tips));
        this.d.d.setImageResource(R.drawable.icon_party_master_pick_me);
        r13 = "4";
        goto L25
    L5:
        this.d.f.setBackground(x0.e(R.drawable.shape_party_master_age_female));
        r0 = R.drawable.icon_female;
        goto L6
    }

    protected void z(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r0 = com.yy.appbase.ui.utils.b.a((int) r4.getOwnerGender());
        StringBuilder r1 = new StringBuilder();
        if (r4.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        String r5 = r4.getOwnerAvatar();
    L9:
        r1.append(r5);
        r1.append(x1.s(75));
        String r6 = r1.toString();
        com.yy.base.imageloader.g.S(this.d.c, r6, r0, r0);
        return;
    L8:
        r5 = r4.getAnchorAvatar();
        goto L9
    L5:
        r2 = false;
        goto L6
    }
}
