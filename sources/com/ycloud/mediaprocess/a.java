package com.ycloud.mediaprocess;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.ycloud.mediarecord.MediaBase;
import com.ycloud.ymrmodel.AudioMixBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends MediaBase {
    private static final String d = "a";
    private List<AudioMixBean> a;
    private String b;
    private String c;

    static {
    }

    public a() {
        this.a = new ArrayList();
        this.c = "first";
    }

    private void j() {
        Iterator<AudioMixBean> r0 = this.a.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L27;
        AudioMixBean r2 = r0.next();
        com.ycloud.api.process.d r3 = com.ycloud.api.process.e.a(r2.mFilepath, true);
        if (r3 == null) goto L7;
        if (r3.t != 44100) goto L15;
        if (r2.mDelayTime != 0.0d) goto L15;
        if (r2.mStartTime != 0.0d) goto L15;
        com.ycloud.toolbox.log.c.l(d, "no need to pre process audio mix bean:" + r2.mFilepath);
    L15:
        String r4 = com.ycloud.toolbox.file.a.l() + File.separator + r1 + r2.mProcessFileSuffix;
        r1 = r1 + 1;
        StringBuilder r8 = new StringBuilder("ffmpeg -y -i \"" + r2.mFilepath + "\"");
        if (r3.t == 44100) goto L19;
        r8.append(" -ar 44100");
    L19:
        if (r2.mStartTime == 0.0d) goto L22;
        r8.append(" -ss " + r2.mStartTime);
    L22:
        if (r2.mDelayTime == 0.0d) goto L24;
        r8.append(" -filter_complex adelay=" + r2.mDelayTime + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r2.mDelayTime);
    L24:
        r8.append(" \"" + r4 + "\"");
        if (executeCmd(r8.toString()) == false) goto L4;
        r2.mProcessFilePath = r4;
        goto L4
    L7:
        com.ycloud.toolbox.log.c.e(d, "probe audio mix bean error, path:" + r2.mFilepath);
        goto L4
    }

    public void g(AudioMixBean r2) {
        this.a.add(r2);
    }

    public void h(String r10, double r11, double r13, float r15) {
        g(new AudioMixBean(r10, r11, r13, r15, ".wav"));
    }

    public boolean i() {
        j();
        StringBuilder r0 = new StringBuilder("ffmpeg -y");
        int r2 = 0;
        if (this.a.size() != 0) goto L6;
        com.ycloud.toolbox.log.c.l(d, "no input audio to mix");
        return false;
    L6:
        int r1 = 0;
    L8:
        if (r1 >= this.a.size()) goto L11;
        r0.append(" -i \"" + this.a.get(r1).mProcessFilePath + "\" ");
        r1 = r1 + 1;
        goto L8
    L11:
        if (this.a.size() <= 1) goto L35;
        r0.append(" -filter_complex \"");
        int r3 = 0;
    L14:
        if (r3 >= this.a.size()) goto L16;
        r0.append("[" + r3 + ":a] pan=stereo|c0=" + this.a.get(r3).mVideoVolume + "*c0|c1=" + this.a.get(r3).mVideoVolume + "*c1 [a" + r3 + "],");
        r3 = r3 + 1;
        goto L14
    L16:
        int r4 = 0;
    L18:
        if (r4 >= this.a.size()) goto L20;
        r0.append("[a" + r4 + "]");
        r4 = r4 + 1;
        goto L18
    L20:
        r0.append("amix=inputs=" + this.a.size() + ":duration=" + this.c + ",pan=stereo|c0=");
        int r5 = 0;
    L22:
        if (r5 >= this.a.size()) goto L27;
        r0.append("c" + r5);
        if (r5 >= (this.a.size() - 1)) goto L26;
        r0.append("+");
    L26:
        r5 = r5 + 1;
        goto L22
    L27:
        r0.append("|c1=");
    L29:
        if (r2 >= this.a.size()) goto L34;
        r0.append("c" + (this.a.size() + r2));
        if (r2 >= (this.a.size() - 1)) goto L33;
        r0.append("+");
    L33:
        r2 = r2 + 1;
        goto L29
    L34:
        r0.append(",pan=stereo|c0=c0+c1|c1=c0+c1 [a]\" -map [a] ");
    L35:
        r0.append("\"" + this.b + "\"");
        return executeCmd(r0.toString());
    }

    public void k(String r1) {
        this.c = r1;
    }

    public void l(String r1) {
        this.b = r1;
    }
}
