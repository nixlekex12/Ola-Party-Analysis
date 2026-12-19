package com.yy.appbase.unifyconfig.config.data;

import androidx.annotation.Keep;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class ProfileLabelData {
    private String cateName;
    private List<ProfileLabel> itemsArray;

    public ProfileLabelData() {
    }

    public String getCateName() {
        return this.cateName;
    }

    public List<ProfileLabel> getItemsArray() {
        return this.itemsArray;
    }

    public void setCateName(String r1) {
        this.cateName = r1;
    }

    public void setItemsArray(List<ProfileLabel> r1) {
        this.itemsArray = r1;
    }
}
