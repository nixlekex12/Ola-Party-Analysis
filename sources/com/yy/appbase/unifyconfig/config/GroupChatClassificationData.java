package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GroupChatClassificationData {

    @SerializedName("bg_color")
    @Nullable
    private String bgColor;

    @SerializedName("first_id")
    private int firstId;

    @SerializedName("game_id")
    @Nullable
    private String gameId;

    @SerializedName("game_ids")
    @Nullable
    private List<String> gameIds;

    @SerializedName("hint")
    @Nullable
    private String hint;

    @SerializedName("id")
    private int id;

    @SerializedName("is_family")
    private boolean isFamily;

    @SerializedName("item_icon")
    @Nullable
    private String itemIcon;

    @SerializedName("name")
    @Nullable
    private String name;

    @SerializedName("sub_classification")
    @Nullable
    private List<GroupChatClassificationData> subClassification;

    @SerializedName("text_color")
    @Nullable
    private String textColor;

    public GroupChatClassificationData() {
    }

    @Nullable
    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getFirstId() {
        return this.firstId;
    }

    @Nullable
    public final String getGameId() {
        return this.gameId;
    }

    @Nullable
    public final List<String> getGameIds() {
        return this.gameIds;
    }

    @Nullable
    public final String getHint() {
        return this.hint;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getItemIcon() {
        return this.itemIcon;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<GroupChatClassificationData> getSubClassification() {
        return this.subClassification;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean isFamily() {
        return this.isFamily;
    }

    public final void setBgColor(@Nullable String r1) {
        this.bgColor = r1;
    }

    public final void setFamily(boolean r1) {
        this.isFamily = r1;
    }

    public final void setFirstId(int r1) {
        this.firstId = r1;
    }

    public final void setGameId(@Nullable String r1) {
        this.gameId = r1;
    }

    public final void setGameIds(@Nullable List<String> r1) {
        this.gameIds = r1;
    }

    public final void setHint(@Nullable String r1) {
        this.hint = r1;
    }

    public final void setId(int r1) {
        this.id = r1;
    }

    public final void setItemIcon(@Nullable String r1) {
        this.itemIcon = r1;
    }

    public final void setName(@Nullable String r1) {
        this.name = r1;
    }

    public final void setSubClassification(@Nullable List<GroupChatClassificationData> r1) {
        this.subClassification = r1;
    }

    public final void setTextColor(@Nullable String r1) {
        this.textColor = r1;
    }

    @NotNull
    public String toString() {
        return "GroupChatClassificationData(id=" + this.id + ", name=" + this.name + ", textColor=" + this.textColor + ", bgColor=" + this.bgColor + ", gameId=" + this.gameId + ", itemIcon=" + this.itemIcon + ", hint=" + this.hint + ", isFamily=" + this.isFamily + ", firstId=" + this.firstId + ", subClassification=" + this.subClassification + ", gameIds=" + this.gameIds + ')';
    }
}
