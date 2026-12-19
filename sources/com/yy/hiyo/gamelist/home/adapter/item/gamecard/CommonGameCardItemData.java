package com.yy.hiyo.gamelist.home.adapter.item.gamecard;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.ui.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.UserTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonGameCardItemData extends AGameItemData {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final HashMap<Integer, d> mLayoutParamInfoMap = null;

    @Nullable
    private ItemAdvertising ad;

    @Nullable
    private d layoutParamInfo;

    @Nullable
    private String sizePostfix;
    private int uiType;
    private boolean useCrossFade;

    @Nullable
    private UserTag userTag;

    @Nullable
    private String userTagIconUrl;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface HomeGameUiType {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        mLayoutParamInfoMap = new HashMap();
    }

    public CommonGameCardItemData() {
        this(0);
    }

    public CommonGameCardItemData(int r1) {
        setUiType(r1);
    }

    public static /* synthetic */ void getUiType$annotations() {
    }

    private final void initLayoutParam(int r7) {
        HashMap<Integer, d> r0 = mLayoutParamInfoMap;
        d r1 = r0.get(Integer.valueOf(r7));
        if (r1 != null) goto L20;
        if (r7 != 0) goto L6;
        int r2 = (k.d() * 160) / 360;
        d r5 = new d(r2, (r2 * 13) / 16, (r2 * 5) / 8);
    L18:
        r1 = r5;
    L19:
        r0.put(Integer.valueOf(r7), r1);
        goto L20
    L6:
        if (r7 == 1) goto L16;
        if (r7 != 2) goto L9;
    L14:
        int r3 = (k.d() * 103) / 360;
        d r4 = new d(r3, (r3 * 134) / 103, r3);
    L15:
        r1 = r4;
        goto L19
    L9:
        if (r7 != 3) goto L11;
        int r6 = k.d();
        int r8 = AModuleData.DP_15;
        int r9 = (r6 - r8) - r8;
        int r10 = AModuleData.DP_10;
        int r11 = ((r9 - r10) - r10) / 3;
        r4 = new d(r11, (r11 * 13) / 10, r11);
        goto L15
    L11:
        if (r7 == 4) goto L14;
        int r12 = (k.d() * 160) / 360;
        r5 = new d(r12, (r12 * 13) / 16, (r12 * 5) / 8);
        goto L18
    L16:
        int r13 = k.d();
        int r14 = AModuleData.DP_15;
        int r15 = (((r13 - r14) - r14) - AModuleData.DP_10) / 2;
        r5 = new d(r15, (r15 * 138) / 182, (r15 * 108) / 182);
    L20:
        this.layoutParamInfo = r1;
        int r16 = r1.c();
        d r17 = this.layoutParamInfo;
        if (r17 == null) goto L23;
        int r18 = r17.a();
    L24:
        this.sizePostfix = x1.v(r16, r18, true);
        return;
    L23:
        r18 = 0;
        goto L24
    }

    @Nullable
    public final ItemAdvertising getAd() {
        return this.ad;
    }

    @Nullable
    public final d getLayoutParamInfo() {
        return this.layoutParamInfo;
    }

    @Nullable
    public final String getSizePostfix() {
        return this.sizePostfix;
    }

    public final int getUiType() {
        return this.uiType;
    }

    public final boolean getUseCrossFade() {
        return this.useCrossFade;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData
    @Nullable
    public UserTag getUserTag() {
        return this.userTag;
    }

    @Nullable
    public final String getUserTagIconUrl() {
        return this.userTagIconUrl;
    }

    public final void setAd(@Nullable ItemAdvertising r1) {
        this.ad = r1;
    }

    public final void setLayoutParamInfo(@Nullable d r1) {
        this.layoutParamInfo = r1;
    }

    public final void setSizePostfix(@Nullable String r1) {
        this.sizePostfix = r1;
    }

    public final void setUiType(int r1) {
        this.uiType = r1;
        initLayoutParam(r1);
    }

    public final void setUseCrossFade(boolean r1) {
        this.useCrossFade = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData
    public void setUserTag(@Nullable UserTag r3) {
        this.userTag = r3;
        boolean r0 = false;
        if (r3 == null) goto L12;
        String r4 = r3.icon;
        if (r4 == null) goto L12;
        if (r4.length() <= 0) goto L9;
        boolean r5 = true;
    L10:
        if (r5 != true) goto L12;
        r0 = true;
        goto L12
    L9:
        r5 = false;
    L12:
        if (r0 == false) goto L15;
        int r6 = CommonExtensionsKt.d(20).intValue();
        String r7 = x1.v(r6, r6, true);
        Intrinsics.checkNotNullExpressionValue(r7, "getThumbnailPostfixPx(size, size, true)");
        StringBuilder r1 = new StringBuilder();
        UserTag r2 = getUserTag();
        Intrinsics.e(r2);
        r1.append(r2.icon);
        r1.append(r7);
        this.userTagIconUrl = r1.toString();
        return;
    }

    public final void setUserTagIconUrl(@Nullable String r1) {
        this.userTagIconUrl = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20005;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
