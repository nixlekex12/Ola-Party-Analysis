package com.yy.hiyo.channel.service.data.local;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.filestorage.b;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelDataList {
    public HashMap<String, ChannelData> groupDataList;
    public long index;

    public ChannelDataList() {
        this.groupDataList = new HashMap();
    }

    public static ChannelDataList loadFromFile(long r7) {
        if (g.f == true) goto L5;
    L7:
        String r8 = b.l().t(!g.f, "ChannelDataList" + r7);
        if (p1.G(r8) == false) goto L20;
        ChannelDataList r9 = (ChannelDataList) com.yy.base.utils.json.a.j(r8, ChannelDataList.class);
        if (r9 == null) goto L14;
        HashMap<String, ChannelData> r1 = r9.groupDataList;
        if (r1 == null) goto L14;
        int r2 = r1.size();
    L16:
        if (ChannelDefine.a == true) goto L18;
        m.l("FTRoomGroupLocalData", "ChannelDataList size:%d, loadFromFile:%s", new Object[]{Integer.valueOf(r2), r8});
    L18:
        removeExceed(r9);
    L23:
        if (r9 == null) goto L25;
        return r9;
    L25:
        return new ChannelDataList();
    L14:
        r2 = 0;
        goto L16
    L20:
        if (ChannelDefine.a == true) goto L22;
        m.l("FTRoomGroupLocalData", "ChannelDataList loadFromFile empty!", new Object[0]);
    L22:
        r9 = null;
        goto L23
    L5:
        if (d1.g("groupfixvererror", false) == true) goto L7;
        d1.u("groupfixvererror", true);
        b.l().D(!g.f, "ChannelDataList" + r7, "");
        goto L7
    }

    private static void removeExceed(ChannelDataList r13) {
        if (r13 == null) goto L7;
        HashMap<String, ChannelData> r1 = r13.groupDataList;
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L9:
        if (r2 <= 150) goto L29;
        Set<String> r3 = r13.groupDataList.keySet();
        ArrayList r4 = new ArrayList(r13.groupDataList.size() - 150);
        Iterator<String> r5 = r3.iterator();
    L12:
        if (r5.hasNext() == false) goto L22;
        String r6 = r5.next();
        ChannelData r7 = r13.groupDataList.get(r6);
        if (r7 == null) goto L12;
        long r8 = r7.index;
        if ((150 + r8) > r13.index) goto L12;
        if (ChannelDefine.a == true) goto L20;
        m.l("FTRoomGroupLocalData", "ChannelDataList add remove key:%s,index:%s,totalIndex:%s!", new Object[]{r6, Long.valueOf(r8), Long.valueOf(r13.index)});
    L20:
        r4.add(r6);
        goto L12
    L22:
        if (r4.size() <= 0) goto L42;
        Iterator r9 = r4.iterator();
    L25:
        if (r9.hasNext() == false) goto L43;
        String r10 = (String) r9.next();
        r13.groupDataList.remove(r10);
        if (ChannelDefine.a == true) goto L25;
        m.l("FTRoomGroupLocalData", "ChannelDataList remove:%s!", new Object[]{r10});
        goto L25
    L43:
        return;
    L42:
        return;
    L29:
        return;
    L7:
        r2 = 0;
        goto L9
    }

    public static void saveFile(long r8, ChannelDataList r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.groupDataList == null) goto L19;
        removeExceed(r10);
        String r0 = com.yy.base.utils.json.a.p(r10, ChannelDataList.class);
        if (p1.G(r0) == false) goto L12;
        b.l().D(!g.f, r0, "ChannelDataList" + r8);
        if (ChannelDefine.a == true) goto L16;
        m.l("FTRoomGroupLocalData", "ChannelDataList size:%s, saveToFile:%s", new Object[]{Integer.valueOf(r10.groupDataList.size()), r0});
        return;
    L16:
        return;
    L12:
        if (ChannelDefine.a == true) goto L18;
        m.l("FTRoomGroupLocalData", "ChannelDataList saveToFile empty!", new Object[0]);
        return;
    L18:
        return;
    }

    public void clearData() {
        HashMap<String, ChannelData> r0 = this.groupDataList;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public long generateIndex() {
        long r0 = this.index + 1;
        this.index = r0;
        return r0;
    }

    public ChannelInfo getChannelInfo(String r5) {
        HashMap<String, ChannelData> r0 = this.groupDataList;
        ChannelInfo r1 = null;
        if (r0 != null) goto L5;
    L13:
        return r1;
    L5:
        if (r0.size() <= 0) goto L13;
        Iterator<String> r2 = this.groupDataList.keySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L13;
        String r3 = r2.next();
        ChannelData r4 = this.groupDataList.get(r3);
        if (r4 == null) goto L12;
        r1 = r4.getChannelInfo(r5);
    L12:
        if (r1 == null) goto L8;
        goto L13
    }
}
