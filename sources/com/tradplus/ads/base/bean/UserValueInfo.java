package com.tradplus.ads.base.bean;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class UserValueInfo implements Serializable {
    private String configByEcpmUid;
    private ArrayList<EcpmList> ecpmList;
    private float ecpmMax;
    private float ecpmMin;
    private int ecpm_type;
    private int imp_times;
    private ArrayList<Double> impressionEcpm;
    private int status;
    private float uvaEcpm;
    private String uva_ecpm_range;

    public static class EcpmList implements Serializable {
        private float max;
        private float min;
        private String priceRange;

        public EcpmList() {
        }

        public float getMax() {
            return this.max;
        }

        public float getMin() {
            return this.min;
        }

        public String getPriceRange() {
            return this.priceRange;
        }

        public void setMax(float r1) {
            this.max = r1;
        }

        public void setMin(float r1) {
            this.min = r1;
        }

        public void setPriceRange(String r1) {
            this.priceRange = r1;
        }

        public String toString() {
            return "ConfigEcpmList{max=" + this.max + ", min=" + this.min + ", priceRange='" + this.priceRange + "'}";
        }
    }

    public UserValueInfo() {
    }

    public String getConfigByEcpmUid() {
        return this.configByEcpmUid;
    }

    public ArrayList<EcpmList> getEcpmList() {
        return this.ecpmList;
    }

    public float getEcpmMax() {
        return this.ecpmMax;
    }

    public float getEcpmMin() {
        return this.ecpmMin;
    }

    public int getEcpm_type() {
        return this.ecpm_type;
    }

    public int getImp_times() {
        return this.imp_times;
    }

    public ArrayList<Double> getImpressionEcpm() {
        return this.impressionEcpm;
    }

    public int getStatus() {
        return this.status;
    }

    public float getUvaEcpm() {
        return this.uvaEcpm;
    }

    public String getUvaEcpmRange() {
        return this.uva_ecpm_range;
    }

    public String getUva_ecpm_range() {
        return this.uva_ecpm_range;
    }

    public void setConfigByEcpmUid(String r1) {
        this.configByEcpmUid = r1;
    }

    public void setEcpmList(ArrayList<EcpmList> r1) {
        this.ecpmList = r1;
    }

    public void setEcpmMax(float r1) {
        this.ecpmMax = r1;
    }

    public void setEcpmMin(float r1) {
        this.ecpmMin = r1;
    }

    public void setEcpm_type(int r1) {
        this.ecpm_type = r1;
    }

    public void setImp_times(int r1) {
        this.imp_times = r1;
    }

    public void setImpressionEcpm(ArrayList<Double> r1) {
        this.impressionEcpm = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setUvaEcpm(float r1) {
        this.uvaEcpm = r1;
    }

    public void setUvaEcpmRange(String r1) {
        this.uva_ecpm_range = r1;
    }

    public void setUva_ecpm_range(String r1) {
        this.uva_ecpm_range = r1;
    }

    public String toString() {
        return "UserValueInfo{ecpmList=" + this.ecpmList + ", impressionEcpm=" + this.impressionEcpm + ", configByEcpmUid='" + this.configByEcpmUid + "', uva_ecpm_range='" + this.uva_ecpm_range + "', ecpmMax=" + this.ecpmMax + ", ecpmMin=" + this.ecpmMin + ", status=" + this.status + ", imp_times=" + this.imp_times + ", ecpm_type=" + this.ecpm_type + ", uvaEcpm=" + this.uvaEcpm + '}';
    }
}
