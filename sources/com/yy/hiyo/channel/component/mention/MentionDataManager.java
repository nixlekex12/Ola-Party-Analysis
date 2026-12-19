package com.yy.hiyo.channel.component.mention;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final enum MentionDataManager extends Enum<MentionDataManager> {
    private static final /* synthetic */ MentionDataManager[] $VALUES = null;
    public static final MentionDataManager INSTANCE = null;
    private List<com.yy.hiyo.channel.component.mention.bean.a> mExtDataList;
    private List<com.yy.hiyo.channel.component.mention.bean.a> mMemberList;

    class a implements d1.i {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ MentionDataManager c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.mention.MentionDataManager$a$a, reason: collision with other inner class name */
        class C1321a implements a0 {
            final /* synthetic */ List a;
            final /* synthetic */ a b;

            C1321a(a r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r1, String r2, String r3) {
                m.l("MentionDataManager", "getModule fail:%s", new Object[]{r2});
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r8, List<UserInfoKS> r9) {
                if (r9 != null) goto L4;
                return;
            L4:
                Iterator<UserInfoKS> r10 = r9.iterator();
            L6:
                if (r10.hasNext() == false) goto L13;
                UserInfoKS r11 = r10.next();
                Iterator r0 = this.a.iterator();
            L9:
                if (r0.hasNext() == false) goto L6;
                com.yy.hiyo.channel.component.mention.bean.a r1 = (com.yy.hiyo.channel.component.mention.bean.a) r0.next();
                if (r1.g() != r11.uid) goto L9;
                r1.i(r11.avatar);
                r1.j(r11.nick);
                goto L6
            L13:
                MentionDataManager.access$200(this.b.c).clear();
                Iterator r12 = this.a.iterator();
            L15:
                if (r12.hasNext() == false) goto L24;
                com.yy.hiyo.channel.component.mention.bean.a r13 = (com.yy.hiyo.channel.component.mention.bean.a) r12.next();
                if (MentionDataManager.access$200(this.b.c).contains(r13) == false) goto L18;
                int r2 = MentionDataManager.access$200(this.b.c).indexOf(r13);
                if (MentionDataManager.access$200(this.b.c).size() <= r2) goto L15;
                if (((com.yy.hiyo.channel.component.mention.bean.a) MentionDataManager.access$200(this.b.c).get(r2)).f() == r13.f()) goto L15;
                MentionDataManager.access$200(this.b.c).set(r2, r13);
                goto L15
            L18:
                MentionDataManager.access$200(this.b.c).add(r13);
                goto L15
            L24:
                Iterator r14 = MentionDataManager.access$000(this.b.c).iterator();
            L26:
                if (r14.hasNext() == false) goto L31;
                com.yy.hiyo.channel.component.mention.bean.a r15 = (com.yy.hiyo.channel.component.mention.bean.a) r14.next();
                if (MentionDataManager.access$200(this.b.c).contains(r15) == true) goto L26;
                MentionDataManager.access$200(this.b.c).add(r15);
                goto L26
            L31:
                if (this.b.b.equals("[@]") == false) goto L37;
                a r16 = this.b;
                if (r16.a == null) goto L83;
                MentionDataManager r17 = r16.c;
                MentionDataManager.access$100(r17, MentionDataManager.access$200(r17));
                a r18 = this.b;
                r18.a.onSuccess(MentionDataManager.access$200(r18.c));
                return;
            L83:
                return;
            L37:
                if (TextUtils.isEmpty(this.b.b) == false) goto L42;
                c r19 = this.b.a;
                if (r19 == null) goto L84;
                r19.onSuccess(null);
                return;
            L84:
                return;
            L42:
                ArrayList r20 = new ArrayList();
                Iterator r21 = MentionDataManager.access$200(this.b.c).iterator();
            L44:
                if (r21.hasNext() == false) goto L51;
                com.yy.hiyo.channel.component.mention.bean.a r3 = (com.yy.hiyo.channel.component.mention.bean.a) r21.next();
                if (TextUtils.isEmpty(r3.d()) == true) goto L44;
                if (r3.d().contains(this.b.b) == false) goto L44;
                r20.add(r3);
                goto L44
            L51:
                MentionDataManager.access$100(this.b.c, r20);
                c r22 = this.b.a;
                if (r22 == null) goto L85;
                r22.onSuccess(r20);
                return;
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return z.a(this);
            }
        }

        a(MentionDataManager r1, c r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(j r1, int r2, String r3, Exception r4) {
            m.l("MentionDataManager", "getMemberAndMasterList fail:%s", new Object[]{Integer.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(j r4, long r5, List<ChannelUser> r7) {
            if (r7 == null) goto L4;
            ArrayList r6 = new ArrayList();
            ArrayList r8 = new ArrayList();
            Iterator<ChannelUser> r9 = r7.iterator();
        L11:
            if (r9.hasNext() == false) goto L17;
            ChannelUser r10 = r9.next();
            com.yy.hiyo.channel.component.mention.bean.a r0 = com.yy.hiyo.channel.component.mention.bean.a.a(r10);
            if (r0 == null) goto L11;
            r8.add(Long.valueOf(r10.uid));
            r6.add(r0);
            goto L11
        L17:
            if (r8.size() == 0) goto L19;
        L24:
            ((com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class)).z(r8, new C1321a(this, r6));
            return;
        L19:
            if (MentionDataManager.access$000(this.c) == null) goto L24;
            Iterator r11 = MentionDataManager.access$000(this.c).iterator();
        L22:
            if (r11.hasNext() == false) goto L24;
            r8.add(Long.valueOf(((com.yy.hiyo.channel.component.mention.bean.a) r11.next()).g()));
            goto L22
        L4:
            if (MentionDataManager.access$000(this.c) == null) goto L32;
            MentionDataManager r12 = this.c;
            MentionDataManager.access$100(r12, MentionDataManager.access$000(r12));
            c r13 = this.a;
            if (r13 == null) goto L33;
            r13.onSuccess(MentionDataManager.access$000(this.c));
            return;
        L33:
            return;
        }
    }

    class b implements Comparator<com.yy.hiyo.channel.component.mention.bean.a> {
        final /* synthetic */ MentionDataManager a;

        b(MentionDataManager r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.channel.component.mention.bean.a r2, com.yy.hiyo.channel.component.mention.bean.a r3) {
            if (r2 == null) goto L10;
            if (r3 == null) goto L10;
            if (r2.f() >= r3.f()) goto L10;
            return 1;
        L10:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.channel.component.mention.bean.a r1, com.yy.hiyo.channel.component.mention.bean.a r2) {
            return a(r1, r2);
        }
    }

    public interface c {
        void onSuccess(List<com.yy.hiyo.channel.component.mention.bean.a> r1);
    }

    static {
        MentionDataManager r0 = new MentionDataManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new MentionDataManager[]{r0};
    }

    private MentionDataManager(String r1, int r2) {
        super(r1, r2);
        this.mMemberList = new ArrayList();
        this.mExtDataList = new ArrayList();
    }

    static /* synthetic */ List access$000(MentionDataManager r0) {
        return r0.mExtDataList;
    }

    static /* synthetic */ void access$100(MentionDataManager r0, List r1) {
        r0.sortData(r1);
    }

    static /* synthetic */ List access$200(MentionDataManager r0) {
        return r0.mMemberList;
    }

    private void sortData(List<com.yy.hiyo.channel.component.mention.bean.a> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() == 0) goto L9;
        Collections.sort(r2, new b(this));
        return;
    }

    public static MentionDataManager valueOf(String r1) {
        return (MentionDataManager) Enum.valueOf(MentionDataManager.class, r1);
    }

    public static MentionDataManager[] values() {
        return (MentionDataManager[]) $VALUES.clone();
    }

    public void addData(com.yy.hiyo.channel.component.mention.bean.a r5) {
        if (r5 != null) goto L7;
        m.l("MentionDataManager", "addData null", new Object[0]);
        return;
    L7:
        if (this.mMemberList.size() < 500) goto L11;
        m.l("MentionDataManager", "addData size large", new Object[0]);
        return;
    L11:
        if (this.mExtDataList.contains(r5) == true) goto L14;
        this.mExtDataList.add(r5);
        return;
    }

    public void clear() {
        this.mMemberList.clear();
        this.mExtDataList.clear();
    }

    public List<com.yy.hiyo.channel.component.mention.bean.a> getData() {
        return this.mMemberList;
    }

    public void requestData(String r4, j r5, c r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        r5.t3().Ha(Integer.MAX_VALUE, 0, new a(this, r6, r4));
    }
}
