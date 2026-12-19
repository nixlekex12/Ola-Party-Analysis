package com.ycloud.gpuimagefilter.param;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public com.ycloud.facedetection.model.a mDataDetectionPointInfo;
    protected String mDataDetectionPointInfoJson;
    public long mEndPtsMs;
    public WeakReference<com.ycloud.api.common.d> mFilterMessageCallbackRef;
    public Map<Long, String> mFilterMessages;
    public long mLastPtsMs;
    public int mOPType;
    public int mOPTypeSave;
    public int mParameterID;
    public Map<String, Object> mPrivateConf;
    public long mStartPtsMs;
    public Map<String, Object> mUIConf;
    public boolean mVisible;

    class a extends com.google.gson.reflect.a<com.ycloud.facedetection.model.a> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }
    }

    class b extends com.google.gson.reflect.a<com.ycloud.facedetection.model.a> {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }
    }

    public c() {
        this.mParameterID = -1;
        this.mStartPtsMs = -1;
        this.mEndPtsMs = -1;
        this.mLastPtsMs = -1;
        this.mVisible = true;
        this.mUIConf = new HashMap();
        this.mPrivateConf = new HashMap();
        this.mFilterMessageCallbackRef = new WeakReference(null);
        this.mFilterMessages = new HashMap();
    }

    private void marshallConfMap(JSONObject r4, Map<String, Object> r5, String r6, String r7, String r8) {
        r4.put(r6, r5.size());     // Catch: JSONException -> L7
        int r9 = 0;
        Iterator<Map.Entry<String, Object>> r10 = r5.entrySet().iterator();     // Catch: JSONException -> L7
    L4:
        if (r10.hasNext() == false) goto L13;
        Map.Entry<String, Object> r0 = r10.next();     // Catch: JSONException -> L7
        r4.put(r7 + r9, r0.getKey());     // Catch: JSONException -> L7
        r4.put(r8 + r9, r0.getValue());     // Catch: JSONException -> L7
        r9 = r9 + 1;
        goto L4
    L13:
        return;
    L7:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("BaseFilterParameter", "marshallConfMap error:" + e.getMessage());
    }

    private void marshallFilterMessageMap(JSONObject r4, Map<Long, String> r5, String r6, String r7, String r8) {
        r4.put(r6, r5.size());     // Catch: JSONException -> L7
        int r9 = 0;
        Iterator<Map.Entry<Long, String>> r10 = r5.entrySet().iterator();     // Catch: JSONException -> L7
    L4:
        if (r10.hasNext() == false) goto L13;
        Map.Entry<Long, String> r0 = r10.next();     // Catch: JSONException -> L7
        r4.put(r7 + r9, r0.getKey());     // Catch: JSONException -> L7
        r4.put(r8 + r9, r0.getValue());     // Catch: JSONException -> L7
        r9 = r9 + 1;
        goto L4
    L13:
        return;
    L7:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("BaseFilterParameter", "marshallFilterMessageMap error:" + e.getMessage());
    }

    private void parsePrivateConf() {
        Iterator<Map.Entry<String, Object>> r0 = this.mPrivateConf.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<String, Object> r1 = r0.next();
        if (r1.getKey().equalsIgnoreCase(com.ycloud.gpuimagefilter.utils.p.t) == false) goto L4;
        if ((r1.getValue() instanceof com.ycloud.facedetection.model.a) == false) goto L4;
        this.mDataDetectionPointInfo = (com.ycloud.facedetection.model.a) r1.getValue();
        this.mDataDetectionPointInfoJson = new com.google.gson.e().u(this.mDataDetectionPointInfo);
        goto L4
    L11:
        if (this.mPrivateConf.containsKey(com.ycloud.gpuimagefilter.utils.p.v) == true) goto L13;
        return;
    L13:
        if (this.mPrivateConf.containsKey(com.ycloud.gpuimagefilter.utils.p.w) == false) goto L41;
        Object r2 = this.mPrivateConf.get(com.ycloud.gpuimagefilter.utils.p.v);
        Object r3 = this.mPrivateConf.get(com.ycloud.gpuimagefilter.utils.p.w);
        if ((r2 instanceof Number) == true) goto L17;
        return;
    L17:
        if ((r3 instanceof String) == false) goto L43;
        String r4 = r3.toString();
        long r5 = 0;
        if ((r2 instanceof Integer) == false) goto L22;
        r5 = ((Integer) r2).intValue();
    L31:
        this.mFilterMessages.put(Long.valueOf(r5), r4);
        return;
    L22:
        if ((r2 instanceof Long) == false) goto L25;
        r5 = ((Long) r2).longValue();
        goto L31
    L25:
        if ((r2 instanceof Double) == false) goto L28;
        r5 = (long) ((Double) r2).doubleValue();
        goto L31
    L28:
        if ((r2 instanceof Float) == false) goto L30;
        r5 = (long) ((Float) r2).floatValue();
        goto L31
    L30:
        com.ycloud.toolbox.log.c.e("BaseFilterParameter", "parsePrivateConf error type:" + r2);
        goto L31
    L43:
        return;
    }

    private void unmarshallConfMap(JSONObject r4, Map<String, Object> r5, String r6, String r7, String r8) {
        r5.clear();     // Catch: JSONException -> L6
        int r9 = r4.getInt(r6);     // Catch: JSONException -> L6
        int r0 = 0;
    L3:
        if (r0 >= r9) goto L12;
        r5.put(r4.getString(r7 + r0), r4.get(r8 + r0));     // Catch: JSONException -> L6
        r0 = r0 + 1;
        goto L3
    L12:
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("BaseFilterParameter", "unmarshallConfMap error:" + e.getMessage());
    }

    private void unmarshallFilterMessageMap(JSONObject r4, Map<Long, String> r5, String r6, String r7, String r8) {
        r5.clear();     // Catch: JSONException -> L6
        int r9 = r4.getInt(r6);     // Catch: JSONException -> L6
        int r0 = 0;
    L3:
        if (r0 >= r9) goto L12;
        r5.put(Long.valueOf(r4.getLong(r7 + r0)), r4.getString(r8 + r0));     // Catch: JSONException -> L6
        r0 = r0 + 1;
        goto L3
    L12:
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("BaseFilterParameter", "unmarshallConfMap error:" + e.getMessage());
    }

    public void assign(c r3) {
        this.mParameterID = r3.mParameterID;
        this.mStartPtsMs = r3.mStartPtsMs;
        this.mEndPtsMs = r3.mEndPtsMs;
        this.mLastPtsMs = r3.mLastPtsMs;
        this.mVisible = r3.mVisible;
        this.mOPType = r3.mOPType;
        this.mOPTypeSave = r3.mOPTypeSave;
        this.mUIConf = new HashMap(r3.mUIConf);
        this.mFilterMessageCallbackRef = r3.mFilterMessageCallbackRef;
        this.mPrivateConf = new HashMap(r3.mPrivateConf);
        this.mDataDetectionPointInfo = r3.mDataDetectionPointInfo;
        this.mDataDetectionPointInfoJson = r3.mDataDetectionPointInfoJson;
        this.mFilterMessages = new HashMap(r3.mFilterMessages);
    }

    public c duplicate() {
    L12:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] occur: " + e.toString());
        e.printStackTrace();
        return null;
    L16:
        c r2 = (c) Class.forName(getClass().getCanonicalName()).newInstance();     // Catch: IllegalAccessException -> L6 InstantiationException -> L9 ClassNotFoundException -> L12
        r2.assign(this);     // Catch: IllegalAccessException -> L6 InstantiationException -> L9 ClassNotFoundException -> L12
        com.ycloud.toolbox.log.c.b(this, "BaseFilterParameter duplicated................");     // Catch: IllegalAccessException -> L6 InstantiationException -> L9 ClassNotFoundException -> L12
        return r2;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] occur: " + e.toString());     // Catch: ClassNotFoundException -> L12
        e.printStackTrace();     // Catch: ClassNotFoundException -> L12
        return null;
    L9:
        e = move-exception;
        e.printStackTrace();     // Catch: ClassNotFoundException -> L12
        com.ycloud.toolbox.log.c.e(this, "[exception] occur: " + e.toString());     // Catch: ClassNotFoundException -> L12
        return null;
    }

    public void marshall(JSONObject r13) {
        r13.put(com.ycloud.gpuimagefilter.utils.p.h, this.mStartPtsMs);     // Catch: JSONException -> L7
        r13.put(com.ycloud.gpuimagefilter.utils.p.i, this.mEndPtsMs);     // Catch: JSONException -> L7
        r13.put(com.ycloud.gpuimagefilter.utils.p.j, this.mLastPtsMs);     // Catch: JSONException -> L7
        r13.put(com.ycloud.gpuimagefilter.utils.p.k, this.mParameterID);     // Catch: JSONException -> L7
        r13.put(com.ycloud.gpuimagefilter.utils.p.m, this.mOPTypeSave);     // Catch: JSONException -> L7
        marshallConfMap(r13, this.mUIConf, com.ycloud.gpuimagefilter.utils.p.n, com.ycloud.gpuimagefilter.utils.p.o, com.ycloud.gpuimagefilter.utils.p.p);     // Catch: JSONException -> L7
        String r0 = this.mDataDetectionPointInfoJson;     // Catch: JSONException -> L7
        if (r0 == null) goto L5;
        r13.put(com.ycloud.gpuimagefilter.utils.p.u, r0);     // Catch: JSONException -> L7
    L5:
        marshallConfMap(r13, this.mPrivateConf, com.ycloud.gpuimagefilter.utils.p.q, com.ycloud.gpuimagefilter.utils.p.r, com.ycloud.gpuimagefilter.utils.p.s);     // Catch: JSONException -> L7
        marshallFilterMessageMap(r13, this.mFilterMessages, com.ycloud.gpuimagefilter.utils.p.x, com.ycloud.gpuimagefilter.utils.p.y, com.ycloud.gpuimagefilter.utils.p.z);     // Catch: JSONException -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    public String toString() {
        JSONObject r0 = new JSONObject();
        marshall(r0);
        return r0.toString();
    }

    public void unmarshall(JSONObject r14) throws JSONException {
        this.mStartPtsMs = r14.getLong(com.ycloud.gpuimagefilter.utils.p.h);
        this.mEndPtsMs = r14.getLong(com.ycloud.gpuimagefilter.utils.p.i);
        this.mLastPtsMs = r14.getLong(com.ycloud.gpuimagefilter.utils.p.j);
        this.mParameterID = r14.getInt(com.ycloud.gpuimagefilter.utils.p.k);
        int r0 = r14.getInt(com.ycloud.gpuimagefilter.utils.p.m);
        this.mOPType = r0;
        this.mOPTypeSave = r0;
        unmarshallConfMap(r14, this.mUIConf, com.ycloud.gpuimagefilter.utils.p.n, com.ycloud.gpuimagefilter.utils.p.o, com.ycloud.gpuimagefilter.utils.p.p);
        if (r14.isNull(com.ycloud.gpuimagefilter.utils.p.u) == true) goto L5;
        this.mDataDetectionPointInfoJson = r14.getString(com.ycloud.gpuimagefilter.utils.p.u);
        this.mDataDetectionPointInfo = (com.ycloud.facedetection.model.a) new com.google.gson.e().m(this.mDataDetectionPointInfoJson, new a(this).getType());
    L5:
        unmarshallConfMap(r14, this.mPrivateConf, com.ycloud.gpuimagefilter.utils.p.q, com.ycloud.gpuimagefilter.utils.p.r, com.ycloud.gpuimagefilter.utils.p.s);
        unmarshallFilterMessageMap(r14, this.mFilterMessages, com.ycloud.gpuimagefilter.utils.p.x, com.ycloud.gpuimagefilter.utils.p.y, com.ycloud.gpuimagefilter.utils.p.z);
    }

    public void unmarshall(JSONObject r7, long r8, long r10) throws JSONException {
        this.mStartPtsMs = r8;
        this.mEndPtsMs = r10;
        this.mParameterID = r7.getInt(com.ycloud.gpuimagefilter.utils.p.k);
        this.mOPType = r7.getInt(com.ycloud.gpuimagefilter.utils.p.m);
        unmarshallConfMap(r7, this.mUIConf, com.ycloud.gpuimagefilter.utils.p.n, com.ycloud.gpuimagefilter.utils.p.o, com.ycloud.gpuimagefilter.utils.p.p);
        if (r7.isNull(com.ycloud.gpuimagefilter.utils.p.u) == true) goto L5;
        this.mDataDetectionPointInfoJson = r7.getString(com.ycloud.gpuimagefilter.utils.p.u);
        this.mDataDetectionPointInfo = (com.ycloud.facedetection.model.a) new com.google.gson.e().m(this.mDataDetectionPointInfoJson, new b(this).getType());
    L5:
        unmarshallConfMap(r7, this.mPrivateConf, com.ycloud.gpuimagefilter.utils.p.q, com.ycloud.gpuimagefilter.utils.p.r, com.ycloud.gpuimagefilter.utils.p.s);
        unmarshallFilterMessageMap(r7, this.mFilterMessages, com.ycloud.gpuimagefilter.utils.p.x, com.ycloud.gpuimagefilter.utils.p.y, com.ycloud.gpuimagefilter.utils.p.z);
    }

    public void update(c r1) {
    }

    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        this.mOPType |= r3.getKey().intValue();
        this.mOPTypeSave |= r3.getKey().intValue();
        int r0 = r3.getKey().intValue();
        if (r0 != 2) goto L5;
        this.mUIConf = (Map) r3.getValue();
        return;
    L5:
        if (r0 != 8) goto L7;
        this.mPrivateConf = (Map) r3.getValue();
        parsePrivateConf();
        return;
    L7:
        if (r0 == 16) goto L10;
        return;
    L10:
        if ((r3.getValue() instanceof com.ycloud.api.common.d) == false) goto L15;
        this.mFilterMessageCallbackRef = new WeakReference((com.ycloud.api.common.d) r3.getValue());
        return;
    }
}
