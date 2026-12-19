package com.yy.hiyo.channel.component.bottombar.quickanswer;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.hiyo.proto.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.ihago.channel.srv.mgr.GetFastReplyReq;
import net.ihago.channel.srv.mgr.GetFastReplyRes;

/* JADX INFO: loaded from: classes6.dex */
public final enum QuickAnswerManager extends Enum<QuickAnswerManager> {
    private static final /* synthetic */ QuickAnswerManager[] $VALUES = null;
    public static final QuickAnswerManager INSTANCE = null;
    private String mCurrentLanguage;
    private Map<String, List<String>> mQuickAnswerMap;

    class a implements f {
        final /* synthetic */ t a;
        final /* synthetic */ QuickAnswerManager b;

        a(QuickAnswerManager r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager.f
        public void c(String r1, List<String> r2) {
            this.a.q(r2);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager.f
        public void onFail(int r1, String r2) {
            this.a.q(null);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ f b;
        final /* synthetic */ Context c;
        final /* synthetic */ QuickAnswerManager d;

        b(QuickAnswerManager r1, String r2, f r3, Context r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (QuickAnswerManager.access$000(this.d) != null) goto L5;
        L9:
            QuickAnswerManager.access$200(this.d, this.c, this.a, this.b);
            return;
        L5:
            if (QuickAnswerManager.access$000(this.d).containsKey(this.a) == false) goto L9;
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer from cache, language:%s, gid:%s, result:%s", new Object[]{QuickAnswerManager.access$100(this.d), this.a, QuickAnswerManager.access$000(this.d).get(this.a)});
            f r0 = this.b;
            if (r0 == null) goto L11;
            r0.c(this.a, (List) QuickAnswerManager.access$000(this.d).get(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ QuickAnswerManager b;

        c(QuickAnswerManager r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.l(this.a, R.string.check_network_and_retry);
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;
        final /* synthetic */ QuickAnswerManager b;

        d(QuickAnswerManager r1, f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(-1, "not network");
            return;
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<GetFastReplyRes> {
        final /* synthetic */ long d;
        final /* synthetic */ String f;
        final /* synthetic */ f g;
        final /* synthetic */ QuickAnswerManager h;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a.g;
                if (r0 == null) goto L6;
                r0.onFail(-1, "message null");
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            b(e r1, long r2, String r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.c.g;
                if (r0 == null) goto L6;
                r0.onFail((int) this.a, this.b);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ GetFastReplyRes a;
            final /* synthetic */ e b;

            c(e r1, GetFastReplyRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.b;
                f r1 = r0.g;
                if (r1 == null) goto L6;
                r1.c(r0.f, this.a.replies);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ e a;

            d(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a.g;
                if (r0 == null) goto L6;
                r0.onFail(-1, "timeout");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager$e$e, reason: collision with other inner class name */
        class RunnableC1264e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            RunnableC1264e(e r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.c.g;
                if (r0 == null) goto L6;
                r0.onFail(this.a, this.b);
                return;
            }
        }

        e(QuickAnswerManager r1, long r2, String r4, f r5) {
            this.h = r1;
            this.d = r2;
            this.f = r4;
            this.g = r5;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r13, String r14, int r15) {
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer gid:%s, error, code:%s, reason:%s", new Object[]{this.f, Integer.valueOf(r15), r14});
            com.yy.hiyo.channel.base.a.o("channel/getquickans", SystemClock.uptimeMillis() - this.d, false, r15);
            u.W(new RunnableC1264e(this, r15, r14));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r13) {
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer gid:%s, timeout", new Object[]{this.f});
            com.yy.hiyo.channel.base.a.o("channel/getquickans", SystemClock.uptimeMillis() - this.d, false, 99);
            u.W(new d(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetFastReplyRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetFastReplyRes r19, long r20, String r22) {
            super.l(r19, r20, r22);
            if (r19 != null) goto L6;
            com.yy.hiyo.channel.base.a.o("channel/getquickans", SystemClock.uptimeMillis() - this.d, false, r20);
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer gid:%s, message null", new Object[]{this.f});
            u.W(new a(this));
            return;
        L6:
            boolean r6 = r.u(r20);
            long r13 = SystemClock.uptimeMillis() - this.d;
            if (r6 == true) goto L10;
            com.yy.hiyo.channel.base.a.o("channel/getquickans", r13, false, r20);
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer gid:%s, error，code:%s, message:%s", new Object[]{this.f, Long.valueOf(r20), r22});
            u.W(new b(this, r20, r22));
            return;
        L10:
            com.yy.hiyo.channel.base.a.o("channel/getquickans", r13, true, 0);
            com.yy.base.featurelog.d.b("FTquickAnswer", "getQuickAnswer gid:%s, success:%s", new Object[]{this.f, r19.replies});
            if (QuickAnswerManager.access$000(this.h) == null) goto L17;
            List<String> r2 = r19.replies;
            if (r2 == null) goto L17;
            if (r2.size() <= 0) goto L17;
            QuickAnswerManager.access$000(this.h).put(this.f, r19.replies);
        L17:
            u.W(new c(this, r19));
        }
    }

    public interface f {
        void c(String r1, List<String> r2);

        void onFail(int r1, String r2);
    }

    static {
        QuickAnswerManager r0 = new QuickAnswerManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new QuickAnswerManager[]{r0};
    }

    private QuickAnswerManager(String r1, int r2) {
        super(r1, r2);
        this.mQuickAnswerMap = new HashMap();
    }

    static /* synthetic */ Map access$000(QuickAnswerManager r0) {
        return r0.mQuickAnswerMap;
    }

    static /* synthetic */ String access$100(QuickAnswerManager r0) {
        return r0.mCurrentLanguage;
    }

    static /* synthetic */ void access$200(QuickAnswerManager r0, Context r1, String r2, f r3) {
        r0.requestQuickReply(r1, r2, r3);
    }

    private void requestQuickReply(Context r9, String r10, f r11) {
        if (r9 == null) goto L8;
        if (g.N(r9) == true) goto L8;
        u.W(new c(this, r9));
        com.yy.base.featurelog.d.b("FTquickAnswer", "requestQuickReply not network", new Object[0]);
        u.W(new d(this, r11));
        return;
    L8:
        if (TextUtils.isEmpty(r10) == true) goto L10;
        String r12 = r10;
    L11:
        this.mCurrentLanguage = SystemUtils.g();
        long r3 = SystemClock.uptimeMillis();
        GetFastReplyReq r13 = new GetFastReplyReq.Builder().gid(r12).build();
        r.o().M(r13, new e(this, r3, r10, r11));
        return;
    L10:
        r12 = "";
        goto L11
    }

    public static QuickAnswerManager valueOf(String r1) {
        return (QuickAnswerManager) Enum.valueOf(QuickAnswerManager.class, r1);
    }

    public static QuickAnswerManager[] values() {
        return (QuickAnswerManager[]) $VALUES.clone();
    }

    public LiveData<List<String>> getQuickAnswer(Context r3, String r4) {
        t r0 = new t();
        r0.q(null);
        getQuickAnswer(r3, r4, new a(this, r0));
        return r0;
    }

    public void getQuickAnswer(Context r3, String r4, f r5) {
        if (TextUtils.isEmpty(this.mCurrentLanguage) == false) goto L5;
    L8:
        requestQuickReply(r3, r4, r5);
        return;
    L5:
        if (this.mCurrentLanguage.equals(SystemUtils.g()) == false) goto L8;
        u.W(new b(this, r4, r5, r3));
    }
}
