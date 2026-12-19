package com.yy.hiyo.bbs.base.bean.sectioninfo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class TextSectionInfo extends b {

    @SerializedName("at_type")
    @Nullable
    private Integer mAtType;

    @NotNull
    private String mFullText;

    @SerializedName("l")
    @Nullable
    private Integer mLength;

    @SerializedName("mentioned_index_list")
    @Nullable
    private ArrayList<Integer> mMentionedIndexList;

    @SerializedName("mentioned_list")
    @Nullable
    private ArrayList<String> mMentionedList;

    @SerializedName("mentioned_uid_list")
    @Nullable
    private ArrayList<Long> mMentionedUidList;

    @SerializedName("txt")
    @Nullable
    private String mTxt;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @Nullable
    private String mUrl;

    public TextSectionInfo() {
        this.mAtType = 0;
        String r0 = this.mTxt;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        this.mFullText = r0;
    }

    @NotNull
    public final String getContentText() {
        if (CommonExtensionsKt.k(this.mFullText) == true) goto L9;
        String r0 = this.mTxt;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    L9:
        return this.mFullText;
    }

    @Nullable
    public final Integer getMAtType() {
        return this.mAtType;
    }

    @NotNull
    public final String getMFullText() {
        return this.mFullText;
    }

    @Nullable
    public final Integer getMLength() {
        return this.mLength;
    }

    @Nullable
    public final ArrayList<Integer> getMMentionedIndexList() {
        return this.mMentionedIndexList;
    }

    @Nullable
    public final ArrayList<String> getMMentionedList() {
        return this.mMentionedList;
    }

    @Nullable
    public final ArrayList<Long> getMMentionedUidList() {
        return this.mMentionedUidList;
    }

    @Nullable
    public final String getMTxt() {
        return this.mTxt;
    }

    @Nullable
    public final String getMUrl() {
        return this.mUrl;
    }

    public final void setMAtType(@Nullable Integer r1) {
        this.mAtType = r1;
    }

    public final void setMFullText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mFullText = r2;
    }

    public final void setMLength(@Nullable Integer r1) {
        this.mLength = r1;
    }

    public final void setMMentionedIndexList(@Nullable ArrayList<Integer> r1) {
        this.mMentionedIndexList = r1;
    }

    public final void setMMentionedList(@Nullable ArrayList<String> r1) {
        this.mMentionedList = r1;
    }

    public final void setMMentionedUidList(@Nullable ArrayList<Long> r1) {
        this.mMentionedUidList = r1;
    }

    public final void setMTxt(@Nullable String r1) {
        this.mTxt = r1;
    }

    public final void setMUrl(@Nullable String r1) {
        this.mUrl = r1;
    }

    @NotNull
    public String toString() {
        return "TextSectionInfo(mTxt=" + this.mTxt + ", mLength=" + this.mLength + ", mUrl=" + this.mUrl + ')';
    }
}
