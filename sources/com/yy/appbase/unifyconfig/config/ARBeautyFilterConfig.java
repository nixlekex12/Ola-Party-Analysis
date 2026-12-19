package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.data.ARBeautyData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ARBeautyFilterConfig extends a {
    private List<ARBeautyData> a;

    @Keep
    static class ARData {
        private int categoryId;
        private String groupExpandJson;
        private List<ARBeautyData> icons;
        private int id;
        private String name;
        private String selectedThumb;
        private String thumb;

        ARData() {
        }

        public int getCategoryId() {
            return this.categoryId;
        }

        public String getGroupExpandJson() {
            return this.groupExpandJson;
        }

        public List<ARBeautyData> getIcons() {
            return this.icons;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getSelectedThumb() {
            return this.selectedThumb;
        }

        public String getThumb() {
            return this.thumb;
        }

        public void setCategoryId(int r1) {
            this.categoryId = r1;
        }

        public void setGroupExpandJson(String r1) {
            this.groupExpandJson = r1;
        }

        public void setIcons(List<ARBeautyData> r1) {
            this.icons = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setName(String r1) {
            this.name = r1;
        }

        public void setSelectedThumb(String r1) {
            this.selectedThumb = r1;
        }

        public void setThumb(String r1) {
            this.thumb = r1;
        }
    }

    public ARBeautyFilterConfig() {
        this.a = new ArrayList();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.AR_BEAUTY_FILTER;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        ARData r3 = (ARData) com.yy.base.utils.json.a.j(r2, ARData.class);
        if (r3 == null) goto L6;
        this.a.addAll(r3.getIcons());
        return;
    }
}
