package com.yy.im.recharge.tab.entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.paylevel.ItemInfo;
import net.ihago.money.api.paylevel.RechargeBottomTabInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2636a d = null;

    @NotNull
    private String a;

    @NotNull
    private String b;

    @Nullable
    private List<b> c;

    /* JADX INFO: renamed from: com.yy.im.recharge.tab.entity.a$a, reason: collision with other inner class name */
    public static final class C2636a {
        private C2636a() {
        }

        public /* synthetic */ C2636a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull RechargeBottomTabInfo r7) {
            Intrinsics.checkNotNullParameter(r7, "bottomTabInfo");
            a r0 = new a();
            String r1 = r7.tab_info.tab_name;
            Intrinsics.checkNotNullExpressionValue(r1, "bottomTabInfo.tab_info.tab_name");
            r0.e(r1);
            String r2 = r7.tab_info.tab_url;
            Intrinsics.checkNotNullExpressionValue(r2, "bottomTabInfo.tab_info.tab_url");
            r0.f(r2);
            r0.d(new ArrayList());
            Iterator<ItemInfo> r8 = r7.menu_infos.iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            ItemInfo r3 = r8.next();
            List<b> r4 = r0.a();
            Intrinsics.e(r4);
            String r5 = r3.item_name;
            Intrinsics.checkNotNullExpressionValue(r5, "itemInfo.item_name");
            String r6 = r3.item_url;
            Intrinsics.checkNotNullExpressionValue(r6, "itemInfo.item_url");
            r4.add(new b(r5, r6));
            goto L4
        L6:
            return r0;
        }

        @JvmStatic
        @NotNull
        public final List<a> b(@NotNull List<RechargeBottomTabInfo> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            ArrayList r0 = new ArrayList();
            Iterator<RechargeBottomTabInfo> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            r0.add(a(r4.next()));
            goto L4
        L6:
            return r0;
        }
    }

    static {
        d = new C2636a(null);
    }

    public a() {
        this.a = "";
        this.b = "";
    }

    @Nullable
    public final List<b> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final void d(@Nullable List<b> r1) {
        this.c = r1;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
