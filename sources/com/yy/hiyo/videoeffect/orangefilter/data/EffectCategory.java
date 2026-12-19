package com.yy.hiyo.videoeffect.orangefilter.data;

import com.google.gson.e;
import com.yy.appbase.data.EffectItemDBBean;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class EffectCategory {

    @Nullable
    private StickerGroupExpandJson extendObj;

    @Nullable
    private String groupExpandJson;

    @Nullable
    private List<EffectItemDBBean> icons;
    private int id;

    @Nullable
    private String name;

    @Nullable
    private String selectedThumb;

    public EffectCategory() {
    }

    @NotNull
    public final StickerGroupExpandJson getExtendObj() {
        String r0 = this.groupExpandJson;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        StickerGroupExpandJson r2 = this.extendObj;
        if (r2 == null) goto L16;
        Intrinsics.e(r2);
        return r2;
    L16:
        StickerGroupExpandJson r3 = (StickerGroupExpandJson) new e().l(this.groupExpandJson, StickerGroupExpandJson.class);
        this.extendObj = r3;
        Intrinsics.e(r3);
        return r3;
    L11:
        return new StickerGroupExpandJson();
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final String getGroupExpandJson() {
        return this.groupExpandJson;
    }

    @Nullable
    public final List<EffectItemDBBean> getIcons() {
        return this.icons;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSelectedThumb() {
        return this.selectedThumb;
    }

    public final void setGroupExpandJson(@Nullable String r1) {
        this.groupExpandJson = r1;
    }

    public final void setIcons(@Nullable List<EffectItemDBBean> r1) {
        this.icons = r1;
    }

    public final void setId(int r1) {
        this.id = r1;
    }

    public final void setName(@Nullable String r1) {
        this.name = r1;
    }

    public final void setSelectedThumb(@Nullable String r1) {
        this.selectedThumb = r1;
    }
}
