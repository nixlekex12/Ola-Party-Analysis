package com.yy.appbase.unifyconfig.config.opt.net.notify;

import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.env.l;
import com.yy.base.iboss.b;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private NotifyFrequencyConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.net.notify.a$a, reason: collision with other inner class name */
    class RunnableC0787a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0787a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    private NotifyFrequencyConfigItem d(String r7, int r8) {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.swtichOn == true) goto L8;
        return null;
    L8:
        List<String> r2 = r0.channels;
        if (r2 != null) goto L11;
    L44:
        List<NotifyFrequencyConfigItem> r3 = r0.items;
        if (r3 != null) goto L47;
        return null;
    L47:
        if (r3.isEmpty() == true) goto L84;
        Iterator<NotifyFrequencyConfigItem> r1 = r0.items.iterator();
    L50:
        if (r1.hasNext() == false) goto L85;
        NotifyFrequencyConfigItem r4 = r1.next();
        if (r4 == null) goto L50;
        if (p1.k(r4.serviceName, r7) == false) goto L50;
        if (r8 >= 0) goto L59;
        if (r4.uri > 0) goto L59;
    L61:
        return r4;
    L59:
        if (r4.uri != r8) goto L50;
    L85:
        return null;
    L84:
        return null;
    L11:
        if (r2.isEmpty() == true) goto L44;
        List<NotifyFrequencyConfigItem> r5 = r0.itemsByChannel;
        if (r5 == null) goto L44;
        if (r5.isEmpty() == true) goto L44;
        l.c r6 = l.o();
        if (r6 != null) goto L19;
    L21:
        String r9 = l.l();
    L22:
        boolean r10 = false;
        if (p1.G(r9) == false) goto L30;
        Iterator<String> r11 = r0.channels.iterator();
    L26:
        if (r11.hasNext() == false) goto L30;
        if (p1.k(r11.next(), r9) == false) goto L26;
        r10 = true;
    L30:
        if (r10 == false) goto L44;
        Iterator<NotifyFrequencyConfigItem> r12 = r0.itemsByChannel.iterator();
    L33:
        if (r12.hasNext() == false) goto L44;
        NotifyFrequencyConfigItem r13 = r12.next();
        if (r13 == null) goto L33;
        if (p1.k(r13.serviceName, r7) == false) goto L33;
        if (r8 >= 0) goto L42;
        if (r13.uri >= 0) goto L42;
    L43:
        return r13;
    L42:
        if (r13.uri != r8) goto L33;
    L19:
        if (p1.G(r6.u()) == false) goto L21;
        r9 = r6.u();
        goto L22
    }

    private void parseConfigInner(String r5) {
        this.a = (NotifyFrequencyConfigData) com.yy.base.utils.json.a.j(r5, NotifyFrequencyConfigData.class);     // Catch: Exception -> L8
        if (g.e() == false) goto L6;
        m.l("NotifyFrequency_Config", "parse config: %s", new Object[]{r5});     // Catch: Exception -> L8
    L14:
        return;
    L6:
        m.l("NotifyFrequency_Config", "parse config: %d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.c("NotifyFrequency_Config", "parse config error: %s", e, new Object[0]);
        if (g.e() == true) goto L13;
        return;
    L13:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public com.yy.base.iboss.a answer(@NonNull b r6) {
        Map<String, Object> r0 = r6.c();
        if (p1.k(r6.a(), "total_switch") == false) goto L7;
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(k()));
    L7:
        if (p1.k(r6.a(), "frequency_limit") == false) goto L18;
        if (r0 == null) goto L62;
        Object r1 = r0.get("sname");
        Object r2 = r0.get("uri");
        if ((r1 instanceof String) == false) goto L62;
        if ((r2 instanceof Integer) == false) goto L16;
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(i((String) r1, ((Integer) r2).intValue())));
    L16:
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(h((String) r1)));
    L62:
        return super.answer(r6);
    L18:
        if (p1.k(r6.a(), "frequency_time") == false) goto L27;
        if (r0 == null) goto L62;
        Object r3 = r0.get("sname");
        Object r4 = r0.get("uri");
        if ((r3 instanceof String) == false) goto L62;
        if ((r4 instanceof Integer) == false) goto L62;
        return new com.yy.base.iboss.a(r6, Long.valueOf(g((String) r3, ((Integer) r4).intValue())));
    L27:
        if (p1.k(r6.a(), "can_replace") == false) goto L36;
        if (r0 == null) goto L62;
        Object r5 = r0.get("sname");
        Object r7 = r0.get("uri");
        if ((r5 instanceof String) == false) goto L62;
        if ((r7 instanceof Integer) == false) goto L62;
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(c((String) r5, ((Integer) r7).intValue())));
    L36:
        if (p1.k(r6.a(), "force_clear_threshold") == false) goto L45;
        if (r0 == null) goto L62;
        Object r8 = r0.get("sname");
        Object r9 = r0.get("uri");
        if ((r8 instanceof String) == false) goto L62;
        if ((r9 instanceof Integer) == false) goto L62;
        return new com.yy.base.iboss.a(r6, Integer.valueOf(f((String) r8, ((Integer) r9).intValue())));
    L45:
        if (p1.k(r6.a(), "stat_switch") == false) goto L49;
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(j()));
    L49:
        if (p1.k(r6.a(), "cache_num") == false) goto L53;
        return new com.yy.base.iboss.a(r6, Integer.valueOf(e()));
    L53:
        if (p1.k(r6.a(), "can_batch") == false) goto L62;
        if (r0 == null) goto L62;
        Object r10 = r0.get("sname");
        Object r11 = r0.get("uri");
        if ((r10 instanceof String) == false) goto L62;
        if ((r11 instanceof Integer) == false) goto L62;
        return new com.yy.base.iboss.a(r6, Boolean.valueOf(b((String) r10, ((Integer) r11).intValue())));
    }

    public boolean b(String r4, int r5) {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.swtichOn == true) goto L8;
        return false;
    L8:
        NotifyFrequencyConfigItem r6 = d(r4, r5);
        if (r6 == null) goto L13;
        int r7 = r6.canNotifyListByPhoneType;
    L12:
        return NotifyFrequencyConfigItem.isSwitchOnByPhoneType(r7);
    L13:
        r7 = r0.allNotifyListByPhoneType;
        goto L12
    }

    public boolean c(String r3, int r4) {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L5;
    L15:
        return false;
    L5:
        if (r0.swtichOn == false) goto L15;
        NotifyFrequencyConfigItem r5 = d(r3, r4);
        if (r5 == null) goto L15;
        ArrayList<Integer> r1 = r5.canReplaceableUris;
        if (r1 == null) goto L15;
        if (r1.isEmpty() == true) goto L15;
        return r5.canReplaceableUris.contains(Integer.valueOf(r4));
    }

    public int e() {
        if (j() == true) goto L5;
        return -1;
    L5:
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 == null) goto L11;
        int r1 = r0.cacheExceedLimitNum;
        if (r1 <= 1) goto L11;
        return r1;
    L11:
        return -1;
    }

    public int f(String r3, int r4) {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L5;
    L14:
        return Integer.MAX_VALUE;
    L5:
        if (r0.swtichOn == false) goto L14;
        NotifyFrequencyConfigItem r5 = d(r3, r4);
        if (r5 == null) goto L14;
        if (NotifyFrequencyConfigItem.isSwitchOnByPhoneType(r5.swtichOnByPhoneType) == false) goto L14;
        int r6 = r5.forceClearThreshold;
        if (r6 <= 20) goto L14;
        return r6;
    }

    public long g(String r5, int r6) {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L6;
        return -1;
    L6:
        if (r0.swtichOn == true) goto L8;
        return -1;
    L8:
        NotifyFrequencyConfigItem r7 = d(r5, r6);
        if (r7 == null) goto L14;
        long r8 = r7.frequencyTime;
        if (r8 > 0) goto L13;
        return 0;
    L13:
        return r8;
    L14:
        long r9 = r0.allDefaultFrequencyTime;
        if (r9 > 0) goto L17;
        return 0;
    L17:
        return r9;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.NOTIFY_FREQUENCY_CONFIG;
    }

    public boolean h(String r2) {
        return i(r2, -1);
    }

    public boolean i(String r2, int r3) {
        NotifyFrequencyConfigItem r4 = d(r2, r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (NotifyFrequencyConfigItem.isSwitchOnByPhoneType(r4.swtichOnByPhoneType) == true) goto L13;
        if (r3 >= 0) goto L12;
        NotifyFrequencyConfigData r5 = this.a;
        if (r5 != null) goto L11;
        return false;
    L11:
        return NotifyFrequencyConfigItem.isSwitchOnByPhoneType(r5.allOpenByPhoneType);
    L12:
        return false;
    L13:
        return true;
    }

    public boolean j() {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.statSwitchOn;
    }

    public boolean k() {
        NotifyFrequencyConfigData r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.swtichOn;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        m.d("NotifyFrequency_Config", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0787a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
