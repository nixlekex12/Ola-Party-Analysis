package com.yy.hiyo.bbs.base.bean.postinfo;

import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.k;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class UnknowPostInfo extends BasePostInfo implements k {

    @Nullable
    private TextSectionInfo textSection;

    public UnknowPostInfo(@Nullable TextSectionInfo r1) {
        this.textSection = r1;
    }

    @Nullable
    public final TextSectionInfo getTextSection() {
        return this.textSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.k
    @Nullable
    public TextSectionInfo getTextSectionInfo() {
        return this.textSection;
    }

    public final void setTextSection(@Nullable TextSectionInfo r1) {
        this.textSection = r1;
    }
}
