package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.text.TextUtils;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.inner.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.MountExtend;
import net.ihago.money.api.globalmetadata.Resource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final Resource b(MountExtend r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.dynamic_preview_resource;
    }

    private final Resource c(MountExtend r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.static_preview_resource;
    }

    @NotNull
    public final List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> a(@Nullable CommodityItem r31, int r32, int r33) {
        if (r31 == null) goto L9;
        Commodity r1 = r31.getCommodity();
        if (r1 == null) goto L9;
        CommodityExtend r2 = r1.commodity_extend;
        if (r2 == null) goto L9;
        MountExtend r3 = r2.mount_extend;
    L10:
        ArrayList r4 = new ArrayList();
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        if (TextUtils.isEmpty(r5.nick) == true) goto L13;
        String r6 = x0.l(R.string.dress_product_intro_room_tips, new Object[]{r5.nick});
    L14:
        String r10 = r6;
        float r7 = r32;
        d r9 = com.duowan.hiyo.dress.a.c;
        Intrinsics.checkNotNullExpressionValue(r9, "dress_product_intro_banner_bg3_room");
        String r11 = x0.k(R.string.dress_product_intro_tab3_title);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.dress_product_intro_tab3_title)");
        Intrinsics.checkNotNullExpressionValue(r10, "enterText");
        int r14 = (int) r7;
        int r13 = (int) (r7 / 1.945946f);
        int r12 = (int) 0.0f;
        r4.add(new com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a(R.drawable.dress_intro_tab3_scenes_default, R.drawable.dress_intro_tab3_scenes_selected, r9, r11, r10, r14, r13, r12, r12, b(r3)));
        d r8 = com.duowan.hiyo.dress.a.b;
        Intrinsics.checkNotNullExpressionValue(r8, "dress_product_intro_banner_bg2_persion_bg");
        String r15 = x0.k(R.string.dress_product_intro_tab2_title);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.dress_product_intro_tab2_title)");
        r4.add(new com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a(R.drawable.dress_intro_tab2_profile_card_default, R.drawable.dress_intro_tab2_profile_card_selected, r8, r15, "", r14, r13, r12, r12, b(r3)));
        float r16 = 330;
        float r17 = (161 * r7) / r16;
        float r18 = r33;
        float r19 = 170;
        d r110 = com.duowan.hiyo.dress.a.e;
        Intrinsics.checkNotNullExpressionValue(r110, "dress_product_intro_banner_bg5_game");
        String r111 = x0.k(R.string.dress_product_intro_tab5_title);
        Intrinsics.checkNotNullExpressionValue(r111, "getString(R.string.dress_product_intro_tab5_title)");
        r4.add(new com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a(R.drawable.dress_intro_tab5_game_default, R.drawable.dress_intro_tab5_game_selected, r110, r111, "", (int) r17, (int) (r17 / 1.945946f), r12, (int) ((81 * r18) / r19), c(r3)));
        d r20 = com.duowan.hiyo.dress.a.d;
        Intrinsics.checkNotNullExpressionValue(r20, "dress_product_intro_banner_bg4_im");
        String r21 = x0.k(R.string.dress_product_intro_tab4_title);
        Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string.dress_product_intro_tab4_title)");
        r4.add(new com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a(R.drawable.dress_intro_tab4_message_default, R.drawable.dress_intro_tab4_message_selected, r20, r21, "", r14, r13, r12, r12, b(r3)));
        float r22 = (124 * r7) / r16;
        d r112 = com.duowan.hiyo.dress.a.a;
        Intrinsics.checkNotNullExpressionValue(r112, "dress_product_intro_banner_bg1_min_card");
        String r113 = x0.k(R.string.dress_product_intro_tab1_title);
        Intrinsics.checkNotNullExpressionValue(r113, "getString(R.string.dress_product_intro_tab1_title)");
        r4.add(new com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a(R.drawable.dress_intro_tab1_profile_default, R.drawable.dress_intro_tab1_profile_selected, r112, r113, "", (int) r22, (int) (r22 / 1.945946f), (int) ((r7 * 193) / r16), (int) ((r18 * 93) / r19), c(r3)));
        return r4;
    L13:
        r6 = "";
    L9:
        r3 = null;
        goto L10
    }
}
