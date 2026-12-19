package com.yy.hiyo.channel.plugins.chat.theme.panel.tab;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    private final SparseArray<d> a;

    @NotNull
    private final SparseArray<c> b;
    private int c;

    public static final class a implements com.yy.appbase.callback.e {
        final /* synthetic */ e a;
        final /* synthetic */ Integer b;
        final /* synthetic */ Context c;
        final /* synthetic */ UpgradeData d;
        final /* synthetic */ ThemeLevel e;
        final /* synthetic */ boolean f;

        a(e r1, Integer r2, Context r3, UpgradeData r4, ThemeLevel r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "container");
            int r11 = 0;
            m.l("ThemeTabCreator", "mCache size = " + this.a.g().size(), new Object[0]);
            SparseArray<c> r12 = this.a.g();
            Integer r0 = this.b;
            Intrinsics.checkNotNullExpressionValue(r0, "lv");
            if (r12.indexOfKey(r0.intValue()) < 0) goto L6;
            SparseArray<c> r13 = this.a.g();
            Integer r14 = this.b;
            Intrinsics.checkNotNullExpressionValue(r14, "lv");
            c r15 = r13.get(r14.intValue());
            Intrinsics.checkNotNullExpressionValue(r15, "mThemeLevelCache.get(lv)");
            return r15;
        L6:
            c r16 = new c(this.c);
            UpgradeData r1 = this.d;
            Integer r2 = null;
            if (r1 == null) goto L9;
            Integer r3 = r1.cur_lv;
        L11:
            if (Intrinsics.c(r3, this.e.lv) == false) goto L19;
            UpgradeData r4 = this.d;
            if (r4 == null) goto L17;
            Long r5 = r4.cur_val;
            if (r5 == null) goto L17;
            int r6 = (int) r5.longValue();
        L18:
            int r7 = (int) this.e.end_val.longValue();
            boolean r8 = this.f;
            Long r17 = this.e.adder_time;
            Intrinsics.checkNotNullExpressionValue(r17, "levelInfo.adder_time");
            r16.s3(r6, r7, r8, r17.longValue());
        L26:
            String r18 = this.e.preview_url;
            Intrinsics.checkNotNullExpressionValue(r18, "levelInfo.preview_url");
            Integer r19 = this.b;
            Intrinsics.checkNotNullExpressionValue(r19, "lv");
            r16.r3(r18, r19.intValue(), (int) this.e.end_val.longValue());
            SparseArray<c> r110 = this.a.g();
            Integer r20 = this.b;
            Intrinsics.checkNotNullExpressionValue(r20, "lv");
            r110.put(r20.intValue(), r16);
            return r16;
        L17:
            r6 = 0;
            goto L18
        L19:
            Integer r21 = this.e.lv;
            Intrinsics.checkNotNullExpressionValue(r21, "levelInfo.lv");
            int r22 = r21.intValue();
            UpgradeData r23 = this.d;
            if (r23 == null) goto L22;
            r2 = r23.cur_lv;
        L22:
            if (r2 == null) goto L25;
            r11 = r2.intValue();
        L25:
            Long r24 = this.e.end_val;
            Intrinsics.checkNotNullExpressionValue(r24, "levelInfo.end_val");
            r16.t3(r22, r11, r24.longValue());
            goto L26
        L9:
            r3 = null;
            goto L11
        }
    }

    public static final class b implements com.yy.appbase.callback.e {
        final /* synthetic */ e a;
        final /* synthetic */ Integer b;
        final /* synthetic */ Context c;
        final /* synthetic */ ThemeInfo d;
        final /* synthetic */ List<ThemeLevel> e;
        final /* synthetic */ List<GiftItemInfo> f;
        final /* synthetic */ boolean g;
        final /* synthetic */ SparseArray<Long> h;

        /* JADX WARN: Multi-variable type inference failed */
        b(e r1, Integer r2, Context r3, ThemeInfo r4, List<ThemeLevel> r5, List<? extends GiftItemInfo> r6, boolean r7, SparseArray<Long> r8) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "container");
            m.l("ThemeTabCreator", "mCache size = " + this.a.f().size(), new Object[0]);
            SparseArray<d> r11 = this.a.f();
            Integer r0 = this.b;
            Intrinsics.checkNotNullExpressionValue(r0, "themeId");
            if (r11.indexOfKey(r0.intValue()) < 0) goto L6;
            SparseArray<d> r12 = this.a.f();
            Integer r13 = this.b;
            Intrinsics.checkNotNullExpressionValue(r13, "themeId");
            d r14 = r12.get(r13.intValue());
            Intrinsics.checkNotNullExpressionValue(r14, "mThemeCache.get(themeId)");
            return r14;
        L6:
            d r15 = new d(this.c);
            if (r10 != 0) goto L9;
            r15.z();
        L10:
            List<String> r3 = this.a.h(this.d, this.e);
            String r4 = this.d.name;
            Intrinsics.checkNotNullExpressionValue(r4, "themeInfo.name");
            List<GiftItemInfo> r5 = this.f;
            List<String> r6 = this.d.emoji_imgs;
            Intrinsics.checkNotNullExpressionValue(r6, "themeInfo.emoji_imgs");
            r15.w3(r3, r4, r5, r6, this.g);
            e r16 = this.a;
            Integer r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "themeId");
            r15.y3(r16.i(r1.intValue(), this.h));
            SparseArray<d> r17 = this.a.f();
            Integer r2 = this.b;
            Intrinsics.checkNotNullExpressionValue(r2, "themeId");
            r17.put(r2.intValue(), r15);
            return r15;
        L9:
            r15.J3();
            goto L10
        }
    }

    public e() {
        this.a = new SparseArray();
        this.b = new SparseArray();
    }

    public static /* synthetic */ void m(e r0, d r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.l(r1);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.chat.theme.data.a a(@NotNull Context r9, int r10, @NotNull ThemeLevel r11, @Nullable UpgradeData r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r11, "levelInfo");
        if (this.c == r10) goto L5;
        d();
        this.c = r10;
    L5:
        Integer r3 = r11.lv;
        return new com.yy.hiyo.channel.plugins.chat.theme.data.a.C1565a().b(r11).c(new a(this, r3, r9, r12, r11, r13)).a();
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.chat.theme.data.a b(@NotNull Context r13, @NotNull ThemeInfo r14, @NotNull List<ThemeLevel> r15, @NotNull SparseArray<Long> r16, @NotNull List<? extends GiftItemInfo> r17, boolean r18) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, "themeInfo");
        Intrinsics.checkNotNullParameter(r15, "levelList");
        Intrinsics.checkNotNullParameter(r16, "myThemeCountList");
        Intrinsics.checkNotNullParameter(r17, "giftList");
        Integer r2 = r14.theme_id;
        return new com.yy.hiyo.channel.plugins.chat.theme.data.a.C1565a().d(r14).e(h(r14, r15)).c(new b(this, r2, r13, r14, r15, r17, r18, r16)).a();
    }

    public final void c() {
        e();
        d();
    }

    public final void d() {
        if (this.b.size() <= 0) goto L15;
        int r0 = 0;
        int r1 = this.b.size();
    L5:
        if (r0 >= r1) goto L10;
        c r2 = this.b.valueAt(r0);
        if (r2 == null) goto L9;
        r2.destroy();
    L9:
        r0 = r0 + 1;
        goto L5
    L10:
        this.b.clear();
        return;
    }

    public final void e() {
        if (this.a.size() <= 0) goto L15;
        int r0 = 0;
        int r1 = this.a.size();
    L5:
        if (r0 >= r1) goto L10;
        d r2 = this.a.valueAt(r0);
        if (r2 == null) goto L9;
        r2.destroy();
    L9:
        r0 = r0 + 1;
        goto L5
    L10:
        this.a.clear();
        return;
    }

    @NotNull
    public final SparseArray<d> f() {
        return this.a;
    }

    @NotNull
    public final SparseArray<c> g() {
        return this.b;
    }

    @NotNull
    public final List<String> h(@NotNull ThemeInfo r8, @NotNull List<ThemeLevel> r9) {
        Intrinsics.checkNotNullParameter(r8, "themeInfo");
        Intrinsics.checkNotNullParameter(r9, "levelList");
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
        String r2 = "";
        String r3 = r2;
    L4:
        if (r10.hasNext() == false) goto L22;
        ThemeLevel r4 = (ThemeLevel) r10.next();
        if (Intrinsics.c(r4.theme_id, r8.theme_id) == false) goto L4;
        if (TextUtils.isEmpty(r2) == false) goto L17;
        if (g.a() <= 1) goto L12;
    L14:
        r2 = r4.preview_url;
    L15:
        Intrinsics.checkNotNullExpressionValue(r2, "{\n                      …url\n                    }");
        goto L17
    L12:
        if (TextUtils.isEmpty(r4.low_preview_url) == true) goto L14;
        r2 = r4.low_preview_url;
    L17:
        if (TextUtils.isEmpty(r3) == false) goto L20;
        r3 = r4.enter_preview_url;
        Intrinsics.checkNotNullExpressionValue(r3, "it.enter_preview_url");
    L20:
        if (TextUtils.isEmpty(r2) == true) goto L4;
        TextUtils.isEmpty(r3);
        goto L4
    L22:
        r0.add(r2);
        r0.add(r3);
        String r11 = r8.gift_preview_url;
        Intrinsics.checkNotNullExpressionValue(r11, "themeInfo.gift_preview_url");
        r0.add(r11);
        String r12 = r8.emoji_preview_url;
        Intrinsics.checkNotNullExpressionValue(r12, "themeInfo.emoji_preview_url");
        r0.add(r12);
        if (TextUtils.isEmpty(r8.mic_border) == true) goto L25;
        String r13 = r8.mic_border_preview;
        Intrinsics.checkNotNullExpressionValue(r13, "themeInfo.mic_border_preview");
        r0.add(r13);
    L26:
        return r0;
    L25:
        r0.add("");
        goto L26
    }

    public final int i(int r2, @NotNull SparseArray<Long> r3) {
        Intrinsics.checkNotNullParameter(r3, "myThemeCountList");
        if (r3.indexOfKey(r2) >= 0) goto L5;
        return 0;
    L5:
        return (int) r3.get(r2).longValue();
    }

    @Nullable
    public final d j(int r2) {
        if (this.a.indexOfKey(r2) >= 0) goto L5;
        return null;
    L5:
        return this.a.get(r2);
    }

    @Nullable
    public final c k(int r2) {
        if (this.b.indexOfKey(r2) >= 0) goto L5;
        return null;
    L5:
        return this.b.get(r2);
    }

    public final void l(@Nullable d r5) {
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        d r2 = this.a.valueAt(r1);
        if (r2 == null) goto L9;
        if (Intrinsics.c(r2, r5) == true) goto L9;
        r2.J3();
    L9:
        r1 = r1 + 1;
        goto L3
    }
}
