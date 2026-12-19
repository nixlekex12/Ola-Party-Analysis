package com.yy.hiyo.channel.service.data.local;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.filestorage.b;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelMembersListNew {
    public long index;
    public HashMap<String, ChannelMembers> membersList;

    public ChannelMembersListNew() {
        this.membersList = new HashMap();
    }

    public static ChannelMembersListNew loadFromFile(long r8) {
        if (g.f == true) goto L5;
    L7:
        ChannelMembersListNew r0 = null;
        String r1 = b.l().t(!g.f, "ChannelMembersListNew" + r8);
        if (p1.G(r1) == false) goto L12;
        ChannelMembersListNew r9 = (ChannelMembersListNew) com.yy.base.utils.json.a.j(r1, ChannelMembersListNew.class);
        if (ChannelDefine.a == true) goto L19;
        m.l("FTRoomGroupLocalData", "ChannelMembersList loadFromFile:%s", new Object[]{r1});
    L19:
        if (r9 == null) goto L21;
        return r9;
    L21:
        return new ChannelMembersListNew();
    L12:
        String r2 = b.l().t(!g.f, "ChannelMembersList" + r8);
        if (p1.G(r2) == false) goto L16;
        r0 = obtain((ChannelMembersList) com.yy.base.utils.json.a.j(r2, ChannelMembersList.class));
        b.l().B(true ^ g.f, "ChannelMembersList" + r8);
    L16:
        if (ChannelDefine.a == true) goto L18;
        m.l("FTRoomGroupLocalData", "ChannelMembersList loadFromFile empty!", new Object[0]);
    L18:
        r9 = r0;
        goto L19
    L5:
        if (d1.g("groupfixvererror5", false) == true) goto L7;
        d1.u("groupfixvererror5", true);
        b.l().D(!g.f, "ChannelMembersListNew" + r8, "");
        goto L7
    }

    private static ChannelMembersListNew obtain(ChannelMembersList r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        ChannelMembersListNew r0 = new ChannelMembersListNew();
        r0.index = r5.index;
        if (r5.membersList == null) goto L13;
        r0.membersList = new HashMap(r5.membersList.size());
        if (r5.membersList.size() <= 0) goto L13;
        Iterator<String> r1 = r5.membersList.keySet().iterator();
    L11:
        if (r1.hasNext() == false) goto L13;
        String r2 = r1.next();
        r0.membersList.put(r2, ChannelMembersOld.obtain(r5.membersList.get(r2)));
    L13:
        return r0;
    }

    private static void removeExceed(ChannelMembersListNew r13) {
        if (r13 == null) goto L26;
        HashMap<String, ChannelMembers> r0 = r13.membersList;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 30) goto L40;
        Set<String> r1 = r13.membersList.keySet();
        ArrayList r2 = new ArrayList(r13.membersList.size() - 30);
        Iterator<String> r3 = r1.iterator();
    L9:
        if (r3.hasNext() == false) goto L19;
        String r4 = r3.next();
        ChannelMembers r6 = r13.membersList.get(r4);
        if (r6 == null) goto L9;
        long r7 = r6.index;
        if ((30 + r7) > r13.index) goto L9;
        if (ChannelDefine.a == true) goto L17;
        m.l("FTRoomGroupLocalData", "membersList add remove key:%s,index:%s,totalIndex:%s!", new Object[]{r4, Long.valueOf(r7), Long.valueOf(r13.index)});
    L17:
        r2.add(r4);
        goto L9
    L19:
        if (r2.size() <= 0) goto L41;
        Iterator r5 = r2.iterator();
    L22:
        if (r5.hasNext() == false) goto L42;
        String r8 = (String) r5.next();
        r13.membersList.remove(r8);
        if (ChannelDefine.a == true) goto L22;
        m.l("FTRoomGroupLocalData", "membersList remove:%s!", new Object[]{r8});
        goto L22
    L42:
        return;
    L41:
        return;
    L40:
        return;
    }

    public static void saveFile(long r7, ChannelMembersListNew r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        removeExceed(r9);
        String r10 = com.yy.base.utils.json.a.p(r9, ChannelMembersListNew.class);
        if (p1.G(r10) == false) goto L10;
        b.l().D(!g.f, r10, "ChannelMembersListNew" + r7);
        if (ChannelDefine.a == true) goto L13;
        m.l("FTRoomGroupLocalData", "ChannelMembersList saveToFile:%s", new Object[]{r10});
        return;
    L13:
        return;
    L10:
        if (ChannelDefine.a == true) goto L15;
        m.l("FTRoomGroupLocalData", "ChannelMembersList saveToFile empty!", new Object[0]);
        return;
    }

    public void clearData() {
        HashMap<String, ChannelMembers> r0 = this.membersList;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public long generateIndex() {
        long r0 = this.index + 1;
        this.index = r0;
        return r0;
    }
}
