package com.yy.game.main.moudle.remotedebug.game;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.j;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class EnvGameSettingWindow extends DefaultWindow implements com.yy.game.main.moudle.remotedebug.game.e {
    private static final Comparator<com.yy.game.main.moudle.remotedebug.game.c> j = null;
    private com.yy.game.main.moudle.remotedebug.game.b a;
    private View b;
    private SimpleTitleBar c;
    private LinearLayout d;
    private ExpandableListView f;
    private com.yy.game.main.moudle.remotedebug.game.a g;
    private final List<String> h;
    private final Map<String, List<com.yy.game.main.moudle.remotedebug.game.c>> i;

    class a implements Comparator<com.yy.game.main.moudle.remotedebug.game.c> {
        a() {
        }

        public int a(com.yy.game.main.moudle.remotedebug.game.c r8, com.yy.game.main.moudle.remotedebug.game.c r9) {
            if (r8 != null) goto L6;
            return 1;
        L6:
            if (r9 != null) goto L8;
            return -1;
        L8:
            long r2 = r9.c - r8.c;
            if (r2 != 0) goto L17;
            long r3 = r9.d - r8.d;
            if (r3 != 0) goto L13;
            return 0;
        L13:
            if (r3 > 0) goto L22;
            return -1;
        L22:
            return 1;
        L17:
            if (r2 > 0) goto L23;
            return -1;
        L23:
            return 1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.game.main.moudle.remotedebug.game.c r1, com.yy.game.main.moudle.remotedebug.game.c r2) {
            return a(r1, r2);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ EnvGameSettingWindow a;

        b(EnvGameSettingWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            EnvGameSettingWindow.uc(this.a).v();
        }
    }

    class c implements Runnable {
        final /* synthetic */ EnvGameSettingWindow a;

        c(EnvGameSettingWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            EnvGameSettingWindow.wc(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ EnvGameSettingWindow a;

        d(EnvGameSettingWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            EnvGameSettingWindow.Bc(this.a).d(EnvGameSettingWindow.xc(this.a), EnvGameSettingWindow.Ac(this.a));
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ EnvGameSettingWindow b;

        e(EnvGameSettingWindow r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a() {
            b();
        }

        private static /* synthetic */ void b() {
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.APP_EXIT;
            r0.obj = Boolean.TRUE;
            v.r().n(r0);
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.B(new File(this.a));
            u.X(new com.yy.game.main.moudle.remotedebug.game.d(), 500);
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ EnvGameSettingWindow b;

        f(EnvGameSettingWindow r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            EnvGameSettingWindow.Cc(this.b, this.a);
        }
    }

    static {
        j = new a();
    }

    public EnvGameSettingWindow(Context r3, g0 r4) {
        super(r3, r4, "EnvGameSetting");
        this.h = new ArrayList(2);
        this.i = new HashMap(2);
        this.a = (com.yy.game.main.moudle.remotedebug.game.b) r4;
        createView(r3);
    }

    static /* synthetic */ Map Ac(EnvGameSettingWindow r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.game.main.moudle.remotedebug.game.a Bc(EnvGameSettingWindow r0) {
        return r0.g;
    }

    static /* synthetic */ boolean Cc(EnvGameSettingWindow r0, String r1) {
        return r0.Ec(r1);
    }

    private boolean Ec(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return true;
    L5:
        String r0 = j.e();
        if (r4.startsWith(r0) == false) goto L10;
        String r1 = r4.replace(r0, "");
        GameVersion.a.x(r1, true, true);
        GameInfo r2 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r1);
        if (r2 == null) goto L10;
        r2.downloadInfo.setState(GameDownloadInfo.DownloadState.download_not);
    L10:
        w1.B(new File(r4));
        return false;
    }

    private List<com.yy.game.main.moudle.remotedebug.game.c> Fc(String r14) {
        if (r.e(r14) == false) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        File r1 = new File(r14);
        if (r1.exists() == true) goto L9;
    L34:
        return r0;
    L9:
        if (r1.isDirectory() == false) goto L34;
        File[] r15 = r1.listFiles();
        if (r15 == null) goto L34;
        int r2 = r15.length;
        int r3 = 0;
    L13:
        if (r3 >= r2) goto L34;
        File r4 = r15[r3];
        if (r4.isDirectory() == false) goto L33;
        File[] r5 = r4.listFiles();
        if (r5 == null) goto L33;
        if (r5.length == 0) goto L33;
        int r6 = r5.length;
        int r7 = 0;
    L23:
        if (r7 >= r6) goto L33;
        File r8 = r5[r7];
        if (r8 == null) goto L32;
        if (r8.exists() == false) goto L32;
        if (r8.getName().endsWith(".pkg") == false) goto L32;
        m.o();
        String r9 = r8.getName().replace(".pkg", "").replace(r4.getName() + "_", "");
        com.yy.game.main.moudle.remotedebug.game.c r10 = new com.yy.game.main.moudle.remotedebug.game.c();
        r10.a = r4.getName();
        r10.b = r9;
        r10.c = r8.lastModified();
        r10.d = s.i(r8);
        r0.add(r10);
    L32:
        r7 = r7 + 1;
    L33:
        r3 = r3 + 1;
        goto L13
    }

    private void createView(Context r3) {
        this.b = LayoutInflater.from(r3).inflate(R.layout.layout_env_game_setting, null);
        getBaseLayer().addView(this.b);
        this.d = (LinearLayout) this.b.findViewById(R.id.env_game_container);
        this.c = (SimpleTitleBar) this.b.findViewById(R.id.title_bar);
        this.f = (ExpandableListView) this.b.findViewById(R.id.dir_exlist);
        com.yy.game.main.moudle.remotedebug.game.a r4 = new com.yy.game.main.moudle.remotedebug.game.a();
        this.g = r4;
        this.f.setAdapter(r4);
        this.g.e(this);
        this.c.setTitlte("游戏设置");
        this.c.C3(R.drawable.icon_nav_back, new b(this));
        getData();
    }

    private void getData() {
        u.t(new c(this), new d(this));
    }

    private void getPath() {
        this.h.clear();
        this.i.clear();
        String r0 = j.e();
        List<com.yy.game.main.moudle.remotedebug.game.c> r1 = Fc(r0);
        if (r.f(r1) == true) goto L5;
        this.h.add(r0);
        Collections.sort(r1, j);
    L5:
        this.i.put(r0, r1);
    }

    static /* synthetic */ com.yy.game.main.moudle.remotedebug.game.b uc(EnvGameSettingWindow r0) {
        return r0.a;
    }

    static /* synthetic */ void wc(EnvGameSettingWindow r0) {
        r0.getPath();
    }

    static /* synthetic */ List xc(EnvGameSettingWindow r0) {
        return r0.h;
    }

    @Override // com.yy.game.main.moudle.remotedebug.game.e
    public void F5(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        u.q(new f(this, r2));
        getData();
    }

    @Override // com.yy.game.main.moudle.remotedebug.game.e
    public void v8(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        ToastUtils.q(g.b, "即将重启应用", 1);
        u.q(new e(this, r4));
    }
}
