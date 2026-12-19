package com.yy.hiyo.channel.component.theme;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.proto.r;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.GetBackgroundListReq;
import net.ihago.channel.srv.mgr.GetBackgroundListRes;
import net.ihago.channel.srv.mgr.GetPartyBackgroundListReq;
import net.ihago.channel.srv.mgr.GetPartyBackgroundListRes;
import net.ihago.channel.srv.mgr.SetBackgroundReq;
import net.ihago.channel.srv.mgr.SetBackgroundRes;
import net.ihago.channel.srv.mgr.SetPartyBackgroundReq;
import net.ihago.channel.srv.mgr.SetPartyBackgroundRes;

/* JADX INFO: loaded from: classes7.dex */
public final enum ThemeManager extends Enum<ThemeManager> {
    private static final /* synthetic */ ThemeManager[] $VALUES = null;
    public static final ThemeManager INSTANCE = null;
    private List<ThemeItemBean> mPartyThemeList;
    private List<ThemeItemBean> mThemeList;

    class a implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ ThemeManager b;

        a(ThemeManager r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(-1, "requestThemeList roomId null");
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetBackgroundListRes> {
        final /* synthetic */ String d;
        final /* synthetic */ h f;
        final /* synthetic */ ThemeManager g;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(-1, "requestThemeList message null");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.theme.ThemeManager$b$b, reason: collision with other inner class name */
        class RunnableC1368b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ b b;

            RunnableC1368b(b r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.a(this.a, "requestThemeList not success");
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ b a;

            c(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                h r1 = r0.f;
                if (r1 == null) goto L6;
                r1.c(r0.d, ThemeManager.access$000(r0.g));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ b a;

            d(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(-1, "timeout");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            e(b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.a(this.a, this.b);
                return;
            }
        }

        b(ThemeManager r1, String r2, h r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            u.W(new e(this, r4, r3));
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "requestThemeList error code:%s reason:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "requestThemeList timeout", new Object[0]);
            u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetBackgroundListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetBackgroundListRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (r4 != null) goto L7;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "requestThemeList roomId:%s, requestThemeList null", new Object[]{this.d});
            u.W(new a(this));
            return;
        L7:
            if (r.u(r5) == true) goto L10;
            u.W(new RunnableC1368b(this, r5));
            return;
        L10:
            List<Background> r6 = r4.background;
            if (r6 == null) goto L17;
            ArrayList r8 = new ArrayList();
            Iterator<Background> r9 = r6.iterator();
        L14:
            if (r9.hasNext() == false) goto L16;
            r8.add(ThemeItemBean.toThemeItemBean(r9.next()));
            goto L14
        L16:
            ThemeManager.access$000(this.g).clear();
            ThemeManager.access$000(this.g).addAll(r8);
        L17:
            u.W(new c(this));
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "requestThemeList roomId:%s, requestThemeList:%s", new Object[]{this.d, ThemeManager.access$000(this.g)});
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<SetBackgroundRes> {
        final /* synthetic */ long d;
        final /* synthetic */ g f;
        final /* synthetic */ String g;
        final /* synthetic */ int h;
        final /* synthetic */ ThemeManager i;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(null, -1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ SetBackgroundRes a;
            final /* synthetic */ long b;
            final /* synthetic */ c c;

            b(c r1, SetBackgroundRes r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.a(this.a.result, this.b, "setThemeReq not success");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.theme.ThemeManager$c$c, reason: collision with other inner class name */
        class RunnableC1369c implements Runnable {
            final /* synthetic */ SetBackgroundRes a;
            final /* synthetic */ c b;

            RunnableC1369c(c r1, SetBackgroundRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.a(this.a.result, -1, "theme null");
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ SetBackgroundRes a;
            final /* synthetic */ ThemeItemBean b;
            final /* synthetic */ c c;

            d(c r1, SetBackgroundRes r2, ThemeItemBean r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.f != null) goto L5;
                return;
            L5:
                if (this.a.background.__isDefaultInstance() == true) goto L9;
                c r2 = this.c;
                com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "roomid:%s setThemeReq success, set themeId:%s, server return themeId:%s", new Object[]{r2.g, Integer.valueOf(r2.h), this.a.background.id});
                c r0 = this.c;
                r0.f.b(r0.g, this.b);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ c a;

            e(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(null, -1, "time out");
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ c c;

            f(c r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.a(null, this.a, this.b);
                return;
            }
        }

        c(ThemeManager r1, long r2, g r4, String r5, int r6) {
            this.i = r1;
            this.d = r2;
            this.f = r4;
            this.g = r5;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            RoomTrack.INSTANCE.reportThemeChangeEvent(this.g, "2");
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            u.W(new f(this, r13, r12));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            RoomTrack.INSTANCE.reportThemeChangeEvent(this.g, "2");
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, 99);
            u.W(new e(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull SetBackgroundRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull SetBackgroundRes r12, long r13, String r15) {
            super.l(r12, r13, r15);
            if (r12 != null) goto L7;
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setThemeReq message null", new Object[0]);
            u.W(new a(this));
            return;
        L7:
            if (r.u(r13) == true) goto L10;
            u.W(new b(this, r12, r13));
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            return;
        L10:
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, true, r13);
            ThemeItemBean r14 = ThemeItemBean.toThemeItemBean(r12.background);
            if (r14 != null) goto L14;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setThemeReq theme null", new Object[0]);
            u.W(new RunnableC1369c(this, r12));
            return;
        L14:
            RoomTrack.INSTANCE.reportThemeChangeEvent(this.g, "1");
            u.W(new d(this, r12, r14));
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<SetPartyBackgroundRes> {
        final /* synthetic */ long d;
        final /* synthetic */ g f;
        final /* synthetic */ String g;
        final /* synthetic */ int h;
        final /* synthetic */ ThemeManager i;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(null, -1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ d b;

            b(d r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.a(null, this.a, "setPartyThemeReq not success");
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ SetPartyBackgroundRes a;
            final /* synthetic */ d b;

            c(d r1, SetPartyBackgroundRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.a(this.a.result, -1, "theme null");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.theme.ThemeManager$d$d, reason: collision with other inner class name */
        class RunnableC1370d implements Runnable {
            final /* synthetic */ SetPartyBackgroundRes a;
            final /* synthetic */ ThemeItemBean b;
            final /* synthetic */ d c;

            RunnableC1370d(d r1, SetPartyBackgroundRes r2, ThemeItemBean r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.f != null) goto L5;
                return;
            L5:
                if (this.a.background.__isDefaultInstance() == true) goto L9;
                d r2 = this.c;
                com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "roomid:%s setPartyThemeReq success, set themeId:%s, server return themeId:%s", new Object[]{r2.g, Integer.valueOf(r2.h), this.a.background.id});
                d r0 = this.c;
                r0.f.b(r0.g, this.b);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ d a;

            e(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(null, -1, "time out");
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            f(d r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.a(null, this.a, this.b);
                return;
            }
        }

        d(ThemeManager r1, long r2, g r4, String r5, int r6) {
            this.i = r1;
            this.d = r2;
            this.f = r4;
            this.g = r5;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            u.W(new f(this, r13, r12));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, 99);
            u.W(new e(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull SetPartyBackgroundRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull SetPartyBackgroundRes r12, long r13, String r15) {
            super.l(r12, r13, r15);
            if (r12 != null) goto L7;
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setPartyThemeReq message null", new Object[0]);
            u.W(new a(this));
            return;
        L7:
            if (r.u(r13) == true) goto L10;
            u.W(new b(this, r13));
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, false, r13);
            return;
        L10:
            com.yy.hiyo.channel.base.a.o("channel/setbg", SystemClock.uptimeMillis() - this.d, true, r13);
            ThemeItemBean r14 = ThemeItemBean.toThemeItemBean(r12.background);
            if (r14 != null) goto L14;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setPartyThemeReq theme null", new Object[0]);
            u.W(new c(this, r12));
            return;
        L14:
            u.W(new RunnableC1370d(this, r12, r14));
        }
    }

    class e implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ ThemeManager b;

        e(ThemeManager r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(-1, "requestPartyThemeList roomId null");
            return;
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<GetPartyBackgroundListRes> {
        final /* synthetic */ String d;
        final /* synthetic */ h f;
        final /* synthetic */ ThemeManager g;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(-1, "requestPartyThemeList message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ f b;

            b(f r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.b.f;
                if (r0 == null) goto L6;
                r0.a(this.a, "requestPartyThemeList not success");
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ f a;

            c(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a;
                h r1 = r0.f;
                if (r1 == null) goto L6;
                r1.c(r0.d, ThemeManager.access$100(r0.g));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ f a;

            d(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a.f;
                if (r0 == null) goto L6;
                r0.a(-1, "timeout");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ f c;

            e(f r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.c.f;
                if (r0 == null) goto L6;
                r0.a(this.a, this.b);
                return;
            }
        }

        f(ThemeManager r1, String r2, h r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            u.W(new e(this, r4, r3));
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "requestThemeList error code:%s reason:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "requestPartyThemeList timeout", new Object[0]);
            u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetPartyBackgroundListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetPartyBackgroundListRes r6, long r7, String r9) {
            super.l(r6, r7, r9);
            if (r6 != null) goto L7;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "requestPartyThemeList roomId:%s, requestPartyThemeList null", new Object[]{this.d});
            u.W(new a(this));
            return;
        L7:
            if (r.u(r7) == true) goto L10;
            u.W(new b(this, r7));
            return;
        L10:
            List<Background> r8 = r6.background;
            if (r8 == null) goto L17;
            ArrayList r10 = new ArrayList();
            Iterator<Background> r11 = r8.iterator();
        L14:
            if (r11.hasNext() == false) goto L16;
            Background r12 = r11.next();
            ThemeItemBean r2 = new ThemeItemBean();
            r2.setThemeId(r12.id.intValue());
            r2.setUrl(r12.bg_url);
            r2.setTitleColor(r12.title_color);
            r2.setPreUrl(r12.preview_url);
            r2.setExpire(r12.expire.longValue());
            r2.setDynamicType(r12.dynamic_type.intValue());
            r10.add(r2);
            goto L14
        L16:
            ThemeManager.access$100(this.g).clear();
            ThemeManager.access$100(this.g).addAll(r10);
        L17:
            u.W(new c(this));
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "requestPartyThemeList roomId:%s, requestThemeList:%s", new Object[]{this.d, ThemeManager.access$100(this.g)});
        }
    }

    public interface g {
        void a(@Nullable Result r1, long r2, String r4);

        void b(String r1, ThemeItemBean r2);
    }

    public interface h {
        void a(long r1, String r3);

        void c(String r1, List<ThemeItemBean> r2);
    }

    static {
        ThemeManager r0 = new ThemeManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ThemeManager[]{r0};
    }

    private ThemeManager(String r1, int r2) {
        super(r1, r2);
        this.mThemeList = new ArrayList();
        this.mPartyThemeList = new ArrayList();
    }

    static /* synthetic */ List access$000(ThemeManager r0) {
        return r0.mThemeList;
    }

    static /* synthetic */ List access$100(ThemeManager r0) {
        return r0.mPartyThemeList;
    }

    public static ThemeManager valueOf(String r1) {
        return (ThemeManager) Enum.valueOf(ThemeManager.class, r1);
    }

    public static ThemeManager[] values() {
        return (ThemeManager[]) $VALUES.clone();
    }

    public ThemeItemBean getTheme(int r4) {
        Iterator<ThemeItemBean> r0 = this.mThemeList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        ThemeItemBean r1 = r0.next();
        if (r1.getThemeId() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public List<ThemeItemBean> getThemeList() {
        ArrayList r0 = new ArrayList();
        r0.addAll(this.mThemeList);
        return r0;
    }

    public void requestPartyThemeList(String r4, h r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        u.W(new e(this, r5));
        return;
    L6:
        GetPartyBackgroundListReq r0 = new GetPartyBackgroundListReq.Builder().build();
        r.o().N(r4, r0, new f(this, r4, r5));
    }

    public void requestThemeList(String r4, h r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        u.W(new a(this, r5));
        return;
    L6:
        GetBackgroundListReq r0 = new GetBackgroundListReq.Builder().build();
        r.o().N(r4, r0, new b(this, r4, r5));
    }

    public void setPartyThemeReq(String r11, int r12, g r13) {
        SetPartyBackgroundReq r0 = new SetPartyBackgroundReq.Builder().id(Integer.valueOf(r12)).cid(r11).build();
        long r3 = SystemClock.uptimeMillis();
        r.o().N(r11, r0, new d(this, r3, r13, r11, r12));
    }

    public void setThemeReq(String r11, int r12, g r13) {
        SetBackgroundReq r0 = new SetBackgroundReq.Builder().id(Integer.valueOf(r12)).cid(r11).build();
        long r3 = SystemClock.uptimeMillis();
        r.o().N(r11, r0, new c(this, r3, r13, r11, r12));
    }
}
