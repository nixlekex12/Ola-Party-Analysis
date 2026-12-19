package com.yy.pushsvc.grouping;

import com.yy.pushsvc.IAcquireAppState;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class GroupingManager {
    private static HashMap<String, ArrayList<NotificationEntity>> groupData;
    private static List<GroupingEntity> mdata;

    static class NotificationEntity {
        public String groupKey;
        public String notId;

        public NotificationEntity(String r1, String r2) {
            this.groupKey = r1;
            this.notId = r2;
        }
    }

    static {
        groupData = new HashMap();
    }

    public GroupingManager() {
    }

    public static NotificationEntity containNotID(ArrayList<NotificationEntity> r2, String r3) {
        if (r2 == null) goto L18;
        Iterator<NotificationEntity> r4 = r2.iterator();     // Catch: Throwable -> L9
    L5:
        if (r4.hasNext() == false) goto L19;
        NotificationEntity r0 = r4.next();     // Catch: Throwable -> L9
        if (r0.notId.equals(r3) == false) goto L5;
        return r0;
    L19:
        return null;
    L9:
        th = move-exception;
        PushLog.inst().log("GroupingManager,containNotID:erro = " + th);
        return null;
    L18:
        return null;
    }

    public static GroupingEntity getGroupEntity(JSONObject r7) {
        GroupingEntity r0 = null;
        int r8 = r7.optInt("push_source");     // Catch: Throwable -> L24
        IAcquireAppState r1 = YYPush.getInstance().getAcquireAppState();     // Catch: Throwable -> L24
        if (mdata != null) goto L6;
        mdata = r1.getGroupingEntitys();     // Catch: Throwable -> L24
    L6:
        PushLog.inst().log("GroupingManager,getGroupEntity,List = " + mdata);     // Catch: Throwable -> L24
        if (mdata == null) goto L26;
        int r2 = 0;
    L9:
        if (r2 >= mdata.size()) goto L26;
        GroupingEntity r3 = mdata.get(r2);     // Catch: Throwable -> L24
        if (r3.others == false) goto L14;
        r0 = r3;
    L14:
        List<Integer> r4 = r3.pushSources;     // Catch: Throwable -> L24
        if (r4 == null) goto L23;
        int r5 = 0;
    L18:
        if (r5 >= r4.size()) goto L23;
        if (r8 == r4.get(r5).intValue()) goto L21;
        r5 = r5 + 1;
        goto L18
    L21:
        return r3;
    L23:
        r2 = r2 + 1;
    L26:
        return r0;
    L24:
        th = move-exception;
        PushLog.inst().log("GroupingManager,getGroupEntity,erro = " + th);
        goto L26
    }

    public static boolean hasGroupNotfication(String r3) {
        ArrayList<NotificationEntity> r4 = groupData.get(r3);     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        if (r4.size() != 0) goto L15;
        return false;
    L15:
        return true;
    L6:
        return false;
    L8:
        th = move-exception;
        PushLog.inst().log("GroupingManager,hasGroupNotfication:erro = " + th);
        return true;
    }

    public static void removePush(String r3) {
        Iterator<Map.Entry<String, ArrayList<NotificationEntity>>> r0 = groupData.entrySet().iterator();     // Catch: Throwable -> L11
    L4:
        if (r0.hasNext() == false) goto L23;
        ArrayList<NotificationEntity> r1 = r0.next().getValue();     // Catch: Throwable -> L11
        NotificationEntity r2 = containNotID(r1, r3);     // Catch: Throwable -> L11
        if (r2 == null) goto L4;
        r1.remove(r2);     // Catch: Throwable -> L11
        if (r1.size() != 0) goto L4;
        NotificationUtil.cancelNotification(YYPush.getInstance().getContext(), r2.groupKey.hashCode());     // Catch: Throwable -> L11
        goto L4
    L23:
        return;
    L11:
        th = move-exception;
        PushLog.inst().log("GroupingManager,removePush:erro = " + th);
    }

    public static void savePush(String r2, String r3) {
        ArrayList<NotificationEntity> r0 = groupData.get(r2);     // Catch: Throwable -> L9
        if (r0 != null) goto L6;
        r0 = new ArrayList();     // Catch: Throwable -> L9
        groupData.put(r2, r0);     // Catch: Throwable -> L9
    L6:
        if (containNotID(r0, r3) != null) goto L14;
        r0.add(new NotificationEntity(r2, r3));     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        PushLog.inst().log("GroupingManager,savePush:erro = " + th);
    }
}
