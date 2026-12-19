package com.duowan.sword.plugin.javaoom.monitor.analysis;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HeapReport {
    public Boolean analysisDone;
    public List<ClassInfo> classInfos;
    public List<GCPath> gcPaths;
    public List<LeakObject> leakObjects;
    public Integer reAnalysisTimes;
    public RunningInfo runningInfo;

    public static class ClassInfo {
        public String className;
        public String instanceCount;
        public String leakInstanceCount;

        public ClassInfo() {
        }
    }

    public static class GCPath {
        public String gcRoot;
        public Integer instanceCount;
        public String leakReason;
        public List<PathItem> path;
        public String signature;

        public static class PathItem {
            String declaredClass;
            String reference;
            String referenceType;

            public PathItem() {
            }
        }

        public GCPath() {
            this.path = new ArrayList();
        }
    }

    public static class LeakObject {
        public String className;
        public String extDetail;
        public String objectId;
        public String size;

        public LeakObject() {
        }
    }

    public static class RunningInfo {
        public String analysisReason;
        public String appVersion;
        public String buildModel;
        public String currentPage;
        public String deviceMemAvaliable;
        public String deviceMemTotal;
        public String dumpReason;
        public String fdCount;
        public List<String> fdList;
        public String filterInstanceTime;
        public String findGCPathTime;
        public String jvmMax;
        public String jvmUsed;
        public String koomVersion;
        public String manufacture;
        public String nowTime;
        public String pss;
        public String rss;
        public String sdkInt;
        public String threadCount;
        public List<String> threadList;
        public String usageSeconds;
        public String vss;

        public RunningInfo() {
            this.threadList = new ArrayList();
            this.fdList = new ArrayList();
        }
    }

    public HeapReport() {
        this.runningInfo = new RunningInfo();
        this.gcPaths = new ArrayList();
        this.classInfos = new ArrayList();
        this.leakObjects = new ArrayList();
    }
}
