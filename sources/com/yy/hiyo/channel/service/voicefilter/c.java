package com.yy.hiyo.channel.service.voicefilter;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.BeautifulVoiceConfigData;
import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.appbase.unifyconfig.config.s0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.VoiceFilterData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.t1;
import com.yy.hiyo.voice.base.bean.f;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c extends com.yy.hiyo.channel.service.a implements t1 {
    private VoiceFilterData d;
    private long f;
    private int g;
    private final j1 h;
    private final boolean i;
    private boolean j;

    class a implements j1 {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0) {
            b(r0);
        }

        private static /* synthetic */ void b(c r0) {
            c.Th(r0);
        }

        @Override // com.yy.hiyo.channel.base.service.j1
        public void onSeatUpdate(List<m1> r4) {
            final c r5 = this.a;
            u.X(new com.yy.hiyo.channel.service.voicefilter.b(r5), 1000);
        }
    }

    class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ j a;
        final /* synthetic */ c b;

        b(c r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(c r0) {
            b(r0);
        }

        private static /* synthetic */ void b(c r0) {
            c.Th(r0);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(String r3, ChannelPluginData r4, ChannelPluginData r5) {
            c.Wh(this.b).setValue("currentChannelMode", Integer.valueOf(this.a.R2().yf().mode));
            if ("ktv".equals(r4.getPluginId()) == false) goto L5;
            c.Zh(this.b);
        L5:
            final c r6 = this.b;
            u.X(new d(r6), 1000);
        }
    }

    public c(j r4) {
        super(r4);
        this.h = new a(this);
        this.i = d1.g("key_beautiful_voice_switch", true);
        this.j = false;
        VoiceFilterData r0 = new VoiceFilterData();
        this.d = r0;
        r0.setValue("currentChannelMode", Integer.valueOf(r4.R2().yf().mode));
        r4.R2().Y2(new b(this, r4));
    }

    private com.yy.mediaservice.room.a N8() {
        return ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(this.a.e(), false);
    }

    public static /* synthetic */ void Nh(c r0) {
        r0.ci();
    }

    static /* synthetic */ void Th(c r0) {
        r0.ci();
    }

    static /* synthetic */ VoiceFilterData Wh(c r0) {
        return r0.d;
    }

    static /* synthetic */ void Zh(c r0) {
        r0.bi();
    }

    private void bi() {
        if (g.e() == true) goto L5;
    L7:
        m.l("VoiceFilterService", "closeBeautifulVoice", new Object[0]);
        if (this.j == true) goto L10;
        return;
    L10:
        s0 r1 = (s0) UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_BEAUTIFUL_VOICE);
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.a().getEnable() == false) goto L21;
        com.yy.mediaservice.room.a r2 = N8();
        if (r2 != null) goto L18;
        return;
    L18:
        m.l("VoiceFilterService", "disable beautiful voice", new Object[0]);
        r2.setEnableCompressor(false);
        com.yy.hiyo.voice.base.bean.a r3 = new com.yy.hiyo.voice.base.bean.a();
        r3.a = -3;
        r3.b = 0;
        r3.c = 1;
        r3.d = 1;
        r3.e = 150;
        r3.f = 15;
        r2.e(r3);
        r2.setEnableEqualizer(false);
        r2.z(new float[11]);
        r2.setEnableLimiter(false);
        com.yy.hiyo.voice.base.bean.b r4 = new com.yy.hiyo.voice.base.bean.b();
        r4.a = 0.0f;
        r4.b = -2.0f;
        r4.c = 10.0f;
        r4.d = 100.0f;
        r4.e = 0.0f;
        r4.f = 1.0f;
        r4.g = 1.0f;
        r4.h = 0.0f;
        r4.i = 1.0f;
        r2.o(r4);
        r2.setEnableReverb(false);
        r2.l(new f());
        this.j = false;
        return;
    L21:
        return;
    L5:
        if (this.i == true) goto L7;
    }

    private void ci() {
        if (g.e() == false) goto L8;
        if (this.i == true) goto L8;
        return;
    L8:
        if (this.a.R2().yf().getPluginId().equals("ktv") == false) goto L11;
        return;
    L11:
        if (this.d.currentVoiceFilterId == 0) goto L13;
    L15:
        bi();
        return;
    L13:
        if (this.a.T2().W8() == false) goto L15;
        fi();
    }

    private void fi() {
        if (g.e() == true) goto L5;
    L7:
        m.l("VoiceFilterService", "checkAndEnableBeautifulVoice", new Object[0]);
        if (this.j == false) goto L10;
        return;
    L10:
        s0 r1 = (s0) UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_BEAUTIFUL_VOICE);
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.a().getEnable() == false) goto L68;
        com.yy.mediaservice.room.a r3 = N8();
        if (r3 != null) goto L18;
        return;
    L18:
        m.l("VoiceFilterService", "enable beautiful voice", new Object[0]);
        UserInfoKS r2 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(com.yy.appbase.account.b.n());
        BeautifulVoiceConfigData r4 = r1.a();
        if ((r2.flatBit & 2) != 2) goto L22;
        BeautifulVoiceConfigData.Config r5 = r4.getConfig();
    L25:
        List<Float> r6 = r5.getCompressor();
        if (r5.getCompressEnable() == true) goto L28;
    L30:
        boolean r7 = false;
    L31:
        r3.setEnableCompressor(r7);
        if (r7 == false) goto L34;
        com.yy.hiyo.voice.base.bean.a r8 = new com.yy.hiyo.voice.base.bean.a();
        r8.a = r6.get(0).intValue();
        r8.b = r6.get(1).intValue();
        r8.c = r6.get(2).intValue();
        r8.d = r6.get(3).intValue();
        r8.e = r6.get(4).intValue();
        r8.f = r6.get(5).intValue();
        r3.e(r8);
    L34:
        List<Float> r9 = r5.getEq();
        if (r5.getEqEnable() == true) goto L37;
    L39:
        boolean r10 = false;
    L40:
        r3.setEnableEqualizer(r10);
        if (r10 == false) goto L46;
        float[] r11 = new float[11];
        int r12 = 0;
    L43:
        if (r12 >= 11) goto L45;
        r11[r12] = r9.get(r12).floatValue();
        r12 = r12 + 1;
        goto L43
    L45:
        r3.z(r11);
    L46:
        List<Float> r13 = r5.getLimiter();
        if (r5.getLimiterEnable() == true) goto L49;
    L51:
        boolean r14 = false;
    L52:
        r3.setEnableLimiter(r14);
        if (r14 == false) goto L55;
        com.yy.hiyo.voice.base.bean.b r15 = new com.yy.hiyo.voice.base.bean.b();
        r15.a = r13.get(0).floatValue();
        r15.b = r13.get(1).floatValue();
        r15.c = r13.get(2).floatValue();
        r15.d = r13.get(3).floatValue();
        r15.e = r13.get(4).floatValue();
        r15.f = r13.get(5).floatValue();
        r15.g = r13.get(6).floatValue();
        r15.h = r13.get(7).floatValue();
        r15.i = r13.get(8).floatValue();
        r3.o(r15);
    L55:
        List<Float> r16 = r5.getReverb();
        if (r5.getReverbEnable() == true) goto L58;
    L60:
        boolean r17 = false;
    L61:
        r3.setEnableReverb(r17);
        if (r17 == false) goto L64;
        f r18 = new f();
        r18.a = r16.get(0).floatValue();
        r18.b = r16.get(1).floatValue();
        r18.c = r16.get(2).floatValue();
        r18.d = r16.get(3).floatValue();
        r18.e = r16.get(4).floatValue();
        r18.f = r16.get(5).floatValue();
        r18.g = r16.get(6).floatValue();
        r18.h = r16.get(7).floatValue();
        r18.i = r16.get(8).floatValue();
        r3.l(r18);
    L64:
        this.j = true;
        return;
    L58:
        if (r16.size() != 9) goto L60;
        r17 = true;
        goto L61
    L49:
        if (r13.size() != 9) goto L51;
        r14 = true;
        goto L52
    L37:
        if (r9.size() != 11) goto L39;
        r10 = true;
        goto L40
    L28:
        if (r6.size() != 6) goto L30;
        r7 = true;
        goto L31
    L22:
        if (r2.sex != 1) goto L24;
        r5 = r4.getMaleConfig();
        goto L25
    L24:
        r5 = r4.getFemaleConfig();
        goto L25
    L68:
        return;
    L5:
        if (this.i == true) goto L7;
    }

    private void gi(VoiceFilterConfig r4) {
        if (r4 == null) goto L10;
        VoiceFilterConfig.VoiceFilterConfigData r0 = r4.a;
        if (r0 == null) goto L11;
        this.d.setValue("isSupportVoiceFilter", Boolean.valueOf(r0.isopen));
        Object r5 = r4.a.voicefilterlist;
        if (r5 != null) goto L8;
        r5 = new ArrayList();
    L8:
        this.d.setValue("voiceFilterInfoList", r5);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.t1
    public void Ic(int r7) {
        VoiceFilterData r0 = this.d;
        int r1 = r0.currentVoiceFilterId;
        if (r7 != r1) goto L5;
        return;
    L5:
        r0.setValue("currentVoiceFilterId", Integer.valueOf(r7));
        ci();
        com.yy.mediaservice.room.a r2 = N8();
        if (r2 == null) goto L8;
        r2.setVoiceChanger(r7);
    L8:
        this.g = r7;
        if (this.f <= 0) goto L11;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "change_sound_time").p("room_id", this.a.e()).p("gid", this.a.R2().yf().getId()).p("change_sound_mode", "" + r1).p("remain_time", String.valueOf((System.currentTimeMillis() - this.f) / 1000)));
    L11:
        if (r7 <= 0) goto L14;
        this.f = System.currentTimeMillis();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.t1
    public VoiceFilterData a() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.service.t1
    public void c6() {
        com.yy.mediaservice.room.a r0 = N8();
        if (r0 == null) goto L6;
        r0.setVoiceChanger(this.g);
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r1, ChannelDetailInfo r2, x r3) {
        super.sh(r1, r2, r3);
        this.a.T2().o2(this.h);
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_FILTER_CONFIG);
        if (r4 != null) goto L5;
        VoiceFilterConfig r5 = null;
    L6:
        gi(r5);
        this.d.setValue("currentChannelMode", Integer.valueOf(this.a.R2().yf().mode));
        u.X(new com.yy.hiyo.channel.service.voicefilter.a(this), 1000);
        return;
    L5:
        r5 = (VoiceFilterConfig) r4;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.t1
    public void x0() {
        VoiceFilterData r0 = this.d;
        int r1 = r0.currentVoiceFilterId;
        if (r1 != 0) goto L5;
        return;
    L5:
        r0.setValue("currentVoiceFilterId", 0);
        com.yy.mediaservice.room.a r2 = N8();
        if (r2 == null) goto L8;
        r2.setVoiceChanger(0);
    L8:
        this.g = 0;
        if (this.f <= 0) goto L12;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "change_sound_time").p("room_id", this.a.e()).p("gid", this.a.R2().yf().getId()).p("change_sound_mode", "" + r1).p("remain_time", String.valueOf((System.currentTimeMillis() - this.f) / 1000)));
        this.f = 0;
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        this.a.T2().Q6(this.h);
        this.d.setValue("currentChannelMode", -1);
        x0();
        bi();
    }
}
