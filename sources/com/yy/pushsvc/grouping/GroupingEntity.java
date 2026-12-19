package com.yy.pushsvc.grouping;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class GroupingEntity {
    public String groupName;
    public boolean isOperation;
    public int maxCount;
    public boolean others;
    public int priority;
    public List<Integer> pushSources;

    public GroupingEntity(String r1, int r2, boolean r3, boolean r4, int r5, List<Integer> r6) {
        this.groupName = r1;
        this.priority = r2;
        this.others = r3;
        this.isOperation = r4;
        this.maxCount = r5;
        this.pushSources = r6;
    }

    public String toString() {
        return "GroupingEntity{groupName='" + this.groupName + "', priority=" + this.priority + ", others=" + this.others + ", isOperation=" + this.isOperation + ", maxCount=" + this.maxCount + ", pushSources=" + this.pushSources + '}';
    }
}
