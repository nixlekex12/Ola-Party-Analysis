package com.yy.game.gamemodule.pkgame.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.gamemall.GameProp;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import net.ihago.ymicro.srv.gamemall.PropItem;
import net.ihago.ymicro.srv.gamemall.SendPropNotify;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {
    public static final /* synthetic */ String a(SendPropNotify r0) {
        return c(r0);
    }

    public static final /* synthetic */ f b(GameProp r0) {
        return d(r0);
    }

    private static final String c(SendPropNotify r2) {
        return "SendPropNotify(gid=" + r2.gid + ", commodity_type=" + r2.commodity_type + ", commodity_id=" + r2.commodity_id + ", from_uid=" + r2.from_uid + ')';
    }

    private static final f d(GameProp r14) {
        String r2 = String.valueOf(r14.currency_id);
        Integer r0 = r14.prop_type;
        Intrinsics.checkNotNullExpressionValue(r0, "prop_type");
        GamePropType r4 = GamePropType.fromValue(r0.intValue());
        List<PropItem> r1 = r14.items;
        Intrinsics.checkNotNullExpressionValue(r1, "items");
        ArrayList r3 = new ArrayList(r.w(r1, 10));
        Iterator<T> r5 = r1.iterator();
    L4:
        if (r5.hasNext() == false) goto L23;
        PropItem r6 = (PropItem) r5.next();
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        Long r8 = r14.price;
        Intrinsics.checkNotNullExpressionValue(r8, "price");
        long r9 = r8.longValue();
        Integer r7 = r14.prop_type;
        Intrinsics.checkNotNullExpressionValue(r7, "prop_type");
        GamePropType r10 = GamePropType.fromValue(r7.intValue());
        Intrinsics.checkNotNullExpressionValue(r10, "fromValue(prop_type)");
        Integer r11 = r14.prop_type;
        int r12 = GamePropType.EGPT_EMOJI.getValue();
        int r13 = 3;
        if (r11 != null) goto L9;
    L11:
        int r15 = GamePropType.EGPT_GIFT.getValue();
        if (r11 != null) goto L15;
    L17:
        int r16 = GamePropType.EGPT_SPOOF.getValue();
        if (r11 != null) goto L21;
    L10:
        r13 = 2;
    L22:
        r3.add(e(r6, r9, r10, r13));
        goto L4
    L21:
        if (r11.intValue() != r16) goto L10;
    L15:
        if (r11.intValue() != r15) goto L17;
    L9:
        if (r11.intValue() != r12) goto L11;
    L23:
        Long r17 = r14.price;
        Integer r18 = r14.currency_id;
        Intrinsics.checkNotNullExpressionValue(r4, "fromValue(prop_type)");
        Intrinsics.checkNotNullExpressionValue(r17, "price");
        long r19 = r17.longValue();
        Intrinsics.checkNotNullExpressionValue(r18, "currency_id");
        return new f(r2, r3, r4, r19, r18.intValue());
    }

    private static final g e(PropItem r21, long r22, GamePropType r24, int r25) {
        String r2 = String.valueOf(r21.commodity_id);
        Long r4 = r21.commodity_id;
        Integer r3 = r21.commodity_type;
        String r15 = r21.icon_url;
        String r5 = r21.anim_url;
        long r11 = r21.cooldown_duration.longValue() * 1000;
        List<String> r0 = r21.gids;
        Intrinsics.checkNotNullExpressionValue(r3, "commodity_type");
        int r6 = r3.intValue();
        Intrinsics.checkNotNullExpressionValue(r4, "commodity_id");
        long r7 = r4.longValue();
        Intrinsics.checkNotNullExpressionValue(r15, "icon_url");
        Intrinsics.checkNotNullExpressionValue(r5, "anim_url");
        Intrinsics.checkNotNullExpressionValue(r0, "gids");
        return new g(r2, r6, r7, r15, r5, r22, r24, r11, r25, r0, 0, null, 3072, null);
    }
}
