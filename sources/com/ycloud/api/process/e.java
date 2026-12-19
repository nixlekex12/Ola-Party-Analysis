package com.ycloud.api.process;

import android.os.Process;
import com.ycloud.mediarecord.MediaNative;
import java.io.File;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String a = null;

    static {
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
    L13:
        a = e.class.getSimpleName();
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MediaProbe", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() == null) goto L13;
        if (e.getMessage().isEmpty() == true) goto L13;
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L13;
        com.ycloud.api.common.g.e(true);
        goto L13
    }

    private e() {
    }

    public static d a(String r27, boolean r28) {
        String r11 = "codec_type";
        String r15 = "format";
        d r2 = new d();
        String r3 = a;
        com.ycloud.toolbox.log.c.l(r3, "getMediaInfo file_path = " + r27 + ", thread id = " + Process.myTid());
        if (r27 != null) goto L162;
        com.ycloud.toolbox.log.c.e(r3, "null file_path/info");
        return null;
    L162:
    L153:
        e = move-exception;
        e.printStackTrace();
        String r1 = a;
        if (("execute cmd fail,exception:" + e) == null) goto L157;
        String r0 = e.getMessage();
    L158:
        com.ycloud.toolbox.log.c.e(r1, r0);
        return null;
    L157:
        r0 = "unknown";
        goto L158
    L7:
        if (new File(r27).exists() == true) goto L10;
        com.ycloud.toolbox.log.c.e(r3, "file not exist: " + r27);     // Catch: Exception -> L153
        return null;
    L10:
        String r10 = r27.replace("\"", "\\\"").replace("'", "\\'");     // Catch: Exception -> L153
        String r4 = "ffprobe -print_format json -show_format -show_streams \"" + r10 + "\"";     // Catch: Exception -> L153
        com.ycloud.toolbox.log.c.l(r3, "execute cmd:" + r4);     // Catch: Exception -> L153
        String r5 = MediaNative.ffprobeProcessNative(r4);     // Catch: Exception -> L153
        com.ycloud.toolbox.log.c.l(r3, "execute cmd success");     // Catch: Exception -> L153
        if (r5 != null) goto L14;
        com.ycloud.toolbox.log.c.e(r3, "execute cmd fail");     // Catch: Exception -> L153
        return null;
    L14:
        JSONObject r6 = new JSONObject(r5);     // Catch: Exception -> L153
        JSONArray r12 = r6.getJSONArray("streams");     // Catch: Exception -> L153
        String r14 = "bit_rate";
        if (r12 == null) goto L94;
        int r7 = 0;
        JSONObject r21 = null;
    L19:
        if (r7 >= r12.length()) goto L94;
        JSONObject r8 = (JSONObject) r12.get(r7);     // Catch: Exception -> L153
        if (r8 == null) goto L94;
        if (r8.has(r11) == true) goto L26;
        String r13 = null;
    L29:
        if (r13 == null) goto L74;
        String r24 = r15;
        if (r13.equals("video") == false) goto L75;
        if (r8.has("codec_name") == false) goto L37;
        r2.i = r8.getString("codec_name");     // Catch: Exception -> L153
    L37:
        if (r8.has("tags") == false) goto L39;
        JSONObject r16 = r8.getJSONObject("tags");     // Catch: Exception -> L153
    L40:
        if (r16 == null) goto L46;
        if (r16.has("rotate") == false) goto L46;
        r2.n = r16.getDouble("rotate");     // Catch: Exception -> L153
    L46:
        if (r8.has("width") == false) goto L49;
        r2.j = r8.getInt("width");     // Catch: Exception -> L153
    L49:
        if (r8.has("height") == false) goto L52;
        r2.k = r8.getInt("height");     // Catch: Exception -> L153
    L52:
        if (r8.has("nb_frames") == false) goto L55;
        r2.m = r8.getInt("nb_frames");     // Catch: Exception -> L153
    L55:
        if (r8.has("duration") == false) goto L58;
        r2.o = r8.getDouble("duration");     // Catch: Exception -> L153
    L58:
        if (r8.has("avg_frame_rate") == false) goto L60;
        String r9 = r8.getString("avg_frame_rate");     // Catch: Exception -> L153
    L61:
        if (r9 == null) goto L71;
        int r17 = r9.indexOf("/");     // Catch: Exception -> L153
        float r18 = Integer.parseInt(r9.substring(0, r17));     // Catch: NumberFormatException -> L69 Exception -> L153
        float r19 = Integer.parseInt(r9.substring(r17 + 1));     // Catch: NumberFormatException -> L69 Exception -> L153
        if (r19 != 0.0f) goto L67;
        r2.l = 0.0f;     // Catch: NumberFormatException -> L69 Exception -> L153
        goto L71
    L67:
        r2.l = r18 / r19;     // Catch: NumberFormatException -> L69 Exception -> L153
        goto L71
    L69:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(a, "frame rate parse error: " + e.getMessage());     // Catch: Exception -> L153
    L71:
        r21 = r16;
    L72:
        String r110 = r14;
    L93:
        r7 = r7 + 1;     // Catch: Exception -> L153
        r14 = r110;
        r11 = r11;
        r12 = r12;
        r15 = r24;
        goto L19
    L60:
        r9 = null;
        goto L61
    L39:
        r16 = r21;
    L75:
        if (r13 == null) goto L72;
        if (r13.equals("audio") == false) goto L72;
        if (r8.has("codec_name") == false) goto L82;
        r2.p = r8.getString("codec_name");     // Catch: Exception -> L153
    L82:
        if (r8.has("duration") == false) goto L84;
        r2.q = r8.getDouble("duration");     // Catch: Exception -> L153
    L84:
        r110 = r14;
        if (r8.has(r110) == false) goto L88;
        r2.r = r8.getInt(r110);     // Catch: Exception -> L153
    L88:
        if (r8.has("channels") == false) goto L91;
        r2.s = r8.getInt("channels");     // Catch: Exception -> L153
    L91:
        if (r8.has("sample_rate") == false) goto L93;
        r2.t = r8.getInt("sample_rate");     // Catch: Exception -> L153
        goto L93
    L74:
        r24 = r15;
        goto L75
    L26:
        r13 = r8.getString(r11);     // Catch: Exception -> L153
    L94:
        String r111 = r14;
        String r25 = r15;
        JSONObject r20 = r6.getJSONObject(r25);     // Catch: Exception -> L153
        if (r20 != null) goto L98;
    L152:
        return r2;
    L98:
        if (r20.has("filename") == false) goto L101;
        r2.a = r20.getString("filename");     // Catch: Exception -> L153
    L101:
        if (r20.has("nb_streams") == false) goto L104;
        r2.d = r20.getInt("nb_streams");     // Catch: Exception -> L153
    L104:
        if (r20.has(r25) == false) goto L106;
        r2.b = r20.getString(r25);     // Catch: Exception -> L153
    L106:
        String r22 = r2.b;     // Catch: Exception -> L153
        if (r22 == null) goto L134;
        if (r22.equals("mov,mp4,m4a,3gp,3g2,mj2") == false) goto L128;
        String r23 = r10.toLowerCase(Locale.getDefault());     // Catch: Exception -> L153
        if (r23.endsWith(".mov") == false) goto L115;
        String r26 = "mov";
    L113:
        r2.b = r26;     // Catch: Exception -> L153
        goto L134
    L115:
        if (r23.endsWith(".m4a") == false) goto L118;
        r26 = "m4a";
        goto L113
    L118:
        if (r23.endsWith(".3gp") == false) goto L121;
        r26 = "3gp";
        goto L113
    L121:
        if (r23.endsWith(".3g2") == false) goto L124;
        r26 = "3g2";
        goto L113
    L124:
        if (r23.endsWith(".mj2") == false) goto L126;
        r26 = "mj2";
        goto L113
    L126:
        r26 = "mp4";
        goto L113
    L128:
        if (r2.b.equals("matroska,webm") == false) goto L134;
        if (r10.toLowerCase(Locale.getDefault()).endsWith(".webm") == false) goto L132;
        r26 = "webm";
        goto L113
    L132:
        r26 = "matroska";
    L134:
        if (r20.has("duration") == false) goto L137;
        r2.e = r20.getDouble("duration");     // Catch: Exception -> L153
    L137:
        if (r20.has("size") == false) goto L140;
        r2.f = r20.getLong("size");     // Catch: Exception -> L153
    L140:
        if (r20.has(r111) == false) goto L143;
        r2.g = r20.getInt(r111);     // Catch: Exception -> L153
    L143:
        if (r20.has("tags") == false) goto L145;
        r20 = r20.getJSONObject("tags");     // Catch: Exception -> L153
    L145:
        if (r20 == null) goto L152;
        if (r20.has("creation_time") == false) goto L150;
        r2.c = r20.getString("creation_time");     // Catch: Exception -> L153
    L150:
        if (r20.has("comment") == false) goto L152;
        r2.h = r20.getString("comment");     // Catch: Exception -> L153
        goto L152
    }
}
