package com.yy.hiyo.videoeffect.orangefilter.data;

import com.yy.appbase.data.EffectMaskDBBean;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class MaskCategory {

    @Nullable
    private List<EffectMaskDBBean> emoticons;

    @Nullable
    private transient StickerGroupExpandJson extendObj;

    @Nullable
    private String groupExpandJson;
    private int id;

    @Nullable
    private String name;

    @Nullable
    private String selectedThumb;

    public MaskCategory() {
    }

    @Nullable
    public final List<EffectMaskDBBean> getEmoticons() {
        return this.emoticons;
    }

    @Nullable
    public final String getGroupExpandJson() {
        return this.groupExpandJson;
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

    public final void setEmoticons(@Nullable List<EffectMaskDBBean> r1) {
        this.emoticons = r1;
    }

    public final void setGroupExpandJson(@Nullable String r1) {
        this.groupExpandJson = r1;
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
