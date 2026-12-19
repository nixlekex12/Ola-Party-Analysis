package com.yy.hiyo.channel.plugins.bocai.data.proto;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.spinach.CancelReq;
import net.ihago.money.api.spinach.CancelRes;
import net.ihago.money.api.spinach.CloseReq;
import net.ihago.money.api.spinach.CloseRes;
import net.ihago.money.api.spinach.Conf;
import net.ihago.money.api.spinach.GetConfsReq;
import net.ihago.money.api.spinach.GetConfsRes;
import net.ihago.money.api.spinach.GetInfoReq;
import net.ihago.money.api.spinach.GetInfoRes;
import net.ihago.money.api.spinach.GetWinRecordsReq;
import net.ihago.money.api.spinach.GetWinRecordsRes;
import net.ihago.money.api.spinach.JoinReq;
import net.ihago.money.api.spinach.JoinRes;
import net.ihago.money.api.spinach.MemberResult;
import net.ihago.money.api.spinach.OpenReq;
import net.ihago.money.api.spinach.OpenRes;
import net.ihago.money.api.spinach.Record;
import net.ihago.money.api.spinach.StartReq;
import net.ihago.money.api.spinach.StartRes;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    class a extends com.yy.hiyo.proto.callback.d<GetConfsRes> {
        final /* synthetic */ o d;
        final /* synthetic */ c f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.data.proto.c$a$a, reason: collision with other inner class name */
        class RunnableC1555a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1555a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                o r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ a c;

            b(a r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                o r0 = this.c.d;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        a(c r1, o r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTWealth", "getConfig error, code:%s, reason:%s", new Object[]{Integer.valueOf(r6), r5});
            u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTWealth", "getConfig timeout", new Object[0]);
            u.W(new RunnableC1555a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetConfsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetConfsRes r8, long r9, String r11) {
            super.l(r8, r9, r11);
            if (r8 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "getConfig fail, message null", new Object[0]);
            o r10 = this.d;
            if (r10 == null) goto L40;
            r10.b(-1, "message null");
            return;
        L40:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r9) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "getConfig fail, code:%s, msg:%s", new Object[]{Long.valueOf(r9), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r9)});
            o r12 = this.d;
            if (r12 == null) goto L41;
            r12.b(r9, r11);
            return;
        L41:
            return;
        L14:
            ArrayList r13 = new ArrayList();
            int r14 = r8.min_members.intValue();
            int r15 = r8.max_members.intValue();
            List<Conf> r16 = r8.confs;
            if (r16 == null) goto L17;
            Iterator<Conf> r17 = r16.iterator();
        L22:
            if (r17.hasNext() == false) goto L30;
            Conf r6 = r17.next();
            if (r6 == null) goto L22;
            com.yy.hiyo.channel.plugins.bocai.data.bean.d r7 = com.yy.hiyo.channel.plugins.bocai.data.bean.d.a(r6);
            if (r7 == null) goto L22;
            r13.add(r7);
            goto L22
        L30:
            if (this.d == null) goto L43;
            com.yy.base.featurelog.d.b("FTWealth", "getConfig success, min:%s, max:%s, data:%s", new Object[]{Integer.valueOf(r14), Integer.valueOf(r15), r13});
            this.d.a(r13, r14, r15);
            return;
        L43:
            return;
        L17:
            if (this.d == null) goto L42;
            com.yy.base.featurelog.d.b("FTWealth", "getConfig success, min:%s, max:%s, data:%s", new Object[]{Integer.valueOf(r14), Integer.valueOf(r15), r13});
            this.d.a(r13, r14, r15);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ c b;

        b(c r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.data.proto.c$c, reason: collision with other inner class name */
    class C1556c extends com.yy.hiyo.proto.callback.d<CancelRes> {
        String d;
        long f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ s i;
        final /* synthetic */ c j;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.data.proto.c$c$a */
        class a implements Runnable {
            final /* synthetic */ C1556c a;

            a(C1556c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.data.proto.c$c$b */
        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ C1556c c;

            b(C1556c r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        C1556c(c r1, String r2, long r3, s r5) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r5;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, String r6, int r7) {
            com.yy.base.featurelog.d.b("FTWealth", "cancel code:%s, reason:%s, roomId:%s, recordId:%s", new Object[]{Integer.valueOf(r7), r6, this.d, Long.valueOf(this.f)});
            u.W(new b(this, r7, r6));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.featurelog.d.b("FTWealth", "cancel timeout, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull CancelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull CancelRes r6, long r7, String r9) {
            super.l(r6, r7, r9);
            if (r6 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "cancel fail, message null, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            s r8 = this.i;
            if (r8 == null) goto L18;
            r8.b(-1, "message null");
            return;
        L18:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r7) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "cancel fail, code:%s, msg:%s, roomId:%s, recordId:%s", new Object[]{Long.valueOf(r7), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r7), this.d, Long.valueOf(this.f)});
            s r10 = this.i;
            if (r10 == null) goto L19;
            r10.b(r7, r9);
            return;
        L19:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "cancel success, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            s r11 = this.i;
            if (r11 == null) goto L20;
            r11.c(this.d, this.f);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ p a;
        final /* synthetic */ c b;

        d(c r1, p r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            p r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<GetInfoRes> {
        String d;
        final /* synthetic */ String f;
        final /* synthetic */ p g;
        final /* synthetic */ c h;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                p r0 = this.a.g;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            b(e r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                p r0 = this.c.g;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        e(c r1, String r2, p r3) {
            this.h = r1;
            this.f = r2;
            this.g = r3;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTWealth", "getInfo code:%s, reason:%s, roomId:%s", new Object[]{Integer.valueOf(r6), r5, this.d});
            u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTWealth", "getInfo timeout, roomId:%s", new Object[]{this.d});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetInfoRes r17, long r18, String r20) {
            super.l(r17, r18, r20);
            int r3 = 0;
            if (r17 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "getInfo fail, message null, roomId:%s", new Object[]{this.d});
            p r1 = this.g;
            if (r1 == null) goto L30;
            r1.b(-1, "message null");
            return;
        L30:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r18) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "getInfo fail, code:%s, msg:%s, roomId:%s", new Object[]{Long.valueOf(r18), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r18), this.d});
            p r2 = this.g;
            if (r2 == null) goto L31;
            r2.b(r18, r20);
            return;
        L31:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "getInfo success, roomId:%s, recordId:%s, memberList:%s, stateChangedSecs:%s, status:%s, maxDiamond:%s, diamond:%s", new Object[]{this.d, r17.record_id, r17.members, r17.status_changed_time, r17.status, r17.today_diamond, r17.diamond});
            ArrayList r13 = new ArrayList();
            List<MemberResult> r4 = r17.members;
            if (r4 == null) goto L24;
            int r5 = r4.size();
        L17:
            if (r3 >= r5) goto L24;
            MemberResult r6 = r17.members.get(r3);
            if (r6 == null) goto L22;
            r13.add(com.yy.hiyo.channel.plugins.bocai.data.bean.a.a(r6));
        L22:
            r3 = r3 + 1;
        L24:
            if (this.g == null) goto L32;
            this.g.a(this.d, r17.record_id.longValue(), r17.status_changed_time.longValue(), com.yy.hiyo.channel.plugins.bocai.data.bean.d.b(r17.diamond.intValue(), r17.conf_id.intValue()), r13, r17.getStatusValue(), r17.day_max_diamond.intValue());
            return;
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<GetWinRecordsRes> {
        String d;
        int f;
        final /* synthetic */ String g;
        final /* synthetic */ int h;
        final /* synthetic */ q i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ f c;

            b(f r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        f(c r1, String r2, int r3, q r4) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r4;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTWealth", "getHistoryRecord code:%s, reason:%s, cursor:%s, limit:%s", new Object[]{Integer.valueOf(r6), r5, this.d, Integer.valueOf(this.f)});
            u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTWealth", "getHistoryRecord timeout, cursor:%s, limit:%s", new Object[]{this.d, Integer.valueOf(this.f)});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetWinRecordsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetWinRecordsRes r7, long r8, String r10) {
            super.l(r7, r8, r10);
            if (r7 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "getHistoryRecord fail, message null, cursor:%s, limit:%s", new Object[]{this.d, Integer.valueOf(this.f)});
            q r9 = this.i;
            if (r9 == null) goto L36;
            r9.b(-1, "message null");
            return;
        L36:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r8) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "getHistoryRecord fail, code:%s, msg:%s, cursor:%s, limit:%s", new Object[]{Long.valueOf(r8), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r8), this.d, Integer.valueOf(this.f)});
            q r11 = this.i;
            if (r11 == null) goto L37;
            r11.b(r8, r10);
            return;
        L37:
            return;
        L14:
            ArrayList r12 = new ArrayList();
            List<Record> r13 = r7.records;
            if (r13 == null) goto L26;
            Iterator<Record> r14 = r13.iterator();
        L18:
            if (r14.hasNext() == false) goto L26;
            Record r15 = r14.next();
            if (r15 == null) goto L18;
            com.yy.hiyo.channel.plugins.bocai.data.bean.b r16 = com.yy.hiyo.channel.plugins.bocai.data.bean.b.a(r15);
            if (r16 == null) goto L18;
            r12.add(r16);
        L26:
            if (this.i == null) goto L38;
            com.yy.base.featurelog.d.b("FTWealth", "getHistoryRecord success, cursor:%s, limit:%s, list:%s", new Object[]{this.d, Integer.valueOf(this.f), r12});
            this.i.c(r7.cursor, r12);
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ r a;
        final /* synthetic */ c b;

        g(c r1, r r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            r r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<OpenRes> {
        String d;
        int f;
        final /* synthetic */ String g;
        final /* synthetic */ int h;
        final /* synthetic */ r i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                r r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ h c;

            b(h r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                r r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        h(c r1, String r2, int r3, r r4) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r4;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTWealth", "open code:%s, reason:%s", new Object[]{Integer.valueOf(r6), r5});
            u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTWealth", "open timeout, roomId:%s, confId:%s", new Object[]{this.d, Integer.valueOf(this.f)});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull OpenRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull OpenRes r7, long r8, String r10) {
            super.l(r7, r8, r10);
            if (r7 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "open fail, message null, roomId:%s, confId:%s", new Object[]{this.d, Integer.valueOf(this.f)});
            r r9 = this.i;
            if (r9 == null) goto L18;
            r9.b(-1, "message null");
            return;
        L18:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r8) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "open fail, code:%s, msg:%s, roomId:%s, confId:%s", new Object[]{Long.valueOf(r8), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r8), this.d, Integer.valueOf(this.f)});
            r r11 = this.i;
            if (r11 == null) goto L19;
            r11.b(r8, r10);
            return;
        L19:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "open success, roomId:%s, confId:%s, recordId:%s", new Object[]{this.d, Integer.valueOf(this.f), r7.record_id});
            r r12 = this.i;
            if (r12 == null) goto L20;
            r12.a(this.d, this.f, r7.record_id.longValue());
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ c b;

        i(c r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<CloseRes> {
        String d;
        long f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ s i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ j c;

            b(j r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        j(c r1, String r2, long r3, s r5) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r5;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.b("FTWealth", "close code:%s, reason:%s", new Object[]{Integer.valueOf(r6), r5});
            u.W(new b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTWealth", "close timeout", new Object[0]);
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull CloseRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull CloseRes r5, long r6, String r8) {
            super.l(r5, r6, r8);
            if (r5 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "close fail, message null", new Object[0]);
            s r7 = this.i;
            if (r7 == null) goto L18;
            r7.b(-1, "message null");
            return;
        L18:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r6) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "close fail, code:%s, msg:%s", new Object[]{Long.valueOf(r6), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r6)});
            s r9 = this.i;
            if (r9 == null) goto L19;
            r9.b(r6, r8);
            return;
        L19:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "close success, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            s r10 = this.i;
            if (r10 == null) goto L20;
            r10.c(this.d, this.f);
            return;
        }
    }

    class k implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ c b;

        k(c r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    class l extends com.yy.hiyo.proto.callback.d<StartRes> {
        String d;
        long f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ s i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ l c;

            b(l r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        l(c r1, String r2, long r3, s r5) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r5;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, String r6, int r7) {
            com.yy.base.featurelog.d.b("FTWealth", "start code:%s, reason:%s, roomId:%s, recordId:%s", new Object[]{Integer.valueOf(r7), r6, this.d, Long.valueOf(this.f)});
            u.W(new b(this, r7, r6));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.featurelog.d.b("FTWealth", "start timeout, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull StartRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull StartRes r5, long r6, String r8) {
            super.l(r5, r6, r8);
            if (r5 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "start fail, message null", new Object[0]);
            s r7 = this.i;
            if (r7 == null) goto L18;
            r7.b(-1, "message null");
            return;
        L18:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r6) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "start fail, code:%s, msg:%s", new Object[]{Long.valueOf(r6), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r6)});
            s r9 = this.i;
            if (r9 == null) goto L19;
            r9.b(r6, r8);
            return;
        L19:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "start success, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            s r10 = this.i;
            if (r10 == null) goto L20;
            r10.c(this.d, this.f);
            return;
        }
    }

    class m implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ c b;

        m(c r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(-1, "roomId null");
            return;
        }
    }

    class n extends com.yy.hiyo.proto.callback.d<JoinRes> {
        String d;
        long f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ s i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.a.i;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            b(n r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                s r0 = this.c.i;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        n(c r1, String r2, long r3, s r5) {
            this.j = r1;
            this.g = r2;
            this.h = r3;
            this.i = r5;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, String r6, int r7) {
            com.yy.base.featurelog.d.b("FTWealth", "join code:%s, reason:%s, roomId:%s, recordId:%s", new Object[]{Integer.valueOf(r7), r6, this.d, Long.valueOf(this.f)});
            u.W(new b(this, r7, r6));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.featurelog.d.b("FTWealth", "join timeout, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull JoinRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull JoinRes r6, long r7, String r9) {
            super.l(r6, r7, r9);
            if (r6 != null) goto L9;
            com.yy.base.featurelog.d.b("FTWealth", "join fail, message null", new Object[0]);
            s r8 = this.i;
            if (r8 == null) goto L18;
            r8.b(-1, "message null");
            return;
        L18:
            return;
        L9:
            if (com.yy.hiyo.proto.r.u(r7) == true) goto L14;
            com.yy.base.featurelog.d.b("FTWealth", "join fail, code:%s, msg:%s, roomId:%s, recordId:%s", new Object[]{Long.valueOf(r7), com.yy.hiyo.channel.plugins.bocai.data.proto.b.a(r7), this.d, Long.valueOf(this.f)});
            s r10 = this.i;
            if (r10 == null) goto L19;
            r10.b(r7, r9);
            return;
        L19:
            return;
        L14:
            com.yy.base.featurelog.d.b("FTWealth", "join success, roomId:%s, recordId:%s", new Object[]{this.d, Long.valueOf(this.f)});
            s r11 = this.i;
            if (r11 == null) goto L20;
            r11.c(this.d, this.f);
            return;
        }
    }

    public interface o {
        void a(List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> r1, int r2, int r3);

        void b(long r1, String r3);
    }

    public interface p {
        void a(String r1, long r2, long r4, com.yy.hiyo.channel.plugins.bocai.data.bean.d r6, List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r7, int r8, int r9);

        void b(long r1, String r3);
    }

    public interface q {
        void b(long r1, String r3);

        void c(String r1, List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2);
    }

    public interface r {
        void a(String r1, int r2, long r3);

        void b(long r1, String r3);
    }

    public interface s {
        void b(long r1, String r3);

        void c(String r1, long r2);
    }

    public c() {
    }

    public void a(String r10, long r11, s r13) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "cancel roomId null", new Object[0]);
        u.W(new b(this, r13));
    L5:
        CancelReq r0 = new CancelReq.Builder().record_id(Long.valueOf(r11)).rid(r10).build();
        com.yy.hiyo.proto.r.o().M(r0, new C1556c(this, r10, r11, r13));
    }

    public void b(String r10, long r11, s r13) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "close roomId null", new Object[0]);
        u.W(new i(this, r13));
    L5:
        CloseReq r0 = new CloseReq.Builder().record_id(Long.valueOf(r11)).rid(r10).build();
        com.yy.hiyo.proto.r.o().M(r0, new j(this, r10, r11, r13));
    }

    public void c(o r4) {
        GetConfsReq r0 = new GetConfsReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new a(this, r4));
    }

    public void d(long r2, String r4, int r5, q r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r4 = "";
    L5:
        GetWinRecordsReq r3 = new GetWinRecordsReq.Builder().uid(Long.valueOf(r2)).cursor(r4).limit(Integer.valueOf(r5)).build();
        com.yy.hiyo.proto.r.o().M(r3, new f(this, r4, r5, r6));
    }

    public void e(String r4, p r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "getInfo roomId null", new Object[0]);
        u.W(new d(this, r5));
    L5:
        GetInfoReq r0 = new GetInfoReq.Builder().rid(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new e(this, r4, r5));
    }

    public void f(String r10, long r11, s r13) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "join roomId null", new Object[0]);
        u.W(new m(this, r13));
    L5:
        JoinReq r0 = new JoinReq.Builder().record_id(Long.valueOf(r11)).rid(r10).build();
        com.yy.hiyo.proto.r.o().M(r0, new n(this, r10, r11, r13));
    }

    public void g(String r4, int r5, r r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "open roomId null", new Object[0]);
        u.W(new g(this, r6));
    L5:
        OpenReq r0 = new OpenReq.Builder().conf_id(Integer.valueOf(r5)).rid(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new h(this, r4, r5, r6));
    }

    public void h(String r10, long r11, s r13) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "start roomId null", new Object[0]);
        u.W(new k(this, r13));
    L5:
        StartReq r0 = new StartReq.Builder().record_id(Long.valueOf(r11)).rid(r10).build();
        com.yy.hiyo.proto.r.o().M(r0, new l(this, r10, r11, r13));
    }
}
