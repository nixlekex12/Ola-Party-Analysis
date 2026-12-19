package com.yy.hiyo.newchannellist.v5.listui.holder;

import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    private static boolean a;

    static {
        a = !com.yy.appbase.envsetting.a.j().k();
    }

    public static final /* synthetic */ boolean a() {
        return a;
    }

    public static final /* synthetic */ void b(boolean r0) {
        a = r0;
    }

    public static final /* synthetic */ String c(Page r0) {
        return e(r0);
    }

    @NotNull
    public static final b d(@NotNull RoomBanner r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        com.yy.base.logger.m.l("ActivityListItemHolder", "toActivityListItem: " + f(r6), new Object[0]);
        String r2 = r6.list_entrance_title;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        List<String> r4 = r6.list_images;
        Intrinsics.checkNotNullExpressionValue(r4, "list_images");
        String r1 = (String) kotlin.collections.r.k0(r4, 0);
        if (r1 != null) goto L10;
        r1 = r6.banner_pic;
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        String r5 = r6.list_entrance_button;
        if (r5 != null) goto L13;
        r5 = "";
    L13:
        String r7 = r6.jump_url;
        if (r7 == null) goto L18;
        r3 = r7;
    L18:
        return new b(r2, r1, r5, r3);
    }

    private static final String e(Page r2) {
        return "Page{limit=" + r2.limit + ", offset=" + r2.offset + ", total=" + r2.total + ", snap=" + r2.snap + '}';
    }

    private static final String f(RoomBanner r2) {
        return "RoomBanner{list_entrance_title=" + r2.list_entrance_title + ", list_entrance_button=" + r2.list_entrance_button + ", list_images=" + r2.list_images + ", banner_pic=" + r2.banner_pic + ", jump_url=" + r2.jump_url + '}';
    }
}
