package com.yy.hiidostatis.testui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.ads.AdError;
import com.yy.appbase.permission.helper.d;
import com.yy.hiidostatis.inner.util.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum FloatingService extends Enum<FloatingService> {
    private static final /* synthetic */ FloatingService[] $VALUES = null;
    public static final FloatingService INSTANCT = null;
    private c adapter;
    private Context app;
    private String filterAppkey;
    private volatile boolean init;
    private boolean isDebug;
    private WindowManager.LayoutParams layoutParams;
    private ListView listView;
    private List<String> logs;
    private boolean movingState;
    private WindowManager windowManager;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ FloatingService b;

        a(FloatingService r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingService.access$100(this.b).size() < 499) goto L5;
            FloatingService.access$100(this.b).remove(0);
        L5:
            FloatingService.access$100(this.b).add(this.a);
            if (FloatingService.access$200(this.b) == false) goto L9;
            FloatingService.access$300(this.b).notifyDataSetChanged();
            FloatingService.access$400(this.b).smoothScrollToPosition(FloatingService.access$100(this.b).size());
            return;
        }
    }

    private class b implements View.OnTouchListener {
        private int a;
        private int b;
        private boolean c;
        private long d;
        final /* synthetic */ FloatingService f;

        private b(FloatingService r1) {
            this.f = r1;
        }

        /* synthetic */ b(FloatingService r1, a r2) {
            this(r1);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r6, MotionEvent r7) {
            int r0 = r7.getAction();
            if (r0 == 0) goto L22;
            if (r0 == 1) goto L17;
            if (r0 == 2) goto L8;
            return true;
        L8:
            if (this.c == true) goto L10;
            return true;
        L10:
            if (FloatingService.access$500(this.f) == false) goto L13;
            int r1 = (int) r7.getRawX();
            int r8 = (int) r7.getRawY();
            int r2 = r1 - this.a;
            int r3 = r8 - this.b;
            this.a = r1;
            this.b = r8;
            WindowManager.LayoutParams r9 = FloatingService.access$600(this.f);
            r9.x = FloatingService.access$600(this.f).x + r2;
            WindowManager.LayoutParams r10 = FloatingService.access$600(this.f);
            r10.y = FloatingService.access$600(this.f).y + r3;
            FloatingService.access$700(this.f).updateViewLayout(r6, FloatingService.access$600(this.f));
        L21:
            return false;
        L13:
            if ((System.currentTimeMillis() - this.d) <= 1500) goto L21;
            FloatingService.access$502(this.f, true);
            ListView r11 = FloatingService.access$400(this.f);
            int r12 = 1895611159;
        L15:
            r11.setBackgroundColor(r12);
            goto L21
        L17:
            if (this.c == false) goto L34;
            this.c = false;
            if (FloatingService.access$500(this.f) == false) goto L21;
            FloatingService.access$502(this.f, false);
            r11 = FloatingService.access$400(this.f);
            r12 = 1879048192;
            goto L15
        L34:
            return true;
        L22:
            this.a = (int) r7.getRawX();
            this.b = (int) r7.getRawY();
            int[] r13 = new int[2];
            FloatingService.access$400(this.f).getLocationOnScreen(r13);
            int r14 = r13[0];
            int r4 = this.a;
            if (r14 < r4) goto L25;
        L31:
            this.c = false;
            return true;
        L25:
            if (r4 >= (r14 + FloatingService.access$400(this.f).getWidth())) goto L31;
            int r15 = r13[1];
            int r16 = this.b;
            if (r15 >= r16) goto L31;
            if (r16 >= (r15 + FloatingService.access$400(this.f).getHeight())) goto L31;
            this.c = true;
            this.d = System.currentTimeMillis();
            goto L21
        }
    }

    public class c extends BaseAdapter {
        final /* synthetic */ FloatingService a;

        public c(FloatingService r1) {
            this.a = r1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return FloatingService.access$100(this.a).size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int r2) {
            return FloatingService.access$100(this.a).get(r2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.Adapter
        public View getView(int r4, View r5, ViewGroup r6) {
            if (r5 != null) goto L5;
            LinearLayout r7 = new LinearLayout(r6.getContext());
            r7.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            r7.setDividerPadding(0);
            TextView r1 = new TextView(r6.getContext());
            r1.setTag("log");
            r1.setTextColor(-1);
            LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
            r1.setLayoutParams(r8);
            r7.addView(r1, r8);
            View r9 = r7;
        L6:
            r1.setText((CharSequence) FloatingService.access$100(this.a).get(r4));
            return r9;
        L5:
            r1 = (TextView) r5.findViewWithTag("log");
            r9 = r5;
            goto L6
        }
    }

    static {
        FloatingService r0 = new FloatingService("INSTANCT", 0);
        INSTANCT = r0;
        $VALUES = new FloatingService[]{r0};
    }

    private FloatingService(String r1, int r2) {
        super(r1, r2);
        this.layoutParams = new WindowManager.LayoutParams();
        this.logs = new ArrayList();
        this.adapter = new c(this);
        this.init = false;
    }

    static /* synthetic */ List access$100(FloatingService r0) {
        return r0.logs;
    }

    static /* synthetic */ boolean access$200(FloatingService r0) {
        return r0.init;
    }

    static /* synthetic */ c access$300(FloatingService r0) {
        return r0.adapter;
    }

    static /* synthetic */ ListView access$400(FloatingService r0) {
        return r0.listView;
    }

    static /* synthetic */ boolean access$500(FloatingService r0) {
        return r0.movingState;
    }

    static /* synthetic */ boolean access$502(FloatingService r0, boolean r1) {
        r0.movingState = r1;
        return r1;
    }

    static /* synthetic */ WindowManager.LayoutParams access$600(FloatingService r0) {
        return r0.layoutParams;
    }

    static /* synthetic */ WindowManager access$700(FloatingService r0) {
        return r0.windowManager;
    }

    private void initView() {
        this.windowManager = (WindowManager) this.app.getSystemService("window");
        ListView r0 = new ListView(this.app);
        r0.setAdapter(this.adapter);
        r0.setBackgroundColor(1879048192);
        r0.setPadding(10, 10, 10, 10);
        this.listView = r0;
        if (Build.VERSION.SDK_INT < 26) goto L5;
        WindowManager.LayoutParams r2 = this.layoutParams;
        int r3 = 2038;
    L6:
        r2.type = r3;
        WindowManager.LayoutParams r4 = this.layoutParams;
        r4.format = 1;
        r4.width = -1;
        r4.height = 300;
        r4.x = 0;
        r4.y = 10;
        r4.flags = 40;
        r4.gravity = 51;
        r0.setOnTouchListener(new b(this, null));
        this.windowManager.addView(r0, this.layoutParams);
        this.init = true;
        return;
    L5:
        r2 = this.layoutParams;
        r3 = AdError.CACHE_ERROR_CODE;
        goto L6
    }

    public static FloatingService valueOf(String r1) {
        return (FloatingService) Enum.valueOf(FloatingService.class, r1);
    }

    public static FloatingService[] values() {
        return (FloatingService[]) $VALUES.clone();
    }

    public void addLog(String r7, String r8, String r9, String r10, String r11) {
        if (this.isDebug == true) goto L5;
        return;
    L5:
        String r0 = this.filterAppkey;
        if (r0 != null) goto L8;
    L13:
        String r12 = String.format("%s %s %s %s %s", new Object[]{r7, r9, r11, r10, r8});
    L14:
        m.d(new a(this, r12));
        return;
    L8:
        if (r0.isEmpty() == true) goto L13;
        if (this.filterAppkey.startsWith(r8) == true) goto L12;
        return;
    L12:
        r12 = String.format("%s  %s  %s  %s", new Object[]{r7, r9, r11, r10});
        goto L14
    }

    public String getFilterAppkey() {
        return this.filterAppkey;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isInit() {
        return this.init;
    }

    public void setDebug(boolean r1) {
        this.isDebug = r1;
    }

    public void setFilterAppkey(String r1) {
        this.filterAppkey = r1;
    }

    public void showFloatingWindow(Activity r3) {
        this.isDebug = true;
        Application r4 = r3.getApplication();
        this.app = r4;
        if (Build.VERSION.SDK_INT >= 23) goto L5;
    L6:
        initView();
        return;
    L5:
        if (d.a(r4) == true) goto L6;
    }
}
