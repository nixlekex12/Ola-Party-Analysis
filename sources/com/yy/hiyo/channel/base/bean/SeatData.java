package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class SeatData extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "isSeatChanged")
    private Object isSeatChanged;
    private Long lastValidFirstSeatUid;
    private final List<WeakReference<com.yy.hiyo.channel.base.service.d>> mBeforeSeatUpdateListenerList;

    @KvoFieldAnnotation(name = "otherSeatListChanged")
    private final List<Long> mOtherSeatList;
    private List<m1> mSeatList;

    @KvoFieldAnnotation(name = "kvo_seat_pattern")
    private int mSeatPattern;
    private final List<WeakReference<com.yy.hiyo.channel.base.service.j1>> mSeatUpdateListenerList;
    private final List<m1> mTeamUpSeatList;

    public SeatData() {
        this.mSeatList = new CopyOnWriteArrayList();
        this.mTeamUpSeatList = new CopyOnWriteArrayList();
        this.lastValidFirstSeatUid = 0L;
        this.mOtherSeatList = null;
        this.mSeatUpdateListenerList = new CopyOnWriteArrayList();
        this.mBeforeSeatUpdateListenerList = new CopyOnWriteArrayList();
    }

    private void beforeSeatUpdate(List<m1> r3) {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.d>> r0 = this.mBeforeSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.base.service.d r1 = r0.next().get();
        if (r1 == null) goto L4;
        r1.a(r3);
        goto L4
    }

    private void onSeatUpdate() {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.j1>> r0 = this.mSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.base.service.j1 r1 = r0.next().get();
        if (r1 == null) goto L4;
        r1.onSeatUpdate(this.mSeatList);
        goto L4
    }

    private void setSeatPattern(int r2) {
        setValue("kvo_seat_pattern", Integer.valueOf(r2));
    }

    private void updateFirstSeatUid(List<m1> r7) {
        if (r7.size() > 0) goto L5;
        return;
    L5:
        if (r7.get(0).b <= 0) goto L9;
        this.lastValidFirstSeatUid = Long.valueOf(r7.get(0).b);
        return;
    }

    public void addBeforeUpdateSeatListener(com.yy.hiyo.channel.base.service.d r3) {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.d>> r0 = this.mBeforeSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().get() != r3) goto L4;
        return;
    L8:
        this.mBeforeSeatUpdateListenerList.add(new WeakReference(r3));
    }

    public void addSeatUpdateListener(com.yy.hiyo.channel.base.service.j1 r3) {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.j1>> r0 = this.mSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().get() != r3) goto L4;
        return;
    L8:
        this.mSeatUpdateListenerList.add(new WeakReference(r3));
        if (r3 == null) goto L15;
        r3.onSeatUpdate(this.mSeatList);
        return;
    }

    public void clear() {
        List<m1> r0 = this.mSeatList;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        List<m1> r1 = this.mTeamUpSeatList;
        if (r1 == null) goto L8;
        r1.clear();
    L8:
        this.lastValidFirstSeatUid = 0L;
    }

    public void clearLastValidFirstSeatUid() {
        this.lastValidFirstSeatUid = 0L;
    }

    public int getFirstEmptySeatIndex() {
        if (com.yy.base.utils.r.f(this.mSeatList) == false) goto L5;
        return -1;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.mSeatList.size()) goto L14;
        m1 r2 = this.mSeatList.get(r0);
        if (0 != r2.b) goto L13;
        if (com.yy.hiyo.channel.base.e0.c(r2.c) == true) goto L13;
        return r0;
    L13:
        r0 = r0 + 1;
        goto L7
    L14:
        return -1;
    }

    public List<m1> getHasUserSeatList() {
        ArrayList r0 = new ArrayList();
        Iterator<m1> r1 = this.mSeatList.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        m1 r2 = r1.next();
        if (r2.b <= 0) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    public Long getLastValidFirstSeatUid() {
        return this.lastValidFirstSeatUid;
    }

    @Nullable
    public List<Long> getOtherSeatList() {
        return this.mOtherSeatList;
    }

    public m1 getSeatByIndex(int r4) {
        Iterator<m1> r0 = this.mSeatList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        m1 r1 = r0.next();
        if (r1.a != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public m1 getSeatByUid(long r6) {
        Iterator<m1> r0 = this.mSeatList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        m1 r1 = r0.next();
        if (r1.b != r6) goto L4;
        return r1;
    L8:
        return null;
    }

    public int getSeatIndex(long r1) {
        m1 r2 = getSeatByUid(r1);
        if (r2 != null) goto L5;
        return -1;
    L5:
        return r2.a;
    }

    public List<m1> getSeatList() {
        return this.mSeatList;
    }

    public int getSeatPattern() {
        return this.mSeatPattern;
    }

    public long getSeatStatus(long r1) {
        m1 r2 = getSeatByUid(r1);
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.c;
    }

    public List<Long> getSeatStatusList() {
        ArrayList r0 = new ArrayList(this.mSeatList.size());
        Iterator<m1> r1 = this.mSeatList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r1.next().c));
        goto L4
    L6:
        return r0;
    }

    public List<Long> getSeatUidsList() {
        ArrayList r0 = new ArrayList(this.mSeatList.size());
        Iterator<m1> r1 = this.mSeatList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r1.next().b));
        goto L4
    L6:
        return r0;
    }

    public List<m1> getTeamUpSeatList() {
        ArrayList r0 = new ArrayList();
        Iterator<m1> r1 = this.mTeamUpSeatList.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        m1 r2 = r1.next();
        if (r2.b <= 0) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    public boolean hasUserInSeat() {
        Iterator<m1> r0 = this.mSeatList.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().b <= 0) goto L4;
        return true;
    L9:
        return false;
    }

    public boolean isInFirstSeat(long r1) {
        if (1 == getSeatIndex(r1)) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isInOtherSeat(long r2) {
        List<Long> r0 = this.mOtherSeatList;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(Long.valueOf(r2)) == false) goto L7;
        return true;
    }

    public boolean isInSeat(long r1) {
        if (getSeatByUid(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isOnlyInOtherSeat(long r2) {
        if (isInSeat(r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (isInOtherSeat(r2) == false) goto L7;
        return true;
    }

    public boolean isSeatAllLocked() {
        if (com.yy.base.utils.r.f(this.mSeatList) == false) goto L5;
        return false;
    L5:
        Iterator<m1> r0 = this.mSeatList.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        if (com.yy.hiyo.channel.base.e0.c(r0.next().c) == true) goto L7;
        return false;
    L11:
        return true;
    }

    public boolean isSeatFull() {
        Iterator<m1> r0 = this.mSeatList.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (0 != r0.next().b) goto L4;
        return false;
    L9:
        return true;
    }

    public boolean isSeatFullWithLocked() {
        if (com.yy.base.utils.r.f(this.mSeatList) == false) goto L5;
        return false;
    L5:
        Iterator<m1> r0 = this.mSeatList.iterator();
    L7:
        if (r0.hasNext() == false) goto L13;
        m1 r2 = r0.next();
        if (0 != r2.b) goto L7;
        if (com.yy.hiyo.channel.base.e0.c(r2.c) == true) goto L7;
        return false;
    L13:
        return true;
    }

    public boolean isSeatLocked(int r3) {
        m1 r4 = getSeatByIndex(r3);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.hiyo.channel.base.e0.c(r4.c) == false) goto L7;
        return true;
    }

    public void removeBeforeUpdateSeatListener(com.yy.hiyo.channel.base.service.d r3) {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.d>> r0 = this.mBeforeSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        if (r0.next().get() != r3) goto L4;
        return;
    }

    public void removeSeatUpdateListener(com.yy.hiyo.channel.base.service.j1 r4) {
        Iterator<WeakReference<com.yy.hiyo.channel.base.service.j1>> r0 = this.mSeatUpdateListenerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        WeakReference<com.yy.hiyo.channel.base.service.j1> r1 = r0.next();
        if (r1.get() != r4) goto L4;
    L9:
        if (r1 == null) goto L15;
        this.mSeatUpdateListenerList.remove(r1);
        return;
    L15:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public void setOtherSeatListChanged(List<Long> r2) {
        setValue("otherSeatListChanged", r2);
    }

    public void setSeatChanged(Object r2) {
        setValue("isSeatChanged", r2);
    }

    public void update(List<m1> r5, boolean r6) {
        if (this.mSeatList.equals(r5) == true) goto L5;
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L11;
        r0.addAll(r5);
    L11:
        com.yy.base.logger.m.l("SeatData", "update notifyChanged %b, %s", new Object[]{Boolean.valueOf(r6), r0});
        beforeSeatUpdate(r0);
        this.mSeatList = r0;
        if (r6 == false) goto L16;
        updateFirstSeatUid(r0);
        onSeatUpdate();
        setSeatChanged(new Object());
        return;
    L16:
        return;
    L5:
        if (com.yy.base.env.l.E() == false) goto L15;
        com.yy.base.logger.m.l("SeatData", "update data not change", new Object[0]);
        return;
    }

    public void updateSeatPattern(int r1) {
        setSeatPattern(r1);
    }

    public void updateSeatStatusList(List<Long> r6) {
        int r0 = Math.min(r6.size(), this.mSeatList.size());
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        m1 r2 = this.mSeatList.get(r1);
        r2.c = r6.get(r1).longValue();
        r1 = r1 + 1;
        goto L3
    }

    public void updateTeamUpSeat(List<m1> r2) {
        if (r2 != null) goto L4;
        r2 = new ArrayList();
    L4:
        this.mTeamUpSeatList.clear();
        this.mTeamUpSeatList.addAll(r2);
    }
}
