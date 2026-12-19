package com.ycloud.gpuimagefilter.utils;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RhythmInfo {
    public List<RhythmInfoBeat> rhythmInfoBeatList;
    public List<RhythmInfoPcm> rhythmInfoPcmList;

    public class RhythmInfoBeat {
        public float quality;
        final /* synthetic */ RhythmInfo this$0;
        public float time;

        public RhythmInfoBeat(RhythmInfo r1) {
            this.this$0 = r1;
        }
    }

    public class RhythmInfoPcm {
        public float smoothStrengthRatio;
        public float strength;
        public float strengthRatio;
        final /* synthetic */ RhythmInfo this$0;
        public float time;

        public RhythmInfoPcm(RhythmInfo r1) {
            this.this$0 = r1;
        }
    }

    public RhythmInfo() {
        this.rhythmInfoBeatList = new ArrayList();
        this.rhythmInfoPcmList = new ArrayList();
    }

    public RhythmInfoBeat findRhythmInfoBeat(long r7) {
        List<RhythmInfoBeat> r0 = this.rhythmInfoBeatList;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = 0;
        int r1 = r0.size() - 1;
    L7:
        if ((r2 + 1) >= r1) goto L12;
        int r3 = ((r1 - r2) / 2) + r2;
        if (this.rhythmInfoBeatList.get(r3).time < r7) goto L10;
        r1 = r3;
        goto L7
    L10:
        r2 = r3;
        goto L7
    L12:
        RhythmInfoBeat r4 = this.rhythmInfoBeatList.get(r2);
        float r8 = r7;
        if (r4.time != r8) goto L15;
        return r4;
    L15:
        RhythmInfoBeat r9 = this.rhythmInfoBeatList.get(r1);
        if (Math.abs(r9.time - r8) >= 40.0f) goto L19;
        return r9;
    L19:
        if (Math.abs(r8 - r4.time) >= 40.0f) goto L21;
        return r4;
    L21:
        return null;
    }

    public RhythmInfoPcm findRhythmInfoPcm(long r7) {
        List<RhythmInfoPcm> r0 = this.rhythmInfoPcmList;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = 0;
        int r1 = r0.size() - 1;
    L7:
        if ((r2 + 1) >= r1) goto L12;
        int r3 = ((r1 - r2) / 2) + r2;
        if (this.rhythmInfoPcmList.get(r3).time < r7) goto L10;
        r1 = r3;
        goto L7
    L10:
        r2 = r3;
        goto L7
    L12:
        RhythmInfoPcm r4 = this.rhythmInfoPcmList.get(r2);
        float r8 = r7;
        if (r4.time != r8) goto L15;
        return r4;
    L15:
        RhythmInfoPcm r9 = this.rhythmInfoPcmList.get(r1);
        if (Math.abs(r9.time - r8) >= 40.0f) goto L19;
        return r9;
    L19:
        if (Math.abs(r8 - r4.time) >= 40.0f) goto L21;
        return r4;
    L21:
        return null;
    }
}
