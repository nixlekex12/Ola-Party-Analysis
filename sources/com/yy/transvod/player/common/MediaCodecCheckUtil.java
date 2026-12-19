package com.yy.transvod.player.common;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.yy.transvod.player.log.TLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class MediaCodecCheckUtil {
    private static Map<String, String> mCodecMap;
    private static MediaCodecList mMediaCodecList;
    private static List<String> mYYErrorCodecList;
    private static final String[] mYYH264SWDeviceList = null;
    private static final String[] mYYH265SWDeviceList = null;
    private static List<String> mYYSoftPrefixesCodecList;

    static {
        HashMap r0 = new HashMap();
        mCodecMap = r0;
        r0.put("h264", "video/avc");
        mCodecMap.put("h265", "video/hevc");
        mYYErrorCodecList = new LinkedList();
        mYYSoftPrefixesCodecList = new LinkedList();
        mYYErrorCodecList.add("OMX.IMG.TOPAZ.VIDEO.Encoder");
        mYYErrorCodecList.add("OMX.sprd.h264.encoder");
        mYYErrorCodecList.add("OMX.k3.ffmpeg.decoder");
        mYYErrorCodecList.add("OMX.ffmpeg.video.decoder");
        mYYSoftPrefixesCodecList.add("OMX.google");
        mYYSoftPrefixesCodecList.add("OMX.SEC");
        mYYSoftPrefixesCodecList.add("c2.android");
        mYYSoftPrefixesCodecList.add("OMX.sprd");
        mYYH265SWDeviceList = "PRO 6,PACM00,MI 6,MI 5,SM-G9300,SM-G9350,OPPO R9s,OPPO R9m,OPPO R9tm,OPPO A59m,OPPO A59s,OPPO R9sk,vivo x7Plus,vivo X9Plus,vivo X9,oppo r9s plus,vivo x6d,mi max,vivo x7,oppo a57,oppo r9 plusm a,redmi note 3,vivo x9i,redmi note 4,huawei nxt-al10,vivo x6s a,oppo r11,mi note,mi 4lte,oppo r7,huawei mla-al10,oppo r9 plustm a,vivo x5pro d,vivo xplay6,vivo x6splus d,mi 6,vivo x9l,oppo r9st,oppo r11t,SM-G9550,oppo r7sm,vivo x6plus d,vivo x6a,oppo r9km,vivo x9s plus,mha-al00,le x620,eva-al10,vivo xplay5a,DUK-AL20,VTR-AL00,vivo X20A,VKY-AL00,OPPO R11 Plus,LON-AL00,SM-G9280,YOTA Y3,MI 5s Plus,OPPO R11 Pluskt,vivo X9Plus L,OPPO R11 Plusk,vivo X6Plus A,Mi Note 2,OPPO R11 Plusk,HUAWEI NXT-TL00,HUAWEI NXT-DL00,FRD-AL10,MI 5s,SM-N9006,SM-N9500,vivo Y67A,vivo v3max a,mi note lte,KNT-AL10,h60-l03,sm-n9100,oppo r7s,m1 metal,PLK-UL00,BLN-AL20,KIW-TL00,le x820,nx531j,PRA-AL00x,hm note 1s,MX6,MIX 2,mi note pro,m1 note,MI 3W,sm-n9200,mx4,BLN-AL40,MX5,Redmi 4,vivo V3Max,vivo Xplay6L,OPPO R11s Plus,vivo X20Plus,OPPO R7st,MP1512,PRO 7-S,MP1603,PRO 7-H,HUAWEI CAZ-TL20,X900+,HUAWEI CRR-UL00,SM-N900,SM-G9006W,SM-G9508,HUAWEI CAZ-TL10,DUK-TL30,VTR-TL00,STF-TL10,SM-G935F,HUAWEI NXT-CL00,HUAWEI MLA-AL00,KNT-TL10,VKY-TL00,SM-G955N".split(",");
        mYYH264SWDeviceList = "HUAWEI C8813Q,NX531J,GT-I8552,Lenovo A820t,GT-N8000,2013022,2014811,R823T,N958St,HUAWEI SC-CL00,Lenovo A830,Moto X Pro,GiONEE_E6mini,DOOV_DOOV S1,oppo-x909,X805,M045,M040,M032,M031,M030,GT-I9200,vivo X6Plus D,ASUS_Z00DUO,vivo Y37A,Coolpad A8-930,Meitu M4,Lenovo S898t,vivo Y37,vivo Y28,OPPO A53,R7Plusm,SM-J7108,vivo Y51A,M5s,HM NOTE 1LTE,N5209,A31".split(",");
    }

    MediaCodecCheckUtil() {
    }

    private static boolean checkYYCodeDeviceList(MediaCodecInfo r4, String r5) {
        String r6 = r4.getName();
        String r0 = Build.MODEL;
        TLog.info("[vod-java]", "checkYYCodeList : name = " + r6 + " mimeType = " + r5 + " Build.MODEL = " + r0);
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return false;
    L6:
        if ("video/hevc".equals(r5) == false) goto L8;
        String[] r7 = mYYH265SWDeviceList;
    L9:
        int r8 = r7.length;
        int r2 = 0;
    L10:
        if (r2 >= r8) goto L15;
        if (r7[r2].equals(r0) == true) goto L13;
        r2 = r2 + 1;
        goto L10
    L13:
        return false;
    L15:
        return true;
    L8:
        r7 = mYYH264SWDeviceList;
        goto L9
    }

    private static String findVideoCodecName(String r1) {
        if (mCodecMap.containsKey(r1) == true) goto L5;
        return "";
    L5:
        return mCodecMap.get(r1);
    }

    private static boolean ijkCanMediaCodecInfoWork(MediaCodecInfo r2, String r3) {
        if (TextUtils.isEmpty(r2.getName()) == false) goto L11;
        return false;
    L11:
        if (r2.getCapabilitiesForType(r3) != null) goto L8;
        return false;
    L8:
        return true;
    L10:
        return false;
    }

    public static boolean ijkIsCodecSupportDecode(String r11) {
        MediaCodecInfo[] r0 = new MediaCodecList(0).getCodecInfos();
        int r2 = r0.length;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 >= r2) goto L25;
        MediaCodecInfo r5 = r0[r3];
        if (r5.isEncoder() == true) goto L24;
        String[] r6 = r5.getSupportedTypes();
        if (r6 == null) goto L24;
        int r7 = r6.length;
        int r8 = 0;
    L11:
        if (r8 >= r7) goto L22;
        String r9 = r6[r8];
        if (TextUtils.isEmpty(r9) == true) goto L21;
        if (r9.equalsIgnoreCase(findVideoCodecName(r11)) == false) goto L21;
        if (ijkCanMediaCodecInfoWork(r5, r9) == false) goto L21;
        r4 = true;
    L21:
        r8 = r8 + 1;
    L22:
        if (r4 == true) goto L25;
    L24:
        r3 = r3 + 1;
    L25:
        Log.i("MediaCodecCheckUtil", "isCodecSupportDecode: " + r11 + " " + r4);
        return r4;
    }

    @RequiresApi
    public static boolean yyCheckIsSupportHWDecode(String r10) {
        if (mMediaCodecList != null) goto L5;
        mMediaCodecList = new MediaCodecList(0);
    L5:
        MediaCodecInfo[] r0 = mMediaCodecList.getCodecInfos();
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L24;
        MediaCodecInfo r4 = r0[r3];
        if (r4.isEncoder() == true) goto L23;
        String[] r5 = r4.getSupportedTypes();
        if (r5 == null) goto L23;
        int r6 = r5.length;
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L23;
        String r8 = r5[r7];
        if (TextUtils.isEmpty(r8) == true) goto L20;
        if (r8.equalsIgnoreCase(r10) == false) goto L20;
        return checkYYCodeDeviceList(r4, r8);
    L20:
        r7 = r7 + 1;
    L23:
        r3 = r3 + 1;
        goto L6
    L24:
        return false;
    }
}
