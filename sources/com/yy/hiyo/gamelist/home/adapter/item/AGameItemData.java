package com.yy.hiyo.gamelist.home.adapter.item;

import android.text.TextUtils;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameLabel;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.tag.m;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.TabUIType;
import net.ihago.rec.srv.home.UserTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AGameItemData extends AItemData {

    @NotNull
    public static final a Companion = null;
    private final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.base.c $$delegate_0;

    @JvmField
    @Nullable
    public String bgColor;

    @Nullable
    private String biggerBgUrl;

    @JvmField
    public int dataType;

    @JvmField
    @NotNull
    public String desc;

    @Nullable
    private com.yy.hiyo.gamelist.home.data.c flagIcon;

    @JvmField
    @Nullable
    public GameInfo gameInfo;

    @JvmField
    @Nullable
    public GameLabel gameLabel;

    @JvmField
    @Nullable
    public String gameSvgaUrl;

    @JvmField
    @Nullable
    public String iconAbId;

    @JvmField
    @Nullable
    public String jumpUri;

    @JvmField
    public boolean keyNoteDesc;

    @JvmField
    public int player;

    @JvmField
    @Nullable
    public String rectangleCover;

    @JvmField
    @Nullable
    public String squareCover;

    @JvmField
    @Nullable
    public Map<String, m> tag;

    @JvmField
    @Nullable
    public String tagUrl;

    @JvmField
    @Nullable
    public String title;

    @Nullable
    private UserTag userTag;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AGameItemData() {
        this.$$delegate_0 = new com.yy.hiyo.gamelist.home.adapter.item.base.c(-1);
        this.desc = "";
    }

    @Deprecated
    public static /* synthetic */ void getGameInfo$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getGameLabel$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTagUrl$annotations() {
    }

    private final boolean isShowTagModule(long r4) {
        if (r4 != TabUIType.TabUITypeGrid_n_2_Withtag.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (r4 == TabUIType.TabUITypeGrid_n_3_Withtag.getValue()) goto L8;
        return false;
    }

    @Nullable
    public final String getBiggerBgUrl() {
        return this.biggerBgUrl;
    }

    @Nullable
    public final com.yy.hiyo.gamelist.home.data.c getFlagIcon() {
        return this.flagIcon;
    }

    @NotNull
    public final String getGid() {
        String r0 = this.itemId;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
    L15:
        String r2 = this.itemId;
        if (r2 != null) goto L19;
        return "";
    L19:
        return r2;
    L11:
        if (com.yy.base.g.f == false) goto L15;
        throw new IllegalStateException("itemId is null, class " + getClass().getSimpleName() + ", " + this.itemId + ", " + this.title);
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public UserTag getUserTag() {
        return this.userTag;
    }

    public final boolean isEnableTagIcon() {
        Map<String, m> r0 = this.tag;
        if (r0 == null) goto L11;
        Intrinsics.e(r0);
        if (r.f(r0.values()) == true) goto L11;
        AModuleData r1 = this.moduleData;
        if (r1 == null) goto L11;
        Intrinsics.e(r1);
        if (isShowTagModule(r1.tabUiType) == false) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean isHagoUri() {
        return com.yy.base.env.a.b(this.jumpUri);
    }

    public final void setBiggerBgUrl(@Nullable String r1) {
        this.biggerBgUrl = r1;
    }

    public final void setFlagIcon(@Nullable com.yy.hiyo.gamelist.home.data.c r1) {
        this.flagIcon = r1;
    }

    public void setUserTag(@Nullable UserTag r1) {
        this.userTag = r1;
    }

    public void setViewType(int r2) {
        this.$$delegate_0.a(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "AGameItemData(gid: " + getGid() + ')';
    }

    public final boolean useJumpUri() {
        int r0 = this.dataType;
        if (r0 == 3) goto L9;
        if (r0 == 4) goto L9;
        if (r0 == 5) goto L9;
    L11:
        return false;
    L9:
        if (TextUtils.isEmpty(this.jumpUri) == true) goto L11;
        return true;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return this.$$delegate_0.b();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
