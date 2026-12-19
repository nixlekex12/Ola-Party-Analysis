package com.yy.hiyo.game.audio;

import androidx.annotation.Nullable;
import com.yy.appbase.config.AudioTypes;
import com.yy.appbase.config.BossConfigService;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.i;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k implements com.yy.hiyo.game.service.e {
    private Queue<PKGameAudioInfo> a;
    private Map<String, PKGameAudioInfo> b;
    private String c;
    private String d;
    private androidx.collection.e<com.yy.hiyo.game.audio.c> f;
    private boolean g;
    private g h;

    class a extends com.google.gson.reflect.a<Map<String, PKGameAudioInfo>> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }
    }

    class b extends BossConfigService.ConfigCallback<Map<String, PKGameAudioInfo>> {
        final /* synthetic */ d a;

        class a implements Runnable {
            final /* synthetic */ Map a;
            final /* synthetic */ b b;

            a(b r1, Map r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.tO(this.b.a, this.a);
            }
        }

        b(d r1) {
            this.a = r1;
        }

        public void a(Map<String, PKGameAudioInfo> r4) {
            m.l("PKGameAudioManager", "getAudioConfig", new Object[0]);
            u.q(new a(this, r4));
        }

        @Override // com.yy.appbase.config.BossConfigService.ConfigCallback
        public void onError(Exception r4) {
            m.c("PKGameAudioManager", "getAudioConfig OnError", r4, new Object[0]);
        }

        @Override // com.yy.appbase.config.BossConfigService.ConfigCallback
        public /* bridge */ /* synthetic */ void onSuccess(Map<String, PKGameAudioInfo> r1) {
            a(r1);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Map a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        c(d r1, Map r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.uO(this.c, this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.audio.d$d, reason: collision with other inner class name */
    class C1823d implements downloader.e {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ PKGameAudioInfo c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Map f;
        final /* synthetic */ d g;

        C1823d(d r1, String r2, String r3, PKGameAudioInfo r4, String r5, String r6, Map r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
            m.o();
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r3, int r4, String r5) {
            m.d("PKGameAudioManager", "downloadGameAsync onError downloader: %s, fullPath: %s, url: %s, errorType: %s, errorInfo: %s", new Object[]{r3, this.a, this.b, Integer.valueOf(r4), r5});
            d.uO(this.g, this.f, this.a);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r3) {
            m.l("PKGameAudioManager", "downloadGameAsync onComplete downloader: %s,  fullPath: %s, url: %s", new Object[]{r3, this.a, this.b});
            this.c.filePath = this.a + File.separator + this.d;
            this.c.key = this.e;
            d.uO(this.g, this.f, this.a);
        }
    }

    class e implements com.yy.hiyo.game.audio.c.g {
        final /* synthetic */ PKGameAudioInfo a;
        final /* synthetic */ d b;

        class a extends u.i {
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;

            a(e r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == true) goto L5;
                com.yy.hiyo.game.audio.c.e().l();
                PKGameAudioInfo r2 = this.b.a;
                m.l("PKGameAudioManager", "[playAudio] play queue audio, key:%s, path:%s", new Object[]{r2.key, r2.filePath});
                com.yy.hiyo.game.audio.c.e().i(this.b.a.filePath, 0.6f, true);
                e r0 = this.b;
                d.vO(r0.b, r0.a.key);
                return;
            L5:
                d.wO(this.b.b).offer(this.b.a);
            }
        }

        e(d r1, PKGameAudioInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.audio.c.g
        public void a(boolean r2) {
            u.W(new a(this, r2));
        }
    }

    class f implements g {
        final /* synthetic */ d a;

        f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.audio.d.g
        public boolean a(String r1) {
            return true;
        }
    }

    interface g {
        boolean a(String r1);
    }

    public d(com.yy.framework.core.m r2) {
        super(r2);
        this.a = new LinkedList();
        this.b = new Hashtable();
        this.f = new androidx.collection.e();
        this.g = false;
        this.h = new f(this);
        z.i().p(com.yy.appbase.notify.a.s, this);
    }

    @Nullable
    private String BO(PKGameAudioInfo r3) {
        if (r3 != null) goto L5;
        m.d("PKGameAudioManager", "[getPathByAudioInfo] find no audio path", new Object[0]);
        return null;
    L5:
        boolean r0 = p1.E(r3.filePath);
        m.o();
        if (r0 == true) goto L10;
        return r3.filePath;
    L10:
        return r3.url;
    }

    private void CO(Map<String, PKGameAudioInfo> r8) {
        this.b.clear();
        if (r.g(r8) == false) goto L5;
        return;
    L5:
        Iterator<String> r0 = r8.keySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L30;
        String r1 = r0.next();
        PKGameAudioInfo r2 = r8.get(r1);
        if (r2 == null) goto L7;
        if (r2.minVersion > 2) goto L7;
        this.b.put(r1, r2);
        if (DO(r1) == false) goto L17;
        r2.isInQueue = false;
        r2.audioChannel = 1;
        r2.isLoop = true;
    L17:
        if (GO(r1) == false) goto L20;
        r2.isInQueue = false;
        r2.audioChannel = 3;
        r2.isLoop = false;
        r2.volume = 1.0f;
    L20:
        if (EO(r1) == false) goto L23;
        r2.volume = 0.8f;
    L23:
        if (FO(r1) == false) goto L26;
        r2.volume = 1.0f;
    L26:
        if (r1.equals("negativeProp") == true) goto L29;
        if (r1.equals("positionProp") == false) goto L7;
    L29:
        r2.playTiming = 1;
        goto L7
    L30:
        xO(this.b, com.yy.hiyo.game.audio.a.a);
    }

    private boolean DO(String r6) {
        String[] r0 = AudioTypes.a;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r6) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean EO(String r6) {
        String[] r0 = AudioTypes.c;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r6) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean FO(String r6) {
        String[] r0 = AudioTypes.d;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r6) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean GO(String r6) {
        String[] r0 = AudioTypes.b;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r6) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private void HO(PKGameAudioInfo r9, g r10) {
        if (r9 != null) goto L6;
        m.l("PKGameAudioManager", "[playAudio] with empty audio info", new Object[0]);
        return;
    L6:
        String r3 = BO(r9);
        if (p1.E(r3) == false) goto L10;
        m.l("PKGameAudioManager", "[playAudio] path is null, audioInfo: %s.", new Object[]{r9.key});
        return;
    L10:
        if (r10 != null) goto L12;
    L15:
        com.yy.hiyo.game.audio.c r2 = zO(r9);
        if (r2 != null) goto L20;
        m.d("PKGameAudioManager", "audio player is null", new Object[0]);
        return;
    L20:
        if (r9.isInQueue == false) goto L22;
        int r11 = r9.playTiming;
        if (r11 != 1) goto L30;
        com.yy.hiyo.game.audio.c.e().h(new e(this, r9));
        return;
    L30:
        if (r11 != 2) goto L36;
        m.l("PKGameAudioManager", "[playAudio] play audio right now, path:%s", new Object[]{r3});
        this.a.clear();
        com.yy.hiyo.game.audio.c.e().l();
        com.yy.hiyo.game.audio.c.e().i(r3, r9.volume, true);
        this.c = r9.key;
        return;
    L36:
        return;
    L22:
        if (GO(r9.key) == false) goto L24;
        float r4 = r9.volume;
    L25:
        r2.l();
        r2.k(r3, r4, false, null, r9.isLoop);
        this.d = r9.key;
        return;
    L24:
        r4 = 0.2f;
        goto L25
    L12:
        if (r10.a(r9.key) == true) goto L15;
        IO();
    }

    private void IO() {
        m.l("PKGameAudioManager", "[playNextAudio]", new Object[0]);
        if (this.a.isEmpty() == false) goto L5;
        return;
    L5:
        PKGameAudioInfo r1 = this.a.poll();
        if (r1 != null) goto L9;
        m.l("PKGameAudioManager", "[onAudioComplete] the queue is null.", new Object[0]);
        return;
    L9:
        JO(r1);
    }

    private void JO(PKGameAudioInfo r2) {
        HO(r2, this.h);
    }

    private void KO(String r1) {
        com.yy.hiyo.game.audio.c r2 = zO(AO(r1));
        if (r2 == null) goto L6;
        r2.l();
        return;
    }

    private void LO(String r5) {
        if (p1.E(r5) == false) goto L7;
        m.d("PKGameAudioManager", "[stopQueueAudio] empty tag", new Object[0]);
        return;
    L7:
        if (p1.E(this.c) == false) goto L9;
    L11:
        ArrayList r0 = new ArrayList();
        Queue<PKGameAudioInfo> r1 = this.a;
        if (r1 == null) goto L20;
        Iterator<PKGameAudioInfo> r2 = r1.iterator();
    L15:
        if (r2.hasNext() == false) goto L19;
        PKGameAudioInfo r3 = r2.next();
        if (r5.equals(r3.key) == false) goto L15;
        r0.add(r3);
        goto L15
    L19:
        this.a.removeAll(r0);
    L20:
        IO();
        return;
    L9:
        if (r5.equals(this.c) == false) goto L11;
        KO(r5);
        this.c = null;
        goto L11
    }

    static /* synthetic */ void tO(d r0, Map r1) {
        r0.CO(r1);
    }

    static /* synthetic */ void uO(d r0, Map r1, String r2) {
        r0.yO(r1, r2);
    }

    static /* synthetic */ String vO(d r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ Queue wO(d r0) {
        return r0.a;
    }

    private void xO(Map<String, PKGameAudioInfo> r2, String r3) {
        u.q(new c(this, r2, r3));
    }

    private void yO(Map<String, PKGameAudioInfo> r11, String r12) {
        Map<String, PKGameAudioInfo> r7 = new HashMap(r11);
        if (r.g(r7) == false) goto L26;
        return;
    L26:
        Set<String> r0 = r7.keySet();     // Catch: Exception -> L23
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.size() <= 0) goto L28;
        ArrayList r1 = new ArrayList(r0);     // Catch: Exception -> L23
        String r6 = (String) r1.get(0);     // Catch: Exception -> L23
        PKGameAudioInfo r4 = r7.get(r6);     // Catch: Exception -> L23
        r7.remove(r1.get(0));     // Catch: Exception -> L23
        if (r4 != null) goto L14;
    L21:
        yO(r7, r12);     // Catch: Exception -> L23
        return;
    L14:
        if (p1.E(r4.url) == true) goto L21;
        r4.key = r6;     // Catch: Exception -> L23
        if (com.yy.hiyo.game.audio.b.b().a(r4) == false) goto L20;
        m.o();     // Catch: Exception -> L23
        r4.filePath = com.yy.hiyo.game.audio.a.b(r4.url);     // Catch: Exception -> L23
        yO(r7, r12);     // Catch: Exception -> L23
        return;
    L20:
        String r3 = r4.url;     // Catch: Exception -> L23
        String r5 = com.yy.hiyo.game.audio.a.c(r3);     // Catch: Exception -> L23
        downloader.c.a r8 = new downloader.c.a(r3, r12, r5);     // Catch: Exception -> L23
        r8.m(true);     // Catch: Exception -> L23
        r8.n(DownloadBussinessGroup.b);     // Catch: Exception -> L23
        r8.f(new C1823d(this, r12, r3, r4, r5, r6, r7));     // Catch: Exception -> L23
        r8.a().k();     // Catch: Exception -> L23
        return;
    L28:
        return;
    L23:
        e = move-exception;
        e.printStackTrace();
        m.c("PKGameAudioManager", "downloadPKGameAudio error", e, new Object[0]);
    }

    @Nullable
    private com.yy.hiyo.game.audio.c zO(PKGameAudioInfo r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r0 = r4.audioChannel;
        if (r0 != 1) goto L8;
        r4.isInQueue = false;
        this.f.m(com.yy.hiyo.game.audio.c.f().hashCode(), com.yy.hiyo.game.audio.c.f());
        return com.yy.hiyo.game.audio.c.f();
    L8:
        if (r0 != 2) goto L10;
        this.f.m(com.yy.hiyo.game.audio.c.e().hashCode(), com.yy.hiyo.game.audio.c.e());
        return com.yy.hiyo.game.audio.c.e();
    L10:
        if (r0 == 3) goto L13;
        this.f.m(com.yy.hiyo.game.audio.c.e().hashCode(), com.yy.hiyo.game.audio.c.e());
        return com.yy.hiyo.game.audio.c.e();
    L13:
        r4.isInQueue = false;
        this.f.m(com.yy.hiyo.game.audio.c.g().hashCode(), com.yy.hiyo.game.audio.c.g());
        return com.yy.hiyo.game.audio.c.g();
    }

    @Nullable
    public PKGameAudioInfo AO(String r2) {
        m.o();
        return this.b.get(r2);
    }

    @Override // com.yy.hiyo.game.service.e
    public void Ix() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        return;
    L6:
        if (this.g == false) goto L8;
        return;
    L8:
        this.g = true;
        m.l("PKGameAudioManager", "getAudioConfig", new Object[0]);
        Type r0 = new a(this).getType();
        ((i) getServiceManager().U(i.class)).Em("soundConfig", r0, new b(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        m.l("PKGameAudioManager", "notify notificationId: %d", new Object[]{Integer.valueOf(r4.a)});
        if (com.yy.appbase.notify.a.s != r4.a) goto L6;
        IO();
        return;
    }

    @Override // com.yy.hiyo.game.service.e
    public void play(String r5) {
        m.l("PKGameAudioManager", "play audio key: %s, current bgm: %s, current queue: %s", new Object[]{r5, this.d, this.c});
        if (DO(r5) == true) goto L5;
    L10:
        JO(AO(r5));
        return;
    L5:
        if (p1.E(r5) == true) goto L10;
        if (r5.equals(this.d) == false) goto L10;
        m.l("PKGameAudioManager", "play the same bgm", new Object[0]);
    }

    @Override // com.yy.hiyo.game.service.e
    public void ra(String r4) {
        m.l("PKGameAudioManager", "stop audio key: %s, current bgm: %s, current queue: %s", new Object[]{r4, this.d, this.c});
        if (p1.E(r4) == false) goto L5;
    L7:
        LO(r4);
        return;
    L5:
        if (r4.equals(this.d) == false) goto L7;
        KO(r4);
        this.d = null;
    }
}
