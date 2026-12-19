package com.zing.zalo.zalosdk.core.http;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.zing.zalo.devicetrackingsdk.DeviceTracking;
import com.zing.zalo.zalosdk.ZaloOAuthResultCode;
import com.zing.zalo.zalosdk.core.log.Log;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class HttpClientRequest {
    private byte[] data;
    private String fileKey;
    private String fileName;
    public int liveResponseCode;
    private Map<String, String> mHeader;
    private Map<String, String> mParams;
    private Type mType;
    private String mUrl;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type GET = null;
        public static final Type POST = null;
        public static final Type POST_MULIIPART = null;

        static {
            Type r0 = new Type("GET", 0);
            GET = r0;
            Type r1 = new Type("POST", 1);
            POST = r1;
            Type r3 = new Type("POST_MULIIPART", 2);
            POST_MULIIPART = r3;
            $VALUES = new Type[]{r0, r1, r3};
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public HttpClientRequest(Type r1, String r2) {
        this.mType = r1;
        this.mUrl = r2;
        this.mHeader = new HashMap();
        this.mParams = new HashMap();
        addHeader("SDK-Source", "ZaloSDK-4.1.0815");
        addHeader("extInfo", DeviceTracking.getInstance().prepareCommonHeaderData().toString());
    }

    public static byte[] getByteArray(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return null;
    L5:
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        URL r2 = new URL(r5);     // Catch: Throwable -> L13 MalformedURLException -> L16
        byte[] r6 = new byte[4096];     // Catch: Throwable -> L13 MalformedURLException -> L16
        InputStream r3 = r2.openStream();     // Catch: Throwable -> L13 MalformedURLException -> L16
    L7:
        int r4 = r3.read(r6);     // Catch: Throwable -> L13 MalformedURLException -> L16
        if (r4 <= 0) goto L12;
        r0.write(r6, 0, r4);     // Catch: Throwable -> L13 MalformedURLException -> L16
        goto L7
    L12:
        return r0.toByteArray();
    L13:
        e = move-exception;
        Log.w(e.toString());
        return null;
    }

    private String getQueryString() {
        StringBuilder r1 = new StringBuilder("");
        Map<String, String> r2 = this.mParams;
        if (r2 == null) goto L13;
        Iterator<String> r3 = r2.keySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        String r4 = r3.next();
        r1.append(URLEncoder.encode(r4, "UTF-8"));     // Catch: Exception -> L10
        r1.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L10
        r1.append(URLEncoder.encode(this.mParams.get(r4), "UTF-8"));     // Catch: Exception -> L10
        r1.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.w(e.toString());
    L13:
        return r1.toString();
    }

    public void addHeader(String r2, String r3) {
        this.mHeader.put(r2, r3);
    }

    public void addParams(String r2, String r3) {
        this.mParams.put(r2, r3);
    }

    public Bitmap getImage() {
        InputStream r1 = getResponse();     // Catch: Exception -> L8
        if (r1 == null) goto L11;
        Bitmap r2 = BitmapFactory.decodeStream(r1);     // Catch: Exception -> L8
        r1.close();     // Catch: Exception -> L8
        return r2;
    L11:
        return null;
    L12:
        return null;
    }

    public JSONObject getJSON() {
        String r1 = "";
        BufferedReader r2 = new BufferedReader(new InputStreamReader(getResponse()));     // Catch: Exception -> L9
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L9
    L4:
        String r4 = r2.readLine();     // Catch: Exception -> L9
        if (r4 == null) goto L7;
        r3.append(r4);     // Catch: Exception -> L9
        r3.append("\n");     // Catch: Exception -> L9
        goto L4
    L7:
        r2.close();     // Catch: Exception -> L9
        r1 = r3.toString();     // Catch: Exception -> L9
        JSONObject r5 = new JSONObject(r1);     // Catch: Exception -> L9
        int r6 = r5.optInt("error");     // Catch: Exception -> L9
        r5.put("error", ZaloOAuthResultCode.findById(r6));     // Catch: Exception -> L9
        r5.put("extCode", r6);     // Catch: Exception -> L9
        return r5;
    L9:
        e = move-exception;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L14
        r7.put("errorMsg", r1 + "  " + e.toString());     // Catch: JSONException -> L14
        return r7;
    L14:
        e = move-exception;
        e.printStackTrace();
        Log.w(e.toString());
        return null;
    }

    public String getJSONString() throws JSONException {
        JSONObject r0 = new JSONObject();
        Map<String, String> r1 = this.mParams;
        if (r1 == null) goto L13;
        Iterator<String> r2 = r1.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L13;
        String r3 = r2.next();
        r0.put(r3, this.mParams.get(r3));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.w(e.toString());
    L13:
        return r0.toString(4);
    }

    public String getParamsString() {
        StringBuilder r0 = new StringBuilder("{");
        Map<String, String> r1 = this.mParams;
        if (r1 == null) goto L12;
        Iterator<String> r2 = r1.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L12;
        String r3 = r2.next();
        r0.append(r3);     // Catch: Exception -> L10
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L10
        r0.append(this.mParams.get(r3));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.w(e.toString());
    L12:
        r0.append("}");
        return r0.toString();
    }

    public InputStream getResponse() throws Exception {
        Type r0 = this.mType;
        if (r0 != Type.POST) goto L15;
        Log.v("connect server : " + this.mUrl + " : " + getQueryString());
        HttpURLConnection r1 = (HttpURLConnection) new URL(this.mUrl).openConnection();
        r1.setDoOutput(true);
        r1.setRequestProperty("Accept-Charset", "UTF-8");
        Iterator<String> r2 = this.mHeader.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L9;
        String r3 = r2.next();
        r1.setRequestProperty(r3, this.mHeader.get(r3));
        goto L6
    L9:
        if (this.data == null) goto L11;
        OutputStream r4 = r1.getOutputStream();
        r4.write(this.data);
    L12:
        r4.flush();
        r4.close();
        this.liveResponseCode = r1.getResponseCode();
        Log.v("connect server POST " + this.liveResponseCode);
        return r1.getInputStream();
    L11:
        r1.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        r4 = r1.getOutputStream();
        r4.write(getQueryString().getBytes("UTF-8"));
        goto L12
    L15:
        if (r0 != Type.POST_MULIIPART) goto L47;
        Log.v("connect server : " + this.mUrl + " : " + getQueryString());
        HttpURLConnection r5 = (HttpURLConnection) new URL(this.mUrl).openConnection();
        r5.setDoInput(true);
        r5.setDoOutput(true);
        boolean r6 = false;
        r5.setUseCaches(false);
        r5.setConnectTimeout(120000);
        r5.setRequestMethod("POST");
        r5.setRequestProperty("Connection", "Keep-Alive");
        r5.setRequestProperty("ENCTYPE", "multipart/form-data");
        r5.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
        String r7 = this.fileName;
        if (r7 == null) goto L19;
        r5.setRequestProperty("uploaded_file", r7);
    L19:
        Iterator<String> r8 = this.mHeader.keySet().iterator();
    L21:
        if (r8.hasNext() == false) goto L23;
        String r9 = r8.next();
        r5.setRequestProperty(r9, this.mHeader.get(r9));
        goto L21
    L23:
        DataOutputStream r10 = new DataOutputStream(r5.getOutputStream());
        Iterator<String> r11 = this.mParams.keySet().iterator();
    L25:
        if (r11.hasNext() == false) goto L28;
        String r12 = r11.next();
        r10.writeBytes("--*****\r\n");
        r10.writeBytes("Content-Disposition: form-data; name=\"" + r12 + "\"\r\n");
        r10.writeBytes("Content-Type: text/plain; charset=UTF-8\r\n");
        r10.writeBytes("\r\n");
        r10.write(this.mParams.get(r12).getBytes("UTF-8"));
        r10.writeBytes("\r\n");
        goto L25
    L28:
        if (this.data != null) goto L30;
    L34:
        r10.writeBytes("\r\n");
        r10.writeBytes("--*****--\r\n");
        r10.flush();
        r10.close();
        int r13 = r5.getResponseCode();
        Log.v("connect server POST_MULTIPART " + r13);
        this.liveResponseCode = r5.getResponseCode();
        if (r13 < 300) goto L46;
        String r14 = System.getProperty("line.separator");
        BufferedReader r15 = new BufferedReader(new InputStreamReader(r5.getErrorStream()));
        StringBuilder r16 = new StringBuilder();
    L37:
        String r17 = r15.readLine();
        if (r17 == null) goto L43;
        if (r6 == false) goto L41;
        String r18 = r14;
    L42:
        r16.append(r18);
        r16.append(r17);
        r6 = true;
        goto L37
    L41:
        r18 = "";
        goto L42
    L43:
        Log.v(r16.toString());
        return null;
    L46:
        return r5.getInputStream();
    L30:
        if (this.fileName == null) goto L34;
        if (this.fileKey == null) goto L34;
        r10.writeBytes("--*****\r\n");
        r10.writeBytes("Content-Disposition: form-data; name=" + this.fileKey + ";filename=" + this.fileName + "\r\n");
        r10.writeBytes("\r\n");
        r10.write(this.data);
        goto L34
    L47:
        StringBuilder r19 = new StringBuilder(this.mUrl);
        if (r19.toString().contains("?") == false) goto L50;
        String r20 = "&platform=android";
    L51:
        r19.append(r20);
        Iterator<String> r21 = this.mParams.keySet().iterator();
    L53:
        if (r21.hasNext() == false) goto L63;
        String r22 = r21.next();
        r19.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L61
        r19.append(URLEncoder.encode(r22, "UTF-8"));     // Catch: Exception -> L61
        r19.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L61
        if (this.mParams.get(r22) == null) goto L59;
        String r23 = URLEncoder.encode(this.mParams.get(r22), "UTF-8").replace("+", "%20");     // Catch: Exception -> L61
    L58:
        r19.append(r23);     // Catch: Exception -> L61
        goto L53
    L59:
        r23 = URLEncoder.encode("", "UTF-8");     // Catch: Exception -> L61
    L61:
        e = move-exception;
        Log.w(e.toString());
        goto L53
    L63:
        Log.v("connect server GET : " + r19.toString());
        HttpURLConnection r24 = (HttpURLConnection) new URL(r19.toString()).openConnection();
        Iterator<String> r25 = this.mHeader.keySet().iterator();
    L65:
        if (r25.hasNext() == false) goto L67;
        String r26 = r25.next();
        r24.setRequestProperty(r26, this.mHeader.get(r26));
        goto L65
    L67:
        this.liveResponseCode = r24.getResponseCode();
        return r24.getInputStream();
    L50:
        r20 = "?platform=android";
        goto L51
    }

    public int getResponseCode() {
        return ((HttpURLConnection) new URL(this.mUrl).openConnection()).getResponseCode();
    L4:
        e = move-exception;
        Log.w(e.toString());
        return 0;
    }

    public String getText() {
        BufferedReader r0 = new BufferedReader(new InputStreamReader(getResponse()));     // Catch: Exception -> L11
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L11
    L3:
        String r2 = r0.readLine();     // Catch: Exception -> L11
        if (r2 == null) goto L9;
        if (r1.length() <= 0) goto L8;
        r1.append("\n");     // Catch: Exception -> L11
    L8:
        r1.append(r2);     // Catch: Exception -> L11
        goto L3
    L9:
        r0.close();     // Catch: Exception -> L11
        return r1.toString();
    L11:
        e = move-exception;
        Log.w(e.toString());
        return null;
    }

    public void setBody(byte[] r1) {
        this.data = r1;
    }

    public void setMultipartFile(String r1, String r2, byte[] r3) {
        this.fileName = r1;
        this.fileKey = r2;
        this.data = r3;
    }
}
