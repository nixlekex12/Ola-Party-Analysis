package com.yy.hiyo.newchannellist.v5.listui.holder;

import com.yy.hiyo.proto.BannerSourceType;
import com.yy.hiyo.proto.RoomBannerStyleType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.BannerShowElement;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class t {
    @Nullable
    public static final r a(@NotNull RoomBanner r18) {
        Intrinsics.checkNotNullParameter(r18, "<this>");
        Integer r1 = r18.style_type;
        if (r1 != null) goto L6;
    L7:
        return null;
    L6:
        if (r1.intValue() != 2) goto L7;
        if (r18.show_infos.isEmpty() == true) goto L137;
        List<BannerShowElement> r2 = r18.show_infos;
        Intrinsics.checkNotNullExpressionValue(r2, "show_infos");
        if ((r2 instanceof Collection) == true) goto L13;
    L15:
        Iterator<T> r3 = r2.iterator();
    L17:
        if (r3.hasNext() == false) goto L14;
        String r7 = ((BannerShowElement) r3.next()).extra_msg;
        Intrinsics.checkNotNullExpressionValue(r7, "it.extra_msg");
        if (r7.length() <= 0) goto L21;
        boolean r8 = true;
    L22:
        if (r8 == false) goto L17;
        boolean r4 = false;
    L24:
        if (r4 == true) goto L137;
        List<BannerShowElement> r0 = r18.show_infos;
        Intrinsics.checkNotNullExpressionValue(r0, "show_infos");
        Iterator<T> r5 = r0.iterator();
    L28:
        if (r5.hasNext() == false) goto L35;
        Object r6 = r5.next();
        String r9 = ((BannerShowElement) r6).extra_msg;
        Intrinsics.checkNotNullExpressionValue(r9, "it.extra_msg");
        if (r9.length() <= 0) goto L32;
        boolean r10 = true;
    L33:
        if (r10 == false) goto L28;
    L36:
        BannerShowElement r11 = (BannerShowElement) r6;
        if (r11 != null) goto L39;
        return null;
    L39:
        com.yy.base.logger.m.l("RoomBanner", "toQuickJoinItem bannerShow.extra_msg %s", new Object[]{r11.extra_msg});
        String r12 = r11.extra_msg;
        if (r12 != null) goto L42;
    L45:
        boolean r13 = true;
    L46:
        if (r13 == false) goto L48;
    L135:
        com.yy.base.logger.m.d("RoomBanner", "toQuickJoinItem extra_msg empty", new Object[0]);
        return null;
    L48:
        if (Intrinsics.c(r11.extra_msg, "{}") == true) goto L135;
        BannerExtData r14 = BannerExtData.Companion.a(RoomBannerStyleType.ERBST_STYLE2, r11.extra_msg);
        if (r14 != null) goto L53;
        return null;
    L53:
        com.yy.base.logger.m.l("RoomBanner", "toQuickJoinItem extData %s", new Object[]{r14});
        if (r14.getCh() == null) goto L133;
        Integer r15 = r11.source;
        BannerSourceType r16 = BannerSourceType.EBST_PICKME;
        int r17 = r16.getValue();
        if (r15 != null) goto L59;
    L60:
        Integer r19 = r11.source;
        int r20 = BannerSourceType.EBST_KTV.getValue();
        if (r19 == null) goto L133;
        if (r19.intValue() != r20) goto L133;
    L66:
        String r21 = r14.getCh().id;
        if (r21 != null) goto L69;
        String r110 = "";
    L70:
        String r22 = r11.list_entrance_title;
        if (r22 != null) goto L73;
        String r111 = "";
    L74:
        List<String> r23 = r11.list_images;
        Intrinsics.checkNotNullExpressionValue(r23, "bannerShow.list_images");
        String r24 = (String) kotlin.collections.r.k0(r23, 0);
        if (r24 != null) goto L78;
        r24 = "";
    L78:
        if (r24.length() != 0) goto L80;
        boolean r25 = true;
    L81:
        if (r25 == false) goto L85;
        r24 = r11.banner_pic;
        if (r24 != null) goto L85;
        r24 = "";
    L85:
        String r112 = r24;
        Integer r26 = r11.source;
        int r27 = BannerSourceType.EBST_KTV.getValue();
        if (r26 != null) goto L89;
    L92:
        int r28 = r16.getValue();
        if (r26 != null) goto L96;
    L98:
        String r113 = "";
    L99:
        List<String> r29 = r14.getCh().girls_avatar_on_seat;
        if (r29 != null) goto L102;
        r29 = kotlin.collections.r.m();
    L102:
        List<String> r30 = r14.getCh().boys_avatar_on_seat;
        if (r30 != null) goto L105;
        r30 = kotlin.collections.r.m();
    L105:
        List r31 = kotlin.collections.r.A0(r29, r30);
        ArrayList r114 = new ArrayList();
        Iterator r32 = r31.iterator();
    L107:
        if (r32.hasNext() == false) goto L114;
        Object r33 = r32.next();
        String r34 = (String) r33;
        Intrinsics.checkNotNullExpressionValue(r34, "it");
        if (r34.length() <= 0) goto L111;
        boolean r35 = true;
    L112:
        if (r35 == false) goto L107;
        r114.add(r33);
        goto L107
    L111:
        r35 = false;
        goto L112
    L114:
        String r36 = r11.list_entrance_button;
        if (r36 != null) goto L117;
        String r115 = "";
    L118:
        Integer r37 = r11.source;
        if (r37 != null) goto L122;
    L125:
        if (r37 != null) goto L128;
    L130:
        String r38 = "#000000";
    L132:
        return new r(r110, r111, r112, r113, r114, r115, r38);
    L128:
        if (r37.intValue() != 2) goto L130;
        r38 = "#F65B9A";
        goto L132
    L122:
        if (r37.intValue() != 1) goto L125;
        r38 = "#5177F6";
        goto L132
    L117:
        r115 = r36;
        goto L118
    L96:
        if (r26.intValue() != r28) goto L98;
        com.yy.hiyo.dyres.inner.d r39 = com.yy.hiyo.newchannellist.e.e;
    L91:
        r113 = r39.f();
        goto L99
    L89:
        if (r26.intValue() != r27) goto L92;
        r39 = com.yy.hiyo.newchannellist.e.d;
        goto L91
    L80:
        r25 = false;
        goto L81
    L73:
        r111 = r22;
        goto L74
    L69:
        r110 = r21;
        goto L70
    L59:
        if (r15.intValue() == r17) goto L66;
    L133:
        com.yy.base.logger.m.l("RoomBanner", "toQuickJoinItem invalid, ch %s, source %s", new Object[]{r14.getCh(), r11.source});
        return null;
    L42:
        if (r12.length() == 0) goto L45;
        r13 = false;
        goto L46
    L32:
        r10 = false;
        goto L33
    L35:
        r6 = null;
        goto L36
    L21:
        r8 = false;
    L14:
        r4 = true;
        goto L24
    L13:
        if (r2.isEmpty() == false) goto L15;
    L137:
        com.yy.base.logger.m.d("RoomBanner", "toQuickJoinItem show_infos empty", new Object[0]);
        return null;
    }
}
