package com.yy.hiyo.component.publicscreen.adapter;

import android.os.Message;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.s;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.callback.e;
import com.yy.hiyo.component.publicscreen.callback.f;
import com.yy.hiyo.component.publicscreen.holder.d;
import com.yy.hiyo.component.publicscreen.holder.f5;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.hiyo.component.publicscreen.theme.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<d> {
    private List<BaseImMsg> i;
    private e j;
    private c k;
    private Map<String, Object> l;
    private Set<d> m;
    private Set<WeakReference<f5>> n;
    private Set<WeakReference<d>> o;
    private Set<String> p;
    private Calendar q;
    private WeakReference<RecyclerView> r;
    private f s;

    public a(List<BaseImMsg> r3, f r4) {
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashSet();
        this.p = new HashSet();
        this.q = Calendar.getInstance();
        this.r = new WeakReference(null);
        this.i = r3;
        this.j = r4.pe();
        this.s = r4;
        j.a = r4.L9();
        if (r3 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("AbsMsgItemAdapter cannot input null datas!!!");
    }

    private void A(List<Long> r3) {
        if (this.j != null) goto L5;
        return;
    L5:
        if (r3 == null) goto L7;
        r3.remove(10L);
        r3.remove(14L);
    L7:
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.isEmpty() == true) goto L13;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.f;
        r0.obj = r3;
        this.j.b(r0);
        return;
    }

    private void H() {
        if (r.f(this.o) == true) goto L13;
        Iterator<WeakReference<d>> r0 = this.o.iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        WeakReference<d> r1 = r0.next();
        if (r1 == null) goto L6;
        d r2 = r1.get();
        if (r2 == null) goto L6;
        r2.destroy();
        goto L6
    L12:
        this.o.clear();
    L13:
        Set<WeakReference<f5>> r3 = this.n;
        if (r3 != null) goto L16;
        return;
    L16:
        if (r3.size() <= 0) goto L42;
        Iterator<WeakReference<f5>> r4 = this.n.iterator();
    L19:
        if (r4.hasNext() == false) goto L25;
        WeakReference<f5> r5 = r4.next();
        if (r5 == null) goto L19;
        f5 r6 = r5.get();
        if (r6 == null) goto L19;
        r6.destroy();
        goto L19
    L25:
        this.n.clear();
        return;
    }

    private static void I(List<BaseImMsg> r6, List<BaseImMsg> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() <= 0) goto L40;
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.size() <= 0) goto L43;
        int r1 = 5;
        ArrayList r0 = new ArrayList(5);
        if (r7.size() > 5) goto L13;
        r1 = r7.size();
    L13:
        if (r1 > 0) goto L15;
        return;
    L15:
        r0.addAll(r7.subList(0, r1));
        ArrayList r8 = new ArrayList(1);
        Iterator<BaseImMsg> r2 = r6.iterator();
    L17:
        if (r2.hasNext() == false) goto L27;
        BaseImMsg r3 = r2.next();
        Iterator r4 = r0.iterator();
    L20:
        if (r4.hasNext() == false) goto L17;
        BaseImMsg r5 = (BaseImMsg) r4.next();
        if (r5 == null) goto L20;
        if (p1.k(r5.getMsgId(), r3.getMsgId()) == false) goto L20;
        r8.add(r3);
        goto L17
    L27:
        if (r8.size() <= 0) goto L42;
        r6.removeAll(r8);
        return;
    L42:
        return;
    L43:
        return;
    }

    @Nullable
    private BaseImMsg u(long r6, long r8, boolean r10) {
        if (r6 > 0) goto L5;
        return null;
    L5:
        if (r8 > 0) goto L8;
        return null;
    L8:
        if (String.valueOf(r6).length() != 10) goto L11;
        r6 = r6 * 1000;
    L11:
        if (String.valueOf(r8).length() != 10) goto L13;
        r8 = r8 * 1000;
    L13:
        if (r10 == false) goto L15;
        long r0 = r8 - r6;
    L17:
        if (r0 >= 300000) goto L19;
        return null;
    L19:
        boolean r11 = s1.r(r6, r8);
        boolean r9 = s1.u(r6, r8);
        long r1 = System.currentTimeMillis();
        boolean r12 = s1.r(r6, r1);
        boolean r2 = s1.u(r6, r1);
        this.q.setTimeInMillis(r6);
        if (r11 == false) goto L23;
        if (r12 == false) goto L23;
        long r7 = this.q.getTimeInMillis();
        String r13 = "hour:min";
    L27:
        String r14 = s1.g(r7, r13);
        if (this.p.contains(r14) == true) goto L32;
        this.p.add(r14);
        return j.J(r14);
    L32:
        return null;
    L23:
        if (r9 == false) goto L26;
        if (r2 == false) goto L26;
        r7 = this.q.getTimeInMillis();
        r13 = "mon/day hour:min";
    L26:
        r7 = this.q.getTimeInMillis();
        r13 = "mon/day/year hour:min";
        goto L27
    L15:
        r0 = r6 - r8;
        goto L17
    }

    private BaseImMsg x(long r8, long r10) {
        if (r8 != 0) goto L5;
        return null;
    L5:
        if (r10 != 0) goto L8;
        return null;
    L8:
        if (String.valueOf(r8).length() != 10) goto L11;
        r8 = r8 * 1000;
    L11:
        if (String.valueOf(r10).length() != 10) goto L14;
        r10 = r10 * 1000;
    L14:
        if (s1.r(r8, r10) == false) goto L16;
        return null;
    L16:
        if (r8 <= 0) goto L30;
        boolean r3 = s1.u(r8, r10);
        this.q.setTimeInMillis(r8);
        if (r3 == false) goto L20;
    L23:
        String r9 = x0.l(R.string.tips_mm_dd_1, new Object[]{Integer.valueOf(this.q.get(2) + 1), Integer.valueOf(this.q.get(5))});
    L25:
        if (this.p.contains(r9) == true) goto L31;
        this.p.add(r9);
        return j.J(r9);
    L31:
        return null;
    L20:
        if (r10 == 0) goto L23;
        r9 = x0.l(R.string.tips_mm_dd_yyyy, new Object[]{Integer.valueOf(this.q.get(2) + 1), Integer.valueOf(this.q.get(5)), Integer.valueOf(this.q.get(1))});
        goto L25
    L30:
        return null;
    }

    private BaseImMsg y(long r7, long r9) {
        return z(r7, r9, false);
    }

    private BaseImMsg z(long r3, long r5, boolean r7) {
        if (this.s.L9() != 1) goto L7;
        return u(r3, r5, r7);
    L7:
        return x(r3, r5);
    }

    public void B() {
        Set<WeakReference<f5>> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L22;
        Iterator<WeakReference<f5>> r1 = this.n.iterator();
    L8:
        if (r1.hasNext() == false) goto L23;
        WeakReference<f5> r2 = r1.next();
        if (r2 == null) goto L8;
        f5 r3 = r2.get();
        if (r3 == null) goto L8;
        r3.y0();
        goto L8
    L23:
        return;
    }

    public void C(@NonNull d r6, int r7) {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        BaseImMsg r1 = this.i.get(r7);     // Catch: Throwable -> L11
        int r2 = r7 - 1;     // Catch: Throwable -> L11
        if (r2 < 0) goto L7;
        BaseImMsg r3 = this.i.get(r2);     // Catch: Throwable -> L11
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        r6.R(r1.getFrom());
        r6.V(this.k);
        r6.Q(this.l);
        r6.T(this.j);
        r6.B(r1, r3, r7);
        this.j.a(r1, r7);
        return;
    L7:
        r3 = null;
    L11:
        th = move-exception;
        throw th;
    }

    @NonNull
    public d D(@NonNull ViewGroup r3, int r4) {
        d r5 = j.n0(r3, r4, this.s.L9(), this.s.J2());
        r5.T(this.j);
        r5.W();
        f r6 = this.s;
        if (r6 == null) goto L6;
        r5.S(r6.G2());
    L6:
        if ((r5 instanceof f5) == false) goto L8;
        Set r7 = this.n;
        WeakReference r0 = new WeakReference((f5) r5);
    L9:
        r7.add(r0);
        return r5;
    L8:
        r7 = this.o;
        r0 = new WeakReference(r5);
        goto L9
    }

    public void E(@NonNull d r2) {
        super.onViewAttachedToWindow(r2);
        r2.M();
        this.m.add(r2);
    }

    public void F(@NonNull d r2) {
        super.onViewDetachedFromWindow(r2);
        r2.N();
        this.m.remove(r2);
    }

    public void G(@NonNull d r1) {
        super.onViewRecycled(r1);
        r1.O();
    }

    public void J() {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        List<BaseImMsg> r1 = this.i;     // Catch: Throwable -> L21
        if (r1 == null) goto L10;
        Iterator<BaseImMsg> r2 = r1.iterator();     // Catch: Throwable -> L21
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().setIFuncBridge(null);     // Catch: Throwable -> L21
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L21
        if (r.f(this.m) == true) goto L19;
        Iterator<d> r3 = this.m.iterator();
    L15:
        if (r3.hasNext() == false) goto L19;
        d r4 = r3.next();
        if (r4 == null) goto L15;
        r4.destroy();
    L19:
        this.m.clear();
        this.i.clear();
        s.d(this, this.r.get());
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public void K(Map<String, Object> r1) {
        this.l = r1;
    }

    public void L(c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 == this.k) goto L6;
    L8:
        this.k = r3;
        Iterator<d> r0 = this.m.iterator();
    L10:
        if (r0.hasNext() == false) goto L12;
        r0.next().V(r3);
        goto L10
    L12:
        c r4 = this.k;
        if (r4 == null) goto L18;
        r4.a(false);
        return;
    L18:
        return;
    L6:
        if (r3.c() == true) goto L8;
    }

    public void destroy() {
        J();
        this.j = null;
        H();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        int r1 = this.i.size();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r3) {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        int r4 = j.t0(this.i.get(r3), this.s.L9());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView r2) {
        super.onAttachedToRecyclerView(r2);
        this.r = new WeakReference(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        C((d) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return D(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView r1) {
        super.onDetachedFromRecyclerView(r1);
        this.r.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        E((d) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r1) {
        F((d) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(@NonNull RecyclerView.a0 r1) {
        G((d) r1);
    }

    public void r(BaseImMsg r9, boolean r10) {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        int r1 = 0;
    L31:
        th = move-exception;
        throw th;
    L6:
        if (this.i.isEmpty() == true) goto L10;
        List<BaseImMsg> r2 = this.i;     // Catch: Throwable -> L31
        long r4 = r2.get(r2.size() - 1).getTs();     // Catch: Throwable -> L31
        BaseImMsg r3 = y(r9.getTs(), r4);     // Catch: Throwable -> L31
        if (r3 == null) goto L10;
        this.i.add(r3);     // Catch: Throwable -> L31
        r1 = 1;
    L10:
        if (r1 == 0) goto L12;
    L20:
        int r5 = r1 + 1;     // Catch: Throwable -> L31
        this.i.add(r9);     // Catch: Throwable -> L31
        if (r10 == false) goto L23;
        s.f(this, this.r.get(), this.i.size() - r5, r5);     // Catch: Throwable -> L31
    L25:
        if (r9.getFrom() > 0) goto L27;
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L31
        return;
    L27:
        if ((r9 instanceof EnterRoomMsg) == true) goto L29;
        ArrayList r11 = new ArrayList();     // Catch: Throwable -> L31
        r11.add(Long.valueOf(r9.getFrom()));     // Catch: Throwable -> L31
        A(r11);     // Catch: Throwable -> L31
        goto L29
    L23:
        s.d(this, this.r.get());     // Catch: Throwable -> L31
        goto L25
    L12:
        if ((r9 instanceof EnterRoomMsg) == false) goto L20;
        if (this.i.size() <= 0) goto L20;
        List<BaseImMsg> r6 = this.i;     // Catch: Throwable -> L31
        if ((r6.get(r6.size() - 1) instanceof EnterRoomMsg) == false) goto L20;
        List<BaseImMsg> r7 = this.i;     // Catch: Throwable -> L31
        if (((EnterRoomMsg) r7.get(r7.size() - 1)).isCanMerge() == false) goto L20;
        List<BaseImMsg> r12 = this.i;     // Catch: Throwable -> L31
        r12.remove(r12.size() - 1);     // Catch: Throwable -> L31
        this.i.add(r9);     // Catch: Throwable -> L31
        s.e(this, this.r.get(), this.i.size() - 1);     // Catch: Throwable -> L31
        goto L25
    }

    public void s(List<BaseImMsg> r17, boolean r18) {
        if (r17 != null) goto L5;
        return;
    L5:
        if (r17.isEmpty() == true) goto L48;
        HashSet r8 = new HashSet();
        List<BaseImMsg> r9 = this.i;
        monitor-enter(r9);
        I(r17, this.i);     // Catch: Throwable -> L39
        long r1 = 0;
        int r13 = 0;
    L11:
        if (r13 >= r17.size()) goto L28;
        BaseImMsg r15 = r17.get(r13);     // Catch: Throwable -> L39
        if (r15.getFrom() <= 0) goto L15;
        r8.add(Long.valueOf(r15.getFrom()));     // Catch: Throwable -> L39
    L15:
        if (r13 != 0) goto L21;
        if (r18 == false) goto L18;
        r1 = r15.getTs();     // Catch: Throwable -> L39
    L26:
        r13 = r13 + 1;     // Catch: Throwable -> L39
        goto L11
    L18:
        BaseImMsg r2 = z(r15.getTs(), System.currentTimeMillis(), true);     // Catch: Throwable -> L39
        long r3 = r15.getTs();     // Catch: Throwable -> L39
        if (r2 == null) goto L25;
        r17.add(r13, r2);     // Catch: Throwable -> L39
    L24:
        r13 = r13 + 1;     // Catch: Throwable -> L39
    L25:
        r1 = r3;
        goto L26
    L21:
        BaseImMsg r4 = y(r15.getTs(), r1);     // Catch: Throwable -> L39
        r3 = r15.getTs();     // Catch: Throwable -> L39
        if (r4 == null) goto L25;
        r17.add(r13, r4);     // Catch: Throwable -> L39
        goto L24
    L28:
        if (this.i.isEmpty() == false) goto L30;
    L34:
        this.i.addAll(0, r17);     // Catch: Throwable -> L39
        s.g(this, this.r.get(), 0, r17.size());     // Catch: Throwable -> L39
        m.l("AbsMsgItemAdapter", "appendDatasToHead size:%d", new Object[]{Integer.valueOf(r17.size())});     // Catch: Throwable -> L39
        if (r8.isEmpty() == true) goto L37;
        A(new ArrayList(r8));     // Catch: Throwable -> L39
    L37:
        monitor-exit(r9);     // Catch: Throwable -> L39
        return;
    L30:
        if (r17.isEmpty() == true) goto L34;
        BaseImMsg r5 = y(this.i.get(0).getTs(), r17.get(r17.size() - 1).getTs());     // Catch: Throwable -> L39
        if (r5 == null) goto L34;
        r17.add(r5);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    public void t(List<BaseImMsg> r12) {
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        if (r12 != null) goto L40;
    L35:
        monitor-exit(r0);     // Catch: Throwable -> L37
        return;
    L37:
        th = move-exception;
        throw th;
    L40:
        if (r12.isEmpty() == true) goto L35;
        int r2 = 0;
        if (this.i.isEmpty() == true) goto L16;
        List<BaseImMsg> r1 = this.i;     // Catch: Throwable -> L37
        if ((r1.get(r1.size() - 1) instanceof EnterRoomMsg) == false) goto L16;
        List<BaseImMsg> r3 = this.i;     // Catch: Throwable -> L37
        if (((EnterRoomMsg) r3.get(r3.size() - 1)).isCanMerge() == false) goto L16;
        if ((r12.get(0) instanceof EnterRoomMsg) == false) goto L16;
        List<BaseImMsg> r4 = this.i;     // Catch: Throwable -> L37
        r4.remove(r4.size() - 1);     // Catch: Throwable -> L37
        this.i.add(r12.get(0));     // Catch: Throwable -> L37
        s.e(this, this.r.get(), this.i.size() - 1);     // Catch: Throwable -> L37
        r12.remove(0);     // Catch: Throwable -> L37
    L16:
        HashSet r5 = new HashSet();     // Catch: Throwable -> L37
        long r6 = 0;
    L18:
        if (r2 >= r12.size()) goto L34;
        BaseImMsg r7 = r12.get(r2);     // Catch: Throwable -> L37
        if (r7.getFrom() <= 0) goto L22;
        r5.add(Long.valueOf(r7.getFrom()));     // Catch: Throwable -> L37
    L22:
        if (r2 == 0) goto L24;
        BaseImMsg r8 = y(r7.getTs(), r6);     // Catch: Throwable -> L37
        long r9 = r7.getTs();     // Catch: Throwable -> L37
        if (r8 == null) goto L33;
        r12.add(r2, r8);     // Catch: Throwable -> L37
    L32:
        r2 = r2 + 1;     // Catch: Throwable -> L37
    L33:
        r6 = r9;
        r2 = r2 + 1;     // Catch: Throwable -> L37
        goto L18
    L24:
        if (this.i.isEmpty() == true) goto L26;
        List<BaseImMsg> r10 = this.i;     // Catch: Throwable -> L37
        r6 = r10.get(r10.size() - 1).getTs();     // Catch: Throwable -> L37
    L26:
        BaseImMsg r11 = y(r7.getTs(), r6);     // Catch: Throwable -> L37
        r9 = r7.getTs();     // Catch: Throwable -> L37
        if (r11 == null) goto L33;
        r12.add(r2, r11);     // Catch: Throwable -> L37
        goto L32
    L34:
        int r13 = this.i.size();     // Catch: Throwable -> L37
        this.i.addAll(r12);     // Catch: Throwable -> L37
        s.g(this, this.r.get(), r13, r12.size());     // Catch: Throwable -> L37
        A(new ArrayList(r5));     // Catch: Throwable -> L37
        goto L35
    }

    public List<BaseImMsg> v() {
        return this.i;
    }

    public void w(com.yy.hiyo.channel.cbase.publicscreen.callback.e r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        List<BaseImMsg> r0 = this.i;
        monitor-enter(r0);
        Iterator<BaseImMsg> r1 = this.i.iterator();     // Catch: Throwable -> L22
        BaseImMsg r2 = null;
        int r3 = 0;
        int r4 = 0;
    L8:
        if (r1.hasNext() == false) goto L13;
        BaseImMsg r5 = r1.next();     // Catch: Throwable -> L22
        if (r9.a(r5, r4) == true) goto L11;
        r4 = r4 + 1;     // Catch: Throwable -> L22
        goto L8
    L11:
        r2 = r5;
        boolean r6 = true;
    L14:
        if (r6 == true) goto L17;
        r4 = -1;
    L17:
        if (r6 == false) goto L19;
        r3 = 1;
    L19:
        r9.b(r2, r4, r3);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L13:
        r6 = false;
    L22:
        th = move-exception;
        throw th;
    }
}
