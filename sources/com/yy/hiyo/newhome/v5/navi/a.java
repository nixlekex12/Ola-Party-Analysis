package com.yy.hiyo.newhome.v5.navi;

import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviData;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import net.ihago.room.srv.navigationbar.EIconType;
import net.ihago.room.srv.navigationbar.GetValidActivityRes;
import net.ihago.room.srv.navigationbar.IconInfo;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.navi.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C2206a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EIconType.values().length];
            r0[EIconType.EIT_ME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[EIconType.EIT_DISCOVER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[EIconType.EIT_GAME.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[EIconType.EIT_MESSAGE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[EIconType.EIT_PARTY.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final /* synthetic */ String a(IconInfo r0) {
        return c(r0);
    }

    public static final /* synthetic */ NaviData b(GetValidActivityRes r0) {
        return e(r0);
    }

    private static final String c(IconInfo r2) {
        return "IconInfo{icon_type: " + r2.icon_type + ", content: " + r2.content + ", svga_url: " + r2.svga_url + '}';
    }

    private static final HomeNaviType d(EIconType r1) {
        int r2 = C2206a.a[r1.ordinal()];
        if (r2 == 1) goto L18;
        if (r2 == 2) goto L23;
        if (r2 == 3) goto L22;
        if (r2 == 4) goto L21;
        if (r2 == 5) goto L20;
        return null;
    L20:
        return HomeNaviType.CHANNEL;
    L21:
        return HomeNaviType.CHAT;
    L22:
        return HomeNaviType.GAME;
    L23:
        return HomeNaviType.DISCOVER;
    L18:
        return HomeNaviType.ME;
    }

    private static final NaviData e(GetValidActivityRes r7) {
        if (r7 == null) goto L4;
        Map<Integer, IconInfo> r0 = r7.icon_infos;
        Intrinsics.checkNotNullExpressionValue(r0, "icon_infos");
        if ((!r0.isEmpty()) == false) goto L32;
        Collection<IconInfo> r1 = r7.icon_infos.values();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L9:
        if (r3.hasNext() == false) goto L16;
        IconInfo r4 = (IconInfo) r3.next();
        Integer r5 = r4.icon_type;
        Intrinsics.checkNotNullExpressionValue(r5, "it.icon_type");
        EIconType r6 = EIconType.fromValue(r5.intValue());
        Intrinsics.checkNotNullExpressionValue(r6, "fromValue(it.icon_type)");
        HomeNaviType r8 = d(r6);
        if (r8 != null) goto L13;
        NaviItemV5 r9 = null;
    L14:
        if (r9 == null) goto L9;
        r2.add(r9);
        goto L9
    L13:
        NaviItemV5.a r10 = NaviItemV5.Companion;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r9 = r10.b(r8, r4);
        goto L14
    L16:
        LinkedHashMap r11 = new LinkedHashMap(l.c(j0.d(r.w(r2, 10)), 16));
        Iterator r12 = r2.iterator();
    L18:
        if (r12.hasNext() == false) goto L20;
        Object r13 = r12.next();
        r11.put(((NaviItemV5) r13).getType(), r13);
        goto L18
    L20:
        List<Pair<HomeNaviType, String>> r14 = NaviData.e.c();
        ArrayList r15 = new ArrayList(r.w(r14, 10));
        Iterator<T> r16 = r14.iterator();
    L22:
        if (r16.hasNext() == false) goto L24;
        r15.add((HomeNaviType) ((Pair) r16.next()).getFirst());
        goto L22
    L24:
        List<NaviItemV5> r17 = new ArrayList();
        Iterator r18 = r15.iterator();
    L26:
        if (r18.hasNext() == false) goto L33;
        HomeNaviType r19 = (HomeNaviType) r18.next();
        NaviItemV5 r20 = (NaviItemV5) r11.get(r19);
        if (r20 != null) goto L30;
        r20 = NaviData.e.a().get(r19);
    L30:
        if (r20 == null) goto L26;
        r17.add(r20);
    L33:
        String r21 = r7.brand_logo;
        String r22 = "";
        if (r21 != null) goto L36;
        r21 = "";
    L36:
        String r23 = r7.live_button;
        if (r23 != null) goto L39;
        r23 = "";
    L39:
        String r24 = r7.bg_url;
        if (r24 == null) goto L44;
        r22 = r24;
    L44:
        return new NaviData(r17, r21, r23, r22);
    L32:
        r17 = NaviData.e.b();
        goto L33
    L4:
        return new NaviData(null, null, null, null, 15, null);
    }
}
