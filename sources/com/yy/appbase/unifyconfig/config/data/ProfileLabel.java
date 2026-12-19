package com.yy.appbase.unifyconfig.config.data;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class ProfileLabel implements MultiItemEntity, Serializable {
    public static final int TEXT_CONTENT = 1;
    public static final int TEXT_TITLE = 0;
    private String category;
    private String color;
    private int itemId;
    private String name;
    private Integer sex;
    private int type;

    public ProfileLabel() {
    }

    public ProfileLabel(String r1) {
        this.name = r1;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L20;
        ProfileLabel r6 = (ProfileLabel) r5;
        if (this.itemId == r6.itemId) goto L13;
        return false;
    L13:
        String r2 = this.name;
        String r7 = r6.name;
        if (r2 != null) goto L21;
        if (r7 == null) goto L22;
        return false;
    L22:
        return true;
    L21:
        return r2.equals(r7);
    }

    public String getCategory() {
        return this.category;
    }

    public String getColor() {
        return this.color;
    }

    public int getItemId() {
        return this.itemId;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public Integer getSex() {
        return this.sex;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        int r0 = this.itemId * 31;
        String r1 = this.name;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    public void setCategory(String r1) {
        this.category = r1;
    }

    public void setColor(String r1) {
        this.color = r1;
    }

    public void setItemId(int r1) {
        this.itemId = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setSex(Integer r1) {
        this.sex = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }
}
