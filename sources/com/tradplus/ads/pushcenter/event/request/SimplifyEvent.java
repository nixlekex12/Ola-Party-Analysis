package com.tradplus.ads.pushcenter.event.request;

import android.text.TextUtils;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.pushcenter.event.utils.SegmentIds;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SimplifyEvent {
    private String apid;
    private String as;
    private String asu;
    private String bucket_id;
    private String channel;
    private String custom_data;
    private String custom_show_data;
    private String ec;
    private String ecpm;
    private String ecpm_cny;
    private String ecpm_precision;
    private String eid;
    private String iar;
    private String lt;
    private String luid;
    private String nbr;
    private String requestId;
    private String rt;
    private String scid;
    private String segment_id;
    private String sub_channel;
    private String use_time;
    private String user_id;
    private String uva_ecpm_range;

    public SimplifyEvent() {
    }

    public SimplifyEvent(String r1) {
        this.eid = r1;
        setCustomMap();
    }

    private void setCustomPlacementMap() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L6;
        r0.putAll(r1);
    L6:
        if (TextUtils.isEmpty(this.luid) == true) goto L12;
        Map<String, Map<String, String>> r2 = SegmentUtils.customPlacementMap;
        if (r2 == null) goto L12;
        if (r2.get(this.luid) == null) goto L12;
        r0.putAll(SegmentUtils.customPlacementMap.get(this.luid));
    L12:
        int r3 = 0;
    L13:
        String[] r4 = SegmentUtils.fieldProtection;
        if (r3 >= r4.length) goto L19;
        if (r0.get(r4[r3]) == null) goto L18;
        r0.remove(SegmentUtils.fieldProtection[r3]);
    L18:
        r3 = r3 + 1;
        goto L13
    L19:
        setUser_id((String) r0.get("user_id"));
        if (r0.containsKey("channel") == false) goto L23;
        setChannel((String) r0.get("channel"));
    L23:
        if (r0.containsKey("sub_channel") == false) goto L26;
        setSub_channel((String) r0.get("sub_channel"));
    L26:
        if (r0.containsKey("custom_data") == false) goto L32;
        setCustom_data((String) r0.get("custom_data"));
        return;
    }

    public String getApid() {
        return this.apid;
    }

    public String getAs() {
        return this.as;
    }

    public String getAsu() {
        return this.asu;
    }

    public String getBucket_id() {
        return this.bucket_id;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getCustom_data() {
        return this.custom_data;
    }

    public String getCustom_show_data() {
        return this.custom_show_data;
    }

    public String getEc() {
        return this.ec;
    }

    public String getEcpm() {
        return this.ecpm;
    }

    public String getEcpm_cny() {
        return this.ecpm_cny;
    }

    public String getEcpm_precision() {
        return this.ecpm_precision;
    }

    public String getEid() {
        return this.eid;
    }

    public String getIar() {
        return this.iar;
    }

    public String getLt() {
        return this.lt;
    }

    public String getLuid() {
        return this.luid;
    }

    public String getNbr() {
        return this.nbr;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRt() {
        return this.rt;
    }

    public String getScid() {
        return this.scid;
    }

    public String getSegment_id() {
        return this.segment_id;
    }

    public String getSub_channel() {
        return this.sub_channel;
    }

    public String getUse_time() {
        return this.use_time;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public String getUva_ecpm_range() {
        return this.uva_ecpm_range;
    }

    public void setApid(String r1) {
        this.apid = r1;
    }

    public void setAs(String r1) {
        this.as = r1;
    }

    public void setAsu(String r1) {
        this.asu = r1;
    }

    public void setBucket_id(String r1) {
        this.bucket_id = r1;
    }

    public void setChannel(String r1) {
        this.channel = r1;
    }

    protected void setCustomMap() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L5;
        r0.putAll(r1);
    L5:
        int r2 = 0;
    L6:
        String[] r3 = SegmentUtils.fieldProtection;
        if (r2 >= r3.length) goto L12;
        if (r0.get(r3[r2]) == null) goto L11;
        r0.remove(SegmentUtils.fieldProtection[r2]);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        setUser_id((String) r0.get("user_id"));
        if (r0.containsKey("channel") == false) goto L16;
        setChannel((String) r0.get("channel"));
    L16:
        if (r0.containsKey("sub_channel") == false) goto L19;
        setSub_channel((String) r0.get("sub_channel"));
    L19:
        if (r0.containsKey("custom_data") == false) goto L25;
        setCustom_data((String) r0.get("custom_data"));
        return;
    }

    public void setCustom_data(String r1) {
        this.custom_data = r1;
    }

    public void setCustom_show_data(String r1) {
        this.custom_show_data = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setEcpm_cny(String r1) {
        this.ecpm_cny = r1;
    }

    public void setEcpm_precision(String r1) {
        this.ecpm_precision = r1;
    }

    public void setEid(String r1) {
        this.eid = r1;
    }

    public void setIar(String r1) {
        this.iar = r1;
    }

    public void setLt(String r1) {
        this.lt = r1;
    }

    public void setLuid(String r3) {
        SegmentIds r0 = TPDataManager.getInstance().getSegmentIds(r3);
        if (r0 == null) goto L5;
        setBucket_id(r0.getBucket_id());
        setSegment_id(r0.getSegment_id());
    L5:
        this.luid = r3;
        setCustomPlacementMap();
    }

    public void setNbr(String r1) {
        this.nbr = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setRt(String r1) {
        this.rt = r1;
    }

    public void setScid(String r1) {
        this.scid = r1;
    }

    public void setSegment_id(String r1) {
        this.segment_id = r1;
    }

    public void setSub_channel(String r1) {
        this.sub_channel = r1;
    }

    public void setUse_time(String r1) {
        this.use_time = r1;
    }

    public void setUser_id(String r1) {
        this.user_id = r1;
    }

    public void setUva_ecpm_range(String r1) {
        this.uva_ecpm_range = r1;
    }
}
