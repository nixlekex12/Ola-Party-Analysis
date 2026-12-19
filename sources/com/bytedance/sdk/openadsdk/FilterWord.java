package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FilterWord {
    private List<FilterWord> Jd;
    private String icD;
    private String pvs;
    private boolean vG;

    public FilterWord() {
    }

    public FilterWord(String r1, String r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public void addOption(FilterWord r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.Jd != null) goto L7;
        this.Jd = new ArrayList();
    L7:
        this.Jd.add(r2);
    }

    public String getId() {
        return this.pvs;
    }

    public boolean getIsSelected() {
        return this.vG;
    }

    public String getName() {
        return this.icD;
    }

    public List<FilterWord> getOptions() {
        return this.Jd;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> r0 = this.Jd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.pvs) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.icD) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void setId(String r1) {
        this.pvs = r1;
    }

    public void setIsSelected(boolean r1) {
        this.vG = r1;
    }

    public void setName(String r1) {
        this.icD = r1;
    }
}
